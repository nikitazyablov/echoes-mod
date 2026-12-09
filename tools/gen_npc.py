#!/usr/bin/env python3
"""Генератор NPC: пишет модель (NpcModel.java) и текстуры (основная и светящаяся) для каждого персонажа.
Все части описаны один раз в таблице ниже: из неё же считается раскладка текстуры (UV) и пишется Java.
Запуск из корня репозитория: python3 tools/gen_npc.py [папка для превью]
"""
import os
import random
import re
import sys

from PIL import Image

K = 2                       # разрешение: 1 единица прежней модели = K единиц и K текселей
TEX_W, TEX_H = 256 * K, 256 * K
VARIANTS = ['elder', 'sentinel', 'smith', 'builder', 'villager_0', 'villager_1', 'villager_2', 'villager_3']
OUT_TEX = 'src/main/resources/assets/echoes/textures/entity'
OUT_GUI = 'src/main/resources/assets/echoes/textures/gui'
OUT_JAVA = 'src/main/java/dev/echoes/client/NpcModel.java'


# ---------------------------------------------------------------- цвета
def clamp(v):
    return max(0, min(255, int(v)))


def mix(a, b, t):
    return tuple(clamp(a[i] + (b[i] - a[i]) * t) for i in range(3))


def mul(c, f):
    return tuple(clamp(x * f) for x in c)


# роль -> (основной, тёмный, светлый)
PAL = {
    'elder': {
        'skin': ((214, 176, 146), (176, 138, 112), (238, 206, 180)),
        'hair': ((228, 228, 240), (176, 178, 202), (252, 252, 255)),
        'tunic': ((58, 42, 96), (36, 26, 64), (92, 70, 136)),
        'sleeve': ((62, 46, 102), (38, 28, 68), (98, 76, 142)),
        'pants': ((40, 30, 66), (26, 18, 46), (62, 48, 96)),
        'robe': ((56, 40, 92), (32, 22, 60), (90, 68, 134)),
        'mantle': ((78, 58, 122), (48, 34, 84), (118, 92, 168)),
        'trim': ((214, 202, 170), (160, 148, 120), (240, 230, 204)),
        'wood': ((98, 72, 54), (62, 44, 34), (138, 106, 78)),
        'gem': ((92, 206, 222), (48, 140, 170), (206, 252, 255)),
        'leather': ((84, 62, 50), (52, 38, 32), (120, 92, 74)),
    },
    'sentinel': {
        'skin': ((200, 154, 124), (164, 118, 94), (224, 182, 150)),
        'hair': ((56, 42, 38), (34, 26, 24), (88, 68, 58)),
        'tunic': ((62, 56, 76), (40, 34, 52), (94, 86, 112)),
        'sleeve': ((66, 60, 82), (42, 36, 56), (98, 90, 118)),
        'pants': ((48, 44, 62), (30, 26, 42), (74, 68, 94)),
        'steel': ((82, 84, 104), (46, 46, 64), (140, 142, 168)),
        'rune': ((104, 60, 140), (62, 34, 90), (160, 104, 204)),
        'wood': ((92, 68, 52), (58, 42, 32), (130, 100, 74)),
        'leather': ((88, 64, 50), (54, 38, 32), (124, 94, 74)),
        'cloth': ((86, 70, 100), (52, 40, 66), (124, 104, 144)),
        'gem': ((214, 118, 255), (140, 60, 190), (250, 210, 255)),
    },
    'smith': {
        'skin': ((190, 138, 106), (150, 104, 78), (214, 164, 130)),
        'hair': ((126, 66, 38), (82, 40, 24), (172, 100, 62)),
        'tunic': ((58, 54, 60), (34, 30, 36), (90, 84, 92)),
        'sleeve': ((70, 62, 64), (44, 38, 40), (104, 94, 96)),
        'pants': ((44, 40, 46), (28, 24, 30), (68, 62, 70)),
        'apron': ((104, 72, 48), (64, 42, 28), (146, 106, 74)),
        'steel': ((92, 92, 106), (52, 52, 66), (152, 152, 170)),
        'wood': ((100, 72, 50), (62, 44, 32), (140, 106, 76)),
        'leather': ((92, 64, 44), (56, 38, 28), (130, 94, 68)),
        'fire': ((255, 142, 44), (214, 74, 22), (255, 218, 124)),
    },
}

PAL['builder'] = {
        'skin': ((206, 160, 128), (168, 122, 96), (228, 188, 156)),
        'hair': ((92, 62, 42), (58, 38, 26), (128, 92, 66)),
        'tunic': ((120, 108, 88), (82, 72, 58), (156, 142, 118)),
        'sleeve': ((126, 112, 92), (88, 76, 62), (162, 148, 122)),
        'pants': ((74, 66, 58), (48, 42, 36), (104, 94, 82)),
        'vest': ((132, 88, 52), (88, 56, 34), (170, 122, 78)),
        'hat': ((196, 156, 70), (142, 108, 44), (228, 192, 104)),
        'steel': ((110, 112, 122), (66, 68, 80), (166, 168, 180)),
        'wood': ((112, 82, 56), (72, 52, 36), (150, 114, 82)),
        'leather': ((94, 68, 48), (58, 40, 30), (132, 98, 70)),
        'paper': ((222, 210, 176), (176, 164, 132), (244, 236, 208)),
    }

def _vil(skin, hair, tunic, pants, accent, hat):
    def tri(c):
        return (c, mul(c, 0.68), mix(c, (255, 255, 255), 0.25))
    return {'skin': tri(skin), 'hair': tri(hair), 'tunic': tri(tunic), 'sleeve': tri(mix(tunic, (255, 255, 255), 0.06)),
            'pants': tri(pants), 'leather': ((92, 66, 48), (56, 40, 30), (128, 96, 72)), 'wood': ((108, 80, 56), (70, 50, 36), (146, 112, 82)),
            'accent': tri(accent), 'hat': tri(hat), 'cloth': tri(mix(tunic, (200, 190, 170), 0.35))}


PAL['villager_0'] = _vil((206, 164, 132), (106, 78, 52), (112, 98, 74), (74, 66, 58), (148, 84, 62), (196, 170, 104))
PAL['villager_1'] = _vil((222, 182, 150), (148, 90, 52), (122, 86, 92), (84, 66, 70), (196, 186, 164), (150, 70, 66))
PAL['villager_2'] = _vil((192, 146, 112), (52, 40, 34), (84, 104, 96), (66, 64, 62), (162, 120, 62), (90, 90, 104))
PAL['villager_3'] = _vil((214, 170, 140), (196, 168, 108), (92, 112, 130), (76, 72, 84), (170, 96, 84), (160, 130, 94))

SHADE = {'top': 1.12, 'bottom': 0.70, 'front': 1.0, 'back': 0.86, 'right': 0.92, 'left': 0.80}


# ---------------------------------------------------------------- таблица частей
class Box:
    def __init__(self, name, parent, size, off, pivot, rot, deform, vis, paint):
        self.name, self.parent, self.size, self.off = name, parent, size, off
        self.pivot, self.rot, self.deform, self.vis, self.paint = pivot, rot, deform, vis, paint
        self.uv = None


B = []


def box(name, parent, size=None, off=(0, 0, 0), pivot=(0, 0, 0), rot=(0, 0, 0), deform=0.0, vis=None, paint=None):
    """Размеры пишутся в «старых» единицах (как у игрока), здесь умножаются на K."""
    size = tuple(int(round(n * K)) for n in size) if size else None
    off = tuple(n * K for n in off)
    pivot = tuple(n * K for n in pivot)
    B.append(Box(name, parent, size, off, pivot, rot, deform * K, vis, paint))


E, S, M = 'elder', 'sentinel', 'smith'
BU = 'builder'
V0, V1, V2, V3 = 'villager_0', 'villager_1', 'villager_2', 'villager_3'
VIL = [V0, V1, V2, V3]

