#!/usr/bin/env python3
"""Объёмный шлем Пепельного Архитектора: кубы -> текстура, Java-слой, базовый слой брони, превью.
Запуск из корня: python3 tools/gen_helm3d.py [preview.png]"""
import math, random, sys, os
from PIL import Image, ImageDraw
random.seed(7)
TW = TH = 64
CUBES = []   # (glow, mat, x,y,z, w,h,d, pivot, rot)

def box(mat, x, y, z, w, h, d, pivot=(0, 0, 0), rot=(0, 0, 0)):
    CUBES.append((mat in ('ember',), mat, x, y, z, w, h, d, pivot, rot))

def rotm(p, rot):
    a, b, g = rot; x, y, z = p
    y, z = y * math.cos(a) - z * math.sin(a), y * math.sin(a) + z * math.cos(a)
    x, z = x * math.cos(b) + z * math.sin(b), -x * math.sin(b) + z * math.cos(b)
    x, y = x * math.cos(g) - y * math.sin(g), x * math.sin(g) + y * math.cos(g)
    return (x, y, z)

# ---------------- модель (кадр головы: x вбок, y вниз, z назад; оболочка шлема ±5) ----------------
# надбровье и глазные щели
box('iron', -5.5, -6.5, -6, 11, 2, 1)
box('brass', -5.5, -6.9, -6.1, 11, 1, 1)
box('dark', -4.5, -4.6, -5.6, 9, 2, 1)
for s in (-1, 1):
    box('ember', 0.8 if s > 0 else -3.8, -4.2, -5.9, 3, 1, 1)
box('iron', -0.5, -4.6, -6.2, 1, 5, 1)           # носовая планка
# решётка рта
box('dark', -3.5, -1.8, -5.6, 7, 3, 1)
for x in (-2.6, -0.5, 1.6): box('ember', x, -1.3, -5.9, 1, 2, 1)
box('brass', -3.5, 1.2, -5.7, 7, 1, 1)
# щёки и заклёпки
for s in (-1, 1):
    x = 5.0 if s > 0 else -6.0
    box('iron', x, -4, -4.5, 1, 5, 5)
    box('brass', x + (0.6 if s > 0 else -0.6), -2.5, -3.2, 1, 1, 1)
    box('brass', x + (0.6 if s > 0 else -0.6), -0.5, -1.0, 1, 1, 1)
# центральный гребень по темени и боковые плавники
hs = [2, 3, 4, 3, 2]
for i, h in enumerate(hs):
    box('plate', -0.5, -9 - h, -5 + i * 2, 1, h, 2)
box('brass', -0.5, -13.6, -1, 1, 1, 2)
for s in (-1, 1):
    for i in range(3):
        box('iron', (2.2 if s > 0 else -3.2), -9 - (1 + (i == 1)), -3 + i * 2.6, 1, 1 + (i == 1), 2)
# камень на лбу в четырёх когтях
GEMY = -8.0
box('ember', -1, -1, -0.5, 2, 2, 1, (0, GEMY, -5.7), (0, 0, math.pi / 4))
for sx in (1, -1):
    for sy in (1, -1):
        box('brass', -0.5, -1.25, -0.5, 1, 2, 1, (sx * 1.6, GEMY + sy * 1.6, -5.5), (0, 0, -sx * sy * math.pi / 4))
# рога: загибающаяся цепочка сегментов
def horn(s):
    pos = (s * 5.3, -6.5, -0.5)
    chain = [(1.25, 0.0, 3, 4, 'iron'), (0.85, 0.2, 3, 3, 'horn'), (0.35, 0.5, 3, 3, 'horn'), (-0.2, 0.85, 3, 2, 'horn')]
    for th, pitch, L, w, mat in chain:
        rot = (pitch, 0, s * th)
        box(mat, -w / 2, -L, -w / 2, w, L, w, pos, rot)
        v = rotm((0, -L, 0), rot)
        end = tuple(pos[i] + v[i] for i in range(3))
        if mat == 'horn' and L == 3:
            box('ember', -0.5, -1.2, -0.5, 1, 1, 1, end, rot)
        elif mat != 'horn' or L == 4:
            # латунное кольцо на стыке
            box('brass', -w / 2 - 0.4, -0.5, -w / 2 - 0.4, w + 1 if w % 1 == 0 else w, 1, w + 1, end, rot) if False else None
        pos = end
