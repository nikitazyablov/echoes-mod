"""Альтернативные макеты Архитектора. Из корня: python3 tools/concepts/make_concepts.py
Каждый вариант = голова/хвост от tools/gen_architect.py + своё тело; рендер кладёт в /home/claude/concept_<имя>.png"""
import re, subprocess, sys
src = open('tools/gen_architect.py').read()
HEAD = src[:src.index("for s, n in ((1,'left'), (-1,'right')):\n    part(f'{n}_leg'")]
TAIL = src[src.index("F = 0.72"):]
TAIL = TAIL[:TAIL.index("# ---------- запись в мод")] + TAIL[TAIL.index("a,b,lo,hi = frame(mine[0], 0.4)"):] if False else None
full_tail = src[src.index("F = 0.72"):]
# хвост без записи в мод: вырезаем блок '--apply'
apply_i = full_tail.index("# ---------- запись в мод"); view_i = full_tail.index("RENDERER = ")
TAIL = full_tail[:apply_i] + full_tail[view_i:]

COMMON = r'''
def S(cubes, k):
    return [(mt, x*k, y*k, z*k, w*k, h*k, d*k, sd) for mt,x,y,z,w,h,d,sd in cubes]

def arms(torso, sx, sy, upper=20, fore=18, hs=1.0):
    for s, n in ((1,'left'), (-1,'right')):
        pa = f'{n}_pauldron'
        part(pa,torso,(sx*s,sy,1),(0,0,0.24*s),[
            c('plate',-8,-7,-10,16,11,20), c('trim',-9,2,-11,18,2,22), m(s,'plate',-4,-11,-8,12,5,16), m(s,'hide',0,-14,-6,9,4,12),
            m(s,'plate',5,-1,-9,6,8,18), m(s,'trim',5,6,-9.5,7,1,19), c('mouth',-3,-3,-10.5,6,1,1)])
        for k, (x, y, z, rz, rx, w, h) in enumerate(((7,-11,-3,0.65,-0.15,5,17), (0,-12,4,0.2,-0.35,5,13), (10,-4,6,1.15,0.1,4,12))):
            spike(f'{n}_spike{k}', pa, (x*s,y,z), (rx,0,rz*s), w, h)
    part('right_arm','right_pauldron',(-1,4,0),(-0.2,0,0.3),[c('hide',-3.5,0,-3.5,7,upper,7), c('trim',-4.5,upper/2,-4.5,9,2,9)])
    part('right_forearm','right_arm',(0,upper-1,0),(-0.45,0,-0.08),[c('plate',-5,-2,-5,10,fore-2,10), c('plate',-6,6,-6,12,fore-9,12), c('trim',-6.5,fore-6,-6.5,13,2,13), c('mouth',-6.5,7,-1,1,5,1)])
    spike('right_elbow','right_forearm',(0,0,4),(-1.9,0,0),5,13)
    part('hammer','right_forearm',(0,fore-2,0),(0.65,0,-0.08), S([
        c('hide',-3,-2,-3,6,8,6),
        c('plate',-10,4,-14,20,17,24), c('trim',-11,3,-10,22,19,3), c('trim',-11,3,3,22,19,3),
        c('hide',-11,5,-19,22,15,5), c('bone',-9,6,-20,3,3,2), c('bone',6,6,-20,3,3,2), c('bone',-9,16,-20,3,3,2), c('bone',6,16,-20,3,3,2), c('core',-4,9,-20,8,7,1),
        c('plate',-5,7,9,10,8,7), c('horntip',-3,9,16,6,5,6), c('bone',-1.5,10,22,3,3,5)], hs))
    part('left_arm','left_pauldron',(1,4,0),(-0.1,0,-0.3),[c('hide',-3.5,0,-3.5,7,upper,7), c('trim',-4.5,upper/2,-4.5,9,2,9)])
    part('left_forearm','left_arm',(0,upper-1,0),(-0.4,0,0.08),[c('plate',-5,-2,-5,10,fore-2,10), c('plate',-6,7,-6,12,fore-10,12), c('trim',-6.5,fore-6,-6.5,13,2,13), c('mouth',5.5,8,-1,1,5,1)])
    spike('left_elbow','left_forearm',(0,0,4),(-1.9,0,0),5,13)
    part('claw_base','left_forearm',(0,fore-3,0),(0.2,0,0),[c('hide',-6,0,-5,12,5,10), c('trim',-7,1,-6,14,2,12)])
    for k, (x, z, rx, rz) in enumerate(((-5,-4,-0.45,0.4), (5,-4,-0.45,-0.4), (0,5,0.55,0))):
        part(f'claw{k}','claw_base',(x,3,z),(rx,0,rz),[c('plate',-2,0,-2,4,9,4)])
        part(f'claw{k}b',f'claw{k}',(0,8,0),(-rx*1.3,0,-rz*1.2),[c('horntip',-1.5,0,-1.5,3,8,3)])
        part(f'claw{k}c',f'claw{k}b',(0,7,0),(-rx*1.2,0,-rz),[c('bone',-0.5,0,-0.5,1,6,1)])
    chain('arm_chain','left_forearm',(7,3,0),(0.55,0,-0.12),5)
    chain('shoulder_chain','left_pauldron',(4,4,-10),(0.15,0,-0.12),4)

def stacks(parent, specs):
    for name, x, y, z, h, rx, rz, w in specs:
        part(name,parent,(x,y,z),(rx,0,rz),[c('hide',-w/2,-h,-w/2,w,h+2,w), c('trim',-w/2-0.5,-h*0.6,-w/2-0.5,w+1,2,w+1),
            c('plate',-w/2-0.5,-h-3,-w/2-0.5,2,4,w+1), c('plate',w/2-1.5,-h-2,-w/2-0.5,2,3,w+1), c('mouth',-w/2+1.5,-h-0.5,-w/2+1.5,w-3,1,w-3)])

def leg(name, parent, pivot, rot, w=1.0, length=1.0):
    part(name,parent,pivot,rot,[
        c('hide',-4,-1,-4,8,14*length,8), c('plate',-5,1,-5,10,8,4), c('trim',-5,9*length,-5.5,10,2,11),
        c('plate',-5,13*length,-6,10,10*length,11), c('plate',-6,21*length,-7,12,9,14), c('trim',-6.5,27*length,-7.5,13,2,15),
        c('plate',-7,29*length,-9,14,5,17),
        c('horntip',-6,31*length,-13,3,3,4), c('horntip',-1.5,31*length,-14,3,3,5), c('horntip',3,31*length,-13,3,3,4),
        c('mouth',-0.5,22*length,-7.5,1,5,1)])
    spike(name+'_knee',name,(0,14*length,-5),(0.75,0,0),4,11)
'''

