#!/usr/bin/env python3
"""Текстуры кастомных полосок ХП боссов (рамка 256x48 + заливка 182x7). python3 tools/gen_bars.py"""
import os
from PIL import Image

OUT = os.path.join(os.path.dirname(__file__), '..', 'src/main/resources/assets/echoes/textures/gui/bossbar')
GX, GY, GW, GH = 37, 12, 182, 7   # жёлоб

def hx(s):
    s = s.lstrip('#'); return (int(s[0:2], 16), int(s[2:4], 16), int(s[4:6], 16), 255)

HELM = ["................", "..B..........B..", "..BB........BB..", "..BKK......KKB..", "...KDKKKKKKDK...",
        "..KDLDDDDDDLDK..", "..KDDDDDDDDDDK..", "..KDOYDDDDYODK..", "..KDOODDDDOODK..", "..KDDDDKKDDDDK..",
        "..KDLDDKKDDLDK..", "...KDDDRRDDDK...", "...KDLDRRDLDK...", "....KDDRRDDK....", "....KKDDDDKK....", ".....KKKKKK....."]
CRYS = ["................", "...L........L...", "...LL......LL...", "..KLDK....KDLK..", "..KDDK.LL.KDDK..",
        "...KDDKLLKDDK...", "...KMMDDDDMMK...", "..KMMDDDDDDMMK..", "..KMDOODDOODMK..", "..KMDOYDDYODMK..",
        "..KMMDDDDDDMMK..", "...KMMDKKDMMK...", "...KMDKMMKDMK...", "....KMMKKMMK....", ".....KKMMKK.....", "......KKKK......"]
HAMMER = ["...KKKKKKK.", "..KLLLLLLLK", ".KLHHHHHHLK", ".KLHHHHHHLK", "..KLLLLLLLK", "...KKDKKKK.", "....KDK....",
          "....KDK....", "....KDK....", "....KDK....", "....KDK....", "....KDK....", "....KOK....", "....KKK...."]
SHARD = ["....KK.....", "...KLLK....", "..KLCCLK...", "..KLCCLK...", ".KLCCCCLK..", ".KLCCWCLK..", ".KLCCWCLK..",
         ".KLCCCCLK..", "..KLCCLK...", "..KMCCMK...", "...KMMK....", "....KK....."]
TONGS = ["....KK.....", "...KLLK....", "..KLCCLK...", "..KLCCLK...", "...KLLK....", "....KK....."]

STYLES = {
    'architect': dict(K='#0f0a0b', D='#2f2729', L='#5e5350', H='#8a7a70', B='#d4c9ae', O='#ff9a1f', Y='#fff2a0', R='#d2380c',
                      M='#4a4244', C='#ff7a1a', W='#ffffff',
                      rim='#c58a3a', rimlt='#ffd98a', rimdk='#6b4318', body='#4a3d3e', body2='#6a5a58', glow='#ff7a1a',
                      fill_top='#ffc15a', fill_bot='#c8300a', emblem=HELM, orn=HAMMER, center=True),
    'echo': dict(K='#0a0814', D='#32185c', L='#58f0e8', H='#c79bff', B='#58f0e8', O='#ff9cf0', Y='#ffffff', R='#6a1fb0',
                 M='#7a35c9', C='#58f0e8', W='#ffffff',
                 rim='#8d68c9', rimlt='#d8b8ff', rimdk='#3c2468', body='#3a2a62', body2='#5a3f90', glow='#b45cff',
                 fill_top='#e2a8ff', fill_bot='#5e1ba6', emblem=CRYS, orn=SHARD, center=True),
    'forge': dict(K='#0f0a0b', D='#2f2729', L='#5e5350', H='#8a7a70', B='#d4c9ae', O='#ff9a1f', Y='#fff2a0', R='#d2380c',
                  M='#4a4244', C='#ffd04a', W='#ffffff',
                  rim='#d9a441', rimlt='#fff0a8', rimdk='#6b4318', body='#4a3d3e', body2='#6a5a58', glow='#ffd04a',
                  fill_top='#fff2b0', fill_bot='#e08a12', emblem=None, orn=TONGS, center=False),
}

def paint(img, x, y, c):
    if 0 <= x < img.width and 0 <= y < img.height:
        img.putpixel((x, y), c)

def rect(img, x0, y0, x1, y1, c):
    for y in range(y0, y1 + 1):
        for x in range(x0, x1 + 1):
            paint(img, x, y, c)

def sprite(img, art, ox, oy, st, scale=1, mirror=False):
    for r, line in enumerate(art):
        for cI, ch in enumerate(line):
            if ch == '.': continue
            col = hx(st[ch]) if ch in st else hx(st['K'])
            cc = (len(line) - 1 - cI) if mirror else cI
            rect(img, ox + cc * scale, oy + r * scale, ox + cc * scale + scale - 1, oy + r * scale + scale - 1, col)

