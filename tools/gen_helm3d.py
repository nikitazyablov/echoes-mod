#!/usr/bin/env python3
"""Объёмный шлем Пепельного Архитектора: кубы -> текстура, Java-слой, базовый слой брони, превью.
Запуск из корня: python3 tools/gen_helm3d.py [preview.png]"""
import math, random, sys, os
from PIL import Image, ImageDraw
random.seed(7)
TW = TH = 256
CUBES0 = None
CUBES = []   # (glow, mat, x,y,z, w,h,d, pivot, rot)

S = 2   # плотность текстуры: 2 текселя на единицу модели, модель в игре уменьшается вдвое
def box(mat, x, y, z, w, h, d, pivot=(0, 0, 0), rot=(0, 0, 0)):
    CUBES.append((mat in ('ember', 'eye', 'lava', 'crack'), mat, x * S, y * S, z * S, w * S, h * S, d * S, tuple(v * S for v in pivot), rot))

def rotm(p, rot):
    a, b, g = rot; x, y, z = p
    y, z = y * math.cos(a) - z * math.sin(a), y * math.sin(a) + z * math.cos(a)
    x, z = x * math.cos(b) + z * math.sin(b), -x * math.sin(b) + z * math.cos(b)
    x, y = x * math.cos(g) - y * math.sin(g), x * math.sin(g) + y * math.cos(g)
    return (x, y, z)

# ---------------- модель по концепту: тёмный блочный шлем, медные рамки, лавовый шов на темени, толстые рога с лавовыми кончиками ----------------
box('basalt', -5.5, -9.8, -5.5, 11, 1, 11)                          # крышка
# раскалённый шов по темени в медной оправе
box('ember', -1.5, -10.9, -4.5, 3, 1, 9)
for x in (-2.5, 1.5): box('trim', x, -11.1, -5.0, 1, 2, 10)
box('trim', -2.5, -11.1, -5.6, 5, 2, 1)
box('trim', -2.5, -11.1, 4.6, 5, 2, 1)
# шипы на макушке
for sx in (-1, 1):
    for k, (z, h) in enumerate(((-3.0, 2), (-0.5, 3), (2.0, 2))):
        box('basalt', (2.8 if sx > 0 else -3.8), -9.8 - h, z, 1, h, 1)
# раскалённая полоса по лбу вниз с медными рейками
box('ember', -1.5, -10.4, -6.0, 3, 4, 1)
for x in (-2.5, 1.5): box('trim', x, -10.8, -6.2, 1, 5, 1)
# нос и глаза в нише под тяжёлыми бровями
box('hide', -4.5, -6.0, -6.0, 9, 3, 1)
for s in (-1, 1):
    box('eye', 0.8 if s > 0 else -4.8, -4.7, -6.5, 4, 1, 1)
    box('crack', 0.8 if s > 0 else -4.8, -3.7, -6.45, 4, 1, 1)
    box('basalt', -2, -1, -1, 4, 2, 2, (s * 2.6, -6.3, -6.2), (0, 0, -s * 0.3))   # угрюмая бровь
    # нижние лицевые плиты в медных рамках
    xs = 1.0 if s > 0 else -5.0
    box('plate', xs, -3.0, -6.2, 4, 4, 1)
    box('trim', xs - (0.5 if s < 0 else -0.5), -3.6, -6.6, 5, 1, 1)
    box('trim', (-5.5 if s < 0 else 4.5), -3.6, -6.6, 1, 5, 1)
    # боковые плиты в рамках и шип-плавник у виска
    sx = 5.0 if s > 0 else -6.0
    box('plate', sx, -6.0, -3.0, 1, 6, 6)
    box('trim', sx + (0.6 if s > 0 else -0.6), -6.2, -3.4, 1, 1, 7)
    box('trim', sx + (0.6 if s > 0 else -0.6), -6.2, -3.4, 1, 7, 1)
    box('basalt', -0.5, -2.0, -0.5, 1, 3, 1, (s * 6.2, -4.0, -2.0), (0, 0, -s * 1.2))