# --- скелет
box('torso', 'root', pivot=(0, 12, 0))
box('body', 'torso', (8, 12, 4), (-4, 0, -2), (0, -12, 0), paint=('cloth', 'tunic'))
box('body_wear', 'body', (8, 12, 4), (-4, 0, -2), deform=0.3, paint=('cloth', 'tunic'))
box('head', 'torso', (8, 8, 8), (-4, -8, -4), (0, -12, 0), paint=('skin', 'skin'))
box('r_arm', 'torso', (4, 12, 4), (-3, -2, -2), (-5, -10, 0), paint=('skin', 'skin'))
box('l_arm', 'torso', (4, 12, 4), (-1, -2, -2), (5, -10, 0), paint=('skin', 'skin'))
box('r_sleeve', 'r_arm', (4, 12, 4), (-3, -2, -2), deform=0.28, paint=('cloth', 'sleeve'))
box('l_sleeve', 'l_arm', (4, 12, 4), (-1, -2, -2), deform=0.28, paint=('cloth', 'sleeve'))
box('r_leg', 'root', (4, 12, 4), (-2, 0, -2), (-1.9, 12, 0), paint=('cloth', 'pants'))
box('l_leg', 'root', (4, 12, 4), (-2, 0, -2), (1.9, 12, 0), paint=('cloth', 'pants'))
box('r_pant', 'r_leg', (4, 12, 4), (-2, 0, -2), deform=0.22, paint=('cloth', 'pants'))
box('l_pant', 'l_leg', (4, 12, 4), (-2, 0, -2), deform=0.22, paint=('cloth', 'pants'))
box('boot_r', 'r_leg', (4, 4, 4), (-2, 8, -2), deform=0.45, paint=('leather', 'leather'))
box('boot_l', 'l_leg', (4, 4, 4), (-2, 8, -2), deform=0.45, paint=('leather', 'leather'))
box('belt', 'body', (8, 2, 4), (-4, 9, -2), deform=0.4, paint=('leather', 'leather'))

# --- Старец
box('robe', 'root', (9, 12, 5), (-4.5, 0, -2.5), (0, 11, 0), vis=[E], paint=('cloth', 'robe'))
box('mantle', 'body', (16, 3, 6), (-8, -1, -3), deform=0.1, vis=[E], paint=('cloth', 'mantle'))
box('cape', 'body', (10, 16, 1), (-5, 0, 0), (0, 1, 2.3), vis=[E], paint=('cloth', 'mantle'))
box('hood_top', 'head', (9, 2, 9), (-4.5, -9.4, -4.5), vis=[E], paint=('cloth', 'mantle'))
box('hood_back', 'head', (9, 8, 2), (-4.5, -7.4, 2.6), vis=[E], paint=('cloth', 'mantle'))
box('hood_l', 'head', (1, 8, 9), (4.1, -7.4, -4.5), vis=[E], paint=('cloth', 'mantle'))
box('hood_r', 'head', (1, 8, 9), (-5.1, -7.4, -4.5), vis=[E], paint=('cloth', 'mantle'))
box('hood_brim', 'head', (9, 1, 1), (-4.5, -9.4, -5.3), vis=[E], paint=('cloth', 'tunic'))
box('hood_tip', 'head', (3, 5, 3), (-1.5, -1, 0), (0, -9, 3.6), (0.55, 0, 0), vis=[E], paint=('cloth', 'mantle'))
box('beard_a', 'head', (6, 5, 2), (-3, -2, -4.9), vis=[E], paint=('hair', 'hair'))
box('beard_b', 'beard_a', (4, 7, 2), (-2, 0, -1), (0, 3, -3.9), vis=[E], paint=('hair', 'hair'))
box('moustache', 'head', (6, 2, 2), (-3, -3.3, -4.9), vis=[E], paint=('hair', 'hair'))
box('staff', 'r_arm', (2, 34, 2), (-1, -22, -1), (-1, 10, -2.5), vis=[E], paint=('wood', 'wood'))
box('staff_head', 'staff', (4, 2, 4), (-2, -24, -2), vis=[E], paint=('bone', 'trim'))
box('staff_gem', 'staff', (3, 5, 3), (-1.5, -29, -1.5), deform=0.2, vis=[E], paint=('gem', 'gem'))
box('prong_l', 'staff', (1, 5, 1), (1.6, -28, -0.5), rot=(0, 0, -0.25), vis=[E], paint=('bone', 'trim'))
box('prong_r', 'staff', (1, 5, 1), (-2.6, -28, -0.5), rot=(0, 0, 0.25), vis=[E], paint=('bone', 'trim'))
box('satchel', 'body', (3, 6, 5), (0, 0, -2.5), (4.9, 8, 0), vis=[E], paint=('leather', 'leather'))

# --- Часовой
box('helmet', 'head', (8, 3, 8), (-4, -8, -4), deform=0.65, vis=[S], paint=('metal', 'steel'))
box('crest', 'head', (1, 3, 8), (-0.5, -12.2, -4), deform=0.1, vis=[S], paint=('cloth', 'rune'))
box('nasal', 'head', (1, 4, 1), (-0.5, -4.5, -4.9), vis=[S], paint=('metal', 'steel'))
box('cheek_l', 'head', (1, 4, 6), (4.6, -4, -3), vis=[S], paint=('metal', 'steel'))
box('cheek_r', 'head', (1, 4, 6), (-5.6, -4, -3), vis=[S], paint=('metal', 'steel'))
box('chest_plate', 'body', (8, 7, 4), (-4, 0, -2), deform=0.7, vis=[S], paint=('metal', 'steel'))
box('plate_rune', 'body', (4, 4, 1), (-2, 1.5, -2.9), vis=[S], paint=('metal', 'rune'))
box('tabard', 'body', (6, 8, 1), (-3, 0, -0.5), (0, 11, -2.7), vis=[S], paint=('cloth', 'cloth'))
box('r_pauldron', 'r_arm', (5, 4, 5), (-3.5, -3.6, -2.5), deform=0.2, vis=[S], paint=('metal', 'steel'))
box('l_pauldron', 'l_arm', (5, 4, 5), (-1.5, -3.6, -2.5), deform=0.2, vis=[S], paint=('metal', 'steel'))
box('r_spike', 'r_arm', (1, 3, 1), (-1.5, -7, -0.5), rot=(0, 0, -0.3), vis=[S], paint=('metal', 'steel'))
box('l_spike', 'l_arm', (1, 3, 1), (0.5, -7, -0.5), rot=(0, 0, 0.3), vis=[S], paint=('metal', 'steel'))
box('greave_r', 'r_leg', (4, 5, 4), (-2, 3, -2), deform=0.5, vis=[S], paint=('metal', 'steel'))
box('greave_l', 'l_leg', (4, 5, 4), (-2, 3, -2), deform=0.5, vis=[S], paint=('metal', 'steel'))
box('vambrace_r', 'r_arm', (4, 4, 4), (-3, 6, -2), deform=0.45, vis=[S], paint=('metal', 'steel'))
box('vambrace_l', 'l_arm', (4, 4, 4), (-1, 6, -2), deform=0.45, vis=[S], paint=('metal', 'steel'))
box('backpack', 'body', (7, 9, 4), (-3.5, 1, 2), vis=[S], paint=('leather', 'leather'))
box('bedroll', 'body', (9, 3, 3), (-4.5, -2.4, 2.4), vis=[S], paint=('cloth', 'cloth'))
box('spear', 'r_arm', (1, 38, 1), (-0.5, -26, -0.5), (-1, 10, -2.5), vis=[S], paint=('wood', 'wood'))
box('spear_head', 'spear', (3, 7, 1), (-1.5, -33, -0.5), vis=[S], paint=('metal', 'steel'))
box('spear_tassel', 'spear', (1, 4, 1), (-0.5, -26, -1.3), vis=[S], paint=('cloth', 'rune'))
box('shield', 'l_arm', (2, 12, 10), (0, -6, -5), (4.2, 5, 0), vis=[S], paint=('metal', 'steel'))
box('shield_boss', 'shield', (2, 4, 4), (1.6, -2, -2), vis=[S], paint=('metal', 'rune'))

# --- Кузнец
box('apron', 'body', (7, 13, 1), (-3.5, 0, -0.5), (0, 1.5, -2.7), vis=[M], paint=('leather', 'apron'))
box('strap_l', 'body', (1, 3, 1), (1.5, -1, -2.6), vis=[M], paint=('leather', 'leather'))
box('strap_r', 'body', (1, 3, 1), (-2.5, -1, -2.6), vis=[M], paint=('leather', 'leather'))
box('bracer_r', 'r_arm', (4, 4, 4), (-3, 6, -2), deform=0.45, vis=[M], paint=('leather', 'leather'))
box('bracer_l', 'l_arm', (4, 4, 4), (-1, 6, -2), deform=0.45, vis=[M], paint=('leather', 'leather'))
box('goggles', 'head', (8, 2, 1), (-4, -7, -4.7), deform=0.35, vis=[M], paint=('leather', 'leather'))
box('lens_l', 'head', (2, 2, 1), (1, -7, -5.3), deform=0.1, vis=[M], paint=('fire', 'fire'))
box('lens_r', 'head', (2, 2, 1), (-3, -7, -5.3), deform=0.1, vis=[M], paint=('fire', 'fire'))
box('hammer', 'r_arm', (2, 16, 2), (-1, -5, -1), (-1, 10, -3), vis=[M], paint=('wood', 'wood'))
box('hammer_head', 'hammer', (10, 6, 6), (-5, 5, -3), vis=[M], paint=('metal', 'steel'))
box('hammer_core', 'hammer', (10, 2, 2), (-5, 7, -1), deform=0.3, vis=[M], paint=('fire', 'fire'))
box('tongs', 'body', (1, 8, 1), (-0.5, 0, -0.5), (-4.8, 9, -1), (0, 0, 0.1), vis=[M], paint=('metal', 'steel'))
box('pad_r', 'r_arm', (5, 3, 5), (-3.5, -3.2, -2.5), deform=0.2, vis=[M], paint=('leather', 'leather'))
box('pad_l', 'l_arm', (5, 3, 5), (-1.5, -3.2, -2.5), deform=0.2, vis=[M], paint=('leather', 'leather'))

