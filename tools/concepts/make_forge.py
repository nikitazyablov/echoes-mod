"""Макет «Кузнечный Владыка» по референсу: лава в трещинах, клетка-горнило, труба-рога с огнём, клешня на цепи, кулак-молот.
python3 tools/concepts/make_forge.py  ->  /home/claude/concept_forge.png (+ _side, _front)"""
import subprocess, sys, math, runpy
src = open('tools/gen_architect.py').read()
HEAD = src[:src.index("for s, n in ((1,'left'), (-1,'right')):\n    part(f'{n}_leg'")]
full_tail = src[src.index("F = 0.72"):]
TAIL = full_tail[:full_tail.index("# ---------- запись в мод")] + full_tail[full_tail.index("RENDERER = "):]
# больше светящихся трещин по всему телу, новый материал «лава»
TAIL = TAIL.replace("'mouth':  [(92,10,6),(168,30,6),(236,74,10),(255,160,46)],",
                    "'mouth':  [(92,10,6),(168,30,6),(236,74,10),(255,160,46)],\n    'lava':   [(170,34,6),(235,84,10),(255,140,24),(255,208,90)],")
TAIL = TAIL.replace("    if mat == 'chain':", "    if mat == 'lava': return RAMP['lava'][1 + (x*3 + y*5 + (x*y) % 3) % 3], True\n    if mat == 'chain':", 1)
TAIL = TAIL.replace("fw >= 9 and fh >= 7 and random.random() < 0.28", "fw >= 6 and fh >= 6 and random.random() < 0.8")
TAIL = TAIL.replace('F = 0.72', 'F = 0.64', 1)
assert "'lava':" in TAIL and "< 0.8" in TAIL
COMMON = open('tools/concepts/make_concepts.py').read().split("COMMON = r'''")[1].split("'''")[0]

