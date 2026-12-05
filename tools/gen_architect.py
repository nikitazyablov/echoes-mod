"""Модель, текстуры и анимации Пепельного Архитектора. Запуск из корня:
    python3 tools/gen_architect.py preview.png     только рендер
    python3 tools/gen_architect.py --apply         записать текстуры и ArchitectModel.java"""
import math, random, sys
from PIL import Image, ImageDraw
random.seed(7)
TW = TH = 512
PARTS = []   # (name, parent, pivot, rot(pitch,yaw,roll), cubes)

def part(name, parent, pivot, rot=(0,0,0), cubes=()):
    PARTS.append((name, parent, pivot, rot, list(cubes)))

def c(mat, x, y, z, w, h, d, side=1):
    return (mat, x, y, z, w, h, d, side)

def mir(s, mat, x, y, z, w, h, d):
    return c(mat, x if s > 0 else -x-w, y, z, w, h, d)

def hanging(name, parent, pivot, rot, n):
    """цепь из отдельных костей: каждое звено висит на предыдущем, чтобы она гнулась"""
    for i in range(n):
        if i % 2 == 0:
            cubes = [c('chain',-2,0,-0.5,1,5,1), c('chain',1,0,-0.5,1,5,1), c('chain',-1,0,-0.5,2,1,1), c('chain',-1,4,-0.5,2,1,1)]
        else:
            cubes = [c('chain',-0.5,0,-2,1,5,1), c('chain',-0.5,0,1,1,5,1), c('chain',-0.5,0,-1,1,1,2), c('chain',-0.5,4,-1,1,1,2)]
        part(f'{name}_{i}', parent if i == 0 else f'{name}_{i-1}', pivot if i == 0 else (0,4,0), rot if i == 0 else (0,0,0), cubes)

# ---------- таз и торс (y вниз, перёд = -z, земля y=24; тело относительно y=-6) ----------
part('hips','root',(0,-6,0),(0,0,0),[
    c('stone',-14,-5,-9,28,10,18), c('iron',-15,-6,-10,30,3,20), c('bronze',-4,-5,-11,8,8,2), c('magma',-1,-3,-11.5,2,4,1),
    c('basalt',-9,-13,-7,18,8,14), c('iron',-10,-11,-8,20,2,16)])
for n,x,z,w,h,rx in (('skirt_f',0,-10,12,13,-0.12), ('skirt_b',0,10,20,12,0.15)):
    part(n,'hips',(x,3,z),(rx,0,0),[c('stone',-w/2,0,-1,w,h,3), c('bronze',-w/2,h-2,-1.5,w,2,4), c('iron',-w/2+2,2,-1.5,2,h-5,1), c('iron',w/2-4,2,-1.5,2,h-5,1)])
for s,n in ((1,'l'),(-1,'r')):
    part(f'skirt_{n}','hips',(15*s,2,0),(0,0,-0.2*s),[c('stone',-1.5,0,-7,3,11,14), c('bronze',-2,9,-7,4,2,14)])
    hanging(f'hipchain_{n}','hips',(13*s,0,-11),(-0.1,0,-0.12*s),4)

torso = [c('stone',-17,-27,-11,34,22,22),                        # корпус
         c('basalt',-14,-5,-9,28,5,18),
         c('stone',-20,-33,-9,40,8,21),                          # верхняя плита / горб
         c('iron',-18,-25,-12,36,3,2), c('iron',-18,-8,-12,36,3,2),
         c('iron',-18,-17,-11.5,2,2,23), c('iron',16,-17,-11.5,2,2,23)]
# окно горнила
torso += [c('ember',-9,-22,-12,18,14,1), c('bronze',-12,-25,-14,24,3,3), c('bronze',-12,-7,-14,24,3,3),
          c('bronze',-12,-22,-14,3,15,3), c('bronze',9,-22,-14,3,15,3)]
for x in (-6,-1.0,4):
    torso.append(c('iron',x,-22,-13.5,2,15,2))
torso.append(c('iron',-9,-15,-13,18,2,1))
for x in (-12,10):
    for y in (-25,-6): torso.append(c('chain',x,y,-15,2,2,1))