for s in (-1, 1): horn(s)
for s in (-1, 1):
    box('brass', (5.1 if s > 0 else -6.1), -7.6, -1.6, 1, 2, 3)   # основание рога
# трубы-дымоходы кузни на затылке
for s in (-1, 1):
    x = s * 2.6 - 1.5
    box('iron', x, -13, 1.5, 3, 4, 3)
    box('brass', x - 0.5, -13.8, 1.0, 4, 1, 4)
    box('ember', x + 0.5, -14.2, 2.0, 2, 1, 2)
# затыльная пластина шеи
box('iron', -4.5, -2.5, 5.0, 9, 5, 1)
box('brass', -4.5, 2.5, 5.0, 9, 1, 1)
box('ember', -0.5, -1.5, 6.0, 1, 3, 1)

# ---------------- текстуры ----------------
PAL = {'iron': [(116, 102, 104), (82, 72, 74), (58, 50, 52), (36, 30, 32)],
       'dark': [(64, 54, 56), (40, 33, 35), (28, 22, 24), (14, 11, 12)],
       'plate': [(150, 136, 130), (112, 100, 98), (82, 72, 72), (54, 46, 46)],
       'brass': [(255, 232, 160), (226, 178, 86), (182, 122, 50), (112, 70, 30)],
       'horn': [(168, 142, 122), (126, 104, 92), (92, 74, 66), (58, 46, 44)],
       'ember': [(255, 244, 170), (255, 176, 56), (255, 112, 24), (205, 62, 10)]}
def jit(c, n=5):
    d = random.randint(-n, n); return tuple(max(0, min(255, v + d)) for v in c)
def face(mat, w, h):
    P = PAL[mat]; im = Image.new('RGBA', (w, h))
    for x in range(w):
        for y in range(h):
            if mat == 'ember':
                i = 0 if (x, y) == (0, 0) else (2 if (x == w - 1 and w > 1) or (y == h - 1 and h > 1) else 1)
                if (x, y) == (w - 1, h - 1) and w > 1 and h > 1: i = 3
            else:
                i = 1 if random.random() < 0.62 else 2
                if y == 0 or x == 0: i = 0
                if (y == h - 1 and h > 1) or (x == w - 1 and w > 2): i = 3
            im.putpixel((x, y), jit(P[i], 3) + (255,))
    return im
def faces_uv(u, v, w, h, d):
    return {'up': (u + d, v, w, d), 'down': (u + d + w, v, w, d), 'west': (u, v + d, d, h), 'north': (u + d, v + d, w, h),
            'east': (u + d + w, v + d, d, h), 'south': (u + 2 * d + w, v + d, w, h)}
sizes = [tuple(int(math.ceil(v)) for v in c[5:8]) for c in CUBES]
UV = [None] * len(CUBES); tex = Image.new('RGBA', (TW, TH), (0, 0, 0, 0)); sx = sy = row = 0
for i in sorted(range(len(CUBES)), key=lambda i: -(sizes[i][1] + sizes[i][2])):
    w, h, d = sizes[i]; fw, fh = 2 * (w + d), h + d
    if sx + fw > TW: sx, sy, row = 0, sy + row + 1, 0
    assert sy + fh <= TH, ('texture full', i)
    UV[i] = (sx, sy); sx += fw + 1; row = max(row, fh)
for i, c in enumerate(CUBES):
    for fx, fy, fw, fh in faces_uv(*UV[i], *sizes[i]).values():
        tex.paste(face(c[1], fw, fh), (fx, fy))
ROOT = 'src/main/resources/assets/echoes/textures/'
tex.save(ROOT + 'entity/architect_helm.png')

# базовый слой: кованые пластины с заклёпками и швами (голова: 0..32 x 0..16)
layer = Image.new('RGBA', (64, 32), (0, 0, 0, 0))
I = PAL['iron']; Dk = PAL['dark']; Br = PAL['brass']; Em = PAL['ember']; Pl = PAL['plate']
def plate_face(kind):
    f = Image.new('RGBA', (8, 8))
    for x in range(8):
        for y in range(8):
            c = I[1] if (x + y * 2) % 5 else I[2]
            if x == 0 or y == 0: c = I[0]
            if x == 7 or y == 7: c = I[3]
            f.putpixel((x, y), jit(c, 3) + (255,))
    for (x, y) in ((1, 1), (6, 1), (1, 6), (6, 6)): f.putpixel((x, y), Br[1] + (255,))
    if kind == 'front':
        for x in range(8): f.putpixel((x, 3), Dk[2] + (255,)); f.putpixel((x, 4), Dk[3] + (255,))
        for x in (2, 3, 4, 5): f.putpixel((x, 4), Em[2] + (255,))
    if kind == 'top':
        for y in range(8): f.putpixel((3, y), Dk[2] + (255,)); f.putpixel((4, y), Dk[2] + (255,))
    if kind in ('side', 'back'):
        for x in range(8): f.putpixel((x, 4), Dk[2] + (255,))
    return f
