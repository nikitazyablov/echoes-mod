"""Генерирует объёмные детали нагрудника. Запуск из корня: python3 tools/gen_cuirass.py [preview.png]"""
import math, random, sys
from PIL import Image, ImageDraw
random.seed(21)
S = 1                      # пикселей текстуры на единицу модели
TW = TH = 64
CUBES = []                 # (bone, glow, mat, x,y,z, w,h,d, pivot, rot)

def box(bone, mat, x, y, z, w, h, d, pivot=(0,0,0), rot=(0,0,0)):
    if mat == 'neon': return                  # светящиеся полоски убраны
    CUBES.append((bone, mat in ('core','crystal'), mat, x, y, z, w, h, d, pivot, rot))

def mx(s,x,w): return x if s>0 else -x-w
def crystal(bone, x, y, z, w, h, roll=0, pitch=0):
    box(bone,'crystal', -w/2, -h, -w/2, w, h, w, (x,y,z), (pitch,0,roll))

# грудь: ядро ромбом, которое держат четыре костяных когтя
CY = 4.5
box('chest','core', -1, -1, -0.5, 2, 2, 1, (0,CY,-3.3), (0,0,math.pi/4))
for sx_ in (1,-1):
    for sy_ in (1,-1):
        box('chest','bone', -0.5, -1.25, -0.5, 1, 2, 1, (sx_*1.7, CY+sy_*1.7, -3.0), (0,0,-sx_*sy_*math.pi/4))

# костяной воротник
for s in (1,-1):
    box('chest','bone', -1.5, -0.5, -0.5, 3, 1, 1, (s*2.4, 0.0, -3.2), (0,0,-s*0.4))
    box('chest','bone', -0.5, -2, -0.5, 1, 2, 1, (s*3.9, -0.4, -2.4), (0,0,s*0.25))
crystal('chest', 1.5, 3, 3, 1, 3, 0.4, -0.65)
crystal('chest', -1.5, 3, 3, 1, 3, -0.4, -0.65)

# наплечники в виде драконьих голов, мордой наружу (левая рука x -1..3, правая -3..1)
for s,bone in ((1,'left'),(-1,'right')):
    box(bone,'plate', mx(s,-0.5,5), -3.8, -3.2, 5, 3, 6)          # череп
    box(bone,'plate', mx(s,4.5,2), -2.8, -2.4, 2, 2, 4)           # морда
    box(bone,'jaw',   mx(s,0.0,6), -0.8, -2.0, 6, 1, 3)           # нижняя челюсть
    for z in (-2.5, 1.1):
        box(bone,'bone', mx(s,5.4,1), -0.9, z, 1, 1, 1)           # клыки
    for z in (-3.5, 2.1):
        box(bone,'core', mx(s,2.6,1), -2.9, z, 1, 1, 1)           # глаза
        box(bone,'bone', mx(s,1.8,2), -3.9, z+0.1*(1 if z<0 else -1), 2, 1, 1)   # надбровье
    for z in (0.6,):                                              # рог
        box(bone,'bone', -1, -2.5, -1, 2, 3, 2, (s*1.4,-3.6,z), (0,0,s*0.35))
        box(bone,'bone', -0.5, -2.5, -0.5, 1, 3, 1, (s*2.2,-5.6,z), (0,0,s*0.9))

# ---- текстура ----
tex = Image.new('RGBA',(TW*S,TH*S),(0,0,0,0))
def jit(c,n=7):
    d = random.randint(-n,n); return tuple(max(0,min(255,v+d)) for v in c)
def mix(a,b,t): return tuple(int(x+(y-x)*t) for x,y in zip(a,b))
def ramp(cols,t):
    t = max(0,min(1,t))*(len(cols)-1); i = min(int(t),len(cols)-2)
    return mix(cols[i],cols[i+1],t-i)
