"""Генерирует EchoModel.java и текстуры босса. Запуск из корня: python3 tools/gen_model.py [preview.png]"""
import math, random, sys
from PIL import Image, ImageDraw
random.seed(11)
TW = TH = 512
PARTS = []   # (name, parent, pivot, rot(pitch,yaw,roll), cubes)

def part(name, parent, pivot, rot=(0,0,0), cubes=()):
    PARTS.append((name, parent, pivot, rot, list(cubes)))

def c(mat, x, y, z, w, h, d, side=1):
    return (mat, x, y, z, w, h, d, side)

# ---------- туловище (y вниз, перёд = -z, земля y=24) ----------
body = [c('dark',-6,-6,-11,12,12,10), c('dark',-4,-4,-1,8,8,9), c('dark',-6,-5,8,12,10,7),
        c('mouth',-2,-2,-12,4,4,1), c('armor',-3,5,-9,6,2,6), c('dark',-2,-7,-9,4,1,22)]
for z in (-10,-7,-4):                      # рёбра
    for x in (-7,6): body.append(c('rib',x,-3,z,1,10,1))
    body.append(c('rib',-6,6,z,12,1,1))
for x in (-9,5): body += [c('armor',x,-8,-11,4,5,6), c('armor',x,-6,8,4,6,6)]
part('body','root',(0,2,0),(0,0,0),body)
# кристаллы на спине и плечах
for i,(x,z,h,roll,mat) in enumerate([(0,-7,15,0,'lilac'),(-3,-3,11,-0.35,'cyan'),(3,-3,12,0.35,'cyan'),(0,2,10,0,'lilac'),(0,9,7,0,'cyan'),(-8,-8,11,-0.6,'lilac'),(8,-8,11,0.6,'lilac')]):
    y = -7 if abs(x) > 5 else -5
    part(f'crystal{i}','body',(x,y,z),(-0.35,0,roll),[c(mat,-1.5,-h,-1.5,3,h,3), c(mat,1.5,-h*0.6,-1,2,int(h*0.6),2), c(mat,-3.5,-h*0.4,0,2,int(h*0.4),2)])
# ---------- шея и голова ----------
part('neck','body',(0,-2,-10),(-0.55,0,0),[c('dark',-3,-3,-8,6,6,9), c('rib',-3.5,-3.5,-5,7,7,1), c('cyan',-1,-5,-7,2,2,3)])
part('neck2','neck',(0,0,-8),(0.25,0,0),[c('dark',-2.5,-2.5,-6,5,5,7), c('rib',-3,-3,-3,6,6,1), c('lilac',-1,-5,-5,2,3,2)])
head = [c('dark',-5,-5,-8,10,8,9), c('armor',-4,-3,-16,8,5,8), c('armor',-5.5,-6,-8,11,2,4),
        c('horn',-1,-6,-16,2,3,3), c('eye',-5.5,-3,-7,1,3,3), c('eye',4.5,-3,-7,1,3,3),
        c('eye',-4,-3,-8.5,2,2,1), c('eye',2,-3,-8.5,2,2,1), c('eye',-1,-6,-8.5,2,2,1), c('mouth',-3,2.2,-15,6,1,12)]
for z in (-15.5,-13,-10.5):
    for x in (-4,3): head.append(c('tooth',x,2,z,1,3,1))
head += [c('tooth',-2,2,-16,1,2,1), c('tooth',1,2,-16,1,2,1)]
part('head','neck2',(0,0,-6),(0.35,0,0),head)
for s,n in ((1,'l'),(-1,'r')):
    part(f'horn_{n}','head',(4*s,-4,-2),(0.55,0.35*s,0),[c('horn',-1.5,-1.5,0,3,3,9)])
    part(f'horn_{n}2',f'horn_{n}',(0,0,8),(0.55,0,0),[c('horn',-1,-1,0,2,2,8)])
    part(f'tusk_{n}','head',(5*s,1,-5),(0.5,-0.15*s,0),[c('tooth',-1,-1,-7,2,2,7)])
jaw = [c('dark',-4,0,-13,8,3,13), c('mouth',-3,-0.8,-12,6,1,10)]
for z in (-12.5,-9.5,-6.5):
    for x in (-4,3): jaw.append(c('tooth',x,-2,z,1,2,1))
