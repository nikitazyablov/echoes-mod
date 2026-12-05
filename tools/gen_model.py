"""Модель и текстуры дракона. Запуск из корня:
    python3 tools/gen_model.py preview.png     только рендер, мод не меняется
    python3 tools/gen_model.py --apply         записать текстуры и геометрию в мод
Анимации живут в EchoModel.setupAnim и не перезаписываются: имена и опорные точки костей должны сохраняться."""
import math, random, sys
from PIL import Image, ImageDraw
random.seed(11)
TW = TH = 256
PARTS = []   # (name, parent, pivot, rot(pitch,yaw,roll), cubes)

def part(name, parent, pivot, rot=(0,0,0), cubes=()):
    PARTS.append((name, parent, pivot, rot, list(cubes)))

def c(mat, x, y, z, w, h, d, side=1):
    return (mat, x, y, z, w, h, d, side)

# ---------- туловище (y вниз, перёд = -z, земля y=24) ----------
body = [c('hide',-7,-6,-11,14,13,11),               # грудь
        c('hide',-5,-4,0,10,9,8),                   # талия
        c('hide',-6,-5,8,12,11,8),                  # таз
        c('plate',-8,-8,-12,16,4,10),               # спинной щит
        c('plate',-5,-8,-2,10,4,8), c('plate',-7,-7,7,14,4,9),
        c('belly',-5,7,-10,10,2,9), c('belly',-4,5,0,8,2,8), c('belly',-5,6,8,10,2,7),
        c('frame',-4,-2,-13,8,9,2), c('core',-2,0,-14,4,4,1), c('core',-1,-1,-14,2,1,1), c('core',-1,4,-14,2,1,1),
        c('bone',-5,-2,-13.5,2,2,1), c('bone',3,-2,-13.5,2,2,1), c('bone',-5,4,-13.5,2,2,1), c('bone',3,4,-13.5,2,2,1)]
for x in (-12,5):                                   # наплечники и набедренники
    body += [c('plate',x,-9,-11,7,6,10), c('trim',x-0.5,-4,-11.5,8,2,11)]
for x in (-9,5):
    body += [c('plate',x,-5,8,4,7,8), c('trim',x-0.5,1,7.5,5,2,9)]
part('body','root',(0,2,0),(0,0,0),body)
for i,(s,) in enumerate([(-1,),(1,)]):              # рога на плечах
    part(f'spike_{i}','body',(9*s,-9,-7),(-0.25,0,0.55*s),[c('plate',-2,-4,-2,4,4,4), c('bone',-1.5,-8,-1.5,3,4,3), c('bone',-1,-11,-0.5,2,3,2)])
for i,(z,h) in enumerate([(-8,8),(-1,6),(5,5),(11,4)]):   # гребень из пластин с кристаллом внутри
    part(f'fin{i}','body',(0,-7,z),(-0.55,0,0),[c('plate',-1.5,-h,-2,3,h,5), c('bone',-0.5,-h-2,0,1,2,2), c('crystal',-0.5,-h+1,-3,1,h-1,1)])
# ---------- шея и голова ----------
part('neck','body',(0,-2,-10),(-0.55,0,0),[c('hide',-4,-3.5,-9,8,8,10), c('plate',-4.5,-5,-7,9,3,6), c('belly',-3,4,-8,6,1.5,8), c('bone',-0.5,-6.5,-5,1,2,2)])
part('neck2','neck',(0,0,-8),(0.25,0,0),[c('hide',-3.5,-3,-7,7,7,8), c('plate',-4,-4.5,-6,8,3,5), c('belly',-2.5,3.5,-6,5,1.5,6), c('bone',-0.5,-6,-4,1,2,2)])
head = [c('hide',-6,-5,-9,12,8,10),                 # череп
        c('plate',-6.5,-7,-9,13,3,9),               # лоб
        c('plate',-7,-6,-10,5,2,4), c('plate',2,-6,-10,5,2,4),    # надбровья
        c('hide',-4,-3,-16,8,5,7),                  # морда
        c('plate',-3,-4,-15,6,2,7), c('plate',-4.5,-3.5,-17,9,3,3),
        c('bone',-1,-6,-16,2,3,2), c('bone',-1,-5,-12,2,2,2),
        c('eye',-6.5,-4,-8,1,2,3), c('eye',5.5,-4,-8,1,2,3), c('eye',-5,-4,-9.5,2,2,1), c('eye',3,-4,-9.5,2,2,1),
        c('core',-1,-8,-7,2,1,2),
        c('mouth',-3,2,-15,6,1,11)]
