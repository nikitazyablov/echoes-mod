#!/usr/bin/env python3
"""Текстуры полосок ХП боссов в стиле Cataclysm: рамка 256x40 + заливка 182x5.  python3 tools/gen_bars.py [--preview out.png]"""
import math, os, sys
from PIL import Image, ImageDraw, ImageFont

OUT = os.path.join(os.path.dirname(os.path.abspath(__file__)), '..', 'src/main/resources/assets/echoes/textures/gui/bossbar')
W, H = 256, 40
GX, GY, GW, GH = 37, 11, 182, 5

def c(h):
    h = h.lstrip('#'); return (int(h[0:2], 16), int(h[2:4], 16), int(h[4:6], 16), 255)

def lay(): return Image.new('RGBA', (W, H), (0, 0, 0, 0))

def outline(l, col, diag=True):
    a = l.load(); o = lay(); p = o.load()
    for y in range(H):
        for x in range(W):
            if a[x, y][3]: continue
            for dx, dy in ((1, 0), (-1, 0), (0, 1), (0, -1)) + (((1, 1), (1, -1), (-1, 1), (-1, -1)) if diag else ()):
                xx, yy = x + dx, y + dy
                if 0 <= xx < W and 0 <= yy < H and a[xx, yy][3]:
                    p[x, y] = col; break
    o.alpha_composite(l); return o

def leaf(l, bx, by, ang, L, w, col, s):
    d = ImageDraw.Draw(l)
    a = math.radians(ang); dx, dy = s * math.cos(a), -math.sin(a); nx, ny = -dy, dx
    pts = [(bx, by), (bx + dx * L * .45 + nx * w, by + dy * L * .45 + ny * w), (bx + dx * L, by + dy * L),
           (bx + dx * L * .45 - nx * w, by + dy * L * .45 - ny * w)]
    d.polygon(pts, fill=col)

def feathers(st, s):
    l = lay()
    base = (128 + s * 9, 17)
    spec = [(-28, 30, 4.5), (-6, 36, 5), (16, 34, 5), (38, 28, 4.5), (60, 20, 4)]
    for ang, L, w in spec:
        leaf(l, base[0], base[1], ang, L, w, c(st['f1']), s)
        leaf(l, base[0], base[1], ang, L * .85, w * .62, c(st['f2']), s)
        leaf(l, base[0] + s * 1, base[1] - 1, ang, L * .6, w * .3, c(st['f3']), s)
    return outline(l, c(st['glowline']))

def horn(st, s):
    l = lay(); d = ImageDraw.Draw(l)
    x0 = 0 if s < 0 else W - 15
    d.ellipse((x0, 3, x0 + 14, 27), fill=c(st['iron2']))
    d.ellipse((x0 + (5 if s < 0 else -5), 3, x0 + 14 + (5 if s < 0 else -5), 27), fill=(0, 0, 0, 0))
    # блик и кончики
    for y in (4, 5, 25, 26):
        for x in range(x0, x0 + 15):
            if l.getpixel((x, y))[3]: l.putpixel((x, y), c(st['ember'] if y in (4, 26) else st['iron1']))
    for y in range(7, 23):
        for x in range(x0, x0 + 15):
            px = l.getpixel((x, y))
            if px[3] and (x - x0 if s < 0 else x0 + 14 - x) == 0: l.putpixel((x, y), c(st['iron1']))
    return outline(l, c(st['K']))

def frame_bar(st):
    l = lay(); d = ImageDraw.Draw(l)
    x0, x1 = 12, 243
    d.rectangle((x0, 8, x1, 19), fill=c(st['K']))
    d.rectangle((x0 + 1, 8, x1 - 1, 8), fill=c(st['rimlt']))
    d.rectangle((x0 + 1, 9, x1 - 1, 9), fill=c(st['rim']))
    d.rectangle((x0 + 1, 10, x1 - 1, 10), fill=c(st['K']))
    d.rectangle((x0 + 1, 16, x1 - 1, 16), fill=c(st['K']))
    d.rectangle((x0 + 1, 17, x1 - 1, 17), fill=c(st['rim']))
    d.rectangle((x0 + 1, 18, x1 - 1, 18), fill=c(st['rimdk']))
    d.rectangle((x0 + 1, 19, x1 - 1, 19), fill=(0, 0, 0, 0)) if False else None
    # торцы-наконечники
    for s in (-1, 1):
        for i in range(10):
            xx = x0 - 1 - i if s < 0 else x1 + 1 + i
            hh = 6 - i // 2
            for y in range(13 - hh, 14 + hh):
                col = c(st['rim']) if y in (13 - hh, 13 + hh) else c(st['body'])
                if y == 13 - hh: col = c(st['rimlt'])
                d.point((xx, y), fill=col)
        gx = 16 if s < 0 else 239
        d.rectangle((gx, 12, gx + 1, 15), fill=c(st['ember']))
        d.point((gx, 12), fill=c(st['rimlt']))
    # латунные «ИКС» насечки
    for fx in (0.2, 0.8):
        px = int(GX + GW * fx)
        for (ax, ay) in ((0, 0), (3, 0), (1, 1), (2, 1), (0, 2), (3, 2)):
            d.point((px + ax, 9 + ay + (5 if False else 0)), fill=c(st['rimlt']))
            d.point((px + ax, 16 - ay + 0), fill=c(st['rimlt']))
    d.rectangle((GX, GY, GX + GW - 1, GY + GH - 1), fill=(0, 0, 0, 0))
    return l

