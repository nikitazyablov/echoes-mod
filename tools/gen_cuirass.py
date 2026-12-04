"""Генерирует объёмные детали нагрудника. Запуск из корня: python3 tools/gen_cuirass.py [preview.png]"""
import math, random, sys
from PIL import Image, ImageDraw
random.seed(21)
S = 4                      # пикселей текстуры на единицу модели
TW = TH = 256
CUBES = []                 # (bone, glow, mat, x,y,z, w,h,d, pivot, rot)

def box(bone, mat, x, y, z, w, h, d, pivot=(0,0,0), rot=(0,0,0)):
    if mat == 'neon': return                  # светящиеся полоски убраны
    CUBES.append((bone, mat in ('core','crystal'), mat, x, y, z, w, h, d, pivot, rot))

def mx(s,x,w): return x if s>0 else -x-w
# ---- грудь: панцирь, костяные рёбра вокруг ядра ----
for s in (1,-1):
    box('chest','plate', mx(s,0.4,4), 0.2, -3.7, 4, 5, 1)
    box('chest','plate', mx(s,0.4,3), 5.2, -3.5, 3, 4, 1)
    box('chest','gold',  mx(s,0.4,5), -0.6, -4.0, 5, 1, 1)
    for i,(y,w) in enumerate(((2.0,3),(4.4,3),(6.8,2))):       # рёбра
        box('chest','bone', mx(s,1.4,w), y, -4.3, w, 1, 1)
        box('chest','bone', mx(s,1.4+w-1,1), y-1, -4.1, 1, 1, 1)
    box('chest','gold',  mx(s,3.6,1), 9.2, -4.0, 1, 2, 1)
    box('chest','gold',  mx(s,4.2,1), 0, -2, 1, 2, 5)           # ворот
box('chest','core', -1.5, 2.6, -4.5, 3, 4, 1)
box('chest','gold', -0.5, 1.6, -4.6, 1, 1, 1)
box('chest','gold', -0.5, 6.6, -4.6, 1, 2, 1)
box('chest','gold', -4.5, 10, -3.6, 9, 2, 7)                    # широкий пояс
box('chest','core', -1, 9.8, -4.2, 2, 2, 1)
# полы: спереди узкая, сзади две широкие
box('chest','cloth', -2, 12, -3.5, 4, 7, 0.4, (0,0,0))
for s in (1,-1):
    box('chest','cloth', -2, 0, 0, 4, 9, 0.4, (s*2.2,12,3.3), (0.18,0,-s*0.08))

def crystal(bone, x, y, z, w, h, roll=0, pitch=0):
    box(bone,'crystal', -w/2, -h, -w/2, w, h, w, (x,y,z), (pitch,0,roll))
    if w > 1:
        box(bone,'crystal', -(w-1)/2, -h-2, -(w-1)/2, w-1, 2, w-1, (x,y,z), (pitch,0,roll))
# гребень вдоль спины
for y,w,h in ((1.5,2,5),(4.5,2,4),(7.5,1,3)):
    crystal('chest', 0, y, 3.2, w, h, 0, -0.95)
box('chest','plate', -3, 0.5, 2.8, 6, 8, 1)

# ---- наплечники-драконы (левая рука: x -1..3, правая: x -3..1) ----
for s,bone in ((1,'left'),(-1,'right')):
    box(bone,'plate', mx(s,-0.6,6), -4.4, -3.5, 6, 3, 7)        # купол
    box(bone,'plate', mx(s,0.4,4), -5.4, -2.5, 4, 1, 5)
    box(bone,'gold',  mx(s,-0.8,7), -1.6, -3.8, 7, 1, 8)
    box(bone,'plate', mx(s,1.6,3), -0.8, -3.2, 3, 3, 6)         # чешуя
    box(bone,'gold',  mx(s,1.8,3), 2.0, -3.5, 3, 1, 7)
    box(bone,'core',  mx(s,5.0,1), -3.8, -1, 1, 2, 2)           # глаз-самоцвет
    # два загнутых рога из трёх колен
    for z,scale in ((-2.2,1.0),(2.2,0.8)):
        x,y = s*4.2, -3.4
        for roll,length,w in ((1.05,3.5*scale,2),(0.55,3.5*scale,1.5),(0.05,3.0*scale,1)):
            box(bone,'bone', -w/2, -length, -w/2, w, length, w, (x,y,z), (0,0,s*roll))
            x += s*math.sin(roll)*(length-0.5); y -= math.cos(roll)*(length-0.5)
    crystal(bone, s*1.8, -5.0, 0, 2, 4, s*0.35)
    crystal(bone, s*0.4, -4.6, 1.2, 1, 3, s*0.05, -0.3)
    box(bone,'plate', mx(s,-1.2,5), 6.2, -3.2, 5, 3, 6)   # лёгкий наруч
    box(bone,'gold',  mx(s,-1.3,5), 6.0, -3.35, 5, 1, 7)

