"""Текстура Старца (скин-раскладка 64x64 для HumanoidModel).
Запуск из корня репозитория: python3 tools/gen_elder.py [preview.png]
"""
import random
import sys
from PIL import Image

OUT = 'src/main/resources/assets/echoes/textures/entity/elder.png'

SKIN = (206, 168, 138)
SKIN_D = (174, 136, 110)
HAIR = (228, 228, 238)
HAIR_D = (180, 182, 202)
ROBE = (54, 38, 82)
ROBE_D = (38, 26, 62)
ROBE_L = (98, 68, 138)
HOOD = (68, 48, 104)
HOOD_L = (108, 78, 150)
TRIM = (214, 202, 170)
TRIM_D = (172, 160, 132)
TEAL = (92, 206, 222)
WHITE = (242, 242, 248)
BOOT = (60, 44, 40)
BOOT_D = (42, 30, 28)

img = Image.new('RGBA', (64, 64), (0, 0, 0, 0))
px = img.load()
rnd = random.Random(11)


def shade(c, a=4):
    d = rnd.randint(-a, a)
    return (max(0, min(255, c[0] + d)), max(0, min(255, c[1] + d)), max(0, min(255, c[2] + d)), 255)


def faces(u, v, w, h, d):
    return {
        'top': (u + d, v, w, d),
        'bottom': (u + d + w, v, w, d),
        'right': (u, v + d, d, h),
        'front': (u + d, v + d, w, h),
        'left': (u + d + w, v + d, d, h),
        'back': (u + 2 * d + w, v + d, w, h),
    }


def paint(rect, fn):
    """fn(x, y) в локальных координатах грани -> цвет (r,g,b) или None (прозрачно)."""
    x0, y0, w, h = rect
    for y in range(h):
        for x in range(w):
            c = fn(x, y)
            if c is not None:
                px[x0 + x, y0 + y] = shade(c)


# ---------- голова ----------
head = faces(0, 0, 8, 8, 8)
paint(head['top'], lambda x, y: HAIR)
paint(head['bottom'], lambda x, y: HAIR_D)
paint(head['back'], lambda x, y: HAIR_D if (x + y) % 3 == 0 else HAIR)


def side(front_col):
    def fn(x, y):
        dist = abs(x - front_col)
        if y <= 2:
            return HAIR
        if y >= 5 and dist <= 1:
            return HAIR
        if dist >= 5:
            return HAIR_D
        return SKIN_D if y == 4 else SKIN
    return fn


paint(head['right'], side(7))
paint(head['left'], side(0))


def face(x, y):
    if y <= 1:
        return HAIR if (x + y) % 4 else HAIR_D
    if y == 2:
        return SKIN_D if x in (0, 7) else SKIN
    if y == 3:  # брови
        return HAIR if x in (1, 2, 3, 4, 5, 6) else SKIN
    if y == 4:  # глаза
        if x in (1, 6):
            return WHITE
        if x in (2, 5):
            return TEAL
        return SKIN_D if x in (0, 7) else SKIN
    if y == 5:  # нос и бакенбарды
        if x in (0, 1, 6, 7):
            return HAIR
        return SKIN_D if x in (3, 4) else SKIN
    if y == 6:  # усы
        return HAIR_D if x in (3, 4) else HAIR
    return HAIR if x % 2 else HAIR_D  # борода


paint(head['front'], face)

# ---------- капюшон (слой шляпы) ----------
hat = faces(32, 0, 8, 8, 8)
paint(hat['top'], lambda x, y: HOOD)
paint(hat['right'], lambda x, y: HOOD_L if y == 7 else HOOD)
paint(hat['left'], lambda x, y: HOOD_L if y == 7 else HOOD)
paint(hat['back'], lambda x, y: HOOD_L if y == 7 else HOOD)


def hood_front(x, y):
    if y <= 1:
        return HOOD
    if y == 2:
        return HOOD_L
    if y >= 3 and x in (0, 7):
        return HOOD
    return None


paint(hat['front'], hood_front)

# ---------- тело (мантия, пояс, борода) ----------
body = faces(16, 16, 8, 12, 4)
BEARD_ROWS = {0: (1, 6), 1: (1, 6), 2: (2, 5), 3: (2, 5), 4: (3, 4), 5: (3, 4)}


def torso_front(x, y):
    if y in BEARD_ROWS and BEARD_ROWS[y][0] <= x <= BEARD_ROWS[y][1]:
        return HAIR if (x + y) % 2 else HAIR_D
    if y == 0 and x in (0, 7):
        return ROBE_L
    if y == 8:
        return TEAL if x in (3, 4) else TRIM
    if y == 9:
        return TRIM_D
    if y >= 6 and x in (3, 4):
        return TEAL if y == 7 and False else ROBE_L
    return ROBE_D if x in (0, 7) else ROBE


def torso_plain(x, y):
    if y == 8:
        return TRIM
    if y == 9:
        return TRIM_D
    return ROBE_D if (x + y) % 5 == 0 else ROBE


def torso_back(x, y):
    if y in (3, 4, 5) and x in (3, 4):
        return TEAL if y == 4 else ROBE_L
    return torso_plain(x, y)


paint(body['front'], torso_front)
paint(body['back'], torso_back)
paint(body['right'], torso_plain)
paint(body['left'], torso_plain)
paint(body['top'], lambda x, y: ROBE_L)
paint(body['bottom'], lambda x, y: ROBE_D)


# ---------- руки ----------
def sleeve(x, y):
    if y == 8:
        return TRIM
    if y >= 9:
        return SKIN_D if y == 11 else SKIN
    return ROBE_D if x == 0 else ROBE


for origin in ((40, 16), (32, 48)):
    arm = faces(origin[0], origin[1], 4, 12, 4)
    for name in ('front', 'back', 'right', 'left'):
        paint(arm[name], sleeve)
    paint(arm['top'], lambda x, y: ROBE_L)
    paint(arm['bottom'], lambda x, y: SKIN_D)


# ---------- ноги ----------
def leg(x, y):
    if y >= 9:
        return BOOT_D if y == 11 else BOOT
    return ROBE_D


for origin in ((0, 16), (16, 48)):
    lg = faces(origin[0], origin[1], 4, 12, 4)
    for name in ('front', 'back', 'right', 'left'):
        paint(lg[name], leg)
    paint(lg['top'], lambda x, y: ROBE_D)
    paint(lg['bottom'], lambda x, y: BOOT_D)

img.save(OUT)
print('saved', OUT)
if len(sys.argv) > 1:
    img.resize((512, 512), Image.NEAREST).save(sys.argv[1])
    print('preview', sys.argv[1])
