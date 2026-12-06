"""Пепельный Архитектор: модель и текстуры в одном стиле с драконом (крупные блоки, масштаб 2.4). Из корня:
    python3 tools/gen_architect.py вид.png [сравнение.png]     только рендер
    python3 tools/gen_architect.py --apply                      записать текстуры и ArchitectModel.java"""
import math, random, sys
import numpy as np
from PIL import Image, ImageDraw, ImageFilter, ImageFont
random.seed(5)
SCALE = 2.4                                   # как у дракона в EchoRenderer
TW = TH = 512
PARTS = []

def part(name, parent, pivot, rot=(0,0,0), cubes=()):
    PARTS.append((name, parent, pivot, rot, list(cubes)))

def c(mat, x, y, z, w, h, d, side=1):
    return (mat, x, y, z, w, h, d, side)

def m(s, mat, x, y, z, w, h, d):               # зеркально для левой/правой стороны
    return c(mat, x if s > 0 else -x-w, y, z, w, h, d)

def chain(name, parent, pivot, rot, n):
    for i in range(n):
        cubes = ([c('chain',-2.5,0,-1,2,7,2), c('chain',0.5,0,-1,2,7,2), c('chain',-0.5,0,-1,1,2,2), c('chain',-0.5,5,-1,1,2,2)] if i % 2 == 0
                 else [c('chain',-1,0,-2,2,7,4)])
        part(f'{name}_{i}', parent if i == 0 else f'{name}_{i-1}', pivot if i == 0 else (0,5,0), rot if i == 0 else (0,0,0), cubes)

# ---------- ноги: длинные, расширяются к ступне (y вниз, перёд = -z, земля y=24) ----------
def chain(name, parent, pivot, rot, n):
    """открытые звенья: с просветом внутри, через одно повёрнуты"""
    for i in range(n):
        cubes = ([c('chain',-3.5,0,-1,2,9,2), c('chain',1.5,0,-1,2,9,2), c('chain',-1.5,0,-1,3,2,2), c('chain',-1.5,7,-1,3,2,2)] if i % 2 == 0 else
                 [c('chain',-1,0,-3.5,2,9,2), c('chain',-1,0,1.5,2,9,2), c('chain',-1,0,-1.5,2,2,3), c('chain',-1,7,-1.5,2,2,3)])
        part(f'{name}_{i}', parent if i == 0 else f'{name}_{i-1}', pivot if i == 0 else (0,6.5,0), rot if i == 0 else (0,0,0), cubes)

def spike(name, parent, pivot, rot, w, h, tip='bone'):
    """острый шип: ступенчато сужается"""
    part(name, parent, pivot, rot, [c('plate',-w/2,-h*0.45,-w/2,w,h*0.45+1,w), c('horntip',-(w-2)/2,-h*0.78,-(w-2)/2,max(1,w-2),h*0.34,max(1,w-2)),
                                    c(tip,-0.5,-h,-0.5,1,h*0.24,1)])

for s, n in ((1,'left'), (-1,'right')):
    part(f'{n}_leg','root',(10*s,-10,2),(0,-0.14*s,-0.07*s),[
        c('hide',-4,-1,-4,8,14,8), c('plate',-5,1,-5,10,8,4), c('trim',-5,9,-5.5,10,2,11),
        c('plate',-5,13,-6,10,10,11)])
    # ступня на шарнире-лодыжке (y=21 от бедра): при шаге остаётся почти плоской и не вгрызается в пол
    part(f'{n}_foot',f'{n}_leg',(0,21,0),(0,0,0),[
        c('plate',-6,0,-7,12,9,14), c('trim',-6.5,6,-7.5,13,2,15),
        c('plate',-7,8,-9,14,5,17),
        c('horntip',-6,10,-13,3,3,4), c('horntip',-1.5,10,-14,3,3,5), c('horntip',3,10,-13,3,3,4),
        c('mouth',-0.5,1,-7.5,1,5,1)])
    spike(f'{n}_knee',f'{n}_leg',(0,14,-5),(0.75,0,0),4,11)