# ---- текстура ----
tex = Image.new('RGBA',(TW*S,TH*S),(0,0,0,0))
def jit(c,n=7):
    d = random.randint(-n,n); return tuple(max(0,min(255,v+d)) for v in c)
def mix(a,b,t): return tuple(int(x+(y-x)*t) for x,y in zip(a,b))
def ramp(cols,t):
    t = max(0,min(1,t))*(len(cols)-1); i = min(int(t),len(cols)-2)
    return mix(cols[i],cols[i+1],t-i)
def face(mat, w, h):
    im = Image.new('RGBA',(w,h)); d = ImageDraw.Draw(im)
    for x in range(w):
        for y in range(h):
            t = (y/max(1,h-1))*0.75 + (x/max(1,w-1))*0.25
            n = 7
            if mat=='plate':   c = ramp([(92,62,138),(52,34,86),(30,20,52),(18,12,34)],t)
            elif mat=='gold':  c = ramp([(255,214,244),(214,112,204),(138,52,150),(78,28,100)],t)
            elif mat=='bone':  c = ramp([(250,240,232),(206,188,196),(138,112,142),(84,64,100)],t)
            elif mat=='cloth': c = ramp([(70,30,104),(44,22,76),(30,44,86),(34,140,160)],y/max(1,h-1))
            elif mat=='core':
                r = math.hypot((x-(w-1)/2)/max(1,w/2), (y-(h-1)/2)/max(1,h/2))
                c = ramp([(255,250,255),(255,130,245),(190,30,205),(100,10,130)],r); n = 12
            else:
                c = ramp([(215,255,252),(100,232,235),(150,150,240),(215,60,215)],y/max(1,h-1))
                if (x + y//3) % 5 == 0: c = mix(c,(255,255,255),0.5)
            im.putpixel((x,y),jit(c,n)+(255,))
    if mat in ('plate','gold','bone') and w>=4 and h>=4:        # фаска: свет сверху, тень снизу
        hi = {'plate':(130,96,178),'gold':(255,232,250),'bone':(255,250,244)}[mat]
        d.line([(0,0),(w-1,0)], fill=hi); d.line([(0,0),(0,h-1)], fill=hi)
        d.line([(0,h-1),(w-1,h-1)], fill=(12,8,24)); d.line([(w-1,0),(w-1,h-1)], fill=(12,8,24))
    if mat=='plate' and w>=12 and h>=12:                        # заклёпки по углам
        for px,py in ((3,3),(w-5,3),(3,h-5),(w-5,h-5)):
            d.rectangle([px,py,px+1,py+1], fill=(224,150,226))
    if mat=='cloth':                                            # рваный нижний край
        for x in range(w):
            for y in range(h-random.choice((0,1,2,4))-int(3*abs(math.sin(x*0.7))),h):
                im.putpixel((x,y),(0,0,0,0))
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

# ---- Java ----
def f(v): return f'{v:g}f'
groups = [(b,g) for b in ('chest','left','right') for g in (False,True)]
def name(b,g): return b + ('Glow' if g else 'Solid')
build=''
for b,g in groups:
    build += f'        ModelPartData {name(b,g)}Data = root.addChild("{name(b,g)}", ModelPartBuilder.create(), ModelTransform.NONE);\n'
for i,(b,g,mat,x,y,z,w,h,d,piv,rot) in enumerate(CUBES):
    w,h,d = sizes[i]; u,v = UV[i]
    build += (f'        {name(b,g)}Data.addChild("c{i}", ModelPartBuilder.create().uv({u}, {v}).cuboid({f(x)}, {f(y)}, {f(z)}, {w}, {h}, {d}),\n'
              f'                ModelTransform.of({", ".join(map(f,piv+rot))}));\n')
java = '''// Сгенерировано tools/gen_cuirass.py
package dev.echoes.client;

import dev.echoes.EchoesMod;
import net.minecraft.client.model.*;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.util.Identifier;

/** Объёмные пластины, ядро и кристаллы поверх обычной брони. */
public class CuirassCrystalsFeature extends FeatureRenderer<AbstractClientPlayerEntity, PlayerEntityModel<AbstractClientPlayerEntity>> {
    private static final Identifier TEXTURE = EchoesMod.id("textures/entity/cuirass_crystals.png");
    private static final int FULL_BRIGHT = 0xF000F0;
''' + ''.join(f'    private final ModelPart {name(b,g)};\n' for b,g in groups) + '''
    public CuirassCrystalsFeature(FeatureRendererContext<AbstractClientPlayerEntity, PlayerEntityModel<AbstractClientPlayerEntity>> context) {
        super(context);
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
''' + build + f'        ModelPart model = TexturedModelData.of(data, {TW}, {TH}).createModel();\n' + ''.join(
f'        {name(b,g)} = model.getChild("{name(b,g)}");\n' for b,g in groups) + '''    }

    @Override
    public void render(MatrixStack matrices, VertexConsumerProvider consumers, int light,
                       AbstractClientPlayerEntity player, float limbAngle, float limbDistance, float tickDelta,
                       float time, float headYaw, float headPitch) {
        if (player.isInvisible() || !player.getEquippedStack(EquipmentSlot.CHEST).isOf(EchoesMod.CUIRASS)) return;
        var consumer = consumers.getBuffer(RenderLayer.getEntityCutoutNoCull(TEXTURE));
        draw(matrices, consumer, getContextModel().body, chestSolid, chestGlow, light);
        draw(matrices, consumer, getContextModel().leftArm, leftSolid, leftGlow, light);
        draw(matrices, consumer, getContextModel().rightArm, rightSolid, rightGlow, light);
    }

    private static void draw(MatrixStack matrices, net.minecraft.client.render.VertexConsumer consumer,
                             ModelPart bone, ModelPart solid, ModelPart glow, int light) {
        matrices.push();
        bone.rotate(matrices);
        solid.render(matrices, consumer, light, OverlayTexture.DEFAULT_UV);
        glow.render(matrices, consumer, FULL_BRIGHT, OverlayTexture.DEFAULT_UV);
        matrices.pop();
    }
}
'''
open('src/main/java/dev/echoes/client/CuirassCrystalsFeature.java','w').write(java)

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
    solid('chest',-4.8,-0.8,-2.8,9.6,13.6,5.6,(34,28,50))
    solid('left',-1,-2,-2,4,12,4,skin); solid('right',-3,-2,-2,4,12,4,skin)
    solid('left',-1.6,-2.6,-2.6,5.2,6.4,5.2,(34,28,50)); solid('right',-3.6,-2.6,-2.6,5.2,6.4,5.2,(34,28,50))
    for i,c in enumerate(CUBES): items.append((c[0],(c[3],c[4],c[5])+sizes[i],c[9],c[10],i))
    def render(yaw,elev=0.18,W=700,H=800,k=22):
        out=[]
        for bone,b,piv,rot,col in items:
            F,tr = quads(bone,*b,piv,rot)
            uv = faces_uv(*UV[col],*sizes[col]) if isinstance(col,int) else None
            for nm,(o,du,dv) in F.items():
                if uv: fx,fy,fw,fh = uv[nm]; nu,nv = max(1,fw*2), max(1,fh*2)
                else: nu=nv=4
                for i in range(nu):
                    for j in range(nv):
                        if uv: c = tex.getpixel((int((fx+fw*(i+.5)/nu)*S), int((fy+fh*(j+.5)/nv)*S)))[:3]
                        else: c = col
                        q=[]
                        for a,bb in ((i,j),(i+1,j),(i+1,j+1),(i,j+1)):
                            p = tr([o[m]+du[m]*a/nu+dv[m]*bb/nv for m in range(3)])
                            X = p[0]*math.cos(yaw)+p[2]*math.sin(yaw); Z=-p[0]*math.sin(yaw)+p[2]*math.cos(yaw); Y=-(p[1]-5)
                            q.append((W/2-X*k, H/2-(Y*math.cos(elev)+Z*math.sin(elev))*k, Z*math.cos(elev)-Y*math.sin(elev)))
                        glowing = uv and CUBES[col][1]
                        sh = 1.0 if glowing else {'up':1.2,'down':0.65,'north':1.0,'south':0.9}.get(nm,0.8)
                        out.append((sum(p[2] for p in q)/4,[(p[0],p[1]) for p in q],tuple(min(255,int(v*sh)) for v in c)))
        im=Image.new('RGB',(W,H),(70,66,96)); dr=ImageDraw.Draw(im)
        for _,pts,c in sorted(out,key=lambda e:-e[0]): dr.polygon(pts,fill=c)
        return im
    sheet=Image.new('RGB',(2100,800))
    for n,yaw in enumerate((0,0.7,math.pi-0.6)): sheet.paste(render(yaw),(n*700,0))
    sheet.save(sys.argv[1])
