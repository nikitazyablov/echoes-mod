"""Горн призыва 3x3x3 (собранный мультиблок схлопывается в него). Запуск из корня: python3 tools/gen_summon_furnace.py"""
import json, os, sys
sys.path.insert(0, 'tools')
import gen_giant_forge as g

R = g.R
S = 48
BOXES = [
    (0, 48, 0, 16, 0, 48, 'plinth', 'steel_dark'),
    (4, 44, 16, 36, 8, 44, 'plate', 'steel_dark'),
    (4, 14, 16, 36, 2, 8, 'plate', 'steel_dark'),
    (34, 44, 16, 36, 2, 8, 'plate', 'steel_dark'),
    (14, 34, 16, 22, 2, 8, 'plate', 'steel_dark'),
    (14, 34, 30, 36, 2, 8, 'gold', 'gold'),
    (14, 34, 22, 30, 5, 7, 'fire', 'fire'),
    (2, 46, 36, 42, 4, 46, 'steel_light', 'steel_dark'),
    (12, 36, 42, 44, 12, 36, 'fire', 'fire'),
    (0, 8, 16, 48, 0, 8, 'plate', 'gold'),
    (40, 48, 16, 48, 0, 8, 'plate', 'gold'),
    (0, 8, 16, 48, 40, 48, 'plate', 'gold'),
    (40, 48, 16, 48, 40, 48, 'plate', 'gold'),
]


def cell(cx, cy, cz):
    els = []
    o = (cx * 16, cy * 16, cz * 16)
    for b in BOXES:
        lo = [max(b[0], o[0]), max(b[2], o[1]), max(b[4], o[2])]
        hi = [min(b[1], o[0] + 16), min(b[3], o[1] + 16), min(b[5], o[2] + 16)]
        if any(hi[i] <= lo[i] for i in range(3)):
            continue
        faces = {}
        for f in ('north', 'south', 'east', 'west', 'up', 'down'):
            mat = b[7] if f == 'up' else b[6]
            faces[f] = {'uv': [round(v, 4) for v in g.face_uv(f, lo, hi, mat)], 'texture': '#t'}
        els.append({'from': [lo[i] - o[i] for i in range(3)], 'to': [hi[i] - o[i] for i in range(3)], 'faces': faces})
    return els


parts = []
variants = {}
for cz in range(3):
    for cy in range(3):
        for cx in range(3):
            if (cx, cy, cz) == (1, 0, 1):
                continue  # здесь стоит Сердце кузни
            els = cell(cx, cy, cz)
            if not els:
                continue
            idx = cx + 3 * (cy + 3 * cz)
            parts.append(idx)
            json.dump({'textures': {'t': 'echoes:block/giant_forge', 'particle': 'echoes:block/giant_forge'}, 'elements': els},
                      open(R + 'models/block/furnace_part_%d.json' % idx, 'w'))
            for i, face in enumerate(('north', 'east', 'south', 'west')):
                v = {'model': 'echoes:block/furnace_part_%d' % idx}
                if i:
                    v['y'] = 90 * i
                variants['facing=%s,part=%d' % (face, idx)] = v
json.dump({'variants': variants}, open(R + 'blockstates/summon_furnace.json', 'w'))
open('src/main/java/dev/echoes/FurnaceParts.java', 'w').write('''package dev.echoes;

/** Ячейки горна призыва с геометрией (генерируется tools/gen_summon_furnace.py). */
final class FurnaceParts {
    static final int[] PARTS = {%s};

    private FurnaceParts() {
    }
}
''' % ', '.join(map(str, parts)))
json.dump({'parent': 'minecraft:item/generated', 'textures': {'layer0': 'echoes:item/architect_forge'}},
          open(R + 'models/item/summon_furnace.json', 'w'))
print('parts', len(parts))
