"""Архитектор v3 в одном стиле с драконом: крупные блоки (масштаб 2.4), тот же художник текстур, та же кость.
Пока только концепт-рендер, мод не меняет.   python3 tools/gen_architect_v3.py вид.png [сравнение.png]"""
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

# ---------- таз и ноги (y вниз, перёд = -z, земля y=24) ----------
part('hips','root',(0,-2,0),(0,0,0),[
    c('plate',-13,-3,-8,26,8,16), c('trim',-14,-4,-9,28,3,18), c('hide',-9,-10,-7,18,7,14),
    c('bone',-4,-4,-11,8,9,2), c('core',-2,-2,-12,4,4,1),
    c('plate',-5,5,-9,10,9,3), c('trim',-5.5,12,-9.5,11,2,4)])
for s, n in ((1,'left'), (-1,'right')):
    part(f'{n}_leg','root',(14*s,-1,1),(0,-0.12*s,-0.04*s),[
        c('hide',-5,0,-5,10,10,10), c('plate',-7,8,-7,14,11,14), c('trim',-7.5,15,-7.5,15,2,15),
        c('plate',-8.5,19,-10,17,6,19),
        c('bone',-4,5,-10,8,7,3), c('bone',-2,1,-9,4,4,2), c('core',-1,7,-11,2,3,1),
        c('bone',-8,21,-14,4,4,4), c('bone',-2,21,-14,4,4,4), c('bone',4,21,-14,4,4,4),
        m(s,'core',6.6,11,-3,1,5,2)])
# ---------- торс с пастью-горнилом ----------
torso = [c('hide',-17,-8,-9,34,9,18), c('plate',-20,-27,-12,40,20,24), c('plate',-23,-34,-9,46,8,21),
         c('trim',-21,-9,-13,42,3,26), c('trim',-23.5,-28,-10,47,2,23),
         # рама и жар
         c('mouth',-9,-23,-13,18,13,1), c('hide',-12,-26,-15,24,3,4), c('hide',-12,-10,-15,24,3,4),
         c('hide',-12,-23,-15,3,13,4), c('hide',9,-23,-15,3,13,4),
         c('trim',-13,-27,-14,26,1,3), c('core',-3,-19,-13.5,6,5,1)]
for x in (-8,-3,2,6):                                       # клыки, как в пасти дракона
    torso += [c('bone',x,-23,-15,2,5,2), c('bone',x,-14,-15,2,4,2)]
torso += [c('bone',-11,-23,-16,2,3,2), c('bone',9,-23,-16,2,3,2), c('bone',-11,-13,-16,2,3,2), c('bone',9,-13,-16,2,3,2)]
for x in (-19,13):
    torso += [c('bone',x,-25,-13.5,6,3,2), c('plate',x,-20,-13.5,6,8,2), c('core',x+2,-18,-14,2,4,1)]
torso += [c('plate',-15,-30,12,30,22,5), c('trim',-16,-20,13,32,3,5), c('mouth',-6,-30,17,12,9,1), c('hide',-1,-30,17,2,9,2)]
part('torso','hips',(0,-8,0),(0.1,0,0),torso)
# ---------- трубы на спине ----------
for s, n in ((1,'l'), (-1,'r')):
    part(f'stack_{n}','torso',(13*s,-31,9),(-0.4,0,0.28*s),[
        c('hide',-4.5,-17,-4.5,9,18,9), c('trim',-5.5,-10,-5.5,11,3,11), c('bone',-6,-21,-6,12,4,12), c('core',-3,-22,-3,6,1,6)])
# ---------- голова ----------
part('head','torso',(0,-32,-13),(-0.1,0,0),[
    c('hide',-6,-5,-4,12,9,10),                                     # шея
    c('plate',-8,-14,-9,16,11,13), c('trim',-8.5,-4,-9.5,17,2,14),
    c('eye',-7,-10,-10,5,3,1), c('eye',2,-10,-10,5,3,1),
    c('hide',-2,-12,-10,4,9,2),
    c('plate',-6,-2,-10,12,6,7), c('mouth',-4,-1,-10.5,8,4,1),
    c('bone',-4,-1,-11,1,4,1), c('bone',-1.5,-1,-11,1,4,1), c('bone',0.5,-1,-11,1,4,1), c('bone',3,-1,-11,1,4,1),
    c('plate',-5,-17,-6,10,3,9), c('bone',-1.5,-23,-5,3,9,4), c('core',-1,-19,-5.5,2,4,1)])
