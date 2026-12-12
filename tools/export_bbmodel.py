"""Экспорт кузни в формат Blockbench (.bbmodel): python3 tools/export_bbmodel.py forge out.bbmodel"""
import base64, io, json, sys, uuid
sys.path.insert(0, 'tools')
import preview_models as pm
from PIL import Image

kind, out = sys.argv[1], sys.argv[2]
els, size = pm.load(kind)
atlas = Image.open(pm.R + 'textures/block/giant_forge.png').convert('RGBA')
buf = io.BytesIO(); atlas.save(buf, 'PNG')
k = atlas.width / 16.0
elements = []
for i, e in enumerate(els):
    faces = {}
    for f, fd in e['faces'].items():
        u0, v0, u1, v1 = fd['uv']
        faces[f] = {'uv': [u0 * k, v0 * k, u1 * k, v1 * k], 'texture': 0}
    elements.append({'name': 'cube_%d' % i, 'type': 'cube', 'uuid': str(uuid.uuid4()),
                     'from': e['from'], 'to': e['to'], 'origin': [0, 0, 0], 'rotation': [0, 0, 0],
                     'faces': faces})
doc = {'meta': {'format_version': '4.10', 'model_format': 'java_block', 'box_uv': False},
       'name': 'architect_forge', 'model_identifier': '', 'visible_box': [1, 1, 0],
       'resolution': {'width': atlas.width, 'height': atlas.height},
       'elements': elements, 'outliner': [e['uuid'] for e in elements],
       'textures': [{'name': 'giant_forge.png', 'id': '0', 'width': atlas.width, 'height': atlas.height,
                     'uv_width': atlas.width, 'uv_height': atlas.height,
                     'source': 'data:image/png;base64,' + base64.b64encode(buf.getvalue()).decode()}]}
json.dump(doc, open(out, 'w'))
print(len(elements), 'elements')
