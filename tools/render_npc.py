#!/usr/bin/env python3
"""Честный софт-рендер моделей NPC: те же части, повороты и UV, что идут в игру (из tools/gen_npc.py).
Нужен, чтобы видеть модель с разных сторон без запуска Minecraft.
Запуск из корня репозитория: python3 tools/render_npc.py <папка вывода> [variant ...]
"""
import math
import os
import sys

import numpy as np
from PIL import Image

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import gen_npc as G  # noqa: E402


# ---------------------------------------------------------------- матрицы
def rot_zyx(rx, ry, rz):
    """Как ModelPart: rotationZYX(z, y, x) = Rz * Ry * Rx."""
    cx, sx, cy, sy, cz, sz = math.cos(rx), math.sin(rx), math.cos(ry), math.sin(ry), math.cos(rz), math.sin(rz)
    Rx = np.array([[1, 0, 0], [0, cx, -sx], [0, sx, cx]])
    Ry = np.array([[cy, 0, sy], [0, 1, 0], [-sy, 0, cy]])
    Rz = np.array([[cz, -sz, 0], [sz, cz, 0], [0, 0, 1]])
    return Rz @ Ry @ Rx


def pose_for(variant):
    """Поза покоя: повторяет setupAnim из gen_npc.py без движения (age=0, не идёт, не говорит)."""
    p = {}
    lean = {'elder': 0.22, 'smith': 0.08}.get(variant, -0.02)
    p['torso'] = {'rot': (lean, 0, 0)}
    p['head'] = {'rot': (-lean * 0.8, 0, 0)}
    p['r_arm'] = {'rot': (0, 0, 0.04)}
    p['l_arm'] = {'rot': (0, 0, -0.04)}
    if variant == 'elder':
        p['r_arm'] = {'rot': (-0.35, 0, 0.04)}
        p['staff'] = {'rot': (0.35 - lean, 0, 0)}
        p['l_arm'] = {'rot': (-0.12, 0, -0.04)}
        p['sash_tail'] = {'rot': (0.1, 0, 0)}
        p['cape'] = {'rot': (0.06, 0, 0)}
        p['hood_tip'] = {'rot': (0.55, 0, 0)}
        for i in range(3):
            ang = i * 2.0944
            p['shard_%d' % i] = {'pos': (math.cos(ang) * 4.5, -31, math.sin(ang) * 4.5), 'rot': (0, ang, 0)}
    elif variant == 'sentinel':
        p['r_arm'] = {'rot': (-0.18, 0, 0.04)}
        p['spear'] = {'rot': (0.18 - lean, 0, 0)}
        p['l_arm'] = {'rot': (-0.55, 0, -0.05)}
    else:
        p['r_arm'] = {'rot': (-0.4, 0, 0.04)}
        p['l_arm'] = {'rot': (-0.2, 0, -0.04)}
        p['ponytail_a'] = {'rot': (0.25, 0, 0)}
        p['ponytail_b'] = {'rot': (0.2, 0, 0)}
    return p


# ---------------------------------------------------------------- геометрия
FACE_NORMAL = {'front': (0, 0, -1), 'back': (0, 0, 1), 'right': (-1, 0, 0), 'left': (1, 0, 0),
               'top': (0, -1, 0), 'bottom': (0, 1, 0)}
FACE_LIGHT = {'front': 1.0, 'back': 0.72, 'right': 0.84, 'left': 0.84, 'top': 1.12, 'bottom': 0.6}


def face_corners(b):
    w, h, d = (float(n) for n in b.size)
    g = b.deform
    x0, y0, z0 = b.off[0] - g, b.off[1] - g, b.off[2] - g
    x1, y1, z1 = b.off[0] + w + g, b.off[1] + h + g, b.off[2] + d + g
    P = lambda x, y, z: np.array([x, y, z], dtype=float)
    return {
        'front': (P(x0, y0, z0), P(x1, y0, z0), P(x0, y1, z0), P(x1, y1, z0)),
        'back': (P(x1, y0, z1), P(x0, y0, z1), P(x1, y1, z1), P(x0, y1, z1)),
        'right': (P(x0, y0, z1), P(x0, y0, z0), P(x0, y1, z1), P(x0, y1, z0)),
        'left': (P(x1, y0, z0), P(x1, y0, z1), P(x1, y1, z0), P(x1, y1, z1)),
        'top': (P(x0, y0, z1), P(x1, y0, z1), P(x0, y0, z0), P(x1, y0, z0)),
        'bottom': (P(x0, y1, z0), P(x1, y1, z0), P(x0, y1, z1), P(x1, y1, z1)),
    }