# ---------- таз, поясница, торс ----------
part('hips','root',(0,-12,1),(0,0,0),[
    c('plate',-11,-3,-7,22,7,14), c('trim',-12,-4,-8,24,2,16),
    c('hide',-5,-11,-4,10,9,9), c('core',-1,-10,-5,2,2,1), c('core',-1,-7,-5,2,2,1),
    c('plate',-3,-2,-9,6,6,3)])
for name, x, z, w, h, rx, rz in (('skirt_f',0,-8,7,15,-0.1,0), ('skirt_l',9,-6,6,11,-0.1,-0.18), ('skirt_r',-9,-6,6,11,-0.1,0.18), ('skirt_b',0,8,14,13,0.18,0)):
    part(name,'hips',(x,3,z),(rx,0,rz),[c('hide',-w/2,0,-1,w,h,2), c('plate',-w/2-0.5,0,-1.5,w+1,4,3), c('trim',-w/2+1,h-1,-1.5,w-2,2,3)])

torso = [c('hide',-24,-24,-5,48,7,10), c('plate',-11,-12,-9,22,8,17), c('trim',-12,-6,-10,24,2,18),
         c('plate',-18,-25,-10,36,14,20), c('plate',-14,-31,-4,28,8,16), c('hide',-10,-34,0,20,4,12),
         c('trim',-18.5,-13,-10.5,37,2,21),
         # горнило: узкий раскалённый разлом
         c('mouth',-4,-22,-11,8,16,1), c('core',-2,-17,-11.5,4,5,1),
         c('mouth',-6,-21,-10.5,2,4,1), c('mouth',4,-12,-10.5,2,5,1), c('mouth',-1,-6,-10,2,4,1)]
for s in (1,-1):                                            # грудные плиты по краям разлома
    torso += [m(s,'hide',4,-24,-13,3,19,3), m(s,'plate',7,-24,-12,10,9,3), m(s,'plate',7,-14,-11.5,8,7,2), m(s,'trim',7,-15,-12.5,10,1,3)]
part('torso','hips',(0,-8,0),(0.2,0,0),torso)
for k, y in enumerate((-21,-16,-11)):                        # рёбра-решётка поперёк горнила, углом вниз
    for s, n in ((1,'l'), (-1,'r')):
        part(f'rib_{n}{k}','torso',(6*s,y,-12.5),(0,0,0.24*s),[m(s,'plate',-6,-1,-1,7,2,2), m(s,'bone',-7,-0.5,-0.5,1,1,1)])
# ---------- трубы: обломанные, разной высоты ----------
for name, x, z, h, rx, rz, w in (('stack_l',11,12,14,-0.65,0.35,7), ('stack_r',-11,12,9,-0.7,-0.4,7), ('stack_m',-2,14,15,-0.75,-0.05,5)):
    part(name,'torso',(x,-30,z),(rx,0,rz),[c('hide',-w/2,-h,-w/2,w,h+2,w), c('trim',-w/2-0.5,-h*0.6,-w/2-0.5,w+1,2,w+1),
        c('plate',-w/2-0.5,-h-3,-w/2-0.5,2,4,w+1), c('plate',w/2-1.5,-h-2,-w/2-0.5,2,3,w+1), c('plate',-w/2+1,-h-1,w/2-1,w-2,2,2),
        c('mouth',-w/2+1.5,-h-0.5,-w/2+1,w-3,1,w-2)])
