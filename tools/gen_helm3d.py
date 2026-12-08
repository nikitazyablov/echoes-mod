#!/usr/bin/env python3
"""Объёмный шлем Пепельного Архитектора: кубы -> текстура, Java-слой, базовый слой брони, превью.
Запуск из корня: python3 tools/gen_helm3d.py [preview.png]"""
import math, random, sys, os
from PIL import Image, ImageDraw
random.seed(7)
TW = TH = 128
CUBES0 = None
CUBES = []   # (glow, mat, x,y,z, w,h,d, pivot, rot)

def box(mat, x, y, z, w, h, d, pivot=(0, 0, 0), rot=(0, 0, 0)):
    CUBES.append((mat in ('ember', 'eye'), mat, x, y, z, w, h, d, pivot, rot))

def rotm(p, rot):
    a, b, g = rot; x, y, z = p
    y, z = y * math.cos(a) - z * math.sin(a), y * math.sin(a) + z * math.cos(a)
    x, z = x * math.cos(b) + z * math.sin(b), -x * math.sin(b) + z * math.cos(b)
    x, y = x * math.cos(g) - y * math.sin(g), x * math.sin(g) + y * math.cos(g)
    return (x, y, z)

# ---------------- модель: глухой кузнечный шлем-ведро (оболочка ±5): крестовая смотровая щель, рога, ржавые обручи ----------------
box('plate', -5.5, -9.8, -5.5, 11, 1, 11)                  # крышка
box('trim', -5.8, -8.4, -5.8, 12, 1, 12)                   # ржавый обруч у темени
box('trim', -5.8, -0.8, -5.8, 12, 1, 12)                   # ржавый обруч у шеи
# смотровая щель крестом: тёмная плита, глаза, вертикальная перемычка
box('hide', -4.5, -5.6, -6.0, 9, 3, 1)
box('hide', -1.5, -6.6, -6.0, 3, 6, 1)
box('plate', -1.0, -7.2, -6.5, 2, 9, 1)                    # перемычка
for s in (-1, 1):
    box('eye', 1.2 if s > 0 else -4.2, -4.8, -6.4, 3, 1, 1)
    box('eye', 1.2 if s > 0 else -4.2, -3.8, -6.4, 2, 1, 1)
    # ушные пластины с заклёпками
    box('plate', 5.0 if s > 0 else -6.0, -6.0, -3.0, 1, 5, 6)
    box('trim', 5.6 if s > 0 else -6.6, -4.2, -0.8, 1, 1, 2)
# нижние щели-дыхало
box('hide', -3.5, -1.8, -6.0, 7, 1, 1)
for x in (-2.0, -0.5, 1.0):
    box('ember', x, -1.8, -6.4, 1, 1, 1)
# невысокий гребень с раскалённой жилой и вентиляционные щели на крышке
box('plate', -1, -11.6, -3.5, 2, 2, 7)
box('ember', -0.5, -11.9, -3.0, 1, 1, 6)
for s_ in (-1, 1):
    box('ember', 2.0 if s_ > 0 else -4.0, -10.1, -2.5, 2, 1, 5)
    box('ember', 5.5 if s_ > 0 else -6.5, -5.0, -0.5, 1, 1, 1)
    box('ember', 5.5 if s_ > 0 else -6.5, -3.0, -0.5, 1, 1, 1)
# рога: толстое основание, дальше костяная дуга вверх и чуть вперёд
def horn(s):
    pos = (s * 5.0, -8.0, 0.0)
    chain = [(1.15, 0.0, 3, 3, 'plate'), (0.7, 0.05, 4, 3, 'bone'), (0.3, 0.2, 4, 2, 'bone'), (-0.05, 0.45, 4, 2, 'bone')]
    for i, (th, pitch, L, w, mat) in enumerate(chain):
        rot = (pitch, 0, s * th)
        box(mat, -w / 2, -L, -w / 2, w, L, w, pos, rot)
        if i == 1:
            box('trim', -w / 2 - 0.5, -2.5, -w / 2 - 0.5, w + 1, 1, w + 1, pos, rot)
        v = rotm((0, -L, 0), rot)
        pos = tuple(pos[i2] + v[i2] for i2 in range(3))
for s in (-1, 1): horn(s)
# затылок и воротник
box('hide', -4.5, -3.0, 5.0, 9, 3, 1)
box('plate', -3.5, -9.0, 5.0, 7, 5, 1)

