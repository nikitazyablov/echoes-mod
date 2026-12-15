"""Ядро кузни в стиле референса пользователя: графитовая рамка, красные вставки, золотые/бронзовые уголки,
лавовые прутья (анимация), решётка. Пишет текстуры, модели 3 стадий и плоскую иконку."""
import json, sys
from PIL import Image
H = lambda s: tuple(int(s[i:i+2], 16) for i in (1, 3, 5))
OUT, BASE, LIT, DK, DEEP = H('#1B1A1E'), H('#2D2C33'), H('#43424B'), H('#242329'), H('#141317')
STEEL = H('#575661')
RED, REDL = H('#5E2323'), H('#7D322E')
GOLD_D, GOLD, GOLD_L, GOLD_R = H('#6E4C1E'), H('#B58A3C'), H('#DDB863'), H('#3E2810')
BR_D, BR, BR_L, BR_R = H('#4A2E1B'), H('#8C5A32'), H('#B87D4B'), H('#2E1B0E')
LAVA = [H(c) for c in ('#9E3A14', '#C4501A', '#E0701E', '#F08A24', '#F5A02C', '#F8B838', '#FAD050', '#FFE680')]
EMB = [H(c) for c in ('#1B1A1E', '#1B1A1E', '#201618', '#2A1414', '#3A1616', '#5E2323', '#7D322E', '#9E471E')]
D = 'src/main/resources/assets/echoes/'


def frame():
    im = Image.new('RGB', (16, 16), BASE); p = im.putpixel
    for i in range(16):
        for xy in ((i, 0), (i, 15), (0, i), (15, i)): p(xy, OUT)
    for i in range(1, 15):
        p((i, 1), LIT); p((1, i), LIT); p((i, 14), DK); p((14, i), DK)
    # красные вставки по бокам
    for y in range(4, 12):
        for x in (2, 3, 12, 13): p((x, y), RED)
        p((2, y), REDL); p((12, y), REDL)
    # золотые точки-заклёпки
    for xy in ((2, 2), (13, 2), (2, 13), (13, 13)): p(xy, GOLD)
    # верхняя и нижняя планки окна
    for x in range(3, 13): p((x, 3), STEEL); p((x, 12), LIT)
    return im


def front(state, phase=0):
    im = frame(); p = im.putpixel
    for x in range(3, 13):
        for y in range(4, 12):
            slot = (x - 3) % 3
            bar = slot == 0
            if bar or x == 12:
                p((x, y), BASE if y < 8 else DK)
                if bar: p((x, y), LIT if y < 6 else BASE)
                continue
            if state == 'active':
                i = (y - 4 + phase) % 8
                # волна: фаза двигает яркость вдоль слота
                i = min(7, max(0, (y - 4) + (1 if (phase + x) % 4 < 2 else 0) - (1 if (phase + x) % 4 == 3 else 0)))
                p((x, y), LAVA[i])
            elif state == 'dormant':
                p((x, y), EMB[(y - 4)])
            else:
                p((x, y), DEEP)
    if state == 'broken':
        for xy in ((5, 6), (6, 7), (7, 8), (8, 9), (9, 5), (10, 6)): p(xy, OUT)
        for xy in ((6, 6), (7, 7), (8, 8)): p(xy, LIT)
    return im


def side(state):
    im = frame(); p = im.putpixel
    for x in range(3, 13):
        for y in range(4, 12):
            p((x, y), DEEP if (x + y) % 2 else (LIT if state != 'active' else STEEL))
    if state == 'active':
        for y in (10, 11):
            for x in range(4, 12):
                if (x + y) % 2 == 0: p((x, y), LAVA[2])
    return im


def top(state):
    im = Image.new('RGB', (16, 16), BASE); p = im.putpixel
    for i in range(16):
        for xy in ((i, 0), (i, 15), (0, i), (15, i)): p(xy, OUT)
    for i in range(1, 15):
        p((i, 1), LIT); p((1, i), LIT); p((i, 14), DK); p((14, i), DK)
    for y in range(2, 14):
        for x in range(2, 14):
            bar = (x - 2) % 3 == 0
            if bar: p((x, y), STEEL if y < 8 else LIT)
            elif state == 'active': p((x, y), LAVA[3 + (y % 3)])
            elif state == 'dormant': p((x, y), EMB[7] if (x + y) % 5 == 0 else EMB[1])
            else: p((x, y), DEEP)
    return im


