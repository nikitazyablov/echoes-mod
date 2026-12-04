"""Арена в Энде. Запуск из корня: python3 tools/gen_arena.py [preview.png]
Пишет src/main/resources/data/echoes/arena/echo_arena.bin, его читает EchoArenaPiece.
Начало координат: пьедестал (первый блок воздуха над полом); +z это юг, там ворота."""
import gzip, math, os, random, struct, sys

B = {}                      # (x,y,z) -> blockstate
rng = random.Random(7)

MIRROR = False             # череп на воротах развёрнут мордой наружу

def put(x, y, z, s):
    if MIRROR: z = 48 - z
    B[(round(x), round(y), round(z))] = s if ':' in s else 'minecraft:' + s
def get(x, y, z):
    return B.get((x, y, z))
def solid(x, y, z):
    s = get(x, y, z)
    return s is not None and s != 'minecraft:air'
def pick(*pairs):
    total = sum(w for _, w in pairs); r = rng.random() * total
    for s, w in pairs:
        r -= w
        if r <= 0: return s
    return pairs[-1][0]

# расчищаем место
for x in range(-28, 29):
    for z in range(-28, 29):
        if math.hypot(x, z) <= 28.3:
            for y in range(0, 23): put(x, y, z, 'air')

# ---- остров: пол и рваное дно ----
def floor_block(x, z, r, a):
    deg = math.degrees(a) % 360
    spoke = min(deg % 45, 45 - deg % 45) * math.pi / 180 * r < 0.6
    if r < 1.6: return 'chiseled_polished_blackstone'
    if r < 5.2:
        if r < 2.4 + 2.9 * abs(math.cos(2 * a * 2)) ** 5: return 'crying_obsidian' if r > 2.2 else 'amethyst_block'
        return 'polished_blackstone_bricks'
    if r < 6.4: return 'pearlescent_froglight' if spoke else 'purpur_block'
    if r < 13.4:
        if spoke: return 'purpur_pillar[axis=y]'
        if 9.5 <= r < 10.4: return 'polished_blackstone'
        return pick(('deepslate_tiles', 8), ('cracked_deepslate_tiles', 2), ('polished_deepslate', 1))
    if r < 14.7: return 'amethyst_block' if int(deg / 7.5) % 3 == 0 else 'crying_obsidian'
    if r < 20:
        # восемь малых печатей
        k = round((deg - 22.5) / 45)
        c = math.radians(22.5 + 45 * k)
        d = math.hypot(x - 17.2 * math.cos(c), z - 17.2 * math.sin(c))
        if d < 0.8: return 'pearlescent_froglight'
        if 1.7 <= d < 2.7: return 'amethyst_block'
        if d < 1.7: return 'obsidian'
        if spoke: return 'polished_blackstone_bricks'
        return pick(('end_stone_bricks', 8), ('end_stone', 1), ('purpur_block', 0.4))
    if r < 21.2: return 'purpur_block'
    return pick(('polished_blackstone_bricks', 5), ('cracked_polished_blackstone_bricks', 2), ('blackstone', 2))

def rock(depth_ratio):
    if depth_ratio < 0.35: return pick(('end_stone', 5), ('blackstone', 3), ('end_stone_bricks', 0.5))
    return pick(('blackstone', 5), ('deepslate', 3), ('obsidian', 1.2), ('crying_obsidian', 0.35), ('smooth_basalt', 1))

lumps = {(i, j): rng.random() for i in range(-8, 9) for j in range(-8, 9)}
def lump(x, z):
    fx, fz = x / 5, z / 5
    i, j = math.floor(fx), math.floor(fz); u, v = fx - i, fz - j
    g = lambda a, b: lumps.get((a, b), 0.5)
    return (g(i, j) * (1-u) + g(i+1, j) * u) * (1-v) + (g(i, j+1) * (1-u) + g(i+1, j+1) * u) * v

