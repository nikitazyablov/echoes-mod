#!/usr/bin/env python3
"""Концепт деревни-убежища «Окопы»: схема из блоков + изометрический рендер и план.
Схема (build_world) потом станет чертежом для постройки в игре.
Запуск из корня: python3 tools/village_concept.py <папка вывода>
"""
import math
import os
import random
import sys

from PIL import Image, ImageDraw, ImageFilter, ImageFont

N = 56                 # сторона участка
SURF = 2               # верхний блок земли (y), стройки начинаются с SURF + 1
CX, CZ = 28, 30        # центр площади

COL = {
    'grass': (96, 128, 66), 'dirt': (112, 82, 58), 'path': (156, 132, 98), 'cobble': (122, 122, 126),
    'stone': (136, 136, 142), 'stone_d': (86, 86, 96), 'plank': (160, 122, 78), 'plank_d': (100, 74, 50),
    'log': (84, 62, 40), 'hay': (206, 176, 74), 'wool_p': (126, 62, 168), 'wool_c': (214, 204, 184),
    'wool_r': (150, 52, 52), 'glass': (58, 70, 92), 'obsidian': (30, 22, 46), 'coal': (36, 36, 40),
    'iron': (74, 74, 84), 'farmland': (92, 62, 42), 'water': (62, 104, 176), 'leaves': (38, 78, 54),
    'roof_d': (78, 58, 48), 'roof_s': (66, 72, 90), 'roof_w': (164, 114, 68), 'sand': (178, 152, 106),
    'wheat': (206, 184, 72), 'fence': (110, 80, 52),
    # светящиеся
    'lantern': (255, 190, 90), 'soul': (110, 205, 255), 'forge': (255, 122, 34), 'crystal': (176, 96, 255),
    'win': (255, 206, 120),
    # средневековый стиль
    'plaster_w': (226, 216, 194), 'plaster_b': (126, 150, 190), 'plaster_p': (214, 166, 160), 'plaster_y': (224, 202, 142),
    'terra': (178, 96, 66), 'terra_d': (150, 78, 56), 'slate_p': (96, 82, 128), 'slate_pd': (76, 64, 106),
    'roof_wd': (136, 94, 58), 'barrel': (118, 82, 48), 'moss': (64, 112, 52),
    'flower_r': (214, 60, 60), 'flower_y': (236, 206, 70), 'flower_b': (110, 130, 230), 'flower_w': (236, 236, 240),
    'sp_plank': (116, 86, 54), 'ok_plank': (172, 134, 82), 'wool_t': (40, 150, 140), 'wool_o': (232, 132, 42), 'chimney': (150, 148, 150),
}
COL.update({'ash': (92, 90, 92), 'char': (38, 32, 32), 'char_l': (62, 52, 48), 'smoke': (44, 42, 46), 'fire': (255, 110, 30), 'fire_y': (255, 190, 70)})
EMIT = {'fire', 'fire_y', 'lantern', 'soul', 'forge', 'crystal', 'win'}
SHAPE = {'fire': (0.15, 0.85), 'fire_y': (0.3, 0.6), 'smoke': (0.2, 0.9), 'flower_r': (0.25, 0.55), 'flower_y': (0.25, 0.55), 'flower_b': (0.25, 0.55), 'flower_w': (0.25, 0.55),
         'wheat': (0.0, 0.6), 'fence': (0.36, 1.0), 'lantern': (0.28, 0.6), 'soul': (0.28, 0.6)}

W = {}   # (x, y, z) -> имя блока


def put(x, y, z, name):
    if name is not None and 0 <= x < N and 0 <= z < N:
        W[(x, y, z)] = name


def fill(x0, y0, z0, x1, y1, z1, name):
    for x in range(x0, x1 + 1):
        for y in range(y0, y1 + 1):
            for z in range(z0, z1 + 1):
                put(x, y, z, name)


def dist(x, z):
    return math.hypot(x - CX, z - CZ)