# ---------- Б: «Башня» — высокий и узкий, печь в рост человека, железная маска ----------
BODY_B = r'''
for s, n in ((1,'left'), (-1,'right')):
    leg(f'{n}_leg','root',(8*s,-34,2),(0,-0.05*s,-0.03*s),length=1.15)
part('hips','root',(0,-38,1),(0,0,0),[c('plate',-9,-3,-6,18,7,12), c('trim',-10,-4,-7,20,2,14), c('hide',-5,-11,-4,10,9,9), c('core',-1,-10,-5,2,2,1)])
torso = [c('hide',-10,-8,-5,20,8,10),
         c('plate',-14,-44,-9,28,36,18),
         c('trim',-15,-40,-10,30,2,20), c('trim',-15,-28,-10,30,2,20), c('trim',-15,-16,-10,30,2,20),
         c('mouth',-7,-38,-10,14,22,1), c('core',-4,-33,-10.5,8,11,1),
         c('trim',-8,-38,-11,2,22,1), c('trim',-3,-38,-11,2,22,1), c('trim',2,-38,-11,2,22,1), c('trim',6,-38,-11,2,22,1),
         c('plate',-23,-52,-9,46,9,18), c('hide',-18,-56,-6,36,4,12), c('trim',-24,-45,-10,48,2,20),
         c('hide',-15,-30,9,30,18,4), c('mouth',-9,-26,12.5,18,2,1), c('mouth',-9,-20,12.5,18,2,1)]
part('torso','hips',(0,-6,0),(0.1,0,0),torso)
part('head','torso',(0,-54,-10),(0,0,0),S([
    c('plate',-6,-13,-6,12,12,11), c('trim',-7,-7,-7,14,2,13), c('hide',-7,-12,-6,2,10,10), c('hide',5,-12,-6,2,10,10),
    c('plate',-4,-2,-6.5,8,4,4), c('hide',-3,0,-5,6,3,4), c('plate',-7,-15,-5,14,3,9),
    c('hide',-4,-3,0,8,6,11)], 1.3))
part('eye','head',(0,-10,-7.8),(0,0,0),[c('eye',-6.5,0,-0.6,13,3,1)])
for k,(x,h,rz) in enumerate(((-6,14,-0.35),(-3,19,-0.14),(0,23,0),(3,19,0.14),(6,14,0.35))):
    spike(f'crown{k}','head',(x,-18,-2),(-0.15,0,rz),5,h)
arms('torso', 27, -49, upper=24, fore=20, hs=1.15)
stacks('torso', (('stack_l',12,-52,12,20,-0.2,0.15,7), ('stack_m',0,-52,13,28,-0.15,0,6), ('stack_r',-12,-52,12,16,-0.2,-0.15,7)))
chain('hip_chain','hips',(-9,2,-9),(-0.1,0,0.2),3)
'''