# ---------- голова: маленькая, утоплена между плечами, щель вместо лица ----------
part('head','torso',(0,-27,-16),(-0.12,0,0),[
    c('plate',-5,-11,-8,10,10,10), c('hide',-5.5,-13,-6,11,3,9), c('trim',-6,-8,-9,12,2,11),
    c('hide',-1,-8,-9,2,9,2),
    c('plate',-8,-5,-9,2,7,6), c('plate',6,-5,-9,2,7,6),
    # глаза: сидят в нише между бровью, носом и скулами; внешний край выше, взгляд злой
    m(1,'eye',0.8,-5.5,-8.8,5,3,1), m(-1,'eye',0.8,-5.5,-8.8,5,3,1), m(1,'eye',3.5,-7,-8.8,2.5,2,1), m(-1,'eye',3.5,-7,-8.8,2.5,2,1),
    c('hide',-3,-1,-8,6,4,5), c('plate',-1.5,2,-8,3,3,3),
    c('plate',-1,-16,-8,2,6,8),
    c('hide',-4,-2,-1,8,7,12)])   # шея: уходит в грудь, при повороте головы щели нет
for s, n in ((1,'l'), (-1,'r')):                              # длинные рога: в стороны, потом вверх и вперёд
    part(f'horn_{n}','head',(5*s,-10,-2),(0,0.35*s,-0.28*s),[m(s,'plate',-1,-2.5,-3,9,5,6)])
    part(f'horn_{n}2',f'horn_{n}',(7*s,0,0),(0,-0.1*s,-0.6*s),[m(s,'bone',-1,-2,-2,10,4,4), m(s,'trim',1,-2.5,-2.5,2,5,5)])
    part(f'horn_{n}3',f'horn_{n}2',(8*s,0,0),(0,-0.45*s,-0.65*s),[m(s,'bone',-1,-1.5,-1.5,10,3,3)])
    part(f'horn_{n}4',f'horn_{n}3',(8*s,0,0),(0,-0.2*s,-0.1*s),[m(s,'bone',0,-1,-1,6,2,2), m(s,'bone',6,-0.5,-0.5,3,1,1)])
# ---------- плечи: слоёные плиты и острые шипы ----------
for s, n in ((1,'left'), (-1,'right')):
    pa = f'{n}_pauldron'
    part(pa,'torso',(28*s,-23,1),(0,0,0.24*s),[
        c('plate',-8,-7,-10,16,11,20), c('trim',-9,2,-11,18,2,22), m(s,'plate',-4,-11,-8,12,5,16), m(s,'hide',0,-14,-6,9,4,12),
        m(s,'plate',5,-1,-9,6,8,18), m(s,'trim',5,6,-9.5,7,1,19), c('mouth',-3,-3,-10.5,6,1,1)])
    for k, (x, y, z, rz, rx, w, h) in enumerate(((7,-11,-3,0.65,-0.15,5,17), (0,-12,4,0.2,-0.35,5,13), (10,-4,6,1.15,0.1,4,12))):
        spike(f'{n}_spike{k}', pa, (x*s,y,z), (rx,0,rz*s), w, h)