ICON = None

def ornament(st, s):
    l = lay(); d = ImageDraw.Draw(l)
    cx, cy = 62 if s < 0 else W - 62, 13
    # рукоять-молот
    d.line((cx - 9 * s, cy + 11, cx + 8 * s, cy - 9), fill=c(st['handle']), width=2)
    d.polygon([(cx + 3 * s, cy - 12), (cx + 12 * s, cy - 8), (cx + 9 * s, cy - 1), (cx + 0 * s, cy - 5)], fill=c(st['iron1']))
    d.polygon([(cx + 4 * s, cy - 11), (cx + 10 * s, cy - 8), (cx + 8 * s, cy - 4), (cx + 2 * s, cy - 7)], fill=c(st['iron3']))
    # клещи
    d.line((cx - 9 * s, cy - 11, cx + 8 * s, cy + 9), fill=c(st['iron3']), width=1)
    d.line((cx - 8 * s, cy - 11, cx + 9 * s, cy + 9), fill=c(st['iron1']), width=1)
    d.rectangle((cx + 6 * s - 1, cy + 7, cx + 6 * s + 1, cy + 11), fill=c(st['ember']))
    return outline(l, c(st['glowline']))

def center(st):
    l = lay(); d = ImageDraw.Draw(l)
    # подвесная решётка
    d.rectangle((96, 26, 159, 37), fill=c(st['K']))
    d.rectangle((97, 27, 158, 36), fill=c(st['body']))
    d.rectangle((97, 27, 158, 27), fill=c(st['rimlt']))
    d.rectangle((97, 36, 158, 36), fill=c(st['rimdk']))
    for x in range(103, 154, 10):
        d.rectangle((x, 29, x + 6, 34), fill=c(st['grate']))
        d.rectangle((x + 1, 30, x + 5, 33), fill=c(st['ember']))
        d.point((x + 1, 30), fill=c(st['rimlt']))
    for x in range(102, 156, 10):
        d.rectangle((x - 1, 28, x - 1, 35), fill=c(st['rim']))
    for x in (95, 160):
        d.rectangle((x, 24, x + 1, 38), fill=c(st['rim']))
        d.point((x, 24), fill=c(st['rimlt']))
    # завитки
    for s in (-1, 1):
        for i in range(8):
            x = 128 + s * (34 + i); y = 22 + int(8 * math.sin(i / 7.0 * 1.6))
            d.rectangle((x, y, x, y + 1), fill=c(st['glow']))
    # эмблема
    em = Image.new('RGBA', (16, 16), (0, 0, 0, 0))
    for r, line in enumerate(st['emblem']):
        for k, ch in enumerate(line):
            if ch != '.': em.putpixel((k, r), c(st[ch] if ch in st else st['K']))
    em = em.resize((24, 24), Image.NEAREST)
    e2 = lay(); e2.alpha_composite(em, (116, 2))
    l.alpha_composite(outline(e2, c(st['glowline']), False))
    return l

def frame(name, st):
    img = lay()
    for s in (-1, 1):
        img.alpha_composite(feathers(st, s)) if st['wings'] else None
    img.alpha_composite(frame_bar(st))
    for s in (-1, 1):
        img.alpha_composite(horn(st, s))
        if st['orn']: img.alpha_composite(ornament(st, s))
    if st['wings']:
        for s in (-1, 1):
            pass
        img.alpha_composite(center(st))
    img.save(os.path.join(OUT, name + '_frame.png'))

def fill(name, st):
    t, m, b = c(st['fill_top']), c(st['fill_mid']), c(st['fill_bot'])
    img = Image.new('RGBA', (GW, GH))
    rows = [b, m, t, m, b]
    for y in range(GH):
        for x in range(GW):
            col = rows[y]
            if (x + y * 2) % 23 == 0: col = tuple(min(255, v + 40) for v in col[:3]) + (255,)
            img.putpixel((x, y), col)
    img.save(os.path.join(OUT, name + '_fill.png'))

HELM = ["................", "..B..........B..", "..BB........BB..", "..BKK......KKB..", "...KDKKKKKKDK...",
        "..KDLDDDDDDLDK..", "..KDDDDDDDDDDK..", "..KDOYDDDDYODK..", "..KDOODDDDOODK..", "..KDDDDKKDDDDK..",
        "..KDLDDKKDDLDK..", "...KDDDRRDDDK...", "...KDLDRRDLDK...", "....KDDRRDDK....", "....KKDDDDKK....", ".....KKKKKK....."]
