"""Стиль кузни по рисункам пользователя: графитовая сталь с заклёпками, тёмно-красные инкрустации, объёмные золотые
уголки-кубики, медные трубы и скобы, золотые щитки с пятнистой фактурой, манометр, табло, решётка, дверца с лавой.
python3 tools/forge_style.py --out <папка>   - превью
(применение к ресурсам добавляется отдельно после одобрения превью)"""
import os, random, sys
from PIL import Image, ImageDraw

# палитра с рисунков пользователя: почти чёрная сине-графитовая сталь, ярко-красные вставки, медные ремни, золотые пластины
K = (14, 15, 22); P0 = (24, 26, 36); P1 = (32, 35, 47); P2 = (46, 50, 64); P3 = (70, 75, 92); P4 = (120, 126, 146)
RD0 = (120, 14, 18); RD1 = (205, 30, 28); RD2 = (245, 80, 55)
GL = (255, 232, 150); G = (240, 196, 92); GM = (208, 156, 64); GD = (150, 104, 42); GK = (96, 62, 30)
CU0 = (122, 64, 44); CU1 = (178, 100, 68); CU2 = (212, 134, 96); CU3 = (238, 170, 128)
LV0 = (178, 52, 12); LV1 = (232, 104, 22); LV2 = (255, 168, 48); LV3 = (255, 228, 116)
WH = (232, 228, 214)
S0, S1, S2, S3, S4 = P0, P1, P2, P3, P4

MATS = ['plinth', 'body', 'gold_plate', 'cap', 'gauge', 'display', 'vent', 'door',
        'mesh', 'copper', 'chimney', 'steel_light', 'anvil_top', 'lava', 'wood', 'hot']


class Cv:
    def __init__(self):
        self.im = Image.new('RGBA', (16, 16))

    def dot(self, x, y, c):
        if 0 <= x < 16 and 0 <= y < 16:
            self.im.putpixel((x, y), tuple(c) + (255,))

    def rect(self, x0, y0, x1, y1, c):
        for y in range(y0, y1 + 1):
            for x in range(x0, x1 + 1):
                self.dot(x, y, c)

    def noise(self, x0, y0, x1, y1, cols, seed, weights=None):
        r = random.Random(seed)
        for y in range(y0, y1 + 1):
            for x in range(x0, x1 + 1):
                self.dot(x, y, r.choices(cols, weights)[0])

    def frame(self, x0, y0, x1, y1, hi, lo):
        self.rect(x0, y0, x1, y0, hi); self.rect(x0, y0, x0, y1, hi)
        self.rect(x0, y1, x1, y1, lo); self.rect(x1, y0, x1, y1, lo)


def panel(cv, seed=1):
    cv.noise(0, 0, 15, 15, [P0, P1, P1, P1, P1], seed, [1, 4, 4, 4, 1])
    cv.rect(0, 0, 15, 0, K); cv.rect(0, 15, 15, 15, K)


def rail_h(cv, y, x0=0, x1=15):
    cv.rect(x0, y, x1, y, CU2); cv.rect(x0, y + 1, x1, y + 1, CU1); cv.rect(x0, y + 2, x1, y + 2, CU0)


def strap_v(cv, x, y0=0, y1=15):
    cv.rect(x, y0, x, y1, CU2); cv.rect(x + 1, y0, x + 1, y1, CU1); cv.rect(x + 2, y0, x + 2, y1, CU0)


def plate(cv, x0, y0, x1, y1):
    """золотая пластина с двумя заклёпками"""
    cv.rect(x0, y0, x1, y1, G)
    cv.rect(x0, y0, x1, y0, GL); cv.rect(x0, y0, x0, y1, GL)
    cv.rect(x0, y1, x1, y1, GD); cv.rect(x1, y0, x1, y1, GD)
    cy = (y0 + y1) // 2
    for x in (x0 + 1, x1 - 2):
        cv.dot(x, cy, GK); cv.dot(x, cy - 1, GL) if cy - 1 > y0 else None


def red_bar(cv, y, x0, x1):
    cv.rect(x0, y, x1, y, RD2); cv.rect(x0, y + 1, x1, y + 1, RD1); cv.rect(x0, y + 2, x1, y + 2, RD0)