def frame(name, st):
    img = Image.new('RGBA', (256, 48), (0, 0, 0, 0))
    rim, rimlt, rimdk = hx(st['rim']), hx(st['rimlt']), hx(st['rimdk'])
    body, body2, K = hx(st['body']), hx(st['body2']), hx(st['K'])
    # корпус вокруг жёлоба
    rect(img, 30, GY - 3, 225, GY + GH + 2, K)
    rect(img, 31, GY - 2, 224, GY + GH + 1, body)
    rect(img, 31, GY - 2, 224, GY - 2, rimlt)
    rect(img, 31, GY - 1, 224, GY - 1, rim)
    rect(img, 31, GY + GH, 224, GY + GH, rim)
    rect(img, 31, GY + GH + 1, 224, GY + GH + 1, rimdk)
    # рельеф: насечки на корпусе по бокам жёлоба
    for x in range(31, 225, 6):
        if GX - 2 <= x <= GX + GW + 1: continue
        paint(img, x, GY + 2, body2); paint(img, x, GY + 4, body2)
    # окно жёлоба — прозрачное, внутри тёмная окантовка делается в игре
    rect(img, GX, GY, GX + GW - 1, GY + GH - 1, (0, 0, 0, 0))
    # торцевые наконечники-стрелы
    for side in (0, 1):
        for i in range(0, 24):
            half = max(0, 6 - i // 4) if False else None
        for i in range(0, 22):
            # острие: ширина по высоте сужается к краю
            w = int(round(8 * (i / 21.0))) + 1
            x = 30 - i if side == 0 else 225 + i
            xx = x if side == 0 else x
            for y in range(15 - w, 16 + w - 0):
                col = body if abs(y - 15) < w - 1 else rim
                paint(img, xx, y, col)
            paint(img, xx, 15 - w, rimlt)
            paint(img, xx, 15 + w, rimdk)
        # рога: загибаются вверх на краях
        pts = [(9, 13), (7, 10), (6, 7), (7, 4), (9, 2), (11, 1)]
        for px, py in pts:
            x = px if side == 0 else 255 - px
            rect(img, x, py, x + (1 if side == 0 else -1), py + 1, rim)
            paint(img, x, py, rimlt)
        # светящийся камень в острие
        gxp = 17 if side == 0 else 238
        rect(img, gxp, 14, gxp + 1, 16, hx(st['glow']))
        paint(img, gxp, 14, hx(st['rimlt']))
    # украшения по бокам над жёлобом
    ow = len(st['orn'][0]) * 2
    oy = 15 - len(st['orn']) 
    sprite(img, st['orn'], 50, oy, st, scale=2)
    sprite(img, st['orn'], 256 - 50 - ow, oy, st, scale=2, mirror=True)
    # центр: эмблема 2x с крыльями и подвесной пластиной
    if st['center']:
        # крылья-перья
        for side in (-1, 1):
            for i in range(6):
                length = 30 - i * 4
                y = 4 + i * 3
                cx0 = 128 + side * 18
                x0 = cx0 if side > 0 else cx0 - length
                col = [rimlt, rim, hx(st['glow']), rim, rimdk, K][i]
                rect(img, x0, y, x0 + length - 1, y + 1, col)
                rect(img, x0, y + 2, x0 + length - 1, y + 2, K)
        # подвес
        rect(img, 96, 30, 159, 31, K)
        rect(img, 96, 30, 159, 30, rim)
        rect(img, 98, 31, 157, 43, K)
        rect(img, 99, 32, 156, 42, body2)
        rect(img, 99, 32, 156, 32, rimlt)
        rect(img, 99, 33, 156, 33, rim)
        rect(img, 99, 41, 156, 41, rim)
        rect(img, 99, 42, 156, 42, rimdk)
        for x in range(103, 154, 9):
            rect(img, x, 34, x, 40, rimdk)
        # уголки пластины
        for x in (96, 158):
            rect(img, x, 29, x + 1, 44, rim)
        for i in range(5):
            rect(img, 112 - i, 43 + (i // 3), 143 + i, 43 + (i // 3), rimdk) if False else None
        # эмблема
        rect(img, 111, 1, 144, 34, K)
        g = hx(st['glow'])
        rect(img, 112, 2, 143, 33, (g[0] // 3, g[1] // 3, g[2] // 3, 255))
        rect(img, 116, 6, 139, 29, (g[0] // 2, g[1] // 2, g[2] // 2, 255))
        rect(img, 112, 2, 143, 2, rimlt)
        rect(img, 112, 33, 143, 33, rimdk)
        sprite(img, st['emblem'], 112, 2, st, scale=2)
    else:
        # простая малая пластинка по центру
        rect(img, 120, GY - 4, 135, GY + GH + 3, K)
        rect(img, 121, GY - 3, 134, GY + GH + 2, body2)
        rect(img, 121, GY - 3, 134, GY - 3, rimlt)
        rect(img, 124, GY - 1, 131, GY + GH, hx(st['glow']))
        rect(img, 126, GY, 129, GY + GH - 1, rimlt)
    img.save(os.path.join(OUT, name + '_frame.png'))

def fill(name, st):
    img = Image.new('RGBA', (GW, GH), (0, 0, 0, 255))
    t, b = hx(st['fill_top']), hx(st['fill_bot'])
    for y in range(GH):
        f = y / (GH - 1)
        col = tuple(int(t[i] * (1 - f) + b[i] * f) for i in range(3)) + (255,)
        for x in range(GW):
            c = col
            if y == 0:
                c = tuple(min(255, v + 60) for v in col[:3]) + (255,)
            elif y == GH - 1:
                c = tuple(int(v * 0.6) for v in col[:3]) + (255,)
            elif (x + y * 3) % 17 == 0:
                c = tuple(min(255, v + 35) for v in col[:3]) + (255,)
            elif (x // 2 + y) % 11 == 0:
                c = tuple(int(v * 0.85) for v in col[:3]) + (255,)
            img.putpixel((x, y), c)
    img.save(os.path.join(OUT, name + '_fill.png'))

if __name__ == '__main__':
    os.makedirs(OUT, exist_ok=True)
    for n, st in STYLES.items():
        frame(n, st); fill(n, st)
    print('ok')