for x in (-17,10):                                               # нагрудные плиты над печью
    torso.append(c('basalt',x,-33,-12,7,8,4))
for x in (-26,17): torso += [c('basalt',x,-24,-6,9,10,12), c('iron',x+3,-25,-7,3,12,14)]
torso += [c('stone',-9,-32,-11,18,6,3), c('magma',-1,-31,-11.5,2,4,1)]
torso.append(c('basalt',-8,-40,-13,16,13,15))                    # шея: закрывает просвет под головой
torso += [c('iron',-9,-36,-14,18,2,2)]
part('torso','hips',(0,-12,0),(0.12,0,0),torso)
# ---------- дымовые трубы ----------
for n,x,h,r,rx,w in (('stack_l',13,16,0.28,-0.55,7), ('stack_r',-13,11,-0.28,-0.55,7), ('stack_m',0,8,0,-0.8,6)):
    part(n,'torso',(x,-29,11),(rx,0,r),[
        c('basalt',-w/2,-h,-w/2,w,h+4,w), c('iron',-w/2-1,-h*0.45,-w/2-1,w+2,3,w+2),
        c('bronze',-w/2-1,-h-3,-w/2-1,w+2,2,2), c('bronze',-w/2-1,-h-3,w/2-1,w+2,2,2),
        c('bronze',-w/2-1,-h-3,-w/2+1,2,2,w-2), c('bronze',w/2-1,-h-3,-w/2+1,2,2,w-2),
        c('magma',-w/2+1,-h-1,-w/2+1,w-2,1,w-2)])
# ---------- голова: печной колпак ----------
part('head','torso',(0,-35,-12),(-0.1,0,0),[
    c('iron',-8,-2,-8,16,3,12),                                  # ворот
    c('basalt',-7,-12,-8,14,10,11),
    c('stone',-8,-15,-9,16,4,12), c('stone',-6,-17,-7,12,2,9), c('iron',-3,-19,-5,6,2,5),
    c('bronze',-8,-11,-10,16,3,2),                               # надбровье
    c('magma',-6,-8,-8.5,12,2,1),                                # смотровая щель
    c('bronze',-8,-6,-10,7,2,2), c('bronze',1,-6,-10,7,2,2),
    c('stone',-6,-4,-10,12,4,3), c('bronze',-1,-18,-9.5,2,14,1)] +
    [c('iron',x,-4,-10.5,1,4,1) for x in (-4,-1.5,1.5-0.5,3)])
for s,n in ((1,'l'),(-1,'r')):                                   # рога-дымоходы
    part(f'horn_{n}','head',(7*s,-12,-3),(0,0,0),[mir(s,'iron',0,-3,-3.5,10,6,7), mir(s,'bronze',8,-3.5,-4,2,7,8)])
    part(f'horn_{n}2',f'horn_{n}',(10*s,0,0),(0,0,-0.8*s),[mir(s,'bronze',-1,-2.5,-2.5,10,5,5), mir(s,'iron',6,-3,-3,2,6,6)])
    part(f'horn_{n}3',f'horn_{n}2',(9*s,0,0),(0,0,-0.65*s),[mir(s,'bronze',-1,-2,-2,9,4,4), mir(s,'iron',6,-2.5,-2.5,2,5,5), mir(s,'magma',8,-1.5,-1.5,2,3,3)])
H = 1.3                                                          # голова с рогами чуть крупнее
for i,(n,par,piv,rot,cs) in enumerate(PARTS):
    if n == 'head' or n.startswith('horn_'):
        PARTS[i] = (n, par, piv if n == 'head' else tuple(v*H for v in piv), rot,
                    [(m,) + tuple(round(v*H*2)/2 for v in (x,y,z)) + tuple(max(1, round(v*H)) for v in (w,h,d)) + (side,) for m,x,y,z,w,h,d,side in cs])
# ---------- плечи ----------
for s,n in ((1,'left'),(-1,'right')):
    part(f'{n}_pauldron','torso',(29*s,-22,0),(0,0,0.2*s),[
        c('stone',-8,-8,-10,16,13,20), c('basalt',-6,-11,-8,12,3,16), c('iron',-9,3,-11,18,3,22),
        c('bronze',-9,-5,-11,18,2,2), c('bronze',-9,-5,9,18,2,2),
        c('basalt',-1,-17,-5,4,6,4), c('iron',-0.5,-20,-4.5,3,3,3), c('basalt',-4,-15,3,3,4,3), c('magma',-2,-1,-10.5,4,2,1)])
