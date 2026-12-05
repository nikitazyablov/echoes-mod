"""Прокачанный Архитектор: пока только концепт-рендер, мод не меняет.
Берёт скелет из gen_architect.py (имена костей те же, чтобы анимации остались) и достраивает его.
    python3 tools/gen_architect_v2.py preview.png"""
import math, random, sys
import numpy as np
from PIL import Image, ImageFilter

base = open('tools/gen_architect.py').read()
exec(base[:base.index('# ---------- текстуры ----------')])      # PARTS, part(), c(), mir(), hanging()
random.seed(21)
TW = TH = 1024
P = {p[0]: i for i, p in enumerate(PARTS)}

def add(name, *cubes):
    PARTS[P[name]][4].extend(cubes)

def new(name, parent, pivot, rot, cubes):
    part(name, parent, pivot, rot, cubes); P[name] = len(PARTS) - 1

def battlement(x0, x1, y, z0, z1, mat='stone', size=4, h=4):
    """зубцы крепостной стены по краю площадки"""
    out = []
    for x in range(x0, x1 - size + 1, size * 2):
        out += [c(mat, x, y - h, z0, size, h, 3), c(mat, x, y - h + random.choice((0, 1, 2)), z1 - 3, size, h, 3)]
    return out

def move(name, piv=None, rot=None):
    n, par, p0, r0, cs = PARTS[P[name]]
    PARTS[P[name]] = (n, par, tuple(a+b for a,b in zip(p0, piv or (0,0,0))), tuple(a+b for a,b in zip(r0, rot or (0,0,0))), cs)

# боевая стойка: плечи шире, молот отведён в сторону и поднят, ноги расставлены
for s, n in ((1, 'left'), (-1, 'right')):
    move(f'{n}_pauldron', (6*s, -1, 0)); move(f'{n}_leg', (4*s, 0, 0), (0, -0.14*s, -0.03*s))
    add('torso', mir(s, 'iron', 24, -24, -6, 11, 8, 12), mir(s, 'magma', 26, -17, -6.5, 7, 2, 13))
move('right_arm', rot=(-0.35, 0, 0.55)); move('right_forearm', rot=(-0.55, 0, -0.1)); move('hammer', rot=(0.45, 0, -0.25))
move('left_arm', rot=(-0.15, 0, -0.38)); move('left_forearm', rot=(-0.25, 0, 0.12)); move('arm_chain_0', rot=(0.5, 0, 0.3))
move('head', (0, -3, -2))
add('torso', c('basalt', -7, -44, -12, 14, 6, 12))

# ---------- плечи: обломки крепостных башен ----------
for s, n in ((1, 'left'), (-1, 'right')):
    pa = f'{n}_pauldron'
    add(pa, *battlement(-9, 10, -11, -11, 11),
        c('brick', -7, -20, -7, 14, 9, 14), *battlement(-8, 9, -20, -8, 8, 'brick', 3, 3),
        c('iron', -8, -13, -8, 16, 2, 16),
        c('magma', -4, -18, -7.5, 2, 5, 1), c('magma', 2, -18, -7.5, 2, 5, 1),          # бойницы
        c('iron', -5, -10, -11.5, 10, 12, 2), c('gold', -3, -8, -12.5, 6, 6, 1), c('magma', -1, -6, -13, 2, 2, 1))
    for k, (x, y, z, w, h, rz) in enumerate(((10, -2, 3, 5, 9, 0.9), (7, -17, 2, 4, 10, 0.4))):
        new(f'{n}_spike{k}', pa, (x * s, y, z), (0, 0, rz * s),
            [c('basalt', -w / 2, -h, -w / 2, w, h, w), c('iron', -w / 2 - 0.5, -h * 0.5, -w / 2 - 0.5, w + 1, 2, w + 1),
             c('horntip', -1, -h - 4, -1, 2, 4, 2)])