# ---------- правая рука: длинная, с тяжёлым молотом-наковальней ----------
part('right_arm','right_pauldron',(-1,4,0),(-0.2,0,0.3),[c('hide',-3.5,0,-3.5,7,16,7), c('trim',-4.5,8,-4.5,9,2,9)])
part('right_forearm','right_arm',(0,15,0),(-0.45,0,-0.08),[c('plate',-5,-2,-5,10,16,10), c('plate',-6,6,-6,12,9,12), c('trim',-6.5,12,-6.5,13,2,13), c('mouth',-6.5,7,-1,1,5,1)])
spike('right_elbow','right_forearm',(0,0,4),(-1.9,0,0),5,13)
part('hammer','right_forearm',(0,16,0),(0.65,0,-0.08),[
    c('hide',-3,-2,-3,6,9,6), c('chain',-3.5,-1,-3.5,7,1,7), c('chain',-3.5,2,-3.5,7,1,7), c('trim',-4.5,5,-4.5,9,2,9),
    c('plate',-8,4,-10,16,17,20), c('trim',-9,10,-10.5,18,2,21),               # центральный блок и пояс
    c('plate',-11,2,-18,22,21,8), c('trim',-12,1,-19,24,2,10), c('trim',-12,21,-19,24,2,10),     # передний боёк
    c('plate',-11,2,10,22,21,8), c('trim',-12,1,9,24,2,10), c('trim',-12,21,9,24,2,10),         # задний боёк
    c('core',-6,7,-19.5,12,11,1), c('mouth',-7,6,-19,14,1,1), c('mouth',-7,18,-19,14,1,1),
    c('core',-6,7,18.5,12,11,1), c('mouth',-7,6,18,14,1,1), c('mouth',-7,18,18,14,1,1),
    c('mouth',-8.5,12,-10,1,3,20), c('mouth',7.5,12,-10,1,3,20),               # лава в швах по бокам
    c('bone',-11,3,-17,2,2,2), c('bone',9,3,-17,2,2,2), c('bone',-11,20,-17,2,2,2), c('bone',9,20,-17,2,2,2),
    c('horntip',-9,-1,-12,4,6,4), c('horntip',5,-1,-12,4,6,4), c('horntip',-9,-1,8,4,6,4), c('horntip',5,-1,8,4,6,4),
    c('bone',-7.5,-5,-11,1,5,1), c('bone',6.5,-5,-11,1,5,1)])
# ---------- левая рука: цепной крюк-захват ----------
part('left_arm','left_pauldron',(1,4,0),(-0.1,0,-0.3),[c('hide',-3.5,0,-3.5,7,16,7), c('trim',-4.5,8,-4.5,9,2,9)])
part('left_forearm','left_arm',(0,15,0),(-0.4,0,0.08),[c('plate',-5,-2,-5,10,16,10), c('plate',-6,7,-6,12,8,12), c('trim',-6.5,12,-6.5,13,2,13), c('mouth',5.5,8,-1,1,5,1)])
spike('left_elbow','left_forearm',(0,0,4),(-1.9,0,0),5,13)
# клешня висит на цепи: два звена от запястья, при броске летит отдельно
chain('claw_chain','left_forearm',(0,15,0),(0.05,0,0),2)
part('claw_base','claw_chain_1',(0,6.5,0),(0.15,0,0),[c('hide',-6,0,-5,12,5,10), c('trim',-7,1,-6,14,2,12)])
for k, (x, z, rx, rz) in enumerate(((-5,-4,-0.45,0.4), (5,-4,-0.45,-0.4), (0,5,0.55,0))):
    part(f'claw{k}','claw_base',(x,3,z),(rx,0,rz),[c('plate',-2,0,-2,4,9,4)])
    part(f'claw{k}b',f'claw{k}',(0,8,0),(-rx*1.3,0,-rz*1.2),[c('horntip',-1.5,0,-1.5,3,8,3)])
    part(f'claw{k}c',f'claw{k}b',(0,7,0),(-rx*1.2,0,-rz),[c('bone',-0.5,0,-0.5,1,6,1)])
# два звена для настоящей цепи хука: рендерер рисует их вдоль цепи (далеко за кадром, на модели не видны)
part('hook_link_a','root',(0,-400,0),(0,0,0),[c('chain',-3.5,0,-1,2,9,2), c('chain',1.5,0,-1,2,9,2), c('chain',-1.5,0,-1,3,2,2), c('chain',-1.5,7,-1,3,2,2)])
part('hook_link_b','root',(0,-400,0),(0,0,0),[c('chain',-1,0,-3.5,2,9,2), c('chain',-1,0,1.5,2,9,2), c('chain',-1,0,-1.5,2,2,3), c('chain',-1,7,-1.5,2,2,3)])
chain('hip_chain','hips',(-10,2,-9),(-0.1,0,0.2),3)

