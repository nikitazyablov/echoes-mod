"""Горн призыва 3x3x3 (собранный мультиблок схлопывается в него). Запуск из корня: python3 tools/gen_summon_furnace.py"""
import json, os, sys
sys.path.insert(0, 'tools')
import gen_giant_forge as g

R = g.R
S = 48
BOXES = g.FURNACE_BOXES


def cell(cx, cy, cz):
    return g.cell_elements(BOXES, (3, 3, 3), cx, cy, cz)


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
