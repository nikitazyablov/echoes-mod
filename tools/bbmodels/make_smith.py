"""Кузнец по референсу (Arcania style): python3 tools/bbmodels/make_smith.py"""
import sys, os
sys.path.insert(0, os.path.join(os.path.dirname(__file__), '..'))
from bbmake import Model, flat, mix, mul, h

SKIN = (222, 168, 138); SKIN_D = (186, 128, 100); SKIN_L = (240, 196, 164)
HAIR = (150, 74, 40); HAIR_D = (100, 48, 28); HAIR_L = (190, 106, 58)
RED = (164, 58, 52); RED_D = (118, 38, 38); LEATH = (112, 78, 48); LEATH_D = (74, 50, 32)
IRON = (150, 154, 160); IRON_D = (88, 92, 100); RUST = (176, 96, 44)
APRON = (98, 78, 54); PANTS = (64, 58, 62); BOOT = (116, 76, 46); GOLD = (214, 150, 70)

m = Model('smith')
m.group('body', (0, 12, 0), (6, 0, 0))
m.group('arm_s', (6.5, 23, 0), (28, 0, 0), 'body')
m.group('arm_f', (-6.5, 23, 0), (0, 0, 0), 'body')
m.group('head', (0, 24, 0), (0, 0, 0), 'body')
m.group('leg_a', (-2.5, 12, 0))
m.group('leg_b', (2.5, 12, 0))