for x in range(-29, 30):
    for z in range(-29, 30):
        r, a = math.hypot(x, z), math.atan2(z, x)
        edge = 26.2 + lump(x * 2, z * 2) * 2.6
        if r > edge: continue
        put(x, -1, z, floor_block(x, z, r, a) if r <= 23.3 else pick(('obsidian', 3), ('blackstone', 4), ('end_stone', 3)))
        put(x, -2, z, 'polished_blackstone_bricks' if r > 13 else pick(('blackstone', 5), ('crying_obsidian', 1)))
        depth = int(21 * max(0, 1 - (r / 28) ** 1.7) * (0.55 + 0.75 * lump(x, z))) + 1
        if rng.random() < 0.025: depth += rng.randint(3, 8)          # сосульки
        for k in range(depth):
            y = -3 - k
            if y < -33: break
            if y == -3 and r < 13.5:                                    # дно кратера после отрыва
                put(x, y, z, pick(('blackstone', 6), ('crying_obsidian', 1.5), ('amethyst_block', 0.8), ('obsidian', 1)))
            else:
                put(x, y, z, rock(k / max(1, depth)))
        if depth > 4 and rng.random() < 0.035:
            put(x, -3 - depth, z, 'amethyst_cluster[facing=down]')

# цепи с фонарями под краем
for i in range(16):
    a = math.tau * (i + 0.5) / 16
    x, z = round(24.5 * math.cos(a)), round(24.5 * math.sin(a))
    y = -3
    while solid(x, y, z): y -= 1
    n = rng.randint(2, 6)
    for k in range(n): put(x, y - k, z, 'chain[axis=y]')
    put(x, y - n, z, 'soul_lantern[hanging=true]')

# ---- бортик ----
for x in range(-24, 25):
    for z in range(-24, 25):
        r = math.hypot(x, z)
        if z > 0 and abs(x) <= 4: continue                              # проход к воротам
        if 21.2 <= r < 22.2: put(x, 0, z, 'polished_blackstone_brick_slab[type=bottom]')
        elif 22.2 <= r < 23.4:
            put(x, 0, z, pick(('polished_blackstone_bricks', 4), ('cracked_polished_blackstone_bricks', 1)))
            deg = math.degrees(math.atan2(z, x)) % 360
            if int(deg / 5) % 6 == 0:
                put(x, 1, z, 'purpur_pillar[axis=y]'); put(x, 2, z, 'end_rod[facing=up]')
            elif rng.random() < 0.12:
                put(x, 1, z, 'amethyst_cluster[facing=up]')

# кристаллы на внешнем уступе
for _ in range(34):
    a = rng.uniform(0, math.tau); r = rng.uniform(24, 26)
    x, z = round(r * math.cos(a)), round(r * math.sin(a))
    if not solid(x, -1, z) or (z > 0 and abs(x) < 8): continue
    h = rng.randint(1, 3)
    for k in range(h): put(x, k, z, 'amethyst_block')
    put(x, h, z, 'amethyst_cluster[facing=up]')

# ---- три шпиля: север, восток, запад ----
def spire(cx, cz):
    def layer(y, half, cut=False):
        for dx in range(-half, half + 1):
            for dz in range(-half, half + 1):
                corner = abs(dx) == half and abs(dz) == half
                if cut and corner: continue
                s = 'purpur_pillar[axis=y]' if corner else pick(('obsidian', 6), ('blackstone', 1))
                if y in (6, 12) : s = 'crying_obsidian'
                put(cx + dx, y, cz + dz, s)
    for y in range(-3, 2): layer(y, 3, True)
    for y in range(2, 10): layer(y, 2)
    for y in range(10, 17): layer(y, 1)
    for y in range(17, 20): put(cx, y, cz, 'obsidian')
    put(cx, 20, cz, 'pearlescent_froglight'); put(cx, 21, cz, 'end_rod[facing=up]')
    for dx, dz in ((1,0),(-1,0),(0,1),(0,-1)):
        put(cx + dx, 20, cz + dz, 'end_rod[facing=%s]' % {(1,0):'east',(-1,0):'west',(0,1):'south',(0,-1):'north'}[(dx,dz)])
        put(cx + dx * 2, 10, cz + dz * 2, 'amethyst_cluster[facing=up]')
        # консоли с фонарями на цепях
        for k in (2, 3): put(cx + dx * k, 16, cz + dz * k, 'polished_blackstone_brick_slab[type=top]')
        for y in (15, 14, 13): put(cx + dx * 3, y, cz + dz * 3, 'chain[axis=y]')
        put(cx + dx * 3, 12, cz + dz * 3, 'soul_lantern[hanging=true]')
