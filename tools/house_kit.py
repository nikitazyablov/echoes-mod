"""Набор для постройки домов в стиле референсов (слоёные крыши из ступеней/плит, цоколь, каркас, пристройки).
Блоки: обычные имена village_concept + составные stair()/slab()."""
import random
import village_concept as vc
from village_concept import put, fill, stair, slab

OPP = {'north': 'south', 'south': 'north', 'east': 'west', 'west': 'east'}


def box_walls(x0, z0, w, d, y, h, wall='plaster_y', post='log', beam='plank_d', base='stone', win_rows=(2,), door=None, windows=True, rnd=None):
    """Стены: цоколь (1), штукатурка, угловые столбы, балки сверху и посередине, окна."""
    rnd = rnd or random.Random(1)
    x1, z1 = x0 + w - 1, z0 + d - 1
    for x in range(x0, x1 + 1):
        for z in range(z0, z1 + 1):
            edge = x in (x0, x1) or z in (z0, z1)
            if not edge:
                continue
            corner = x in (x0, x1) and z in (z0, z1)
            for i in range(h):
                if i == 0:
                    n = base
                elif corner:
                    n = post
                elif i == h - 1:
                    n = beam
                else:
                    n = wall
                put(x, y + i, z, n)
    # вертикальные стойки каркаса каждые 4 блока
    for x in range(x0 + 4, x1, 4):
        for z in (z0, z1):
            for i in range(1, h - 1):
                put(x, y + i, z, beam)
    for z in range(z0 + 4, z1, 4):
        for x in (x0, x1):
            for i in range(1, h - 1):
                put(x, y + i, z, beam)
    # окна
    if windows:
        for x in range(x0 + 2, x1 - 1, 4):
            for z in (z0, z1):
                if door and door[0] == x and door[1] == z:
                    continue
                for r in win_rows:
                    put(x, y + r, z, 'win')
                    put(x + 1, y + r, z, 'win')
        for z in range(z0 + 2, z1 - 1, 4):
            for x in (x0, x1):
                for r in win_rows:
                    put(x, y + r, z, 'win')
    if door:
        dx, dz = door
        for i in range(1, 3):
            put(dx, y + i, dz, None)
            vc.W.pop((dx, y + i, dz), None)
        put(dx - 1, y + 1, dz, 'plank_d'); put(dx + 1, y + 1, dz, 'plank_d')
        put(dx - 1, y + 2, dz, 'plank_d'); put(dx + 1, y + 2, dz, 'plank_d')
        put(dx, y + 3, dz, 'plank_d')


def gable_roof(x0, z0, w, d, y, axis='x', over=1, over_g=1, mat='spruce', trim='dark_oak', wall='plaster_y', rnd=None, patch=0.1, back=None):
    """Двускатная крыша из ступеней со свесами. (x0,z0,w,d) — габарит стен, y — первый ряд крыши."""
    rnd = rnd or random.Random(2)
    if axis == 'x':
        zs, ze = z0 - over, z0 + d - 1 + over
        xs, xe = x0 - over_g, x0 + w - 1 + over_g
        i = 0
        while zs + i <= ze - i:
            for x in range(xs, xe + 1):
                m = trim if i == 0 else (rnd.choice(['oak', mat]) if rnd.random() < patch else mat)
                if zs + i == ze - i:
                    put(x, y + i, zs + i, 'sp_plank' if i else 'plank_d')
                    put(x, y + i + 1, zs + i, slab('dark_oak' if x in (xs, xe) else mat))
                else:
                    put(x, y + i, zs + i, stair(m, 'south'))
                    put(x, y + i, ze - i, stair(m, 'north'))
            # заполнение фронтонов
            if zs + i + 1 <= ze - i - 1 and i >= over:
                for gx in (x0, x0 + w - 1):
                    for z in range(zs + i + 1, ze - i):
                        if z0 <= z <= z0 + d - 1:
                            put(gx, y + i, z, wall if (z + i) % 3 else 'plank_d')
            i += 1
        return y + i
    zs, ze = x0 - over, x0 + w - 1 + over
    xs, xe = z0 - (over_g if back is None else back), z0 + d - 1 + over_g
    i = 0
    while zs + i <= ze - i:
        for z in range(xs, xe + 1):
            m = trim if i == 0 else (rnd.choice(['oak', mat]) if rnd.random() < patch else mat)
            if zs + i == ze - i:
                put(zs + i, y + i, z, 'sp_plank' if i else 'plank_d')
                put(zs + i, y + i + 1, z, slab('dark_oak' if z in (xs, xe) else mat))
            else:
                put(zs + i, y + i, z, stair(m, 'east'))
                put(ze - i, y + i, z, stair(m, 'west'))
        if zs + i + 1 <= ze - i - 1 and i >= over:
            for gz in (z0, z0 + d - 1):
                for x in range(zs + i + 1, ze - i):
                    if x0 <= x <= x0 + w - 1:
                        put(x, y + i, gz, wall if (x + i) % 3 else 'plank_d')
        i += 1
    return y + i