# =============== второй проход: объём и мелкие детали ===============
# --- лицо (у всех)
box('nose', 'head', (2, 2, 1), (-1, -3.4, -5.0), vis=[E, S], paint=('skin', 'skin'))
box('nose_big', 'head', (3, 3, 2), (-1.5, -4, -5.6), vis=[M], paint=('skin', 'skin'))
box('brow', 'head', (6, 1, 1), (-3, -4.9, -4.8), paint={E: ('hair', 'hair'), S: ('skin', 'skin'), M: ('hair', 'hair')})
box('ear_l', 'head', (1, 2, 2), (4, -4.5, -1), vis=[M], paint=('skin', 'skin'))
box('ear_r', 'head', (1, 2, 2), (-5, -4.5, -1), vis=[M], paint=('skin', 'skin'))

# --- Старец
box('robe_hem', 'robe', (11, 3, 7), (-5.5, 9, -3.5), vis=[E], paint=('cloth', 'robe'))
box('sash_tail', 'body', (2, 10, 1), (-1, 0, -0.5), (2.6, 11, -2.8), vis=[E], paint=('cloth', 'mantle'))
box('hair_l', 'head', (1, 6, 1), (3.4, -4, -4.8), vis=[E], paint=('hair', 'hair'))
box('hair_r', 'head', (1, 6, 1), (-4.4, -4, -4.8), vis=[E], paint=('hair', 'hair'))
box('hump', 'body', (8, 4, 2), (-4, -1, 2), deform=0.3, vis=[E], paint=('cloth', 'mantle'))
box('pendant_frame', 'body', (4, 5, 1), (-2, 2, -3.0), vis=[E], paint=('bone', 'trim'))
box('pendant_gem', 'body', (2, 3, 1), (-1, 3, -3.4), vis=[E], paint=('gem', 'gem'))
for _i in range(5):
    box('bead_%d' % _i, 'body', (1, 2, 1), (0, 0, 0), (-3.2 + _i * 1.6, 10.8 + (_i % 2) * 0.6, -2.9), vis=[E],
        paint=('bone', 'trim') if _i % 2 == 0 else ('gem', 'gem'))
box('staff_ring_a', 'staff', (3, 1, 3), (-1.5, -8, -1.5), vis=[E], paint=('bone', 'trim'))
box('staff_ring_b', 'staff', (3, 1, 3), (-1.5, 2, -1.5), vis=[E], paint=('bone', 'trim'))
box('prong_f', 'staff', (1, 5, 1), (-0.5, -28, -2.6), rot=(-0.25, 0, 0), vis=[E], paint=('bone', 'trim'))
box('prong_b', 'staff', (1, 5, 1), (-0.5, -28, 1.6), rot=(0.25, 0, 0), vis=[E], paint=('bone', 'trim'))
box('staff_tassel', 'staff', (1, 6, 1), (0, 0, -0.5), (1.4, -8, 0), vis=[E], paint=('cloth', 'mantle'))
for _i in range(3):
    box('shard_%d' % _i, 'staff', (2, 3, 2), (-1, -1.5, -1), (4.5, -31, 0), vis=[E], paint=('gem', 'gem'))
box('satchel_flap', 'satchel', (3, 2, 5), (0, -0.5, -2.5), deform=0.15, vis=[E], paint=('leather', 'leather'))

# --- Часовой
box('horn_l', 'head', (1, 5, 1), (-0.5, -5, -0.5), (4.6, -8.5, 0), (0, 0, -0.7), vis=[S], paint=('bone', 'bone'))
box('horn_r', 'head', (1, 5, 1), (-0.5, -5, -0.5), (-4.6, -8.5, 0), (0, 0, 0.7), vis=[S], paint=('bone', 'bone'))
box('horn_tip_l', 'horn_l', (1, 3, 1), (-0.5, -3, -0.5), (0, -5, 0), (0, 0, -0.45), vis=[S], paint=('bone', 'bone'))
box('horn_tip_r', 'horn_r', (1, 3, 1), (-0.5, -3, -0.5), (0, -5, 0), (0, 0, 0.45), vis=[S], paint=('bone', 'bone'))
box('gorget', 'body', (10, 2, 6), (-5, -1.6, -3), deform=0.1, vis=[S], paint=('metal', 'steel'))
box('face_guard', 'head', (6, 2, 1), (-3, -2, -4.9), vis=[S], paint=('metal', 'steel'))
box('r_pauldron_2', 'r_arm', (6, 2, 6), (-4.2, -0.9, -3), deform=0.1, vis=[S], paint=('metal', 'steel'))
box('l_pauldron_2', 'l_arm', (6, 2, 6), (-1.8, -0.9, -3), deform=0.1, vis=[S], paint=('metal', 'steel'))
for _i, _y in enumerate((3, 5, 7)):
    box('rib_%d' % _i, 'body', (6, 1, 1), (-3, _y, -2.85), vis=[S], paint=('metal', 'steel'))
box('tasset_r', 'r_leg', (5, 5, 1), (-2.5, -1, -2.6), deform=0.1, vis=[S], paint=('metal', 'steel'))
box('tasset_l', 'l_leg', (5, 5, 1), (-2.5, -1, -2.6), deform=0.1, vis=[S], paint=('metal', 'steel'))
box('knee_r', 'r_leg', (3, 3, 2), (-1.5, 6.5, -3.2), deform=0.1, vis=[S], paint=('metal', 'steel'))
box('knee_l', 'l_leg', (3, 3, 2), (-1.5, 6.5, -3.2), deform=0.1, vis=[S], paint=('metal', 'steel'))
box('knee_spike_r', 'r_leg', (1, 2, 1), (-0.5, 7, -4.4), vis=[S], paint=('metal', 'steel'))
box('knee_spike_l', 'l_leg', (1, 2, 1), (-0.5, 7, -4.4), vis=[S], paint=('metal', 'steel'))
box('bandolier', 'body', (2, 11, 1), (-1, -5.5, -0.5), (0, 5, -2.75), (0, 0, 0.65), vis=[S], paint=('leather', 'leather'))
box('pouch_a', 'body', (3, 3, 2), (-1.5, 0, -1), (-3, 10.5, -3.1), vis=[S], paint=('leather', 'leather'))
box('pouch_b', 'body', (3, 3, 2), (-1.5, 0, -1), (3, 10.5, -3.1), vis=[S], paint=('leather', 'leather'))
box('banner', 'spear', (5, 7, 1), (0, 0, -0.5), (0.5, -24, 0), vis=[S], paint=('cloth', 'rune'))
box('rim_t', 'shield', (2, 1, 10), (0, -6.6, -5), deform=0.1, vis=[S], paint=('metal', 'rune'))
box('rim_b', 'shield', (2, 1, 10), (0, 5.6, -5), deform=0.1, vis=[S], paint=('metal', 'rune'))
box('rim_f', 'shield', (2, 12, 1), (0, -6, -5.6), deform=0.1, vis=[S], paint=('metal', 'rune'))
box('rim_k', 'shield', (2, 12, 1), (0, -6, 4.6), deform=0.1, vis=[S], paint=('metal', 'rune'))
box('shield_gem', 'shield', (1, 3, 3), (3.5, -1.5, -1.5), vis=[S], paint=('gem', 'gem'))

