#!/usr/bin/env python3
"""Просмотрщик моделей NPC: настоящая 3D-проекция с перспективой, иерархией частей, поворотами и светом.
Использует описание частей из tools/gen_npc.py (одна и та же модель идёт и в игру, и сюда).
  python3 tools/npc_view.py elder out.png [yaw1 yaw2 ...]     # листы с разных сторон (градусы)
"""
import math
import os
import sys

import numpy as np
from PIL import Image

sys.path.insert(0, os.path.dirname(__file__))
import gen_npc as G  # noqa: E402

SLIM = (0.86, 1.06, 0.9)
HEAD = 1.15
FACES = {  # нормаль в локальных осях части, углы четырёх вершин (порядок: лв, пв, лн, пн в плоскости текстуры)
    'front': ((0, 0, -1), 'x0 y0 z0', 'x1 y0 z0', 'x0 y1 z0', 'x1 y1 z0'),
    'back': ((0, 0, 1), 'x1 y0 z1', 'x0 y0 z1', 'x1 y1 z1', 'x0 y1 z1'),
    'right': ((-1, 0, 0), 'x0 y0 z1', 'x0 y0 z0', 'x0 y1 z1', 'x0 y1 z0'),
    'left': ((1, 0, 0), 'x1 y0 z0', 'x1 y0 z1', 'x1 y1 z0', 'x1 y1 z1'),
    'top': ((0, -1, 0), 'x0 y0 z1', 'x1 y0 z1', 'x0 y0 z0', 'x1 y0 z0'),
    'bottom': ((0, 1, 0), 'x0 y1 z0', 'x1 y1 z0', 'x0 y1 z1', 'x1 y1 z1'),
}


def rzyx(x, y, z):
    cx, sx, cy, sy, cz, sz = math.cos(x), math.sin(x), math.cos(y), math.sin(y), math.cos(z), math.sin(z)
    rx = np.array([[1, 0, 0], [0, cx, -sx], [0, sx, cx]])
    ry = np.array([[cy, 0, sy], [0, 1, 0], [-sy, 0, cy]])
    rz = np.array([[cz, -sz, 0], [sz, cz, 0], [0, 0, 1]])
    return rz @ ry @ rx          # как у ModelPart: сначала X, затем Y, затем Z


def world_mats(pose):
    """Матрица (R, t) каждой части: точка_мира = R @ локальная + t."""
    mats = {'root': (np.eye(3), np.zeros(3))}
    for b in G.B:
        pr, pt = mats[b.parent]
        rot = pose.get(b.name, b.rot)
        r = rzyx(*rot)
        sc = np.diag([HEAD / SLIM[0], HEAD / SLIM[1], HEAD / SLIM[2]]) if b.name == 'head' else np.eye(3)
        mats[b.name] = (pr @ r @ sc, pr @ np.array(b.pivot, float) + pt)
    return mats