layer.alpha_composite(plate_face('top'), (8, 0)); layer.alpha_composite(plate_face('bottom'), (16, 0))
layer.alpha_composite(plate_face('side'), (0, 8)); layer.alpha_composite(plate_face('front'), (8, 8))
layer.alpha_composite(plate_face('side'), (16, 8)); layer.alpha_composite(plate_face('back'), (24, 8))
layer.save(ROOT + 'models/armor/ashen_architect_layer_1.png')

# иконка предмета
ICON = ["................", ".GB..........BG.", ".BBK........KBB.", "..BBKKKKKKKKBB..", "...KKMLLLLMKK...",
        "..KMLHHLLLLDMK..", "..KMLLLLLLLDDK..", "..KDKKKKKKKKDK..", "..KDKOYOOYOKDK..", "..KDKKKDDKKKDK..",
        "..KMLLKDDKLDDK..", "..KMLDKDDKDDDK..", "..KDDDKDDKDDEK..", "...KKKKDDKKKK...", "................", "................"]
IC = {'K': (13, 8, 9), 'D': (47, 39, 41), 'M': (74, 66, 68), 'L': (110, 98, 94), 'H': (168, 154, 142), 'B': (197, 138, 58),
      'G': (255, 217, 138), 'O': (255, 122, 26), 'Y': (255, 242, 160), 'E': (122, 79, 28)}
ic = Image.new('RGBA', (16, 16), (0, 0, 0, 0))
for y, r in enumerate(ICON):
    for x, ch in enumerate(r):
        if ch != '.': ic.putpixel((x, y), IC[ch] + (255,))
ic.save(ROOT + 'item/ashen_architect_helmet.png')

# ---------------- Java ----------------
def f(v): return f'{v:g}f'
build = ''
for g in (False, True):
    nm = 'glow' if g else 'solid'
    build += f'        PartDefinition {nm}Data = root.addOrReplaceChild("{nm}", CubeListBuilder.create(), PartPose.ZERO);\n'
for i, (g, mat, x, y, z, w, h, d, piv, rot) in enumerate(CUBES):
    w, h, d = sizes[i]; u, v = UV[i]; nm = 'glow' if g else 'solid'
    build += (f'        {nm}Data.addOrReplaceChild("c{i}", CubeListBuilder.create().texOffs({u}, {v}).addBox({f(x)}, {f(y)}, {f(z)}, {w}, {h}, {d}),\n'
              f'                PartPose.offsetAndRotation({", ".join(map(f, piv + rot))}));\n')
java = '''// Сгенерировано tools/gen_helm3d.py
package dev.echoes.client;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.echoes.EchoesMod;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;

/** Объёмный шлем Архитектора: рога, гребень, решётка, трубы кузни, светящиеся глаза и камень. */
public class ArchitectHelmFeature extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
    private static final ResourceLocation TEXTURE = EchoesMod.id("textures/entity/architect_helm.png");
    private static final int FULL_BRIGHT = 0xF000F0;
    private final ModelPart solid;
    private final ModelPart glow;

    public ArchitectHelmFeature(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> context) {
        super(context);
        MeshDefinition data = new MeshDefinition();
        PartDefinition root = data.getRoot();
''' + build + f'''        ModelPart model = LayerDefinition.create(data, {TW}, {TH}).bakeRoot();
        solid = model.getChild("solid");
        glow = model.getChild("glow");
    }}

    @Override
    public void render(PoseStack matrices, MultiBufferSource consumers, int light,
                       AbstractClientPlayer player, float limbAngle, float limbDistance, float tickDelta,
                       float time, float headYaw, float headPitch) {{
        if (player.isInvisible() || !player.getItemBySlot(EquipmentSlot.HEAD).is(EchoesMod.ARCHITECT_HELM.get())) return;
        var consumer = consumers.getBuffer(RenderType.entityCutoutNoCull(TEXTURE));
        matrices.pushPose();
        getParentModel().head.translateAndRotate(matrices);
        solid.render(matrices, consumer, light, OverlayTexture.NO_OVERLAY);
        glow.render(matrices, consumer, FULL_BRIGHT, OverlayTexture.NO_OVERLAY);
        matrices.popPose();
    }}
}}
'''
open('src/main/java/dev/echoes/client/ArchitectHelmFeature.java', 'w').write(java)