# ---------- В: «Горилла» — сутулый тиран, руки до земли, печь-горб на спине ----------
BODY_C = r'''
for s, n in ((1,'left'), (-1,'right')):
    leg(f'{n}_leg','root',(13*s,-17,5),(0,-0.18*s,-0.07*s),length=0.62)
part('hips','root',(0,-18,5),(0,0,0),[c('plate',-12,-3,-8,24,8,16), c('trim',-13,-4,-9,26,2,18), c('hide',-6,-11,-5,12,9,10)])
torso = [c('hide',-12,-8,-6,24,8,12),
         c('plate',-22,-34,-14,44,28,26), c('trim',-23,-30,-15,46,2,28), c('trim',-23,-20,-15,46,2,28),
         c('mouth',-7,-30,-15,14,20,1), c('core',-4,-25,-15.5,8,9,1), c('mouth',-12,-28,-15,2,6,1), c('mouth',10,-28,-15,2,6,1),
         c('plate',-30,-42,-12,60,10,24), c('trim',-31,-35,-13,62,2,26), c('hide',-24,-47,-8,48,5,16),
         c('plate',-17,-52,4,34,15,18), c('trim',-18,-42,3,36,2,20),
         c('mouth',-12,-48,21.5,24,2,1), c('mouth',-12,-43,21.5,24,2,1), c('core',-3,-50,22,6,5,1)]
part('torso','hips',(0,-8,0),(0.75,0,0),torso)
part('head','torso',(0,-43,-16),(-0.5,0,0),[
    c('plate',-7,-10,-9,14,11,13), c('hide',-8,-12,-7,16,3,11), c('trim',-8,-4,-10,16,2,14),
    c('hide',-6,1,-10,12,5,12), c('bone',-6.5,2,-11,2,7,2), c('bone',4.5,2,-11,2,7,2), c('horntip',-6.5,8,-11,2,3,2), c('horntip',4.5,8,-11,2,3,2),
    c('plate',-9,-8,-6,2,8,8), c('plate',7,-8,-6,2,8,8), c('hide',-5,-2,-2,10,8,12)])
part('eye','head',(0,-6,-9),(0,0,0),[c('eye',-6,0,-0.6,12,2,1)])
for s,n in ((1,'l'),(-1,'r')):
    part(f'horn_{n}','head',(6*s,-11,-1),(0,0.5*s,-0.3*s),[m(s,'plate',-1,-2.5,-3,8,5,6)])
    part(f'horn_{n}2',f'horn_{n}',(7*s,0,0),(0,0.1*s,-0.5*s),[m(s,'bone',-1,-2,-2,9,4,4), m(s,'trim',1,-2.5,-2.5,2,5,5)])
    part(f'horn_{n}3',f'horn_{n}2',(8*s,0,0),(0,0.3*s,-0.4*s),[m(s,'bone',-1,-1.5,-1.5,9,3,3), m(s,'bone',8,-0.5,-0.5,3,1,1)])
arms('torso', 33, -38, upper=30, fore=28, hs=1.3)
stacks('torso', (('stack_l',9,-52,12,16,-0.6,0.3,6), ('stack_m',0,-52,14,20,-0.8,0,6), ('stack_r',-9,-52,12,13,-0.6,-0.3,6)))
chain('hip_chain','hips',(-11,2,-9),(-0.1,0,0.2),3)
'''

