"""Пиксельные партиклы мода. Запуск из корня: python3 tools/gen_particles.py [preview.png]"""
import json, math, os, random, sys
from PIL import Image

TEX = 'src/main/resources/assets/echoes/textures/particle'
DEF = 'src/main/resources/assets/echoes/particles'
os.makedirs(TEX, exist_ok=True); os.makedirs(DEF, exist_ok=True)

# 0 прозрачно, 1 кайма, 2 тело, 3 свет, 4 ядро
PAL = {
    'spark': [(86,22,128),(184,72,228),(238,146,250),(255,232,255)],
    'flame': [(104,10,34),(214,30,62),(255,108,84),(255,226,170)],
    'rune':  [(22,76,108),(52,168,200),(130,236,236),(236,255,255)],
    'shard': [(30,18,48),(76,40,116),(146,88,204),(230,190,255)],
}
FRAMES = {
 'spark': [  # четырёхлучевая искра, гаснет
  ["...11...","...22...","..1331..","12344321","12344321","..1331..","...22...","...11..."],
  ["........","...11...","...22...",".123321.",".123321.","...22...","...11...","........"],
  ["........","........","...11...","..1331..","..1331..","...11...","........","........"],
  ["........","........","........","...12...","...21...","........","........","........"]],
 'flame': [  # язычок ярости
  ["....1...","...12...","..1221..",".122321.",".1234321","12344321",".123321.","..1111.."],
  ["...1....","...21...","..1231..","..12321.",".123431.",".123421.","..1221..","...11..."],
  ["........","....1...","...12...","..1231..","..1341..","..1231..","...11...","........"],
  ["........","........","....1...","...12...","...231..","...11...","........","........"]],
 'rune': [   # бирюзовый блик: мерцает и тает
  ["1......1",".2....2.","..3333..","..3443..","..3443..","..3333..",".2....2.","1......1"],
  ["...11...","...22...","...33...","12344321","12344321","...33...","...22...","...11..."],
  ["........",".1....1.","..2..2..","...44...","...44...","..2..2..",".1....1.","........"],
  ["........","........","...12...","..2442..","..2442..","...21...","........","........"]],
 'shard': [  # осколки кристалла
  ["...1....","..141...","..1431..",".14321..",".13321..","..1321..","..121...","...1...."],
  ["........",".111....",".14311..","..13321.","..123321","...12221","....111.","........"],
  ["........","....1...","...141..","..14321.",".122221.",".11111..","........","........"]],
}

sheet = Image.new('RGBA', (4*72, (len(FRAMES)+1)*72), (28,22,40,255))
for row, (name, frames) in enumerate(FRAMES.items()):
    ids = []
    for n, grid in enumerate(frames):
        assert len(grid) == 8 and all(len(r) == 8 for r in grid), (name, n)
        im = Image.new('RGBA', (8,8), (0,0,0,0))
        for y, r in enumerate(grid):
            for x, ch in enumerate(r):
                alpha = {'1':110,'2':185}.get(ch, 255) if name == 'rune' else 255
                if ch != '.': im.putpixel((x,y), PAL[name][int(ch)-1] + (alpha,))
        im.save(f'{TEX}/{name}_{n}.png'); ids.append(f'echoes:{name}_{n}')
        big = im.resize((64,64), Image.NEAREST); sheet.paste(big, (n*72+4, row*72+4), big)
    with open(f'{DEF}/echo_{name}.json', 'w') as fh:
        json.dump({'textures': ids}, fh); fh.write('\n')
# метка под ударом: светящийся разлом в полу 16x16, два кадра пульса
def crack(frame):
    rng = random.Random(5)
    im = Image.new('RGBA', (16,16), (0,0,0,0))
    for x in range(16):
        for y in range(16):
            d = math.hypot(x-7.5, y-7.5)
            if d < 7.6:                                   # мягкое зарево
                a = int((1 - d/7.6) ** 1.2 * (150 if frame else 115))
                im.putpixel((x,y), (214,40,140,a))
    line = set()
    for branch in range(5):
        ang = branch * math.tau/5 + rng.uniform(-0.3,0.3); px, py = 7.5, 7.5
        for step in range(rng.randint(5,7)):
            ang += rng.uniform(-0.7,0.7)
            px += math.cos(ang); py += math.sin(ang)
            if 0 <= round(px) < 16 and 0 <= round(py) < 16: line.add((round(px), round(py), step))
    for x, y, step in line:
        col = (255,214,236,255) if step < 2 else (255,96,176,255) if step < 5 else (190,36,120,220)
        im.putpixel((x,y), col)
    for x, y in ((7,7),(8,7),(7,8),(8,8)): im.putpixel((x,y), (255,244,250,255) if frame else (255,190,226,255))
    return im
ids = []
for n in range(2):
    im = crack(n); im.save(f'{TEX}/mark_{n}.png'); ids.append(f'echoes:mark_{n}')
    big = im.resize((64,64), Image.NEAREST); sheet.paste(big, (n*72+4, len(FRAMES)*72+4), big)
with open(f'{DEF}/echo_mark.json', 'w') as fh:
    json.dump({'textures': ids}, fh); fh.write('\n')
if len(sys.argv) > 1: sheet.save(sys.argv[1])
