"""Огромная кузница великана 5x4x3 блока: модель из боксов режется на ячейки (по одной модели на блок).
Запуск из корня репо: python3 tools/gen_giant_forge.py"""
import json, math, os
from PIL import Image, ImageDraw

R = 'src/main/resources/assets/echoes/'
os.makedirs(R + 'models/block', exist_ok=True)
os.makedirs(R + 'textures/block', exist_ok=True)
os.makedirs(R + 'textures/item', exist_ok=True)

K = (16, 14, 20); S1 = (40, 42, 54); S2 = (66, 70, 86); S3 = (104, 110, 130); S4 = (150, 156, 176)
R1 = (120, 24, 24); R2 = (200, 50, 30); O = (255, 140, 40); OH = (255, 205, 100)
G = (220, 170, 60); GD = (150, 110, 40); GL = (245, 215, 120)
W, H, D = 5, 4, 3
SX, SY, SZ = W * 16, H * 16, D * 16

# ---------- плитки 16x16, атлас 64x64 ----------
MATS = ['plinth', 'steel_dark', 'steel_light', 'plate', 'gold', 'fire', 'anvil_top', 'ember', 'wood', 'chimney']


def tile(name):
    t = Image.new('RGBA', (16, 16))
    p = t.putpixel

    def fill(c):
        for y in range(16):
            for x in range(16):
                p((x, y), c + (255,))

    def rect(x0, y0, x1, y1, c):
        for y in range(y0, y1 + 1):
            for x in range(x0, x1 + 1):
                p((x, y), c + (255,))

    if name == 'plinth':
        fill(S1)
        rect(0, 0, 15, 0, S2); rect(0, 15, 15, 15, K); rect(0, 0, 0, 15, K); rect(15, 0, 15, 15, K)
        rect(1, 2, 14, 2, GD); rect(1, 13, 14, 13, GD)
        rect(2, 7, 13, 7, R2); rect(2, 8, 13, 8, R1)
        for (x, y) in ((2, 4), (13, 4), (2, 11), (13, 11)):
            p((x, y), S3 + (255,))
    elif name == 'steel_dark':
        fill(S1)
        for o in (0, 8):
            rect(0, o, 15, o, S2)
            rect(7, 0, 7, 15, K) if o == 0 else None
        rect(0, 7, 15, 7, K); rect(0, 15, 15, 15, K); rect(15, 0, 15, 15, K)
        for (x, y) in ((1, 2), (5, 2), (9, 2), (13, 2), (1, 10), (5, 10), (9, 10), (13, 10)):
            p((x, y), S3 + (255,))
    elif name == 'steel_light':
        fill(S3)
        rect(0, 0, 15, 0, S4); rect(0, 8, 15, 8, S4)
        rect(0, 7, 15, 7, S2); rect(0, 15, 15, 15, S2); rect(7, 0, 7, 15, S2); rect(15, 0, 15, 15, S2)
        for (x, y) in ((2, 3), (11, 3), (2, 11), (11, 11)):
            p((x, y), S4 + (255,)); p((x + 1, y), S2 + (255,))
    elif name == 'plate':
        fill(S2)
        rect(0, 0, 15, 0, K); rect(0, 15, 15, 15, K); rect(0, 0, 0, 15, K); rect(15, 0, 15, 15, K)
        rect(1, 1, 14, 1, S3); rect(1, 1, 1, 14, S3); rect(1, 14, 14, 14, S1); rect(14, 1, 14, 14, S1)
        rect(4, 7, 11, 7, R1); rect(4, 8, 11, 8, R2)
        for (x, y) in ((3, 3), (12, 3), (3, 12), (12, 12)):
            p((x, y), S4 + (255,))
    elif name == 'gold':
        fill(G)
        for y in range(16):
            for x in range(16):
                if y % 4 == 0: p((x, y), GD + (255,))
                elif y % 4 == 1: p((x, y), GL + (255,))
        rect(0, 0, 0, 15, GD); rect(15, 0, 15, 15, GD)
    elif name == 'fire':
        fill(K)
        for y in range(16):
            for x in range(16):
                c = K
                if y >= 5: c = R1
                if y >= 8 and (x + y) % 5 != 0: c = R2
                if y >= 11 and (x * 3 + y) % 4 != 0: c = O
                if y >= 14: c = OH
                p((x, y), c + (255,))
        for x in (1, 5, 9, 13):
            rect(x, 0, x, 15, GD)
    elif name == 'anvil_top':
        fill(S4)
        rect(0, 0, 15, 0, S3); rect(0, 15, 15, 15, S3); rect(0, 0, 0, 15, S3); rect(15, 0, 15, 15, S3)
        rect(2, 7, 13, 8, R2); rect(2, 6, 13, 6, R1); rect(2, 9, 13, 9, R1)
        for x in range(3, 13, 3):
            p((x, 7), OH + (255,))
    elif name == 'ember':
        fill(O)
        for y in range(16):
            for x in range(16):
                if y % 4 == 0: p((x, y), R2 + (255,))
                elif (x + y * 3) % 7 == 0: p((x, y), OH + (255,))
    elif name == 'wood':
        fill((92, 60, 36))
        for y in range(16):
            for x in range(16):
                if y % 4 == 0: p((x, y), (60, 38, 22, 255))
                elif y % 4 == 1: p((x, y), (116, 78, 46, 255))
    elif name == 'chimney':
        fill(S1)
        for row in range(4):
            y = row * 4
            rect(0, y, 15, y, K)
            off = 4 if row % 2 else 0
            for x in range(off, 16, 8):
                rect(x, y, x, y + 3, K)
            rect(0, y + 1, 15, y + 1, S2)
    return t