def lava(cv, x0, y0, x1, y1, seed):
    cv.noise(x0, y0, x1, y1, [LV0, LV1, LV1, LV2, LV2, LV3], seed, [2, 4, 4, 4, 3, 1])


def lava_slot(cv, x0, x1, y0, y1, seed):
    r = random.Random(seed)
    for y in range(y0, y1 + 1):
        t = (y - y0) / max(1, y1 - y0)
        for x in range(x0, x1 + 1):
            c = LV0 if t < 0.2 else LV1 if t < 0.5 else LV2 if t < 0.8 else LV3
            if r.random() < 0.25:
                c = LV1 if t < 0.5 else LV2
            cv.dot(x, y, c)


def circle(cv, cx, cy, r, c):
    for y in range(16):
        for x in range(16):
            if (x - cx) ** 2 + (y - cy) ** 2 <= r * r + 1:
                cv.dot(x, y, c)


def paint_gauge(cv, cx, cy):
    circle(cv, cx, cy, 4, GD); circle(cv, cx, cy, 3, G); circle(cv, cx, cy, 2, WH)
    cv.dot(cx, cy, P1); cv.dot(cx + 1, cy - 1, RD1); cv.dot(cx + 2, cy - 2, RD1)
    cv.dot(cx - 1, cy - 4, GL)


def paint_display(cv, x0, y0, x1, y1):
    cv.rect(x0, y0, x1, y1, (38, 10, 8)); cv.frame(x0 - 1, y0 - 1, x1 + 1, y1 + 1, GL, GD)
    r = random.Random(5)
    for x in range(x0 + 1, x1, 2):
        for y in range(y0 + 1, y1):
            if r.random() < 0.6:
                cv.dot(x, y, RD1 if r.random() < 0.7 else RD2)


def paint_vent(cv, x0, y0, x1, y1):
    cv.rect(x0, y0, x1, y1, CU1); cv.frame(x0, y0, x1, y1, CU3, CU0)
    cv.rect(x0 + 1, y0 + 1, x1 - 1, y1 - 1, G)
    for x in range(x0 + 2, x1 - 1, 2):
        cv.rect(x, y0 + 2, x, y1 - 2, RD0)


def cpanel(cv, seed):
    """золотая приборная панель в медной рамке"""
    cv.rect(0, 0, 15, 15, CU1)
    cv.frame(0, 0, 15, 15, CU3, CU0)
    cv.noise(2, 2, 13, 13, [G, G, G, GM, GL], seed, [5, 5, 5, 2, 1])
    cv.frame(2, 2, 13, 13, GL, GD)


