"""Мини-конструктор .bbmodel: кубы в группах, раскладка box-UV и покраска текстуры.
Использование: from bbmake import Model; m = Model('smith'); m.group(...); m.cube(...); m.save(path)"""
import json, uuid, base64, io, math, random
from PIL import Image

TEX = 256


def clamp(v): return max(0, min(255, int(v)))
def mul(c, f): return tuple(clamp(v * f) for v in c)
def mix(a, b, t): return tuple(clamp(a[i] + (b[i] - a[i]) * t) for i in range(3))
def h(x, y, s=0):
    n = (x * 374761393 + y * 668265263 + s * 2147483647) & 0xFFFFFFFF
    n = ((n ^ (n >> 13)) * 1274126177) & 0xFFFFFFFF
    return ((n ^ (n >> 16)) & 0xFFFF) / 65535.0


FACE_L = {'up': 1.12, 'down': 0.6, 'north': 1.0, 'south': 0.82, 'east': 0.9, 'west': 0.9}


class Cube:
    def __init__(self, name, group, a, b, paint, **kw):
        self.name, self.group, self.a, self.b, self.paint = name, group, a, b, paint
        self.kw = kw
        self.size = tuple(round(b[i] - a[i]) for i in range(3))


class Model:
    def __init__(self, name):
        self.name = name
        self.groups = {}
        self.order = []
        self.cubes = []

    def group(self, name, origin, rot=(0, 0, 0), parent=None):
        self.groups[name] = dict(name=name, origin=list(origin), rotation=list(rot), parent=parent)
        self.order.append(name)

    def cube(self, name, group, a, b, paint, **kw):
        self.cubes.append(Cube(name, group, a, b, paint, **kw))

    # ---- раскладка UV (полки)
    def pack(self):
        x = y = rowh = 0
        for c in sorted(self.cubes, key=lambda c: -(c.size[1] + c.size[2])):
            w, hh, d = c.size
            bw, bh = 2 * (w + d), d + hh
            if x + bw > TEX:
                x, y, rowh = 0, y + rowh, 0
            c.uv = (x, y)
            x += bw
            rowh = max(rowh, bh)
        assert y + rowh <= TEX, 'текстура переполнена: %d' % (y + rowh)
        self.used = y + rowh

    def rects(self, c):
        u, v = c.uv
        w, hh, d = c.size
        return {'up': (u + d, v, w, d), 'down': (u + d + w, v, w, d), 'east': (u, v + d, d, hh),
                'north': (u + d, v + d, w, hh), 'west': (u + d + w, v + d, d, hh), 'south': (u + 2 * d + w, v + d, w, hh)}

    def paint(self):
        self.pack()
        img = Image.new('RGBA', (TEX, TEX), (0, 0, 0, 0))
        px = img.load()
        for c in self.cubes:
            for face, (x0, y0, w, hh) in self.rects(c).items():
                for yy in range(hh):
                    for xx in range(w):
                        col = c.paint(face, xx, yy, w, hh)
                        if col is None:
                            continue
                        if len(col) == 3:
                            col = tuple(clamp(v * FACE_L[face]) for v in col) + (255,)
                        px[x0 + xx, y0 + yy] = col
        return img

    def save(self, path, png_path=None):
        img = self.paint()
        buf = io.BytesIO(); img.save(buf, 'PNG')
        if png_path:
            img.save(png_path)
        b64 = base64.b64encode(buf.getvalue()).decode()
        uu = {n: str(uuid.uuid5(uuid.NAMESPACE_DNS, self.name + n)) for n in list(self.groups) + [c.name for c in self.cubes]}
        elements = []
        for c in self.cubes:
            r = self.rects(c)
            faces = {f: {'uv': [x, y, x + w, y + hh], 'texture': 0} for f, (x, y, w, hh) in r.items()}
            elements.append({'name': c.name, 'box_uv': True, 'rescale': False, 'locked': False, 'light_emission': 0, 'render_order': 'default',
                             'allow_mirror_modeling': True, 'autouv': 0, 'color': 0, 'inflate': 0, 'rotation': [0, 0, 0], 'origin': list(c.a),
                             'uv_offset': list(c.uv), 'faces': faces, 'type': 'cube', 'uuid': uu[c.name], 'from': list(c.a), 'to': list(c.b)})
        def node(g):
            gi = self.groups[g]
            ch = [uu[c.name] for c in self.cubes if c.group == g]
            ch += [node(n) for n in self.order if self.groups[n]['parent'] == g]
            return {'name': g, 'origin': gi['origin'], 'rotation': gi['rotation'], 'color': 0, 'uuid': uu[g], 'export': True, 'isOpen': False,
                    'locked': False, 'visibility': True, 'autouv': 0, 'children': ch}
        outl = [node(n) for n in self.order if self.groups[n]['parent'] is None]
        loose = [uu[c.name] for c in self.cubes if c.group is None]
        d = {'meta': {'format_version': '4.10', 'model_format': 'free', 'box_uv': True}, 'name': self.name, 'model_identifier': self.name,
             'visible_box': [1, 1, 0], 'variable_placeholders': '', 'resolution': {'width': TEX, 'height': TEX}, 'elements': elements,
             'outliner': outl + loose,
             'textures': [{'path': '', 'name': self.name + '_texture.png', 'folder': '', 'namespace': '', 'id': '0', 'particle': False, 'render_mode': 'default',
                           'render_sides': 'auto', 'frame_time': 1, 'frame_order_type': 'loop', 'frame_order': '', 'frame_interpolate': False,
                           'visible': True, 'mode': 'bitmap', 'saved': True, 'uuid': str(uuid.uuid5(uuid.NAMESPACE_DNS, self.name + 'tex')),
                           'source': 'data:image/png;base64,' + b64}]}
        json.dump(d, open(path, 'w'))
        return self.used


# ---- материалы: возвращают функцию (face, x, y, w, h) -> цвет
def flat(base, dark=None, light=None, seed=0, speck=0.0, edge=0.78, seams=0):
    dark = dark or mul(base, 0.72)
    light = light or mul(base, 1.22)
    def f(face, x, y, w, hh):
        c = base
        if face != 'down' and y == hh - 1 and hh > 2: c = dark
        if face == 'up' and (x in (0, w - 1) or y in (0, hh - 1)): c = dark
        if x == 0 and face in ('north', 'south') and w > 3: c = mix(c, light, 0.5)
        if x == w - 1 and face in ('north', 'south') and w > 3: c = mix(c, dark, 0.5)
        if speck and h(x, y, seed + hash(face) % 7) < speck: c = dark if h(x, y, 5) < 0.5 else light
        if seams and x % seams == 0 and w > seams: c = mix(c, dark, 0.35)
        return c
    return f