# подбородок
# рога: толстые, тёмные, с лавовыми кончиками
def horn(s):
    pos = (s * 5.0, -7.2, 0.0)
    chain = [(1.3, 0.0, 2, 5, 'horn'), (0.9, 0.0, 3, 5, 'horn'), (0.5, 0.0, 3, 4, 'horn'), (0.15, 0.0, 3, 4, 'horn'), (-0.1, 0.0, 3, 4, 'lava'), (-0.25, 0.0, 2, 3, 'lava')]
    for i, (th, pitch, L, w, mat) in enumerate(chain):
        rot = (pitch, 0, s * th)
        ext = 0
        box(mat, -w / 2, -(L + ext), -w / 2, w, L + ext, w, pos, rot)
        v = rotm((0, -L, 0), rot)
        pos = tuple(pos[i2] + v[i2] for i2 in range(3))
for s in (-1, 1): horn(s)
# пара шипов ближе к затылку
for s_ in (-1, 1):
    box('basalt', -0.5, -3, -0.5, 1, 3, 1, (s_ * 2.4, -9.8, 3.2), (-0.55, 0, s_ * 0.15))
# затылок
box('hide', -4.5, -3.0, 5.0, 9, 3, 1)
box('basalt', -3.5, -9.0, 5.0, 7, 5, 1)
box('trim', -4.5, -9.4, 5.6, 9, 1, 1)

# ---------------- текстуры ----------------
PAL = {'plate': [(100, 86, 98), (72, 58, 68), (50, 38, 46), (28, 18, 24)],
       'basalt': [(96, 82, 94), (66, 54, 64), (46, 34, 42), (26, 16, 22)],
       'horn': [(104, 90, 104), (74, 60, 72), (54, 40, 50), (32, 22, 30)],
       'hide': [(56, 40, 48), (38, 26, 34), (26, 16, 22), (14, 8, 12)],
       'char': [(70, 52, 46), (44, 33, 31), (30, 22, 22), (16, 12, 12)],
       'crack': [(255, 150, 40), (214, 100, 24), (170, 70, 16), (120, 44, 10)],
       'trim': [(184, 104, 56), (156, 88, 56), (122, 62, 44), (88, 42, 32)],
       'bone': [(244, 236, 216), (212, 200, 180), (166, 152, 138), (116, 100, 94)],
       'ember': [(248, 216, 90), (248, 150, 40), (248, 96, 24), (216, 56, 20)],
       'lava': [(248, 216, 90), (248, 168, 44), (248, 108, 24), (232, 60, 20)],
       'eye': [(248, 200, 72), (248, 152, 40), (248, 110, 24), (216, 64, 20)]}
def jit(c, n=5):
    d = random.randint(-n, n); return tuple(max(0, min(255, v + d)) for v in c)
def _hash(ix, iy, seed):
    n = (ix * 374761393 + iy * 668265263 + seed * 2147483647) & 0xFFFFFFFF
    n = ((n ^ (n >> 13)) * 1274126177) & 0xFFFFFFFF
    return ((n ^ (n >> 16)) & 0xFFFF) / 65535.0
def vnoise(x, y, seed, cell=4):
    gx, gy = x / cell, y / cell; ix, iy = int(math.floor(gx)), int(math.floor(gy)); fx, fy = gx - ix, gy - iy
    fx, fy = fx * fx * (3 - 2 * fx), fy * fy * (3 - 2 * fy)
    a, b = _hash(ix, iy, seed), _hash(ix + 1, iy, seed); c, d = _hash(ix, iy + 1, seed), _hash(ix + 1, iy + 1, seed)
    return (a * (1 - fx) + b * fx) * (1 - fy) + (c * (1 - fx) + d * fx) * fy