# ---------------- текстуры ----------------
PAL = {'plate': [(150, 142, 148), (108, 101, 107), (74, 69, 75), (44, 40, 46)],
       'hide': [(84, 72, 72), (58, 49, 50), (38, 32, 33), (20, 16, 17)],
       'trim': [(190, 112, 62), (146, 82, 46), (104, 56, 34), (62, 34, 24)],
       'bone': [(244, 236, 216), (212, 200, 180), (166, 152, 138), (116, 100, 94)],
       'spike': [(122, 98, 86), (82, 64, 60), (54, 42, 44), (34, 26, 30)],
       'ember': [(255, 236, 150), (255, 150, 36), (232, 84, 12), (170, 44, 8)],
       'eye': [(255, 250, 200), (255, 222, 100), (255, 178, 44), (226, 128, 20)]}
def jit(c, n=5):
    d = random.randint(-n, n); return tuple(max(0, min(255, v + d)) for v in c)
def face(mat, w, h):
    # плотность как у кирасы: крупные пиксели, свет сверху слева, тень снизу справа
    P = PAL[mat]; im = Image.new('RGBA', (w, h))
    for x in range(w):
        for y in range(h):
            if mat in ('ember', 'eye'):
                i = 0 if (x, y) == (0, 0) else (2 if (x == w - 1 and w > 1) or (y == h - 1 and h > 1) else 1)
                if (x, y) == (w - 1, h - 1) and w > 1 and h > 1: i = 3
            else:
                i = 1 if random.random() < 0.6 else 2
                if y == 0 or x == 0: i = 0
                if (y == h - 1 and h > 1) or (x == w - 1 and w > 2): i = 3
                if mat == 'plate' and w >= 6 and h >= 6 and 2 <= x <= w - 3 and 2 <= y <= h - 3 and (x in (2, w - 3) or y in (2, h - 3)):
                    i = 3 if (x + y) % 5 else 2                  # вырезанная квадратная рамка, как у босса
            im.putpixel((x, y), P[i] + (255,))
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

# базовый слой: слоёные кованые плиты со швами и ржавой полосой (как броня босса)
K = {'o': (20, 17, 19), 'd': (46, 42, 47), 'm': (76, 71, 77), 'l': (108, 101, 107), 'h': (150, 142, 148), 'r': (190, 112, 62), 'R': (146, 82, 46), 'e': (255, 130, 28)}
layer = Image.new('RGBA', (64, 32), (0, 0, 0, 0))
def plates(x0, y0, w, h, shift=0, band=None):
    rows = ('hllm', 'lmmd', 'oddo')
    for j in range(h):
        for i in range(w):
            ch = rows[j % 3][(i + shift + (2 if (j // 3) % 2 else 0)) % 4]
            if j % 3 == 2: ch = 'o'
            if band is not None and j == band: ch = 'r'
            if band is not None and j == band + 1: ch = 'R'
            layer.putpixel((x0 + i, y0 + j), K[ch] + (255,))
plates(8, 0, 8, 8); plates(16, 0, 8, 8, 1)
plates(0, 8, 8, 8, 1); plates(16, 8, 8, 8, 3); plates(24, 8, 8, 8, 2); plates(8, 8, 8, 8, 0)
for (fx, fy) in ((8, 8), (0, 8), (16, 8), (24, 8)):
    for x in (1, 4, 6): layer.putpixel((fx + x, fy + 2), K['e'] + (255,))
for x in (2, 5): layer.putpixel((8 + x, 3), K['e'] + (255,)); layer.putpixel((16 + x, 3), K['e'] + (255,))
layer.save(ROOT + 'models/armor/ashen_architect_layer_1.png')

# иконка предмета
ICON = ["................", ".GB..........BG.", ".BBK........KBB.", "..BBKKKKKKKKBB..", "...KKMLLLLMKK...",
        "..KMLHHLLLLDMK..", "..KMLLLLLLLDDK..", "..KDKKKKKKKKDK..", "..KDKOYOOYOKDK..", "..KDKKKDDKKKDK..",
        "..KMLLKDDKLDDK..", "..KMLDKDDKDDDK..", "..KDDDKDDKDDEK..", "...KKKKDDKKKK...", "................", "................"]
IC = {'K': (14, 11, 11), 'D': (28, 26, 27), 'M': (46, 44, 46), 'L': (66, 63, 65), 'H': (96, 92, 94), 'B': (214, 202, 182),
      'G': (232, 220, 200), 'O': (255, 160, 40), 'Y': (255, 236, 150), 'E': (112, 62, 42)}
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