# ---------- спина: разрушенная стена с аркой ----------
add('torso', c('brick', -18, -46, 5, 7, 15, 7), c('brick', 11, -41, 5, 7, 10, 7), c('brick', -11, -41, 6, 22, 5, 5),
    *battlement(-18, -10, -46, 5, 12, 'brick', 3, 4), *battlement(11, 19, -41, 5, 12, 'brick', 3, 3),
    c('magma', -15.5, -42, 4.5, 2, 6, 1), c('magma', 13.5, -38, 4.5, 2, 4, 1),
    c('brick', -15, -30, 10, 30, 22, 4), c('iron', -16, -24, 13, 32, 3, 2), c('iron', -16, -13, 13, 32, 3, 2),
    c('ember', -6, -28, 14, 12, 15, 1), c('iron', -7, -30, 13, 14, 2, 3), c('iron', -2, -28, 14, 1, 15, 2), c('iron', 2, -28, 14, 1, 15, 2))
# ---------- горнило: арка, клыки решётки, потёки лавы ----------
add('torso', c('iron', -13, -28, -15, 26, 3, 3), c('gold', -9, -30, -15.5, 18, 2, 3), c('gold', -3, -32, -16, 6, 3, 3), c('magma', -1, -31.5, -16.5, 2, 2, 1),
    c('gold', -13, -24, -15, 2, 20, 2), c('gold', 11, -24, -15, 2, 20, 2))
for x in (-8, -4, 2, 6):
    add('torso', c('horntip', x, -22, -15, 2, 4, 2), c('horntip', x + 0.5, -18, -15, 1, 2, 1), c('horntip', x, -11, -15, 2, 4, 2), c('horntip', x + 0.5, -13, -15, 1, 2, 1))
add('torso', c('magma', -8, -4, -14.5, 2, 7, 1), c('magma', -7.5, 3, -14.5, 1, 3, 1), c('magma', 4, -4, -14.5, 3, 4, 1), c('magma', 5, 0, -14.5, 1, 5, 1))
for s in (1, -1):                                           # ребра-скобы по бокам печи
    for k, y in enumerate((-24, -17, -10)):
        add('torso', mir(s, 'iron', 14, y, -14, 5, 3, 4), mir(s, 'bronze', 18, y - 0.5, -14.5, 2, 4, 16))
# ---------- шестерня на поясе ----------
for k in range(4):
    new(f'gear{k}', 'hips', (0, -1, -12), (0, 0, k * math.pi / 8 * 1.0 + 0.0),
        [c('iron', -9, -2, -0.8 - k * 0.15, 18, 4, 2), c('iron', -2, -9, -0.8 - k * 0.15, 4, 18, 2)])
add('hips', c('gold', -5, -6, -14, 10, 10, 2), c('iron', -3, -4, -15, 6, 6, 1), c('magma', -2, -3, -15.6, 4, 4, 1))

# ---------- голова: маска литейщика, корона, решётка на пасти ----------
add('head', c('iron', -9, -5, -15, 18, 3, 3), c('basalt', -8, -1, -14, 16, 6, 7), c('gold', -9, 4, -15, 18, 2, 3),
    c('magma', -6, 0, -14.5, 12, 3, 1))
for x in (-6, -3, 0, 3, 5):
    add('head', c('iron', x, -1.5, -15.5, 1, 6, 1))
for s, n in ((1, 'l'), (-1, 'r')):
    new(f'brow_{n}', 'head', (2 * s, -13, -14), (0, 0, -0.33 * s), [mir(s, 'gold', -1, -2, -1, 13, 3, 3), mir(s, 'iron', 10, -3, -1.5, 3, 5, 4)])
    new(f'cheek_{n}', 'head', (10 * s, -3, -9), (0, 0.15 * s, -0.12 * s), [mir(s, 'iron', -1, -5, -4, 3, 14, 9), mir(s, 'gold', -0.5, 7, -4.5, 3, 2, 10), mir(s, 'horntip', 0, 9, -3, 2, 5, 3)])
    new(f'horn_{n}4', f'horn_{n}3', (12 * s, 0, 0), (0, -0.0, -0.55 * s), [mir(s, 'horntip', -2, -1.5, -1.5, 8, 3, 3), mir(s, 'magma', 5, -1, -1, 3, 2, 2)])
    new(f'horn_b{n}', f'horn_{n}', (9 * s, 2, 0), (0, 0, 0.75 * s), [mir(s, 'iron', -2, -2, -2, 9, 4, 4), mir(s, 'horntip', 6, -1.5, -1.5, 6, 3, 3)])
