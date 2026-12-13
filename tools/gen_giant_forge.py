"""Кузница великана 5x4x3 по концепту пользователя. Атлас - его собственный (tools/atlas/forge_atlas_1024.png,
8x8 плиток 16x16, увеличенный в 8 раз). Модель из боксов режется на ячейки (по одной модели на блок).
Запуск из корня репо: python3 tools/gen_giant_forge.py"""
import json, math, os
from PIL import Image

R = 'src/main/resources/assets/echoes/'
for d in ('models/block', 'textures/block', 'textures/item'):
    os.makedirs(R + d, exist_ok=True)

W, H, D = 5, 4, 3
ATLAS = 128
K = ATLAS / 16


def T(tile):                      # плитка повторяется по сетке 16 пикселей
    return (tile, 'r', None)


def F(tile, sub=None):            # плитка (или её кусок) растягивается на всю грань бокса
    return (tile, 'f', sub)


def B(x0, x1, y0, y1, z0, z1, side=None, top=None, front=None, back=None, left=None, right=None, bottom=None):
    s = {'front': front or side, 'back': back or side, 'left': left or side, 'right': right or side,
         'top': top or side, 'bottom': bottom or top or side}
    return (x0, x1, y0, y1, z0, z1, s)


def atlas_image():
    im = Image.open('tools/atlas/forge_atlas_1024.png').convert('RGBA')
    return im.resize((ATLAS, ATLAS), Image.NEAREST)


