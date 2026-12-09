"""Броня Архитектора (фаза 2): architect_armor2.png (шлем+нагрудник) и architect_armor1.png (только нагрудник).
Перекрашивает UV-области кубов head и torso в стальные пластины с заклёпками."""
import re, random
from PIL import Image
src = open('src/main/java/dev/echoes/client/ArchitectModel.java', encoding='utf-8').read()
tex = Image.open('src/main/resources/assets/echoes/textures/entity/architect.png').convert('RGBA')
RAMP = [(26, 30, 40), (48, 54, 68), (80, 88, 104), (118, 128, 146), (164, 174, 192), (210, 216, 228)]


def rects(name, owner):
    a = src.index('%s.addOrReplaceChild("%s"' % (owner, name))
    b = src.index('PartPose', a)
    out = []
    for m in re.finditer(r'texOffs\((\d+), (\d+)\)\.addBox\(([-\d.f]+), ([-\d.f]+), ([-\d.f]+), ([\d.f]+), ([\d.f]+), ([\d.f]+)', src[a:b]):
        u, v = int(m[1]), int(m[2])
        w, h, d = (max(1, int(round(float(m[i].rstrip('f'))))) for i in (6, 7, 8))
        out.append((u, v, 2 * (d + w), d + h))
    return out


def plate(img, regions, seed):
    rnd = random.Random(seed)
    for (u, v, w, h) in regions:
        for y in range(v, v + h):
            for x in range(u, u + w):
                if x >= img.width or y >= img.height:
                    continue
                r, g, b, a = img.getpixel((x, y))
                if a == 0:
                    continue
                lum = (r + g + b) / 765
                i = int(min(0.99, lum * 1.6 + rnd.random() * 0.18) * len(RAMP))
                c = RAMP[i]
                lx, ly = x - u, y - v
                if lx % 5 == 0 or ly % 5 == 0:
                    c = tuple(max(0, k - 22) for k in c)       # швы пластин
                elif lx % 5 == 2 and ly % 5 == 2:
                    c = tuple(min(255, k + 50) for k in c)     # заклёпки
                img.putpixel((x, y), c + (a,))


torso = rects('torso', 'hips')
head = rects('head', 'torso')
print('torso cubes', len(torso), 'head cubes', len(head))
for name, parts in (('architect_armor1', torso), ('architect_armor2', torso + head)):
    im = tex.copy()
    plate(im, parts, 9)
    im.save('src/main/resources/assets/echoes/textures/entity/%s.png' % name)