BODY = r'''
def wide(cubes, k):
    return [(mt, x*k, y, z*k, w*k, h, d*k, sd) for mt,x,y,z,w,h,d,sd in cubes]

def leg5(name, parent, pivot, rot):
    part(name,parent,pivot,rot,wide([
        c('hide',-5,-1,-5,10,13,10), c('plate',-6,1,-7,12,9,5), c('trim',-6,10,-6,12,2,12), c('lava',-4,12,-4,8,2,8),
        c('plate',-5.5,14,-5.5,11,12,11), c('plate',-7,16,-8,14,9,6), c('lava',-1,17,-8.5,2,7,1),
        c('trim',-7,26,-7,14,2,14), c('plate',-8,28,-9,16,6,19), c('lava',-5,29,-9.5,10,1,1),
        c('horntip',-7,30,-13,4,4,4), c('horntip',-2,30,-14,4,4,5), c('horntip',3,30,-13,4,4,4)], 1.22))
    spike(name+'_knee',name,(0,13,-6),(0.75,0,0),5,12)
for s, n in ((1,'left'), (-1,'right')):
    leg5(f'{n}_leg','root',(12*s,-22,3),(0,-0.1*s,-0.05*s))
part('hips','root',(0,-26,2),(0,0,0),[c('plate',-12,-4,-8,24,8,16), c('trim',-13,-5,-9,26,2,18), c('hide',-6,-12,-5,12,9,10),
    c('lava',-8,-3,-8.5,16,2,1), c('trim',-4,-4,-9,8,6,2), c('lava',-1.5,-2,-9.5,3,3,1)])
torso = [c('hide',-10,-9,-6,20,9,12),
         c('plate',-20,-44,-12,40,35,24),
         c('trim',-21,-40,-13,42,2,26), c('trim',-21,-25,-13,42,2,26), c('trim',-21,-12,-13,42,2,26),
         # клетка-горнило: ядро за решёткой
         c('lava',-11,-38,-12.5,22,24,1), c('core',-6,-33,-13,12,13,1),
         c('chain',-12,-39,-13.8,2,26,2), c('chain',-6,-39,-13.8,2,26,2), c('chain',0,-39,-13.8,2,26,2), c('chain',6,-39,-13.8,2,26,2), c('chain',10,-39,-13.8,2,26,2),
         c('chain',-12,-39,-13.8,24,2,2), c('chain',-12,-28,-13.8,24,2,2), c('chain',-12,-15,-13.8,24,2,2),
         c('lava',-18,-36,-12.5,2,16,1), c('lava',16,-36,-12.5,2,16,1),
         c('plate',-31,-53,-11,62,10,22), c('trim',-32,-45,-12,64,2,24), c('hide',-25,-57,-8,50,4,16),
         c('plate',-17,-50,12,34,34,6), c('trim',-18,-30,11,36,2,8), c('lava',-10,-46,18.5,20,2,1), c('lava',-10,-40,18.5,20,2,1), c('core',-4,-44,19,8,6,1)]
part('torso','hips',(0,-9,0),(0.1,0,0),torso)
part('head','torso',(0,-57,-9),(0,0,0),S([
    c('plate',-10,-20,-9,20,18,18), c('hide',-11,-22,-8,22,3,16), c('trim',-11,-13,-10,22,2,4),
    c('eye',-8,-11,-9.8,6,5,1), c('eye',2,-11,-9.8,6,5,1),
    c('hide',-8,-2,-9,16,7,16), c('lava',-6,-1,-9.8,12,4,1),
    c('chain',-5,-2,-10.2,1,6,1), c('chain',-2,-2,-10.2,1,6,1), c('chain',1,-2,-10.2,1,6,1), c('chain',4,-2,-10.2,1,6,1),
    c('plate',-12,-16,-6,2,12,10), c('plate',10,-16,-6,2,12,10),
    c('hide',-6,-3,-1,12,8,12)], 1.25))
for s,n in ((1,'l'),(-1,'r')):
    part(f'pipe_{n}','head',(8*s,-26,1),(0,0,0.2*s),[c('hide',-3,-12,-3,6,14,6), c('trim',-3.5,-6,-3.5,7,2,7)])
    part(f'pipe_{n}2',f'pipe_{n}',(0,-12,0),(0,0,0.55*s),[c('hide',-3,-12,-3,6,13,6), c('trim',-3.5,-7,-3.5,7,2,7), c('lava',-3.5,-15,-3.5,7,3,7)])
def arms5(torso, sx, sy, hs=1.4):
    for s, n in ((1,'left'), (-1,'right')):
        pa = f'{n}_pauldron'
        part(pa,torso,(sx*s,sy,1),(0,0,0.24*s),[
            c('plate',-9,-8,-12,18,12,24), c('trim',-10,3,-13,20,2,26), m(s,'plate',-4,-12,-10,14,5,20), m(s,'hide',0,-16,-7,10,4,14),
            m(s,'plate',5,-2,-11,7,9,22), m(s,'trim',5,7,-11.5,8,1,23),
            m(s,'lava',9,-4,-3,2,6,6), m(s,'trim',9,-9,-1,2,16,2), m(s,'trim',9,-2,-8,2,2,16), m(s,'trim',9,-8,-7,2,2,2), m(s,'trim',9,5,5,2,2,2)])
        for k, (x, y, z, rz, rx, w, h) in enumerate(((8,-12,-3,0.65,-0.15,6,18), (0,-13,4,0.2,-0.35,6,14), (11,-5,6,1.15,0.1,5,13))):
            spike(f'{n}_spike{k}', pa, (x*s,y,z), (rx,0,rz*s), w, h)
    part('right_arm','right_pauldron',(-1,5,0),(-0.2,0,0.3),[c('hide',-4.5,0,-4.5,9,18,9), c('trim',-5.5,9,-5.5,11,2,11), c('lava',-3.5,17,-3.5,7,3,7)])
    part('right_forearm','right_arm',(0,19,0),(-0.45,0,-0.08),[c('plate',-6.5,-1,-6.5,13,20,13), c('plate',-8,7,-8,16,10,16), c('trim',-8.5,14,-8.5,17,2,17), c('lava',-8.5,8,-1,1,6,2)])
    spike('right_elbow','right_forearm',(0,0,5),(-1.9,0,0),6,14)
    part('hammer','right_forearm',(0,19,0),(0.65,0,-0.08), S([
        c('hide',-3,-2,-3,6,8,6),
        c('plate',-10,4,-14,20,17,24), c('trim',-11,3,-10,22,19,3), c('trim',-11,3,3,22,19,3),
        c('hide',-11,5,-19,22,15,5), c('bone',-9,6,-20,3,3,2), c('bone',6,6,-20,3,3,2), c('bone',-9,16,-20,3,3,2), c('bone',6,16,-20,3,3,2), c('core',-4,9,-20.5,8,7,1),
        c('lava',-11.5,8,-8,1,9,10), c('lava',10.5,8,-8,1,9,10), c('lava',-6,3.5,-10,12,1,18),
        c('plate',-5,7,9,10,8,7), c('horntip',-3,9,16,6,5,6), c('bone',-1.5,10,22,3,3,5)], hs))
    part('left_arm','left_pauldron',(1,5,0),(-0.1,0,-0.3),[c('hide',-4.5,0,-4.5,9,18,9), c('trim',-5.5,9,-5.5,11,2,11), c('lava',-3.5,17,-3.5,7,3,7)])
    part('left_forearm','left_arm',(0,19,0),(-0.4,0,0.08),[c('plate',-6.5,-1,-6.5,13,20,13), c('plate',-8,7,-8,16,10,16), c('trim',-8.5,14,-8.5,17,2,17), c('lava',7.5,8,-1,1,6,2)])
    spike('left_elbow','left_forearm',(0,0,5),(-1.9,0,0),6,14)
    part('claw_base','left_forearm',(0,19,0),(0.2,0,0),S([c('hide',-7,0,-6,14,6,12), c('trim',-8,1,-7,16,2,14), c('lava',-5,5,-4,10,2,8)], 1.3))
    for k, (x, z, rx, rz) in enumerate(((-6,-5,-0.5,0.45), (6,-5,-0.5,-0.45), (0,6,0.6,0))):
        part(f'claw{k}','claw_base',(x*1.4,7,z*1.4),(rx,0,rz),S([c('plate',-2.5,0,-2.5,5,11,5), c('lava',-1.5,10,-1.5,3,1,3)], 1.5))
        part(f'claw{k}b',f'claw{k}',(0,16,0),(-rx*1.3,0,-rz*1.2),S([c('horntip',-2,0,-2,4,10,4)], 1.5))
        part(f'claw{k}c',f'claw{k}b',(0,14,0),(-rx*1.2,0,-rz),S([c('bone',-1,0,-1,2,8,2)], 1.5))
    chain('arm_chain','left_forearm',(8,3,0),(0.55,0,-0.12),5)
    chain('shoulder_chain','left_pauldron',(4,4,-11),(0.15,0,-0.12),4)
arms5('torso', 36, -48)
stacks('torso', (('stack_l',12,-52,16,15,-0.5,0.3,6), ('stack_m',0,-52,17,20,-0.6,0,6), ('stack_r',-12,-52,16,12,-0.5,-0.3,6)))
chain('hip_chain','hips',(-12,2,-10),(-0.1,0,0.2),3)
chain('hip_chain_b','hips',(12,2,-10),(-0.1,0,-0.2),3)
'''
code = HEAD + COMMON + BODY + TAIL
open('/home/claude/concept_forge.py','w').write(code)
D = runpy.run_path('/home/claude/concept_forge.py') if False else None
sys.argv = ['x', '/home/claude/concept_forge.png']
D = runpy.run_path('/home/claude/concept_forge.py')
shot, mine = D['shot'], D['mine']
shot(mine, math.radians(68), 0.08, 1400, 1100).save('/home/claude/concept_forge_side.png')
shot(mine, math.radians(8), 0.04, 1400, 1300).save('/home/claude/concept_forge_front.png')