def origin(tile):
    return (tile % 8) * 16, (tile // 8) * 16


# зритель-вид -> грань модели (после зеркала по x)
FACE = {'front': 'north', 'back': 'south', 'right': 'west', 'left': 'east', 'top': 'up', 'bottom': 'down'}


def face_uv(face, lo, hi, box, spec):
    tile, mode, sub = spec
    tu, tv = origin(tile)
    su0, sv0, su1, sv1 = sub or (0, 0, 16, 16)
    if face in ('up', 'down'):
        a0, a1, b0, b1 = lo[0], hi[0], lo[2], hi[2]; A0, A1, B0, B1 = box[0], box[1], box[4], box[5]
    elif face in ('north', 'south'):
        a0, a1, b0, b1 = lo[0], hi[0], lo[1], hi[1]; A0, A1, B0, B1 = box[0], box[1], box[2], box[3]
    else:
        a0, a1, b0, b1 = lo[2], hi[2], lo[1], hi[1]; A0, A1, B0, B1 = box[4], box[5], box[2], box[3]
    if mode == 'r':
        ba, bb = 16 * math.floor(a0 / 16 + 1e-6), 16 * math.floor(b0 / 16 + 1e-6)
        u0, u1 = a0 - ba, a1 - ba
        if face in ('up', 'down'):
            v0, v1 = b0 - bb, b1 - bb
        else:
            v0, v1 = 16 - (b1 - bb), 16 - (b0 - bb)
        u0, u1, v0, v1 = tu + u0, tu + u1, tv + v0, tv + v1
    else:
        if face in ('north', 'east'):     # у этих граней левый край (по u) - это большая координата
            fu0, fu1 = (A1 - a1) / (A1 - A0), (A1 - a0) / (A1 - A0)
        else:
            fu0, fu1 = (a0 - A0) / (A1 - A0), (a1 - A0) / (A1 - A0)
        if face in ('up', 'down'):
            fv0, fv1 = (b0 - B0) / (B1 - B0), (b1 - B0) / (B1 - B0)
        else:
            fv0, fv1 = (B1 - b1) / (B1 - B0), (B1 - b0) / (B1 - B0)
        u0, u1 = tu + su0 + fu0 * (su1 - su0), tu + su0 + fu1 * (su1 - su0)
        v0, v1 = tv + sv0 + fv0 * (sv1 - sv0), tv + sv0 + fv1 * (sv1 - sv0)
    return [round(u0 / K, 4), round(v0 / K, 4), round(u1 / K, 4), round(v1 / K, 4)]


def cell_elements(boxes, size, cx, cy, cz):
    SX = size[0] * 16
    els = []
    o = (cx * 16, cy * 16, cz * 16)
    for b in boxes:
        # зеркало по x: модель смотрит на север, зритель видит +x слева
        m = (SX - b[1], SX - b[0], b[2], b[3], b[4], b[5])
        lo = [max(m[0], o[0]), max(m[2], o[1]), max(m[4], o[2])]
        hi = [min(m[1], o[0] + 16), min(m[3], o[1] + 16), min(m[5], o[2] + 16)]
        if any(hi[i] <= lo[i] for i in range(3)):
            continue
        faces = {}
        for vf, mf in FACE.items():
            spec = b[6][vf]
            if spec is None:
                continue
            faces[mf] = {'uv': face_uv(mf, lo, hi, m, spec), 'texture': '#t'}
        els.append({'from': [lo[i] - o[i] for i in range(3)], 'to': [hi[i] - o[i] for i in range(3)], 'faces': faces})
    return els


# ---------- плитки атласа пользователя ----------
PLATE0, BRACKET, VENT_GLOW, VENT, HATCH, GOLD_A, GOLD_B, PLATE7 = range(8)
DOOR, PANEL, LAVA_GRILLE, PIPE_CROSS = 8, 9, 10, 11
SEAM_A, PLATE_RIV, SEAM_H, SEAM_V = 12, 13, 14, 15
MESH_A, MESH_B = 16, 17
DARK_A, DARK_B = 18, 19
SEAM_C, MACHINE, TEE_A, TEE_B = 20, 21, 22, 23
GRID_A, GRID_B = 32, 33
PIPE_H, PIPE_ELBOW, MESH_WIN, PIPE_V2 = 36, 37, 38, 39
GRID_C = 40
BAR_FRAME, VENT_FRAME, PIPES_L = 44, 45, 46
WINDOW, GOLD_BARS, VALVE = 29, 30, 31

LAVA_SUB = (4, 9, 12, 14)          # кусок плитки двери: языки пламени (для раскалённой заготовки)


def corner(x, y, z, sx, sy, sz, left, bottom):
    """бронзовая угловая накладка 6x6x6 на куске плитки-кронштейна"""
    u = (0, 6) if left else (6, 0)
    v = (10, 16) if bottom else (0, 6)
    spec = F(BRACKET, (u[0], v[0], u[1], v[1]))
    return B(x, x + 6, y, y + 6, z, z + 6, side=spec, top=spec)


FORGE_BOXES = [
    # --- основание ---
    B(52, 80, 0, 16, 1, 48, side=T(PLATE0), top=T(GRID_A)),
    B(0, 52, 0, 16, 1, 44, side=T(PLATE0), top=T(GRID_A)),
    B(32, 48, 0, 16, 0, 1, front=T(VENT), side=T(PLATE0), top=T(PLATE0)),
    corner(0, 0, 0, 0, 0, 0, True, True), corner(74, 0, 0, 0, 0, 0, False, True),
    corner(0, 10, 0, 0, 0, 0, True, False), corner(74, 10, 0, 0, 0, 0, False, False),
    # медная труба вдоль задней стенки основания
    B(20, 44, 5, 11, 44, 48, side=F(PIPE_H, (0, 5, 16, 11)), top=F(PIPE_H, (0, 5, 16, 11))),
    B(14, 20, 3, 13, 44, 48, side=F(PIPE_H, (1, 5, 4, 11)), top=F(PIPE_H, (1, 5, 4, 11))),
    B(44, 50, 3, 13, 44, 48, side=F(PIPE_H, (12, 5, 15, 11)), top=F(PIPE_H, (12, 5, 15, 11))),
    # --- печь ---
    B(48, 79, 16, 48, 14, 47, side=T(GRID_C), top=T(DARK_A)),
    B(48, 52, 16, 48, 11, 14, side=T(SEAM_V), top=T(SEAM_V)),
    B(76, 80, 16, 48, 11, 14, side=T(SEAM_V), top=T(SEAM_V)),
    B(52, 56, 16, 32, 12, 14, front=T(PLATE_RIV), side=T(DARK_A), top=T(DARK_A)),
    B(72, 76, 16, 32, 12, 14, front=T(PLATE_RIV), side=T(DARK_A), top=T(DARK_A)),
    B(56, 72, 16, 32, 12, 14, front=F(DOOR), side=T(DARK_A), top=T(DARK_A)),
    B(52, 76, 32, 48, 12, 14, front=F(PANEL), side=T(DARK_A), top=T(DARK_A)),
    # правая стенка: перёд (z 16..32) и зад (z 32..48)
    B(79, 80, 32, 48, 16, 32, side=F(PIPE_ELBOW), top=T(DARK_A)),
    B(79, 80, 16, 32, 16, 32, side=F(PIPES_L), top=T(DARK_A)),
    B(79, 80, 32, 48, 32, 48, side=F(BAR_FRAME), top=T(DARK_A)),
    B(79, 80, 16, 32, 32, 48, side=F(LAVA_GRILLE), top=T(DARK_A)),
    # задняя стенка
    B(64, 80, 32, 48, 47, 48, side=F(TEE_A), top=T(DARK_A)), B(64, 80, 16, 32, 47, 48, side=F(TEE_B), top=T(DARK_A)),
    B(48, 64, 32, 48, 47, 48, side=F(GOLD_BARS), top=T(DARK_A)), B(48, 64, 16, 32, 47, 48, side=F(VENT_FRAME), top=T(DARK_A)),
    # верх: золотой пояс, ребристое кольцо, труба
    B(48, 80, 48, 52, 6, 48, side=T(GOLD_A), top=T(DARK_B)),
    B(52, 76, 52, 55, 22, 46, side=T(GOLD_B), top=T(DARK_B)),
    B(56, 72, 55, 64, 26, 42, side=T(DARK_A), top=T(MESH_A)),
    # --- горн и наковальня ---
    B(10, 38, 16, 32, 10, 38, side=T(SEAM_C), top=F(MESH_WIN)),
    B(16, 32, 16, 32, 9, 10, front=F(LAVA_GRILLE), side=T(DARK_A), top=T(DARK_A)),
    B(14, 34, 32, 36, 14, 34, side=T(GOLD_BARS), top=F(HATCH)),
    B(16, 18, 36, 40, 16, 18, side=T(DARK_A), top=T(DARK_A)), B(30, 32, 36, 40, 16, 18, side=T(DARK_A), top=T(DARK_A)),
    B(16, 18, 36, 40, 30, 32, side=T(DARK_A), top=T(DARK_A)), B(30, 32, 36, 40, 30, 32, side=T(DARK_A), top=T(DARK_A)),
    B(6, 44, 40, 48, 12, 36, side=T(DARK_B), top=T(PLATE7)),
    B(14, 36, 48, 50, 18, 30, side=F(DOOR, LAVA_SUB), top=F(DOOR, LAVA_SUB)),
    B(44, 48, 43, 48, 20, 25, side=F(PIPE_H, (0, 5, 16, 11)), top=F(PIPE_H, (0, 5, 16, 11))),
    B(38, 48, 20, 25, 24, 29, side=F(PIPE_H, (0, 5, 16, 11)), top=F(PIPE_H, (0, 5, 16, 11))),
]

# горн призыва 3x3x3 (в ячейке (1,0,1) стоит Сердце кузни)
FURNACE_BOXES = [
    B(0, 48, 0, 16, 1, 48, side=T(PLATE0), top=T(GRID_A)),
    B(16, 32, 0, 16, 0, 1, front=T(VENT), side=T(PLATE0), top=T(PLATE0)),
    B(2, 46, 16, 44, 6, 46, side=T(GRID_C), top=T(DARK_A)),
    B(0, 16, 16, 32, 4, 6, front=F(BAR_FRAME), side=T(DARK_A), top=T(DARK_A)),
    B(16, 32, 16, 32, 4, 6, front=F(DOOR), side=T(DARK_A), top=T(DARK_A)),
    B(32, 48, 16, 32, 4, 6, front=F(VENT_FRAME), side=T(DARK_A), top=T(DARK_A)),
    B(0, 16, 32, 44, 4, 6, front=T(PLATE_RIV), side=T(DARK_A), top=T(DARK_A)),
    B(16, 32, 32, 48, 4, 6, front=F(PANEL), side=T(DARK_A), top=T(DARK_A)),
    B(32, 48, 32, 44, 4, 6, front=T(PLATE_RIV), side=T(DARK_A), top=T(DARK_A)),
    B(0, 48, 44, 48, 6, 48, side=T(GOLD_A), top=T(DARK_B)),
]


def build():
    atlas_image().save(R + 'textures/block/giant_forge.png')
    for f in os.listdir(R + 'models/block'):
        if f.startswith('forge_part_'):
            os.remove(R + 'models/block/' + f)
    parts = {}
    for cz in range(D):
        for cy in range(H):
            for cx in range(W):
                els = cell_elements(FORGE_BOXES, (W, H, D), cx, cy, cz)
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
    json.dump(sorted(parts), open('tools/giant_forge_parts.json', 'w'))
    return parts


def icon():
    tu, tv = origin(DOOR)
    atlas_image().crop((tu, tv, tu + 16, tv + 16)).save(R + 'textures/item/architect_forge.png')
    json.dump({'parent': 'minecraft:item/generated', 'textures': {'layer0': 'echoes:item/architect_forge'}},
              open(R + 'models/item/architect_forge.json', 'w'))


if __name__ == '__main__':
    p = build()
    icon()
    print('parts', len(p))