def hair(seed=0, light=False):
    def f(face, x, y, w, hh):
        k = (x + (y // 3)) % 3
        c = HAIR_D if k == 0 else (HAIR_L if k == 2 and h(x, y, seed) > 0.5 else HAIR)
        if face == 'down': c = HAIR_D
        return c
    return f


def beard(seed=1):
    def f(face, x, y, w, hh):
        k = (x + y // 2) % 4
        c = HAIR_D if k == 0 else (HAIR_L if k == 2 else HAIR)
        if y == 0 and face in ('north', 'east', 'west'): c = HAIR_L
        if y >= hh - 1 and hh > 2: c = HAIR_D
        return c
    return f


def head_paint(face, x, y, w, hh):
    c = SKIN
    if face == 'north':   # лицо 9x9
        if y == 3 and 1 <= x <= 3 or y == 3 and 5 <= x <= 7: return HAIR_D          # брови
        if y == 2 and x in (3, 5): return HAIR_D
        if y == 4 and x in (2, 6): return (250, 250, 250)
        if y == 4 and x in (3, 5): return (36, 28, 28)
        if y == 4 and x in (1, 7): return SKIN_D
        if y in (5, 6) and x == 4: return SKIN_D
        if y == 6 and x in (3, 5): return mix(SKIN, SKIN_D, 0.4)
        if y in (1, 2): return mix(SKIN, SKIN_D, 0.2) if y == 2 else SKIN
        return SKIN
    if face == 'down': return SKIN_D
    if face == 'up': return HAIR
    return SKIN if y > 2 else HAIR


# --- ноги
for g, x0 in (('leg_a', -4.5), ('leg_b', 0.5)):
    m.cube(g + '_pants', g, (x0, 4, -2.5), (x0 + 4, 12, 2.5), flat(PANTS, seed=3))
    m.cube(g + '_boot', g, (x0 - 0.5, 0, -3.5), (x0 + 4.5, 4.5, 3), flat(BOOT, LEATH_D, mul(BOOT, 1.25), seed=4, speck=0.05))
    m.cube(g + '_toe', g, (x0, 0, -4.2), (x0 + 4, 2.2, -3.5), flat(IRON, IRON_D))
    m.cube(g + '_cuff', g, (x0 - 0.8, 4.5, -3), (x0 + 4.8, 5.8, 3), flat(LEATH, LEATH_D))

# --- торс
m.cube('torso', 'body', (-5, 12, -3), (5, 24, 3), flat(RED, RED_D, mul(RED, 1.2), speck=0.05))
m.cube('apron', 'body', (-4, 5, -4), (4, 23, -3), flat(APRON, mul(APRON, 0.7), mul(APRON, 1.2), seed=7, speck=0.14))
m.cube('apron_rust', 'body', (-2, 6, -4.4), (3, 12, -4), flat(mix(APRON, RUST, 0.45), mul(APRON, 0.6), RUST, seed=9, speck=0.25))
m.cube('strap_l', 'body', (-3.5, 20, -4.5), (-2, 24, -3.5), flat(LEATH, LEATH_D))
m.cube('strap_r', 'body', (2, 20, -4.5), (3.5, 24, -3.5), flat(LEATH, LEATH_D))
m.cube('belt', 'body', (-5.5, 13, -4.5), (5.5, 15.5, 3.5), flat(LEATH, LEATH_D, mul(LEATH, 1.2), seams=4))
m.cube('buckle', 'body', (-1.5, 13.2, -5.2), (1.5, 15.3, -4.5), flat(IRON, IRON_D, (210, 214, 220)))
m.cube('pouch', 'body', (3, 11, -5), (6.5, 14.5, -2), flat(LEATH, LEATH_D, mul(LEATH, 1.2), seed=2))
m.cube('pouch_flap', 'body', (3, 13, -5.4), (6.5, 14.5, -2), flat(mul(LEATH, 0.9), LEATH_D))
m.cube('tongs_a', 'body', (-4.2, 6, -4.8), (-3.4, 14, -4.2), flat(IRON, IRON_D))
m.cube('tongs_b', 'body', (-3, 6, -4.8), (-2.2, 14, -4.2), flat(IRON, IRON_D))
m.cube('chisel', 'body', (-5.2, 8, -4.6), (-4.6, 14, -4.1), flat(IRON, IRON_D, (210, 214, 220)))
m.cube('collar', 'body', (-3.5, 23, -3.4), (3.5, 24.5, -2.6), flat(RED_D, mul(RED_D, 0.7)))
m.cube('shirt_v', 'body', (-1.5, 21, -3.2), (1.5, 24, -3), flat(SKIN_D))

# --- руки
for g, sx in (('arm_s', 1), ('arm_f', -1)):
    x0, x1 = (5, 9.5) if sx > 0 else (-9.5, -5)
    m.cube(g + '_sleeve', g, (x0, 17, -3), (x1, 24, 3), flat(RED, RED_D, mul(RED, 1.2), speck=0.05))
    m.cube(g + '_arm', g, (x0 + 0.3, 10, -2.5), (x1 - 0.3, 17, 2.5), flat(SKIN, SKIN_D, SKIN_L, seed=6, speck=0.06))
    m.cube(g + '_bracer', g, (x0 - 0.3, 11, -3), (x1 + 0.3, 15.5, 3), flat(LEATH, LEATH_D, mul(LEATH, 1.2), seams=3))
    m.cube(g + '_hand', g, (x0 + 0.5, 8, -2), (x1 - 0.5, 11, 2), flat(SKIN, SKIN_D, SKIN_L, seed=8))
m.cube('pauldron', 'arm_s', (4.8, 23.5, -3.8), (10.5, 26.5, 3.8), flat(IRON, IRON_D, (196, 200, 206), seed=11, speck=0.1))
m.cube('pauldron_rim', 'arm_s', (5.3, 22.6, -3.4), (10, 23.6, 3.4), flat(IRON_D, mul(IRON_D, 0.7)))
m.cube('rivet_s', 'arm_s', (9.5, 25.5, -0.5), (10.9, 26.8, 0.5), flat(RUST, mul(RUST, 0.7)))
m.cube('arm_band', 'arm_f', (-10, 17.5, -3.5), (-4.8, 19, 3.5), flat(LEATH, LEATH_D))

# --- молот в правой руке
m.cube('hammer_handle', 'arm_s', (6.7, 7, -1.2), (8.3, 18, 0.4), flat((126, 88, 52), (84, 56, 34), (156, 112, 70), seams=0))
m.cube('hammer_head', 'arm_s', (5.2, 2.5, -3.5), (9.8, 7.5, 2.5), flat(IRON, IRON_D, (204, 208, 214), seed=13, speck=0.08))
m.cube('hammer_band', 'arm_s', (5.8, 7.5, -2.2), (9.2, 8.5, 1.2), flat(IRON_D, mul(IRON_D, 0.7)))

# --- голова
m.cube('head', 'head', (-4.5, 24, -4.5), (4.5, 33, 4.5), head_paint)
m.cube('hair_top', 'head', (-5, 32.5, -5), (5, 35, 5), hair(1))
m.cube('hair_back', 'head', (-5, 25.5, 4.5), (5, 33, 6), hair(2))
m.cube('hair_l', 'head', (4.5, 26, -4.5), (5.5, 33, 4.5), hair(3))
m.cube('hair_r', 'head', (-5.5, 26, -4.5), (-4.5, 33, 4.5), hair(4))
m.cube('hair_tuft', 'head', (-2.5, 35, -3), (2.5, 36.5, 2.5), hair(5))
m.cube('ear_l', 'head', (5.5, 27, -1), (6.5, 30, 1), flat(SKIN, SKIN_D))
m.cube('ear_r', 'head', (-6.5, 27, -1), (-5.5, 30, 1), flat(SKIN, SKIN_D))
# очки на лбу
m.cube('goggle_band', 'head', (-5.2, 30, -5.2), (5.2, 31.8, 5.2), flat(LEATH, LEATH_D))
for nm, x0 in (('goggle_l', 0.5), ('goggle_r', -4.5)):
    m.cube(nm + '_rim', 'head', (x0, 30.5, -5.9), (x0 + 4, 33.5, -5), flat(GOLD, mul(GOLD, 0.6), mul(GOLD, 1.25)))
    m.cube(nm + '_lens', 'head', (x0 + 0.7, 31.2, -6.3), (x0 + 3.3, 32.8, -5.7), flat((52, 62, 74), (30, 36, 46), (110, 130, 150)))
# брови, усы, борода
m.cube('brow_l', 'head', (0.5, 29, -5.2), (4.2, 30.2, -4.5), beard(6))
m.cube('brow_r', 'head', (-4.2, 29, -5.2), (-0.5, 30.2, -4.5), beard(7))
m.cube('nose', 'head', (-1, 26, -5.5), (1, 28, -4.5), flat(SKIN_L, SKIN_D))
m.cube('must', 'head', (-3.5, 24.8, -5.4), (3.5, 26.2, -4.5), beard(8))
m.cube('must_l', 'head', (3, 24.4, -5.2), (4.5, 25.6, -3.5), beard(9))
m.cube('must_r', 'head', (-4.5, 24.4, -5.2), (-3, 25.6, -3.5), beard(10))
m.cube('beard_a', 'head', (-4.7, 21.5, -5.8), (4.7, 25, -4.3), beard(11))
m.cube('beard_b', 'head', (-3.6, 17.5, -5.5), (3.6, 21.5, -4.0), beard(12))
m.cube('beard_c', 'head', (-2.6, 14.5, -5.2), (2.6, 17.5, -4.0), beard(13))
m.cube('braid_l', 'head', (-3.2, 11, -4.8), (-1.0, 14.5, -3.8), beard(14))
m.cube('braid_r', 'head', (1.0, 11, -4.8), (3.2, 14.5, -3.8), beard(15))
m.cube('braid_ring_l', 'head', (-3.5, 12, -5.1), (-0.7, 13, -3.6), flat(GOLD, mul(GOLD, 0.6)))
m.cube('braid_ring_r', 'head', (0.7, 12, -5.1), (3.5, 13, -3.6), flat(GOLD, mul(GOLD, 0.6)))
m.cube('beard_side_l', 'head', (4.3, 24, -4.5), (5.3, 28, 0), beard(16))
m.cube('beard_side_r', 'head', (-5.3, 24, -4.5), (-4.3, 28, 0), beard(17))

used = m.save(os.path.join(os.path.dirname(__file__), 'smith.bbmodel'), os.path.join(os.path.dirname(__file__), 'smith_texture.png'))
print('текстура:', used, 'из 256 строк; кубов:', len(m.cubes))
