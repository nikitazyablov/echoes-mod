"""Превью одного дома: python3 house_preview.py <имя> out.png [view]"""
import sys, random
import village_concept as vc
import house_kit as hk
from village_concept import put, fill, stair, slab

SURF = vc.SURF
Y = SURF + 1


def ground(cx, cz, r=14):
    for x in range(cx - r, cx + r):
        for z in range(cz - r, cz + r):
            put(x, 0, z, 'dirt'); put(x, 1, z, 'dirt'); put(x, SURF, z, 'grass')


def smithy(x0, z0, rnd):
    w, d = 13, 7
    hk.box_walls(x0, z0, w, d, Y, 5, door=None, rnd=rnd)
    top = hk.gable_roof(x0, z0, w, d, Y + 5, 'x', rnd=rnd)
    fill(x0 + 1, Y, z0 + 1, x0 + w - 2, Y, z0 + d - 2, 'plank')
    hk.chimney(x0 + w - 3, z0 + 2, Y, top + 2)
    # выступ с крыльцом по центру фасада
    hk.wing(x0 + 4, z0 + d - 1, 5, 5, Y, 5, rnd=rnd)
    hk.flower_box(x0 + 2, x0 + 3, z0 + d - 1, Y + 1)
    hk.flower_box(x0 + 10, x0 + 11, z0 + d - 1, Y + 1)
    # открытая кузня справа
    ax0 = x0 + w
    for z in (z0, z0 + d - 1):
        for x in (ax0 + 4,):
            for i in range(4):
                put(x, Y + i, z, 'log')
    for x in range(ax0, ax0 + 6):
        for z in range(z0 - 1, z0 + d + 1):
            put(x, Y + 3 + (0 if x > ax0 + 1 else 1), z, slab('spruce'))
    fill(ax0, Y, z0 + 1, ax0 + 4, Y, z0 + d - 2, 'cobble')
    put(ax0 + 2, Y + 1, z0 + 2, 'forge'); put(ax0 + 2, Y + 2, z0 + 2, 'fire')
    put(ax0 + 3, Y + 1, z0 + 4, 'iron'); put(ax0 + 1, Y + 1, z0 + 5, 'barrel'); put(ax0 + 1, Y + 1, z0 + 1, 'barrel')
    hk.bush(x0 + 1, z0 + d + 2, Y, 1, rnd)
    hk.bush(x0 + w - 2, z0 + d + 2, Y, 1, rnd)
    hk.lantern_post(x0 + 3, z0 + d + 5, Y, 2)
    hk.lantern_post(x0 + 10, z0 + d + 5, Y, 2)


BUILDS = {'smithy': smithy}

if __name__ == '__main__':
    name, out = sys.argv[1], sys.argv[2]
    view = int(sys.argv[3]) if len(sys.argv) > 3 else 0
    vc.W.clear()
    ground(28, 28)
    BUILDS[name](18, 22, random.Random(7))
    img = vc.render(view=view, S=26, oyf=-0.27, tint=(1.0, 0.96, 0.9), size=(1400, 1000))
    img.save(out)