# --- Кузнец
box('ponytail_a', 'head', (2, 4, 2), (-1, 0, 0), (0, -6, 4), (0.25, 0, 0), vis=[M], paint=('hair', 'hair'))
box('ponytail_b', 'ponytail_a', (2, 4, 2), (-1, 0, 0), (0, 4, 0.3), (0.2, 0, 0), vis=[M], paint=('hair', 'hair'))
box('beard_m', 'head', (6, 3, 2), (-3, -1.5, -4.9), vis=[M], paint=('hair', 'hair'))
box('braid_l', 'head', (2, 6, 1), (-1, 0, -0.5), (1.8, 1.2, -4.6), vis=[M], paint=('hair', 'hair'))
box('braid_r', 'head', (2, 6, 1), (-1, 0, -0.5), (-1.8, 1.2, -4.6), vis=[M], paint=('hair', 'hair'))
box('braid_ring_l', 'braid_l', (2, 1, 1), (-1, 5, -0.5), deform=0.2, vis=[M], paint=('metal', 'steel'))
box('braid_ring_r', 'braid_r', (2, 1, 1), (-1, 5, -0.5), deform=0.2, vis=[M], paint=('metal', 'steel'))
box('l_plate', 'l_arm', (6, 5, 6), (-2, -4.4, -3), deform=0.2, vis=[M], paint=('metal', 'steel'))
box('l_plate_spike', 'l_arm', (1, 2, 1), (0.5, -6.8, -0.5), vis=[M], paint=('metal', 'steel'))
box('pocket', 'apron', (3, 3, 1), (-1.5, 6, -1.1), vis=[M], paint=('leather', 'leather'))
box('mini_hammer_h', 'body', (1, 5, 1), (-0.5, 0, -0.5), (4.8, 9, -2.2), (0, 0, -0.12), vis=[M], paint=('wood', 'wood'))
box('mini_hammer_head', 'mini_hammer_h', (3, 2, 2), (-1.5, -1.5, -1), vis=[M], paint=('metal', 'steel'))
box('ember', 'body', (2, 2, 1), (-1, 2.4, -3.1), vis=[M], paint=('fire', 'fire'))
box('hammer_spike', 'hammer', (2, 3, 2), (-1, 11, -1), vis=[M], paint=('metal', 'steel'))
box('hammer_ring', 'hammer', (3, 1, 3), (-1.5, -3, -1.5), deform=0.1, vis=[M], paint=('metal', 'steel'))
box('head_band_l', 'hammer', (1, 6, 6), (5.2, 5, -3), deform=0.15, vis=[M], paint=('metal', 'steel'))
box('head_band_r', 'hammer', (1, 6, 6), (-6.2, 5, -3), deform=0.15, vis=[M], paint=('metal', 'steel'))
box('goggle_strap', 'head', (8, 1, 8), (-4, -6, -4), deform=0.35, vis=[M], paint=('leather', 'leather'))


# --- Строитель
box('hat_crown', 'head', (8, 3, 8), (-4, -8, -4), deform=0.65, vis=[BU], paint=('cloth', 'hat'))
box('hat_brim', 'head', (11, 1, 11), (-5.5, -5.4, -5.5), vis=[BU], paint=('cloth', 'hat'))
box('hat_visor', 'head', (7, 1, 3), (-3.5, -5.4, -8.2), vis=[BU], paint=('cloth', 'hat'))
box('hat_stripe', 'head', (8, 1, 8), (-4, -6.2, -4), deform=0.7, vis=[BU], paint=('cloth', 'leather'))
box('vest', 'body', (8, 9, 4), (-4, 0, -2), deform=0.5, vis=[BU], paint=('leather', 'vest'))
box('pencil', 'head', (1, 3, 1), (4.2, -6.3, -2), rot=(0, 0, -0.15), vis=[BU], paint=('wood', 'wood'))
box('tpouch_l', 'body', (3, 4, 2), (-1.5, 0, -1), (3.4, 10.6, -2.9), vis=[BU], paint=('leather', 'leather'))
box('tpouch_r', 'body', (3, 4, 2), (-1.5, 0, -1), (-3.4, 10.6, -2.9), vis=[BU], paint=('leather', 'leather'))
box('ruler', 'body', (1, 9, 1), (-0.5, 0, -0.5), (-4.7, 8.6, -0.4), (0, 0, 0.08), vis=[BU], paint=('wood', 'wood'))
box('plan_tube', 'body', (3, 3, 12), (-1.5, 4, 2), rot=(0, 0, 0.0), vis=[BU], paint=('cloth', 'paper'))
box('plan_cap', 'body', (3, 3, 1), (-1.5, 4, 1.2), deform=0.1, vis=[BU], paint=('leather', 'leather'))
box('mallet', 'r_arm', (2, 12, 2), (-1, -2, -1), (-1, 10, -3), vis=[BU], paint=('wood', 'wood'))
box('mallet_head', 'mallet', (6, 5, 4), (-3, 8, -2), vis=[BU], paint=('wood', 'wood'))
box('mallet_band', 'mallet', (7, 1, 5), (-3.5, 9.5, -2.5), vis=[BU], paint=('metal', 'steel'))
box('knee_pad_r', 'r_leg', (5, 3, 2), (-2.5, 5.4, -2.9), deform=0.1, vis=[BU], paint=('leather', 'leather'))
box('knee_pad_l', 'l_leg', (5, 3, 2), (-2.5, 5.4, -2.9), deform=0.1, vis=[BU], paint=('leather', 'leather'))
box('stubble', 'head', (6, 3, 1), (-3, -2.2, -4.9), vis=[BU], paint=('hair', 'hair'))

# --- Жители (четыре вида одежды и причёски)
box('dress', 'root', (9, 12, 5), (-4.5, 0, -2.5), (0, 11, 0), vis=[V1, V3], paint=('cloth', 'tunic'))
box('dress_hem', 'dress', (10, 2, 6), (-5, 10, -3), vis=[V1, V3], paint=('cloth', 'accent'))
box('apron_v', 'body', (6, 9, 1), (-3, 3, -2.6), vis=[V1], paint=('cloth', 'accent'))
box('long_hair', 'head', (9, 11, 2), (-4.5, -8.4, 2.6), vis=[V1], paint=('hair', 'hair'))
box('hair_cap', 'head', (9, 3, 9), (-4.5, -8.6, -4.5), vis=[V0, V1, V2, V3], paint=('hair', 'hair'))
box('hair_side_l', 'head', (1, 7, 8), (4.1, -8, -3.5), vis=[V1, V3], paint=('hair', 'hair'))
box('hair_side_r', 'head', (1, 7, 8), (-5.1, -8, -3.5), vis=[V1, V3], paint=('hair', 'hair'))
box('braid_v_a', 'head', (2, 5, 2), (-1, 0, 0), (0, -5, 4.3), (0.15, 0, 0), vis=[V3], paint=('hair', 'hair'))
box('braid_v_b', 'braid_v_a', (2, 5, 2), (-1, 0, 0), (0, 5, 0.2), (0.12, 0, 0), vis=[V3], paint=('hair', 'hair'))
box('kerchief', 'head', (9, 3, 9), (-4.5, -8.8, -4.5), vis=[V1], paint=('cloth', 'accent'))
box('straw_brim', 'head', (13, 1, 13), (-6.5, -7.4, -6.5), vis=[V0], paint=('cloth', 'hat'))
box('straw_top', 'head', (8, 3, 8), (-4, -10.2, -4), vis=[V0], paint=('cloth', 'hat'))
box('flat_cap', 'head', (9, 2, 9), (-4.5, -9.2, -4.5), vis=[V2], paint=('cloth', 'hat'))
box('flat_peak', 'head', (8, 1, 3), (-4, -7.6, -7.2), vis=[V2], paint=('cloth', 'hat'))
box('scarf', 'body', (10, 3, 6), (-5, -1.6, -3), vis=[V2], paint=('cloth', 'accent'))
box('scarf_tail', 'body', (2, 8, 1), (-1, 0, -0.5), (2.2, 0.5, -3.1), vis=[V2], paint=('cloth', 'accent'))
box('shawl', 'body', (11, 4, 7), (-5.5, -1.5, -3.5), vis=[V3], paint=('cloth', 'accent'))
box('v_belt', 'body', (8, 2, 4), (-4, 9, -2), deform=0.45, vis=[V0, V2], paint=('leather', 'leather'))
box('basket', 'l_arm', (6, 4, 6), (-2, 7, -3.4), vis=[V3], paint=('wood', 'wood'))
box('basket_handle', 'basket', (6, 3, 1), (-2, 4, -0.5), vis=[V3], paint=('wood', 'wood'))
box('v_sleeves_roll', 'r_arm', (4, 3, 4), (-3, 3, -2), deform=0.3, vis=[V0, V2], paint=('cloth', 'tunic'))

PAL['sentinel']['bone'] = ((214, 202, 170), (160, 148, 120), (240, 230, 204))

NAMES = {b.name for b in B}
BY = {b.name: b for b in B}


def visible(b, variant):
    return b.vis is None or variant in b.vis


def spec_for(b, variant):
    p = b.paint
    if isinstance(p, dict):
        return p.get(variant)
    return p


# ---------------------------------------------------------------- раскладка UV
def pack():
    items = [b for b in B if b.size]
    items.sort(key=lambda b: -(b.size[1] + b.size[2]))
    x = y = rowh = 0
    for b in items:
        w, h, d = b.size
        w, h, d = int(w), int(h), int(d)
        bw, bh = 2 * (d + w), d + h
        if x + bw > TEX_W:
            x, y, rowh = 0, y + rowh, 0
        b.uv = (x, y)
        x += bw
        rowh = max(rowh, bh)
    if y + rowh > TEX_H:
        raise SystemExit('текстура не влезла: нужно %d строк' % (y + rowh))
    return y + rowh


