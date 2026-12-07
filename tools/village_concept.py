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
    'roof_d': (78, 58, 48), 'roof_s': (66, 72, 90), 'roof_w': (112, 76, 48), 'sand': (178, 152, 106),
    'wheat': (206, 184, 72), 'fence': (110, 80, 52),
    # светящиеся
    'lantern': (255, 190, 90), 'soul': (110, 205, 255), 'forge': (255, 122, 34), 'crystal': (176, 96, 255),
    'win': (255, 206, 120),
}
EMIT = {'lantern', 'soul', 'forge', 'crystal', 'win'}
SHAPE = {'wheat': (0.0, 0.6), 'fence': (0.36, 1.0), 'lantern': (0.28, 0.6), 'soul': (0.28, 0.6)}

W = {}   # (x, y, z) -> имя блока


def put(x, y, z, name):
    if 0 <= x < N and 0 <= z < N:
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
        if name not in SHAPE and (x + 1, y, z) in solid and (x, y, z + 1) in solid and (x, y + 1, z) in solid:
            continue
        ins, hh = SHAPE.get(name, (0.0, 1.0))
        x0, x1, z0, z1 = x + ins, x + 1 - ins, z + ins, z + 1 - ins
        y0, y1 = y, y + hh
        c = COL[name]
        j = 1.0 + (hashr.random() - 0.5) * 0.10
        emit = name in EMIT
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
        else:
            cx_, cy_ = P((x0 + x1) / 2, (y0 + y1) / 2, (z0 + z1) / 2)
            r = k * (3.2 if name in ('crystal', 'forge') else 2.4)
            gd.ellipse([cx_ - r, cy_ - r, cx_ + r, cy_ + r], fill=tuple(int(v * 0.55) for v in c))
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
        small_house(hx0, hz0, size - 2, size - 2, rc, 'plank_d', door, rnd=rnd)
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


if __name__ == '__main__':
    out = sys.argv[1] if len(sys.argv) > 1 else 'docs/village'
    os.makedirs(out, exist_ok=True)
    build_world()
    print('блоков:', len(W))
    render(0).save(os.path.join(out, 'village_view_se.png'))
    render(1).save(os.path.join(out, 'village_view_sw.png'))
    plan().save(os.path.join(out, 'village_plan.png'))
    build_big()
    print('большая деревня, блоков:', len(W))
    render(0, oyf=0.10, S=8).save(os.path.join(out, 'village_big_view_se.png'))
    render(1, oyf=0.10, S=8).save(os.path.join(out, 'village_big_view_sw.png'))
    plan(cell=9, labels=PLAN_LABELS, legend=PLAN_LEGEND).save(os.path.join(out, 'village_big_plan.png'))
    print('готово')
