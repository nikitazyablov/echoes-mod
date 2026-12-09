"""Раскалённый молот: architect_hot.png (те же UV, что у architect.png, закрашены только кубы молота)."""
import re, random
from PIL import Image
src = open('src/main/java/dev/echoes/client/ArchitectModel.java', encoding='utf-8').read()
a = src.index('addOrReplaceChild("hammer"')
b = src.index('PartPose', a)
body = src[a:b]
tex = Image.open('src/main/resources/assets/echoes/textures/entity/architect.png').convert('RGBA')
out = Image.new('RGBA', tex.size)
rnd = random.Random(4)
ramp = [(110, 20, 6), (170, 40, 10), (230, 90, 20), (255, 150, 40), (255, 215, 110)]
for m in re.finditer(r'texOffs\((\d+), (\d+)\)\.addBox\(([-\d.f]+), ([-\d.f]+), ([-\d.f]+), ([\d.f]+), ([\d.f]+), ([\d.f]+)', body):
    u, v = int(m[1]), int(m[2])
    w, h, d = (int(float(m[i].rstrip('f'))) for i in (6, 7, 8))
    for y in range(v, v + d + h):
        for x in range(u, u + 2 * (d + w)):
            if x >= tex.width or y >= tex.height:
                continue
            r, g, bl, al = tex.getpixel((x, y))
            if al == 0:
                continue
            lum = (r + g + bl) / 765
            t = min(0.999, lum * 2.2 + rnd.random() * 0.25)
            out.putpixel((x, y), ramp[int(t * 5)] + (235,))
out.save('src/main/resources/assets/echoes/textures/entity/architect_hot.png')
