"""Единый стиль кузни (по референсам пользователя): тёмная сталь с красными жилами, золотые уголки, медные трубы,
манометры, решётки с огнём. Плитки, боксы кузни/горна, текстуры сердца и горнила, превью.
python3 tools/forge_style.py            - только превью в docs/
python3 tools/forge_style.py --apply    - записать текстуры/модели в ресурсы (через gen_giant_forge, gen_summon_furnace)"""
import math, os, random, sys
from PIL import Image, ImageDraw

K = (16, 14, 20); S1 = (40, 42, 54); S2 = (66, 70, 86); S3 = (104, 110, 130); S4 = (150, 156, 176)
R1 = (120, 24, 24); R2 = (200, 50, 30); O = (255, 140, 40); OH = (255, 205, 100)
G = (220, 170, 60); GD = (150, 110, 40); GL = (245, 215, 120)
C = (190, 104, 66); CD = (120, 58, 40); CL = (235, 150, 104)
WH = (225, 225, 210)

MATS = ['plinth', 'body', 'body_gold', 'door', 'gauge', 'display', 'vent', 'copper',
        'top_grate', 'band', 'chimney', 'steel_light', 'anvil_top', 'ember', 'wood', 'fire']


class Cv:
    def __init__(self, h=16):
        self.im = Image.new('RGBA', (16, h))
        self.p = self.im.putpixel

    def dot(self, x, y, c):
        if 0 <= x < 16 and 0 <= y < self.im.height:
            self.p((x, y), tuple(c) + (255,))

    def rect(self, x0, y0, x1, y1, c):
        for y in range(y0, y1 + 1):
            for x in range(x0, x1 + 1):
                self.dot(x, y, c)

    def fill(self, c):
        self.rect(0, 0, 15, self.im.height - 1, c)


def body(cv, vein=True, ox=0, oy=0):
    cv.rect(ox, oy, ox + 15, oy + 15, S1)
    cv.rect(ox, oy, ox + 15, oy, K); cv.rect(ox, oy + 15, ox + 15, oy + 15, K)
    cv.rect(ox, oy, ox, oy + 15, K); cv.rect(ox + 15, oy, ox + 15, oy + 15, K)
    cv.rect(ox + 1, oy + 1, ox + 14, oy + 1, S2); cv.rect(ox + 1, oy + 1, ox + 1, oy + 14, S2)
    cv.rect(ox + 2, oy + 14, ox + 14, oy + 14, K)
    if vein:
        cv.rect(ox + 4, oy + 7, ox + 11, oy + 7, R1)
        cv.rect(ox + 5, oy + 8, ox + 10, oy + 8, R2)
        cv.dot(ox + 3, oy + 7, R1); cv.dot(ox + 12, oy + 7, R1)
    for x, y in ((3, 3), (12, 3), (3, 12), (12, 12)):
        cv.dot(ox + x, oy + y, S3)


def brackets(cv, ox=0, oy=0, size=5):
    """золотые уголки по четырём углам плитки"""
    for sx in (0, 1):
        for sy in (0, 1):
            def pt(x, y):
                return (ox + (15 - x if sx else x), oy + (15 - y if sy else y))
            for i in range(size):
                for t in range(2):
                    cv.dot(*pt(i, t), G); cv.dot(*pt(t, i), G)
            for i in range(size):
                cv.dot(*pt(i, 2), GD); cv.dot(*pt(2, i), GD)
            cv.dot(*pt(0, 0), GL); cv.dot(*pt(1, 1), GL)
            cv.dot(*pt(2, 2), GL)


def circle(cv, cx, cy, r, c):
    for y in range(16):
        for x in range(16):
            if (x - cx) ** 2 + (y - cy) ** 2 <= r * r:
                cv.dot(x, y, c)


def gauge(cv, cx, cy, r):
    circle(cv, cx, cy, r, CD); circle(cv, cx, cy, r - 1, C); circle(cv, cx, cy, r - 2, WH)
    cv.dot(cx, cy, K)
    cv.dot(cx + 1, cy - 1, R2); cv.dot(cx + 2, cy - 2, R2)
    cv.dot(cx - r + 2, cy, S3); cv.dot(cx, cy - r + 2, S3)
    cv.dot(cx - 1, cy - r + 1, CL)