SEED = [1]
def face(mat, w, h):
    # плотный пиксель-арт: мягкие пятна камня, фаска по краям, вдавленная панель на плитах
    SEED[0] += 1; sd = SEED[0]
    P = PAL[mat]; im = Image.new('RGBA', (w, h))
    for x in range(w):
        for y in range(h):
            if mat == 'lava':
                i = min(3, int((y + 0.6 * vnoise(x, y, sd, 3) * 3) * 4 / max(1, h)))
            elif mat in ('ember', 'eye', 'crack'):
                n = vnoise(x, y, sd, 3)
                i = 0 if n > 0.62 else 1
                if y >= h - 1 and h > 2 or x >= w - 1 and w > 2: i = 2
            else:
                n = vnoise(x, y, sd, 4) * 0.75 + vnoise(x, y, sd + 50, 2) * 0.25
                i = 1
                if n < 0.38: i = 2
                elif n > 0.66: i = 0 if mat != 'bone' else 0
                if mat == 'bone' and h >= 6 and y % 6 == 5: i = 2
                if mat == 'plate' and w >= 8 and h >= 8:
                    # вдавленная панель с фаской
                    if 2 <= x <= w - 3 and 2 <= y <= h - 3:
                        edge_t = (y == 2 or x == 2); edge_b = (y == h - 3 or x == w - 3)
                        if edge_b: i = 0 if False else 1
                        if edge_t: i = 3
                        if (y == h - 3 or x == w - 3) and not edge_t: i = 0
                    if w >= 12 and h >= 12 and w // 2 - 1 <= x <= w // 2 and h // 2 - 1 <= y <= h // 2: i = 3
                if y == 0 or x == 0: i = 0
                if (y == h - 1 and h > 1) or (x == w - 1 and w > 2): i = 3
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
K = {'o': (22, 20, 24), 'd': (46, 43, 49), 'm': (72, 68, 75), 'l': (96, 92, 99), 'h': (122, 117, 125), 'r': (196, 112, 58), 'R': (142, 80, 42), 'e': (255, 130, 28)}
layer = Image.new('RGBA', (128, 64), (0, 0, 0, 0))
def plates(x0, y0, groove=False):
    SEED[0] += 1
    t = face('basalt', 16, 16)
    # в слое шлема нет гладкой вмятины, только фаска и пятна: поверх рисуем два шва
    for i in range(16):
        t.putpixel((i, 7), PAL['basalt'][3] + (255,)); t.putpixel((i, 8), PAL['basalt'][1] + (255,))
        t.putpixel((7, i), PAL['basalt'][3] + (255,)); t.putpixel((8, i), PAL['basalt'][1] + (255,))
    if groove:
        for i in range(16): t.putpixel((7, i), PAL['hide'][3] + (255,)); t.putpixel((8, i), PAL['hide'][3] + (255,))
    layer.paste(t, (x0, y0))
plates(16, 0, True); plates(32, 0)
plates(0, 16); plates(32, 16); plates(48, 16); plates(16, 16)
layer.save(ROOT + 'models/armor/ashen_architect_layer_1.png')

# иконка предмета
ICON = ["..YO........OY..", "..OR........RO..", ".KMMK......KMMK.", ".KMLMK....KMLMK.", "..KMLMKKKKMLMK..",
        "...KMLEOOELMK...", "..KMMKEOOEKMMK..", "..KLOMKKKKMOLK..", "..KEMMKDDKMMEK..", "..KEHMKDDKMHEK..",
        "..KEMMKDDKMMEK..", "...KKKK..KKKK...", "................", "................", "................", "................"]
IC = {'K': (22, 20, 24), 'D': (46, 43, 49), 'M': (72, 68, 75), 'L': (96, 92, 99), 'H': (122, 117, 125), 'E': (196, 112, 58),
      'O': (255, 150, 36), 'Y': (255, 236, 150), 'R': (220, 60, 10)}
ic = Image.new('RGBA', (16, 16), (0, 0, 0, 0))
for y, r in enumerate(ICON):
    for x, ch in enumerate(r):
        if ch != '.': ic.putpixel((x, y), IC[ch] + (255,))
ic.save(ROOT + 'item/ashen_architect_helmet.png')


