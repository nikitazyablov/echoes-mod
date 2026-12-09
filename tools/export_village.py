#!/usr/bin/env python3
"""Экспорт деревни (tools/village_concept.py) в структуры Minecraft (.nbt):
data/echoes/structure/village.nbt и village_burnt.nbt. Запуск из корня репозитория: python3 tools/export_village.py"""
import gzip, importlib.util, os, struct, sys

sys.argv = ['x']
spec = importlib.util.spec_from_file_location('v', os.path.join(os.path.dirname(__file__), 'village_concept.py'))
v = importlib.util.module_from_spec(spec)
spec.loader.exec_module(v)

OUT = 'src/main/resources/data/echoes/structure/'
LEAF = {'persistent': 'true'}
MAP = {
    'dirt': 'dirt', 'grass': 'grass_block', 'leaves': ('spruce_leaves', LEAF), 'log': ('spruce_log', {}), 'plank': 'oak_planks',
    'plank_d': 'dark_oak_planks', 'stone': 'stone_bricks', 'stone_d': 'mossy_stone_bricks', 'sand': 'sand', 'path': 'dirt_path',
    'water': 'water', 'cobble': 'cobblestone', 'plaster_w': 'white_terracotta', 'plaster_y': 'smooth_sandstone',
    'plaster_b': 'light_blue_terracotta', 'plaster_p': 'pink_terracotta', 'terra': 'red_terracotta', 'terra_d': 'terracotta',
    'slate_p': 'deepslate_tiles', 'slate_pd': 'polished_deepslate', 'roof_w': 'spruce_planks', 'roof_wd': 'dark_oak_planks',
    'roof_d': 'dark_oak_planks', 'roof_s': 'stone_bricks', 'fence': 'oak_fence', 'chimney': 'cobblestone', 'moss': 'moss_block',
    'win': 'glass_pane', 'glass': 'glass', 'lantern': 'lantern', 'soul': 'soul_lantern', 'wheat': ('wheat', {'age': '7'}),
    'farmland': ('farmland', {'moisture': '7'}), 'flower_r': 'poppy', 'flower_y': 'dandelion', 'flower_b': 'cornflower',
    'flower_w': 'azure_bluet', 'wool_c': 'white_wool', 'wool_r': 'red_wool', 'wool_o': 'orange_wool', 'wool_p': 'purple_wool',
    'wool_t': 'cyan_wool', 'hay': ('hay_block', {}), 'barrel': 'barrel', 'iron': 'iron_block', 'coal': 'coal_block',
    'forge': 'magma_block', 'crystal': 'amethyst_block', 'obsidian': 'obsidian',
    'ash': 'tuff', 'char': 'blackstone', 'char_l': 'polished_blackstone', 'fire': 'fire', 'fire_y': 'fire', 'smoke': None,
}


# ---- минимальный писатель NBT
def tag_name(n):
    b = n.encode()
    return struct.pack('>H', len(b)) + b


def w_int(n): return struct.pack('>i', n)
def w_str(s): b = s.encode(); return struct.pack('>H', len(b)) + b


def compound(items):  # items: list of (name, type_id, payload bytes)
    out = b''
    for name, t, payload in items:
        out += bytes([t]) + tag_name(name) + payload
    return out + b'\x00'


def lst(type_id, payloads):
    return bytes([type_id]) + w_int(len(payloads)) + b''.join(payloads)


def structure(blocks, size):
    keys = {}
    palette = []
    entries = []
    for (x, y, z), n in sorted(blocks.items()):
        m = MAP.get(n)
        if m is None:
            continue
        name, props = (m, {}) if isinstance(m, str) else m
        if name == 'oak_fence':
            props = {}
        k = (name, tuple(sorted(props.items())))
        if k not in keys:
            keys[k] = len(palette)
            pal = [('Name', 8, w_str('minecraft:' + name))]
            if props:
                pal.append(('Properties', 10, compound([(a, 8, w_str(b)) for a, b in sorted(props.items())])))
            palette.append(compound(pal))
        entries.append(compound([('pos', 9, lst(3, [w_int(x), w_int(y), w_int(z)])), ('state', 3, w_int(keys[k]))]))
    root = compound([('DataVersion', 3, w_int(3955)), ('size', 9, lst(3, [w_int(s) for s in size])),
                     ('palette', 9, lst(10, palette)), ('blocks', 9, lst(10, entries)), ('entities', 9, lst(10, []))])
    return b'\x0a' + tag_name('') + root, len(entries)


def export(name, build):
    v.W.clear()
    build()
    ys = [k[1] for k in v.W]
    size = (v.N, max(ys) + 1, v.N)
    data, n = structure(v.W, size)
    os.makedirs(OUT, exist_ok=True)
    with gzip.open(OUT + name + '.nbt', 'wb') as f:
        f.write(data)
    print(name, 'блоков:', n, 'размер:', size, 'байт:', os.path.getsize(OUT + name + '.nbt'))


export('village', v.build_organic)
import json
pois = {}
for name, (x, z) in v.POI_XZ.items():
    y = max((k[1] for k in v.W if k[0] == x and k[2] == z and k[1] < 40 and v.W[k] not in ('fence', 'lantern', 'soul', 'water')), default=2)
    pois[name] = [x, y + 1, z]
os.makedirs('src/main/resources/data/echoes/village', exist_ok=True)
json.dump(pois, open('src/main/resources/data/echoes/village/pois.json', 'w'), indent=1)
print('точек:', len(pois), sorted(pois))
export('village_burnt', v.build_burnt)