# ---------- правая рука (-x): молот-наковальня ----------
part('right_arm','right_pauldron',(-2,5,0),(-0.15,0,0.2),[c('basalt',-5,0,-5,10,14,10), c('iron',-6,5,-6,12,3,12)])
part('right_forearm','right_arm',(0,14,0),(-0.45,0,-0.05),[c('stone',-6,-2,-6,12,15,12), c('bronze',-7,9,-7,14,3,14), c('magma',-1,2,-6.5,2,6,1), c('iron',-3,-3,4,6,5,5)])
part('hammer','right_forearm',(0,13,0),(0.6,0,-0.0),[
    c('iron',-4,-1,-4,8,6,8),
    c('basalt',-10,4,-12,20,15,24),                              # боёк
    c('iron',-11,3,-9,22,17,4), c('iron',-11,3,5,22,17,4),       # обручи
    c('bronze',-11,5,-15,22,13,3), c('magma',-8,8,-15.5,16,7,1), c('iron',-9,11,-16,18,1,1),
    c('stone',-8,6,12,16,11,5), c('iron',-4,8,17,8,7,4),         # наковальный клюв сзади
    c('magma',-6,18.5,-8,12,1,16)])
# ---------- левая рука (+x): цепной захват ----------
part('left_arm','left_pauldron',(2,5,0),(-0.15,0,-0.2),[c('basalt',-4,0,-4,8,14,8), c('iron',-5,6,-5,10,3,10)])
part('left_forearm','left_arm',(0,14,0),(-0.5,0,0.05),[c('stone',-5,-2,-5,10,15,10), c('bronze',-6,8,-6,12,3,12), c('iron',-3,-3,3,6,5,5),
    c('iron',-7,10,-7,14,6,14), c('magma',-1,2,-5.5,2,5,1)])
part('claw_base','left_forearm',(0,16,0),(0.5,0,0),[c('basalt',-6,0,-6,12,5,12), c('magma',-3,4.5,-3,6,1,6)])
for k,(x,z,rx,rz) in enumerate([(-5,-4,0.25,0.4), (5,-4,0.25,-0.4), (0,5,-0.45,0)]):
    part(f'claw{k}','claw_base',(x,4,z),(-rx if z<0 else -rx,0,rz),[c('iron',-2,0,-2,4,8,4), c('bronze',-2.5,6,-2.5,5,2,5)])
    part(f'claw{k}b',f'claw{k}',(0,8,0),(0.5 if z<0 else -0.7,0,-rz*1.6),[c('iron',-1.5,0,-1.5,3,6,3), c('horntip',-1,6,-1,2,3,2)])
hanging('arm_chain','left_forearm',(7,0,0),(0.25,0,-0.08),7)
hanging('shoulder_chain','left_pauldron',(6,4,-11),(0.1,0,0.05),6)
hanging('shoulder_chain_r','right_pauldron',(-6,4,10),(0.2,0,0.1),5)
for x in (-9,7):
    hanging('backchain_l' if x > 0 else 'backchain_r','torso',(x,-8,12),(0.25,0,0),5)
# ---------- ноги-опоры ----------
for s,n in ((1,'left'),(-1,'right')):
    part(f'{n}_leg','root',(11*s,-6,1),(0,0,-0.07*s),[
        c('basalt',-5,2,-5,10,11,10), c('iron',-6,5,-6,12,3,12),
        c('stone',-8,12,-9,16,17,17), c('iron',-9,13,-10,18,3,19), c('bronze',-9,26,-10,18,4,19),
        c('basalt',-5,9,-12,10,9,5), c('bronze',-4,10,-13,8,2,2), c('magma',-1,19,-9.5,2,7,1),
        c('iron',-7,27,-14,4,3,4), c('iron',3,27,-14,4,3,4), c('horntip',-6,28,-17,2,2,3), c('horntip',4,28,-17,2,2,3),
        mir(s,'iron',8,24,-3,4,6,5), mir(s,'horntip',11,27,-2,3,3,3)])