part('jaw','head',(0,3,-1),(0.45,0,0),jaw)
# ---------- крылья ----------
for s,n in ((1,'left'),(-1,'right')):
    def m(mat,x,y,z,w,h,d,s=s): return c(mat, x if s>0 else -x-w, y,z,w,h,d,s)
    part(f'{n}_wing','body',(5*s,-6,-4),(0,-0.25*s,-0.5*s),[m('bone',0,-1.5,-1.5,26,3,3), m('membrane0',1,1,0,25,24,0), m('bone',12,1,-0.5,1,18,1)])
    part(f'{n}_wingtip',f'{n}_wing',(26*s,0,0),(0,-0.15*s,0.62*s),
         [m('bone',0,-1,-1,30,2,2), m('eye',-2.5,-2.5,-2.5,5,5,5), m('membrane1',0,1,0,32,27,0), m('claw',29,-1,-1,6,2,2)])
    for k,(x,ang,ln) in enumerate([(2,1.25,24),(4,0.85,28),(6,0.45,30)]):
        part(f'{n}_finger{k}',f'{n}_wingtip',(x*s,0,-0.6),(0,0,ang*s),[m('bone',0,-0.5,-0.5,ln,1,1)])
# ---------- передние лапы ----------
    part(f'{n}_arm','body',(7*s,1,-8),(0.25,0,-0.45*s),[c('dark',-2,0,-2.5,4,9,5), c('armor',-2.5,1,-3,5,4,6)])
    part(f'{n}_forearm',f'{n}_arm',(0,8,0),(-1.0,0,0.2*s),[c('dark',-2,0,-2,4,9,4), c('armor',-2.5,3,-2.5,5,4,5)]+[c('lilac',2*s-1,0,0,2,7,2), c('cyan',3*s-1,3,-2,2,6,2)])
    part(f'{n}_hand',f'{n}_forearm',(0,9,0),(0.2,0,0),[c('cyan',-3,0,-3,6,3,5)])
    for k,x in enumerate((-2.5,0,2.5)):
        part(f'{n}_claw{k}',f'{n}_hand',(x,2,-2),(-0.5,0,-x*0.1),[c('claw',-0.5,0,-1,1,5,2)])
        part(f'{n}_claw{k}b',f'{n}_claw{k}',(0,5,0),(-0.6,0,0),[c('claw',-0.5,0,-0.5,1,3,1)])
# ---------- задние лапы ----------
    part(f'{n}_leg','body',(6*s,2,11),(-0.45,0,-0.15*s),[c('dark',-2.5,0,-3,5,10,6), c('armor',-3,1,-3.5,6,5,7)])
    part(f'{n}_shin',f'{n}_leg',(0,9,0),(1.05,0,0),[c('dark',-1.5,0,-2,3,9,4), c('armor',-2,4,-2.5,4,3,5)])
    part(f'{n}_foot',f'{n}_shin',(0,9,0),(-0.5,0,0),[c('dark',-2.5,0,-4,5,3,6)]+[c('claw',x,1,-7,1,2,3) for x in (-2.5,-0.5,1.5)])
# ---------- хвост ----------
parent, piv = 'body', (0,-1,15)
for i,(w,rx) in enumerate([(6,-0.35),(5,0.05),(4,0.2),(3,0.3),(2,0.3)]):
    part(f'tail{i+1}',parent,piv,(rx,0,0),[c('dark',-w/2,-w/2,0,w,w,10), c('rib',-w/2-0.5,-w/2-0.5,4,w+1,w+1,1), c('lilac' if i%2 else 'cyan',-1,-w/2-3,5,2,3,2)])
    parent, piv = f'tail{i+1}', (0,0,9)
part('tail_gem','tail5',(0,0,9),(0,0,0),[c('lilac',-2.5,-2.5,0,5,5,6), c('cyan',-1,-7,2,2,12,2), c('cyan',-6,-1,2,12,2,2)])

# ---------- текстуры ----------
tex = Image.new('RGBA',(TW,TH)); glow = Image.new('RGBA',(TW,TH))
def mix(a,b,t): return tuple(int(x+(y-x)*max(0,min(1,t))) for x,y in zip(a,b))
def jit(col,n=6):
    d = random.randint(-n,n); return tuple(max(0,min(255,v+d)) for v in col)