def atlas():
    a = Image.new('RGBA', (64, 64))
    for i, m in enumerate(MATS):
        a.paste(tile(m), ((i % 4) * 16, (i // 4) * 16))
    a.save(R + 'textures/block/giant_forge.png')


def tile_origin(m):
    i = MATS.index(m)
    return (i % 4) * 16, (i // 4) * 16


# ---------- модель: боксы в системе «зритель спереди»: vx слева направо, y вверх, z вглубь ----------
BOXES = [
    # (vx0, vx1, y0, y1, z0, z1, сторона, верх)
    (0, 80, 0, 14, 0, 48, 'plinth', 'steel_dark'),
    (48, 80, 14, 44, 8, 48, 'plate', 'steel_dark'),
    (48, 54, 14, 44, 0, 8, 'plate', 'steel_dark'),
    (74, 80, 14, 44, 0, 8, 'plate', 'steel_dark'),
    (54, 74, 14, 20, 0, 8, 'plate', 'steel_dark'),
    (54, 74, 38, 44, 0, 8, 'gold', 'gold'),
    (54, 74, 20, 38, 5, 7, 'fire', 'fire'),
    (56, 72, 44, 64, 26, 42, 'chimney', 'chimney'),
    (54, 74, 60, 64, 24, 44, 'steel_light', 'steel_dark'),
    (6, 38, 14, 22, 10, 38, 'steel_light', 'steel_dark'),
    (14, 30, 22, 32, 16, 32, 'steel_dark', 'steel_dark'),
    (6, 44, 32, 40, 8, 40, 'steel_light', 'anvil_top'),
    (2, 6, 32, 38, 16, 32, 'steel_light', 'steel_dark'),
    (0, 2, 33, 36, 20, 28, 'steel_light', 'steel_light'),
    (14, 32, 40, 42, 20, 28, 'ember', 'ember'),
    (50, 72, 44, 47, 10, 13, 'wood', 'wood'),
    (70, 80, 44, 52, 6, 18, 'steel_light', 'steel_dark'),
]
# модель смотрит на север (перед на -z), зритель с севера видит +x слева: зеркалим vx
BOX = [(SX - b[1], SX - b[0], b[2], b[3], b[4], b[5], b[6], b[7]) for b in BOXES]
# после зеркала перед остаётся z=0 (север)


def face_uv(face, lo, hi, mat):
    """лоскут плитки под грань; фаза плитки совпадает с сеткой 16 пикселей"""
    tu, tv = tile_origin(mat)
    if face in ('up', 'down'):
        a0, a1, b0, b1 = lo[0], hi[0], lo[2], hi[2]
    elif face in ('north', 'south'):
        a0, a1, b0, b1 = lo[0], hi[0], lo[1], hi[1]
    else:
        a0, a1, b0, b1 = lo[2], hi[2], lo[1], hi[1]
    ba, bb = 16 * math.floor(a0 / 16 + 1e-6), 16 * math.floor(b0 / 16 + 1e-6)
    u0, u1 = a0 - ba, a1 - ba
    if face in ('up', 'down'):
        v0, v1 = b0 - bb, b1 - bb
    else:
        v0, v1 = 16 - (b1 - bb), 16 - (b0 - bb)
    return [(tu + u0) / 4, (tv + v0) / 4, (tu + u1) / 4, (tv + v1) / 4]


def cell_elements(cx, cy, cz):
    els = []
    o = (cx * 16, cy * 16, cz * 16)
    for b in BOX:
        lo = [max(b[0], o[0]), max(b[2], o[1]), max(b[4], o[2])]
        hi = [min(b[1], o[0] + 16), min(b[3], o[1] + 16), min(b[5], o[2] + 16)]
        if any(hi[i] <= lo[i] for i in range(3)):
            continue
        faces = {}
        for f in ('north', 'south', 'east', 'west', 'up', 'down'):
            mat = b[7] if f == 'up' else b[6]
            faces[f] = {'uv': [round(v, 4) for v in face_uv(f, lo, hi, mat)], 'texture': '#t'}
        els.append({'from': [lo[i] - o[i] for i in range(3)], 'to': [hi[i] - o[i] for i in range(3)], 'faces': faces})
    return els


def build():
    atlas()
    parts = {}
    for cz in range(D):
        for cy in range(H):
            for cx in range(W):
                els = cell_elements(cx, cy, cz)
                if not els:
                    continue
                idx = cx + W * (cy + H * cz)
                parts[idx] = els
                json.dump({'textures': {'t': 'echoes:block/giant_forge', 'particle': 'echoes:block/giant_forge'},
                           'elements': els}, open(R + 'models/block/forge_part_%d.json' % idx, 'w'))
    variants = {}
    for idx in parts:
        for i, face in enumerate(('north', 'east', 'south', 'west')):
            v = {'model': 'echoes:block/forge_part_%d' % idx}
            if i:
                v['y'] = 90 * i
            variants['facing=%s,part=%d' % (face, idx)] = v
    json.dump({'variants': variants}, open(R + 'blockstates/architect_forge.json', 'w'))
    for old in (R + 'models/block/architect_forge.json', R + 'textures/block/forge_anvil.png'):
        if os.path.exists(old):
            os.remove(old)
    json.dump(sorted(parts), open('tools/giant_forge_parts.json', 'w'))
    return parts


def icon():
    im = Image.new('RGBA', (16, 16))
    d = ImageDraw.Draw(im)
    d.rectangle([2, 12, 13, 13], fill=S1 + (255,)); d.rectangle([3, 9, 12, 11], fill=S2 + (255,))
    d.rectangle([5, 7, 10, 9], fill=S1 + (255,)); d.rectangle([1, 4, 12, 6], fill=S4 + (255,))
    d.polygon([(0, 4), (1, 4), (1, 6)], fill=S3 + (255,)); d.rectangle([2, 4, 11, 4], fill=GL + (255,))
    d.rectangle([4, 5, 9, 5], fill=R2 + (255,)); d.rectangle([2, 13, 13, 13], fill=GD + (255,))
    d.rectangle([9, 1, 13, 3], fill=O + (255,)); d.rectangle([10, 2, 12, 3], fill=OH + (255,))
    im.save(R + 'textures/item/architect_forge.png')
    json.dump({'parent': 'minecraft:item/generated', 'textures': {'layer0': 'echoes:item/architect_forge'}},
              open(R + 'models/item/architect_forge.json', 'w'))


def preview(parts):
    a = Image.open(R + 'textures/block/giant_forge.png').convert('RGB')
    S = 6
    out = Image.new('RGB', (SX * S + 40, SY * S + 40), (22, 18, 26))
    px = out.load(); ap = a.load()
    # вид спереди: от дальних к ближним по z0
    for b in sorted(BOXES, key=lambda b: -b[4]):
        # (в preview используем координаты зрителя напрямую)
        for x in range(b[0] * S, b[1] * S):
            for y in range(b[2] * S, b[3] * S):
                tu, tv = tile_origin(b[6])
                u = int(x / S) % 16
                v = 15 - int(y / S) % 16
                px[20 + x, 20 + SY * S - 1 - y] = ap[tu + u, tv + v]
    out.save('docs/giant_forge_preview.png')


if __name__ == '__main__':
    p = build()
    icon()
    preview(p)
    print('parts', len(p))