spire(0, -25); spire(25, 0); spire(-25, 0)

# ---- рёбра древнего дракона по диагоналям ----
def ball(x, y, z, rad, s):
    n = int(rad) + 1
    for dx in range(-n, n + 1):
        for dy in range(-n, n + 1):
            for dz in range(-n, n + 1):
                px, py, pz = round(x) + dx, round(y) + dy, round(z) + dz
                if math.dist((px, py, pz), (x, y, z)) <= rad: put(px, py, pz, s)
def rib(angle, scale):
    a = math.radians(angle)
    tip = None
    for i in range(121):
        t = i / 120
        r = 24 + (3.6 * math.sin(math.pi * t) - 9.5 * t * t) * scale
        y = -1 + 19.5 * scale * math.sin(t * math.pi / 2 * 1.08)
        p = (r * math.cos(a), y, r * math.sin(a))
        ball(*p, 0.55 + 1.35 * scale * (1 - t) ** 1.2, 'bone_block[axis=y]')
        tip = p
    x, y, z = map(round, tip)
    if scale > 0.8:
        for k in range(1, 4): put(x, y - k, z, 'chain[axis=y]')
        put(x, y - 4, z, 'soul_lantern[hanging=true]')
    ball(24 * math.cos(a), 0, 24 * math.sin(a), 2.3 * scale, 'polished_blackstone_bricks')
    put(24 * math.cos(a), 3 * scale, 24 * math.sin(a), 'crying_obsidian')
for base in (45, 135, 225, 315):
    rib(base - 7, 1.0)
    rib(base + 8, 0.68)

# ---- южные ворота с черепом дракона ----
for s in (-1, 1):
    for y in range(-3, 12):
        for dx in range(-1, 2):
            for z in range(23, 26):
                corner = abs(dx) == 1 and z in (23, 25)
                st = 'purpur_pillar[axis=y]' if corner else 'polished_blackstone_bricks'
                if y in (4, 9): st = 'chiseled_polished_blackstone'
                put(6 * s + dx, y, z, st)
    for k, y in enumerate((8, 7, 6, 5)):
        put(6 * s, y, 22, 'chain[axis=y]')
    put(6 * s, 9, 22, 'polished_blackstone_brick_slab[type=top]'); put(6 * s, 4, 22, 'soul_lantern[hanging=true]')
def box(x0, x1, y0, y1, z0, z1, s):
    for x in range(x0, x1 + 1):
        for y in range(y0, y1 + 1):
            for z in range(z0, z1 + 1): put(x, y, z, s)
bone = 'bone_block[axis=y]'
box(-6, 6, 10, 11, 23, 25, 'polished_blackstone_bricks')
MIRROR = True
box(-5, 5, 12, 16, 22, 26, bone)                     # череп
box(-4, 4, 17, 17, 23, 26, bone)
box(-2, 2, 18, 18, 24, 26, bone)
box(-3, 3, 11, 13, 19, 22, bone)                     # морда
box(-2, 2, 14, 14, 20, 22, bone)
for x in (-3, -1, 1, 3):
    put(x, 10, 19, 'end_rod[facing=down]')           # клыки
for s in (-1, 1):
    put(s * 3, 10, 21, 'end_rod[facing=down]')
    box(min(s*2, s*4), max(s*2, s*4), 14, 16, 22, 22, 'obsidian')   # глазницы
    box(min(s*2, s*3), max(s*2, s*3), 15, 15, 22, 22, 'pearlescent_froglight')
    box(min(s*2, s*5), max(s*2, s*5), 17, 17, 21, 22, bone)         # надбровье
    put(s * 2, 13, 19, 'obsidian')                                  # ноздри
    for i in range(61):                                             # рога
        t = i / 60
        p = (s * (4.5 + 6 * math.sin(t * 2.0)), 16 + 9 * t - 1.5 * t * t, 25 + 3 * math.sin(t * math.pi))
        ball(*p, 0.5 + 1.2 * (1 - t), bone if t < 0.68 else 'obsidian')
