"""3D-модель Эхо-клинка: рогатая драконья гарда, расколотое лезвие с бирюзовым разломом и
парящие осколки-«эхо». Запуск из корня: python3 tools/gen_sword.py [preview.png]"""
import json, math, random, sys
from PIL import Image, ImageDraw

random.seed(4)
A = 'src/main/resources/assets/echoes/'
BOXES = []   # (материал, from, to, rot(angle, origin) вокруг оси z, светится)

def box(mat, x0, y0, x1, y1, thick, angle=0, origin=None, glow=False):
    BOXES.append((mat, [x0, y0, 8 - thick/2], [x1, y1, 8 + thick/2], (angle, origin) if angle else None, glow))

def pair(mat, x0, y0, x1, y1, thick, angle=0, origin=None, glow=False):
    """симметрично по обе стороны от оси x=8"""
    box(mat, x0, y0, x1, y1, thick, angle, origin, glow)
    box(mat, 16-x1, y0, 16-x0, y1, thick, -angle, (16-origin[0], origin[1]) if origin else None, glow)

# навершие: кристалл в когтях
box('crystal', 6.75, -7, 9.25, -4.5, 2.0, 45, (8, -5.75), True)
pair('bone', 5.5, -5.5, 6.5, -3.5, 1.4)
box('plate', 6.5, -4.5, 9.5, -3.5, 2.4)
# рукоять с обмоткой
box('wrap', 7.1, -3.5, 8.9, 3.9, 1.8)
box('trim', 6.8, 0, 9.2, 0.75, 2.4)
# гарда: драконья голова с рогами и ядром-глазом
box('plate', 5, 4, 11, 8.5, 3.0)
box('plate', 6, 3, 10, 4, 2.6)
box('plate', 6.5, 8.5, 9.5, 10, 2.4)
box('core', 6.75, 5, 9.25, 7.5, 4.0, 45, (8, 6.25), True)
pair('bone', 5.25, 1.5, 6.25, 3.5, 1.6)                       # клыки
pair('plate', 3, 5, 5, 8, 2.4)
pair('bone', 1, 5.75, 3.5, 7.75, 1.8, -22.5, (3.5, 6.75))      # рога: основание
pair('bone', 0.25, 6.5, 1.75, 10.5, 1.5)
pair('horntip', 0.5, 10.25, 1.5, 13, 1.1, -22.5, (1, 10.5))
pair('trim', 4.75, 7.75, 6.5, 8.75, 3.4)                      # надбровья
# лезвие: две половины, между ними разлом
pair('plate', 5.5, 9.5, 7.4, 23, 1.5)
box('rift', 7.4, 10, 8.6, 22.5, 0.8, glow=True)
pair('edge', 4.75, 10, 5.5, 21.5, 0.7)
pair('edge', 5.35, 21.5, 6.25, 23.75, 0.7)
pair('bone', 3.75, 12, 5.5, 13.25, 1.0, 22.5, (5.5, 12.6))    # зубья
pair('bone', 3.75, 17, 5.5, 18.25, 1.0, 22.5, (5.5, 17.6))
box('plate', 6, 21.75, 10, 25.75, 1.4, 45, (8, 23.75))         # остриё
box('rift', 7.4, 22.5, 8.6, 25, 1.7, glow=True)
box('edge', 7.25, 26, 8.75, 27.5, 0.6, 45, (8, 26.75))
# парящие осколки: «эхо» лезвия
box('crystal', 1.75, 18, 3.0, 21.5, 0.8, -22.5, (2.4, 19.75), True)
box('crystal', 13.0, 21, 14.25, 24.5, 0.8, -22.5, (13.6, 22.75), True)
box('crystal', 2.75, 23.5, 3.75, 25.0, 0.7, 45, (3.25, 24.25), True)
box('crystal', 12.5, 15.5, 13.5, 17.0, 0.7, 45, (13, 16.25), True)