F = 0.72
def snap(v): return math.floor(v*F*2 + 0.5) / 2
for i,(n,par,piv,rot,cs) in enumerate(PARTS):
    piv = (piv[0]*F, 24 + (piv[1]-24)*F, piv[2]*F) if par == 'root' else tuple(v*F for v in piv)
    PARTS[i] = (n, par, piv, rot, [(mt, snap(x), snap(y), snap(z), max(1, math.ceil(w*F-0.25)), max(1, math.ceil(h*F-0.25)), max(1, math.ceil(d*F-0.25)), side)
                                   for mt,x,y,z,w,h,d,side in cs])

# ---------- подошвы ровно на уровне земли ----------
def _rot(a, b, g):
    ca,sa,cb,sb,cg,sg = math.cos(a),math.sin(a),math.cos(b),math.sin(b),math.cos(g),math.sin(g)
    return np.array([[cg*cb, cg*sb*sa-sg*ca, cg*sb*ca+sg*sa],[sg*cb, sg*sb*sa+cg*ca, sg*sb*ca-cg*sa],[-sb, cb*sa, cb*ca]])
def lowest():
    w = {'root': (np.eye(3), np.zeros(3))}; low = -1e9
    for n,par,piv,rot,cs in PARTS:
        R,t = w[par]; w[n] = (R @ _rot(*rot), R @ np.array(piv,float) + t); R,t = w[n]
        for cu in cs:
            for i in (0,1):
                for j in (0,1):
                    for k in (0,1):
                        low = max(low, (R @ np.array([cu[1]+i*cu[4], cu[2]+j*cu[5], cu[3]+k*cu[6]], float) + t)[1])
    return low
shift = 24 - lowest()
for i,(n,par,piv,rot,cs) in enumerate(PARTS):
    if par == 'root': PARTS[i] = (n, par, (piv[0], round(piv[1]+shift, 2), piv[2]), rot, cs)

