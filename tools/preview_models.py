"""Рендер настоящих сгенерированных моделей (forge_part_*.json / furnace_part_*.json) с четырёх сторон и сверху,
по тем же правилам UV, что у Minecraft. python3 tools/preview_models.py forge out.png"""
import json, sys
import numpy as np
from PIL import Image

R = 'src/main/resources/assets/echoes/'


def load(kind):
    if kind == 'forge':
        W, H, D = 5, 4, 3
        pre = 'forge_part_'
    else:
        W, H, D = 3, 3, 3
        pre = 'furnace_part_'
    els = []
    for cz in range(D):
        for cy in range(H):
            for cx in range(W):
                idx = cx + W * (cy + H * cz)
                try:
                    m = json.load(open(R + 'models/block/%s%d.json' % (pre, idx)))
                except FileNotFoundError:
                    continue
                for e in m['elements']:
                    els.append(({'from': [e['from'][i] + (cx, cy, cz)[i] * 16 for i in range(3)],
                                 'to': [e['to'][i] + (cx, cy, cz)[i] * 16 for i in range(3)],
                                 'faces': e['faces']}))
    return els, (W * 16, H * 16, D * 16)


def render(els, size, view, atlas, S=8, bg=(70, 70, 70)):
    SX, SY, SZ = size
    A = np.array(atlas.convert('RGB'))
    ah = atlas.width / 16.0
    if view in ('north', 'south'):
        wpx, hpx = SX, SY
    elif view in ('east', 'west'):
        wpx, hpx = SZ, SY
    else:
        wpx, hpx = SX, SZ
    img = np.zeros((hpx * S, wpx * S, 3), np.uint8); img[:] = bg
    zbuf = np.full((hpx * S, wpx * S), 1e9)
    shade = {'north': 0.92, 'south': 0.92, 'east': 0.75, 'west': 0.75, 'up': 1.0}
    for e in els:
        f0, t0 = e['from'], e['to']
        for fname, face in e['faces'].items():
            if fname != ('up' if view == 'top' else view):
                continue
            u0, v0, u1, v1 = face['uv']
            # диапазоны по осям экрана и обратное отображение в (tu, tv)
            if fname == 'north':      # z = from.z ; u: x от to.x к from.x
                sx0, sx1 = f0[0], t0[0]; sy0, sy1 = f0[1], t0[1]; depth = f0[2]
            elif fname == 'south':
                sx0, sx1 = f0[0], t0[0]; sy0, sy1 = f0[1], t0[1]; depth = -t0[2]
            elif fname == 'east':     # x = to.x ; u по z от to.z к from.z
                sx0, sx1 = f0[2], t0[2]; sy0, sy1 = f0[1], t0[1]; depth = -t0[0]
            elif fname == 'west':
                sx0, sx1 = f0[2], t0[2]; sy0, sy1 = f0[1], t0[1]; depth = f0[0]
            else:                     # up: x вправо, z вниз (север сверху)
                sx0, sx1 = f0[0], t0[0]; sy0, sy1 = f0[2], t0[2]; depth = -t0[1]
            # экранные координаты (px = unit * S)
            if view == 'north':
                X0, X1 = SX - sx1, SX - sx0
            elif view == 'south':
                X0, X1 = sx0, sx1
            elif view == 'east':
                X0, X1 = SZ - sx1, SZ - sx0
            elif view == 'west':
                X0, X1 = sx0, sx1
            else:
                X0, X1 = sx0, sx1
            if view == 'top':
                Y0, Y1 = sy0, sy1
            else:
                Y0, Y1 = SY - sy1, SY - sy0
            xs = np.arange(int(X0 * S), int(X1 * S))
            ys = np.arange(int(Y0 * S), int(Y1 * S))
            if len(xs) == 0 or len(ys) == 0:
                continue
            fx = (xs + 0.5 - X0 * S) / ((X1 - X0) * S)
            fy = (ys + 0.5 - Y0 * S) / ((Y1 - Y0) * S)
            # fx растёт вправо на экране; u: для north u растёт вправо на экране (x убывает) -> прямое
            if fname in ('north', 'east', 'south', 'west', 'up'):
                fu = fx
                if fname == 'south' or fname == 'west' or fname == 'up':
                    fu = fx
                # north: экран вправо = -x, u растёт с убыванием x -> вправо ✓; east: вправо = -z, u растёт с убыванием z ✓
                # south: вправо = +x, u растёт с x ✓; west: вправо = +z ✓; up: вправо = +x ✓
            fv = fy
            U = u0 + (u1 - u0) * fu
            V = v0 + (v1 - v0) * fv
            px = np.clip((U * ah).astype(int), 0, atlas.width - 1)
            py = np.clip((V * ah).astype(int), 0, atlas.height - 1)
            col = A[py[:, None], px[None, :]] if False else A[np.ix_(py, px)]
            col = (col * shade[fname]).astype(np.uint8)
            sub = zbuf[np.ix_(ys.clip(0, img.shape[0] - 1), xs.clip(0, img.shape[1] - 1))]
            ok = depth < sub
            yy, xx = np.meshgrid(ys.clip(0, img.shape[0] - 1), xs.clip(0, img.shape[1] - 1), indexing='ij')
            img[yy[ok], xx[ok]] = col[ok]
            zbuf[yy[ok], xx[ok]] = depth
    return Image.fromarray(img)


if __name__ == '__main__':
    kind, out = sys.argv[1], sys.argv[2]
    els, size = load(kind)
    atlas = Image.open(R + 'textures/block/giant_forge.png')
    S = 6 if kind == 'forge' else 9
    views = [render(els, size, v, atlas, S) for v in ('north', 'south', 'east', 'west', 'top')]
    labels = ['FRONT', 'BACK', 'RIGHT', 'LEFT', 'TOP']
    from PIL import ImageDraw
    W = max(v.width for v in views); H = max(v.height for v in views)
    sheet = Image.new('RGB', (W * 3 + 40, H * 2 + 30), (50, 50, 50))
    for i, (v, l) in enumerate(zip(views, labels)):
        x = 10 + (i % 3) * (W + 10); y = 10 + (i // 3) * (H + 10)
        sheet.paste(v, (x, y)); ImageDraw.Draw(sheet).text((x + 4, y + 4), l, fill=(255, 255, 255))
    sheet.save(out)