# ---------------- 3D-модель предмета (инвентарь, земля, рука): те же кубы, повороты заменены на габаритные коробки ----------------
import json
def item_model():
    k = 0.3
    els = []
    for i, (g, mat, x, y, z, w, h, d, piv, rot) in enumerate(CUBES):
        corners = [(x + dx * w, y + dy * h, z + dz * d) for dx in (0, 1) for dy in (0, 1) for dz in (0, 1)]
        pts = []
        for c in corners:
            r = rotm(c, rot); pts.append((r[0] + piv[0], r[1] + piv[1], r[2] + piv[2]))
        mn = [min(p[a] for p in pts) for a in range(3)]; mx = [max(p[a] for p in pts) for a in range(3)]
        fx0, fx1 = 8 + mn[0] * k, 8 + mx[0] * k
        fy0, fy1 = 8 - (mx[1] + 8) * k, 8 - (mn[1] + 8) * k
        fz0, fz1 = 8 + mn[2] * k, 8 + mx[2] * k
        for a in (0, 1, 2):
            pass
        if fx1 - fx0 < 0.2: fx1 = fx0 + 0.2
        if fy1 - fy0 < 0.2: fy1 = fy0 + 0.2
        if fz1 - fz0 < 0.2: fz1 = fz0 + 0.2
        uv = faces_uv(*UV[i], *sizes[i])
        faces = {}
        for nm in ('north', 'south', 'east', 'west', 'up', 'down'):
            ux, uy, uw, uh = uv[nm]
            faces[nm] = {'uv': [round(ux * 16 / TW, 3), round(uy * 16 / TH, 3), round((ux + uw) * 16 / TW, 3), round((uy + uh) * 16 / TH, 3)], 'texture': '#0'}
        els.append({'from': [round(fx0, 3), round(fy0, 3), round(fz0, 3)], 'to': [round(fx1, 3), round(fy1, 3), round(fz1, 3)], 'faces': faces})
    model = {'gui_light': 'side', 'textures': {'0': 'echoes:item/ashen_architect_helmet_3d', 'particle': 'echoes:item/ashen_architect_helmet_3d'},
             'elements': els,
             'display': {'gui': {'rotation': [28, 215, 0], 'translation': [0, -1, 0], 'scale': [0.95, 0.95, 0.95]},
                         'ground': {'rotation': [0, 0, 0], 'translation': [0, 2, 0], 'scale': [0.5, 0.5, 0.5]},
                         'fixed': {'rotation': [0, 180, 0], 'translation': [0, 0, 0], 'scale': [0.8, 0.8, 0.8]},
                         'thirdperson_righthand': {'rotation': [0, 0, 0], 'translation': [0, 3, 1], 'scale': [0.5, 0.5, 0.5]},
                         'firstperson_righthand': {'rotation': [0, 200, 0], 'translation': [1, 2, 0], 'scale': [0.6, 0.6, 0.6]},
                         'head': {'rotation': [0, 0, 0], 'translation': [0, 14, 0], 'scale': [1, 1, 1]}}}
    json.dump(model, open('src/main/resources/assets/echoes/models/item/ashen_architect_helmet.json', 'w'), indent=1)
    tex.save(ROOT + 'item/ashen_architect_helmet_3d.png')
item_model()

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
import net.minecraft.client.Minecraft;
import net.minecraft.core.particles.ParticleTypes;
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
    private int lastTick = -1;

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
        // парящие угольки над рогами (не в первом лице у себя, чтобы не мешали)
        Minecraft mc = Minecraft.getInstance();
        if (player.tickCount != lastTick && !(player == mc.player && mc.options.getCameraType().isFirstPerson())) {{
            lastTick = player.tickCount;
            var rnd = player.getRandom();
            if (rnd.nextFloat() < 0.22f) {{
                double a = Math.toRadians(player.yBodyRot);
                double sideSign = rnd.nextBoolean() ? 1 : -1;
                double ox = Math.cos(a) * 0.33 * sideSign, oz = Math.sin(a) * 0.33 * sideSign;
                player.level().addParticle(ParticleTypes.SMALL_FLAME, player.getX() + ox, player.getEyeY() + 0.55 + rnd.nextFloat() * 0.15,
                        player.getZ() + oz, 0.0, 0.012 + rnd.nextFloat() * 0.01, 0.0);
            }}
        }}
        var consumer = consumers.getBuffer(RenderType.entityCutoutNoCull(TEXTURE));
        matrices.pushPose();
        getParentModel().head.translateAndRotate(matrices);
        matrices.scale(0.5f, 0.5f, 0.5f);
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
    solid(-8, -16, -8, 16, 16, 16, skin)
    solid(-8, 0, -4, 16, 12, 8, (40, 40, 48))
    items.append(((-10, -18, -10, 20, 20, 20), (0, 0, 0), (0, 0, 0), ('L', faces_uv(0, 0, 16, 16, 16))))
    for i, c in enumerate(CUBES): items.append(((c[2], c[3], c[4]) + sizes[i], c[8], c[9], i))
    def render(yaw, elev=0.22, W=700, H=800, k=10.5):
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
                            X = p[0] * math.cos(yaw) + p[2] * math.sin(yaw); Z = -p[0] * math.sin(yaw) + p[2] * math.cos(yaw); Y = -(p[1] + 8)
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