new('crest', 'head', (0, -24, -6), (-0.28, 0, 0), [c('iron', -2, -8, -3, 4, 10, 9), c('gold', -2.5, -9, -4, 5, 2, 11), c('gold', -1, -15, -2, 2, 7, 2), c('magma', -1, -6, -3.5, 2, 5, 1)])
# парящие обломки короны: он «строит себя» из руин
for k, (x, y, z, w, rz, ry) in enumerate(((-25, -62, 0, 7, 0.5, 0.6), (25, -66, 2, 6, -0.7, 0.2), (-13, -72, 6, 4, 0.9, 1.0), (12, -76, 4, 5, 0.3, -0.7), (0, -69, 14, 6, -0.4, 0.4))):
    new(f'rubble{k}', 'torso', (x, y, z), (0.35, ry, rz), [c('brick', -w / 2, -w / 2, -w / 2, w, w, w), c('magma', -w / 2 + 1, w / 2 - 0.5, -w / 2 + 1, max(1, w - 2), 1, max(1, w - 2))])

# ---------- молот: больше, с наковальным рогом, шипами и рунами ----------
add('hammer', c('iron', -13, 3, -13, 26, 2, 26), c('iron', -13, 18, -13, 26, 2, 26),
    c('stone', -13, 6, -17, 26, 11, 2), c('gold', -7, 7, -18, 14, 9, 1), c('magma', -5, 9, -18.6, 10, 5, 1), c('iron', -1, 7, -19, 2, 9, 1),
    c('iron', -7, 5, 20, 14, 10, 8), c('iron', -5, 7, 28, 10, 7, 6), c('horntip', -3, 9, 34, 6, 4, 5))
for s in (1, -1):
    for z in (-9, 3):
        add('hammer', mir(s, 'iron', 10, 8, z, 4, 7, 6), mir(s, 'horntip', 14, 9.5, z + 1.5, 4, 4, 3))
    add('hammer', mir(s, 'magma', 12.6, 5, -3, 1, 12, 6))
# ---------- клешня: пасть из крюков ----------
for k in range(3):
    add(f'claw{k}', c('gold', -3, 2, -3, 6, 2, 6), c('horntip', -1, 3, -4, 2, 5, 2))
    add(f'claw{k}b', c('horntip', -0.5, 8, -0.5, 1, 4, 1))
add('left_forearm', *battlement(-7, 8, 10, -7, 7, 'iron', 3, 3), c('gold', -7.5, 14, -7.5, 15, 1, 15))
add('right_forearm', *battlement(-8, 9, -2, -8, 8, 'brick', 3, 4), c('magma', -6.5, 3, -2, 1, 6, 3))
# ---------- ноги: наколенники с гербом и тяжёлые когти ----------
for s, n in ((1, 'left'), (-1, 'right')):
    leg = f'{n}_leg'
    add(leg, c('iron', -6, 9, -15, 12, 11, 4), c('gold', -7, 8, -15.5, 14, 2, 5), c('gold', -4, 12, -16, 8, 6, 1), c('magma', -2, 13, -16.6, 4, 4, 1),
        c('horntip', -2, 3, -14, 4, 6, 3), c('brick', -10, 17, -8, 3, 9, 15) if s < 0 else c('brick', 7, 17, -8, 3, 9, 15),
        c('iron', -2, 26, -16, 4, 4, 6), c('horntip', -1.5, 27, -20, 3, 3, 4))