for x in (-4,3):
    for z in (-16,-13,-10): head.append(c('bone',x,2,z,1,2,1))
head += [c('bone',-2,2,-17,1,3,1), c('bone',1,2,-17,1,3,1)]
for x in (-8,6): head += [c('plate',x,-2,-6,2,5,6), c('trim',x,3,-5,2,1,4)]     # щёки
part('head','neck2',(0,0,-6),(0.35,0,0),head)
for s,n in ((1,'l'),(-1,'r')):                      # бараньи рога из трёх колен
    part(f'horn_{n}','head',(5*s,-5,-3),(0.45,0.5*s,0),[c('plate',-2.5,-2.5,-1,5,5,4), c('bone',-2,-2,3,4,4,7)])
    part(f'horn_{n}2',f'horn_{n}',(0,0,9),(0.5,-0.15*s,0),[c('bone',-1.5,-1.5,0,3,3,7)])
    part(f'horn_{n}3',f'horn_{n}2',(0,0,6),(0.65,-0.2*s,0),[c('horntip',-1,-1,0,2,2,6)])
    part(f'brow_{n}','head',(3*s,-7,-4),(0.9,0.15*s,0),[c('bone',-1,-1,0,2,2,6)])
    part(f'tusk_{n}','head',(7*s,2,-4),(0.35,0.35*s,0),[c('bone',-1,-1,-6,2,2,6), c('horntip',-0.5,-0.5,-9,1,1,3)])
jaw = [c('hide',-4.5,0,-12,9,3,12), c('plate',-5,1,-8,10,3,7), c('plate',-3.5,1,-15,7,3,4), c('mouth',-3,-0.8,-11,6,1,10),
       c('bone',-1,4,-14,2,3,2), c('bone',-1,4,-9,2,2,2)]
for x in (-4,3):
    for z in (-12,-9,-6): jaw.append(c('bone',x,-2,z,1,2,1))
