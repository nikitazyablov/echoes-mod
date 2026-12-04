"""Приближённый рендер снарядов из EchoOrbRenderer (та же геометрия и цвета). python3 tools/preview_orbs.py out.png"""
import math, sys
from PIL import Image, ImageDraw

def ry(a): c,s=math.cos(a),math.sin(a); return lambda p:(c*p[0]+s*p[2], p[1], -s*p[0]+c*p[2])
def rx(a): c,s=math.cos(a),math.sin(a); return lambda p:(p[0], c*p[1]-s*p[2], s*p[1]+c*p[2])
def mv(t): return lambda p:tuple(p[i]+t[i] for i in range(3))
def xf(chain,p):
    for f in reversed(chain): p=f(p)
    return p
def sh(c,k): return tuple(int(v*k) for v in c)
def cube(F,chain,h,col,a):
    q=lambda k,*v:F.append((sh(col,k),a,[xf(chain,p) for p in v]))
    q(1,(-h,h,-h),(-h,h,h),(h,h,h),(h,h,-h)); q(.55,(-h,-h,-h),(h,-h,-h),(h,-h,h),(-h,-h,h))
    q(.85,(-h,-h,h),(h,-h,h),(h,h,h),(-h,h,h)); q(.85,(-h,-h,-h),(-h,h,-h),(h,h,-h),(h,-h,-h))
    q(.7,(h,-h,-h),(h,h,-h),(h,h,h),(h,-h,h)); q(.7,(-h,-h,-h),(-h,-h,h),(-h,h,h),(-h,h,-h))
def spike(F,chain,w,L,base,tip,a):
    cs=[(w,0),(0,w),(-w,0),(0,-w)]
    for i,k in enumerate((.9,1,.65,.55)):
        A,B=cs[i],cs[(i+1)%4]
        mix=tuple((2*b+t)//3 for b,t in zip(base,tip))
        F.append((sh(mix,k),a,[xf(chain,p) for p in ((A[0],A[1],0),(B[0],B[1],0),(0,0,L))]))
def rgb(v): return (v>>16&255, v>>8&255, v&255)
d=math.radians
def build(kind,t=5.0):
    F=[]
    if kind==0:
        cube(F,[ry(d(t*11)),rx(d(t*7))],.11,rgb(0xFFF0FF),255)
        for i in range(3):
            a=t*.35+i*math.tau/3; cube(F,[mv((math.cos(a)*.33,math.sin(a*1.3)*.12,math.sin(a)*.33))],.035,rgb(0xF08CFF),255)
        cube(F,[ry(d(-t*9)),rx(d(t*13))],.17,rgb(0xD250F0),140); cube(F,[ry(d(t*6)),rx(d(-t*8+45))],.24,rgb(0x7A1EC8),80)
    if kind==1:
        c=[ry(d(90))]; back=c+[ry(math.pi)]
        spike(F,c,.09,.5,rgb(0x46C8DC),rgb(0xE6FFFF),255); spike(F,back,.09,.28,rgb(0x46C8DC),rgb(0x2A5AA0),255)
        spike(F,c,.17,.66,rgb(0x50E6F0),rgb(0x50E6F0),70); spike(F,back,.17,.55,rgb(0x50E6F0),rgb(0x3250C8),60)
    if kind==2:
        c=[ry(d(25)),rx(d(20))]; cube(F,c,.15,rgb(0x3C0818),255)
        for yy,xx in ((0,0),(90,0),(180,0),(270,0),(0,90),(0,-90)):
            spike(F,c+[ry(d(yy)),rx(d(xx)),mv((0,0,.15))],.085,.28,rgb(0xDC1E3C),rgb(0xFFC882),255)
        cube(F,c,.18,rgb(0xFF3246),75)
    if kind==3:
        cube(F,[ry(d(t*15)),rx(d(t*10))],.10,rgb(0xE1FFF0),255); cube(F,[ry(d(-t*12)),rx(d(t*8))],.17,rgb(0x5AF0C8),130)
        for i,col in enumerate((0x50DCC8,0x46AAD2,0x5A78D2,0x6E50BE)):
            wave=math.sin(t*.6-i*1.2)*.06*(i+1)/2
            cube(F,[mv((-(.2+i*.16),wave,0))],.12-i*.022,rgb(col),150-i*32)
    return F
W=360
sheet=Image.new('RGBA',(W*4,W),(30,22,44,255))
view=[rx(d(24)),ry(d(32 ))]
for n in range(4):
    cell=Image.new('RGBA',(W,W),(0,0,0,0))
    off=70 if n==3 else 0
    F=[(c,a,[xf([rx(d(22)),ry(d(18))],p) for p in v]) for c,a,v in build(n)]
    for col,a,v in sorted(F,key=lambda f:sum(p[2] for p in f[2])/len(f[2])):
        layer=Image.new('RGBA',(W,W),(0,0,0,0))
        ImageDraw.Draw(layer).polygon([(W/2+off+p[0]*300,W/2-p[1]*300) for p in v],fill=col+(a,))
        cell.alpha_composite(layer)
    sheet.alpha_composite(cell,(n*W,0))
sheet.save(sys.argv[1])