# ---------- текстуры ----------
tex = Image.new('RGBA',(TW,TH)); glow = Image.new('RGBA',(TW,TH))
RAMP = {
    'stone':  [(22,19,23),(38,33,38),(52,46,51),(72,64,68)],
    'basalt': [(32,31,38),(52,50,58),(72,69,78),(98,93,100)],
    'iron':   [(34,26,28),(62,48,46),(92,74,68),(136,114,102)],
    'bronze': [(54,32,20),(94,58,30),(138,90,42),(196,142,70)],
    'chain':  [(34,30,36),(60,55,62),(88,82,88),(126,116,116)],
    'horntip':[(28,22,24),(50,40,40),(80,66,60),(124,104,90)],
    'magma':  [(158,40,8),(228,88,14),(255,152,32),(255,232,128)],
    'ember':  [(120,24,8),(206,62,10),(255,128,24),(255,224,112)],
}
GLOWING = {'magma','ember'}
def clamp4(i): return max(0,min(3,i))
def paint(mat,x,y,w,h):
    r = random.random()
    edge = x==0 or y==0 or x==w-1 or y==h-1
    if mat=='stone':                       # полированные блоки чернокамня
        by = y//6; bx = (x + (4 if by%2 else 0))
        i = 1
        if y%6==5 or bx%9==8: i = 0
        elif y%6==0 or bx%9==0: i = 2
        elif r<0.10: i = 2
        elif r<0.16: i = 0
        if y==0: i = 3 if r<0.4 else 2
    elif mat=='basalt':                    # вертикальные жилы
        i = (1,2,1,0,1,1,2,0)[x%8]
        if r<0.07: i += 1
        elif r<0.13: i -= 1
        if y==0: i = 2
        if y==h-1: i = 0
    elif mat in ('iron','bronze'):
        i = 1
        if x==0 or y==0: i = 2
        if y==0 and x<w-1 and w>3: i = 3 if r<0.5 else 2
        if x==w-1 or y==h-1: i = 0
        if not edge and w>3 and h>=3 and x%5==2 and y==h//2: i = 3      # заклёпки
        elif not edge and r<0.08: i = 0
        elif not edge and r<0.13: i = 2
    elif mat=='chain': i = 3 if (x==0 and y<2) else 2 if x==0 or y==0 else 1
    elif mat=='horntip': i = 2 if x==0 else 1 if y%3 else 0
    elif mat=='ember':                     # жар в горниле: ярче снизу по центру
        dx = abs(x-(w-1)/2)/(w/2); t = y/max(1,h-1)
        v = t*1.9 - dx*0.9 + 0.55*math.sin(x*1.3 + math.sin(y*0.9)*2) + (r-0.5)*0.5
        i = 0 if v<0.1 else 1 if v<0.8 else 2 if v<1.5 else 3
    else:                                  # лава
        v = math.sin(x*0.9+y*0.45) + math.sin(y*1.1-x*0.3) + (r-0.5)
        i = 3 if v>1.1 else 2 if v>0 else 1
        if edge and w>2 and h>1: i -= 1
    return RAMP[mat][clamp4(int(i))], mat in GLOWING