for y in range(12, 17): put(0, y + 2 if y > 14 else y, 27, 'crying_obsidian')

MIRROR = False

# мост от ворот
for z in range(23, 38):
    for x in range(-4, 5):
        broken_ = z > 33 and rng.random() < (z - 33) * 0.18
        if broken_: continue
        put(x, -1, z, 'crying_obsidian' if x == 0 and z % 3 == 0 else
            'purpur_block' if abs(x) == 2 else
            pick(('polished_blackstone_bricks', 6), ('cracked_polished_blackstone_bricks', 1)))
        put(x, -2, z, 'blackstone')
        if abs(x) == 4:
            put(x, 0, z, 'polished_blackstone_brick_slab[type=bottom]')
            if z % 5 == 2 and z < 34:
                put(x, 0, z, 'polished_blackstone_bricks'); put(x, 1, z, 'purpur_pillar[axis=y]')
                put(x, 2, z, 'soul_lantern[hanging=false]')
        if abs(x) < 3 and z < 34 and rng.random() < 0.5: put(x, -3, z, 'blackstone')
for x in range(-4, 5):
    for z in range(23, 29):
        for y in range(0, 9):
            if abs(x) < 4 and not solid(x, y, z): put(x, y, z, 'air')

# ---- парящие обломки вокруг ----
for i in range(18):
    a = math.tau * i / 18 + rng.uniform(-0.1, 0.1)
    r = rng.uniform(32, 36.5); cy = rng.uniform(-14, 15)
    cx, cz = r * math.cos(a), r * math.sin(a)
    if cz > 20 and abs(cx) < 14: continue
    rx, ry = rng.uniform(1.2, 3), rng.uniform(1, 2.6)
    top = {}
    for dx in range(-3, 4):
        for dy in range(-5, 3):
            for dz in range(-3, 4):
                vy = dy / (ry if dy >= 0 else ry * 1.7)
                if (dx / rx) ** 2 + vy ** 2 + (dz / rx) ** 2 <= 1:
                    p = (round(cx) + dx, round(cy) + dy, round(cz) + dz)
                    put(*p, rock(0.1 if dy >= 0 else 0.8)); top[(p[0], p[2])] = max(p[1], top.get((p[0], p[2]), -99))
    for (x, z), y in top.items():
        q = rng.random()
        if q < 0.14: put(x, y + 1, z, 'amethyst_cluster[facing=up]')
        elif q < 0.17: put(x, y, z, 'pearlescent_froglight')

put(0, 0, 0, 'echoes:rift_altar')
# пол под боем строго ровный и свободный
for x in range(-20, 21):
    for z in range(-20, 21):
        if math.hypot(x, z) <= 20.5 and (x, z) != (0, 0):
            for y in range(0, 9): put(x, y, z, 'air')

# ---- запись ----
palette = sorted(set(B.values())); index = {s: i for i, s in enumerate(palette)}
assert len(palette) < 128 and all(-128 <= v <= 127 for p in B for v in p)
out = bytearray(struct.pack('>i', len(palette)))
for s in palette: out += struct.pack('>H', len(s)) + s.encode()
out += struct.pack('>i', len(B))
for (x, y, z), s in sorted(B.items(), key=lambda e: (e[0][1], e[0][0], e[0][2])):
    out += struct.pack('>bbbb', x, y, z, index[s])
os.makedirs('src/main/resources/data/echoes/arena', exist_ok=True)
with open('src/main/resources/data/echoes/arena/echo_arena.bin', 'wb') as fh:
    fh.write(gzip.compress(bytes(out), mtime=0))
xs, ys, zs = zip(*B)
print('blocks', len(B), 'solid', sum(s != 'minecraft:air' for s in B.values()),
      'x', min(xs), max(xs), 'y', min(ys), max(ys), 'z', min(zs), max(zs))