for s, n in ((1,'l'), (-1,'r')):
    part(f'brow_{n}','head',(1*s,-12,-10),(0,0,-0.3*s),[m(s,'trim',0,-2,-1,10,3,3)])
    part(f'horn_{n}','head',(8*s,-11,-2),(0,0,-0.18*s),[m(s,'plate',-1,-3.5,-4,7,7,8)])        # рога как у дракона
    part(f'horn_{n}2',f'horn_{n}',(6*s,0,0),(0,0,-0.65*s),[m(s,'bone',-1,-3,-3,10,6,6)])
    part(f'horn_{n}3',f'horn_{n}2',(9*s,0,0),(0,0,-0.75*s),[m(s,'bone',-1,-2,-2,9,4,4)])
    part(f'horn_{n}4',f'horn_{n}3',(8*s,0,0),(0,0,-0.3*s),[m(s,'horntip',-1,-1.5,-1.5,6,3,3), m(s,'core',5,-1,-1,2,2,2)])
# ---------- плечи ----------
for s, n in ((1,'left'), (-1,'right')):
    part(f'{n}_pauldron','torso',(29*s,-28,0),(0,0,0.16*s),[
        c('plate',-10,-10,-12,20,17,24), c('trim',-11,5,-13,22,3,26), c('hide',-8,-14,-10,16,4,20),
        c('bone',-5,-6,-13.5,10,9,2), c('core',-2,-4,-14.5,4,5,1),
        m(s,'core',9.6,-5,-6,1,7,3), m(s,'core',9.6,-2,3,1,5,3),
        m(s,'hide',-12,-4,-6,5,10,12)])
    for k, (x, z, rz, h) in enumerate(((5,-5,0.55,13), (-2,3,0.15,11), (7,7,0.8,9))):
        part(f'{n}_spike{k}',f'{n}_pauldron',(x*s,-12,z),(-0.1,0,rz*s),[
            c('plate',-3,-3,-3,6,5,6), c('bone',-2,-h,-2,4,h-2,4), c('bone',-1,-h-4,-1,2,4,2)])
# ---------- правая рука: молот ----------
part('right_arm','right_pauldron',(-3,6,0),(-0.2,0,0.28),[c('hide',-5,0,-5,10,14,10), c('trim',-6,6,-6,12,3,12)])
part('right_forearm','right_arm',(0,13,0),(-0.4,0,-0.12),[c('plate',-7,-2,-7,14,15,14), c('trim',-8,8,-8,16,3,16), c('bone',-3,0,6,6,8,4), m(-1,'core',6.6,1,-2,1,6,3)])
part('hammer','right_forearm',(0,13,0),(0.55,0,-0.1),[
    c('hide',-4,-1,-4,8,7,8),
    c('plate',-11,4,-15,22,18,30),
    c('trim',-12,2.5,-11,24,21,5), c('trim',-12,2.5,6,24,21,5),
    c('bone',-9,6,-19,18,14,4), c('core',-4,9,-20,8,8,1), c('core',-2,11,-21,4,4,1),
    c('hide',-8,7,15,16,12,7), c('bone',-4,9,22,8,8,6), c('bone',-2,11,28,4,4,4),
    c('bone',-15,9,-4,4,8,8), c('bone',-17,11,-2,2,4,4), c('bone',11,9,-4,4,8,8), c('bone',15,11,-2,2,4,4)])
# ---------- левая рука: когти ----------
part('left_arm','left_pauldron',(3,6,0),(-0.2,0,-0.28),[c('hide',-5,0,-5,10,14,10), c('trim',-6,6,-6,12,3,12)])
part('left_forearm','left_arm',(0,13,0),(-0.35,0,0.1),[c('plate',-7,-2,-7,14,15,14), c('trim',-8,8,-8,16,3,16), c('bone',-3,0,6,6,8,4), c('core',6.6,1,-2,1,6,3)])
part('claw_base','left_forearm',(0,13,0),(0.25,0,0),[c('hide',-8,0,-8,16,6,16), c('trim',-9,1,-9,18,2,18), c('core',-3,5.5,-3,6,1,6)])
for k, (x, z, rx, rz) in enumerate(((-6,-5,-0.35,0.35), (6,-5,-0.35,-0.35), (0,7,0.55,0))):
    part(f'claw{k}','claw_base',(x,4,z),(rx,0,rz),[c('plate',-3,0,-3,6,8,6)])
    part(f'claw{k}b',f'claw{k}',(0,7,0),(-rx*1.4,0,-rz*1.2),[c('bone',-2,0,-2,4,8,4)])
    part(f'claw{k}c',f'claw{k}b',(0,7,0),(-rx*1.2,0,-rz),[c('bone',-1,0,-1,2,6,2)])