# ---------- Г: «Кузнечный бык» — кентавр: печь-бочка на четырёх ногах, торс спереди ----------
BODY_D = r'''
for sz, nz in ((-1,'f'), (1,'b')):
    for s, n in ((1,'l'), (-1,'r')):
        leg(f'{nz}{n}_leg','root',(15*s,-20,17*sz),(0,-0.05*s,-0.05*s),length=1.0)
part('hips','root',(0,-24,2),(0,0,0),[
    c('plate',-14,-8,-28,28,24,56), c('trim',-15,-2,-29,30,2,58), c('trim',-15,8,-29,30,2,58),
    c('hide',-12,-12,-26,24,5,52), c('trim',-13,-13,-27,26,2,54)] +
    [m(s,'mouth',14,-4,z,1,10,12) for s in (1,-1) for z in (-18,-2,14)] +
    [m(s,'core',14,-1,z+3,1,4,6) for s in (1,-1) for z in (-18,-2,14)] +
    [c('hide',-16,-4,24,32,18,6), c('mouth',-9,0,29.5,18,8,1), c('core',-4,2,30,8,4,1), c('plate',-3,10,26,6,6,4)])
torso = [c('hide',-9,-8,-5,18,8,10),
         c('plate',-16,-36,-9,32,28,18), c('trim',-17,-32,-10,34,2,20), c('trim',-17,-20,-10,34,2,20),
         c('mouth',-5,-32,-10,10,16,1), c('core',-2.5,-28,-10.5,5,7,1),
         c('plate',-22,-42,-8,44,8,16), c('hide',-17,-46,-5,34,4,10), c('trim',-23,-36,-9,46,2,18)]
part('torso','hips',(0,-8,-24),(-0.05,0,0),torso)
part('head','torso',(0,-44,-9),(0,0,0),[
    c('plate',-5.5,-11,-6,11,11,10), c('hide',-6,-13,-5,12,3,9), c('trim',-6.5,-6,-7,13,2,12),
    c('hide',-1,-8,-7,2,9,2), c('plate',-6,-5,-7,2,7,6), c('plate',4,-5,-7,2,7,6), c('hide',-3,-1,-6,6,4,5), c('hide',-4,-3,0,8,6,11)])
part('eye_l','head',(2,-6,-7),(0,0,-0.25),[c('eye',-2,0,-0.6,4,2,1)])
part('eye_r','head',(-2,-6,-7),(0,0,0.25),[c('eye',-2,0,-0.6,4,2,1)])
for s,n in ((1,'l'),(-1,'r')):
    part(f'horn_{n}','head',(5*s,-10,-1),(0,0.4*s,-0.3*s),[m(s,'plate',-1,-2.5,-3,8,5,6)])
    part(f'horn_{n}2',f'horn_{n}',(7*s,0,0),(0,-0.1*s,-0.6*s),[m(s,'bone',-1,-2,-2,9,4,4), m(s,'trim',1,-2.5,-2.5,2,5,5)])
    part(f'horn_{n}3',f'horn_{n}2',(8*s,0,0),(0,-0.4*s,-0.6*s),[m(s,'bone',-1,-1.5,-1.5,9,3,3), m(s,'bone',8,-0.5,-0.5,3,1,1)])
arms('torso', 25, -39, upper=22, fore=20, hs=1.1)
stacks('hips', (('stack_l',10,-10,14,18,-0.3,0.2,7), ('stack_m',0,-10,2,24,-0.1,0,6), ('stack_r',-10,-10,10,14,-0.3,-0.2,7)))
chain('tail_chain','hips',(0,2,30),(0.9,0,0),6)
'''

def side(path, name):
    import math, runpy
    D = {}; sys.argv = ['x', f'/home/claude/concept_{name}.png']
    D = runpy.run_path(path)
    D['shot'](D['mine'], math.radians(68), 0.08, 1400, 1100).save(f'/home/claude/concept_{name}_side.png')

variants = {'tower': BODY_B, 'ape': BODY_C, 'centaur': BODY_D}
for name, body in variants.items():
    code = HEAD + COMMON + body + TAIL
    path = f'/home/claude/concept_{name}.py'
    open(path, 'w').write(code)
    r = subprocess.run([sys.executable, path, f'/home/claude/concept_{name}.png'], capture_output=True, text=True)
    side(path, name)
    print(name, r.stdout.strip().replace('\n', ' | '), r.stderr.strip()[-600:])