def grille(cv, x0, y0, x1, y1):
    cv.rect(x0, y0, x1, y1, GD)
    for y in range(y0 + 1, y1):
        cv.rect(x0 + 1, y, x1 - 1, y, G if (y - y0) % 2 else K)
    cv.rect(x0, y0, x1, y0, GL)


def tile(name):
    cv = Cv()
    if name == 'body':
        body(cv)
    elif name == 'body_gold':
        body(cv, vein=False); brackets(cv)
        cv.rect(5, 7, 10, 7, R1); cv.rect(6, 8, 9, 8, R2)
    elif name == 'plinth':
        body(cv, vein=False)
        cv.rect(2, 11, 13, 11, CD); cv.rect(2, 12, 13, 12, C); cv.rect(2, 13, 13, 13, CD)
        cv.rect(3, 6, 12, 6, R1); cv.rect(3, 7, 12, 7, R2)
        for x in (2, 13):
            cv.dot(x, 3, GL); cv.dot(x, 4, GD)
    elif name == 'door':
        cv.fill(K)
        cv.rect(0, 0, 15, 1, G); cv.rect(0, 14, 15, 15, GD); cv.rect(0, 0, 1, 15, G); cv.rect(14, 0, 15, 15, GD)
        cv.rect(0, 0, 15, 0, GL)
        rnd = random.Random(7)
        for y in range(2, 14):
            for x in range(2, 14):
                t = (y - 2) / 11
                c = R1 if t < 0.25 else R2 if t < 0.55 else O if t < 0.85 else OH
                if rnd.random() < 0.18: c = O if t < 0.55 else OH
                cv.dot(x, y, c)
        for x in (4, 7, 10):
            cv.rect(x, 2, x, 13, GD); cv.dot(x, 2, GL)
        for x, y in ((0, 0), (15, 0), (0, 15), (15, 15)):
            cv.dot(x, y, GL)
    elif name == 'gauge':
        body(cv, vein=False); brackets(cv); gauge(cv, 8, 8, 4)
    elif name == 'display':
        body(cv, vein=False); brackets(cv)
        cv.rect(3, 5, 12, 10, GD); cv.rect(4, 6, 11, 9, K)
        for x, y in ((5, 7), (6, 7), (8, 6), (8, 8), (9, 7), (10, 8), (10, 6)):
            cv.dot(x, y, R2)
        cv.rect(4, 9, 11, 9, R1); cv.rect(3, 5, 12, 5, G)
    elif name == 'vent':
        body(cv, vein=False); brackets(cv); grille(cv, 3, 4, 12, 11)
        cv.dot(2, 13, R2); cv.dot(13, 13, OH)
    elif name == 'copper':
        cv.fill(C)
        cv.rect(0, 0, 15, 1, CD); cv.rect(0, 2, 15, 3, CL); cv.rect(0, 12, 15, 15, CD)
        cv.rect(0, 5, 15, 5, (210, 125, 84))
        for y in range(16):
            cv.dot(0, y, CD); cv.dot(7, y, CD) if y % 4 else None
    elif name == 'top_grate':
        cv.fill(K)
        for i in range(0, 16, 4):
            cv.rect(i, 0, i, 15, S2); cv.rect(0, i, 15, i, S2)
        rnd = random.Random(3)
        for cx in range(1, 16, 4):
            for cy in range(1, 16, 4):
                c = R2 if rnd.random() < 0.6 else O
                cv.rect(cx, cy, cx + 2, cy + 2, c); cv.dot(cx + 1, cy + 1, OH)
        cv.rect(0, 0, 15, 0, GD); cv.rect(0, 15, 15, 15, GD); cv.rect(0, 0, 0, 15, GD); cv.rect(15, 0, 15, 15, GD)
    elif name == 'band':
        cv.fill(G)
        cv.rect(0, 0, 15, 0, GL); cv.rect(0, 1, 15, 1, GL); cv.rect(0, 14, 15, 15, GD)
        cv.rect(0, 7, 15, 8, GD); cv.rect(0, 6, 15, 6, GL)
        for x in (3, 11):
            cv.dot(x, 3, GL); cv.dot(x + 1, 4, GD); cv.dot(x, 11, GL); cv.dot(x + 1, 12, GD)
        cv.rect(0, 0, 0, 15, GD); cv.rect(15, 0, 15, 15, GD)
    elif name == 'chimney':
        cv.fill(S1)
        for row in range(4):
            y = row * 4
            cv.rect(0, y, 15, y, K)
            off = 4 if row % 2 else 0
            for x in range(off, 16, 8):
                cv.rect(x, y, x, y + 3, K)
            cv.rect(0, y + 1, 15, y + 1, S2)
        for x in range(0, 16, 3):
            cv.dot(x, 14, (28, 26, 30))
    elif name == 'steel_light':
        cv.fill(S3)
        cv.rect(0, 0, 15, 0, S4); cv.rect(0, 8, 15, 8, S4)
        cv.rect(0, 7, 15, 7, S2); cv.rect(0, 15, 15, 15, S2); cv.rect(7, 0, 7, 15, S2); cv.rect(15, 0, 15, 15, S2)
        for x, y in ((2, 3), (11, 3), (2, 11), (11, 11)):
            cv.dot(x, y, S4); cv.dot(x + 1, y, S2)
    elif name == 'anvil_top':
        cv.fill(S4)
        cv.rect(0, 0, 15, 0, S3); cv.rect(0, 15, 15, 15, S3); cv.rect(0, 0, 0, 15, S3); cv.rect(15, 0, 15, 15, S3)
        cv.rect(2, 7, 13, 8, R2); cv.rect(2, 6, 13, 6, R1); cv.rect(2, 9, 13, 9, R1)
        for x in range(3, 13, 3):
            cv.dot(x, 7, OH)
    elif name == 'ember':
        cv.fill(O)
        for y in range(16):
            for x in range(16):
                if y % 4 == 0: cv.dot(x, y, R2)
                elif (x + y * 3) % 7 == 0: cv.dot(x, y, OH)
    elif name == 'wood':
        cv.fill((92, 60, 36))
        for y in range(16):
            for x in range(16):
                if y % 4 == 0: cv.dot(x, y, (60, 38, 22))
                elif y % 4 == 1: cv.dot(x, y, (116, 78, 46))
    elif name == 'fire':
        cv.fill(K)
        for y in range(16):
            for x in range(16):
                c = K
                if y >= 5: c = R1
                if y >= 8 and (x + y) % 5 != 0: c = R2
                if y >= 11 and (x * 3 + y) % 4 != 0: c = O
                if y >= 14: c = OH
                cv.dot(x, y, c)
        for x in (1, 5, 9, 13):
            cv.rect(x, 0, x, 15, GD)
    return cv.im