def paint(mat,x,y,w,h):
    """цвет пикселя грани и светится ли он"""
    edge = x in (0,w-1) or y in (0,h-1)
    if mat=='dark':  return jit((22,15,34) if not edge else (44,30,66)), False
    if mat=='bone':  return jit((20,18,36) if (x%6) else (62,48,96)), False
    if mat=='armor':
        if min(w,h)>=4 and abs(x-(w-1)/2)<1 and abs(y-(h-1)/2)<1: return (240,90,255), True
        return jit((78,56,118) if edge else (38,27,60)), False
    if mat=='rib':   return (jit((150,60,230)), True) if (x+y)%7<2 else (jit((70,58,104)), False)
    if mat=='cyan':  return jit(mix((205,255,255),(20,150,190),y/max(1,h-1)) if x%3 else (150,240,245),10), True
    if mat=='lilac': return jit(mix((255,215,255),(140,50,210),y/max(1,h-1)) if x%3 else (225,150,255),10), True
    if mat=='eye':   return ((255,225,255) if not edge else (225,60,255)), True
    if mat=='mouth': return jit((255,60,205),20), True
    if mat=='tooth': return jit((232,222,214)), False
    if mat=='horn':  return jit((188,170,186) if x%4 else (130,108,138)), False
    if mat=='claw':  return jit(mix((90,60,80),(225,205,205),y/max(1,h-1))), False
    raise ValueError(mat)