# ---- превью ----
if len(sys.argv) > 1:
    from PIL import Image, ImageDraw
    C = {'end_stone':(220,224,162),'end_stone_bricks':(214,218,160),'purpur_block':(170,126,170),'purpur_pillar':(184,142,184),
         'blackstone':(44,38,46),'polished_blackstone':(55,50,60),'polished_blackstone_bricks':(60,52,62),
         'cracked_polished_blackstone_bricks':(50,44,52),'chiseled_polished_blackstone':(82,74,86),
         'polished_blackstone_brick_slab':(66,58,70),'deepslate':(78,78,84),'deepslate_tiles':(58,58,66),
         'cracked_deepslate_tiles':(52,52,58),'polished_deepslate':(80,80,86),'obsidian':(26,18,40),'crying_obsidian':(78,28,140),
         'amethyst_block':(146,104,206),'amethyst_cluster':(190,150,250),'smooth_basalt':(72,72,78),
         'pearlescent_froglight':(255,214,250),'end_rod':(255,250,240),'soul_lantern':(110,240,244),'chain':(70,78,94),
         'bone_block':(224,220,196),'rift_altar':(255,80,255)}
    GLOW = {'pearlescent_froglight','end_rod','soul_lantern','crying_obsidian','amethyst_cluster','rift_altar'}
    SMALL = {'chain':0.25,'end_rod':0.25,'soul_lantern':0.6,'amethyst_cluster':0.6}
    cells = {p: s.split(':')[1].split('[')[0] for p, s in B.items() if s != 'minecraft:air'}
    def render(yaw, elev, k, W, H, cut=None):
        cy_, sy_ = math.cos(yaw), math.sin(yaw); ce, se = math.cos(elev), math.sin(elev)
        def proj(x, y, z):
            X = x * cy_ - z * sy_; Z = x * sy_ + z * cy_
            return (W/2 + X*k, H/2 - (y*ce - Z*se)*k, Z*ce + y*se)   # третье: ближе к камере больше
        faces = [((0,1,0),[(0,1,0),(1,1,0),(1,1,1),(0,1,1)],1.12), ((1,0,0),[(1,0,0),(1,1,0),(1,1,1),(1,0,1)],0.72),
                 ((-1,0,0),[(0,0,0),(0,1,0),(0,1,1),(0,0,1)],0.72), ((0,0,1),[(0,0,1),(1,0,1),(1,1,1),(0,1,1)],0.88),
                 ((0,0,-1),[(0,0,0),(1,0,0),(1,1,0),(0,1,0)],0.88)]
        quads = []
        for (x,y,z), name in cells.items():
            small = SMALL.get(name)
            for n, corners, shade in faces:
                if n[0]*sy_*ce + n[1]*se + n[2]*cy_*ce <= 0.01: continue
                nb = cells.get((x+n[0], y+n[1], z+n[2]))
                if nb and nb not in SMALL and not small: continue
                pts = []
                for c in corners:
                    s = small or 1
                    q = (x + 0.5 + (c[0]-0.5)*s, y + c[1]*(1 if name in ('chain','end_rod') else s) * (0.5 if name.endswith('slab') else 1), z + 0.5 + (c[2]-0.5)*s)
                    pts.append(proj(q[0]-0.5, q[1]+3, q[2]-0.5))
                col = C[name]
                if name not in GLOW:
                    h = ((x*73856093) ^ (y*19349663) ^ (z*83492791)) % 13 - 6
                    fog = max(0.55, min(1.0, 1 + y * 0.018)) if y < 0 else 1
                    col = tuple(max(0,min(255,int((v+h)*shade*fog))) for v in col)
                quads.append((sum(p[2] for p in pts)/4, [(p[0],p[1]) for p in pts], col))
        im = Image.new('RGB', (W, H), (22, 14, 34)); d = ImageDraw.Draw(im)
        st = random.Random(3)
        for _ in range(500): d.point((st.randrange(W), st.randrange(H)), fill=(90, 70, 120))
        for _, pts, col in sorted(quads, key=lambda q: q[0]): d.polygon(pts, fill=col)
        return im
    render(math.radians(35), math.radians(32), 18, 1600, 1300).save(sys.argv[1])
    base = sys.argv[1].rsplit('.', 1)[0]
    render(0.0, math.radians(89.9), 14, 1100, 1100).save(base + '_top.png')
    render(0.0, math.radians(9), 20, 1600, 1100).save(base + '_gate.png')