# ---------- текстуры: тот же художник, что у дракона, другие цвета ----------
tex = Image.new('RGBA', (TW,TH)); glow = Image.new('RGBA', (TW,TH))
dragon_src = open('tools/gen_model.py').read()
exec(dragon_src[dragon_src.index('GLOWING = {'):dragon_src.index('def membrane(')])
RAMP = {
    'hide':   [(16,12,15),(25,20,24),(37,29,33),(54,42,44)],
    'plate':  [(30,27,36),(50,45,57),(74,66,80),(112,100,112)],
    'trim':   [(38,22,22),(62,34,28),(92,50,36),(134,78,50)],          # ржавое железо вместо оранжевых полос
    'bone':   [(80,68,70),(124,110,106),(168,154,140),(210,198,178)],  # кость как у дракона, но в копоти
    'horntip':[(34,26,30),(54,42,44),(82,64,60),(122,98,86)],
    'chain':  [(32,30,36),(54,50,58),(80,74,80),(116,106,108)],
    'core':   [(120,16,6),(206,46,6),(255,108,16),(255,204,96)],
    'eye':    [(196,48,6),(255,96,12),(255,150,36),(255,224,140)],
    'mouth':  [(92,10,6),(168,30,6),(236,74,10),(255,160,46)],
}
dragon_paint = paint
def paint(mat,x,y,w,h):
    if mat == 'eye': return RAMP['eye'][3 if 0 < x < w-1 and y == h//2 else 2], True
    if mat == 'chain': return RAMP[mat][3 if (x == 0 and y == 0) else 2 if x == 0 or y == 0 else 1], False
    return dragon_paint(mat,x,y,w,h)

def size(cu): return tuple(max(0,int(math.ceil(v))) for v in cu[4:7])
cubes = [(pi,ci,cu) for pi,p in enumerate(PARTS) for ci,cu in enumerate(p[4])]
UV = {}; sx = sy = row = 0
for pi,ci,cu in sorted(cubes, key=lambda e:-(size(e[2])[1]+size(e[2])[2])):
    w,h,d = size(cu); fw,fh = 2*(w+d), d+h
    if sx+fw > TW: sx, sy, row = 0, sy+row+1, 0
    assert sy+fh <= TH, 'текстура переполнена'
    UV[pi,ci] = (sx,sy); sx += fw+1; row = max(row,fh)
def faces_uv(u,v,w,h,d):
    return {'up':(u+d,v,w,d), 'down':(u+d+w,v,w,d), 'west':(u,v+d,d,h), 'north':(u+d,v+d,w,h), 'east':(u+d+w,v+d,d,h), 'south':(u+2*d+w,v+d,w,h)}
for pi,ci,cu in cubes:
    w,h,d = size(cu); u,v = UV[pi,ci]
    for fx,fy,fw,fh in faces_uv(u,v,w,h,d).values():
        crack = set()
        if cu[0] in ('plate','hide') and fw >= 9 and fh >= 7 and random.random() < 0.28:
            cx, cy = random.randint(2,fw-3), fh-1
            while cy > random.randint(0, fh//2):
                crack.add((cx,cy)); cy -= 1
                if random.random() < 0.5: cx = max(1,min(fw-2,cx+random.choice((-1,1)))); crack.add((cx,cy+1))
        for x in range(fw):
            for y in range(fh):
                col,g = paint(cu[0],x,y,fw,fh)
                if (x,y) in crack: col, g = RAMP['mouth'][3 if y > fh-3 else 2], True
                tex.putpixel((fx+x,fy+y), col+(255,))
                if g: glow.putpixel((fx+x,fy+y), col+(255,))
print('boxes', len(cubes), '| texture rows', sy+row, 'of', TH)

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
APPLY = '--apply' in sys.argv
sys.argv = [x for x in sys.argv if x != '--apply']

# ---------- рендер с буфером глубины ----------
RENDERER = "def rot_matrix(a, b, g):\n    ca,sa,cb,sb,cg,sg = math.cos(a),math.sin(a),math.cos(b),math.sin(b),math.cos(g),math.sin(g)\n    return np.array([[cg*cb, cg*sb*sa-sg*ca, cg*sb*ca+sg*sa],[sg*cb, sg*sb*sa+cg*ca, sg*sb*ca-cg*sa],[-sb, cb*sa, cb*ca]])\nWORLD = {'root': (np.eye(3), np.zeros(3))}\ndef world(n):\n    if n not in WORLD:\n        p = PARTS[P[n]]; R, t = world(p[1])\n        WORLD[n] = (R @ rot_matrix(*p[3]), R @ np.array(p[2], float) + t)\n    return WORLD[n]\nTEX = np.array(tex); GLOW = np.array(glow)\nfaces = []\nfor pi, ci, cu in cubes:\n    R, t = world(PARTS[pi][0])\n    _, x, y, z = cu[:4]; w, h, d = size(cu); u, v = UV[pi, ci]\n    g = ci % 7 * 0.015\n    x, y, z = x-g, y-g, z-g; W_, H_, D_ = w+2*g, h+2*g, d+2*g\n    F = {'north':((x,y,z),(W_,0,0),(0,H_,0),(0,0,-1)), 'south':((x+W_,y,z+D_),(-W_,0,0),(0,H_,0),(0,0,1)), 'west':((x,y,z+D_),(0,0,-D_),(0,H_,0),(-1,0,0)),\n         'east':((x+W_,y,z),(0,0,D_),(0,H_,0),(1,0,0)), 'up':((x,y,z+D_),(W_,0,0),(0,0,-D_),(0,-1,0)), 'down':((x,y+H_,z),(W_,0,0),(0,0,D_),(0,1,0))}\n    for name, rect in faces_uv(u, v, w, h, d).items():\n        o, du, dv, nrm = F[name]\n        faces.append((R @ o + t, R @ du, R @ dv, R @ nrm, rect))\n\ndef render(yaw, elev, W, H, k, center_y):\n    S = 2; W2, H2 = W*S, H*S\n    cy, sy_, ce, se = math.cos(yaw), math.sin(yaw), math.cos(elev), math.sin(elev)\n    V = np.array([[1,0,0],[0,ce,-se],[0,se,ce]]) @ np.array([[cy,0,sy_],[0,1,0],[-sy_,0,cy]])\n    M = np.diag([-1,-1,1]) @ np.eye(3)\n    color = np.zeros((H2, W2, 3), np.float32); depth = np.full((H2, W2), 1e9); lit = np.zeros((H2, W2, 3), np.float32)\n    yy = np.linspace(0, 1, H2)[:, None]\n    color[:] = (np.array([22,14,20]) * (1-yy) + np.array([70,28,18]) * yy)[:, None, :]\n    def view(p, point=True):\n        if point: p = p - np.array([0, center_y, 0])\n        q = np.array([-p[0], -p[1], p[2]])                      # y вверх, x как в игре\n        return np.array([cy*q[0] - sy_*q[2], q[1], sy_*q[0] + cy*q[2]])\n    def tilt(q):                                               # камера смотрит со стороны -z, чуть сверху\n        return np.array([q[0], ce*q[1] + se*q[2], ce*q[2] - se*q[1]])\n    for o, du, dv, nrm, (fx, fy, fw, fh) in faces:\n        n = tilt(view(nrm, False))\n        if n[2] >= 0: continue\n        O = tilt(view(o)); A = tilt(view(du, False)); B = tilt(view(dv, False))\n        o2 = np.array([W2/2 + O[0]*k*S, H2/2 - O[1]*k*S])\n        m = np.array([[A[0]*k*S, B[0]*k*S], [-A[1]*k*S, -B[1]*k*S]])\n        if abs(np.linalg.det(m)) < 1e-6: continue\n        corners = np.array([o2, o2+m[:,0], o2+m[:,1], o2+m[:,0]+m[:,1]])\n        x0, y0 = np.maximum(np.floor(corners.min(0)).astype(int), 0)\n        x1, y1 = np.minimum(np.ceil(corners.max(0)).astype(int), (W2-1, H2-1))\n        if x1 < x0 or y1 < y0: continue\n        gx, gy = np.meshgrid(np.arange(x0, x1+1)+0.5, np.arange(y0, y1+1)+0.5)\n        inv = np.linalg.inv(m)\n        a = inv[0,0]*(gx-o2[0]) + inv[0,1]*(gy-o2[1]); b = inv[1,0]*(gx-o2[0]) + inv[1,1]*(gy-o2[1])\n        z = O[2] + a*A[2] + b*B[2]\n        sub = depth[y0:y1+1, x0:x1+1]\n        mask = (a >= 0) & (a <= 1) & (b >= 0) & (b <= 1) & (z < sub)\n        mask &= TEX[fy + np.clip((b*fh).astype(int), 0, fh-1), fx + np.clip((a*fw).astype(int), 0, fw-1), 3] > 0\n        if not mask.any(): continue\n        tx = fx + np.minimum((a[mask]*fw).astype(int), fw-1); ty = fy + np.minimum((b[mask]*fh).astype(int), fh-1)\n        texel = TEX[ty, tx, :3].astype(np.float32); isglow = GLOW[ty, tx, 3] > 0\n        # свет: сверху-слева, плюс тёплая подсветка снизу, как от лавы\n        top = max(0, n @ np.array([0.35, 0.72, -0.6])); under = max(0, -nrm[1]*0 + (-n[1]))\n        light = np.array([0.55, 0.53, 0.58]) + top*np.array([0.62, 0.58, 0.55]) + under*np.array([0.35, 0.12, 0.0])\n        shaded = np.where(isglow[:, None], texel, np.clip(texel*light, 0, 255))\n        sub[mask] = z[mask]\n        color[y0:y1+1, x0:x1+1][mask] = shaded\n        lit[y0:y1+1, x0:x1+1][mask] = np.where(isglow[:, None], texel, 0)\n    img = Image.fromarray(color.astype(np.uint8)).resize((W, H), Image.LANCZOS)\n    halo = np.array(Image.fromarray(lit.astype(np.uint8)).resize((W, H), Image.BILINEAR).filter(ImageFilter.GaussianBlur(7)), np.float32)\n    return Image.fromarray(np.clip(np.array(img, np.float32) + halo*0.4, 0, 255).astype(np.uint8))\n\n"
P = {p[0]: i for i, p in enumerate(PARTS)}
exec(RENDERER)

def scaled(fs):                       # игровой масштаб вокруг уровня земли
    g = np.array([0,24,0])
    return [((o-g)*SCALE+g, du*SCALE, dv*SCALE, n, r) for o,du,dv,n,r in fs]
faces = scaled(faces)
mine = (faces, TEX, GLOW)

def points(fs): return np.array([o + a*du + b*dv for o,du,dv,_,_ in fs for a in (0,1) for b in (0,1)])
def frame(fs, yaw):
    q = points(fs); sx = -q[:,0]*math.cos(yaw) - q[:,2]*math.sin(yaw)
    return sx.min(), sx.max(), q[:,1].min(), q[:,1].max()
def shot(model, yaw, elev, W, H, k=None, mid=None):
    global faces, TEX, GLOW
    faces, TEX, GLOW = model
    a,b,lo,hi = frame(faces, yaw)
    k = k or min((W-50)/(2*max(-a,b)), (H-90)/(hi-lo))
    return render(yaw, elev, W, H, k, (lo+hi)/2 if mid is None else mid)

a,b,lo,hi = frame(mine[0], 0.4)
print('height', round((hi-lo)/16,1), 'blocks, width', round(points(mine[0])[:,0].ptp()/16 if hasattr(np.ndarray,'ptp') else np.ptp(points(mine[0])[:,0])/16,1))
if len(sys.argv) > 1:
    sheet = Image.new('RGB', (2200,1300))
    sheet.paste(shot(mine, math.radians(26), -0.03, 1400, 1300), (0,0))
    sheet.paste(shot(mine, 0, 0.05, 800, 650), (1400,0))
    sheet.paste(shot(mine, math.radians(145), 0.25, 800, 650), (1400,650))
    sheet.save(sys.argv[1])
if len(sys.argv) > 2:
    D = {}; real, sys.argv = sys.argv, ['x']; exec(dragon_src, D); sys.argv = real
    keep = (PARTS[:], dict(P), cubes, UV, tex, glow)
    PARTS[:] = D['PARTS']; P.clear(); P.update({p[0]:i for i,p in enumerate(PARTS)})
    cubes = [(pi,ci,cu) for pi,p in enumerate(PARTS) for ci,cu in enumerate(p[4])]
    UV, tex, glow = D['UV'], D['tex'], D['glow']
    exec(RENDERER)
    dragon = (scaled(faces), TEX, GLOW)
    yaw = math.radians(32); W, H = 1100, 1000
    spans = [frame(x[0], yaw) for x in (dragon, mine)]
    k = min(min((W-40)/(2*max(-s[0], s[1])) for s in spans), (H-120)/(max(s[3] for s in spans) - min(s[2] for s in spans)))
    mid = (min(s[2] for s in spans) + max(s[3] for s in spans))/2
    out = Image.new('RGB', (W*2,H))
    for n,model in enumerate((dragon, mine)): out.paste(shot(model, yaw, 0.08, W, H, k, mid), (W*n,0))
    d = ImageDraw.Draw(out); font = ImageFont.load_default(size=40)
    for n,text in enumerate(('Dragon (in game now)', 'Architect (new)')): d.text((W*n+30,24), text, fill=(240,230,220), font=font)
    d.line((W,0,W,H), fill=(120,90,80), width=3)
    out.save(sys.argv[2])