def face_rects(b):
    u, v = b.uv
    w, h, d = (int(n) for n in b.size)
    return {'top': (u + d, v, w, d), 'bottom': (u + d + w, v, w, d), 'right': (u, v + d, d, h),
            'front': (u + d, v + d, w, h), 'left': (u + d + w, v + d, d, h),
            'back': (u + 2 * d + w, v + d, w, h)}


# ---------------------------------------------------------------- рисование
def soften(c, amount=0.14):
    """Приглушает насыщенность: персонажи в спокойных цветах, не «игрушечные»."""
    g = 0.3 * c[0] + 0.59 * c[1] + 0.11 * c[2]
    return tuple(clamp(v + (g - v) * amount) for v in c)


def fill_face(px, rect, face, style, cols, rnd, seed):
    x0, y0, w, h = rect
    base, dark, light = cols
    sh = SHADE[face]
    for y in range(h):
        for x in range(w):
            c = base
            if style == 'cloth':
                if (x + seed) % 3 == 0:
                    c = mix(base, dark, 0.18)
                r = rnd.random()
                if r < 0.04:
                    c = mix(base, light, 0.35)
                elif r < 0.07:
                    c = mix(base, dark, 0.35)
                if y == h - 1:
                    c = mix(c, dark, 0.5)
            elif style == 'metal':
                c = mix(base, light, 0.16) if y % 3 == 0 else base
                if x == 0 or y == 0:
                    c = mix(c, light, 0.55)
                if x == w - 1 or y == h - 1:
                    c = mix(c, dark, 0.6)
                if w > 3 and h > 3 and x in (1, w - 2) and y in (1, h - 2):
                    c = dark
                if rnd.random() < 0.06:
                    c = mix(c, dark, 0.45)
            elif style == 'leather':
                c = mix(base, dark, rnd.random() * 0.16)
                if w >= 7 and h >= 7 and (x in (1, w - 2) or y in (1, h - 2)) and (x + y) % 3 == 0:
                    c = mix(base, light, 0.45)
            elif style == 'skin':
                c = mix(base, dark, rnd.random() * 0.07)
                if rnd.random() < 0.015:
                    c = mix(base, light, 0.3)
            elif style == 'hair':
                if (x * 3 + y + seed) % 4 == 0:
                    c = mix(base, dark, 0.6)
                elif rnd.random() < 0.22:
                    c = mix(base, light, 0.7)
            elif style == 'wood':
                if (x + seed) % 2 == 0:
                    c = mix(base, dark, 0.35)
                if rnd.random() < 0.05:
                    c = dark
                elif rnd.random() < 0.06:
                    c = light
            elif style == 'bone':
                c = mix(base, dark, rnd.random() * 0.4)
                if y == 0 or x == 0:
                    c = mix(c, light, 0.5)
            elif style == 'gem':
                t = (x + y) / float(max(1, w + h - 2))
                c = mix(dark, light, 0.25 + 0.7 * (1 - abs(t - 0.5) * 1.4))
                if (x + y) % 3 == 0:
                    c = mix(c, light, 0.35)
            elif style == 'fire':
                t = rnd.random()
                c = mix(dark, light, t * 0.9)
            else:
                c = base
            if style not in ('gem', 'fire'):
                if y == h - 1 or x == w - 1:
                    c = mix(c, dark, 0.18)
                c = mul(c, sh * (1.1 - 0.24 * y / max(1, h - 1)))
            c = soften(c)
            px[x0 + x, y0 + y] = c + (255,)


def put(px, rect, x, y, col):
    """x, y — в «старых» пикселях (сетка 1/K), рисуется блок K x K."""
    x0, y0, w, h = rect
    if 0 <= x * K < w and 0 <= y * K < h:
        for dy in range(K):
            for dx in range(K):
                if x * K + dx < w and y * K + dy < h:
                    px[x0 + x * K + dx, y0 + y * K + dy] = tuple(col) + (255,)


def paint_head(px, b, variant, rnd):
    r = face_rects(b)
    pal = PAL[variant]
    skin, skin_d, skin_l = pal['skin']
    hair, hair_d, hair_l = pal['hair']
    front = r['front']

    def hair_px(rect, x, y, k=0):
        put(px, rect, x, y, (hair, hair_d, hair_l)[(x * 3 + y * 5 + k) % 3 if rnd.random() < 0.5 else 0])

    if variant == E:
        for face in ('top', 'back'):
            fx, fy, fw, fh = r[face]
            fw //= K; fh //= K
            for y in range(fh):
                for x in range(fw):
                    hair_px(r[face], x, y)
        for face in ('right', 'left'):
            for y in range(8):
                for x in range(8):
                    if y < 3 or x > 4 or (y < 6 and x > 2):
                        hair_px(r[face], x, y)
        for x in range(8):
            for y in (0, 1):
                hair_px(front, x, y)
        for x in (0, 7):
            for y in (2, 3, 4):
                hair_px(front, x, y)
        for x in (1, 2, 3, 4, 5, 6):
            hair_px(front, x, 3)
        for x in (2, 5):
            put(px, front, x, 4, pal['gem'][0])
        for x in (1, 6):
            put(px, front, x, 4, skin_d)
        put(px, front, 3, 5, skin_d)
        put(px, front, 4, 5, skin_d)
        for x in range(1, 7):
            hair_px(front, x, 6)
            hair_px(front, x, 7)
    elif variant == S:
        for face in ('top', 'back'):
            fw, fh = r[face][2] // K, r[face][3] // K
            for y in range(fh):
                for x in range(fw):
                    if face == 'top' or y < 5:
                        hair_px(r[face], x, y)
        for face in ('right', 'left'):
            for y in range(8):
                for x in range(8):
                    if y < 3 and x > 2:
                        hair_px(r[face], x, y)
        for x in range(8):
            hair_px(front, x, 0)
            if x in (0, 1, 6, 7):
                hair_px(front, x, 1)
        for x in (1, 2, 5, 6):
            put(px, front, x, 3, hair_d)
        put(px, front, 1, 4, (232, 232, 238))
        put(px, front, 2, 4, (74, 52, 40))
        put(px, front, 5, 4, (74, 52, 40))
        put(px, front, 6, 4, (232, 232, 238))
        put(px, front, 3, 5, skin_d)
        put(px, front, 4, 5, skin_d)
        for x in (3, 4):
            put(px, front, x, 6, (126, 78, 66))
        for (x, y) in ((6, 2), (6, 3), (5, 4), (5, 5), (4, 6)):
            put(px, front, x, y, (156, 78, 74))
        for (x, y) in ((1, 6), (2, 7), (5, 7), (6, 6), (3, 7)):
            put(px, front, x, y, mix(skin, hair_d, 0.4))
    elif variant == BU or variant in VIL:
        for face in ('top', 'back'):
            fw, fh = r[face][2] // K, r[face][3] // K
            for y in range(fh):
                for x in range(fw):
                    if face == 'top' or y < (6 if variant in (V1, V3) else 4):
                        hair_px(r[face], x, y)
        for face in ('right', 'left'):
            for y in range(8):
                for x in range(8):
                    if y < 2 or (variant in (V1, V3) and x > 4 and y < 6):
                        hair_px(r[face], x, y)
        for x in range(8):
            hair_px(front, x, 0)
            if variant != BU and (x in (0, 1, 2, 5, 6, 7) or variant == V2):
                hair_px(front, x, 1)
        for x in (1, 2, 5, 6):
            put(px, front, x, 3, hair_d)
        pup = {BU: (70, 50, 38), V0: (70, 96, 60), V1: (60, 90, 120), V2: (58, 42, 34), V3: (96, 70, 44)}[variant]
        put(px, front, 1, 4, (232, 232, 238))
        put(px, front, 2, 4, pup)
        put(px, front, 5, 4, pup)
        put(px, front, 6, 4, (232, 232, 238))
        put(px, front, 3, 5, skin_d)
        put(px, front, 4, 5, skin_d)
        for x in (3, 4):
            put(px, front, x, 6, (150, 84, 76))
        if variant in (V1, V3):
            for x in (1, 6):
                put(px, front, x, 5, mix(skin, (220, 120, 110), 0.35))
        if variant == BU:
            for x in (2, 3, 4, 5):
                hair_px(front, x, 5, 2)
            for x in (1, 2, 5, 6):
                put(px, front, x, 7, mix(skin, hair_d, 0.5))
    else:  # кузнец
        for face in ('top', 'back'):
            fw, fh = r[face][2] // K, r[face][3] // K
            for y in range(fh):
                for x in range(fw):
                    if face == 'top' or y < 3:
                        hair_px(r[face], x, y)
        for face in ('right', 'left'):
            for y in range(8):
                for x in range(8):
                    if y < 2 or (y >= 5 and x > 0):
                        hair_px(r[face], x, y)
        for x in range(8):
            hair_px(front, x, 0)
        for x in (1, 2, 3, 4, 5, 6):
            hair_px(front, x, 3)
        put(px, front, 1, 4, (226, 224, 224))
        put(px, front, 2, 4, (60, 40, 30))
        put(px, front, 5, 4, (60, 40, 30))
        put(px, front, 6, 4, (226, 224, 224))
        put(px, front, 3, 5, skin_d)
        put(px, front, 4, 5, skin_d)
        put(px, front, 3, 4, skin_d)
        put(px, front, 4, 4, skin_d)
        for y in (6, 7):
            for x in range(8):
                hair_px(front, x, y, 1)
        for x in (3, 4):
            put(px, front, x, 6, (110, 52, 40))
        for (x, y) in ((6, 2), (7, 3), (0, 3)):
            put(px, front, x, y, mix(skin, (30, 26, 26), 0.55))