jaw += [c('bone',-3,-3,-15,1,4,1), c('bone',2,-3,-15,1,4,1)]
part('jaw','head',(0,3,-1),(0.45,0,0),jaw)
# ---------- крылья ----------
for s,n in ((1,'left'),(-1,'right')):
    def m(mat,x,y,z,w,h,d,s=s): return c(mat, x if s>0 else -x-w, y,z,w,h,d,s)
    part(f'{n}_wing','body',(5*s,-6,-4),(0,-0.25*s,-0.5*s),
         [m('hide',0,-2.5,-2.5,13,5,5), m('plate',2,-4,-3,9,3,6), m('hide',13,-2,-2,13,4,4), m('membrane0',1,1,0,25,24,0)])
    part(f'{n}_wingtip',f'{n}_wing',(26*s,0,0),(0,-0.15*s,0.62*s),
         [m('plate',-3,-3,-3,6,6,6), m('core',-1,-1,-3.5,2,2,1), m('hide',3,-1.5,-1.5,14,3,3), m('hide',17,-1,-1,13,2,2),
          m('membrane1',0,1,0.8,32,27,0), m('bone',-1,-7,-1,2,4,2), m('bone',30,-1,-1,4,2,2), m('horntip',34,-0.5,-0.5,3,1,1)])
    for k,(x,ang,ln) in enumerate([(2,1.25,24),(4,0.85,28),(6,0.45,30)]):
        part(f'{n}_finger{k}',f'{n}_wingtip',(x*s,0,-0.6),(0,0,ang*s),[m('hide',0,-1,-0.5,ln//2,2,1), m('hide',ln//2,-0.5,-0.5,ln-ln//2,1,1), m('bone',ln,-0.5,-0.5,3,1,1)])
# ---------- передние лапы ----------
    part(f'{n}_arm','body',(7*s,1,-8),(0.25,0,-0.45*s),[c('hide',-2.5,0,-3,5,9,6), c('plate',-3.5,-1,-4,7,5,8)])
    part(f'{n}_forearm',f'{n}_arm',(0,8,0),(-1.0,0,0.2*s),[c('hide',-2,0,-2.5,4,9,5), c('plate',-3,2,-3.5,6,6,7), c('trim',-3.5,7,-4,7,2,8), c('bone',-1,0,3,2,3,3)]+[c('crystal',2.5*s-0.5,3,-1,1,4,2)])
    part(f'{n}_hand',f'{n}_forearm',(0,9,0),(0.2,0,0),[c('plate',-3.5,0,-3.5,7,3,6)])
    for k,x in enumerate((-2.5,0,2.5)):
        part(f'{n}_claw{k}',f'{n}_hand',(x,2,-2),(-0.5,0,-x*0.1),[c('bone',-1,0,-1.5,2,4,2)])
        part(f'{n}_claw{k}b',f'{n}_claw{k}',(0,4,0),(-0.6,0,0),[c('horntip',-0.5,0,-1,1,3,1)])
# ---------- задние лапы ----------
    part(f'{n}_leg','body',(6*s,2,11),(-0.45,0,-0.15*s),[c('hide',-3,0,-3.5,6,10,7), c('plate',-3.5,0,-4.5,7,6,9)])
    part(f'{n}_shin',f'{n}_leg',(0,9,0),(1.05,0,0),[c('hide',-2,0,-2,4,9,4), c('plate',-2.5,3,-3,5,5,5), c('bone',-1,1,2,2,2,3)])
    part(f'{n}_foot',f'{n}_shin',(0,9,0),(-0.5,0,0),[c('plate',-3,0,-4,6,3,7)]+[c('bone',x,1,-7,1,2,3) for x in (-3,-0.5,2)])
# ---------- хвост ----------
parent, piv = 'body', (0,-1,15)
for i,(w,rx) in enumerate([(7,-0.35),(6,0.05),(5,0.2),(4,0.3),(3,0.3)]):
    part(f'tail{i+1}',parent,piv,(rx,0,0),[c('hide',-w/2,-w/2,0,w,w,10), c('plate',-w/2-0.5,-w/2-1.5,1,w+1,3,6),
        c('belly',-w/2+1,w/2,1,w-2,1,8), c('bone',-0.5,-w/2-3,3,1,2,2)])
    parent, piv = f'tail{i+1}', (0,0,9)
part('tail_gem','tail5',(0,0,9),(0,0,0),[c('plate',-2.5,-2.5,0,5,5,5), c('crystal',-1.5,-1.5,5,3,3,6), c('crystal',-0.5,-0.5,11,1,1,3),
    c('bone',-6,-1,1,4,2,3), c('bone',2,-1,1,4,2,3), c('bone',-1,-6,1,2,4,3), c('bone',-1,2,1,2,4,3)])

# ---------- текстуры: крупные пиксели, свет сверху слева ----------
tex = Image.new('RGBA',(TW,TH)); glow = Image.new('RGBA',(TW,TH))
RAMP = {   # от тени к свету
    'hide':   [(18,13,28),(28,20,42),(40,29,60),(56,42,80)],
    'plate':  [(30,22,44),(54,40,76),(76,58,104),(112,90,142)],
    'trim':   [(66,30,84),(104,52,128),(142,82,170),(196,136,214)],
    'belly':  [(56,42,66),(92,72,98),(122,100,122),(156,134,150)],
    'bone':   [(104,86,92),(160,142,134),(204,190,170),(236,228,206)],
    'horntip':[(34,24,46),(58,40,72),(92,66,108),(140,110,152)],
    'frame':  [(20,14,30),(44,32,62),(70,54,96),(104,84,132)],
    'core':   [(120,34,150),(200,64,214),(242,132,240),(255,228,255)],
    'eye':    [(150,40,190),(226,82,232),(255,170,250),(255,240,255)],
    'crystal':[(42,100,148),(60,176,204),(130,230,234),(230,255,255)],
    'mouth':  [(58,10,54),(104,18,88),(150,30,118),(255,128,208)],
}
GLOWING = {'core','eye','crystal','mouth'}
def clamp4(i): return max(0,min(3,i))
def paint(mat,x,y,w,h):
    r = random.random()
    if mat=='hide':                       # чешуя внахлёст
        row = y//3; xx = (x + (2 if row%2 else 0))%4
        i = ((2,2,1,0),(2,1,1,0),(0,1,1,0))[y%3][xx] if (w>2 and h>2) else 1
        if r<0.04: i += 1
    elif mat in ('plate','trim','frame'):  # пластина с фаской и сколами
        i = 1
        if x==0 or y==0: i = 2
        if y==0 and x<w-1 and w>3: i = 3 if r<0.5 else 2
        if x==w-1 or y==h-1: i = 0
        if w>4 and h>4 and (x==2 or y==2) and 2<=x<w-2 and 2<=y<h-2: i = 0   # желобок
        elif 0<x<w-1 and 0<y<h-1:
            if r<0.10: i = 2
            elif r<0.15: i = 0
    elif mat=='belly':
        i = 0 if y%3==2 else (2 if y%3==0 else 1)
        if x in (0,w-1): i = clamp4(i-1)
    elif mat in ('bone','horntip'):        # кольца роста вдоль длинной стороны
        along = x if w>=h else y; across = y if w>=h else x
        i = 2 if across==0 else 1
        if along%3==2: i -= 1
        if across==0 and along%3==0: i = 3
        if r<0.06: i -= 1
    elif mat in ('core','eye'):
        cx, cy = (w-1)/2, (h-1)/2
        d = (abs(x-cx)/max(1,w/2) + abs(y-cy)/max(1,h/2))
        i = 2 if d<1.0 else 1
        if x==int(cx) and y==int(cy): i = 3
        if (x,y)==(w-1,h-1) and w>1: i = 0
    elif mat=='crystal':
        i = 2 if (x+y//2)%3 else 3
        if y>h*0.65: i -= 1
        if x==w-1 and w>1: i -= 1
    elif mat=='mouth':                     # гладкая глотка без крапинок
        cx = (w-1)/2
        i = 2 if abs(x-cx)<1 else (1 if 0<x<w-1 else 0)
    else: raise ValueError(mat)
    return RAMP[mat][clamp4(int(i))], mat in GLOWING

def membrane(kind,w,h,side):
    """плотная тёмная перепонка с жилами и рваным краем"""
    img = {}
    ramp = [(28,14,42),(50,24,68),(70,34,92),(104,52,128)]
    scallop = [h-1-int(9*abs(math.sin((x+3)*math.pi/(w/3))))-random.randint(0,1) for x in range(w)]
    if kind==1: scallop = [int(v*(1-0.65*(x/w)**2)) for x,v in enumerate(scallop)]
    holes = [(random.randint(4,w-5), random.randint(10,max(11,h-9)), random.uniform(1,1.8)) for _ in range(3)]
    veins = [math.atan2(h, w*f) for f in (0.15,0.6,1.5,4.0)]
    def inside(x,y):
        if not (0<=x<w and 0<=y<=scallop[x]): return False
        if kind==1:
            lx = 26 + math.cos(0.62)*x - math.sin(0.62)*(y+1); ly = math.sin(0.62)*x + math.cos(0.62)*(y+1)
            if lx<25 and 1<=ly<=25: return False             # эту часть уже закрывает внутреннее крыло
        return not any((x-a)**2+(y-b)**2<r*r for a,b,r in holes)
    for x in range(w):
        for y in range(h):
            if not inside(x,y): continue
            t = y/h
            i = 2 if t<0.3 else 1
            if ((x//2 + y//3)%5)==0: i -= 1
            ang = math.atan2(y+1, x+1); dist = math.hypot(x,y)
            vein = any(abs(ang-v)*dist < 0.55 for v in veins) and dist>3
            if vein: i = 3
            if not inside(x,y+1) or not inside(x,y+2): i = 3
            col = ramp[clamp4(i)]
            lit = not inside(x,y+1) and (x%3==0)
            if lit: col = (206,70,200)
            img[(x if side>0 else w-1-x, y)] = (col, lit)
    return img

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
    mat,side = cu[0],cu[7]; w,h,d = size(cu); u,v = UV[pi,ci]
    if mat.startswith('membrane'):
        img = membrane(int(mat[-1]),w,h,side)
        for (x,y),(col,g) in img.items():
            for px in ((u+x,v+y), (u+w+w-1-x,v+y)):     # обе стороны совпадают
                tex.putpixel(px,col+(255,))
                if g: glow.putpixel(px,col+(255,))
        continue
    for fx,fy,fw,fh in faces_uv(u,v,w,h,d).values():
        for x in range(fw):
            for y in range(fh):
                col,g = paint(mat,x,y,fw,fh)
                tex.putpixel((fx+x,fy+y),col+(255,))
                if g: glow.putpixel((fx+x,fy+y),col+(255,))
APPLY = '--apply' in sys.argv
if APPLY:
    tex.save('src/main/resources/assets/echoes/textures/entity/echo.png')
    glow.save('src/main/resources/assets/echoes/textures/entity/echo_glow.png')
print('texture used rows', sy+row, 'of', TH, '| boxes', len(cubes))

# ---------- Java: меняется только геометрия, анимации остаются как есть ----------
def camel(n):
    a = n.split('_'); return a[0]+''.join(b[:1].upper()+b[1:] for b in a[1:])
def f(v): return f'{v:g}f'
build = []
for pi,(n,par,piv,rot,cs) in enumerate(PARTS):
    s = f'        PartDefinition {camel(n)} = {"root" if par=="root" else camel(par)}.addOrReplaceChild("{n}", CubeListBuilder.create()'
    for ci,cu in enumerate(cs):
        u,v = UV[pi,ci]; w,h,d = size(cu)
        s += f'\n                        .texOffs({u}, {v}).addBox({f(cu[1])}, {f(cu[2])}, {f(cu[3])}, {f(w)}, {f(h)}, {f(d)})'
    s += f',\n                PartPose.offsetAndRotation({", ".join(map(f,piv+rot))}));'
    build.append(s)
if APPLY:
    path = 'src/main/java/dev/echoes/client/EchoModel.java'
    src = open(path).read()
    a = src.index('        PartDefinition body = root.addOrReplaceChild')
    b = src.index('        return LayerDefinition.create(')
    end = src.index(';', b) + 1
    src = src[:a] + '\n'.join(build) + f'\n        return LayerDefinition.create(modelData, {TW}, {TH});' + src[end:]
    open(path,'w').write(src)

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
    im = Image.new('RGB',(W,H),(52,48,74)); dr = ImageDraw.Draw(im)
    for _,pts,col in sorted(out,key=lambda e:-e[0]): dr.polygon(pts,fill=col)
    return im
shots = [a for a in sys.argv[1:] if not a.startswith('--')]
if shots:
    sheet = Image.new('RGB',(2200,1200),(52,48,74))
    sheet.paste(render(math.radians(35),0.22,1100,600,9.0),(0,0))
    sheet.paste(render(0,0.08,1100,600,7.2),(1100,0))
    sheet.paste(render(math.radians(90),0.05,1100,600,8.6),(0,600))
    sheet.paste(render(math.radians(145),0.5,1100,600,7.4),(1100,600))
    sheet.save(shots[0])
p = info['neck']; info['neck'] = (p[0],p[1],p[2],(p[3][0]+0.35,p[3][1],p[3][2]),p[4])   # поза луча
mouth = apply(chain('head'),[0,4,-14])
print('mouth model coords', [round(v,1) for v in mouth])