# ---------- текстуры ----------
RAMP = {
    'stone':  [(20,17,23),(36,31,39),(52,45,53),(80,68,72)],
    'brick':  [(30,24,30),(52,42,48),(70,57,60),(100,80,76)],
    'basalt': [(30,30,39),(50,49,60),(72,69,82),(104,97,108)],
    'iron':   [(32,24,28),(60,45,46),(94,72,66),(146,116,100)],
    'bronze': [(52,30,20),(92,56,30),(138,88,40),(200,142,66)],
    'gold':   [(88,48,22),(142,86,32),(192,128,48),(240,190,100)],
    'chain':  [(34,30,36),(62,56,64),(94,86,92),(138,126,124)],
    'horntip':[(24,18,22),(48,36,38),(86,64,58),(150,118,96)],
    'magma':  [(158,40,8),(232,88,12),(255,156,32),(255,236,140)],
    'ember':  [(120,22,8),(210,60,8),(255,130,22),(255,232,130)],
}
GLOWING = {'magma','ember'}
tex = Image.new('RGBA', (TW, TH)); glow = Image.new('RGBA', (TW, TH))
def paint(mat, x, y, w, h, side):
    r = random.random()
    edge = x == 0 or y == 0 or x == w-1 or y == h-1
    if mat in ('stone','brick'):
        bh, bw = (6, 10) if mat == 'stone' else (4, 7)
        by = y // bh; bx = x + (bw//2 if by % 2 else 0)
        i = 1
        if y % bh == bh-1 or bx % bw == bw-1: i = 0
        elif y % bh == 0 or bx % bw == 0: i = 2
        elif r < 0.09: i = 2
        elif r < 0.15: i = 0
        if y == 0: i = 3 if r < 0.45 else 2
    elif mat == 'basalt':
        i = (1,2,1,0,1,1,2,0)[x % 8]
        if r < 0.07: i += 1
        elif r < 0.13: i -= 1
        if y == 0: i = 3 if r < 0.3 else 2
        if y == h-1: i = 0
    elif mat in ('iron','bronze','gold'):
        i = 1
        if x == 0 or y == 0: i = 2
        if y == 0 and x < w-1 and w > 3: i = 3
        if x == w-1 or y == h-1: i = 0
        if w > 5 and h > 5 and (x in (2, w-3) and 2 <= y <= h-3 or y in (2, h-3) and 2 <= x <= w-3): i = 0   # гравировка
        elif not edge and w > 3 and h >= 3 and x % 5 == 2 and y == h//2: i = 3
        elif not edge and r < 0.07: i = 0
        elif not edge and r < 0.13: i = 2
        if mat == 'gold' and not edge and (x + y) % 7 == 0: i += 1
    elif mat == 'chain': i = 3 if (x == 0 and y < 2) else 2 if x == 0 or y == 0 else 1
    elif mat == 'horntip': i = 3 if (x == 0 and y % 3 == 0) else 2 if x == 0 else 1 if y % 3 else 0
    elif mat == 'ember':
        dx = abs(x-(w-1)/2)/(w/2); t = y/max(1, h-1)
        v = t*1.9 - dx*0.9 + 0.55*math.sin(x*1.3 + math.sin(y*0.9)*2) + (r-0.5)*0.5
        i = 0 if v < 0.1 else 1 if v < 0.8 else 2 if v < 1.5 else 3
    else:
        v = math.sin(x*0.9 + y*0.45) + math.sin(y*1.1 - x*0.3) + (r-0.5)
        i = 3 if v > 1.1 else 2 if v > 0 else 1
        if edge and w > 2 and h > 1: i -= 1
    col = RAMP[mat][max(0, min(3, int(i)))]
    if mat not in GLOWING and side and h > 6:            # объём: книзу грань темнее
        k = 1.1 - 0.3 * y / (h-1)
        col = tuple(min(255, int(v*k)) for v in col)
    return col, mat in GLOWING