chain('arm_chain','left_forearm',(9,2,0),(0.55,0,-0.1),5)
chain('chain_l','left_pauldron',(5,7,-11),(0.1,0,-0.1),4)
chain('chain_r','right_pauldron',(-5,7,-11),(0.1,0,0.1),3)
chain('hip_chain','hips',(-11,3,-10),(-0.1,0,0.15),3)
# ---------- парящие обломки ----------
for k, (x, y, z, w, r) in enumerate(((-22,-52,0,8,(0.4,0.6,0.5)), (22,-55,3,7,(0.3,0.2,-0.7)), (-7,-58,9,6,(0.8,1.0,0.9)), (10,-50,13,5,(0.2,-0.6,0.3)))):
    part(f'rubble{k}','torso',(x,y,z),r,[c('plate',-w/2,-w/2,-w/2,w,w,w), c('core',-w/2+1,w/2-0.5,-w/2+1,w-2,1,w-2)])

# ---------- подгонка роста: меньше сами блоки в штуках, а размер пикселя остаётся как у дракона ----------
F = 0.7
def snap(v): return math.floor(v*F*2 + 0.5) / 2
for i,(n,par,piv,rot,cs) in enumerate(PARTS):
    piv = (piv[0]*F, 24 + (piv[1]-24)*F, piv[2]*F) if par == 'root' else tuple(v*F for v in piv)
    PARTS[i] = (n, par, piv, rot, [(mt, snap(x), snap(y), snap(z), max(1, math.ceil(w*F-0.25)), max(1, math.ceil(h*F-0.25)), max(1, math.ceil(d*F-0.25)), side)
                                   for mt,x,y,z,w,h,d,side in cs])

# ---------- текстуры: тот же художник, что у дракона, другие цвета ----------
tex = Image.new('RGBA', (TW,TH)); glow = Image.new('RGBA', (TW,TH))
dragon_src = open('tools/gen_model.py').read()
exec(dragon_src[dragon_src.index('GLOWING = {'):dragon_src.index('def membrane(')])
RAMP = {
    'hide':   [(22,16,18),(34,26,28),(50,38,40),(70,54,54)],
    'plate':  [(34,30,38),(56,50,60),(78,70,82),(112,102,112)],
    'trim':   [(92,38,18),(146,62,22),(196,96,30),(240,158,62)],
    'bone':   [(104,86,92),(160,142,134),(204,190,170),(236,228,206)],     # ровно та же кость, что у дракона
    'horntip':[(44,28,26),(76,50,40),(116,80,56),(168,124,84)],
    'chain':  [(44,40,48),(74,68,76),(106,98,104),(148,138,136)],
    'core':   [(166,46,8),(238,100,12),(255,176,40),(255,244,176)],
    'eye':    [(196,60,8),(255,128,20),(255,204,64),(255,248,196)],
    'mouth':  [(120,24,8),(204,58,8),(255,124,20),(255,214,96)],
}
dragon_paint = paint
def paint(mat,x,y,w,h):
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
        for x in range(fw):
            for y in range(fh):
                col,g = paint(cu[0],x,y,fw,fh)
                tex.putpixel((fx+x,fy+y), col+(255,))
                if g: glow.putpixel((fx+x,fy+y), col+(255,))
print('boxes', len(cubes), '| texture rows', sy+row, 'of', TH)

# ---------- рендер (из v2, плюс прозрачность перепонок) ----------
v2 = open('tools/gen_architect_v2.py').read()
renderer = v2[v2.index('def rot_matrix'):v2.index('low = min(')]
renderer = renderer.replace("mask = (a >= 0) & (a <= 1) & (b >= 0) & (b <= 1) & (z < sub)",
    "mask = (a >= 0) & (a <= 1) & (b >= 0) & (b <= 1) & (z < sub)\n        mask &= TEX[fy + np.clip((b*fh).astype(int), 0, fh-1), fx + np.clip((a*fw).astype(int), 0, fw-1), 3] > 0")
P = {p[0]: i for i, p in enumerate(PARTS)}
exec(renderer)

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
    exec(renderer)
    dragon = (scaled(faces), TEX, GLOW)
    yaw = math.radians(32); W, H = 1100, 1000
    spans = [frame(x[0], yaw) for x in (dragon, mine)]
    k = min(min((W-40)/(2*max(-s[0], s[1])) for s in spans), (H-120)/(max(s[3] for s in spans) - min(s[2] for s in spans)))
    mid = (min(s[2] for s in spans) + max(s[3] for s in spans))/2
    out = Image.new('RGB', (W*2,H))
    for n,model in enumerate((dragon, mine)): out.paste(shot(model, yaw, 0.08, W, H, k, mid), (W*n,0))
    d = ImageDraw.Draw(out); font = ImageFont.load_default(size=40)
    for n,text in enumerate(('Dragon (in game now)', 'Architect v3 (concept)')): d.text((W*n+30,24), text, fill=(240,230,220), font=font)
    d.line((W,0,W,H), fill=(120,90,80), width=3)
    out.save(sys.argv[2])