def tile(name):
    cv = Cv()
    if name == 'plinth':
        panel(cv, 12)
        rail_h(cv, 0); rail_h(cv, 13)
        strap_v(cv, 2, 3, 12)
        red_bar(cv, 6, 5, 14)
        plate(cv, 0, 1, 6, 4); plate(cv, 0, 11, 6, 14)
        for x, y in ((8, 4), (14, 4), (8, 11), (14, 11)):
            cv.dot(x, y, GL)
    elif name == 'body':
        panel(cv, 11)
        rail_h(cv, 0); rail_h(cv, 13)
        red_bar(cv, 6, 0, 3); red_bar(cv, 6, 12, 15)
        cv.rect(0, 3, 1, 12, P2); cv.rect(14, 3, 15, 12, P2)
        for x, y in ((3, 4), (12, 4), (3, 11), (12, 11)):
            cv.dot(x, y, G)
    elif name == 'gold_plate':
        cpanel(cv, 21)
        r = random.Random(9)
        for x in range(4, 12, 2):
            for y in (4, 6, 8, 10):
                if (x + y) % 4 == 0:
                    cv.dot(x, y, GL); cv.dot(x + 1, y + 1, GK)
        for x, y in ((3, 3), (12, 3), (3, 12), (12, 12)):
            cv.dot(x, y, GK)
    elif name == 'cap':
        cv.noise(0, 0, 15, 15, [G, G, GM, GL], 22, [6, 4, 2, 2])
        cv.frame(0, 0, 15, 15, GL, GD)
        cv.rect(5, 5, 10, 10, GM)
        cv.rect(6, 6, 9, 9, CU1); cv.dot(6, 6, CU3); cv.dot(7, 6, CU2); cv.dot(6, 7, CU2)
        cv.dot(9, 9, GK); cv.dot(8, 9, CU0); cv.dot(9, 8, CU0)
    elif name == 'gauge':
        cpanel(cv, 22); cv.rect(3, 3, 12, 12, G); paint_gauge(cv, 8, 8)
    elif name == 'display':
        cpanel(cv, 23); paint_display(cv, 4, 5, 11, 10)
    elif name == 'vent':
        cpanel(cv, 24); paint_vent(cv, 3, 3, 12, 12)
    elif name == 'door':
        panel(cv, 16)
        rail_h(cv, 0); rail_h(cv, 13)
        cv.rect(1, 3, 14, 12, P0); cv.frame(1, 3, 14, 12, P3, K)
        for x0, x1 in ((3, 4), (6, 7), (9, 10), (12, 13)):
            lava_slot(cv, x0, x1, 4, 11, x0)
        plate(cv, 0, 0, 5, 3); plate(cv, 10, 0, 15, 3); plate(cv, 0, 12, 5, 15); plate(cv, 10, 12, 15, 15)
    elif name == 'mesh':
        cv.rect(0, 0, 15, 15, P0)
        for x in range(2, 14, 2):
            for y in range(2, 14, 2):
                cv.dot(x, y, K)
        cv.frame(0, 0, 15, 15, P3, K)
        cv.dot(11, 3, LV2); cv.dot(13, 3, RD1); cv.dot(11, 5, LV3)
    elif name == 'copper':
        cv.noise(0, 0, 15, 15, [CU1, CU1, CU2, CU1], 31)
        cv.rect(0, 0, 15, 1, CU2); cv.rect(0, 2, 15, 2, CU3)
        cv.rect(0, 13, 15, 15, CU0); cv.rect(0, 12, 15, 12, CU1)
    elif name == 'chimney':
        cv.noise(0, 0, 15, 15, [P0, P1, P1, P2], 41)
        for row in range(4):
            y = row * 4
            cv.rect(0, y, 15, y, K)
            for x in range(4 if row % 2 else 0, 16, 8):
                cv.rect(x, y, x, y + 3, K)
    elif name == 'steel_light':
        cv.noise(0, 0, 15, 15, [P3, P3, P2, P4], 51)
        cv.frame(0, 0, 15, 15, P4, P1)
        cv.rect(7, 1, 7, 14, P2)
        for x, y in ((2, 2), (12, 2), (2, 12), (12, 12)):
            cv.dot(x, y, G)
    elif name == 'anvil_top':
        cv.noise(0, 0, 15, 15, [P3, P3, P4, P2], 52)
        cv.frame(0, 0, 15, 15, P4, P1)
        red_bar(cv, 6, 2, 13)
    elif name == 'lava':
        lava(cv, 0, 0, 15, 15, 61)
    elif name == 'wood':
        cv.noise(0, 0, 15, 15, [(92, 60, 36), (80, 52, 30), (104, 70, 42)], 71)
    elif name == 'hot':
        cv.noise(0, 0, 15, 15, [LV1, LV2, LV3, LV2], 81)
    return cv.im