def membrane(kind,w,h,side):
    """рваная перепонка: розовая у основания, бирюзовая к краю"""
    img = {}
    holes = [(random.randint(3,w-4), random.randint(8,h-6), random.uniform(1,2.6)) for _ in range(7)]
    jag = [random.randint(0,3) for _ in range(w)]
    for x in range(w):
        reach = h-1-jag[x]-int(7*abs(math.sin(x*math.pi/(w/3))))   # зубчатый край
        if kind==1: reach = int(reach*(1-0.65*(x/w)**2))
        for y in range(h):
            if y>reach or any((x-a)**2+(y-b)**2<r*r for a,b,r in holes): continue
            t = (x/w*0.5 + kind*0.35) + y/h*0.55
            col = mix((215,35,170),(110,40,170),t*2) if t<0.5 else mix((110,40,170),(35,225,225),(t-0.5)*2)
            vein = (x+y//3)%9==0 or y>reach-3
            img[(x if side>0 else w-1-x, y)] = (jit((255,150,240) if t<0.6 else (150,255,250),8) if vein else jit(col,12), vein)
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
tex.save('src/main/resources/assets/echoes/textures/entity/echo.png')
glow.save('src/main/resources/assets/echoes/textures/entity/echo_glow.png')

# ---------- Java ----------
def camel(n):
    a = n.split('_'); return a[0]+''.join(b[:1].upper()+b[1:] for b in a[1:])
def f(v): return f'{v:g}f'
ANIM = ['body','neck','head','jaw','tail1','tail2','tail3','tail4','tail5','left_wing','right_wing','left_wingtip','right_wingtip','left_arm','right_arm','left_leg','right_leg']
parents = {p[0]:p[1] for p in PARTS}
def path(n): return 'root' if n=='root' else path(parents[n])+f'.getChild("{n}")'
build = []
for pi,(n,par,piv,rot,cs) in enumerate(PARTS):
    s = f'        ModelPartData {camel(n)} = {"root" if par=="root" else camel(par)}.addChild("{n}", ModelPartBuilder.create()'
    for ci,cu in enumerate(cs):
        u,v = UV[pi,ci]; w,h,d = size(cu)
        s += f'\n                        .uv({u}, {v}).cuboid({f(cu[1])}, {f(cu[2])}, {f(cu[3])}, {f(w)}, {f(h)}, {f(d)})'
    s += f',\n                ModelTransform.of({", ".join(map(f,piv+rot))}));'
    build.append(s)
java = '''// Сгенерировано tools/gen_model.py
package dev.echoes.client;

import dev.echoes.CorruptedEchoEntity;
import dev.echoes.EchoesMod;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;

public class EchoModel extends SinglePartEntityModel<CorruptedEchoEntity> {
    public static final EntityModelLayer LAYER = new EntityModelLayer(EchoesMod.id("corrupted_echo"), "main");

    private final ModelPart root;
''' + ''.join(f'    private final ModelPart {camel(n)};\n' for n in ANIM) + '''
    public EchoModel(ModelPart root) {
        this.root = root;
''' + ''.join(f'        {camel(n)} = {path(n)};\n' for n in ANIM) + '''    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData root = modelData.getRoot();
''' + '\n'.join(build) + f'''
        return TexturedModelData.of(modelData, {TW}, {TH});
    }}
''' + '''
    @Override
    public ModelPart getPart() {
        return root;
    }

    @Override
    public void setAngles(CorruptedEchoEntity entity, float limbAngle, float limbDistance,
                          float time, float headYaw, float headPitch) {
        root.traverse().forEach(ModelPart::resetTransform);
        int state = entity.getAttackState();

        float flap = MathHelper.sin(time * 0.11f);
        boolean beam = state == CorruptedEchoEntity.BEAM;
        if (beam) {
            headYaw = 0;
            headPitch = 0;
        } else {
            body.pivotY += MathHelper.sin(time * 0.11f - 1.2f) * 2.0f;
        }
        leftWing.roll += flap * 0.35f;
        rightWing.roll -= flap * 0.35f;
        leftWingtip.roll += MathHelper.sin(time * 0.11f - 0.9f) * 0.3f;
        rightWingtip.roll -= MathHelper.sin(time * 0.11f - 0.9f) * 0.3f;

        head.yaw += headYaw * MathHelper.RADIANS_PER_DEGREE * 0.6f;
        neck.yaw += headYaw * MathHelper.RADIANS_PER_DEGREE * 0.4f;
        head.pitch += headPitch * MathHelper.RADIANS_PER_DEGREE * 0.6f;
        jaw.pitch += MathHelper.sin(time * 0.09f) * 0.08f;

        ModelPart[] tail = {tail1, tail2, tail3, tail4, tail5};
        for (int i = 0; i < tail.length; i++) {
            tail[i].yaw += MathHelper.sin(time * 0.07f - i * 0.7f) * 0.2f;
        }
        leftArm.pitch += MathHelper.sin(time * 0.08f) * 0.12f;
        rightArm.pitch += MathHelper.sin(time * 0.08f + 1.5f) * 0.12f;
        leftLeg.pitch += MathHelper.sin(time * 0.07f) * 0.08f;
        rightLeg.pitch += MathHelper.sin(time * 0.07f + 1.5f) * 0.08f;

        if (state == CorruptedEchoEntity.TELEGRAPH) {
            body.pitch -= 0.3f;
            neck.pitch -= 0.25f;
            jaw.pitch += 0.3f;
            leftWing.roll -= 0.35f;
            rightWing.roll += 0.35f;
        } else if (state == CorruptedEchoEntity.BEAM) {
            neck.pitch += 0.35f;
            jaw.pitch += 0.35f;
        } else if (state == CorruptedEchoEntity.SLAM) {
            body.pitch += 0.35f;
            leftArm.pitch -= 1.4f;
            rightArm.pitch -= 1.4f;
        } else if (state == CorruptedEchoEntity.VOLLEY) {
            body.pitch += 0.2f;
            leftArm.roll -= 0.7f;
            rightArm.roll += 0.7f;
        } else if (state == CorruptedEchoEntity.TAIL) {
            body.yaw += MathHelper.sin(time * 0.5f) * 0.5f;
            for (ModelPart segment : tail) {
                segment.yaw += MathHelper.sin(time * 0.5f) * 0.55f;
            }
        } else if (state == CorruptedEchoEntity.DIVE) {
            body.pitch += 0.3f;
            neck.pitch += 0.5f;
            leftWing.yaw -= 0.9f;
            rightWing.yaw += 0.9f;
            leftArm.pitch -= 0.9f;
            rightArm.pitch -= 0.9f;
        } else if (state == CorruptedEchoEntity.ROAR) {
            neck.pitch -= 0.5f;
            jaw.pitch += 0.6f;
            leftWing.roll -= 0.5f;
            rightWing.roll += 0.5f;
        } else if (state == CorruptedEchoEntity.RAIN) {
            neck.pitch -= 0.7f;
            leftWing.roll -= 0.6f;
            rightWing.roll += 0.6f;
        } else if (state == CorruptedEchoEntity.VORTEX) {
            leftArm.pitch -= 1.2f;
            rightArm.pitch -= 1.2f;
            leftArm.roll += 0.4f;
            rightArm.roll -= 0.4f;
        } else if (state == CorruptedEchoEntity.STUNNED) {
            neck.pitch += 1.0f;
            head.pitch += 0.4f;
            leftWing.roll += 0.9f;
            rightWing.roll -= 0.9f;
        }
    }
}
'''
open('src/main/java/dev/echoes/client/EchoModel.java','w').write(java)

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
if len(sys.argv)>1:
    sheet = Image.new('RGB',(2000,800))
    sheet.paste(render(0,0.1,1000,800,6.4),(0,0)); sheet.paste(render(math.radians(55),0.2,1000,800,6.4),(1000,0))
    sheet.save(sys.argv[1])
p = info['neck']; info['neck'] = (p[0],p[1],p[2],(p[3][0]+0.35,p[3][1],p[3][2]),p[4])   # поза луча
mouth = apply(chain('head'),[0,4,-14])
print('mouth world: forward', round(-mouth[2]/16*2.4,2), 'up', round((1.501-mouth[1]/16)*2.4,2))
print('mouth model coords', [round(v,1) for v in mouth])