def corner(top_, a, b, c, d):
    """a=тень, b=база, c=свет, d=заклёпка-ямка"""
    im = Image.new('RGB', (4, 4), b); p = im.putpixel
    for i in range(4):
        p((i, 0), c); p((0, i), c); p((i, 3), a); p((3, i), a)
    p((0, 0), c); p((3, 3), a)
    p((1, 1), d); p((2, 1), d); p((1, 2), d)
    p((2, 2), a)
    return im


def main():
    TB = D + 'textures/block/'
    for st in ('dormant', 'active', 'broken'):
        if st == 'active':
            strip = Image.new('RGB', (16, 128))
            for f in range(8): strip.paste(front('active', f), (0, f * 16))
            strip.save(TB + 'forge_heart_front_active.png')
            open(TB + 'forge_heart_front_active.png.mcmeta', 'w').write(json.dumps({"animation": {"frametime": 3, "interpolate": True}}))
        else:
            front(st).save(TB + f'forge_heart_front_{st}.png')
        side(st).save(TB + f'forge_heart_side_{st}.png')
        top(st).save(TB + f'forge_heart_top_{st}.png')
    corner(True, GOLD_D, GOLD, GOLD_L, GOLD_R).save(TB + 'forge_core_corner_gold.png')
    corner(False, BR_D, BR, BR_L, BR_R).save(TB + 'forge_core_corner_bronze.png')

    def faces(tex):
        return {s: {"uv": [0, 0, 16, 16], "texture": tex} for s in ("north", "east", "south", "west", "up", "down")}
    for st in ('dormant', 'active', 'broken'):
        tx = {"front": f"echoes:block/forge_heart_front_{st}", "side": f"echoes:block/forge_heart_side_{st}",
              "top": f"echoes:block/forge_heart_top_{st}", "gold": "echoes:block/forge_core_corner_gold",
              "bronze": "echoes:block/forge_core_corner_bronze", "particle": f"echoes:block/forge_heart_side_{st}"}
        full = lambda t: {"uv": [0, 0, 16, 16], "texture": t}
        els = [{"from": [0, 0, 0], "to": [16, 16, 16], "faces": {"north": full("#front"), "south": full("#front"),
               "east": full("#side"), "west": full("#side"), "up": full("#top"), "down": full("#side")}}]
        for x in (-0.3, 12.3):
            for y in (-0.3, 12.3):
                for z in (-0.3, 12.3):
                    els.append({"from": [x, y, z], "to": [x + 4, y + 4, z + 4],
                                "faces": faces("#gold" if y > 6 else "#bronze")})
        json.dump({"textures": tx, "elements": els}, open(D + f'models/block/forge_heart_{st}.json', 'w'))
    # плоская иконка
    ic = front('active', 0).convert('RGBA')
    for cx, cy, c in ((0, 0, 'g'), (12, 0, 'g'), (0, 12, 'b'), (12, 12, 'b')):
        cr = (corner(True, GOLD_D, GOLD, GOLD_L, GOLD_R) if c == 'g' else corner(False, BR_D, BR, BR_L, BR_R))
        ic.paste(cr, (cx, cy))
    ic.save(D + 'textures/item/forge_heart.png')


if __name__ == '__main__':
    main()
    S = 10
    sheet = Image.new('RGB', (4 * (16 * S + 8) + 8, 3 * (16 * S + 8) + 8), (58, 58, 58))
    for r, st in enumerate(('dormant', 'active', 'broken')):
        for c, (n, im) in enumerate((('front', front(st, 3)), ('side', side(st)), ('top', top(st)))):
            sheet.paste(im.resize((16 * S, 16 * S), Image.NEAREST), (8 + c * (16 * S + 8), 8 + r * (16 * S + 8)))
    for r, (cg, cb) in enumerate([(corner(True, GOLD_D, GOLD, GOLD_L, GOLD_R), corner(False, BR_D, BR, BR_L, BR_R))]):
        sheet.paste(cg.resize((64, 64), Image.NEAREST), (8 + 3 * (16 * S + 8), 8))
        sheet.paste(cb.resize((64, 64), Image.NEAREST), (8 + 3 * (16 * S + 8), 80))
    sheet.save(sys.argv[1] if len(sys.argv) > 1 else '/tmp/heart.png')