def cracks(w,h):
    """раскалённые трещины на крупных каменных гранях"""
    pts = set()
    if w<9 or h<9 or random.random()>0.5: return pts
    x, y = random.randint(2,w-3), random.choice((0,h-1)); dy = 1 if y==0 else -1
    for _ in range(random.randint(h//2, h-2)):
        pts.add((x,y))
        if random.random()<0.55: x = max(1,min(w-2,x+random.choice((-1,1)))); pts.add((x,y))
        y += dy
        if not 0<=y<h: break
    return pts
cubes = [(pi,ci,cu) for pi,p in enumerate(PARTS) for ci,cu in enumerate(p[4])]
def size(cu): return tuple(max(0,int(math.ceil(v))) for v in cu[4:7])
UV = {}; sx = sy = row = 0
for pi,ci,cu in sorted(cubes,key=lambda e:-(size(e[2])[1]+size(e[2])[2])):
    w,h,d = size(cu); fw,fh = 2*(w+d), d+h
    if sx+fw>TW: sx, sy, row = 0, sy+row+1, 0
    assert sy+fh<=TH, 'текстура переполнена'
    UV[pi,ci] = (sx,sy); sx += fw+1; row = max(row,fh)

def faces_uv(u,v,w,h,d):
    return {'up':(u+d,v,w,d), 'down':(u+d+w,v,w,d), 'west':(u,v+d,d,h), 'north':(u+d,v+d,w,h), 'east':(u+d+w,v+d,d,h), 'south':(u+2*d+w,v+d,w,h)}
for pi,ci,cu in cubes:
    mat = cu[0]; w,h,d = size(cu); u,v = UV[pi,ci]
    for name,(fx,fy,fw,fh) in faces_uv(u,v,w,h,d).items():
        crack = cracks(fw,fh) if mat in ('stone','basalt') and name not in ('up','down') else set()
        for x in range(fw):
            for y in range(fh):
                col,gl = paint(mat,x,y,fw,fh)
                if (x,y) in crack: col, gl = RAMP['magma'][2 if y%3 else 1], True
                tex.putpixel((fx+x,fy+y),col+(255,))
                if gl: glow.putpixel((fx+x,fy+y),col+(255,))
print('texture used rows', sy+row, 'of', TH, '| boxes', len(cubes))

# ---------- превью ----------
def mat4(piv,rot):
    a,b,g = rot
    ca,sa,cb,sb,cg,sg = math.cos(a),math.sin(a),math.cos(b),math.sin(b),math.cos(g),math.sin(g)
    R = [[cg*cb, cg*sb*sa-sg*ca, cg*sb*ca+sg*sa],[sg*cb, sg*sb*sa+cg*ca, sg*sb*ca-cg*sa],[-sb, cb*sa, cb*ca]]
    return R, piv
def apply(chain,p):
    for R,t in chain: p = [sum(R[i][j]*p[j] for j in range(3))+t[i] for i in range(3)]
    return p
info = {p[0]:p for p in PARTS}
def chain(n):
    if n=='root': return []
    p = info[n]; return [mat4(p[2],p[3])]+chain(p[1])
def render(yaw,elev,W,H,k):
    out=[]
    for pi,(n,par,piv,rot,cs) in enumerate(PARTS):
        ch = chain(n)
        for ci,cu in enumerate(cs):
            _,x,y,z = cu[:4]; w,h,d = size(cu); u,v = UV[pi,ci]
            F = {'north':((x,y,z),(w,0,0),(0,h,0)), 'south':((x+w,y,z+d),(-w,0,0),(0,h,0)), 'west':((x,y,z+d),(0,0,-d),(0,h,0)),
                 'east':((x+w,y,z),(0,0,d),(0,h,0)), 'up':((x,y,z+d),(w,0,0),(0,0,-d)), 'down':((x,y+h,z),(w,0,0),(0,0,d))}
            for name,(fx,fy,fw,fh) in faces_uv(u,v,w,h,d).items():
                o,du,dv = F[name]
                for i in range(fw):
                    for j in range(fh):
                        col = tex.getpixel((fx+i,fy+j))
                        if not col[3]: continue
                        q=[]
                        for a,b in ((i,j),(i+1,j),(i+1,j+1),(i,j+1)):
                            p = apply(ch,[o[m]+du[m]*a/fw+dv[m]*b/fh for m in range(3)])
                            X = p[0]*math.cos(yaw)+p[2]*math.sin(yaw); Z = -p[0]*math.sin(yaw)+p[2]*math.cos(yaw); Y = -p[1]
                            q.append((W/2-X*k, H/2-(Y*math.cos(elev)+Z*math.sin(elev))*k, Z*math.cos(elev)-Y*math.sin(elev)))
                        shade = 1.0 if glow.getpixel((fx+i,fy+j))[3] else {'up':1.25,'down':0.7,'north':1.05,'south':0.9}.get(name,0.85)
                        out.append((sum(p[2] for p in q)/4, [(p[0],p[1]) for p in q], tuple(min(255,int(c_*shade)) for c_ in col[:3])))
    im = Image.new('RGB',(W,H),(46,30,32)); dr = ImageDraw.Draw(im)
    for _,pts,col in sorted(out,key=lambda e:-e[0]): dr.polygon(pts,fill=col)
    return im

# ---------- запись в мод ----------
if '--apply' in sys.argv:
    tex.save('src/main/resources/assets/echoes/textures/entity/architect.png')
    glow.save('src/main/resources/assets/echoes/textures/entity/architect_glow.png')
    def camel(n):
        a = n.split('_'); return a[0]+''.join(b[:1].upper()+b[1:] for b in a[1:])
    def f(v): return f'{v:g}f'
    def clash(a, b):
        sa, sb = size(a), size(b)
        ov = [min(a[1+k]+sa[k], b[1+k]+sb[k]) - max(a[1+k], b[1+k]) for k in range(3)]
        return any(min(ov[j] for j in range(3) if j != k) > 0.01 and
                   (abs(a[1+k]-b[1+k]) < 1e-3 or abs(a[1+k]+sa[k]-b[1+k]-sb[k]) < 1e-3) for k in range(3))
    level = {}
    for pi,(n,par,piv,rot,cs) in enumerate(PARTS):
        for ci,cu in enumerate(cs):
            used = {level[pi,cj] for cj in range(ci) if clash(cu, cs[cj])}
            level[pi,ci] = min(k for k in range(len(cs)+1) if k not in used)
    print('coplanar levels up to', max(level.values()))
    build, fields, binds = [], [], []
    for pi,(n,par,piv,rot,cs) in enumerate(PARTS):
        owner = 'root' if par == 'root' else camel(par)
        s = f'        PartDefinition {camel(n)} = {owner}.addOrReplaceChild("{n}", CubeListBuilder.create()'
        for ci,cu in enumerate(cs):
            u,v = UV[pi,ci]; w,h,d = size(cu)
            grow = f', new CubeDeformation({level[pi,ci]*0.02:.2f}f)' if level[pi,ci] else ''
            s += f'\n                .texOffs({u}, {v}).addBox({f(cu[1])}, {f(cu[2])}, {f(cu[3])}, {f(w)}, {f(h)}, {f(d)}{grow})'
        s += f',\n                PartPose.offsetAndRotation({", ".join(map(f,piv+rot))}));'
        build.append(s)
        fields.append(f'    private final ModelPart {camel(n)};')
        binds.append(f'        {camel(n)} = {owner}.getChild("{n}");')
    java = open('tools/architect_model.java.in').read()
    java = java.replace('//FIELDS', '\n'.join(fields)).replace('//BINDS', '\n'.join(binds)).replace('//PARTS', '\n'.join(build))
    java = java.replace('TEX_SIZE', f'{TW}, {TH}')
    open('src/main/java/dev/echoes/client/ArchitectModel.java','w').write(java)
top = 24
for n,p_,piv,rot,cs in PARTS:
    for cu in cs:
        for dx in (0,1):
            for dy in (0,1):
                for dz in (0,1):
                    q = apply(chain(n),[cu[1]+dx*size(cu)[0], cu[2]+dy*size(cu)[1], cu[3]+dz*size(cu)[2]])
                    top = min(top, q[1])
print('height in blocks at scale 1:', round((24-top)/16, 2))
shots = [a for a in sys.argv[1:] if not a.startswith('--')]
if shots:
    sheet = Image.new('RGB',(2200,1400),(46,30,32))
    def shot(yaw, elev, W, H, k):          # центр кадра на середине роста
        global PARTS
        return render(yaw, elev, W, H, k)
    root_shift = 30
    PARTS[:] = [(n,p,(piv[0],piv[1]+root_shift,piv[2]) if p=='root' else piv,rot,cs) for n,p,piv,rot,cs in PARTS]
    info.update({p[0]:p for p in PARTS})
    sheet.paste(shot(math.radians(32),0.16,1300,1400,10.8),(0,0))
    sheet.paste(shot(0,0.05,900,700,5.8),(1300,0))
    sheet.paste(shot(math.radians(140),0.35,900,700,5.6),(1300,700))
    sheet.save(shots[0])