# ---------- текстура: тот же материал, что у дракона и брони ----------
RAMP = {'plate':[(30,22,44),(54,40,76),(76,58,104),(112,90,142)],
        'trim':[(66,30,84),(104,52,128),(142,82,170),(196,136,214)],
        'bone':[(104,86,92),(160,142,134),(204,190,170),(236,228,206)],
        'horntip':[(34,24,46),(58,40,72),(92,66,108),(140,110,152)],
        'edge':[(110,92,150),(154,136,196),(200,186,236),(240,232,255)],
        'wrap':[(26,16,30),(46,28,50),(72,44,76),(108,70,110)],
        'core':[(120,34,150),(200,64,214),(242,132,240),(255,228,255)],
        'crystal':[(42,100,148),(60,176,204),(130,230,234),(230,255,255)],
        'rift':[(40,130,180),(80,206,224),(160,244,244),(240,255,255)]}
TW = TH = 128; PX = 2            # 2 текселя на единицу модели
tex = Image.new('RGBA', (TW, TH))
def paint(mat, x, y, w, h):
    if mat in ('plate','trim'):
        i = 1
        if x == 0 or y == 0: i = 2
        if y == 0 and w > 3: i = 3
        if x == w-1 or y == h-1: i = 0
        if 0 < x < w-1 and 0 < y < h-1:
            r = random.random(); i = 2 if r < 0.08 else 0 if r < 0.13 else i
    elif mat in ('bone','horntip'):
        i = 2 if x == 0 else 1
        if y % 4 == 3: i -= 1
        if x == 0 and y % 4 == 0: i = 3
    elif mat == 'edge': i = 3 if x == 0 else 2 if (y % 5) else 1
    elif mat == 'wrap': i = [3,2,1,0][(x + y) % 4]
    elif mat == 'rift': i = (2, 3, 2, 1, 1, 2)[(y + (x % 2)*2) % 6]
    else:                                      # ядро и кристаллы
        d = (x + y) / max(1, w + h - 2)
        i = 3 if (x, y) == (min(1,w-1), min(1,h-1)) else 2 if d < 0.45 else 1 if d < 0.8 else 0
    return RAMP[mat][max(0, min(3, i))]

sx = sy = row = 0
def alloc(w, h):
    global sx, sy, row
    if sx + w > TW: sx, sy, row = 0, sy + row, 0
    assert sy + h <= TH, 'атлас переполнен'
    pos = (sx, sy); sx += w; row = max(row, h); return pos

elements, FACES = [], []
for mat, f, t, rot, glow in BOXES:
    dx, dy, dz = (t[i] - f[i] for i in range(3))
    faces = {}
    for name, (a, b) in {'north':(dx,dy), 'south':(dx,dy), 'east':(dz,dy), 'west':(dz,dy), 'up':(dx,dz), 'down':(dx,dz)}.items():
        w, h = max(1, round(a*PX)), max(1, round(b*PX))
        u, v = alloc(w, h)
        for x in range(w):
            for y in range(h): tex.putpixel((u+x, v+y), paint(mat, x, y, w, h) + (255,))
        faces[name] = {'uv': [u*16/TW, v*16/TH, (u+w)*16/TW, (v+h)*16/TH], 'texture': '#all'}
    e = {'from': [round(v, 3) for v in f], 'to': [round(v, 3) for v in t], 'faces': faces}
    if rot: e['rotation'] = {'angle': rot[0], 'axis': 'z', 'origin': [rot[1][0], rot[1][1], 8]}
    if glow: e['shade'] = False; e['neoforge_data'] = {'block_light': 15, 'sky_light': 15}
    elements.append(e)
    assert all(-16 <= v <= 32 for v in e['from'] + e['to']), (mat, e)

def tr(rot, move, scale): return {'rotation': rot, 'translation': move, 'scale': [scale]*3}
model = {
    'textures': {'all': 'echoes:item/echo_sword_3d', 'particle': 'echoes:item/echo_sword_3d'},
    'gui_light': 'front',
    'elements': elements,
    'display': {   # как у ванильного меча, только модель стоит вертикально, а не по диагонали
        'thirdperson_righthand': tr([0,-90,10], [0,4,0.5], 0.7),
        'thirdperson_lefthand':  tr([0,90,-10], [0,4,0.5], 0.7),
        'firstperson_righthand': tr([0,-90,-20], [1.13,3.2,1.13], 0.55),
        'firstperson_lefthand':  tr([0,90,20], [1.13,3.2,1.13], 0.55),
        'gui':    tr([0,0,-45], [-0.8,-0.8,0], 0.6),
        'ground': tr([0,0,0], [0,3,0], 0.45),
        'fixed':  tr([0,180,-45], [0.8,-0.8,0], 0.65),
    },
}
with open(A + 'models/item/echo_sword.json', 'w') as fh: json.dump(model, fh, indent=1); fh.write('\n')
tex.save(A + 'textures/item/echo_sword_3d.png')
print('boxes', len(BOXES), 'atlas rows', sy + row)