def shed_roof(x0, z0, w, d, y, high='north', mat='spruce', rise=3, over=1):
    """Односкатная пристройка: скат вниз от стены. high — сторона, где скат примыкает к дому."""
    n = 0
    if high in ('north', 'south'):
        rng = range(z0 - over, z0 + d + over)
        sgn = -1 if high == 'south' else 1
        for k, z in enumerate(rng):
            pass
    return y


def chimney(x, z, y0, y1, base='stone'):
    for y in range(y0, y1 + 1):
        put(x, y, z, 'chimney' if y > y0 + 1 else base)
    put(x, y1 + 1, z, slab('cobble'))


def lantern_post(x, z, y, h=2):
    for i in range(h):
        put(x, y + i, z, 'fence')
    put(x, y + h, z, 'lantern')


def bush(x, z, y, r=1, rnd=None, flowers=True):
    rnd = rnd or random.Random(3)
    for dx in range(-r, r + 1):
        for dz in range(-r, r + 1):
            if dx * dx + dz * dz <= r * r + 1:
                put(x + dx, y, z + dz, 'leaves')
                if dx * dx + dz * dz <= r and rnd.random() < 0.6:
                    put(x + dx, y + 1, z + dz, 'leaves')
    if flowers:
        for _ in range(3):
            put(x + rnd.randint(-r - 1, r + 1), y, z + rnd.randint(-r - 1, r + 1) + 2, rnd.choice(['flower_r', 'flower_y', 'flower_w']))


def flower_box(x0, x1, z, y, face='s'):
    for x in range(x0, x1 + 1):
        put(x, y, z + (1 if face == 's' else -1), 'plank_d')
        put(x, y + 1, z + (1 if face == 's' else -1), rnd_flower(x))


def rnd_flower(x):
    return ['flower_r', 'flower_y', 'flower_w', 'flower_b'][x % 4]


def wing(x0, z0, w, d, y, h=5, rnd=None):
    """Выступ с собственной щипцовой крышей (ось конька вдоль z), примыкает к стене z0."""
    box_walls(x0, z0, w, d, y, h, windows=False, rnd=rnd)
    for x in range(x0 + 1, x0 + w - 1):
        for i in range(1, h):
            vc.W.pop((x, y + i, z0), None)
    # окно на фасаде и дверь по центру
    mx = x0 + w // 2
    zf = z0 + d - 1
    for i in range(1, 3):
        vc.W.pop((mx, y + i, zf), None)
    put(mx - 1, y + 1, zf, 'plank_d'); put(mx + 1, y + 1, zf, 'plank_d')
    put(mx - 1, y + 2, zf, 'plank_d'); put(mx + 1, y + 2, zf, 'plank_d')
    put(mx, y + 3, zf, 'plank_d')
    put(mx, y + 4, zf, 'win'); 
    return gable_roof(x0, z0, w, d, y + h, axis='z', over=1, over_g=1, back=0, rnd=rnd)
