"""Текстуры, модели и blockstate блоков кузни: Сердце кузни (3 стадии), Горнило, Кузница Архитектора.
Запуск из корня репозитория: python3 tools/gen_forge_blocks.py"""
import json, math, os, random
from PIL import Image

R = 'src/main/resources/assets/echoes/'
TEX = R + 'textures/block/'
os.makedirs(TEX, exist_ok=True)
os.makedirs(R + 'models/block', exist_ok=True)
os.makedirs(R + 'models/item', exist_ok=True)
os.makedirs(R + 'blockstates', exist_ok=True)

BAS = [(34, 32, 36), (42, 40, 45), (52, 49, 55), (62, 58, 64)]
DARK = (20, 18, 22)
COPPER = [(120, 66, 34), (160, 90, 44), (196, 118, 58), (226, 150, 80)]
LAVA = [(150, 40, 10), (214, 84, 16), (255, 140, 30), (255, 200, 90), (255, 240, 170)]


def px(img, x, y, c):
    if 0 <= x < img.width and 0 <= y < img.height:
        img.putpixel((x, y), c + (255,) if len(c) == 3 else c)


def basalt(img, ox, oy, w, h, seed):
    rnd = random.Random(seed)
    for y in range(h):
        for x in range(w):
            c = BAS[rnd.choice([0, 0, 1, 1, 1, 2, 2, 3])]
            if y % 4 == 0 or (x + (y // 4) * 5) % 8 == 0:
                c = (c[0] - 8, c[1] - 8, c[2] - 8)
            px(img, ox + x, oy + y, c)


def heart_tex(stage, frame=0):
    img = Image.new('RGBA', (16, 16))
    basalt(img, 0, 0, 16, 16, 7 + stage)
    # клетка: тёмные рёбра по краю
    for i in range(16):
        for k in (0, 15):
            px(img, i, k, DARK)
            px(img, k, i, DARK)
    for i in range(1, 15):
        for k in (1, 14):
            px(img, i, k, (26, 24, 29))
            px(img, k, i, (26, 24, 29))
    # медные уголки
    for cx, cy in ((2, 2), (13, 2), (2, 13), (13, 13)):
        for dx in range(2):
            for dy in range(2):
                px(img, cx + dx - (1 if cx > 8 else 0), cy + dy - (1 if cy > 8 else 0), COPPER[1 + (dx + dy) % 2])
    # ядро 8x8
    rnd = random.Random(3 + stage)
    pulse = 0.5 + 0.5 * math.sin(frame / 8 * 2 * math.pi)
    for y in range(4, 12):
        for x in range(4, 12):
            d = math.hypot(x - 7.5, y - 7.5)
            if d > 4.3:
                continue
            if stage == 0:
                t = 0.18 + rnd.random() * 0.1
            elif stage == 1:
                t = (1 - d / 4.3) * (0.65 + 0.35 * pulse) + rnd.random() * 0.12
            else:
                t = 0.06 + (rnd.random() * 0.12 if rnd.random() < 0.3 else 0)
            idx = min(4, int(t * 5.2))
            if stage == 0:
                px(img, x, y, (58 + int(rnd.random() * 22), 32, 30))
            else:
                px(img, x, y, LAVA[idx] if t > 0.14 else (44, 22, 20))
    if stage == 2:
        # трещины крест-накрест
        for i in range(16):
            for (x, y) in ((i, i // 2 + 3), (15 - i, i // 3 + 6)):
                if rnd.random() < 0.8:
                    px(img, x, y, (10, 8, 10))
        for _ in range(14):
            px(img, rnd.randrange(16), rnd.randrange(16), (12, 10, 12))
    if stage == 1:
        # жилки лавы между клеткой и ядром
        for i in (3, 12):
            for j in range(2, 14):
                if rnd.random() < 0.5:
                    px(img, i, j, LAVA[1])
                    px(img, j, i, LAVA[1])
    return img


def save_heart():
    Image.Image.save(heart_tex(0), TEX + 'forge_heart_dormant.png')
    Image.Image.save(heart_tex(2), TEX + 'forge_heart_broken.png')
    frames = [heart_tex(1, f) for f in range(8)]
    sheet = Image.new('RGBA', (16, 16 * 8))
    for i, f in enumerate(frames):
        sheet.paste(f, (0, 16 * i))
    sheet.save(TEX + 'forge_heart_active.png')
    json.dump({'animation': {'frametime': 4, 'interpolate': True}}, open(TEX + 'forge_heart_active.png.mcmeta', 'w'))


def crucible():
    rnd = random.Random(11)
    # боковая
    side = Image.new('RGBA', (16, 16))
    basalt(side, 0, 0, 16, 16, 21)
    for x in range(16):
        for y in (0, 1, 14, 15):
            px(side, x, y, COPPER[0 + (x + y) % 2 + (1 if y in (1, 14) else 0)])
    for y in range(2, 14):
        for x in (0, 15):
            px(side, x, y, COPPER[1])
    for (x, y) in ((1, 1), (14, 1), (1, 14), (14, 14)):
        px(side, x, y, COPPER[3])
    # лёгкие щели с жаром
    for _ in range(5):
        x, y = rnd.randrange(3, 13), rnd.randrange(3, 12)
        px(side, x, y, LAVA[1])
        px(side, x, y + 1, LAVA[0])
    side.save(TEX + 'forge_crucible_side.png')
    # фронт: пасть
    front = side.copy()
    for y in range(4, 12):
        for x in range(3, 13):
            if (x in (3, 12)) or (y in (4, 11)):
                px(front, x, y, DARK)
                continue
            t = (y - 4) / 7
            px(front, x, y, LAVA[min(4, 1 + int((1 - t) * 3 + rnd.random() * 0.9))])
    for x in range(4, 12):
        px(front, x, 3, COPPER[2])
    front.save(TEX + 'forge_crucible_front.png')
    # верх: решётка над лавой
    top = Image.new('RGBA', (16, 16))
    basalt(top, 0, 0, 16, 16, 31)
    for y in range(2, 14):
        for x in range(2, 14):
            px(top, x, y, LAVA[1 + (x * 3 + y * 5) % 3])
    for i in range(2, 14, 3):
        for k in range(2, 14):
            px(top, i, k, DARK)
            px(top, k, i, DARK)
    for i in range(16):
        for k in (0, 1, 14, 15):
            px(top, i, k, COPPER[1 + (i % 2)])
            px(top, k, i, COPPER[1 + (i % 2)])
    top.save(TEX + 'forge_crucible_top.png')


def anvil():
    img = Image.new('RGBA', (32, 32))
    rnd = random.Random(5)
    # левая половина: базальт; правая: ковкий металл
    for y in range(32):
        for x in range(32):
            if x < 16:
                c = BAS[rnd.choice([0, 1, 1, 2])]
            else:
                c = [(54, 56, 66), (66, 68, 80), (80, 82, 96), (96, 98, 112)][rnd.choice([0, 1, 1, 2, 2, 3])]
            px(img, x, y, c)
    # медный кант и лавовые швы
    for x in range(16):
        px(img, x, 0, COPPER[2])
        px(img, x, 15, COPPER[0])
    for x in range(16, 32):
        px(img, x, 16, LAVA[1])
        px(img, x, 17, LAVA[2])
    # рабочая поверхность наковальни: раскалённая полоса
    for y in range(20, 32):
        for x in range(16, 32):
            c = (70 + rnd.randrange(16), 72 + rnd.randrange(16), 84 + rnd.randrange(14))
            px(img, x, y, c)
    for x in range(18, 30):
        for y in (24, 25):
            px(img, x, y, LAVA[2 + (x % 2)])
    img.save(TEX + 'forge_anvil.png')


def box(f, t, tex, u0=0, v0=0):
    faces = {}
    for d in ('north', 'south', 'east', 'west', 'up', 'down'):
        faces[d] = {'texture': tex}
    return {'from': f, 'to': t, 'faces': faces}


def models():
    cube = lambda name, tex: json.dump({'parent': 'minecraft:block/cube_all', 'textures': {'all': tex}},
                                       open(R + 'models/block/' + name + '.json', 'w'), indent=1)
    cube('forge_heart_dormant', 'echoes:block/forge_heart_dormant')
    cube('forge_heart_active', 'echoes:block/forge_heart_active')
    cube('forge_heart_broken', 'echoes:block/forge_heart_broken')
    json.dump({'variants': {'stage=0': {'model': 'echoes:block/forge_heart_dormant'},
                            'stage=1': {'model': 'echoes:block/forge_heart_active'},
                            'stage=2': {'model': 'echoes:block/forge_heart_broken'}}},
              open(R + 'blockstates/forge_heart.json', 'w'), indent=1)
    json.dump({'parent': 'echoes:block/forge_heart_dormant'}, open(R + 'models/item/forge_heart.json', 'w'))

    json.dump({'parent': 'minecraft:block/orientable',
               'textures': {'top': 'echoes:block/forge_crucible_top', 'front': 'echoes:block/forge_crucible_front',
                            'side': 'echoes:block/forge_crucible_side'}},
              open(R + 'models/block/forge_crucible.json', 'w'), indent=1)
    json.dump({'variants': {'facing=north': {'model': 'echoes:block/forge_crucible'},
                            'facing=east': {'model': 'echoes:block/forge_crucible', 'y': 90},
                            'facing=south': {'model': 'echoes:block/forge_crucible', 'y': 180},
                            'facing=west': {'model': 'echoes:block/forge_crucible', 'y': 270}}},
              open(R + 'blockstates/forge_crucible.json', 'w'), indent=1)
    json.dump({'parent': 'echoes:block/forge_crucible'}, open(R + 'models/item/forge_crucible.json', 'w'))

    # Кузница: массивная наковальня на каменной тумбе
    els = []
    parts = [([1, 0, 1], [15, 3, 15], 0), ([3, 3, 3], [13, 7, 13], 0), ([2, 7, 4], [14, 9, 12], 1),
             ([0, 9, 3], [16, 14, 13], 1), ([5, 14, 5], [11, 15, 11], 0)]
    for f, t, half in parts:
        e = box(f, t, '#t')
        for d in e['faces']:
            e['faces'][d]['uv'] = [0 + 8 * half, 0, 8 + 8 * half, 8] if half == 0 else [8, 8, 16, 16]
        els.append(e)
    json.dump({'parent': 'minecraft:block/block', 'textures': {'t': 'echoes:block/forge_anvil', 'particle': 'echoes:block/forge_anvil'},
               'elements': els}, open(R + 'models/block/architect_forge.json', 'w'), indent=1)
    json.dump({'variants': {'': {'model': 'echoes:block/architect_forge'}}},
              open(R + 'blockstates/architect_forge.json', 'w'), indent=1)
    json.dump({'parent': 'echoes:block/architect_forge'}, open(R + 'models/item/architect_forge.json', 'w'))


def lang():
    ru = {'block.echoes.forge_heart': 'Сердце кузни', 'block.echoes.forge_crucible': 'Горнило Архитектора',
          'block.echoes.architect_forge': 'Кузница Архитектора'}
    en = {'block.echoes.forge_heart': 'Forge Heart', 'block.echoes.forge_crucible': "Architect's Crucible",
          'block.echoes.architect_forge': "Architect's Forge"}
    for name, add in (('ru_ru', ru), ('en_us', en)):
        p = R + 'lang/%s.json' % name
        d = json.load(open(p, encoding='utf-8'))
        d.update(add)
        json.dump(d, open(p, 'w', encoding='utf-8'), ensure_ascii=False, indent=2)


if __name__ == '__main__':
    save_heart()
    crucible()
    anvil()
    models()
    lang()
    # превью
    names = ['forge_heart_dormant', 'forge_heart_broken', 'forge_crucible_front', 'forge_crucible_side', 'forge_crucible_top']
    sheet = Image.new('RGBA', (16 * 8 * len(names) + 32 * 8, 16 * 8), (60, 60, 60, 255))
    for i, n in enumerate(names):
        im = Image.open(TEX + n + '.png').convert('RGBA').resize((128, 128), Image.NEAREST)
        sheet.paste(im, (i * 128, 0))
    act = Image.open(TEX + 'forge_heart_active.png').convert('RGBA').crop((0, 32, 16, 48)).resize((128, 128), Image.NEAREST)
    sheet.paste(act, (len(names) * 128, 0))
    sheet.save('docs/forge_blocks_preview.png')