# ---------- превью ----------
if len(sys.argv) > 1:
    def render(yaw, roll, k, W, H):
        quads = []
        for e in elements:
            f, t = e['from'], e['to']
            x0,y0,z0 = f; x1,y1,z1 = t
            corners = {'south':[(x0,y1,z1),(x1,y1,z1),(x1,y0,z1),(x0,y0,z1)], 'north':[(x1,y1,z0),(x0,y1,z0),(x0,y0,z0),(x1,y0,z0)],
                       'east':[(x1,y1,z1),(x1,y1,z0),(x1,y0,z0),(x1,y0,z1)], 'west':[(x0,y1,z0),(x0,y1,z1),(x0,y0,z1),(x0,y0,z0)],
                       'up':[(x0,y1,z0),(x1,y1,z0),(x1,y1,z1),(x0,y1,z1)], 'down':[(x0,y0,z1),(x1,y0,z1),(x1,y0,z0),(x0,y0,z0)]}
            for name, face in e['faces'].items():
                u0,v0,u1,v1 = (face['uv'][0]*TW/16, face['uv'][1]*TH/16, face['uv'][2]*TW/16, face['uv'][3]*TH/16)
                p0,p1,p2,p3 = corners[name]
                w, h = round(u1-u0), round(v1-v0)
                for i in range(w):
                    for j in range(h):
                        col = tex.getpixel((int(u0)+i, int(v0)+j))[:3]
                        pts = []
                        for a,b in ((i,j),(i+1,j),(i+1,j+1),(i,j+1)):
                            a/=w; b/=h
                            p = [ (p0[m]*(1-a)+p1[m]*a)*(1-b) + (p3[m]*(1-a)+p2[m]*a)*b for m in range(3)]
                            if 'rotation' in e:
                                ang = math.radians(e['rotation']['angle']); ox,oy,_ = e['rotation']['origin']
                                X,Y = p[0]-ox, p[1]-oy
                                p[0], p[1] = ox + X*math.cos(ang) - Y*math.sin(ang), oy + X*math.sin(ang) + Y*math.cos(ang)
                            x,y,z = p[0]-8, p[1]-10, p[2]-8
                            x,z = x*math.cos(yaw)+z*math.sin(yaw), -x*math.sin(yaw)+z*math.cos(yaw)
                            x,y = x*math.cos(roll)-y*math.sin(roll), x*math.sin(roll)+y*math.cos(roll)
                            pts.append((x,y,z))
                        shade = 1.0 if e.get('shade') is False else {'up':1.2,'down':0.65,'east':0.75,'west':0.75}.get(name,1.0)
                        quads.append((sum(p[2] for p in pts)/4, [(W/2+p[0]*k, H/2-p[1]*k) for p in pts],
                                      tuple(min(255,int(c*shade)) for c in col)))
        im = Image.new('RGB', (W,H), (52,48,74)); d = ImageDraw.Draw(im)
        for _, pts, col in sorted(quads, key=lambda q: q[0]): d.polygon(pts, fill=col)
        return im
    sheet = Image.new('RGB', (1500, 900), (52,48,74))
    sheet.paste(render(0, 0, 23, 500, 900), (0,0))
    sheet.paste(render(math.radians(38), 0, 23, 500, 900), (500,0))
    sheet.paste(render(0, math.radians(-45), 13, 500, 500), (1000,0))
    sheet.paste(render(0, math.radians(-45), 3.1, 100, 100).resize((300,300), Image.NEAREST), (1100,540))
    sheet.save(sys.argv[1])