def paint_variant(variant):
    img = Image.new('RGBA', (TEX_W, TEX_H), (0, 0, 0, 0))
    px = img.load()
    pal = PAL[variant]
    for i, b in enumerate(B):
        if not b.size or not visible(b, variant):
            continue
        spec = spec_for(b, variant)
        if not spec:
            continue
        style, role = spec
        if role not in pal:
            raise SystemExit('нет роли %s у %s (часть %s)' % (role, variant, b.name))
        rnd = random.Random(sum(map(ord, variant + b.name)))
        for face, rect in face_rects(b).items():
            fill_face(px, rect, face, style, pal[role], rnd, i)
        if b.name == 'head':
            paint_head(px, b, variant, rnd)
    paint_details(px, variant)
    return img


def paint_details(px, variant):
    """Рисунки поверх: руны, пряжки, ожоги, швы."""
    pal = PAL[variant]

    def part(name):
        return face_rects(BY[name])

    if variant == E:
        t, td, tl = pal['trim']
        f = part('robe')['front']
        for y in range(f[3] // K):
            put(px, f, 4, y, td)
        for x in range(f[2] // K):
            put(px, f, x, f[3] // K - 1, t)
            put(px, f, x, f[3] // K - 2, td)
        for face in ('front', 'back', 'right', 'left'):
            rr = part('mantle')[face]
            for x in range(rr[2] // K):
                put(px, rr, x, rr[3] // K - 1, t)
        g = pal['gem'][0]
        f = part('body_wear')['front']
        for (x, y) in ((3, 2), (4, 2), (3, 3), (4, 3)):
            put(px, f, x, y, g)
        for (x, y) in ((3, 1), (4, 1), (2, 2), (5, 2)):
            put(px, f, x, y, t)
        f = part('belt')['front']
        for x in (3, 4):
            put(px, f, x, 0, t)
            put(px, f, x, 1, t)
    elif variant == S:
        r = pal['rune'][2]
        f = part('plate_rune')['front']
        for (x, y) in ((1, 0), (2, 0), (0, 1), (3, 1), (1, 2), (2, 2), (1, 3), (2, 3)):
            put(px, f, x, y, pal['gem'][0])
        for face in ('right', 'left'):
            f = part('shield')[face]
            for (x, y) in ((4, 2), (5, 2), (3, 3), (6, 3), (4, 5), (5, 5), (4, 7), (5, 7), (3, 9), (6, 9)):
                put(px, f, x, y, r)
        f = part('tabard')['front']
        for y in range(f[3] // K):
            put(px, f, 2, y, pal['rune'][2])
            put(px, f, 3, y, pal['rune'][2])
        f = part('helmet')['front']
        for x in range(f[2] // K):
            put(px, f, x, f[3] // K - 1, pal['rune'][0])
    elif variant == M:
        a = pal['apron']
        f = part('apron')['front']
        for (x, y) in ((1, 3), (2, 3), (3, 3), (4, 3), (5, 3)):
            put(px, f, x, y, a[1])
        for y in (9, 10):
            for x in (1, 5):
                put(px, f, x, y, a[1])
        for (x, y) in ((2, 6), (4, 8), (3, 11)):
            put(px, f, x, y, (36, 30, 28))
        f = part('hammer_head')['front']
        for x in range(f[2] // K):
            put(px, f, x, 0, PAL[M]['steel'][2])
        for face in ('front', 'back', 'right', 'left'):
            f = part('body_wear')[face]
            for (x, y) in ((1, 4), (5, 7), (2, 9)):
                put(px, f, x, y, (30, 26, 28))


# ---------------------------------------------------------------- светящийся слой
def paint_glow(variant):
    img = Image.new('RGBA', (TEX_W, TEX_H), (0, 0, 0, 0))
    px = img.load()
    pal = PAL[variant]

    def whole(name, col):
        for face, rect in face_rects(BY[name]).items():
            for y in range(rect[3]):
                for x in range(rect[2]):
                    px[rect[0] + x, rect[1] + y] = tuple(col) + (255,)

    def dots(name, face, pts, col):
        rect = face_rects(BY[name])[face]
        for (x, y) in pts:
            put(px, rect, x, y, col)

    if variant == E:
        whole('staff_gem', pal['gem'][2])
        whole('pendant_gem', pal['gem'][2])
        for i in range(3):
            whole('shard_%d' % i, pal['gem'][0])
        for i in (1, 3):
            whole('bead_%d' % i, pal['gem'][0])
        dots('head', 'front', [(2, 4), (5, 4)], pal['gem'][2])
        dots('body_wear', 'front', [(3, 2), (4, 2), (3, 3), (4, 3)], pal['gem'][2])
    elif variant == S:
        dots('plate_rune', 'front', [(1, 0), (2, 0), (0, 1), (3, 1), (1, 2), (2, 2), (1, 3), (2, 3)], pal['gem'][2])
        for face in ('right', 'left'):
            dots('shield', face, [(4, 2), (5, 2), (3, 3), (6, 3), (4, 5), (5, 5), (4, 7), (5, 7), (3, 9), (6, 9)],
                 pal['gem'][0])
        whole('shield_boss', pal['gem'][0])
        whole('shield_gem', pal['gem'][2])
    elif variant == M:
        whole('hammer_core', pal['fire'][2])
        whole('ember', pal['fire'][2])
        whole('lens_l', pal['fire'][0])
        whole('lens_r', pal['fire'][0])
        rect = face_rects(BY['hammer_head'])['right']
        for y in range(rect[3]):
            for x in range(rect[2]):
                if 1 < x < rect[2] - 2 and 1 < y < rect[3] - 1:
                    px[rect[0] + x, rect[1] + y] = pal['fire'][1] + (255,)
    return img


# ---------------------------------------------------------------- Java
JAVA_HEAD = '''// Сгенерировано tools/gen_npc.py, править там
package dev.echoes.client;

import dev.echoes.EchoesMod;
import dev.echoes.NpcEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

import java.util.HashMap;
import java.util.Map;

/** Общая модель NPC: части и текстурная раскладка описаны в tools/gen_npc.py, отличия персонажей в видимости частей. */
public class NpcModel extends HierarchicalModel<NpcEntity> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(EchoesMod.id("npc"), "main");
    public static final int RES = %(k)d;
    public static final int TEX_W = %(w)d;
    public static final int TEX_H = %(h)d;

    private final ModelPart root;
    private final Map<String, ModelPart> parts = new HashMap<>();

    public NpcModel(ModelPart root) {
        this.root = root;
        ModelPart b_root = root;
%(bind)s
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition d_root = mesh.getRoot();
%(defs)s
        return LayerDefinition.create(mesh, TEX_W, TEX_H);
    }

    private ModelPart p(String name) {
        return parts.get(name);
    }

    private void applyVariant(String v) {
        switch (v) {
%(variants)s
            default -> { }
        }
    }

    @Override
    public ModelPart root() {
        return root;
    }

'''

JAVA_ANIM = '''    @Override
    public void setupAnim(NpcEntity e, float limbSwing, float limbSwingAmount, float age, float yaw, float pitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        String v = e.skin();
        applyVariant(v);
        // стройный силуэт: тело сужено в рендере, голова возвращается к нормальной ширине
        p("head").xScale = 1.0f / NpcRenderer.SLIM_X * 0.97f;
        p("head").yScale = 1.0f / NpcRenderer.SLIM_Y * 0.97f;
        p("head").zScale = 1.0f / NpcRenderer.SLIM_Z * 0.97f;

        ModelPart torso = p("torso");
        ModelPart head = p("head");
        ModelPart ra = p("r_arm");
        ModelPart la = p("l_arm");
        ModelPart rl = p("r_leg");
        ModelPart ll = p("l_leg");

        boolean talk = e.isTalking();
        float breathe = Mth.sin(age * 0.07f);
        float walk = limbSwing * 0.6662f;
        float swing = limbSwingAmount;
        float arms = Mth.cos(walk) * 0.9f * swing;

        float lean;
        switch (v) {
            case "elder" -> lean = 0.22f;
            case "smith" -> lean = 0.08f;
            case "builder" -> lean = 0.06f;
            default -> lean = -0.02f;
        }
        torso.xRot = lean + breathe * 0.012f;
        head.xRot = -lean * 0.8f + Mth.clamp(pitch, -30f, 30f) * 0.0174533f;
        head.yRot = Mth.clamp(yaw, -50f, 50f) * 0.0174533f;
        if (talk) {
            head.xRot += Mth.sin(age * 0.33f) * 0.05f;
            head.yRot += Mth.sin(age * 0.11f) * 0.08f;
        }

        rl.xRot = Mth.cos(walk) * 1.2f * swing;
        ll.xRot = -Mth.cos(walk) * 1.2f * swing;
        ra.xRot = arms;
        la.xRot = -arms;
        ra.zRot = 0.04f + breathe * 0.01f;
        la.zRot = -0.04f - breathe * 0.01f;

        switch (v) {
            case "elder" -> {
                ra.xRot = -0.35f + arms * 0.3f;
                p("staff").xRot = -ra.xRot - lean;
                la.xRot = -0.12f - arms;
                if (talk) {
                    la.xRot = -0.95f + Mth.sin(age * 0.26f) * 0.32f;
                    la.zRot = -0.25f;
                }
                p("beard_b").xRot = Mth.sin(age * 0.05f) * 0.05f + swing * 0.3f;
                p("cape").xRot = 0.06f + swing * 0.7f + breathe * 0.02f;
                p("robe").xRot = Mth.cos(walk) * 0.12f * swing;
                p("hood_tip").xRot = 0.55f + Mth.sin(age * 0.04f) * 0.04f;
                p("sash_tail").xRot = 0.1f + swing * 0.6f + Mth.sin(age * 0.05f) * 0.04f;
                p("staff_tassel").zRot = Mth.sin(age * 0.09f) * 0.22f;
                p("staff_tassel").xRot = Mth.sin(age * 0.07f + 1.0f) * 0.15f;
                for (int i = 0; i < 5; i++) {
                    p("bead_" + i).xRot = swing * 0.5f + Mth.sin(age * 0.06f + i) * 0.05f;
                }
                for (int i = 0; i < 3; i++) {
                    ModelPart shard = p("shard_" + i);
                    float ang = age * 0.06f + i * 2.0944f;
                    shard.x = Mth.cos(ang) * 4.5f * RES;
                    shard.z = Mth.sin(ang) * 4.5f * RES;
                    shard.y = (-31f + Mth.sin(age * 0.1f + i) * 1.2f) * RES;
                    shard.yRot = ang;
                }
            }
            case "sentinel" -> {
                ra.xRot = -0.18f + arms * 0.3f;
                p("spear").xRot = -ra.xRot - lean;
                la.xRot = -0.55f;
                la.zRot = -0.05f;
                p("tabard").xRot = swing * 0.5f + Mth.sin(age * 0.04f) * 0.02f;
                p("banner").yRot = Mth.sin(age * 0.08f) * 0.25f + swing * 0.4f;
                p("banner").zRot = Mth.sin(age * 0.06f + 1.0f) * 0.08f;
                p("pouch_a").xRot = swing * 0.3f + Mth.sin(age * 0.05f) * 0.02f;
                p("pouch_b").xRot = swing * 0.3f + Mth.sin(age * 0.05f + 1.0f) * 0.02f;
                if (talk) {
                    ra.zRot = 0.2f + Mth.sin(age * 0.3f) * 0.05f;
                }
            }
            case "smith" -> {
                boolean forge = e.activity() == NpcEntity.A_FORGE;
                float c = (age % 72f) / 72f;
                float arm;
                if (talk) {
                    arm = -0.5f;
                } else if (forge && c < 0.5f) {
                    arm = -0.5f - 1.5f * Mth.sin(c / 0.5f * 1.5708f);
                } else if (forge && c < 0.62f) {
                    arm = -2.0f + (c - 0.5f) / 0.12f * 1.6f;
                } else {
                    arm = -0.4f;
                }
                if (forge) {
                    torso.xRot += 0.14f;
                    head.xRot += 0.28f;
                }
                ra.xRot = arm + arms * 0.2f;
                p("hammer").xRot = 0.0f;
                la.xRot = -0.2f - arms;
                if (talk) {
                    la.xRot = -0.9f + Mth.sin(age * 0.28f) * 0.3f;
                    la.zRot = -0.2f;
                }
                p("apron").xRot = swing * 0.4f + breathe * 0.01f;
                p("ponytail_a").xRot = 0.25f + swing * 0.5f + Mth.sin(age * 0.06f) * 0.05f;
                p("ponytail_b").xRot = 0.2f + swing * 0.3f + Mth.sin(age * 0.07f + 1.0f) * 0.06f;
                p("braid_l").xRot = Mth.sin(age * 0.05f) * 0.04f + swing * 0.3f;
                p("braid_r").xRot = Mth.sin(age * 0.05f + 1.5f) * 0.04f + swing * 0.3f;
                p("mini_hammer_h").xRot = swing * 0.3f;
            }
            default -> { }
        }

        // --- занятия (NpcEntity.A_*): общие позы поверх модели персонажа
        int act = e.activity();
        float t = age + e.getId() * 37f;
        switch (act) {
            case NpcEntity.A_LISTEN -> {
                head.xRot += Mth.sin(age * 0.14f) * 0.05f + 0.04f;
                head.yRot += Mth.sin(age * 0.05f) * 0.06f;
            }
            case NpcEntity.A_HAMMER -> {
                float c = (age % 40f) / 40f;
                ra.xRot = (c < 0.6f ? -0.8f - 1.1f * Mth.sin(c / 0.6f * 1.5708f) : -1.9f + (c - 0.6f) / 0.4f * 1.6f);
                la.xRot = -0.5f;
                torso.xRot += 0.2f;
                head.xRot += 0.25f;
            }
            case NpcEntity.A_WATCH -> {
                head.yRot += Mth.sin(age * 0.035f) * 0.95f;
                head.xRot -= 0.04f;
                if (v.equals("sentinel")) {
                    la.xRot = -0.55f;
                }
            }
            case NpcEntity.A_MEASURE -> {
                head.xRot += 0.42f;
                la.xRot = -0.75f;
                la.zRot = -0.15f;
                ra.xRot = -0.95f + Mth.sin(age * 0.18f) * 0.14f;
                torso.xRot += 0.1f;
            }
            case NpcEntity.A_DRINK -> {
                float c = (age % 120f) / 120f;
                float up = c < 0.2f ? c / 0.2f : (c < 0.45f ? 1.0f : (c < 0.6f ? (0.6f - c) / 0.15f : 0.0f));
                ra.xRot = -0.3f - 1.7f * up;
                head.xRot -= 0.25f * up;
            }
            case NpcEntity.A_SLEEP -> {
                head.xRot += 0.55f;
                torso.xRot += 0.12f;
                ra.xRot = 0.0f;
                la.xRot = 0.0f;
                head.zRot = 0.12f;
            }
            case NpcEntity.A_GIVE -> {
                ra.xRot = -1.35f + Mth.sin(age * 0.2f) * 0.05f;
                ra.zRot = 0.1f;
                head.xRot += 0.08f;
            }
            case NpcEntity.A_WORK -> {
                torso.xRot += 0.28f;
                head.xRot += 0.2f;
                ra.xRot = -0.7f + Mth.sin(age * 0.3f) * 0.35f;
                la.xRot = -0.7f - Mth.sin(age * 0.3f) * 0.2f;
            }
            case NpcEntity.A_IDLE -> {
                // короткие «жесты скуки»: раз в ~18 секунд, у каждого персонажа свои
                float f = t % 360f;
                if (!talk && f < 70f && limbSwingAmount < 0.02f) {
                    float w = Mth.sin(f / 70f * 3.1416f);
                    switch (v) {
                        case "elder" -> {
                            la.xRot = -1.55f * w + la.xRot * (1.0f - w);
                            head.xRot += 0.12f * w;
                            la.zRot += 0.2f * w;
                        }
                        case "sentinel" -> head.yRot += Mth.sin(f * 0.13f) * 0.55f * w;
                        case "smith" -> {
                            la.xRot = -2.3f * w + la.xRot * (1.0f - w);
                            head.xRot -= 0.1f * w;
                        }
                        case "builder" -> {
                            la.xRot = (-2.6f + Mth.sin(f * 0.5f) * 0.15f) * w + la.xRot * (1.0f - w);
                            head.zRot = 0.12f * w;
                        }
                        default -> {
                            ra.xRot = -1.0f * w + ra.xRot * (1.0f - w);
                            la.xRot = -1.0f * w + la.xRot * (1.0f - w);
                            ra.zRot += 0.55f * w;
                            la.zRot -= 0.55f * w;
                        }
                    }
                }
            }
            default -> { }
        }
    }
}
'''


def jname(n):
    return n


def gen_java():
    defs, bind, variants = [], ['        parts.put("root", b_root);'], []
    for b in B:
        pv = 'd_' + b.parent
        cubes = 'CubeListBuilder.create()'
        if b.size:
            w, h, d = (int(n) for n in b.size)
            cubes += '.texOffs(%d, %d).addBox(%sF, %sF, %sF, %dF, %dF, %dF, new CubeDeformation(%sF))' % (
                b.uv[0], b.uv[1], b.off[0], b.off[1], b.off[2], w, h, d, b.deform)
        defs.append('        PartDefinition d_%s = %s.addOrReplaceChild("%s", %s, PartPose.offsetAndRotation(%sF, %sF, %sF, %sF, %sF, %sF));'
                    % (b.name, pv, b.name, cubes, b.pivot[0], b.pivot[1], b.pivot[2], b.rot[0], b.rot[1], b.rot[2]))
        bind.append('        ModelPart b_%s = b_%s.getChild("%s");' % (b.name, b.parent, b.name))
        bind.append('        parts.put("%s", b_%s);' % (b.name, b.name))
    for v in VARIANTS:
        lines = []
        for b in B:
            if b.vis is not None:
                lines.append('                p("%s").visible = %s;' % (b.name, 'true' if v in b.vis else 'false'))
        variants.append('            case "%s" -> {\n%s\n            }' % (v, '\n'.join(lines)))
    head = JAVA_HEAD % {'k': K, 'w': TEX_W, 'h': TEX_H, 'bind': '\n'.join(bind), 'defs': '\n'.join(defs),
                        'variants': '\n'.join(variants)}
    anim = JAVA_ANIM
    # защита от опечаток: все имена в p("...") должны быть в таблице
    for name in set(re.findall(r'p\("([a-z_]+)"\)', anim)):
        if name not in NAMES:
            raise SystemExit('в анимации нет такой части: ' + name)
    return head + anim


# ---------------------------------------------------------------- превью (грубая ортографическая проекция)
def abs_pos():
    pos = {'root': (0.0, 0.0, 0.0)}
    for b in B:
        p = pos[b.parent]
        pos[b.name] = (p[0] + b.pivot[0], p[1] + b.pivot[1], p[2] + b.pivot[2])
    return pos


def preview(variant, img, path, scale=6, bg=(44, 44, 60, 255), yoff=16, H=54):
    pos = abs_pos()
    W = 70
    out = Image.new('RGBA', (W * scale * 2 + 20, H * scale), bg)
    for side in (0, 1):
        items = []
        for b in B:
            if not b.size or not visible(b, variant):
                continue
            ax, ay, az = pos[b.name]
            w, h, d = (float(n) for n in b.size)
            x0, y0, z0 = ax + b.off[0] - b.deform, ay + b.off[1] - b.deform, az + b.off[2] - b.deform
            x1, y1, z1 = x0 + w + 2 * b.deform, y0 + h + 2 * b.deform, z0 + d + 2 * b.deform
            items.append((b, x0, y0, z0, x1, y1, z1, B.index(b)))
        # дальние рисуем первыми
        items.sort(key=lambda t: (-round((t[3] + t[6]) / 2, 1) if side == 0 else -round((t[1] + t[4]) / 2, 1), t[7]))
        for (b, x0, y0, z0, x1, y1, z1, _i) in items:
            rects = face_rects(b)
            if side == 0:
                rect, sx0, sx1 = rects['front'], x0, x1
            else:
                rect, sx0, sx1 = rects['right'], -z1, -z0
            tex = img.crop((rect[0], rect[1], rect[0] + rect[2], rect[1] + rect[3]))
            wpx = max(1, int(round((sx1 - sx0) * scale)))
            hpx = max(1, int(round((y1 - y0) * scale)))
            tex = tex.resize((wpx, hpx), Image.NEAREST)
            ox = int((sx0 + 35) * scale) + side * (W * scale + 20)
            oy = int((y0 + yoff) * scale)
            if ox >= 0 and oy >= 0:
                out.alpha_composite(tex, (ox, oy))
    if path:
        out.save(path)
    return out


ACCENT = {'elder': (120, 84, 190), 'sentinel': (104, 70, 150), 'smith': (200, 96, 40), 'builder': (190, 150, 70),
          'villager_0': (110, 140, 90), 'villager_1': (170, 100, 110), 'villager_2': (80, 130, 140), 'villager_3': (120, 130, 170)}


def portrait(variant, img):
    """2D-портрет по грудь: фон с виньеткой, мягкое «нарисованное» сглаживание текстуры, рамка."""
    from PIL import ImageFilter, ImageDraw
    import numpy as np
    sc = 16
    full = preview(variant, img, None, scale=sc, bg=(0, 0, 0, 0), yoff=24, H=64)
    # координаты: x = (sx + 35) * sc, y = (y + 24) * sc
    x0, x1 = int((35 - 18) * sc), int((35 + 18) * sc)
    y0, y1 = int((24 - 23) * sc), int((24 + 13) * sc)
    bust = full.crop((x0, y0, x1, y1))
    N = 192
    bust = bust.resize((N, N), Image.LANCZOS).filter(ImageFilter.SMOOTH)
    a = ACCENT[variant]
    yy, xx = np.mgrid[0:N, 0:N].astype(float)
    d = np.sqrt(((xx - N * 0.5) / N) ** 2 + ((yy - N * 0.42) / N) ** 2)
    glow = np.clip(1.0 - d * 1.6, 0, 1)[..., None]
    base = np.array([22, 18, 30], float)
    bgc = base + (np.array(a, float) * 0.55 - base) * glow
    bgc *= (0.78 + 0.22 * (1 - yy / N))[..., None]
    rng = np.random.RandomState(7)
    bgc += rng.normal(0, 2.2, (N, N, 1))
    bg = Image.fromarray(np.clip(bgc, 0, 255).astype(np.uint8)).convert('RGBA')
    # мягкая тень под бюстом и контурный свет
    alpha = bust.split()[3]
    shadow = Image.new('RGBA', (N, N), (0, 0, 0, 0))
    shadow.paste((0, 0, 0, 110), (6, 8), alpha.filter(ImageFilter.GaussianBlur(5)))
    bg.alpha_composite(shadow)
    bg.alpha_composite(bust)
    rim = alpha.filter(ImageFilter.GaussianBlur(1.2))
    edge = Image.new('RGBA', (N, N), a + (0,))
    edge.putalpha(rim.point(lambda v: 0))
    # виньетка и рамка
    arr = np.asarray(bg).astype(float)
    vig = np.clip(1.0 - (d - 0.3) * 1.1, 0.55, 1.0)[..., None]
    arr[..., :3] *= vig
    out = Image.fromarray(np.clip(arr, 0, 255).astype(np.uint8)).convert('RGBA')
    dr = ImageDraw.Draw(out)
    dr.rectangle([0, 0, N - 1, N - 1], outline=tuple(int(c * 0.5) for c in a) + (255,), width=3)
    dr.rectangle([4, 4, N - 5, N - 5], outline=(230, 214, 176, 220), width=1)
    for (cx, cy) in ((4, 4), (N - 5, 4), (4, N - 5), (N - 5, N - 5)):
        dr.rectangle([cx - 2, cy - 2, cx + 2, cy + 2], fill=(230, 214, 176, 255))
    return out


def main():
    used = pack()
    print('текстура: занято строк %d из %d, частей %d' % (used, TEX_H, len(B)))
    os.makedirs(OUT_TEX, exist_ok=True)
    prev_dir = sys.argv[1] if len(sys.argv) > 1 else None
    if prev_dir:
        os.makedirs(prev_dir, exist_ok=True)
    for v in VARIANTS:
        img = paint_variant(v)
        img.save('%s/npc_%s.png' % (OUT_TEX, v))
        paint_glow(v).save('%s/npc_%s_glow.png' % (OUT_TEX, v))
        os.makedirs(OUT_GUI, exist_ok=True)
        portrait(v, img).save('%s/portrait_%s.png' % (OUT_GUI, v))
        if prev_dir:
            preview(v, img, '%s/preview_%s.png' % (prev_dir, v))
            img.resize((TEX_W * 3, TEX_H * 3), Image.NEAREST).save('%s/atlas_%s.png' % (prev_dir, v))
    with open(OUT_JAVA, 'w', encoding='utf-8') as f:
        f.write(gen_java())
    print('готово')


if __name__ == '__main__':
    main()