# ---------------- превью ----------------
if len(sys.argv) > 1:
    items = []
    def solid(x, y, z, w, h, d, col): items.append(((x, y, z, w, h, d), (0, 0, 0), (0, 0, 0), col))
    skin = (190, 140, 110)
    solid(-4, -8, -4, 8, 8, 8, skin)
    solid(-4, 0, -2, 8, 6, 4, (40, 40, 48))
    items.append(((-5, -9, -5, 10, 10, 10), (0, 0, 0), (0, 0, 0), ('L', faces_uv(0, 0, 8, 8, 8))))
    for i, c in enumerate(CUBES): items.append(((c[2], c[3], c[4]) + sizes[i], c[8], c[9], i))
    def render(yaw, elev=0.22, W=700, H=800, k=21):
        out = []
        for b, piv, rot, col in items:
            x, y, z, w, h, d = b
            F = {'north': ((x, y, z), (w, 0, 0), (0, h, 0)), 'south': ((x + w, y, z + d), (-w, 0, 0), (0, h, 0)),
                 'west': ((x, y, z + d), (0, 0, -d), (0, h, 0)), 'east': ((x + w, y, z), (0, 0, d), (0, h, 0)),
                 'up': ((x, y, z + d), (w, 0, 0), (0, 0, -d)), 'down': ((x, y + h, z), (w, 0, 0), (0, 0, d))}
            def tr(p):
                r = rotm(p, rot); return tuple(r[m] + piv[m] for m in range(3))
            uv = None; src = tex
            if isinstance(col, int): uv = faces_uv(*UV[col], *sizes[col])
            elif isinstance(col, tuple) and col[0] == 'L': uv, src = col[1], layer
            for nm, (o, du, dv) in F.items():
                if uv: fx, fy, fw, fh = uv[nm]; nu, nv = max(1, fw * 2), max(1, fh * 2)
                else: nu = nv = 4
                for i in range(nu):
                    for j in range(nv):
                        if uv:
                            cc = src.getpixel((int(fx + fw * (i + .5) / nu), int(fy + fh * (j + .5) / nv)))
                            if cc[3] == 0: continue
                            cc = cc[:3]
                        else: cc = col
                        q = []
                        for a, bb in ((i, j), (i + 1, j), (i + 1, j + 1), (i, j + 1)):
                            p = tr([o[m] + du[m] * a / nu + dv[m] * bb / nv for m in range(3)])
                            X = p[0] * math.cos(yaw) + p[2] * math.sin(yaw); Z = -p[0] * math.sin(yaw) + p[2] * math.cos(yaw); Y = -(p[1] + 4)
                            q.append((W / 2 - X * k, H / 2 - (Y * math.cos(elev) + Z * math.sin(elev)) * k, Z * math.cos(elev) - Y * math.sin(elev)))
                        glowing = isinstance(col, int) and CUBES[col][0]
                        sh = 1.0 if glowing else {'up': 1.2, 'down': 0.65, 'north': 1.0, 'south': 0.9}.get(nm, 0.8)
                        out.append((sum(p[2] for p in q) / 4, [(p[0], p[1]) for p in q], tuple(min(255, int(v * sh)) for v in cc)))
        im = Image.new('RGB', (W, H), (40, 38, 52)); dr = ImageDraw.Draw(im)
        for _, pts, cc in sorted(out, key=lambda e: -e[0]): dr.polygon(pts, fill=cc)
        return im
    sheet = Image.new('RGB', (2100, 800))
    for n, yaw in enumerate((0, 0.8, math.pi - 0.6)): sheet.paste(render(yaw), (n * 700, 0))
    sheet.save(sys.argv[1])
print('ok', len(CUBES), 'cubes')