def atlas():
    a = Image.new('RGBA', (64, 64))
    for i, m in enumerate(MATS):
        a.paste(tile(m), ((i % 4) * 16, (i // 4) * 16))
    return a


# ---------- боксы кузни: (x0,x1,y0,y1,z0,z1, бок | (перед, лево), верх) ----------
def caps(x0, x1, y0, y1, z0, z1, s=6, front_only=False):
    out = []
    for x in (x0, x1 - s):
        for z in (z0, z1 - s):
            if front_only and z != z0:
                continue
            out.append((x, x + s, y1 - s, y1, z, z + s, 'cap', 'cap'))
    return out


def lcorner(x, z, y, d):
    """медная Г-образная скоба у нижнего угла: d = (+1/-1 по x, +1/-1 по z)"""
    out = []
    return out


FORGE_BOXES = [
    (0, 80, 0, 16, 0, 48, 'plinth', 'body'),
    (48, 80, 16, 48, 6, 48, 'body', 'body'),
    (48, 64, 16, 32, 0, 6, 'door', 'body'),
    (64, 80, 16, 32, 0, 6, 'gauge', 'body'),
    (48, 64, 32, 48, 0, 6, 'display', 'body'),
    (64, 80, 32, 48, 0, 6, 'vent', 'body'),
    (48, 80, 48, 52, 0, 48, 'gold_plate', 'gold_plate'),
    (54, 74, 52, 62, 16, 40, 'chimney', 'chimney'),
    (52, 76, 62, 64, 14, 42, 'gold_plate', 'gold_plate'),
    (50, 54, 52, 58, 40, 44, 'copper', 'copper'),
    (50, 70, 58, 62, 40, 44, 'copper', 'copper'),
    (44, 48, 20, 25, 22, 27, 'copper', 'copper'),
    (60, 64, 32, 37, -3, 0, 'copper', 'copper'),
    (6, 44, 16, 32, 10, 38, 'body', 'mesh'),
    (5, 45, 30, 32, 9, 39, 'gold_plate', 'gold_plate'),
    (14, 30, 32, 40, 16, 32, 'body', 'body'),
    (6, 44, 40, 46, 8, 40, 'steel_light', 'anvil_top'),
    (2, 6, 40, 46, 16, 32, 'steel_light', 'steel_light'),
    (14, 32, 46, 48, 20, 28, 'hot', 'hot'),
]
FORGE_BOXES = [b for b in FORGE_BOXES if b[4] >= 0]

FURNACE_BOXES = [
    (0, 48, 0, 16, 0, 48, 'plinth', 'body'),
    (4, 44, 16, 40, 8, 44, 'body', 'body'),
    (0, 16, 16, 32, 0, 8, 'gauge', 'body'),
    (16, 32, 16, 32, 0, 8, 'door', 'body'),
    (32, 48, 16, 32, 0, 8, 'vent', 'body'),
    (0, 16, 32, 40, 0, 8, 'body', 'body'),
    (16, 32, 32, 40, 0, 8, 'display', 'body'),
    (32, 48, 32, 40, 0, 8, 'body', 'body'),
    (0, 48, 40, 44, 0, 48, 'gold_plate', 'gold_plate'),
    (16, 32, 44, 48, 16, 32, 'chimney', 'mesh'),
]

# маленькие блоки: горнило (перед, лево, верх) и сердце
CRUCIBLE_BOXES = [
    (0, 16, 0, 16, 0, 16, ('crucible_front', 'crucible_side'), 'mesh'),
] + caps(0, 16, 0, 16, 0, 16, 4)
HEART_BOXES = [
    (0, 16, 0, 16, 0, 16, ('heart_dormant', 'heart_dormant'), 'heart_dormant'),
] + caps(0, 16, 0, 16, 0, 16, 4)
HEART_ACTIVE_BOXES = [
    (0, 16, 0, 16, 0, 16, ('heart_active', 'heart_active'), 'heart_active'),
] + caps(0, 16, 0, 16, 0, 16, 4)


def extra_tile(name):
    cv = Cv()
    if name == 'crucible_front':
        panel(cv, 91); rail_h(cv, 0); rail_h(cv, 13)
        paint_gauge(cv, 4, 5)
        paint_display(cv, 8, 4, 13, 6)
        paint_vent(cv, 7, 8, 13, 12)
        circle(cv, 3, 10, 1, G); cv.dot(3, 10, LV3)
    elif name == 'crucible_side':
        panel(cv, 92); rail_h(cv, 0); rail_h(cv, 13); cv.rect(5, 5, 10, 10, CU1); cv.frame(5, 5, 10, 10, CU3, CU0); cv.rect(6, 6, 9, 9, S0)
    elif name in ('heart_dormant', 'heart_active'):
        panel(cv, 93); rail_h(cv, 0); rail_h(cv, 13)
        cv.frame(3, 3, 12, 12, GL, GD)
        cv.rect(4, 4, 11, 11, K)
        if name == 'heart_dormant':
            cv.rect(5, 5, 10, 10, RD0); cv.rect(6, 6, 9, 9, RD1); cv.dot(6, 6, RD2); cv.dot(7, 6, RD2)
        else:
            lava(cv, 5, 5, 10, 10, 94); cv.rect(7, 7, 8, 8, LV3)
    return cv.im


# ---------- превью ----------
SHADE = {'front': 0.92, 'top': 1.0, 'side': 0.62}


def shade(c, k):
    return tuple(int(v * k) for v in c)


def render(boxes, S=6, sx=0.0, sy=0.0):
    a = atlas().convert('RGB').load()
    extras = {n: extra_tile(n).convert('RGB').load() for n in ('crucible_front', 'crucible_side', 'heart_dormant', 'heart_active')}

    def tex(mat, u, v):
        if mat in extras:
            return extras[mat][int(u) % 16, int(v) % 16]
        i = MATS.index(mat)
        return a[(i % 4) * 16 + int(u) % 16, (i // 4) * 16 + int(v) % 16]
    xmax = max(b[1] for b in boxes); ymax = max(b[3] for b in boxes); zmax = max(b[5] for b in boxes)
    W = int((xmax + zmax * sx) * S) + 40
    H = int((ymax + zmax * sy) * S) + 40
    out = Image.new('RGB', (W, H), (26, 22, 30))
    d = ImageDraw.Draw(out)

    def proj(x, y, z):
        return (20 + (x + z * sx) * S, H - 20 - (y + z * sy) * S)

    def quad(p0, p1, p2, p3, c):
        d.polygon([proj(*p0), proj(*p1), proj(*p2), proj(*p3)], fill=c)

    for b in sorted(boxes, key=lambda b: (b[2], -b[4], b[0])):
        x0, x1, y0, y1, z0, z1, side, top = b
        fs, ls = side if isinstance(side, tuple) else (side, side)
        for x in range(x0, x1):
            for z in range(z0, z1):
                quad((x, y1, z), (x + 1, y1, z), (x + 1, y1, z + 1), (x, y1, z + 1), shade(tex(top, x, z), SHADE['top']))
        if sx > 0:
            for z in range(z0, z1):
                for y in range(y0, y1):
                    quad((x0, y, z), (x0, y, z + 1), (x0, y + 1, z + 1), (x0, y + 1, z), shade(tex(ls, z, 15 - y % 16), SHADE['side']))
        for x in range(x0, x1):
            for y in range(y0, y1):
                quad((x, y, z0), (x + 1, y, z0), (x + 1, y + 1, z0), (x, y + 1, z0), shade(tex(fs, x, 15 - y % 16), SHADE['front']))
    return out


def pair(boxes, S, sx=0.38, sy=0.26):
    a = render(boxes, S, sx, sy)
    b = render(boxes, S, 0, 0)
    w = Image.new('RGB', (a.width + b.width, max(a.height, b.height)), (26, 22, 30))
    w.paste(a, (0, 0)); w.paste(b, (a.width, 0))
    return w


if __name__ == '__main__':
    out_dir = sys.argv[sys.argv.index('--out') + 1] if '--out' in sys.argv else 'docs'
    os.makedirs(out_dir, exist_ok=True)
    pair(FORGE_BOXES, 7).save(out_dir + '/forge_v3_preview.png')
    # блоки: горнило, сердце спящее, сердце активное, горн призыва
    parts = [render(CRUCIBLE_BOXES, 14, 0.38, 0.26), render(HEART_BOXES, 14, 0.38, 0.26),
             render(HEART_ACTIVE_BOXES, 14, 0.38, 0.26), render(FURNACE_BOXES, 6, 0.38, 0.26)]
    W = sum(p.width for p in parts); H = max(p.height for p in parts)
    sheet = Image.new('RGB', (W, H), (26, 22, 30)); x = 0
    for p in parts:
        sheet.paste(p, (x, 0)); x += p.width
    sheet.save(out_dir + '/blocks_v3_preview.png')
    a = atlas(); big = a.resize((512, 512), Image.NEAREST); big.save(out_dir + '/forge_v3_tiles.png')
    print('ok')


# ---------- применение к ресурсам ----------
def apply_small_blocks():
    import json
    R = 'src/main/resources/assets/echoes/'
    T = R + 'textures/block/'

    def png(im, name):
        im.save(T + name + '.png')
    png(extra_tile('crucible_front'), 'forge_crucible_front')
    png(extra_tile('crucible_side'), 'forge_crucible_side')
    top = tile('mesh'); png(top, 'forge_crucible_top')
    png(tile('cap'), 'forge_cap')
    png(extra_tile('heart_dormant'), 'forge_heart_dormant')
    # анимированное активное сердце: 8 кадров, пульс ядра
    frames = Image.new('RGBA', (16, 16 * 8))
    for f in range(8):
        cv = Cv()
        panel(cv, 93); rail_h(cv, 0); rail_h(cv, 13)
        cv.frame(3, 3, 12, 12, GL, GD); cv.rect(4, 4, 11, 11, K)
        lava(cv, 5, 5, 10, 10, 100 + f)
        r = 1 + (f % 4 if f < 4 else 7 - f) * 0  # размер ядра фиксирован, пульсирует яркость
        k = [0, 1, 2, 3, 3, 2, 1, 0][f]
        cv.rect(7 - (k > 1), 7 - (k > 1), 8 + (k > 1), 8 + (k > 1), LV3)
        if k >= 2:
            cv.dot(4, 7, LV1); cv.dot(11, 8, LV1); cv.dot(7, 4, LV1); cv.dot(8, 11, LV1)
        frames.paste(cv.im, (0, 16 * f))
    frames.save(T + 'forge_heart_active.png')
    # сломанное сердце: потухшее, в трещинах, без одного уголка
    cv = Cv()
    panel(cv, 95); rail_h(cv, 0); rail_h(cv, 13)
    cv.frame(3, 3, 12, 12, GD, GK); cv.rect(4, 4, 11, 11, K)
    r = random.Random(4)
    for _ in range(14):
        cv.dot(r.randint(5, 10), r.randint(5, 10), P2)
    for x, y in ((5, 5), (6, 6), (7, 7), (8, 8), (9, 9), (10, 10), (8, 7), (7, 9)):
        cv.dot(x, y, RD0)
    png(cv.im, 'forge_heart_broken')

    def cap_el(x, y, z, tex):
        o = 0.5
        f = {d: {'uv': [3, 3, 13, 13], 'texture': '#cap'} for d in ('north', 'south', 'east', 'west', 'up', 'down')}
        return {'from': [x - o, y - o, z - o], 'to': [x + 4 - o, y + 4 - o, z + 4 - o], 'faces': f}
    caps_el = [cap_el(x, y, z, '#cap') for x in (0.5, 11.5) for y in (0.5, 11.5) for z in (0.5, 11.5)]

    def body_el(faces):
        return {'from': [0, 0, 0], 'to': [16, 16, 16],
                'faces': {d: {'uv': [0, 0, 16, 16], 'texture': t} for d, t in faces.items()}}
    mdl = R + 'models/block/'
    for name, tex in (('forge_heart_dormant', 'forge_heart_dormant'), ('forge_heart_active', 'forge_heart_active'),
                      ('forge_heart_broken', 'forge_heart_broken')):
        faces = {d: '#t' for d in ('north', 'south', 'east', 'west', 'up', 'down')}
        json.dump({'textures': {'t': 'echoes:block/' + tex, 'cap': 'echoes:block/forge_cap', 'particle': 'echoes:block/' + tex},
                   'elements': [body_el(faces)] + (caps_el if name != 'forge_heart_broken' else caps_el[:6])},
                  open(mdl + name + '.json', 'w'))
    faces = {'north': '#front', 'south': '#side', 'east': '#side', 'west': '#side', 'up': '#top', 'down': '#side'}
    json.dump({'textures': {'front': 'echoes:block/forge_crucible_front', 'side': 'echoes:block/forge_crucible_side',
                            'top': 'echoes:block/forge_crucible_top', 'cap': 'echoes:block/forge_cap',
                            'particle': 'echoes:block/forge_crucible_side'},
               'elements': [body_el(faces)] + caps_el}, open(mdl + 'forge_crucible.json', 'w'))
    print('small blocks ok')


if __name__ == '__main__' and '--apply' in sys.argv:
    apply_small_blocks()
