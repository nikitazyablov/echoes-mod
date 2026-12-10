"""Просмотр .bbmodel (Blockbench) без поворотов кубов: python3 bb_view.py model.bbmodel out.png [yaw ...]"""
import sys, json, base64, io, math
import numpy as np
from PIL import Image

def load(path):
    d = json.load(open(path))
    t = d['textures'][0]['source'].split(',', 1)[1]
    tex = np.array(Image.open(io.BytesIO(base64.b64decode(t))).convert('RGBA'))
    return d, tex

# грани: (имя, 4 угла в порядке для uv [u0v0,u1v0,u1v1,u0v1], нормаль)
def faces(e):
    (x0, y0, z0), (x1, y1, z1) = e['from'], e['to']
    inf = e.get('inflate', 0)
    x0 -= inf; y0 -= inf; z0 -= inf; x1 += inf; y1 += inf; z1 += inf
    return {
        'north': [(x1, y1, z0), (x0, y1, z0), (x0, y0, z0), (x1, y0, z0)],
        'south': [(x0, y1, z1), (x1, y1, z1), (x1, y0, z1), (x0, y0, z1)],
        'east':  [(x1, y1, z1), (x1, y1, z0), (x1, y0, z0), (x1, y0, z1)],
        'west':  [(x0, y1, z0), (x0, y1, z1), (x0, y0, z1), (x0, y0, z0)],
        'up':    [(x0, y1, z0), (x1, y1, z0), (x1, y1, z1), (x0, y1, z1)],
        'down':  [(x0, y0, z1), (x1, y0, z1), (x1, y0, z0), (x0, y0, z0)],
    }

NORM = {'north': (0, 0, -1), 'south': (0, 0, 1), 'east': (1, 0, 0), 'west': (-1, 0, 0), 'up': (0, 1, 0), 'down': (0, -1, 0)}

def rotm(r):
    x, y, z = [math.radians(v) for v in r]
    cx, sx, cy, sy, cz, sz = math.cos(x), math.sin(x), math.cos(y), math.sin(y), math.cos(z), math.sin(z)
    RX = np.array([[1, 0, 0], [0, cx, -sx], [0, sx, cx]]); RY = np.array([[cy, 0, sy], [0, 1, 0], [-sy, 0, cy]]); RZ = np.array([[cz, -sz, 0], [sz, cz, 0], [0, 0, 1]])
    return RZ @ RY @ RX

def chains(d):
    """uuid куба -> список групп от внутренней к внешней"""
    out = {}
    def walk(node, stack):
        if isinstance(node, str):
            out[node] = stack
        else:
            for c in node['children']:
                walk(c, [node] + stack)
    for n in d['outliner']:
        walk(n, [])
    return out