def cracks(w, h):
    pts = set()
    if w < 8 or h < 8 or random.random() > 0.5: return pts
    x, y = random.randint(2, w-3), random.choice((0, h-1)); dy = 1 if y == 0 else -1
    for _ in range(random.randint(h//2, h)):
        pts.add((x, y))
        if random.random() < 0.55: x = max(1, min(w-2, x + random.choice((-1,1)))); pts.add((x, y))
        y += dy
        if not 0 <= y < h: break
    return pts

def size(cu): return tuple(max(0, int(math.ceil(v))) for v in cu[4:7])
cubes = [(pi, ci, cu) for pi, p in enumerate(PARTS) for ci, cu in enumerate(p[4])]
UV = {}; sx = sy = row = 0
for pi, ci, cu in sorted(cubes, key=lambda e: -(size(e[2])[1] + size(e[2])[2])):
    w, h, d = size(cu); fw, fh = 2*(w+d), d+h
    if sx + fw > TW: sx, sy, row = 0, sy+row+1, 0
    assert sy + fh <= TH, 'текстура переполнена'
    UV[pi, ci] = (sx, sy); sx += fw+1; row = max(row, fh)
def faces_uv(u, v, w, h, d):
    return {'up':(u+d,v,w,d), 'down':(u+d+w,v,w,d), 'west':(u,v+d,d,h), 'north':(u+d,v+d,w,h), 'east':(u+d+w,v+d,d,h), 'south':(u+2*d+w,v+d,w,h)}
for pi, ci, cu in cubes:
    mat = cu[0]; w, h, d = size(cu); u, v = UV[pi, ci]
    for name, (fx, fy, fw, fh) in faces_uv(u, v, w, h, d).items():
        side = name not in ('up','down')
        crack = cracks(fw, fh) if mat in ('stone','brick','basalt') and side else set()
        near = {(a+i, b+j) for a, b in crack for i in (-1,0,1) for j in (-1,0,1)} - crack
        for x in range(fw):
            for y in range(fh):
                col, gl = paint(mat, x, y, fw, fh, side)
                if (x, y) in crack: col, gl = RAMP['magma'][2 if y % 3 else 1], True
                elif (x, y) in near: col = (min(255, col[0]+46), col[1]+10, col[2])     # отсвет на камне
                tex.putpixel((fx+x, fy+y), col + (255,))
                if gl: glow.putpixel((fx+x, fy+y), col + (255,))
print('boxes', len(cubes), '| texture rows', sy+row, 'of', TH)

# ---------- рендер с буфером глубины ----------
def rot_matrix(a, b, g):
    ca,sa,cb,sb,cg,sg = math.cos(a),math.sin(a),math.cos(b),math.sin(b),math.cos(g),math.sin(g)
    return np.array([[cg*cb, cg*sb*sa-sg*ca, cg*sb*ca+sg*sa],[sg*cb, sg*sb*sa+cg*ca, sg*sb*ca-cg*sa],[-sb, cb*sa, cb*ca]])
WORLD = {'root': (np.eye(3), np.zeros(3))}
def world(n):
    if n not in WORLD:
        p = PARTS[P[n]]; R, t = world(p[1])
        WORLD[n] = (R @ rot_matrix(*p[3]), R @ np.array(p[2], float) + t)
    return WORLD[n]
TEX = np.array(tex); GLOW = np.array(glow)
faces = []
for pi, ci, cu in cubes:
    R, t = world(PARTS[pi][0])
    _, x, y, z = cu[:4]; w, h, d = size(cu); u, v = UV[pi, ci]
    g = ci % 7 * 0.015
    x, y, z = x-g, y-g, z-g; W_, H_, D_ = w+2*g, h+2*g, d+2*g
    F = {'north':((x,y,z),(W_,0,0),(0,H_,0),(0,0,-1)), 'south':((x+W_,y,z+D_),(-W_,0,0),(0,H_,0),(0,0,1)), 'west':((x,y,z+D_),(0,0,-D_),(0,H_,0),(-1,0,0)),
         'east':((x+W_,y,z),(0,0,D_),(0,H_,0),(1,0,0)), 'up':((x,y,z+D_),(W_,0,0),(0,0,-D_),(0,-1,0)), 'down':((x,y+H_,z),(W_,0,0),(0,0,D_),(0,1,0))}
    for name, rect in faces_uv(u, v, w, h, d).items():
        o, du, dv, nrm = F[name]
        faces.append((R @ o + t, R @ du, R @ dv, R @ nrm, rect))

def render(yaw, elev, W, H, k, center_y):
    S = 2; W2, H2 = W*S, H*S
    cy, sy_, ce, se = math.cos(yaw), math.sin(yaw), math.cos(elev), math.sin(elev)
    V = np.array([[1,0,0],[0,ce,-se],[0,se,ce]]) @ np.array([[cy,0,sy_],[0,1,0],[-sy_,0,cy]])
    M = np.diag([-1,-1,1]) @ np.eye(3)
    color = np.zeros((H2, W2, 3), np.float32); depth = np.full((H2, W2), 1e9); lit = np.zeros((H2, W2, 3), np.float32)
    yy = np.linspace(0, 1, H2)[:, None]
    color[:] = (np.array([22,14,20]) * (1-yy) + np.array([70,28,18]) * yy)[:, None, :]
    def view(p, point=True):
        if point: p = p - np.array([0, center_y, 0])
        q = np.array([-p[0], -p[1], p[2]])                      # y вверх, x как в игре
        return np.array([cy*q[0] - sy_*q[2], q[1], sy_*q[0] + cy*q[2]])
    def tilt(q):                                               # камера смотрит со стороны -z, чуть сверху
        return np.array([q[0], ce*q[1] + se*q[2], ce*q[2] - se*q[1]])
    for o, du, dv, nrm, (fx, fy, fw, fh) in faces:
        n = tilt(view(nrm, False))
        if n[2] >= 0: continue
        O = tilt(view(o)); A = tilt(view(du, False)); B = tilt(view(dv, False))
        o2 = np.array([W2/2 + O[0]*k*S, H2/2 - O[1]*k*S])
        m = np.array([[A[0]*k*S, B[0]*k*S], [-A[1]*k*S, -B[1]*k*S]])
        if abs(np.linalg.det(m)) < 1e-6: continue
        corners = np.array([o2, o2+m[:,0], o2+m[:,1], o2+m[:,0]+m[:,1]])
        x0, y0 = np.maximum(np.floor(corners.min(0)).astype(int), 0)
        x1, y1 = np.minimum(np.ceil(corners.max(0)).astype(int), (W2-1, H2-1))
        if x1 < x0 or y1 < y0: continue
        gx, gy = np.meshgrid(np.arange(x0, x1+1)+0.5, np.arange(y0, y1+1)+0.5)
        inv = np.linalg.inv(m)
        a = inv[0,0]*(gx-o2[0]) + inv[0,1]*(gy-o2[1]); b = inv[1,0]*(gx-o2[0]) + inv[1,1]*(gy-o2[1])
        z = O[2] + a*A[2] + b*B[2]
        sub = depth[y0:y1+1, x0:x1+1]
        mask = (a >= 0) & (a <= 1) & (b >= 0) & (b <= 1) & (z < sub)
        if not mask.any(): continue
        tx = fx + np.minimum((a[mask]*fw).astype(int), fw-1); ty = fy + np.minimum((b[mask]*fh).astype(int), fh-1)
        texel = TEX[ty, tx, :3].astype(np.float32); isglow = GLOW[ty, tx, 3] > 0
        # свет: сверху-слева, плюс тёплая подсветка снизу, как от лавы
        top = max(0, n @ np.array([0.35, 0.72, -0.6])); under = max(0, -nrm[1]*0 + (-n[1]))
        light = np.array([0.55, 0.53, 0.58]) + top*np.array([0.62, 0.58, 0.55]) + under*np.array([0.35, 0.12, 0.0])
        shaded = np.where(isglow[:, None], texel, np.clip(texel*light, 0, 255))
        sub[mask] = z[mask]
        color[y0:y1+1, x0:x1+1][mask] = shaded
        lit[y0:y1+1, x0:x1+1][mask] = np.where(isglow[:, None], texel, 0)
    img = Image.fromarray(color.astype(np.uint8)).resize((W, H), Image.LANCZOS)
    halo = np.array(Image.fromarray(lit.astype(np.uint8)).resize((W, H), Image.BILINEAR).filter(ImageFilter.GaussianBlur(7)), np.float32)
    return Image.fromarray(np.clip(np.array(img, np.float32) + halo*0.4, 0, 255).astype(np.uint8))

low = min((o + a*du + b*dv)[1] for o, du, dv, _, _ in faces for a in (0,1) for b in (0,1))
mid = (low + 24) / 2
if len(sys.argv) > 1:
    H = 1300; k = H*0.92/(24-low)
    sheet = Image.new('RGB', (2200, H))
    sheet.paste(render(math.radians(24), -0.04, 1400, H, min(k, 1400/118), mid), (0, 0))
    sheet.paste(render(0, 0.05, 800, 650, k*0.46, mid), (1400, 0))
    sheet.paste(render(math.radians(145), 0.28, 800, 650, k*0.46, mid), (1400, 650))
    sheet.save(sys.argv[1])