CRYS = ["................", "...L........L...", "...LL......LL...", "..KLDK....KDLK..", "..KDDK.LL.KDDK..",
        "...KDDKLLKDDK...", "...KMMDDDDMMK...", "..KMMDDDDDDMMK..", "..KMDOODDOODMK..", "..KMDOYDDYODMK..",
        "..KMMDDDDDDMMK..", "...KMMDKKDMMK...", "...KMDKMMKDMK...", "....KMMKKMMK....", ".....KKMMKK.....", "......KKKK......"]

ANVIL = ["................", "................", "...KKKKKKKKKKKK.", "KKKLLLLLLLLLLLDK", ".KKLHHHHHHHHLDDK",
         "..KKLOOOOOOLDDK.", "...KKLLLLLLDDK..", ".....KDDDDDK....", ".....KDDDDDK....", "....KDDDDDDDK...",
         "...KLLLLLLLLDK..", "...KKKKKKKKKKK..", "................", "................", "................", "................"]
GEM = ["................", "................", ".......KK.......", "......KCCK......", ".....KCWCCK.....", "....KCCWCCCK....",
       "...KCCWCCCCCK...", "..KMCCCCCCCCMK..", "...KMCCCCCCMK...", "....KMCCCCMK....", ".....KMCCMK.....", "......KMMK......",
       ".......KK.......", "................", "................", "................"]

STYLES = {
    'architect': dict(K='#0d0809', rim='#d9a441', rimlt='#ffe3a0', rimdk='#7a4f1c', body='#3a2a2a', grate='#1a1213',
                      ember='#ff7a1a', glow='#ff7a1a', glowline='#ffd98a', f1='#7a1608', f2='#e0551a', f3='#ffc15a',
                      iron1='#4a4244', iron2='#2f2729', iron3='#8a7a70', handle='#b07a38',
                      fill_top='#ffe08a', fill_mid='#ff8a1e', fill_bot='#a8240a', emblem=ANVIL, wings=True, orn=True,
                      L='#6e625e', D='#2f2729', H='#a89a8e', B='#d4c9ae', O='#ff9a1f', Y='#fff2a0', R='#d2380c', M='#4a4244'),
    'echo': dict(K='#0a0814', rim='#b99ae8', rimlt='#efe0ff', rimdk='#4a2f7a', body='#2c1d4e', grate='#120c22',
                 ember='#58f0e8', glow='#b45cff', glowline='#aef7ff', f1='#2c1650', f2='#6a35b8', f3='#c79bff',
                 iron1='#6a4aa8', iron2='#32185c', iron3='#c79bff', handle='#8d68c9',
                 fill_top='#e8baff', fill_mid='#a050ff', fill_bot='#4a1690', emblem=GEM, wings=True, orn=False, C='#58f0e8', W='#ffffff',
                 L='#58f0e8', D='#32185c', B='#58f0e8', O='#ff9cf0', Y='#ffffff', R='#6a1fb0', M='#7a35c9'),
    'forge': dict(K='#0d0809', rim='#d9a441', rimlt='#fff0a8', rimdk='#6b4318', body='#3a2a2a', grate='#1a1213',
                  ember='#ffd04a', glow='#ffd04a', glowline='#fff0a8', f1='#7a4f1c', f2='#d9a441', f3='#fff0a8',
                  iron1='#4a4244', iron2='#2f2729', iron3='#8a7a70', handle='#b07a38',
                  fill_top='#fff6c0', fill_mid='#ffc040', fill_bot='#c06a10', emblem=HELM, wings=False, orn=False,
                  L='#5e5350', D='#2f2729', B='#d4c9ae', O='#ff9a1f', Y='#fff2a0', R='#d2380c', M='#4a4244'),
}

def preview(path):
    bg = Image.new('RGBA', (272, 40 * 3 + 20), (18, 22, 32, 255)); d = ImageDraw.Draw(bg)
    y = 6
    for n in STYLES:
        fr = Image.open(os.path.join(OUT, n + '_frame.png')); fl = Image.open(os.path.join(OUT, n + '_fill.png'))
        t = lay(); t.paste(Image.new('RGBA', (GW, GH), (20, 12, 14, 255)), (GX, GY))
        t.paste(fl.crop((0, 0, int(GW * .7), GH)), (GX, GY)); t.alpha_composite(fr)
        bg.alpha_composite(t, (8, y)); y += 44
    bg.resize((1088, bg.height * 4), Image.NEAREST).convert('RGB').save(path)

if __name__ == '__main__':
    os.makedirs(OUT, exist_ok=True)
    for n, st in STYLES.items():
        frame(n, st); fill(n, st)
    if '--preview' in sys.argv: preview(sys.argv[sys.argv.index('--preview') + 1])
    print('ok')