def face(mat, w, h):
    # ванильная плотность: крупные пиксели, свет сверху слева, тень снизу справа
    P = {'plate':[(94,74,118),(62,48,82),(46,36,62),(30,23,42)],
         'jaw':[(60,46,80),(40,31,54),(30,23,42),(20,15,30)],
         'bone':[(226,218,200),(194,182,166),(158,144,136),(112,98,100)],
         'core':[(255,235,255),(240,130,240),(206,70,220),(140,36,170)],
         'crystal':[(222,255,252),(140,232,232),(110,180,224),(150,96,200)]}[mat]
    im = Image.new('RGBA',(w,h))
    for x in range(w):
        for y in range(h):
            if mat == 'core':
                i = 0 if (x,y)==(0,0) else (2 if (x==w-1 and w>1) or (y==h-1 and h>1) else 1)
                if (x,y)==(w-1,h-1) and w>1 and h>1: i = 3
            elif mat == 'crystal': i = min(3, (y*4)//max(1,h))
            else:
                i = 1 if random.random()<0.6 else 2
                if y==0 or x==0: i = 0
                if (y==h-1 and h>1) or (x==w-1 and w>2): i = 3
            im.putpixel((x,y),P[i]+(255,))
    return im

def faces_uv(u,v,w,h,d):
    return {'up':(u+d,v,w,d), 'down':(u+d+w,v,w,d), 'west':(u,v+d,d,h), 'north':(u+d,v+d,w,h), 'east':(u+d+w,v+d,d,h), 'south':(u+2*d+w,v+d,w,h)}
sizes = [tuple(int(math.ceil(v)) for v in c[6:9]) for c in CUBES]
UV = [None]*len(CUBES); sx=sy=row=0
for i in sorted(range(len(CUBES)), key=lambda i: -(sizes[i][1]+sizes[i][2])):
    w,h,d = sizes[i]; fw,fh = 2*(w+d), h+d
    if sx+fw > TW: sx, sy, row = 0, sy+row+1, 0
    assert sy+fh <= TH
    UV[i]=(sx,sy); sx += fw+1; row = max(row,fh)
for i,c in enumerate(CUBES):
    for fx,fy,fw,fh in faces_uv(*UV[i],*sizes[i]).values():
        tex.paste(face(c[2],fw*S,fh*S),(fx*S,fy*S))
tex.save('src/main/resources/assets/echoes/textures/entity/cuirass_crystals.png')

# ---- базовый слой брони: чешуя внахлёст, крупные пиксели ----
K = {'o':(26,20,38),'d':(44,33,62),'m':(63,48,86),'l':(92,72,118),'h':(122,96,150),
     'W':(226,218,200),'w':(188,176,162),'v':(128,114,112),'k':(112,34,142),'c':(206,70,220),'C':(255,214,255)}
SCALE = ('hllm','lmmd','oddo')
def scale(x, y, shift=0):
    row = y//3
    return SCALE[y%3][(x + shift + (2 if row%2 else 0))%4]
layer = Image.new('RGBA',(64,32),(0,0,0,0))
def paint(x0,y0,rows):
    for j,r in enumerate(rows):
        for i,ch in enumerate(r):
            if ch!='.': layer.putpixel((x0+i,y0+j),K[ch]+(255,))
def scales(x0,y0,w,h,shift=0,hem=True):
    rows=[''.join(scale(i,j,shift) for i in range(w)) for j in range(h)]
    if hem: rows[-1]='o'*w
    paint(x0,y0,rows)
# грудь спереди 8x12: воротник, ромб в когтях, чешуя
paint(20,20,['WwoooowW',
             'vWWooWWv',
             'lvvkkvvl',
             'mWkCckWm',
             'dvkcckvd',
             'oWkckkWo',
             'hlvkkvlh',
             'lmmvvmmd',
             'oddooddo',
             'mdhllmhl',
             'ddlmmdlm',
             'owWvvWwo'])
# спина: чешуя и костяной хребет
scales(32,20,8,12)
for y in range(20,31,2):
    paint(35,y,['Ww','vv'])
scales(16,20,4,12,1); scales(28,20,4,12,3)
scales(20,16,8,4,0,False)
# плечи и руки
scales(44,16,4,4,0,False)
for i,(x,w,h) in enumerate(((40,4,6),(44,4,6),(48,4,6),(52,4,6))):
    scales(x,20,w,h,i)
layer.save('src/main/resources/assets/echoes/textures/models/armor/void_echo_layer_1.png')

# ---- Java ----
def f(v): return f'{v:g}f'
path='src/main/java/dev/echoes/client/CuirassCrystalsFeature.java'
old=open(path).read()
groups=[(bn,g) for bn in ('chest','left','right') for g in (False,True)]
def name(bn,g): return bn+('Glow' if g else 'Solid')
build=''
for bn,g in groups:
    build+=f'        PartDefinition {name(bn,g)}Data = root.addOrReplaceChild("{name(bn,g)}", CubeListBuilder.create(), PartPose.ZERO);\n'
for i,(bn,g,mat,x,y,z,w,h,d,piv,rot) in enumerate(CUBES):
    w,h,d=sizes[i]; u,v=UV[i]
    build+=(f'        {name(bn,g)}Data.addOrReplaceChild("c{i}", CubeListBuilder.create().texOffs({u}, {v}).addBox({f(x)}, {f(y)}, {f(z)}, {w}, {h}, {d}),\n'
            f'                PartPose.offsetAndRotation({", ".join(map(f,piv+rot))}));\n')
build+=f'        ModelPart model = LayerDefinition.create(data, {TW}, {TH}).bakeRoot();\n'
start=old.index('        PartDefinition chestSolidData'); end=old.index('        chestSolid = model.getChild')
open(path,'w').write(old[:start]+build+old[end:])

# ---- превью на манекене ----
if len(sys.argv)>1:
    def rotm(p,rot):
        a,b,g = rot; x,y,z = p
        y,z = y*math.cos(a)-z*math.sin(a), y*math.sin(a)+z*math.cos(a)
        x,z = x*math.cos(b)+z*math.sin(b), -x*math.sin(b)+z*math.cos(b)
        x,y = x*math.cos(g)-y*math.sin(g), x*math.sin(g)+y*math.cos(g)
        return (x,y,z)
    OFF = {'chest':(0,0,0),'left':(5,2,0),'right':(-5,2,0),'none':(0,0,0)}
    def quads(bone,x,y,z,w,h,d,piv,rot):
        F = {'north':((x,y,z),(w,0,0),(0,h,0)), 'south':((x+w,y,z+d),(-w,0,0),(0,h,0)), 'west':((x,y,z+d),(0,0,-d),(0,h,0)),
             'east':((x+w,y,z),(0,0,d),(0,h,0)), 'up':((x,y,z+d),(w,0,0),(0,0,-d)), 'down':((x,y+h,z),(w,0,0),(0,0,d))}
        def tr(p):
            r = rotm(p,rot); return tuple(r[k]+piv[k]+OFF[bone][k] for k in range(3))
        return F, tr
    items=[]   # (bone,box,pivot,rot,цвет или индекс кубика)
    def solid(bone,x,y,z,w,h,d,col): items.append((bone,(x,y,z,w,h,d),(0,0,0),(0,0,0),col))
    skin=(190,140,110)
    solid('none',-4,-8,-4,8,8,8,skin); solid('none',-4,12,-2,4,12,4,(55,60,110)); solid('none',0,12,-2,4,12,4,(55,60,110))
    solid('left',-1,-2,-2,4,12,4,skin); solid('right',-3,-2,-2,4,12,4,skin)
    solid('none',-4,0,-2,8,12,4,(40,40,48))
    def armor(bone,x,y,z,w,h,d,u,v,sz): items.append((bone,(x,y,z,w,h,d),(0,0,0),(0,0,0),('L',faces_uv(u,v,*sz))))
    armor('chest',-5,-1,-3,10,14,6,16,16,(8,12,4))
    armor('left',-2,-3,-3,6,14,6,40,16,(4,12,4)); armor('right',-4,-3,-3,6,14,6,40,16,(4,12,4))
    for i,c in enumerate(CUBES): items.append((c[0],(c[3],c[4],c[5])+sizes[i],c[9],c[10],i))
    def render(yaw,elev=0.18,W=700,H=800,k=22):
        out=[]
        for bone,b,piv,rot,col in items:
            F,tr = quads(bone,*b,piv,rot)
            src = tex
            uv = faces_uv(*UV[col],*sizes[col]) if isinstance(col,int) else None
            if isinstance(col,tuple) and col[0]=='L': uv, src = col[1], layer
            for nm,(o,du,dv) in F.items():
                if uv: fx,fy,fw,fh = uv[nm]; nu,nv = max(1,fw*(1 if src is layer else 2)), max(1,fh*(1 if src is layer else 2))
                else: nu=nv=4
                for i in range(nu):
                    for j in range(nv):
                        if uv:
                            c = src.getpixel((int(fx+fw*(i+.5)/nu), int(fy+fh*(j+.5)/nv)))
                            if c[3]==0: continue
                            c = c[:3]
                        else: c = col
                        q=[]
                        for a,bb in ((i,j),(i+1,j),(i+1,j+1),(i,j+1)):
                            p = tr([o[m]+du[m]*a/nu+dv[m]*bb/nv for m in range(3)])
                            X = p[0]*math.cos(yaw)+p[2]*math.sin(yaw); Z=-p[0]*math.sin(yaw)+p[2]*math.cos(yaw); Y=-(p[1]-5)
                            q.append((W/2-X*k, H/2-(Y*math.cos(elev)+Z*math.sin(elev))*k, Z*math.cos(elev)-Y*math.sin(elev)))
                        glowing = isinstance(col,int) and CUBES[col][1]
                        sh = 1.0 if glowing else {'up':1.2,'down':0.65,'north':1.0,'south':0.9}.get(nm,0.8)
                        out.append((sum(p[2] for p in q)/4,[(p[0],p[1]) for p in q],tuple(min(255,int(v*sh)) for v in c)))
        im=Image.new('RGB',(W,H),(70,66,96)); dr=ImageDraw.Draw(im)
        for _,pts,c in sorted(out,key=lambda e:-e[0]): dr.polygon(pts,fill=c)
        return im
    sheet=Image.new('RGB',(2100,800))
    for n,yaw in enumerate((0,0.7,math.pi-0.6)): sheet.paste(render(yaw),(n*700,0))
    sheet.save(sys.argv[1])