def world_matrices(variant):
    """Для каждой части: (матрица 3x3, сдвиг)."""
    pose = pose_for(variant)
    mats = {'root': (np.eye(3), np.zeros(3))}
    for b in G.B:
        Rp, tp = mats[b.parent]
        pz = pose.get(b.name, {})
        pos = np.array(pz.get('pos', b.pivot), dtype=float)
        rot = pz.get('rot', (0, 0, 0))
        rot = (b.rot[0] + rot[0], b.rot[1] + rot[1], b.rot[2] + rot[2])
        R = Rp @ rot_zyx(*rot)
        t = tp + Rp @ pos
        mats[b.name] = (R, t)
    return mats


def render(variant, img_tex, yaw_deg=0.0, pitch_deg=0.0, scale=11, size=(560, 720)):
    mats = world_matrices(variant)
    W, H = size
    color = np.zeros((H, W, 3), dtype=float)
    color[:] = (44, 44, 62)
    alpha = np.zeros((H, W), dtype=bool)
    zbuf = np.full((H, W), 1e9)
    tex = np.asarray(img_tex.convert('RGBA'), dtype=float)

    yaw = math.radians(yaw_deg)
    pit = math.radians(pitch_deg)
    V = rot_zyx(pit, yaw, 0)  # вид: поворот вокруг Y, затем наклон
    cx, cy = W / 2.0, H * 0.72

    for b in G.B:
        if not b.size or not G.visible(b, variant):
            continue
        R, t = mats[b.name]
        rects = G.face_rects(b)
        for face, corners in face_corners(b).items():
            n = V @ (R @ np.array(FACE_NORMAL[face], dtype=float))
            if n[2] >= 0:  # смотрит от камеры (камера на -z)
                continue
            pts = []
            for c in corners:
                p = V @ (R @ c + t - np.array([0, 12, 0]))
                pts.append(p)
            u0, v0, fw, fh = rects[face]
            # два треугольника по четырём углам: (c00,c10,c01) и (c10,c11,c01)
            uv = [(0, 0), (1, 0), (0, 1), (1, 1)]
            for tri in ((0, 1, 2), (1, 3, 2)):
                P = [pts[i] for i in tri]
                S = [(cx + p[0] * scale, cy + p[1] * scale, p[2]) for p in P]
                minx = max(0, int(math.floor(min(s[0] for s in S))))
                maxx = min(W - 1, int(math.ceil(max(s[0] for s in S))))
                miny = max(0, int(math.floor(min(s[1] for s in S))))
                maxy = min(H - 1, int(math.ceil(max(s[1] for s in S))))
                if minx > maxx or miny > maxy:
                    continue
                xs, ys = np.meshgrid(np.arange(minx, maxx + 1) + 0.5, np.arange(miny, maxy + 1) + 0.5)
                (x0_, y0_, z0_), (x1_, y1_, z1_), (x2_, y2_, z2_) = S
                den = (y1_ - y2_) * (x0_ - x2_) + (x2_ - x1_) * (y0_ - y2_)
                if abs(den) < 1e-9:
                    continue
                l0 = ((y1_ - y2_) * (xs - x2_) + (x2_ - x1_) * (ys - y2_)) / den
                l1 = ((y2_ - y0_) * (xs - x2_) + (x0_ - x2_) * (ys - y2_)) / den
                l2 = 1 - l0 - l1
                inside = (l0 >= -1e-6) & (l1 >= -1e-6) & (l2 >= -1e-6)
                if not inside.any():
                    continue
                z = l0 * z0_ + l1 * z1_ + l2 * z2_
                s = l0 * uv[tri[0]][0] + l1 * uv[tri[1]][0] + l2 * uv[tri[2]][0]
                tt = l0 * uv[tri[0]][1] + l1 * uv[tri[1]][1] + l2 * uv[tri[2]][1]
                tx = np.clip((u0 + s * fw).astype(int), 0, tex.shape[1] - 1)
                ty = np.clip((v0 + tt * fh).astype(int), 0, tex.shape[0] - 1)
                texel = tex[ty, tx]
                ok = inside & (texel[..., 3] > 0) & (z < zbuf[miny:maxy + 1, minx:maxx + 1])
                if not ok.any():
                    continue
                shade = FACE_LIGHT[face]
                sub = color[miny:maxy + 1, minx:maxx + 1]
                sub[ok] = np.clip(texel[..., :3][ok] * shade, 0, 255)
                zbuf[miny:maxy + 1, minx:maxx + 1][ok] = z[ok]
    return Image.fromarray(color.astype(np.uint8))


def main():
    out = sys.argv[1]
    os.makedirs(out, exist_ok=True)
    variants = sys.argv[2:] or G.VARIANTS
    G.pack()
    for v in variants:
        tex = G.paint_variant(v)
        views = [render(v, tex, yaw) for yaw in (0, 35, 90, 180)]
        w, h = views[0].size
        sheet = Image.new('RGB', (w * 2, h * 2))
        for i, im in enumerate(views):
            sheet.paste(im, ((i % 2) * w, (i // 2) * h))
        sheet.save('%s/render_%s.png' % (out, v))
        print('saved', v)


if __name__ == '__main__':
    main()