def render(variant, img, yaw=30.0, pitch=8.0, size=(520, 760), dist=125.0, pose=None, focus=(0, 6, 0), zoom=1.0):
    pose = pose or {}
    G.pack()
    tex = np.asarray(img, float)
    W, H = size
    mats = world_mats(pose)
    ya, pa = math.radians(yaw), math.radians(pitch)
    cam = rzyx(pa, ya, 0.0)
    slim = np.array(SLIM)
    f = H * 0.9 * zoom
    bg = np.zeros((H, W, 3))
    yy = np.linspace(0, 1, H)[:, None]
    bg[:] = (np.array([54, 50, 74]) * (1 - yy) + np.array([22, 20, 34]) * yy)[:, None, :].reshape(H, 1, 3)
    out = bg.copy()
    zbuf = np.full((H, W), 1e9)
    light = np.array([-0.45, -0.7, -0.55])
    light /= np.linalg.norm(light)
    fill = np.array([0.6, -0.1, -0.5])
    fill /= np.linalg.norm(fill)
    fc = np.array(focus, float) * slim
    # тень на полу
    gx, gy = np.meshgrid(np.arange(W), np.arange(H))
    for b in G.B:
        if not b.size or not G.visible(b, variant):
            continue
        r, t = mats[b.name]
        w, h, d = (float(n) for n in b.size)
        dfm = b.deform
        c = {'x0': b.off[0] - dfm, 'x1': b.off[0] + w + dfm, 'y0': b.off[1] - dfm, 'y1': b.off[1] + h + dfm,
             'z0': b.off[2] - dfm, 'z1': b.off[2] + d + dfm}
        rects = G.face_rects(b)
        for name, (nrm, *cs) in FACES.items():
            n_w = cam @ (r @ np.array(nrm, float))
            pts = []
            for key in cs:
                a, bb, cc = key.split()
                p = np.array([c[a], c[bb], c[cc]])
                pw = (r @ p + t) * slim - fc
                pts.append(cam @ pw)
            # Backface cull: нормаль должна смотреть на камеру (камера смотрит в +z)
            if n_w[2] >= 0:
                continue
            ln = max(0.0, float(-(cam @ (r @ np.array(nrm, float))) @ np.zeros(3))) if False else 0.0
            nw = r @ np.array(nrm, float)
            shade = 0.42 + 0.62 * max(0.0, float(-nw @ light)) + 0.22 * max(0.0, float(-nw @ fill))
            u0, v0, fw, fh = rects[name]
            P = [np.array([dist - 0.0 * p[2] and 0 or p[0], p[1], p[2] + dist]) for p in pts]
            sp = [(W / 2 + f * q[0] / q[2], H * 0.52 + f * q[1] / q[2], q[2]) for q in P]
            for tri, uvs in (((0, 1, 2), ((0, 0), (1, 0), (0, 1))), ((1, 3, 2), ((1, 0), (1, 1), (0, 1)))):
                s = [sp[i] for i in tri]
                minx, maxx = max(0, int(min(q[0] for q in s))), min(W - 1, int(max(q[0] for q in s)) + 1)
                miny, maxy = max(0, int(min(q[1] for q in s))), min(H - 1, int(max(q[1] for q in s)) + 1)
                if minx > maxx or miny > maxy:
                    continue
                xs, ys = np.meshgrid(np.arange(minx, maxx + 1) + 0.5, np.arange(miny, maxy + 1) + 0.5)
                (x0, y0, z0), (x1, y1, z1), (x2, y2, z2) = s
                den = (y1 - y2) * (x0 - x2) + (x2 - x1) * (y0 - y2)
                if abs(den) < 1e-9:
                    continue
                l0 = ((y1 - y2) * (xs - x2) + (x2 - x1) * (ys - y2)) / den
                l1 = ((y2 - y0) * (xs - x2) + (x0 - x2) * (ys - y2)) / den
                l2 = 1 - l0 - l1
                inside = (l0 >= -1e-6) & (l1 >= -1e-6) & (l2 >= -1e-6)
                # перспективно-корректная интерполяция
                iw0, iw1, iw2 = l0 / z0, l1 / z1, l2 / z2
                isum = iw0 + iw1 + iw2
                z = 1.0 / np.where(isum == 0, 1e-9, isum)
                a0, a1, a2 = iw0 * z, iw1 * z, iw2 * z
                sub = zbuf[miny:maxy + 1, minx:maxx + 1]
                ok = inside & (z < sub)
                if not ok.any():
                    continue
                su = a0 * uvs[0][0] + a1 * uvs[1][0] + a2 * uvs[2][0]
                sv = a0 * uvs[0][1] + a1 * uvs[1][1] + a2 * uvs[2][1]
                tx = np.clip((u0 + su * fw).astype(int), 0, G.TEX_W - 1)
                ty = np.clip((v0 + sv * fh).astype(int), 0, G.TEX_H - 1)
                texel = tex[ty, tx]
                ok &= texel[..., 3] > 8
                col = np.clip(texel[..., :3] * shade, 0, 255)
                out[miny:maxy + 1, minx:maxx + 1][ok] = col[ok]
                sub[ok] = z[ok]
    return Image.fromarray(out.astype(np.uint8))


def sheet(variant, path, yaws=(-35, 35, 145, 215), pose=None, size=(430, 640)):
    G.pack()
    img = G.paint_variant(variant)
    tiles = [render(variant, img, yaw=y, size=size, pose=pose) for y in yaws]
    s = Image.new('RGB', (size[0] * len(tiles), size[1]))
    for i, t in enumerate(tiles):
        s.paste(t, (i * size[0], 0))
    s.save(path)


if __name__ == '__main__':
    v = sys.argv[1]
    path = sys.argv[2]
    yaws = [float(a) for a in sys.argv[3:]] or (-35, 35, 145, 215)
    sheet(v, path, yaws)
