#!/usr/bin/env python3
"""Шлем Пепельного Архитектора: иконка 16x16 и слой брони 64x32.  python3 tools/gen_helm.py [preview.png]"""
import os, sys
from PIL import Image
ROOT = os.path.join(os.path.dirname(os.path.abspath(__file__)), '..', 'src/main/resources/assets/echoes/textures')
def c(h): h = h.lstrip('#'); return (int(h[0:2], 16), int(h[2:4], 16), int(h[4:6], 16), 255)
P = {'K': c('0d0809'), 'D': c('2f2729'), 'M': c('4a4244'), 'L': c('6e625e'), 'H': c('a89a8e'),
     'B': c('c58a3a'), 'G': c('ffd98a'), 'O': c('ff7a1a'), 'Y': c('fff2a0'), 'R': c('b82c08'), 'E': c('7a4f1c')}
ICON = ["................", "..GB..........BG", "..BB..KKKKK...BB"[:16], "..KBKKMLLLMKKBK.", "..KKMLHHHLLMKK..",
        "..KMLHLLLLLDMK..", "..KMLLLLLLLDDK..", "..KDKKKKKKKKDK..", "..KDKOYOKOYOKD..", "..KDKKKDKKKKDK..",
        "..KMLLKDKLLDDK..", "..KMLDKDKDDDDK..", "..KDDDKDKDDDEK..", "...KKKKDKKKKK...", "................", "................"]
# аккуратнее: рога по бокам, выше шлема
ICON = ["................",
        ".GB..........BG.",
        ".BBK........KBB.",
        "..BBKKKKKKKKBB..",
        "...KKMLLLLMKK...",
        "..KMLHHLLLLDMK..",
        "..KMLLLLLLLDDK..",
        "..KDKKKKKKKKDK..",
        "..KDKOYOOYOKDK..",
        "..KDKKKDDKKKDK..",
        "..KMLLKDDKLDDK..",
        "..KMLDKDDKDDDK..",
        "..KDDDKDDKDDEK..",
        "...KKKKDDKKKK...",
        "................",
        "................"]

def icon():
    im = Image.new('RGBA', (16, 16), (0, 0, 0, 0))
    for y, row in enumerate(ICON):
        for x, ch in enumerate(row):
            if ch != '.': im.putpixel((x, y), P[ch])
    return im

def face(kind):
    f = Image.new('RGBA', (8, 8), P['M'])
    px = f.putpixel
    for y in range(8):
        for x in range(8):
            base = P['M']
            if x == 0 or y == 0: base = P['L']
            if x == 7 or y == 7: base = P['D']
            if (x * 3 + y * 5) % 7 == 0: base = P['D'] if base == P['M'] else base
            px((x, y), base)
    return f

def layer():
    L = Image.new('RGBA', (64, 32), (0, 0, 0, 0))
    def put(f, x, y): L.alpha_composite(f, (x, y))
    # верх
    top = face('t')
    for x in range(8): top.putpixel((x, 3), P['B']); top.putpixel((x, 4), P['E'])
    put(top, 8, 0)
    bot = face('b'); put(bot, 16, 0)
    # перед (8..15, 8..15)
    fr = face('f')
    for x in range(8): fr.putpixel((x, 0), P['B']); fr.putpixel((x, 1), P['E'])
    for x in range(1, 7):
        fr.putpixel((x, 3), P['K']); fr.putpixel((x, 4), P['K']); fr.putpixel((x, 5), P['K'])
    for x in (1, 2, 5, 6):
        fr.putpixel((x, 4), P['O'])
    for x in (2, 5): fr.putpixel((x, 4), P['Y'])
    for y in range(3, 8): fr.putpixel((3, y), P['D']); fr.putpixel((4, y), P['D'])
    for y in (6, 7):
        for x in (1, 2, 5, 6): fr.putpixel((x, y), P['K'] if (x + y) % 2 else P['D'])
    put(fr, 8, 8)
    # бока и затылок
    for ox in (0, 16):
        s = face('s')
        for x in range(8): s.putpixel((x, 0), P['B']); s.putpixel((x, 1), P['E'])
        for (x, y) in ((2, 3), (5, 3), (2, 6), (5, 6)): s.putpixel((x, y), P['G'])
        for y in range(2, 7): s.putpixel((3, y), P['D'])
        put(s, ox, 8)
    bk = face('k')
    for x in range(8): bk.putpixel((x, 0), P['B']); bk.putpixel((x, 1), P['E'])
    for y in range(2, 8): bk.putpixel((3, y), P['D']); bk.putpixel((4, y), P['L'])
    put(bk, 24, 8)
    return L

def solid_tex():
    L = Image.new('RGBA', (64, 32), (0, 0, 0, 0))
    import random
    random.seed(5)
    def zone(x0, y0, w, h, base, alt, lite):
        for y in range(h):
            for x in range(w):
                col = base
                r = random.random()
                if r < 0.18: col = alt
                elif r < 0.26: col = lite
                L.putpixel((x0 + x, y0 + y), col)
    zone(0, 0, 32, 16, P['M'], P['D'], P['L'])            # железо
    zone(32, 0, 32, 16, P['B'], P['E'], P['G'])           # рог/латунь
    zone(0, 16, 32, 16, P['O'], P['R'], P['Y'])           # свечение
    return L

if __name__ == '__main__':
    solid_tex().save(os.path.join(ROOT, 'entity/architect_helm.png'))
    icon().save(os.path.join(ROOT, 'item/ashen_architect_helmet.png'))
    layer().save(os.path.join(ROOT, 'models/armor/ashen_architect_layer_1.png'))
    if len(sys.argv) > 1:
        bg = Image.new('RGBA', (16 + 4 + 64 + 8, 40), (22, 24, 32, 255))
        bg.alpha_composite(icon(), (4, 4)); bg.alpha_composite(layer(), (24, 4))
        bg.resize((bg.width * 8, bg.height * 8), Image.NEAREST).convert('RGB').save(sys.argv[1])
    print('ok')