def roof(x0, z0, w, d, y, name, axis='x', over=1):
    """Ступенчатая двускатная крыша. axis — вдоль какой оси идёт конёк."""
    if axis == 'x':
        for i in range((d + 2 * over + 1) // 2):
            for x in range(x0 - over, x0 + w + over):
                put(x, y + i, z0 - over + i, name)
                put(x, y + i, z0 + d + over - 1 - i, name)
        mid = z0 - over + (d + 2 * over - 1) // 2
        for x in range(x0 - over, x0 + w + over):
            put(x, y + (d + 2 * over - 1) // 2, mid, name)
    else:
        for i in range((w + 2 * over + 1) // 2):
            for z in range(z0 - over, z0 + d + over):
                put(x0 - over + i, y + i, z, name)
                put(x0 + w + over - 1 - i, y + i, z, name)
        mid = x0 - over + (w + 2 * over - 1) // 2
        for z in range(z0 - over, z0 + d + over):
            put(mid, y + (w + 2 * over - 1) // 2, z, name)


def walls(x0, z0, w, d, y, h, name, door=None, windows=True, win_lit=0.3, rnd=None):
    rnd = rnd or random.Random(1)
    for x in range(x0, x0 + w):
        for z in range(z0, z0 + d):
            if x in (x0, x0 + w - 1) or z in (z0, z0 + d - 1):
                for yy in range(y, y + h):
                    put(x, yy, z, name if yy > y or name != 'stone' else 'stone')
    # углы брёвнами
    for (x, z) in ((x0, z0), (x0 + w - 1, z0), (x0, z0 + d - 1), (x0 + w - 1, z0 + d - 1)):
        for yy in range(y, y + h):
            put(x, yy, z, 'log')
    if windows:
        for x in range(x0 + 2, x0 + w - 2, 3):
            for z in (z0, z0 + d - 1):
                put(x, y + 1, z, 'win' if rnd.random() < win_lit else 'glass')
        for z in range(z0 + 2, z0 + d - 2, 3):
            for x in (x0, x0 + w - 1):
                put(x, y + 1, z, 'win' if rnd.random() < win_lit else 'glass')
    if door:
        dx, dz = door
        for yy in (y, y + 1):
            W.pop((dx, yy, dz), None)
        put(dx, y + 2, dz, 'plank_d')


def lamp(x, z, kind='lantern', h=2):
    for i in range(h):
        put(x, SURF + 1 + i, z, 'fence')
    put(x, SURF + 1 + h, z, kind)


def tree(x, z, rnd):
    h = rnd.randint(5, 7)
    for i in range(h):
        put(x, SURF + 1 + i, z, 'log')
    for layer, r in enumerate((2, 2, 1, 1, 0)):
        yy = SURF + 3 + layer * 1
        if yy > SURF + h + 1:
            break
        for dx in range(-r, r + 1):
            for dz in range(-r, r + 1):
                if abs(dx) + abs(dz) <= r + 1 and (x + dx, yy, z + dz) not in W:
                    put(x + dx, yy, z + dz, 'leaves')
    put(x, SURF + h + 1, z, 'leaves')


def build_world():
    rnd = random.Random(7)
    W.clear()
    # --- земля и окопы
    for x in range(N):
        for z in range(N):
            d = dist(x, z)
            ring = 10.2 <= d <= 12.7
            bridge = ring and (abs(x - CX) <= 1 or abs(z - CZ) <= 1)
            top = 0 if ring and not bridge else SURF
            for y in range(top + 1):
                W[(x, y, z)] = 'dirt'
            if top == SURF:
                W[(x, SURF, z)] = 'grass' if rnd.random() > 0.08 else 'dirt'
            if ring and not bridge:
                W[(x, 0, z)] = 'plank'
            if bridge:
                W[(x, SURF, z)] = 'plank'
    # крытые участки окопа (тёмные настилы) и мешки с песком по краям
    for x in range(N):
        for z in range(N):
            d = dist(x, z)
            if 10.2 <= d <= 12.7 and not (abs(x - CX) <= 1 or abs(z - CZ) <= 1):
                ang = math.degrees(math.atan2(z - CZ, x - CX)) % 360
                if 25 < ang < 65 or 205 < ang < 245:
                    put(x, SURF, z, 'plank_d')
                    if (x + z) % 5 == 0:
                        put(x, SURF + 1, z, 'lantern')
            if 12.7 < d <= 13.5 and rnd.random() < 0.45 and not (abs(x - CX) <= 2 or abs(z - CZ) <= 2):
                put(x, SURF + 1, z, 'sand')
            if 9.5 <= d < 10.2 and rnd.random() < 0.35 and not (abs(x - CX) <= 2 or abs(z - CZ) <= 2):
                put(x, SURF + 1, z, 'sand')
    # --- площадь
    for x in range(N):
        for z in range(N):
            d = dist(x, z)
            if d <= 7.2:
                W[(x, SURF, z)] = 'stone_d' if 3.6 <= d <= 4.3 else ('stone' if rnd.random() < 0.5 else 'cobble')
    # монумент с осколком
    fill(CX - 1, SURF + 1, CZ - 1, CX + 1, SURF + 1, CZ + 1, 'obsidian')
    fill(CX, SURF + 2, CZ, CX, SURF + 3, CZ, 'obsidian')
    for i, y in enumerate(range(SURF + 4, SURF + 9)):
        put(CX, y, CZ, 'crystal')
    for dx, dz in ((1, 0), (-1, 0), (0, 1), (0, -1)):
        put(CX + dx, SURF + 5, CZ + dz, 'crystal')
    put(CX, SURF + 9, CZ, 'crystal')
    for dx, dz in ((-1, -1), (1, -1), (-1, 1), (1, 1)):
        put(CX + dx * 2, SURF + 1, CZ + dz * 2, 'soul')
    # --- тропа от ворот к площади
    for z in range(37, 52):
        for x in (27, 28, 29):
            W[(x, SURF, z)] = 'path' if rnd.random() < 0.8 else 'cobble'
    # --- частокол
    for x in range(3, 53):
        for z in range(3, 52):
            if x in (3, 52) or z in (3, 51):
                if z == 51 and 25 <= x <= 31:
                    continue
                for y in range(SURF + 1, SURF + 4):
                    put(x, y, z, 'log')
                if (x + z) % 2 == 0:
                    put(x, SURF + 4, z, 'log')
    # угловые вышки
    for (tx, tz) in ((3, 3), (52, 3), (3, 51), (52, 51)):
        for y in range(SURF + 1, SURF + 6):
            put(tx, y, tz, 'log')
        fill(tx - 1, SURF + 6, tz - 1, tx + 1, SURF + 6, tz + 1, 'plank')
        put(tx, SURF + 7, tz, 'lantern')
    # --- ворота и пост Часового
    for (gx0) in (22, 30):
        for x in (gx0, gx0 + 2):
            for z in (49, 51):
                for y in range(SURF + 1, SURF + 7):
                    put(x, y, z, 'log')
        fill(gx0 - 1, SURF + 7, 48, gx0 + 3, SURF + 7, 52, 'plank')
        fill(gx0, SURF + 8, 49, gx0 + 2, SURF + 8, 51, 'roof_s')
        fill(gx0 + 1, SURF + 9, 50, gx0 + 1, SURF + 9, 50, 'roof_s')
        for x in (gx0 - 1, gx0 + 3):
            put(x, SURF + 8, 48, 'fence')
            put(x, SURF + 8, 52, 'fence')
        put(gx0 + 1, SURF + 5, 52, 'lantern')
    fill(24, SURF + 6, 51, 30, SURF + 6, 51, 'log')          # перекладина
    for bx in (26, 28, 30 - 0):
        if bx in (26, 28):
            for y in (SURF + 3, SURF + 4, SURF + 5):
                put(bx, y, 51, 'wool_p')
    # --- архив Старца
    hx0, hz0, hw, hd = 20, 6, 17, 11
    walls(hx0, hz0, hw, hd, SURF + 1, 4, 'stone', door=(28, hz0 + hd - 1), win_lit=0.5, rnd=rnd)
    for x in range(hx0 + 1, hx0 + hw - 1):
        for z in range(hz0 + 1, hz0 + hd - 1):
            put(x, SURF + 1, z, 'plank')
    for x in range(hx0, hx0 + hw):
        for z in range(hz0, hz0 + hd):
            if x in (hx0, hx0 + hw - 1) or z in (hz0, hz0 + hd - 1):
                put(x, SURF + 5, z, 'plank_d')
    roof(hx0, hz0, hw, hd, SURF + 6, 'roof_d', 'x', over=1)
    for y in range(SURF + 6, SURF + 11):
        put(hx0 + 3, y, hz0 + 3, 'stone')
    put(hx0 + 3, SURF + 11, hz0 + 3, 'stone_d')
    for x in (27, 29):
        put(x, SURF + 1, hz0 + hd, 'stone')
    fill(26, SURF, hz0 + hd, 30, SURF, hz0 + hd + 1, 'stone')
    lamp(26, hz0 + hd + 1)
    lamp(30, hz0 + hd + 1)
    put(CX, SURF + 5, hz0 + hd, 'soul')
    # --- кузница
    sx0, sz0, sw, sd = 41, 21, 10, 10
    for (px, pz) in ((sx0, sz0), (sx0 + sw - 1, sz0), (sx0, sz0 + sd - 1), (sx0 + sw - 1, sz0 + sd - 1)):
        for y in range(SURF + 1, SURF + 5):
            put(px, y, pz, 'log')
    for x in range(sx0, sx0 + sw):
        for z in range(sz0, sz0 + sd):
            W[(x, SURF, z)] = 'cobble' if (x + z) % 3 else 'stone'
    for z in range(sz0 + 1, sz0 + sd - 1):
        for y in range(SURF + 1, SURF + 4):
            put(sx0 + sw - 1, y, z, 'plank_d')
    for x in range(sx0 + 1, sx0 + sw - 1):
        for y in range(SURF + 1, SURF + 4):
            put(x, y, sz0, 'plank_d')
    roof(sx0, sz0, sw, sd, SURF + 5, 'roof_w', 'z', over=1)
    # горн
    fill(sx0 + 5, SURF + 1, sz0 + 1, sx0 + 8, SURF + 2, sz0 + 2, 'stone')
    fill(sx0 + 6, SURF + 2, sz0 + 1, sx0 + 7, SURF + 2, sz0 + 2, 'forge')
    for y in range(SURF + 3, SURF + 12):
        put(sx0 + 7, y, sz0 + 1, 'stone')
    put(sx0 + 7, SURF + 12, sz0 + 1, 'stone_d')
    put(sx0 + 3, SURF + 1, sz0 + 3, 'iron')
    put(sx0 + 3, SURF + 2, sz0 + 3, 'iron')
    fill(sx0 + 1, SURF + 1, sz0 + 6, sx0 + 2, SURF + 1, sz0 + 7, 'coal')
    fill(sx0 + 5, SURF + 1, sz0 + 6, sx0 + 7, SURF + 1, sz0 + 6, 'water')
    put(sx0 + 2, SURF + 1, sz0 + 2, 'forge')
    lamp(sx0 - 1, sz0 + 4)
    lamp(sx0 - 1, sz0 + 8, 'forge')
    # --- дома
    houses = [(7, 9, 6, 6, 'roof_d'), (7, 31, 6, 6, 'roof_s'), (14, 40, 7, 5, 'roof_w'),
              (40, 38, 6, 6, 'roof_d'), (42, 11, 6, 6, 'roof_s')]
    for (x0, z0, w, d, rc) in houses:
        cxh, czh = x0 + w / 2, z0 + d / 2
        dx, dz = CX - cxh, CZ - czh
        if abs(dx) > abs(dz):
            door = (x0 + w - 1 if dx > 0 else x0, z0 + d // 2)
        else:
            door = (x0 + w // 2, z0 + d - 1 if dz > 0 else z0)
        for x in range(x0, x0 + w):
            for z in range(z0, z0 + d):
                W[(x, SURF, z)] = 'plank'
        walls(x0, z0, w, d, SURF + 1, 3, 'plank_d' if rc != 'roof_s' else 'stone', door=door, rnd=rnd)
        roof(x0, z0, w, d, SURF + 4, rc, 'x' if w >= d else 'z', over=1)
        if door[0] in (x0, x0 + w - 1):
            lamp(door[0] + (1 if door[0] > x0 else -1) * 1, door[1] + 1)
        else:
            lamp(door[0] + 1, door[1] + (1 if door[1] > z0 else -1) * 1)
    # --- огород
    for z in range(18, 27):
        for x in range(6, 16):
            if z % 2 == 0:
                W[(x, SURF, z)] = 'farmland'
                put(x, SURF + 1, z, 'wheat')
            else:
                W[(x, SURF, z)] = 'path'
    for x in range(5, 17):
        for z in (17, 27):
            put(x, SURF + 1, z, 'fence')
    # --- колодец и фонари
    for dx, dz in ((0, 0), (1, 0), (0, 1), (1, 1)):
        W[(34 + dx, SURF, 46 + dz)] = 'stone'
    put(34, SURF + 1, 46, 'stone'); put(35, SURF + 1, 46, 'stone'); put(34, SURF + 1, 47, 'stone'); put(35, SURF + 1, 47, 'water')
    put(34, SURF + 2, 46, 'fence'); put(35, SURF + 2, 47, 'fence')
    fill(34, SURF + 3, 46, 35, SURF + 3, 47, 'roof_w')
    for (lx, lz) in ((24, 44), (32, 44), (24, 38), (32, 38), (22, 24), (34, 24), (18, 30), (38, 30)):
        lamp(lx, lz)
    # знамёна на площади
    for (bx, bz) in ((CX - 6, CZ), (CX + 6, CZ), (CX, CZ - 6)):
        for y in range(SURF + 1, SURF + 5):
            put(bx, y, bz, 'fence')
        for y in (SURF + 3, SURF + 4):
            put(bx + 1, y, bz, 'wool_p')
    # торговые лавки
    for (lx, lz) in ((23, 33), (31, 27)):
        put(lx, SURF + 1, lz, 'fence'); put(lx + 2, SURF + 1, lz, 'fence')
        put(lx, SURF + 2, lz, 'fence'); put(lx + 2, SURF + 2, lz, 'fence')
        for i in range(3):
            put(lx + i, SURF + 3, lz, 'wool_p' if i % 2 == 0 else 'wool_c')
            put(lx + i, SURF + 3, lz + 1, 'wool_p' if i % 2 == 0 else 'wool_c')
        put(lx + 1, SURF + 1, lz, 'plank_d')
    # --- деревья и руины снаружи
    for (tx, tz) in ((1, 8), (0, 20), (1, 34), (2, 46), (54, 9), (55, 24), (54, 38), (53, 49), (10, 54), (20, 55),
                     (40, 54), (47, 55), (12, 1), (30, 0), (44, 1)):
        tree(tx, tz, rnd)
    for (rx, rz) in ((6, 52), (50, 54), (53, 1)):
        for y in range(SURF + 1, SURF + 3 + rnd.randint(0, 2)):
            put(rx, y, rz, 'stone')
        put(rx + 1, SURF + 1, rz, 'crystal')


# ---------------------------------------------------------------- рендер
# --- составные блоки: ступени и плиты. Имя вида 'S:mat:facing:half' / 'L:mat:half'
MATS = {
    'spruce': (116, 86, 54), 'oak': (172, 134, 82), 'dark_oak': (70, 50, 32), 'birch': (200, 188, 140),
    'stone_brick': (126, 126, 130), 'cobble': (112, 112, 116), 'moss_cobble': (86, 108, 84), 'brick': (150, 84, 68),
    'deepslate_tile': (62, 62, 68), 'sandstone': (214, 200, 150), 'mud_brick': (140, 112, 88),
}


def stair(mat, facing, half='bottom'):
    return 'S:%s:%s:%s' % (mat, facing, half)


def slab(mat, half='bottom'):
    return 'L:%s:%s' % (mat, half)


def is_part(name):
    return name[:2] in ('S:', 'L:')


def color_of(name):
    if is_part(name):
        return MATS[name.split(':')[1]]
    return COL[name]


DIRV = {'north': (0, -1), 'south': (0, 1), 'east': (1, 0), 'west': (-1, 0)}


def part_boxes(name, view=0):
    t = name.split(':')
    if t[0] == 'L':
        return [(0, 1, 0.5, 1, 0, 1)] if t[2] == 'top' else [(0, 1, 0, 0.5, 0, 1)]
    mat, f, half = t[1], t[2], t[3]
    dx, dz = DIRV[f]
    for _ in range(view):
        dx, dz = dz, -dx
    lo, hi = ((0, 0.5), (0.5, 1)) if half == 'bottom' else ((0.5, 1), (0, 0.5))
    bx = [(0, 1, lo[0], lo[1], 0, 1)]
    if dx == 1: bx.append((0.5, 1, hi[0], hi[1], 0, 1))
    elif dx == -1: bx.append((0, 0.5, hi[0], hi[1], 0, 1))
    elif dz == 1: bx.append((0, 1, hi[0], hi[1], 0.5, 1))
    else: bx.append((0, 1, hi[0], hi[1], 0, 0.5))
    return bx


def shade(c, f, tint):
    return tuple(max(0, min(255, int(c[i] * f * tint[i]))) for i in range(3))


def render(view=0, oyf=0.2, S=13, tint=(0.80, 0.82, 1.0), ss=2, size=(1500, 1000)):
    def rot(x, z):
        for _ in range(view):
            x, z = z, N - 1 - x
        return x, z

    cells = []
    for (x, y, z), name in W.items():
        rx, rz = rot(x, z)
        cells.append((rx + rz, y, rx, rz, name, x, z))
    cells.sort()
    solid = {}
    for (x, y, z), n in W.items():
        if n not in SHAPE:
            rx, rz = rot(x, z)
            solid[(rx, y, rz)] = True
    Wd, Hd = size[0] * ss, size[1] * ss
    base = Image.new('RGB', (Wd, Hd))
    px = base.load()
    for y in range(Hd):
        t = y / Hd
        for x in range(0, Wd):
            px[x, y] = (int(22 + 70 * t * t), int(16 + 26 * t), int(44 + 20 * t))
    img = base
    dr = ImageDraw.Draw(img)
    k = S * ss
    ox, oy = Wd / 2, Hd * oyf
    glow = Image.new('RGB', (Wd, Hd), (0, 0, 0))
    gd = ImageDraw.Draw(glow)

    def P(x, y, z):
        return (ox + (x - z) * k * 0.866, oy + (x + z) * k * 0.5 - y * k)

    hashr = random.Random(3)
    for _, y, x, z, name, ax, az in cells:
        if name not in SHAPE and not is_part(name) and (x + 1, y, z) in solid and (x, y, z + 1) in solid and (x, y + 1, z) in solid:
            continue
        ins, hh = SHAPE.get(name, (0.0, 1.0))
        c = color_of(name)
        if is_part(name):
            bxs = part_boxes(name, view)
        else:
            bxs = [(ins, 1 - ins, 0.0, hh, ins, 1 - ins)]
        j = 1.0 + (hashr.random() - 0.5) * 0.10
        emit = name in EMIT
        for (bx0, bx1, by0, by1, bz0, bz1) in bxs:
            x0, x1, z0, z1 = x + bx0, x + bx1, z + bz0, z + bz1
            y0, y1 = y + by0, y + by1
            if emit:
                top = left = right = c
            else:
                top, left, right = shade(c, 1.12 * j, tint), shade(c, 0.86 * j, tint), shade(c, 0.64 * j, tint)
            dr.polygon([P(x0, y1, z0), P(x1, y1, z0), P(x1, y1, z1), P(x0, y1, z1)], fill=top)
            dr.polygon([P(x0, y1, z1), P(x1, y1, z1), P(x1, y0, z1), P(x0, y0, z1)], fill=left)
            dr.polygon([P(x1, y1, z0), P(x1, y1, z1), P(x1, y0, z1), P(x1, y0, z0)], fill=right)
            if not emit:
                e = shade(c, 0.45, tint)
                dr.line([P(x0, y1, z1), P(x1, y1, z1), P(x1, y1, z0)], fill=shade(c, 1.3 * j, tint), width=1)
                dr.line([P(x1, y0, z1), P(x1, y1, z1)], fill=e, width=1)
        if emit:
            cx_, cy_ = P(x + 0.5, y + 0.5, z + 0.5)
            r = k * (3.2 if name in ('crystal', 'forge') else (1.3 if name == 'win' else 2.4))
            gi = 0.22 if name == 'win' else 0.55
            gd.ellipse([cx_ - r, cy_ - r, cx_ + r, cy_ + r], fill=tuple(int(v * gi) for v in c))
    glow = glow.filter(ImageFilter.GaussianBlur(k * 1.5))
    from PIL import ImageChops
    img = ImageChops.add(img, glow)
    img = img.resize(size, Image.LANCZOS)
    return img


def plan(cell=14, labels=None, legend=None):
    img = Image.new('RGB', (N * cell + 400, N * cell), (24, 22, 36))
    d = ImageDraw.Draw(img)
    top = {}
    for (x, y, z), n in W.items():
        if (x, z) not in top or y > top[(x, z)][0]:
            top[(x, z)] = (y, n)
    for (x, z), (y, n) in top.items():
        c = COL[n]
        c = tuple(int(v * (0.35 if y < SURF else 0.75 + 0.04 * min(y, 9))) for v in c)
        d.rectangle([x * cell, z * cell, (x + 1) * cell - 1, (z + 1) * cell - 1], fill=tuple(min(255, v) for v in c))
    try:
        f = ImageFont.truetype('/usr/share/fonts/truetype/dejavu/DejaVuSans-Bold.ttf', 15)
        fs = ImageFont.truetype('/usr/share/fonts/truetype/dejavu/DejaVuSans.ttf', 14)
    except OSError:
        f = fs = ImageFont.load_default()
    labels_default = [
        (28, 11, '1 Архив Старца'), (46, 26, '2 Кузница'), (28, 49, '3 Ворота и пост Часового'),
        (28, 30, '4 Площадь с осколком'), (10, 22, '5 Огороды'), (28, 41, '6 Кольцо окопов'),
        (10, 12, 'дом'), (10, 34, 'дом'), (17, 43, 'дом'), (43, 41, 'дом'), (45, 14, 'дом'),
    ]
    labels = labels or labels_default
    for (x, z, t) in labels:
        w = d.textlength(t, font=f)
        d.rectangle([x * cell - w / 2 - 4, z * cell - 11, x * cell + w / 2 + 4, z * cell + 9], fill=(20, 18, 30))
        d.text((x * cell - w / 2, z * cell - 9), t, font=f, fill=(255, 232, 170))
    lx = N * cell + 18
    legend_default = ['Деревня «Окопы» (план, север сверху)', '', '1 Архив: Старец, журнал, лор', '2 Кузница: Кузнец, ковка',
              '3 Ворота: Часовой, боевые задания', '4 Площадь: осколок-монумент,', '   лавки, знамёна',
              '5 Огороды жителей', '6 Кольцо окопов вокруг площади:', '   жилые норы и крытые ходы',
              '', 'Частокол снаружи, вышки по углам,', 'за ним лес и руины Разлома.']
    legend = legend or legend_default
    for i, t in enumerate(legend):
        d.text((lx, 20 + i * 24), t, font=fs if i else f, fill=(230, 226, 240))
    return img



# ---------------------------------------------------------------- большая деревня
M = 96
OFF = 20   # старое убежище (56x56) переезжает в центр большого участка


def small_house(x0, z0, w, d, rc, wall, door, axis=None, awning=None, rnd=None):
    rnd = rnd or random.Random(5)
    for x in range(x0, x0 + w):
        for z in range(z0, z0 + d):
            W[(x, SURF, z)] = 'plank'
    walls(x0, z0, w, d, SURF + 1, 3, wall, door=door, rnd=rnd, win_lit=0.5)
    roof(x0, z0, w, d, SURF + 4, rc, axis or ('x' if w >= d else 'z'), over=1)
    if awning:  # 'e' — дверь на восточной стене, 'w' — на западной
        zs = range(z0 + 1, z0 + d - 1)
        xs = (x0 + w, x0 + w + 1) if awning == 'e' else (x0 - 2, x0 - 1)
        for i, z in enumerate(zs):
            for x in xs:
                put(x, SURF + 3, z, 'wool_p' if i % 2 == 0 else 'wool_c')
        for x in (xs[-1] if awning == 'e' else xs[0],):
            for z in (z0 + 1, z0 + d - 2):
                put(x, SURF + 1, z, 'fence'); put(x, SURF + 2, z, 'fence')


def plot(x0, z0, size, side, built, rnd, rc='roof_d'):
    """Участок игрока 9x9. side: 'e' — выход на восток, 'w' — на запад."""
    for x in range(x0, x0 + size):
        for z in range(z0, z0 + size):
            if x in (x0, x0 + size - 1) or z in (z0, z0 + size - 1):
                gate = z == z0 + size // 2 and ((side == 'e' and x == x0 + size - 1) or (side == 'w' and x == x0))
                if not gate:
                    put(x, SURF + 1, z, 'fence')
    gx = x0 + size - 1 if side == 'e' else x0
    gz = z0 + size // 2
    for dz in (-1, 1):
        for y in (SURF + 1, SURF + 2):
            put(gx, y, gz + dz, 'fence')
    put(gx, SURF + 3, gz - 1, 'lantern')
    put(gx, SURF + 3, gz + 1, 'wool_p' if not built else 'lantern')
    if built:
        hx0, hz0 = x0 + 1, z0 + 1
        door = (hx0 + size - 3 if side == 'e' else hx0, hz0 + (size - 2) // 2)
        cottage(hx0, hz0, size - 2, size - 2, 'E' if side == 'e' else 'W', rnd.choice(('plaster_w', 'plaster_b', 'plaster_p', 'plaster_y')),
                'terra' if rc != 'roof_s' else 'slate_p', 1, 'x', rnd=rnd)
    else:
        for x in range(x0 + 2, x0 + size - 2):
            for z in range(z0 + 2, z0 + size - 2):
                W[(x, SURF, z)] = 'dirt' if (x + z) % 2 else 'grass'
        put(x0 + size // 2, SURF + 1, z0 + size // 2, 'fence')
        put(x0 + size // 2, SURF + 2, z0 + size // 2, 'wool_p')


def windmill(cx, cz):
    for y in range(SURF + 1, SURF + 9):
        r = 2 if y < SURF + 6 else 1
        for x in range(cx - r, cx + r + 1):
            for z in range(cz - r, cz + r + 1):
                if abs(x - cx) == r or abs(z - cz) == r:
                    put(x, y, z, 'stone' if y < SURF + 4 else 'plank')
    fill(cx - 2, SURF + 9, cz - 2, cx + 2, SURF + 9, cz + 2, 'roof_d')
    fill(cx - 1, SURF + 10, cz - 1, cx + 1, SURF + 10, cz + 1, 'roof_d')
    put(cx, SURF + 11, cz, 'roof_d')
    zc = cz + 3   # лопасти на южной стороне
    put(cx, SURF + 7, cz + 2, 'log'); put(cx, SURF + 7, zc, 'log')
    for i in range(1, 6):
        for (dx, dy) in ((i, 0), (-i, 0), (0, i), (0, -i)):
            put(cx + dx, SURF + 7 + dy, zc, 'plank' if i < 5 else 'wool_c')
        if i % 2 == 0:
            for (dx, dy) in ((i, 1), (-i, -1), (1, -i), (-1, i)):
                put(cx + dx, SURF + 7 + dy, zc, 'wool_c')


def build_big():
    global N
    build_world()
    base = dict(W)
    W.clear()
    N = M
    rnd = random.Random(11)
    for x in range(M):
        for z in range(M):
            for y in range(SURF + 1):
                W[(x, y, z)] = 'dirt'
            W[(x, SURF, z)] = 'grass' if rnd.random() > 0.08 else 'dirt'
    for (x, y, z), n in base.items():
        W[(x + OFF, y, z + OFF)] = n
    for x in range(OFF, OFF + 56):
        for z in range(OFF, OFF + 56):
            for y in range(SURF + 1, SURF + 14):
                pass
    # --- внешний частокол и вышки
    for x in range(4, 92):
        for z in range(4, 92):
            if x in (4, 91) or z in (4, 91):
                if z == 91 and 45 <= x <= 51:
                    continue
                for y in range(SURF + 1, SURF + 4):
                    put(x, y, z, 'log')
                if (x + z) % 2 == 0:
                    put(x, SURF + 4, z, 'log')
    for (tx, tz) in ((4, 4), (91, 4), (4, 91), (91, 91), (48, 4), (4, 48), (91, 48), (4, 26), (91, 26), (4, 70), (91, 70)):
        for y in range(SURF + 1, SURF + 6):
            put(tx, y, tz, 'log')
        fill(tx - 1, SURF + 6, tz - 1, tx + 1, SURF + 6, tz + 1, 'plank')
        fill(tx - 1, SURF + 7, tz - 1, tx + 1, SURF + 7, tz + 1, 'roof_s')
        put(tx, SURF + 8, tz, 'lantern')
    # главные ворота
    for gx0 in (43, 50):
        for x in (gx0, gx0 + 2):
            for z in (89, 91):
                for y in range(SURF + 1, SURF + 7):
                    put(x, y, z, 'log')
        fill(gx0 - 1, SURF + 7, 88, gx0 + 3, SURF + 7, 92, 'plank')
        fill(gx0, SURF + 8, 89, gx0 + 2, SURF + 8, 91, 'roof_s')
        put(gx0 + 1, SURF + 9, 90, 'roof_s')
        put(gx0 + 1, SURF + 5, 92, 'lantern')
    fill(44, SURF + 6, 91, 52, SURF + 6, 91, 'log')
    for bx in (46, 48, 50):
        for y in (SURF + 3, SURF + 4, SURF + 5):
            put(bx, y, 91, 'wool_p')
    # --- главная улица: ворота -> старое убежище
    for z in range(72, 92):
        for x in range(45, 52):
            W[(x, SURF, z)] = 'cobble' if (x + z) % 3 else 'stone'
    for z in range(72, 92, 4):
        lamp(44, z); lamp(52, z)
    # западная и восточная улицы к кварталам
    for z in range(22, 74):
        for x in (16, 17, 18):
            W[(x, SURF, z)] = 'path'
        for x in (77, 78, 79):
            W[(x, SURF, z)] = 'path'
    for z in range(24, 72, 6):
        lamp(15, z, h=2); lamp(80, z, h=2)
    # --- торговая улица: лавки по обе стороны
    small_house(33, 74, 10, 8, 'roof_w', 'plank_d', (42, 78), awning='e', rnd=rnd)     # лавка торговца
    small_house(31, 83, 12, 8, 'roof_d', 'stone', (42, 87), awning='e', rnd=rnd)       # таверна
    small_house(53, 74, 8, 7, 'roof_s', 'plank_d', (53, 77), awning='w', rnd=rnd)      # пекарня
    small_house(53, 83, 9, 7, 'roof_w', 'plank_d', (53, 86), awning='w', rnd=rnd)      # дом строителя
    for x in range(64, 77):                                                              # конюшня-загон
        for z in range(76, 90):
            if x in (64, 76) or z in (76, 89):
                put(x, SURF + 1, z, 'fence')
    small_house(66, 78, 8, 5, 'roof_d', 'plank_d', (66, 80), rnd=rnd)
    for (x, z) in ((70, 85), (72, 86), (68, 86)):
        put(x, SURF + 1, z, 'hay')
    # прилавки торговца на улице
    for (lx, lz) in ((45, 77), (49, 81)):
        pass
    # --- кварталы участков игроков
    for i, z0 in enumerate(range(24, 72, 10)):
        plot(6, z0, 9, 'e', built=i in (0, 3), rnd=rnd, rc='roof_d' if i % 2 else 'roof_s')
        plot(81, z0, 9, 'w', built=i in (1, 4), rnd=rnd, rc='roof_w' if i % 2 else 'roof_d')
    # --- поля, ветряк, амбар
    for z in range(7, 18):
        for x in range(26, 72):
            if x in range(55, 66):
                continue
            if z % 3 == 0:
                W[(x, SURF, z)] = 'path'
            else:
                W[(x, SURF, z)] = 'farmland'
                if rnd.random() < 0.9:
                    put(x, SURF + 1, z, 'wheat')
    small_house(56, 8, 9, 8, 'roof_w', 'plank_d', (60, 15), rnd=rnd)                    # амбар
    for (x, z) in ((58, 17), (60, 17), (62, 17)):
        put(x, SURF + 1, z, 'hay')
    windmill(20, 12)
    for x in range(20, 26):
        W[(x, SURF, 14)] = 'path'
    # --- деревья вокруг
    for (tx, tz) in ((1, 10), (2, 30), (1, 55), (2, 80), (94, 12), (93, 40), (94, 65), (93, 88), (10, 94), (28, 93),
                     (70, 94), (84, 93), (20, 1), (40, 2), (60, 1), (80, 2), (10, 8), (86, 9), (12, 84), (84, 84)):
        tree(tx, tz, rnd)
    # --- кольцо за старым валом: фонари
    for (lx, lz) in ((19, 20), (75, 20), (19, 76), (75, 76)):
        lamp(lx, lz, 'soul')


PLAN_LABELS = [
    (48, 50, '4 Площадь с осколком'), (48, 30, '1 Архив Старца'), (66, 41, '2 Кузница'),
    (48, 71, 'Старый вал'), (48, 90, '3 Главные ворота'), (36, 78, 'Лавка торговца'),
    (36, 87, 'Таверна'), (57, 78, 'Пекарня'), (57, 87, 'Дом строителя'), (70, 83, 'Конюшня'),
    (11, 47, 'Участки'), (86, 47, 'Участки'), (48, 12, 'Поля'), (60, 12, 'Амбар'), (20, 17, 'Ветряк'),
]
PLAN_LEGEND = ['Деревня «Окопы» после отстройки', '(план, север сверху)', '',
               'Старое убежище в центре: частокол,', 'площадь с осколком, окопы.', '',
               'Вокруг выросла деревня:', ' · торговая улица с лавками', ' · дом строителя',
               ' · 10 участков игроков по бокам', ' · поля, амбар, ветряк', ' · внешний частокол, 11 вышек',
               '', 'Участки: 4 построены, 6 свободны', '(флажок = свободный участок)']

# ---------------------------------------------------------------- органичная деревня (v2)
M2 = 110
POI_XZ = {}
PC = (52, 58)   # центр площади v2


def _noise(x, z):
    return (0.8 * math.sin(x * 0.09 + 0.5) * math.sin(z * 0.08 + 1.0) + 0.5 * math.sin(x * 0.17 + z * 0.11)
            + 0.3 * math.sin(x * 0.05 - z * 0.13))


def _seg_dist(px, pz, ax, az, bx, bz):
    dx, dz = bx - ax, bz - az
    t = max(0.0, min(1.0, ((px - ax) * dx + (pz - az) * dz) / (dx * dx + dz * dz or 1)))
    return math.hypot(px - (ax + t * dx), pz - (az + t * dz))


def _poly_dist(px, pz, pts):
    return min(_seg_dist(px, pz, *pts[i], *pts[i + 1]) for i in range(len(pts) - 1))


def _smooth(pts, n=6):
    """Сглаживание ломаной (Catmull-Rom), чтобы дороги и река были плавными."""
    out = []
    P = [pts[0]] + list(pts) + [pts[-1]]
    for i in range(1, len(P) - 2):
        p0, p1, p2, p3 = P[i - 1], P[i], P[i + 1], P[i + 2]
        for k in range(n):
            t = k / n
            out.append(tuple(0.5 * ((2 * p1[j]) + (-p0[j] + p2[j]) * t + (2 * p0[j] - 5 * p1[j] + 4 * p2[j] - p3[j]) * t * t
                                    + (-p0[j] + 3 * p1[j] - 3 * p2[j] + p3[j]) * t ** 3) for j in range(2)))
    out.append(pts[-1])
    return out


def build_organic():
    global N, SURF
    N = M2
    W.clear()
    rnd = random.Random(21)
    H = {}
    T = {}
    busy = set()
    # --- рельеф
    hills = [(22, 52, 24, 3.0), (50, 20, 20, 3.4), (96, 20, 14, 1.6), (14, 96, 18, 2.0), (98, 92, 12, 1.4)]
    for x in range(N):
        for z in range(N):
            h = 2 + max(0.0, _noise(x, z)) * 0.9
            for (hx, hz, hr, hh) in hills:
                d = math.hypot(x - hx, z - hz)
                if d < hr:
                    h += hh * 1.6 * (1 - d / hr) ** 1.2
            H[(x, z)] = max(2, min(9, int(round(h))))
            T[(x, z)] = 'grass' if rnd.random() > 0.07 else 'dirt'
    # --- река
    river = _smooth([(60, -2), (64, 14), (72, 30), (80, 46), (79, 62), (86, 78), (91, 96), (96, 112)], 8)
    riverc = set()
    for x in range(N):
        for z in range(N):
            d = _poly_dist(x, z, river)
            if d < 2.8:
                H[(x, z)] = 0
                T[(x, z)] = 'sand'
                riverc.add((x, z))
            elif d < 4.6:
                H[(x, z)] = min(H[(x, z)], 2)
                T[(x, z)] = 'sand' if rnd.random() < 0.6 else T[(x, z)]
    # --- площадки
    def pad(x0, z0, w, d, margin=1, level=None, mat=None):
        cxp, czp = x0 + w // 2, z0 + d // 2
        lv = level if level is not None else max(2, H[(min(N - 1, cxp), min(N - 1, czp))])
        for x in range(x0 - margin - 3, x0 + w + margin + 3):
            for z in range(z0 - margin - 3, z0 + d + margin + 3):
                if not (0 <= x < N and 0 <= z < N) or (x, z) in riverc:
                    continue
                inside = x0 - margin <= x < x0 + w + margin and z0 - margin <= z < z0 + d + margin
                if inside:
                    H[(x, z)] = lv
                    if mat:
                        T[(x, z)] = mat
                    busy.add((x, z))
                else:
                    H[(x, z)] = max(lv - 1, min(lv + 1, H[(x, z)]))
        return lv

    def ellipse_pad(cx, cz, rx, rz, level, mat):
        for x in range(int(cx - rx - 3), int(cx + rx + 4)):
            for z in range(int(cz - rz - 3), int(cz + rz + 4)):
                if not (0 <= x < N and 0 <= z < N) or (x, z) in riverc:
                    continue
                q = ((x - cx) / rx) ** 2 + ((z - cz) / rz) ** 2
                if q <= 1:
                    H[(x, z)] = level
                    T[(x, z)] = mat(x, z) if callable(mat) else mat
                    busy.add((x, z))
                elif q <= 1.5:
                    H[(x, z)] = max(level - 1, min(level + 1, H[(x, z)]))

    PL = 2
    ellipse_pad(PC[0], PC[1], 11, 9, PL, lambda x, z: ('stone_d' if 5.6 <= math.hypot((x - PC[0]) / 1.2, z - PC[1]) <= 6.4
                                                       else ('stone' if rnd.random() < 0.5 else 'cobble')))
    plots = [(8, 34), (10, 48), (9, 62), (11, 76), (26, 34), (27, 76), (22, 88), (96, 62), (96, 76), (95, 90)]
    built = {0, 3, 8}
    buildings = {
        'archive': (41, 16, 17, 11), 'smithy': (64, 60, 10, 10), 'shop': (40, 68, 10, 8), 'tavern': (62, 72, 12, 9),
        'bakery': (44, 82, 8, 7), 'builder': (62, 86, 15, 8), 'tower_w': (50, 98, 4, 4), 'tower_e': (62, 98, 4, 4),
        'h1': (30, 62, 6, 6), 'h2': (32, 76, 7, 6), 'h4': (22, 62, 6, 5),
        'barn': (66, 6, 9, 8), 'mill': (84, 6, 5, 5), 'fisher': (70, 38, 7, 7), 'chapel': (22, 20, 9, 12), 'woodc': (26, 6, 9, 8), 'mason': (32, 90, 9, 8), 'h6': (36, 40, 6, 6),
        'shepherd': (12, 8, 9, 8), 'tanner': (10, 98, 9, 8), 'fletcher': (44, 5, 9, 8), 'cartog': (68, 98, 9, 8),
    }
    lv = {}
    for k, (x0, z0, w, d) in buildings.items():
        lv[k] = pad(x0, z0, w, d, mat='path' if k.startswith('tower') else None)
    tl = pad(36, 16, 5, 9, level=lv['archive'])
    plot_lv = [pad(x, z, 9, 9, margin=0) for (x, z) in plots]
    # --- дороги
    roads = [
        ([(58, 109), (57, 100), (60, 91), (55, 81), (58, 71), (53, 65)], 3),
        ([(52, 51), (48, 43), (53, 35), (50, 28)], 3),
        ([(42, 58), (34, 57), (28, 51), (21, 47), (17, 40)], 2),
        ([(28, 51), (24, 62), (21, 72), (22, 84)], 2),
        ([(63, 57), (70, 53), (76, 50)], 2),
        ([(82, 50), (90, 47), (96, 40)], 2),
        ([(60, 91), (68, 90), (64, 78)], 2),
        ([(36, 62), (40, 70)], 2),
        ([(85, 80), (92, 76), (96, 70)], 2),
        ([(89, 88), (94, 92)], 2),
    ]
    rpts = []
    for pts, wd in roads:
        sm = _smooth(pts, 8)
        rpts += [(p, wd) for p in sm]
        for (px, pz) in sm:
            for x in range(int(px - wd), int(px + wd) + 2):
                for z in range(int(pz - wd), int(pz + wd) + 2):
                    if (x, z) in riverc or not (0 <= x < N and 0 <= z < N):
                        continue
                    if math.hypot(x - px, z - pz) <= wd / 2 + 0.4:
                        if (x, z) not in busy or T[(x, z)] in ('grass', 'dirt'):
                            T[(x, z)] = 'path' if rnd.random() < 0.82 else 'cobble'
                        busy.add((x, z))
    # --- остатки окопов (дуга с запада)
    trench = set()
    for x in range(N):
        for z in range(N):
            d = math.hypot(x - PC[0], z - PC[1])
            ang = math.degrees(math.atan2(z - PC[1], x - PC[0])) % 360
            if 12.3 <= d <= 14.6 and 140 < ang < 250 and (x, z) not in riverc and T[(x, z)] not in ('path', 'cobble'):
                trench.add((x, z))
    for (x, z) in trench:
        H[(x, z)] = 0
        T[(x, z)] = 'plank'
        busy.add((x, z))
    # --- колонки земли
    for (x, z), h in H.items():
        for y in range(h + 1):
            W[(x, y, z)] = 'dirt'
        if (x, z) in riverc:
            W[(x, 1, z)] = 'water'
            W[(x, 0, z)] = 'sand'
        else:
            W[(x, h, z)] = T[(x, z)]
    # крытые участки окопа
    for (x, z) in trench:
        ang = math.degrees(math.atan2(z - PC[1], x - PC[0])) % 360
        if 165 < ang < 200:
            W[(x, 2, z)] = 'plank_d'
            if (x + z) % 4 == 0:
                put(x, 3, z, 'lantern')
        elif rnd.random() < 0.5:
            put(x, 3, z, 'sand')
    # --- мосты
    def bridge(x0, x1, z, level=2):
        for x in range(x0, x1 + 1):
            for zz in (z - 1, z, z + 1):
                W[(x, level, zz)] = 'plank'
            for zz in (z - 1, z + 1):
                put(x, level + 1, zz, 'fence')
        for x in (x0, x1):
            for zz in (z - 1, z + 1):
                put(x, level + 2, zz, 'lantern')
    bridge(75, 84, 50)
    bridge(84, 93, 88)

    # --- постройки
    def at(k):
        global SURF
        SURF = lv[k]
        return buildings[k]

    def door_toward(x0, z0, w, d, tx, tz):
        cxh, czh = x0 + w / 2, z0 + d / 2
        dx, dz = tx - cxh, tz - czh
        if abs(dx) > abs(dz):
            return (x0 + w - 1 if dx > 0 else x0, z0 + d // 2)
        return (x0 + w // 2, z0 + d - 1 if dz > 0 else z0)

    # монумент на площади
    SURF = PL
    px, pz = PC
    fill(px - 1, SURF + 1, pz - 1, px + 1, SURF + 1, pz + 1, 'obsidian')
    fill(px, SURF + 2, pz, px, SURF + 3, pz, 'obsidian')
    for y in range(SURF + 4, SURF + 9):
        put(px, y, pz, 'crystal')
    for dx, dz in ((1, 0), (-1, 0), (0, 1), (0, -1)):
        put(px + dx, SURF + 5, pz + dz, 'crystal')
    put(px, SURF + 9, pz, 'crystal')
    for dx, dz in ((-1, -1), (1, -1), (-1, 1), (1, 1)):
        put(px + dx * 2, SURF + 1, pz + dz * 2, 'soul')
    for (lx, lz) in ((px - 7, pz + 3), (px + 4, pz - 5)):
        put(lx, SURF + 1, lz, 'fence'); put(lx + 2, SURF + 1, lz, 'fence')
        put(lx, SURF + 2, lz, 'fence'); put(lx + 2, SURF + 2, lz, 'fence')
        for i in range(3):
            put(lx + i, SURF + 3, lz, 'wool_p' if i % 2 == 0 else 'wool_c')
            put(lx + i, SURF + 3, lz + 1, 'wool_p' if i % 2 == 0 else 'wool_c')
        put(lx + 1, SURF + 1, lz, 'plank_d')
    for (bx, bz) in ((px - 8, pz - 2), (px + 8, pz + 2)):
        for y in range(SURF + 1, SURF + 5):
            put(bx, y, bz, 'fence')
        for y in (SURF + 3, SURF + 4):
            put(bx + 1, y, bz, 'wool_p')
    # колодец
    wx, wz = px + 5, pz + 6
    for dx, dz in ((0, 0), (1, 0), (0, 1), (1, 1)):
        W[(wx + dx, SURF, wz + dz)] = 'stone'
    put(wx, SURF + 1, wz, 'stone'); put(wx + 1, SURF + 1, wz, 'stone'); put(wx, SURF + 1, wz + 1, 'stone')
    put(wx + 1, SURF + 1, wz + 1, 'water')
    put(wx, SURF + 2, wz, 'fence'); put(wx + 1, SURF + 2, wz + 1, 'fence')
    fill(wx, SURF + 3, wz, wx + 1, SURF + 3, wz + 1, 'roof_w')

    # архив: каменный зал с башней
    x0, z0, w, d = at('archive')
    archive_v2(x0, z0, w, d, 'w')
    # кузница: открытый горн
    x0, z0, w, d = at('smithy')
    smithy_v2(x0, z0, w, d, 'W', rnd)
    # лавки и дома
    shop = [('shop', 'terra', 'plaster_w', 'E', 1, 'x'), ('tavern', 'roof_w', 'plaster_y', 'W', 2, 'x'),
            ('bakery', 'terra', 'plaster_p', 'E', 1, 'z'), ('builder', 'slate_p', 'plaster_b', 'W', 2, 'z')]
    for (k, rc, wl, fc, fl_, rg) in shop:
        x0, z0, w, d = at(k)
        if k == 'builder':
            w = 9
        cottage(x0, z0, w, d, fc, wl, rc, fl_, rg, balcony=(k == 'tavern'), rnd=rnd)
        if k == 'shop':
            shop_decor(x0, z0, w, d, fc, rnd)
            stall(x0 + w + 1, z0 + 1, 4, 3, 'wool_o', 'wool_c')
            stall(x0 + w + 1, z0 + 5, 4, 3, 'wool_t', 'wool_c')
        elif k == 'tavern':
            tavern_decor(x0, z0, w, d, fc, rnd)
        elif k == 'bakery':
            bakery_decor(x0, z0, w, d, fc, rnd)
        elif k == 'builder':
            builder_site(x0, z0, w, d, x0 + 10, z0, 5, 8, rnd)
    homes = [('h1', 'terra', 'plaster_w', 1, 'x'), ('h2', 'slate_p', 'plaster_b', 2, 'z'), ('h4', 'terra', 'plaster_y', 1, 'x'), ('h6', 'roof_w', 'plaster_b', 2, 'x')]
    for (k, rc, wl, fl_, rg) in homes:
        x0, z0, w, d = at(k)
        fc = facing_toward(x0, z0, w, d, PC[0], PC[1])
        cottage(x0, z0, w, d, fc, wl, rc, fl_, rg, rnd=rnd)
        house_extra(('wood', 'laundry', 'coop', 'garden', 'well')[len(k) * hash(k) % 5 if False else (int(k[1]) % 5)], x0, z0, w, d, fc, rnd)
    x0, z0, w, d = at('fisher')
    fisherman(x0, z0, w, d, 8, rnd)
    x0, z0, w, d = at('chapel')
    chapel(x0, z0, w, d, 'S', rnd)
    x0, z0, w, d = at('woodc')
    woodcutter(x0, z0, w, d, facing_toward(x0, z0, w, d, PC[0], PC[1]), rnd)
    x0, z0, w, d = at('mason')
    stonemason(x0, z0, w, d, facing_toward(x0, z0, w, d, PC[0], PC[1]), rnd)
    for (k, fn) in (('shepherd', shepherd), ('tanner', tanner), ('fletcher', fletcher), ('cartog', cartographer)):
        x0, z0, w, d = at(k)
        fn(x0, z0, w, d, facing_toward(x0, z0, w, d, PC[0], PC[1]), rnd)
    global POI_XZ
    POI_XZ = {'plaza': (PC[0], PC[1] + 3)}
    for k, (bx, bz, bw, bd) in buildings.items():
        f = facing_toward(bx, bz, bw, bd, PC[0], PC[1])
        dx_, dz_ = door_toward(bx, bz, bw, bd, PC[0], PC[1])
        ox, oz = {'E': (3, 0), 'W': (-3, 0), 'S': (0, 3), 'N': (0, -3)}[f]
        POI_XZ[k] = (max(1, min(N - 2, dx_ + ox)), max(1, min(N - 2, dz_ + oz)))
    # сторожевые башенки у южного въезда и обрывки частокола
    for k in ('tower_w', 'tower_e'):
        x0, z0, w, d = at(k)
        for (qx, qz) in ((x0, z0), (x0 + w - 1, z0), (x0, z0 + d - 1), (x0 + w - 1, z0 + d - 1)):
            for y in range(SURF + 1, SURF + 7):
                put(qx, y, qz, 'log')
        fill(x0 - 1, SURF + 7, z0 - 1, x0 + w, SURF + 7, z0 + d, 'plank')
        fill(x0, SURF + 8, z0, x0 + w - 1, SURF + 8, z0 + d - 1, 'roof_s')
        put(x0 + 1, SURF + 9, z0 + 1, 'roof_s')
        put(x0 + 1, SURF + 5, z0 - 1, 'lantern')
    SURF = lv['tower_w']
    fill(54, SURF + 6, 99, 61, SURF + 6, 99, 'log')
    for bx in (56, 58):
        for y in (SURF + 3, SURF + 4, SURF + 5):
            put(bx, y, 99, 'wool_p')
    for (x0, x1, z) in ((36, 49, 100), (65, 78, 101), (40, 48, 104), (66, 74, 106)):
        for x in range(x0, x1):
            if rnd.random() < 0.8:
                sl = H[(x, z)]
                for y in range(sl + 1, sl + 1 + rnd.randint(2, 4)):
                    put(x, y, z, 'log')
    # амбар, поля, ветряк
    x0, z0, w, d = at('barn')
    cottage(x0, z0, w, d, facing_toward(x0, z0, w, d, 80, 30), 'plank_d', 'roof_w', 1, 'x', chimney=False, flowers=False, rnd=rnd)
    for (x, z) in ((x0 + 1, z0 + d), (x0 + 3, z0 + d), (x0 + 5, z0 + d)):
        put(x, lv['barn'] + 1, z, 'hay')
    x0, z0, w, d = at('mill')
    windmill(x0 + 2, z0 + 2)
    for (fx, fz, rx, rz) in ((90, 24, 14, 9), (92, 42, 9, 7), (72, 22, 5, 4)):
        for x in range(int(fx - rx), int(fx + rx) + 1):
            for z in range(int(fz - rz), int(fz + rz) + 1):
                if (x, z) in riverc or not (0 <= x < N and 0 <= z < N):
                    continue
                q = ((x - fx) / rx) ** 2 + ((z - fz) / rz) ** 2
                if q <= 1 and (x, z) not in busy:
                    sl = H[(x, z)]
                    if z % 3 == 0:
                        W[(x, sl, z)] = 'path'
                    else:
                        W[(x, sl, z)] = 'farmland'
                        if rnd.random() < 0.9:
                            put(x, sl + 1, z, 'wheat')
                    busy.add((x, z))
    # участки игроков
    for i, (x, z) in enumerate(plots):
        SURF = plot_lv[i]
        side = 'e' if x < 50 else 'w'
        plot(x, z, 9, side, built=i in built, rnd=rnd, rc='roof_d' if i % 2 else 'roof_s')
    # фонари вдоль дорог
    for idx in range(0, len(rpts), 7):
        (px_, pz_), wd = rpts[idx]
        for sgn in ((1, 0), (-1, 0)):
            if rnd.random() < 0.5:
                lx, lz = int(px_ + sgn[0] * (wd / 2 + 1.5)), int(pz_)
                if (lx, lz) in H and (lx, lz) not in riverc and (lx, H[(lx, lz)] + 1, lz) not in W:
                    SURF = H[(lx, lz)]
                    lamp(lx, lz)
    # деревья
    occupied = set(busy) | riverc
    tries = 0
    count = 0
    while count < 85 and tries < 4000:
        tries += 1
        tx, tz = rnd.randint(1, N - 2), rnd.randint(1, N - 2)
        d = math.hypot(tx - PC[0], tz - PC[1])
        dens = 0.25 if d < 30 else (0.7 if d < 42 else 1.0)
        if rnd.random() > dens or any((tx + a, tz + b) in occupied for a in range(-2, 3) for b in range(-2, 3)):
            continue
        if (tx, H[(tx, tz)] + 1, tz) in W:
            continue
        SURF = H[(tx, tz)]
        tree(tx, tz, rnd)
        for a in range(-1, 2):
            for b in range(-1, 2):
                occupied.add((tx + a, tz + b))
        count += 1
    # осколки-руины на краю карты
    for (rx, rz) in ((8, 8), (100, 8), (6, 102)):
        SURF = H[(rx, rz)]
        for y in range(SURF + 1, SURF + 3 + rnd.randint(0, 2)):
            put(rx, y, rz, 'stone')
        put(rx + 1, SURF + 1, rz, 'crystal')


PLAN2_LABELS = [
    (52, 58, '4 Площадь с осколком'), (49, 22, '1 Архив Старца'), (69, 65, '2 Кузница'),
    (45, 73, 'Лавка'), (68, 76, 'Таверна'), (48, 85, 'Пекарня'), (66, 90, 'Дом строителя'),
    (57, 100, '3 Южный въезд'), (14, 55, 'Западные участки'), (96, 68, 'Участки у реки'),
    (16, 6, 'Пастух'), (14, 96, 'Кожевник'), (48, 4, 'Лучник'), (72, 96, 'Картограф'), (88, 22, 'Поля'), (71, 10, 'Амбар'), (86, 11, 'Ветряк'), (36, 58, 'Старые окопы'), (82, 44, 'Река'),
]
PLAN2_LEGEND = ['Деревня «Окопы»: органичная версия', '(план, север сверху)', '',
                'Холмы и река, улицы вьются по рельефу.', 'Старые окопы остались дугой за площадью.', '',
                'Участки игроков: 10, 3 застроены,', 'остальные со флажками.', '',
                'Нет внешнего квадратного частокола:', 'только башенки и обрывки забора у въезда.']

# ---------------------------------------------------------------- средневековые дома
ROOFV = {'terra': 'terra_d', 'slate_p': 'slate_pd', 'roof_w': 'roof_wd', 'roof_d': 'roof_d', 'roof_s': 'roof_s'}


def facing_toward(x0, z0, w, d, tx, tz):
    cx_, cz_ = x0 + w / 2, z0 + d / 2
    dx, dz = tx - cx_, tz - cz_
    if abs(dx) > abs(dz):
        return 'E' if dx > 0 else 'W'
    return 'S' if dz > 0 else 'N'


def cottage(x0, z0, w, d, facing='S', wall='plaster_w', roof='terra', floors=1, ridge='x', chimney=True,
            balcony=False, flowers=True, rnd=None):
    """Фахверковый дом: каменный цоколь, штукатурка, балки, крутая крыша со свесами, труба, цветы.
    Стоит на SURF. Размер w x d — реальный (до разворота), фасад смотрит в сторону facing (N/E/S/W)."""
    rnd = rnd or random.Random(2)
    Wl, Dl = (w, d) if facing in 'NS' else (d, w)
    base = SURF

    def mp(lx, lz):
        if facing == 'S':
            return x0 + lx, z0 + lz
        if facing == 'N':
            return x0 + w - 1 - lx, z0 + d - 1 - lz
        if facing == 'E':
            return x0 + lz, z0 + lx
        return x0 + w - 1 - lz, z0 + d - 1 - lx

    def Q(lx, y, lz, name):
        x, z = mp(lx, lz)
        put(x, y, z, name)

    def clear(lx, y, lz):
        x, z = mp(lx, lz)
        W.pop((x, y, z), None)

    door = Wl // 2
    Du = Dl + (1 if floors == 2 else 0)
    # пол и цоколь
    for lx in range(Wl):
        for lz in range(Dl):
            Q(lx, base, lz, 'plank')
    def wall_rows(y0, y1, lz_front, name, ground):
        for lx in range(Wl):
            for lz in range(lz_front + 1):
                if not (lx in (0, Wl - 1) or lz in (0, lz_front)):
                    continue
                for y in range(y0, y1 + 1):
                    post = (lx in (0, Wl - 1) and lz in (0, lz_front)) or (lx % 4 == 0 and lz in (0, lz_front)) \
                        or (lz % 4 == 0 and lx in (0, Wl - 1))
                    Q(lx, y, lz, 'log' if post else name)
    # цоколь
    for lx in range(Wl):
        for lz in range(Dl):
            if lx in (0, Wl - 1) or lz in (0, Dl - 1):
                Q(lx, base + 1, lz, 'cobble' if rnd.random() < 0.6 else 'stone')
    wall_rows(base + 2, base + 4, Dl - 1, wall, True)
    for lx in range(Wl):
        for lz in range(Dl):
            if lx in (0, Wl - 1) or lz in (0, Dl - 1):
                Q(lx, base + 5, lz, 'log')            # обвязка
    top = base + 5
    if floors == 2:
        for lx in range(Wl):
            Q(lx, base + 5, Dl, 'log')                 # консоль под выносом
        wall_rows(base + 6, base + 8, Du - 1, wall, False)
        for lx in range(Wl):
            for lz in range(Du):
                if lx in (0, Wl - 1) or lz in (0, Du - 1):
                    Q(lx, base + 9, lz, 'log')
                else:
                    Q(lx, base + 5, lz, 'plank')       # перекрытие
        top = base + 9
    # дверь и крыльцо
    for y in (base + 1, base + 2):
        clear(door, y, Dl - 1)
    Q(door, base + 3, Dl - 1, 'plank_d')
    for dx in (-1, 1):
        for y in (base + 1, base + 2):
            Q(door + dx, y, Dl, 'log')
    for dx in (-1, 0, 1):
        Q(door + dx, base + 3, Dl, roof if roof != 'terra' else 'roof_w')
        Q(door + dx, base + 3, Dl - 1, 'plank_d')
    Q(door, base, Dl, 'stone'); Q(door, base, Dl + 1, 'stone')
    Q(door - 1, base + 3, Dl + 1, 'lantern')
    # окна, ставни, ящики с цветами
    fl = ['flower_r', 'flower_y', 'flower_b', 'flower_w']
    wins = [(lx, Dl - 1) for lx in range(2, Wl - 2, 3) if abs(lx - door) >= 2]
    wins += [(0, lz) for lz in range(2, Dl - 1, 3)] + [(Wl - 1, lz) for lz in range(2, Dl - 1, 3)]
    for (lx, lz) in wins:
        Q(lx, base + 3, lz, 'glass' if rnd.random() < 0.55 else 'win')
        if lz == Dl - 1:
            for dx in (-1, 1):
                if 0 < lx + dx < Wl - 1 and (lx + dx) % 4 != 0:
                    Q(lx + dx, base + 3, lz, 'plank_d')
            if flowers:
                Q(lx, base + 2, lz + 1, 'plank_d')
                Q(lx, base + 3, lz + 1, rnd.choice(fl))
        elif flowers and rnd.random() < 0.5:
            ox = -1 if lx == 0 else 1
            x, z = mp(lx, lz)
            xo, zo = mp(lx + ox, lz)
            put(xo, base + 2, zo, 'plank_d'); put(xo, base + 3, zo, rnd.choice(fl))
    if floors == 2:
        for lx in range(2, Wl - 2, 2):
            Q(lx, base + 7, Du - 1, 'glass' if rnd.random() < 0.5 else 'win')
            if flowers and not balcony:
                Q(lx, base + 6, Du, 'plank_d'); Q(lx, base + 7, Du, rnd.choice(fl))
        for lz in range(2, Du - 1, 3):
            for lx in (0, Wl - 1):
                Q(lx, base + 7, lz, 'win')
        if balcony:
            for lx in range(1, Wl - 1):
                Q(lx, base + 5, Du, 'plank')
                Q(lx, base + 6, Du + 1 - 1 + 1, 'fence') if False else None
            for lx in range(1, Wl - 1):
                put(*mp(lx, Du + 1), base + 5, 'plank') if False else None
    # крыша
    over = 1
    rv = ROOFV.get(roof, roof)
    def roof_block(lx, y, lz, i):
        Q(lx, y, lz, 'moss' if rnd.random() < 0.045 else (roof if (lx + i) % 2 == 0 else rv))
    n_layers = 0
    if ridge == 'x':
        i = 0
        while True:
            b, f = -over + i, Du - 1 + over - i
            if b > f:
                break
            y = top + 1 + i
            for lx in range(-over, Wl + over):
                roof_block(lx, y, b, i)
                if f != b:
                    roof_block(lx, y, f, i)
            for lx in (0, Wl - 1):
                for lz in range(b + 1, f):
                    Q(lx, y, lz, wall)
            i += 1
        n_layers = i
        if n_layers >= 3:
            Q(Wl // 2, top + 2, Du - 1 - 0, 'glass') if False else None
    else:
        i = 0
        while True:
            b, f = -over + i, Wl - 1 + over - i
            if b > f:
                break
            y = top + 1 + i
            for lz in range(-over, Du + over):
                roof_block(b, y, lz, i)
                if f != b:
                    roof_block(f, y, lz, i)
            for lz in (0, Du - 1):
                for lx in range(b + 1, f):
                    Q(lx, y, lz, wall)
            i += 1
        n_layers = i
        mid = Wl // 2
        Q(mid, top + 2, Du - 1, 'win')
        Q(mid, top + 1, Du - 1, 'plank_d')
    # труба
    if chimney:
        cx_, cz_ = (Wl - 2, 1) if ridge == 'x' else (1, 1)
        for y in range(base + 1, top + n_layers + 2):
            Q(cx_, y, cz_, 'chimney')
        Q(cx_, top + n_layers + 2, cz_, 'stone_d')
    # декор: бочки, ящики, плющ, кусты
    Q(1, base + 1, Dl, 'barrel'); Q(Wl - 2, base + 1, Dl, 'plank')
    if rnd.random() < 0.6:
        Q(Wl - 2, base + 2, Dl, 'barrel')
    for _ in range(7):
        lx = rnd.choice((0, Wl - 1)) if rnd.random() < 0.6 else rnd.randint(1, Wl - 2)
        lz = rnd.randint(0, Dl - 1) if lx in (0, Wl - 1) else 0
        y = base + rnd.randint(2, 4)
        xo = -1 if lx == 0 else (1 if lx == Wl - 1 else 0)
        zo = -1 if (lx not in (0, Wl - 1) and lz == 0) else 0
        x, z = mp(lx + xo, lz + zo)
        if (x, y, z) not in W:
            put(x, y, z, 'moss')
    for lx in range(-1, Wl + 1):
        if rnd.random() < 0.35 and not (door - 1 <= lx <= door + 1):
            Q(lx, base + 1, Dl + 1, rnd.choice(('moss', 'moss', 'flower_r', 'flower_y', 'flower_b')))


def stall(x0, z0, w=4, d=3, c1='wool_t', c2='wool_c', facing='S'):
    """Рыночный прилавок с полосатым навесом."""
    base = SURF
    for (x, z) in ((x0, z0), (x0 + w - 1, z0), (x0, z0 + d - 1), (x0 + w - 1, z0 + d - 1)):
        for y in range(base + 1, base + 4):
            put(x, y, z, 'fence')
    for x in range(x0, x0 + w):
        for z in range(z0, z0 + d):
            put(x, base + 4, z, c1 if (x - x0) % 2 == 0 else c2)
        put(x, base + 5, z0, c1 if (x - x0) % 2 == 0 else c2)
        put(x, base + 1, z0 + d - 1, 'plank_d')
        put(x, base + 2, z0 + d - 1, ('hay', 'barrel', 'flower_r', 'flower_y')[x % 4])
    put(x0 + 1, base + 1, z0 + 1, 'barrel')


def burn(seed=77):
    """Превращает живую деревню в сожжённую: обугленные стены, провалившиеся крыши, пожары, дым, пепел."""
    rnd = random.Random(seed)
    WOOD = {'plank', 'plank_d', 'log', 'hay', 'barrel', 'fence', 'roof_w', 'roof_wd', 'roof_d', 'wool_p', 'wool_c', 'wool_r',
            'wool_t', 'wool_o'}
    PLASTER = {'plaster_w', 'plaster_b', 'plaster_p', 'plaster_y'}
    ROOFS = {'terra', 'terra_d', 'slate_p', 'slate_pd', 'roof_s'}
    top = {}
    for (x, y, z) in W:
        if (x, z) not in top or y > top[(x, z)]:
            top[(x, z)] = y
    ground = {}
    for (x, y, z), n in W.items():
        if n in ('grass', 'dirt', 'path', 'cobble', 'sand', 'farmland', 'stone_d') and y >= ground.get((x, z), -1):
            ground[(x, z)] = y
    fires = []
    for (x, y, z), n in list(W.items()):
        g = ground.get((x, z), 0)
        hgt = y - g
        if n in ('grass',) and rnd.random() < 0.5:
            W[(x, y, z)] = 'ash'
            continue
        if n == 'farmland':
            W[(x, y, z)] = 'char_l' if rnd.random() < 0.6 else 'ash'
            continue
        if hgt <= 0:
            continue
        if n in ('lantern', 'win', 'glass', 'flower_r', 'flower_y', 'flower_b', 'flower_w', 'moss', 'wheat', 'leaves', 'soul'):
            if n == 'leaves':
                W[(x, y, z)] = 'char' if rnd.random() < 0.35 else None
            elif n == 'wheat':
                W[(x, y, z)] = 'char' if rnd.random() < 0.5 else None
            elif n in ('lantern', 'soul'):
                W[(x, y, z)] = None
            else:
                W[(x, y, z)] = 'char' if n in ('win', 'glass') and rnd.random() < 0.5 else None
            if W[(x, y, z)] is None:
                del W[(x, y, z)]
            continue
        # обрушения: чем выше блок, тем вероятнее он пропал
        p_gone = 0.0
        if n in ROOFS or n in {'roof_w', 'roof_wd', 'roof_d'}:
            p_gone = 0.42
        elif hgt > 4:
            p_gone = min(0.6, 0.08 * (hgt - 3))
        if rnd.random() < p_gone:
            del W[(x, y, z)]
            continue
        if n in WOOD or n in PLASTER or n in ROOFS:
            r = rnd.random()
            W[(x, y, z)] = 'char' if r < 0.62 else ('char_l' if r < 0.88 else n)
            if n in ('fence',) and rnd.random() < 0.5:
                del W[(x, y, z)]
                continue
        elif n == 'stone' and hgt > 3 and rnd.random() < 0.25:
            del W[(x, y, z)]
            continue
        elif n == 'stone' and rnd.random() < 0.3:
            W[(x, y, z)] = 'stone_d'
    # пожары на обугленных обломках + дым
    cand = [(x, y, z) for (x, y, z), n in W.items() if n in ('char', 'char_l') and (x, y + 1, z) not in W and y - ground.get((x, z), 0) >= 1]
    rnd.shuffle(cand)
    for (x, y, z) in cand[: int(len(cand) * 0.016)]:
        W[(x, y + 1, z)] = 'fire'
        if rnd.random() < 0.5 and (x, y + 2, z) not in W:
            W[(x, y + 2, z)] = 'fire_y'
        for k in range(rnd.randint(5, 14)):
            if (x + (k // 4) % 2, y + 3 + k, z) not in W:
                W[(x + (k // 4) % 2, y + 3 + k, z)] = 'smoke'
    # обломки на земле
    for (x, z), g in list(ground.items()):
        if rnd.random() < 0.02 and (x, g + 1, z) not in W:
            W[(x, g + 1, z)] = 'char' if rnd.random() < 0.7 else 'ash'


def build_burnt():
    build_organic()
    burn()


def build_gallery():
    global N, SURF
    N = 66
    W.clear()
    SURF = 2
    rnd = random.Random(4)
    for x in range(N):
        for z in range(N):
            for y in range(3):
                W[(x, y, z)] = 'dirt'
            W[(x, 2, z)] = 'grass' if rnd.random() > 0.06 else 'dirt'
    for x in range(N):
        for z in (19, 20, 21, 41, 42, 43):
            W[(x, 2, z)] = 'path'
    cottage(5, 6, 9, 8, 'S', 'plaster_w', 'terra', 1, 'x', rnd=rnd)
    cottage(22, 6, 8, 9, 'S', 'plaster_b', 'slate_p', 1, 'z', rnd=rnd)
    cottage(38, 5, 12, 9, 'S', 'plaster_y', 'terra', 2, 'x', balcony=True, rnd=rnd)
    cottage(5, 26, 9, 8, 'S', 'plaster_p', 'roof_w', 2, 'z', rnd=rnd)
    cottage(24, 26, 10, 8, 'S', 'plaster_w', 'roof_w', 1, 'x', rnd=rnd)
    stall(40, 27, 5, 3, 'wool_t', 'wool_c')
    stall(47, 27, 5, 3, 'wool_o', 'wool_c')
    stall(40, 32, 5, 3, 'wool_o', 'wool_c')
    cottage(6, 47, 8, 9, 'S', 'plaster_b', 'terra', 1, 'z', rnd=rnd)
    cottage(24, 47, 10, 9, 'S', 'plaster_w', 'slate_p', 2, 'x', rnd=rnd)
    cottage(42, 47, 9, 8, 'S', 'plaster_p', 'terra', 1, 'x', rnd=rnd)

# ---------------------------------------------------------------- узнаваемые здания
def LM(x0, z0, w, d, facing):
    """Локальные координаты здания: фасад на lz = Dl-1, поворот под facing. Возвращает (Q, Wl, Dl, mp)."""
    Wl, Dl = (w, d) if facing in 'NS' else (d, w)

    def mp(lx, lz):
        if facing == 'S':
            return x0 + lx, z0 + lz
        if facing == 'N':
            return x0 + w - 1 - lx, z0 + d - 1 - lz
        if facing == 'E':
            return x0 + lz, z0 + lx
        return x0 + w - 1 - lz, z0 + d - 1 - lx

    def Q(lx, y, lz, name):
        x, z = mp(lx, lz)
        put(x, y, z, name)
    return Q, Wl, Dl, mp


ICONS = {   # (рамка, нижний ряд, верхний ряд)
    'mug': ('plank_d', ('hay', 'hay', 'hay'), ('wool_c', 'wool_c', 'wool_c')),
    'anvil': ('plank_d', ('iron', 'iron', 'iron'), (None, 'iron', None)),
    'bread': ('plank_d', ('hay', 'terra', 'hay'), (None, 'hay', None)),
    'coin': ('plank_d', ('hay', 'hay', 'hay'), ('hay', 'wool_c', 'hay')),
    'saw': ('plank_d', ('iron', 'log', 'iron'), ('iron', 'iron', 'iron')),
    'pick': ('plank_d', ('stone', 'stone', 'stone'), ('iron', 'iron', 'iron')),
    'fish': ('plank_d', ('water', 'water', 'water'), (None, 'wool_c', None)),
    'cross': ('plank_d', ('wool_p', 'wool_p', 'wool_p'), (None, 'wool_c', None)),
    'wool': ('plank_d', ('wool_c', 'wool_c', 'wool_c'), ('wool_r', 'wool_c', 'wool_r')),
    'hide': ('plank_d', ('plank_d', 'plank', 'plank_d'), ('hay', 'plank_d', 'hay')),
    'bow': ('plank_d', ('log', 'wool_c', 'log'), ('wool_c', 'log', 'wool_c')),
    'map': ('plank_d', ('sand', 'sand', 'sand'), ('wool_t', 'wool_c', 'wool_r')),
    'book': ('plank_d', ('wool_r', 'wool_r', 'wool_r'), ('wool_p', 'wool_c', 'wool_p')),
}


def signpost(x, z, icon, base=None, face='z'):
    """Вывеска на столбе: по ней сразу видно, что за здание. face — вдоль какой оси стоит доска."""
    b = SURF if base is None else base
    for y in range(b + 1, b + 4):
        put(x, y, z, 'fence')
    frame, low, up = ICONS[icon]
    for i, dx in enumerate((-1, 0, 1)):
        px, pz = (x + dx, z) if face == 'z' else (x, z + dx)
        put(px, b + 4, pz, low[i] or frame)
        put(px, b + 5, pz, up[i] or frame)
        if i != 1:
            put(px, b + 6 - 0, pz, None) if False else None
    for dx in (-1, 1):
        px, pz = (x + dx, z) if face == 'z' else (x, z + dx)
        put(px, b + 3, pz, 'fence') if False else None
    put(x, b + 6, z, 'lantern')


def tavern_decor(x0, z0, w, d, facing, rnd):
    Q, Wl, Dl, mp = LM(x0, z0, w, d, facing)
    b = SURF
    door = Wl // 2
    # столы со стульями из бочек
    for (lx, lz) in ((2, Dl + 3), (Wl - 3, Dl + 3), (Wl // 2, Dl + 5)):
        Q(lx, b + 1, lz, 'fence')
        Q(lx, b + 2, lz, 'plank_d'); Q(lx + 1, b + 2, lz, 'plank_d') if False else None
        Q(lx - 1, b + 1, lz, 'barrel'); Q(lx + 1, b + 1, lz, 'barrel')
        Q(lx, b + 3, lz, 'flower_y')
    # пирамида из бочек
    for (lx, lz, h) in ((Wl - 1, Dl + 1, 2), (Wl, Dl + 1, 1)):
        for y in range(h):
            Q(lx, b + 1 + y, lz, 'barrel')
    # вывеска-кружка
    x, z = mp(door - 3, Dl + 2)
    signpost(x, z, 'mug', face='z' if facing in 'NS' else 'x')
    # фонари по сторонам двери
    Q(door + 2, b + 1, Dl + 1, 'fence'); Q(door + 2, b + 2, Dl + 1, 'lantern')


def smithy_v2(x0, z0, w, d, facing='S', rnd=None):
    """Открытая кузница: каменные стены с трёх сторон, огромная труба с огнём, наковальня, закалочная бочка."""
    rnd = rnd or random.Random(9)
    Q, Wl, Dl, mp = LM(x0, z0, w, d, facing)
    b = SURF
    for lx in range(Wl):
        for lz in range(Dl):
            Q(lx, b, lz, 'cobble' if (lx + lz) % 3 else 'stone')
    for lx in range(Wl):
        for y in range(b + 1, b + 5):
            Q(lx, y, 0, 'stone' if (lx % 4 != 0) else 'log')
    for lz in range(Dl):
        for lx in (0, Wl - 1):
            for y in range(b + 1, b + 3):
                Q(lx, y, lz, 'stone')
    for (lx, lz) in ((0, 0), (Wl - 1, 0), (0, Dl - 1), (Wl - 1, Dl - 1), (Wl // 2, Dl - 1)):
        for y in range(b + 1, b + 5):
            Q(lx, y, lz, 'log')
    for lx in range(Wl):
        Q(lx, b + 5, Dl - 1, 'log'); Q(lx, b + 5, 0, 'log')
    for lz in range(Dl):
        Q(0, b + 5, lz, 'log'); Q(Wl - 1, b + 5, lz, 'log')
    # крыша тёмным сланцем
    i = 0
    while True:
        bb, ff = -1 + i, Dl - 1 + 1 - i
        if bb > ff:
            break
        for lx in range(-1, Wl + 1):
            Q(lx, b + 6 + i, bb, 'roof_s' if (lx + i) % 2 == 0 else 'slate_pd')
            if ff != bb:
                Q(lx, b + 6 + i, ff, 'roof_s' if (lx + i) % 2 == 0 else 'slate_pd')
        for lx in (0, Wl - 1):
            for lz in range(bb + 1, ff):
                Q(lx, b + 6 + i, lz, 'stone')
        i += 1
    top = b + 6 + i
    # огромная труба с горном
    cx_ = Wl - 4
    for y in range(b + 1, top + 4):
        wdt = 1 if y > b + 3 else 2
        for dx in range(-wdt, wdt + 1):
            for dz in range(0, wdt + 2):
                Q(cx_ + dx, y, 1 + dz - 1, 'chimney' if (dx + dz + y) % 5 else 'stone')
    for dx in (-1, 0, 1):
        Q(cx_ + dx, top + 4, 0, 'stone_d')
    Q(cx_, top + 5, 0, 'forge')
    # горн и наковальня
    for dx in (-1, 0, 1):
        Q(cx_ + dx, b + 1, 2, 'stone')
        Q(cx_ + dx, b + 1, 3, 'forge')
        Q(cx_ + dx, b + 2, 3, 'forge') if dx == 0 else None
    Q(cx_ - 4, b + 1, 4, 'log'); Q(cx_ - 4, b + 2, 4, 'iron'); Q(cx_ - 5, b + 2, 4, 'iron')
    # закалочная бочка, уголь, стойка с оружием
    for dx in (-1, 0):
        Q(2 + dx, b + 1, 2, 'water')
    for dx in (-1, 0):
        Q(2 + dx, b + 1, 1, 'barrel'); Q(2 + dx, b + 1, 3, 'barrel')
    for (lx, lz) in ((1, 5), (2, 5), (1, 6)):
        Q(lx, b + 1, lz, 'coal')
    Q(1, b + 2, 5, 'coal')
    for lx in range(3, 7):
        Q(lx, b + 3, 1, 'iron') if lx % 2 else Q(lx, b + 3, 1, 'fence')
    Q(Wl // 2, b + 4, Dl - 1, 'lantern'); Q(2, b + 4, Dl - 1, 'forge'); Q(Wl - 3, b + 4, Dl - 1, 'forge')
    x, z = mp(Wl // 2 - 3, Dl + 2)
    signpost(x, z, 'anvil', face='z' if facing in 'NS' else 'x')
    # дрова и закопчённая земля
    for lz in range(Dl + 1, Dl + 3):
        for lx in range(Wl // 2 + 2, Wl // 2 + 6):
            Q(lx, b, lz, 'coal') if (lx + lz) % 2 else None


def bakery_decor(x0, z0, w, d, facing, rnd):
    Q, Wl, Dl, mp = LM(x0, z0, w, d, facing)
    b = SURF
    # хлебная печь с трубой на боковой стене
    for dx in range(3):
        for dz in range(3):
            Q(Wl + dx, b + 1, 2 + dz, 'stone')
    for dx in range(1, 2):
        for dz in range(1, 2):
            Q(Wl + dx, b + 2, 2 + dz, 'stone')
    Q(Wl, b + 2, 3, 'forge'); Q(Wl, b + 1, 3, 'forge')
    for y in range(b + 3, b + 8):
        Q(Wl + 1, y, 3, 'chimney')
    Q(Wl + 1, b + 8, 3, 'stone_d')
    # прилавок с хлебом и мешки муки
    for dx in range(4):
        Q(1 + dx, b + 1, Dl + 1, 'plank_d')
        Q(1 + dx, b + 2, Dl + 1, 'hay' if dx % 2 == 0 else 'terra')
    for (lx, lz, h) in ((Wl - 1, Dl + 1, 2), (Wl - 2, Dl + 1, 1)):
        for y in range(h):
            Q(lx, b + 1 + y, lz, 'wool_c')
    x, z = mp(Wl // 2 - 3, Dl + 3)
    signpost(x, z, 'bread', face='z' if facing in 'NS' else 'x')


def shop_decor(x0, z0, w, d, facing, rnd):
    Q, Wl, Dl, mp = LM(x0, z0, w, d, facing)
    b = SURF
    for lx in range(1, Wl - 1, 2):
        Q(lx, b + 1, Dl + 1, 'plank_d')
        Q(lx, b + 2, Dl + 1, rnd.choice(('hay', 'flower_r', 'barrel', 'wool_o', 'flower_b')))
    for (lx, h) in ((0, 3), (Wl, 2)):
        for y in range(h):
            Q(lx, b + 1 + y, Dl + 1, 'plank')
    x, z = mp(Wl // 2 + 3, Dl + 3)
    signpost(x, z, 'coin', face='z' if facing in 'NS' else 'x')


def builder_site(x0, z0, w, d, ex0, ez0, ew, ed, rnd):
    """Дом строителя: достроенный дом + недостроенная пристройка с лесами, брёвна и доски."""
    b = SURF
    for x in range(ex0, ex0 + ew):
        for z in range(ez0, ez0 + ed):
            W[(x, b, z)] = 'plank'
    for (x, z) in ((ex0, ez0), (ex0 + ew - 1, ez0), (ex0, ez0 + ed - 1), (ex0 + ew - 1, ez0 + ed - 1),
                   (ex0 + ew // 2, ez0), (ex0 + ew // 2, ez0 + ed - 1)):
        for y in range(b + 1, b + 5):
            put(x, y, z, 'log')
    for x in range(ex0, ex0 + ew):
        for z in (ez0, ez0 + ed - 1):
            put(x, b + 1, z, 'plank'); put(x, b + 2, z, 'plank')
    for z in range(ez0, ez0 + ed):
        put(ex0 + ew - 1, b + 1, z, 'plank'); put(ex0 + ew - 1, b + 2, z, 'plank')
    for x in range(ex0, ex0 + ew):
        for z in (ez0, ez0 + ed - 1):
            put(x, b + 5, z, 'log')
    # стропила без кровли
    for z in range(ez0, ez0 + ed, 2):
        for k, x in enumerate(range(ex0, ex0 + ew)):
            put(x, b + 6 + min(k, ew - 1 - k) // 2, z, 'log')
    # леса и подъёмный блок
    for y in range(b + 1, b + 6):
        put(ex0 + ew, y, ez0 + 1, 'fence'); put(ex0 + ew, y, ez0 + 4, 'fence')
    for z in range(ez0 + 1, ez0 + 5):
        put(ex0 + ew, b + 3, z, 'plank'); put(ex0 + ew, b + 5, z, 'plank')
    for x in range(ex0 - 1, ex0 + 2):
        put(x, b + 7, ez0 + 2, 'log')
    put(ex0 - 1, b + 6, ez0 + 2, 'fence'); put(ex0 - 1, b + 5, ez0 + 2, 'fence'); put(ex0 - 1, b + 4, ez0 + 2, 'plank_d')
    # штабеля
    for (x, z, h) in ((ex0 - 3, ez0 + 6, 3), (ex0 - 2, ez0 + 6, 3), (ex0 - 3, ez0 + 7, 2)):
        for y in range(h):
            put(x, b + 1 + y, z, 'log')
    for (x, z) in ((ex0 + 2, ez0 + ed + 1), (ex0 + 3, ez0 + ed + 1), (ex0 + 4, ez0 + ed + 1)):
        put(x, b + 1, z, 'plank'); put(x, b + 2, z, 'plank')
    put(ex0 + 6, b + 1, ez0 + ed + 1, 'barrel')
    signpost(ex0 - 4, ez0 + 3, 'saw', face='x')


def archive_v2(x0, z0, w, d, tower_side='w'):
    """Архив: каменный зал с пологой крышей и высокая башня с острым шпилем, баннеры, ступени, книги."""
    b = SURF
    walls(x0, z0, w, d, b + 1, 4, 'stone', door=(x0 + w // 2, z0 + d - 1), win_lit=0.6, rnd=random.Random(3))
    for x in range(x0 + 1, x0 + w - 1):
        for z in range(z0 + 1, z0 + d - 1):
            put(x, b + 1, z, 'plank')
    for x in range(x0, x0 + w):
        for z in range(z0, z0 + d):
            if x in (x0, x0 + w - 1) or z in (z0, z0 + d - 1):
                put(x, b + 5, z, 'plank_d')
    roof(x0, z0, w, d, b + 6, 'slate_p', 'x', over=1)
    for dx in range(-3, 4):
        for dz in range(2):
            put(x0 + w // 2 + dx, b, z0 + d + dz, 'stone')
    for dx in (-2, 2):
        for y in (b + 1, b + 2):
            put(x0 + w // 2 + dx, y, z0 + d, 'plank_d')
        put(x0 + w // 2 + dx, b + 3, z0 + d, 'lantern')
    for dx in (-1, 1):
        for y in (b + 3, b + 4, b + 5):
            put(x0 + w // 2 + dx * 4, y, z0 + d - 1, 'wool_p')
    # башня
    tx = x0 - 5 if tower_side == 'w' else x0 + w
    for x in range(tx, tx + 5):
        for z in range(z0 + 2, z0 + 7):
            edge = x in (tx, tx + 4) or z in (z0 + 2, z0 + 6)
            if edge and not ((x in (tx, tx + 4)) and (z in (z0 + 2, z0 + 6))):
                for y in range(b + 1, b + 13):
                    put(x, y, z, 'stone' if y % 4 else 'stone_d')
            elif edge:
                for y in range(b + 1, b + 13):
                    put(x, y, z, 'log')
    for y in (b + 4, b + 8, b + 11):
        for (x, z) in ((tx + 2, z0 + 2), (tx + 2, z0 + 6), (tx, z0 + 4), (tx + 4, z0 + 4)):
            put(x, y, z, 'win')
    for i in range(4):
        for x in range(tx - 1 + i, tx + 6 - i):
            for z in range(z0 + 1 + i, z0 + 8 - i):
                if x in (tx - 1 + i, tx + 5 - i) or z in (z0 + 1 + i, z0 + 7 - i):
                    put(x, b + 13 + i, z, 'slate_p' if (x + z) % 2 else 'slate_pd')
    for y in range(b + 17, b + 20):
        put(tx + 2, y, z0 + 4, 'slate_pd')
    put(tx + 2, b + 20, z0 + 4, 'crystal')
    for y in (b + 6, b + 7):
        put(tx - 1, y, z0 + 4, 'wool_p')
    signpost(x0 + w // 2 + 5, z0 + d + 3, 'book', face='z')


def house_extra(kind, x0, z0, w, d, facing, rnd):
    Q, Wl, Dl, mp = LM(x0, z0, w, d, facing)
    b = SURF
    if kind == 'wood':
        for lx in range(1, 5):
            for y in range(2 if lx % 2 else 3):
                Q(lx, b + 1 + y, -2, 'log')
        Q(5, b + 1, -2, 'iron')
    elif kind == 'laundry':
        for lx in (1, Wl - 2):
            for y in range(1, 4):
                Q(lx, b + y, Dl + 3, 'fence')
        for lx in range(2, Wl - 2):
            Q(lx, b + 3, Dl + 3, 'fence')
            Q(lx, b + 2, Dl + 3, ('wool_c', 'wool_r', 'wool_t', 'wool_p')[lx % 4])
    elif kind == 'coop':
        for (lx, lz) in ((Wl + 1, 1), (Wl + 2, 1), (Wl + 1, 2), (Wl + 2, 2)):
            Q(lx, b + 1, lz, 'fence'); Q(lx, b + 2, lz, 'plank'); Q(lx, b + 3, lz, 'roof_w')
        for lz in range(0, 4):
            for lx in range(Wl, Wl + 4):
                if lx in (Wl, Wl + 3) or lz in (0, 3):
                    Q(lx, b + 1, lz, 'fence') if not (lx in (Wl + 1, Wl + 2) and lz in (1, 2)) else None
        Q(Wl + 1, b + 1, 2, 'hay')
    elif kind == 'garden':
        for lz in range(Dl + 2, Dl + 5):
            for lx in range(1, Wl - 1):
                x, z = mp(lx, lz)
                if (x, SURF, z) in W:
                    W[(x, SURF, z)] = 'farmland' if lz % 2 == 0 else 'path'
                    if lz % 2 == 0:
                        put(x, SURF + 1, z, rnd.choice(('wheat', 'flower_r', 'flower_y', 'flower_b')))
    elif kind == 'well':
        for dx, dz in ((0, 0), (1, 0), (0, 1), (1, 1)):
            Q(Wl + 1 + dx, b, Dl + 1 + dz, 'stone')
        Q(Wl + 1, b + 1, Dl + 1, 'stone'); Q(Wl + 2, b + 1, Dl + 1, 'stone'); Q(Wl + 1, b + 1, Dl + 2, 'stone')
        Q(Wl + 2, b + 1, Dl + 2, 'water')

def chapel(x0, z0, w, d, facing='S', rnd=None):
    """Каменная часовня: нефа с высокой крышей, башня-колокольня со шпилем, кристалл вместо креста."""
    rnd = rnd or random.Random(12)
    cottage(x0, z0, w, d, facing, 'stone', 'slate_p', 1, 'z', chimney=False, flowers=False, rnd=rnd)
    Q, Wl, Dl, mp = LM(x0, z0, w, d, facing)
    b = SURF
    tx0, tz0 = -5, Dl - 5
    for lx in range(tx0, tx0 + 5):
        for lz in range(tz0, tz0 + 5):
            Q(lx, b, lz, 'stone')
            edge = lx in (tx0, tx0 + 4) or lz in (tz0, tz0 + 4)
            if edge:
                corner = lx in (tx0, tx0 + 4) and lz in (tz0, tz0 + 4)
                for y in range(b + 1, b + 12):
                    Q(lx, y, lz, 'log' if corner else ('stone_d' if y % 4 == 0 else 'stone'))
    for y in (b + 1, b + 2):
        Q(tx0 + 2, y, tz0 + 4, None) if False else None
        x, z = mp(tx0 + 2, tz0 + 4)
        W.pop((x, y, z), None)
    Q(tx0 + 2, b + 3, tz0 + 4, 'plank_d')
    for y in (b + 5, b + 8):
        for (lx, lz) in ((tx0 + 2, tz0), (tx0 + 2, tz0 + 4), (tx0, tz0 + 2), (tx0 + 4, tz0 + 2)):
            Q(lx, y, lz, 'win')
    for y in (b + 9, b + 10):                                        # колокольня
        for (lx, lz) in ((tx0 + 2, tz0 + 4), (tx0 + 2, tz0), (tx0, tz0 + 2)):
            x, z = mp(lx, lz)
            W.pop((x, y, z), None)
    Q(tx0 + 2, b + 10, tz0 + 2, 'hay')
    for i in range(5):                                               # шпиль
        for lx in range(tx0 - 1 + i, tx0 + 6 - i):
            for lz in range(tz0 - 1 + i, tz0 + 6 - i):
                if lx in (tx0 - 1 + i, tx0 + 5 - i) or lz in (tz0 - 1 + i, tz0 + 5 - i):
                    Q(lx, b + 12 + i, lz, 'slate_p' if (lx + lz) % 2 else 'slate_pd')
    for y in range(b + 17, b + 20):
        Q(tx0 + 2, y, tz0 + 2, 'slate_pd')
    Q(tx0 + 2, b + 20, tz0 + 2, 'crystal')
    for lx in range(tx0 + 1, tx0 + 4):
        Q(lx, b, tz0 + 5, 'stone')
    Q(tx0 + 1, b + 1, tz0 + 5, 'lantern') if False else None
    x, z = mp(Wl // 2 + 2, Dl + 3)
    signpost(x, z, 'cross', face='z' if facing in 'NS' else 'x')
    for (lx, lz) in ((Wl + 1, 2), (Wl + 1, 3), (Wl + 2, 2)):          # могилы-камни и цветы
        Q(lx, b + 1, lz, 'stone')
    for lx in range(1, Wl - 1, 2):
        Q(lx, b + 1, Dl + 1, rnd.choice(('flower_w', 'flower_b', 'moss')))


def fisherman(x0, z0, w, d, dock_len=8, rnd=None):
    """Дом рыбака: бревенчатый дом на берегу, длинный причал на сваях над рекой, лодка, сети и коптильня."""
    rnd = rnd or random.Random(13)
    cottage(x0, z0, w, d, 'E', 'plank_d', 'roof_w', 1, 'x', rnd=rnd)
    b = SURF
    zc = z0 + d // 2
    for i in range(dock_len):
        x = x0 + w + i
        for zz in (zc - 1, zc, zc + 1):
            put(x, b, zz, 'plank')
        if i % 3 == 0:
            for zz in (zc - 1, zc + 1):
                for y in range(1, b + 1):
                    put(x, y, zz, 'log')
                put(x, b + 1, zz, 'fence')
    put(x0 + w + dock_len - 1, b + 2, zc - 1, 'lantern')
    for dx in range(3):                                              # лодка у причала
        for dz in range(2):
            put(x0 + w + 3 + dx, 1, zc + 3 + dz, 'plank_d')
    put(x0 + w + 4, 2, zc + 3, 'fence'); put(x0 + w + 4, 3, zc + 3, 'wool_c')
    for z in range(z0 - 1, z0 + 3):                                  # сушилка для сетей
        put(x0 + 1, b + 1, z, 'fence')
    for z in range(z0 - 1, z0 + 3):
        put(x0 + 1, b + 3, z, 'fence')
        put(x0 + 1, b + 2, z, 'wool_c')
    for (x, z) in ((x0 + w, z0 - 1), (x0 + w + 1, z0 - 1)):
        put(x, b + 1, z, 'barrel')
    signpost(x0 + w + 1, z0 + d + 1, 'fish', face='z')


def woodcutter(x0, z0, w, d, facing='S', rnd=None):
    rnd = rnd or random.Random(14)
    cottage(x0, z0, w, d, facing, 'plank_d', 'roof_w', 1, 'x', rnd=rnd)
    Q, Wl, Dl, mp = LM(x0, z0, w, d, facing)
    b = SURF
    for lx in range(1, Wl - 1):                                      # поленница под навесом
        for y in range(2 if lx % 2 else 3):
            Q(lx, b + 1 + y, -2, 'log')
    for lx in range(0, Wl):
        Q(lx, b + 4, -2, 'roof_w'); Q(lx, b + 4, -3, 'roof_w')
    for lx in (0, Wl - 1):
        for y in range(1, 4):
            Q(lx, b + y, -3, 'fence')
    for (lx, lz) in ((Wl + 1, 2), (Wl + 2, 2), (Wl + 1, 3)):         # колода с топором
        Q(lx, b + 1, lz, 'log')
    Q(Wl + 2, b + 2, 2, 'iron')
    for (lx, lz) in ((Wl + 1, 6), (Wl + 2, 6), (Wl + 3, 6)):          # козлы и брёвна
        Q(lx, b + 1, lz, 'fence'); Q(lx, b + 2, lz, 'log')
    x, z = mp(Wl // 2 + 3, Dl + 3)
    signpost(x, z, 'saw', face='z' if facing in 'NS' else 'x')


def stonemason(x0, z0, w, d, facing='S', rnd=None):
    rnd = rnd or random.Random(15)
    cottage(x0, z0, w, d, facing, 'stone', 'roof_w', 1, 'x', rnd=rnd)
    Q, Wl, Dl, mp = LM(x0, z0, w, d, facing)
    b = SURF
    for (lx, lz, h, nm) in ((Wl + 1, 1, 3, 'stone'), (Wl + 2, 1, 2, 'stone_d'), (Wl + 1, 2, 2, 'cobble'),
                            (Wl + 3, 2, 1, 'stone'), (Wl + 1, 4, 2, 'stone'), (Wl + 2, 4, 1, 'cobble')):
        for y in range(h):
            Q(lx, b + 1 + y, lz, nm)
    for y in range(1, 6):                                            # подъёмный кран
        Q(-2, b + y, Dl + 1, 'log')
    for lx in range(-2, 2):
        Q(lx, b + 6, Dl + 1, 'log')
    Q(1, b + 5, Dl + 1, 'fence'); Q(1, b + 4, Dl + 1, 'stone')
    Q(2, b + 1, Dl + 2, 'plank_d'); Q(3, b + 1, Dl + 2, 'plank_d'); Q(2, b + 2, Dl + 2, 'iron')
    x, z = mp(Wl // 2 + 2, Dl + 4)
    signpost(x, z, 'pick', face='z' if facing in 'NS' else 'x')


def build_landmarks():
    global N, SURF
    N = 110
    W.clear()
    SURF = 2
    rnd = random.Random(8)
    for x in range(N):
        for z in range(N):
            for y in range(3):
                W[(x, y, z)] = 'dirt'
            W[(x, 2, z)] = 'grass' if rnd.random() > 0.06 else 'dirt'
    for x in range(N):
        for z in (30, 31, 32, 62, 63, 64):
            W[(x, 2, z)] = 'path'
    # ряд 1
    archive_v2(14, 8, 17, 11, 'w')
    smithy_v2(48, 10, 12, 10, 'S', rnd)
    cottage(74, 10, 12, 9, 'S', 'plaster_y', 'terra', 2, 'x', balcony=True, rnd=rnd)
    tavern_decor(74, 10, 12, 9, 'S', rnd)
    # ряд 2
    cottage(8, 40, 9, 8, 'S', 'plaster_p', 'roof_w', 1, 'z', rnd=rnd)
    bakery_decor(8, 40, 9, 8, 'S', rnd)
    cottage(34, 40, 11, 8, 'S', 'plaster_b', 'slate_p', 1, 'x', rnd=rnd)
    shop_decor(34, 40, 11, 8, 'S', rnd)
    stall(50, 41, 5, 3, 'wool_o', 'wool_c'); stall(57, 41, 5, 3, 'wool_t', 'wool_c')
    cottage(70, 40, 9, 8, 'S', 'plaster_w', 'terra', 1, 'x', rnd=rnd)
    builder_site(0, 0, 9, 8, 80, 40, 6, 8, rnd)
    # ряд 3: жилые дома с разными двориками
    for i, (kind, wl, rc, fl_, rg) in enumerate((('wood', 'plaster_w', 'terra', 1, 'x'), ('laundry', 'plaster_b', 'slate_p', 2, 'z'),
                                                  ('coop', 'plaster_y', 'roof_w', 1, 'z'), ('garden', 'plaster_p', 'terra', 1, 'x'),
                                                  ('well', 'plaster_w', 'slate_p', 2, 'x'))):
        x0 = 6 + i * 19
        cottage(x0, 72, 8, 8, 'S', wl, rc, fl_, rg, rnd=rnd)
        house_extra(kind, x0, 72, 8, 8, 'S', rnd)
    chapel(8, 88, 9, 10, 'S', rnd)
    woodcutter(34, 88, 9, 8, 'S', rnd)
    stonemason(60, 88, 9, 8, 'S', rnd)


def shepherd(x0, z0, w, d, facing='S', rnd=None):
    """Пастух: загон с овцами, стог сена, тюки шерсти у стены."""
    rnd = rnd or random.Random(21)
    cottage(x0, z0, w, d, facing, 'plaster_w', 'roof_w', 1, 'x', rnd=rnd)
    Q, Wl, Dl, mp = LM(x0, z0, w, d, facing)
    b = SURF
    for lx in range(Wl + 1, Wl + 9):                                  # загон
        for lz in range(0, 7):
            if lx in (Wl + 1, Wl + 8) or lz in (0, 6):
                Q(lx, b + 1, lz, 'fence')
    for (lx, lz, c) in ((Wl + 3, 2, 'wool_c'), (Wl + 5, 4, 'wool_c'), (Wl + 6, 1, 'wool_r'), (Wl + 3, 5, 'wool_c')):
        Q(lx, b + 1, lz, c); Q(lx + 1, b + 1, lz, c)                  # овцы: тело 2x2 + голова
        Q(lx, b + 2, lz, c); Q(lx + 1, b + 2, lz, c)
        Q(lx + 2, b + 2, lz, 'coal')
    for lx in range(2, 5):                                            # стог и тюки
        for y in range(1, 3 + (lx == 3)):
            Q(lx, b + y, -2, 'hay')
    Q(6, b + 1, -2, 'wool_c'); Q(6, b + 2, -2, 'wool_c'); Q(7, b + 1, -2, 'wool_c')
    for lz in range(1, 5):                                            # корыто
        Q(Wl + 2, b, lz + 1, 'water') if False else None
    Q(Wl + 7, b + 1, 5, 'water')
    x, z = mp(Wl // 2 + 2, Dl + 3)
    signpost(x, z, 'wool', face='z' if facing in 'NS' else 'x')


def tanner(x0, z0, w, d, facing='S', rnd=None):
    """Кожевник: рамы с растянутыми шкурами, чаны, тёмная крыша."""
    rnd = rnd or random.Random(22)
    cottage(x0, z0, w, d, facing, 'plank_d', 'roof_d', 1, 'z', rnd=rnd)
    Q, Wl, Dl, mp = LM(x0, z0, w, d, facing)
    b = SURF
    for k in range(3):                                                # сушильные рамы
        lx = Wl + 1 + k * 3
        for y in range(1, 4):
            Q(lx, b + y, 1, 'fence'); Q(lx + 2, b + y, 1, 'fence')
        for lx2 in range(lx, lx + 3):
            Q(lx2, b + 4, 1, 'log')
        for lx2 in (lx + 1,):
            Q(lx2, b + 2, 1, ('plank', 'hay', 'wool_r')[k]); Q(lx2, b + 3, 1, ('plank', 'hay', 'wool_r')[k])
    for (lx, lz) in ((Wl + 2, 5), (Wl + 5, 5), (Wl + 8, 5)):          # чаны
        for dx in (0, 1):
            for dz in (0, 1):
                Q(lx + dx, b + 1, lz + dz, 'barrel')
        Q(lx, b + 1, lz, 'water'); Q(lx + 1, b + 1, lz + 1, 'moss')
    x, z = mp(Wl // 2 + 2, Dl + 3)
    signpost(x, z, 'hide', face='z' if facing in 'NS' else 'x')


def fletcher(x0, z0, w, d, facing='S', rnd=None):
    """Лучник: мишени на соломе, стойка с луками, зелёная крыша."""
    rnd = rnd or random.Random(23)
    cottage(x0, z0, w, d, facing, 'plaster_y', 'slate_p', 1, 'x', rnd=rnd)
    Q, Wl, Dl, mp = LM(x0, z0, w, d, facing)
    b = SURF
    for k in range(3):                                                # мишени
        lx = Wl + 2 + k * 3
        for y in (1, 2, 3):
            Q(lx, b + y, 2, 'hay'); Q(lx + 1, b + y, 2, 'hay')
        Q(lx, b + 4, 2, 'plank_d'); Q(lx + 1, b + 4, 2, 'plank_d')
        Q(lx, b + 2, 1, 'wool_r'); Q(lx + 1, b + 2, 1, 'wool_c'); Q(lx, b + 3, 1, 'wool_c'); Q(lx + 1, b + 3, 1, 'wool_r')
        Q(lx, b + 1, 1, 'fence'); Q(lx + 1, b + 1, 1, 'fence')
    for lx in range(1, 6):                                            # стойка с луками
        Q(lx, b + 1, -1, 'fence' if lx in (1, 5) else None)
        Q(lx, b + 3, -1, 'log')
    for lx in (1, 5):
        Q(lx, b + 2, -1, 'fence')
    for lx in (2, 3, 4):
        Q(lx, b + 2, -1, 'wool_c')
    x, z = mp(Wl // 2 + 2, Dl + 3)
    signpost(x, z, 'bow', face='z' if facing in 'NS' else 'x')


def cartographer(x0, z0, w, d, facing='S', rnd=None):
    """Картограф: башенка-обсерватория с кристаллом, стол с картой, флаги."""
    rnd = rnd or random.Random(24)
    cottage(x0, z0, w, d, facing, 'plaster_b', 'terra', 2, 'x', balcony=True, rnd=rnd)
    Q, Wl, Dl, mp = LM(x0, z0, w, d, facing)
    b = SURF
    tx, tz = -3, Dl - 3
    for y in range(1, 13):                                            # башенка
        for dx in (0, 1):
            for dz in (0, 1):
                Q(tx + dx, b + y, tz + dz, 'plaster_w' if y % 3 else 'log')
    for dx in (-1, 0, 1, 2):
        for dz in (-1, 0, 1, 2):
            Q(tx + dx, b + 13, tz + dz, 'slate_p')
    Q(tx, b + 14, tz, 'slate_p'); Q(tx + 1, b + 14, tz, 'slate_p'); Q(tx, b + 14, tz + 1, 'slate_p'); Q(tx + 1, b + 14, tz + 1, 'slate_p')
    Q(tx, b + 15, tz, 'crystal')
    for lx in range(Wl + 1, Wl + 4):                                  # стол с картой под навесом
        Q(lx, b + 1, 2, 'plank_d'); Q(lx, b + 1, 3, 'plank_d')
        Q(lx, b + 2, 2, 'sand'); Q(lx, b + 2, 3, 'sand') if lx != Wl + 2 else Q(lx, b + 2, 3, 'wool_t')
    for dz in (1, 4):
        for lx in (Wl + 1, Wl + 3):
            for y in range(2, 5):
                Q(lx, b + y, dz + 0, 'fence') if dz == 4 or y > 2 else None
    for lx in range(Wl + 1, Wl + 4):
        Q(lx, b + 5, 1, 'wool_t'); Q(lx, b + 5, 4, 'wool_t')
    x, z = mp(Wl // 2 + 2, Dl + 3)
    signpost(x, z, 'map', face='z' if facing in 'NS' else 'x')


def build_landmarks2():
    global N, SURF
    N = 64
    W.clear()
    SURF = 2
    rnd = random.Random(31)
    for x in range(N):
        for z in range(N):
            for y in range(3):
                W[(x, y, z)] = 'dirt'
            W[(x, 2, z)] = 'grass' if rnd.random() > 0.06 else 'dirt'
    shepherd(6, 4, 9, 8, 'S', rnd)
    tanner(38, 4, 9, 8, 'S', rnd)
    fletcher(6, 36, 9, 8, 'S', rnd)
    cartographer(38, 36, 9, 8, 'S', rnd)


if __name__ == '__main__' and len(sys.argv) > 2 and sys.argv[2] == 'burnt':
    os.makedirs(sys.argv[1], exist_ok=True)
    build_burnt()
    render(0, oyf=0.08, S=7, tint=(0.92, 0.84, 0.82)).save(os.path.join(sys.argv[1], 'village_burnt_se.png'))
    render(1, oyf=0.08, S=7, tint=(0.92, 0.84, 0.82)).save(os.path.join(sys.argv[1], 'village_burnt_sw.png'))
    print('готово')
elif __name__ == '__main__' and len(sys.argv) > 2 and sys.argv[2] == 'landmarks2':
    os.makedirs(sys.argv[1], exist_ok=True)
    build_landmarks2()
    render(0, oyf=0.1, S=15, size=(1800, 1250)).save(os.path.join(sys.argv[1], 'landmarks2.png'))
    print('готово')
elif __name__ == '__main__' and len(sys.argv) > 2 and sys.argv[2] == 'gallery':
    os.makedirs(sys.argv[1], exist_ok=True)
    build_gallery()
    print('блоков:', len(W))
    render(0, oyf=0.07, S=14, size=(1700, 1150)).save(os.path.join(sys.argv[1], 'houses_gallery.png'))
    print('готово')
elif __name__ == '__main__' and len(sys.argv) > 2 and sys.argv[2] == 'landmarks':
    os.makedirs(sys.argv[1], exist_ok=True)
    build_landmarks()
    print('блоков:', len(W))
    render(0, oyf=0.14, S=9, size=(1800, 1250)).save(os.path.join(sys.argv[1], 'landmarks.png'))
    print('готово')
elif __name__ == '__main__':
    out = sys.argv[1] if len(sys.argv) > 1 else 'docs/village'
    os.makedirs(out, exist_ok=True)
    build_world()
    print('блоков:', len(W))
    render(0).save(os.path.join(out, 'village_view_se.png'))
    render(1).save(os.path.join(out, 'village_view_sw.png'))
    plan().save(os.path.join(out, 'village_plan.png'))
    build_organic()
    print('органичная деревня, блоков:', len(W))
    render(0, oyf=0.08, S=7).save(os.path.join(out, 'village_v2_view_se.png'))
    render(1, oyf=0.08, S=7).save(os.path.join(out, 'village_v2_view_sw.png'))
    plan(cell=8, labels=PLAN2_LABELS, legend=PLAN2_LEGEND).save(os.path.join(out, 'village_v2_plan.png'))
    print('готово')