def render(d, tex, yaw=30, pitch=8, size=(430, 640), dist=62.0, focus=(0, 19, 0)):
    W, H = size
    img = np.zeros((H, W, 3), np.float32)
    for y in range(H):
        t = y / H
        img[y, :] = (np.array([34, 30, 52]) * (1 - t) + np.array([20, 18, 32]) * t)
    zb = np.full((H, W), 1e9, np.float32)
    th, ph = math.radians(yaw), math.radians(pitch)
    cy, sy, cp, sp = math.cos(th), math.sin(th), math.cos(ph), math.sin(ph)
    def cam(p):
        x, y, z = p[0] - focus[0], p[1] - focus[1], p[2] - focus[2]
        x, z = x * cy + z * sy, -x * sy + z * cy
        y, z = y * cp - z * sp, y * sp + z * cp
        return x, y, z + dist
    f = 1.5 * H / 0.9 * 0.5
    th_ = tex.shape[1]; tv_ = tex.shape[0]
    res = d['resolution']
    L1 = np.array([0.4, 0.8, -0.5]); L1 /= np.linalg.norm(L1)
    ch = chains(d)
    for e in d['elements']:
        for name, quad in faces(e).items():
            def xf(p, e=e):
                p = np.array(p, float)
                for g in ch.get(e['uuid'], []):
                    o = np.array(g['origin'], float)
                    p = o + rotm(g['rotation']) @ (p - o)
                return p
            quad = [xf(q) for q in quad]
            n0 = np.array(NORM[name], float)
            for g in ch.get(e['uuid'], [])[::1]:
                n0 = rotm(g['rotation']) @ n0
            fd = e['faces'].get(name)
            if not fd or fd.get('texture') is None: continue
            n = n0
            nx, nz = n[0] * cy + n[2] * sy, -n[0] * sy + n[2] * cy
            ny, nz2 = n[1] * cp - nz * sp, n[1] * sp + nz * cp
            if nz2 >= 0: continue
            lam = 0.55 + 0.45 * max(0, np.dot([nx, ny, nz2], [-0.35, 0.6, -0.7]))
            u0, v0, u1, v1 = fd['uv']
            u0 *= th_ / res['width']; u1 *= th_ / res['width']; v0 *= tv_ / res['height']; v1 *= tv_ / res['height']
            uvs = [(u0, v0), (u1, v0), (u1, v1), (u0, v1)]
            pts = []
            for (px, py, pz), uv in zip(quad, uvs):
                x, y, z = cam((px, py, pz))
                pts.append((W / 2 + f * x / z, H * 0.5 - f * y / z, 1.0 / z, uv[0] / z, uv[1] / z))
            for tri in ((0, 1, 2), (0, 2, 3)):
                a, b, c = [pts[i] for i in tri]
                xs = [a[0], b[0], c[0]]; ys = [a[1], b[1], c[1]]
                xa, xb = max(0, int(min(xs))), min(W - 1, int(max(xs)) + 1)
                ya, yb = max(0, int(min(ys))), min(H - 1, int(max(ys)) + 1)
                if xa > xb or ya > yb: continue
                gx, gy = np.meshgrid(np.arange(xa, xb + 1) + 0.5, np.arange(ya, yb + 1) + 0.5)
                den = (b[1] - c[1]) * (a[0] - c[0]) + (c[0] - b[0]) * (a[1] - c[1])
                if abs(den) < 1e-9: continue
                w0 = ((b[1] - c[1]) * (gx - c[0]) + (c[0] - b[0]) * (gy - c[1])) / den
                w1 = ((c[1] - a[1]) * (gx - c[0]) + (a[0] - c[0]) * (gy - c[1])) / den
                w2 = 1 - w0 - w1
                m = (w0 >= -1e-4) & (w1 >= -1e-4) & (w2 >= -1e-4)
                if not m.any(): continue
                iz = w0 * a[2] + w1 * b[2] + w2 * c[2]
                z = 1 / np.maximum(iz, 1e-9)
                u = (w0 * a[3] + w1 * b[3] + w2 * c[3]) * z
                v = (w0 * a[4] + w1 * b[4] + w2 * c[4]) * z
                ui = np.clip(u.astype(int), 0, th_ - 1); vi = np.clip(v.astype(int), 0, tv_ - 1)
                col = tex[vi, ui]
                sub = zb[ya:yb + 1, xa:xb + 1]
                ok = m & (z < sub - 1e-4) & (col[..., 3] > 128)
                sub[ok] = z[ok]
                reg = img[ya:yb + 1, xa:xb + 1]
                reg[ok] = col[..., :3][ok] * lam
    return Image.fromarray(np.clip(img, 0, 255).astype(np.uint8))

if __name__ == '__main__':
    d, tex = load(sys.argv[1])
    yaws = [float(a) for a in sys.argv[3:]] or [-30, 30, 150, 210]
    tiles = [render(d, tex, y) for y in yaws]
    out = Image.new('RGB', (430 * len(tiles), 640))
    for i, t in enumerate(tiles): out.paste(t, (430 * i, 0))
    out.save(sys.argv[2])