def atlas():
    a = Image.new('RGBA', (64, 64))
    for i, m in enumerate(MATS):
        a.paste(tile(m), ((i % 4) * 16, (i // 4) * 16))
    return a


# ---------- боксы (вид «зритель спереди»: x слева направо, y вверх, z вглубь) ----------
# (x0, x1, y0, y1, z0, z1, сторона, верх)
FORGE_BOXES = [
    (0, 80, 0, 16, 0, 48, 'plinth', 'body'),
    (48, 80, 16, 48, 8, 48, 'body', 'body'),
    (48, 64, 16, 32, 0, 8, 'door', 'body'),
    (64, 80, 16, 32, 0, 8, 'gauge', 'body'),
    (48, 64, 32, 48, 0, 8, 'display', 'body'),
    (64, 80, 32, 48, 0, 8, 'vent', 'body'),
    (46, 82, 48, 52, 6, 50, 'band', 'band'),
    (54, 74, 52, 62, 16, 40, 'chimney', 'chimney'),
    (52, 76, 62, 64, 14, 42, 'band', 'band'),
    (50, 54, 52, 58, 40, 44, 'copper', 'copper'),
    (50, 70, 58, 62, 40, 44, 'copper', 'copper'),
    (44, 48, 20, 25, 22, 27, 'copper', 'copper'),
    (6, 44, 16, 32, 10, 38, 'body_gold', 'top_grate'),
    (5, 45, 30, 32, 9, 39, 'band', 'band'),
    (14, 30, 32, 40, 16, 32, 'body', 'body'),
    (6, 44, 40, 46, 8, 40, 'steel_light', 'anvil_top'),
    (2, 6, 40, 46, 16, 32, 'steel_light', 'steel_light'),
    (14, 32, 46, 48, 20, 28, 'ember', 'ember'),
]

# горн призыва 3x3x3 (в ячейке (1,0,1) стоит Сердце кузни)
FURNACE_BOXES = [
    (0, 48, 0, 16, 0, 48, 'plinth', 'body'),
    (4, 44, 16, 40, 8, 44, 'body', 'body'),
    (0, 16, 16, 32, 0, 8, 'gauge', 'body'),
    (16, 32, 16, 32, 0, 8, 'door', 'body'),
    (32, 48, 16, 32, 0, 8, 'vent', 'body'),
    (0, 16, 32, 48, 0, 8, 'body_gold', 'body'),
    (16, 32, 32, 48, 0, 8, 'display', 'body'),
    (32, 48, 32, 48, 0, 8, 'body_gold', 'body'),
    (2, 46, 40, 44, 4, 46, 'band', 'band'),
    (18, 30, 44, 48, 18, 30, 'chimney', 'top_grate'),
]


# ---------- превью ----------
SHADE = {'front': 0.9, 'top': 1.0, 'side': 0.62}


def shade(c, k):
    return tuple(int(v * k) for v in c)


def render(boxes, S=6, sx=0.5, sy=0.32):
    a = atlas().convert('RGB').load()

    def tex(mat, u, v):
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

    # дальние раньше; при равной глубине нижние раньше
    for b in sorted(boxes, key=lambda b: (b[2], -b[4], b[0])):
        x0, x1, y0, y1, z0, z1, side, top = b
        # верх (y = y1)
        for x in range(x0, x1):
            for z in range(z0, z1):
                quad((x, y1, z), (x + 1, y1, z), (x + 1, y1, z + 1), (x, y1, z + 1), shade(tex(top, x, z), SHADE['top']))
        # левая сторона видна, если глубина уходит вправо-вверх (x = x0)? глубина уходит вправо => видна левая грань
        for z in range(z0, z1):
            for y in range(y0, y1):
                quad((x0, y, z), (x0, y, z + 1), (x0, y + 1, z + 1), (x0, y + 1, z), shade(tex(side, z, 15 - y % 16), SHADE['side']))
        # перед (z = z0)
        for x in range(x0, x1):
            for y in range(y0, y1):
                quad((x, y, z0), (x + 1, y, z0), (x + 1, y + 1, z0), (x, y + 1, z0), shade(tex(side, x, 15 - y % 16), SHADE['front']))
    return out


def sheet():
    a = atlas()
    big = a.resize((a.width * 8, a.height * 8), Image.NEAREST)
    return big


def cubes():
    """горнило/сердце: куб + три грани"""
    return None


if __name__ == '__main__':
    os.makedirs('docs', exist_ok=True)
    out_dir = sys.argv[sys.argv.index('--out') + 1] if '--out' in sys.argv else 'docs'
    a = render(FORGE_BOXES, 7, 0.38, 0.26)
    b = render(FORGE_BOXES, 7, 0, 0)
    w = Image.new('RGB', (a.width + b.width, max(a.height, b.height)), (26, 22, 30))
    w.paste(a, (0, 0)); w.paste(b, (a.width, 0))
    w.save(out_dir + '/forge_v2_preview.png')
    render(FURNACE_BOXES, 9).save(out_dir + '/furnace_v2_preview.png')
    sheet().save(out_dir + '/forge_v2_tiles.png')
    print('ok')
