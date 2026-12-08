#!/usr/bin/env python3
"""Шлем Пепельного Архитектора по концепту: тёмный базальтовый шлем с медными рамками,
лавовой полосой по темени, бровями над светящимися глазами и толстыми ступенчатыми рогами с лавовыми кончиками.

Вся геометрия — прямые кубы без поворотов, поэтому модель на голове (ModelPart) и модель предмета (JSON)
выглядят одинаково. Единицы — пиксели головы (голова 8x8x8: x -4..4, y -8..0, перёд = -z).
Выдаёт: текстура шлема, текстура предмета, JSON-модель предмета, Java-слой рендера, базовый слой брони, иконка.
Запуск из корня репозитория: python3 tools/gen_helmet.py [preview.png]
"""
import json
import math
import os
import random
import sys

import numpy as np
from PIL import Image

S = 2                  # текселей на единицу; в игре модель уменьшается вдвое
TW = TH = 512
ROOT = 'src/main/resources/assets/echoes/'
CUBES = []             # dict: mat, heat, glow, box (x0,y0,z0,x1,y1,z1)
GLOW_MATS = ('lava', 'eye')


def B(mat, x0, y0, z0, x1, y1, z1, heat=0.0):
    CUBES.append({'mat': mat, 'heat': heat, 'glow': mat in GLOW_MATS, 'box': (x0, y0, z0, x1, y1, z1)})


def M(mat, x0, y0, z0, x1, y1, z1, heat=0.0):
    """Куб и его зеркальная копия по x."""
    B(mat, x0, y0, z0, x1, y1, z1, heat)
    if abs(x0 + x1) > 1e-6:
        B(mat, -x1, y0, z0, -x0, y1, z1, heat)


def snap(v):
    return round(v * 2) / 2.0


# ================================================================ геометрия
def build():
    CUBES.clear()
    # --- корпус: макушка, боковые и задняя плиты
    B('basalt', -5, -9.5, -5, 5, -8, 5)                                        # макушка
    M('plate', 4, -8, -4.5, 5.2, 0.5, 4.5)                                     # боковые плиты
    B('plate', -5, -8, 4, 5, 0.5, 5.2)                                         # затылочная плита
    B('hide', -4, -8, -4, 4, 0.5, 4)                                           # тёмная подкладка внутри
    # --- лавовая полоса по темени в медной оправе (спереди назад) и вниз по лбу
    B('lava', -1, -10.4, -5.4, 1, -9.5, 5.4, 0.1)
    M('trim', 1, -10.8, -5.6, 1.9, -9.5, 5.6)
    B('trim', -1.9, -10.8, -5.9, 1.9, -9.5, -5.1)
    B('trim', -1.9, -10.8, 5.1, 1.9, -9.5, 5.9)
    B('lava', -1, -9.5, -5.9, 1, -7.4, -5.2, 0.15)                             # полоса по лбу
    M('trim', 1, -9.8, -6.0, 1.9, -7.2, -5.1)
    B('lava', -1, -9.5, 5.2, 1, -4.5, 5.6, 0.3)                                # и по затылку
    M('trim', 1, -9.8, 5.0, 1.9, -4.3, 5.8)
    # --- шипы на макушке
    for z, h in ((-3.0, 2.0), (0.0, 3.0), (3.0, 2.0)):
        M('basalt', 2.5, -9.5 - h, z - 0.5, 3.5, -9.5, z + 0.5)
        M('basalt', 2.75, -10.0 - h, z - 0.25, 3.25, -9.5 - h, z + 0.25)
    # --- брови: тяжёлые, ступенькой вниз к носу (угрюмый взгляд)
    M('basalt', 1.8, -7.8, -5.8, 5.4, -6.4, -4.4)
    M('basalt', 0.6, -7.0, -5.8, 1.8, -5.8, -4.4)
    M('trim', 1.8, -7.9, -5.95, 5.5, -7.5, -5.6)
    # --- глаза в нише под бровями
    M('void', 1.4, -5.8, -4.8, 4.4, -4.4, -4.2)
    M('eye', 1.6, -5.5, -5.0, 4.2, -4.6, -4.4, 0.1)
    # --- щёчные плиты в медных рамках
    M('plate', 1.6, -4.4, -5.3, 5.2, 0.5, -4.2)
    M('trim', 1.4, -4.7, -5.6, 5.4, -4.1, -5.0)                                # верхняя рамка
    M('trim', 4.8, -4.6, -5.6, 5.5, 0.9, -5.0)                                 # внешняя рамка
    M('trim', 1.4, -4.6, -5.8, 2.1, 1.4, -5.0)                                 # внутренняя «носовая» рамка, длинная
    M('trim', 1.4, 0.2, -5.6, 5.5, 0.9, -5.0)                                  # нижняя рамка
    M('hide', 3.0, -2.6, -5.5, 4.0, -1.6, -5.2)                                # заклёпка
    # проём по центру лица (тёмный)
    B('void', -1.6, -5.8, -4.8, 1.6, 0.5, -4.1)
    # --- нижний медный кант вдоль краёв
    M('trim', 4.8, 0.2, -5.6, 5.6, 0.9, 5.4)
    B('trim', -5.6, 0.2, 4.8, 5.6, 0.9, 5.6)
    # --- боковые накладки с рамкой и «плавники» у висков
    M('trim', 5.2, -7.6, -4.6, 5.9, -7.0, 4.6)
    M('trim', 5.2, -0.3, -4.6, 5.9, 0.3, 4.6)
    M('trim', 5.2, -7.6, -4.6, 5.9, 0.3, -3.9)
    M('trim', 5.2, -7.6, 3.9, 5.9, 0.3, 4.6)
    M('hide', 5.4, -4.2, -0.6, 6.0, -3.2, 0.6)
    M('basalt', 5.2, -3.8, 0.4, 7.4, -2.8, 2.4)
    M('basalt', 7.4, -3.6, 1.0, 8.6, -3.0, 2.0)
    M('basalt', 8.6, -3.4, 1.3, 9.4, -3.1, 1.8)
    # --- рога: ступенчатая дуга наружу и вверх, толстые, с лавовыми кончиками
    horn_root_ring()
    for sgn in (1, -1):
        horn(sgn)
    # --- пара шипов ближе к затылку
    for z in (3.4, 4.6):
        M('basalt', 2.2, -11.0 if z > 4 else -10.4, z - 0.5, 3.2, -9.5, z + 0.5)


def horn_root_ring():
    M('trim', 4.6, -9.8, -2.4, 5.8, -5.8, 2.4)


HORN_PTS = [(5.0, -7.8), (7.6, -8.6), (9.6, -10.6), (10.3, -13.6), (9.6, -16.6), (8.0, -19.0), (6.6, -20.4)]


def catmull(pts, n=14):
    out = []
    P = [pts[0]] + list(pts) + [pts[-1]]
    for i in range(1, len(P) - 2):
        p0, p1, p2, p3 = P[i - 1], P[i], P[i + 1], P[i + 2]
        for k in range(n):
            t = k / n
            out.append(tuple(0.5 * ((2 * p1[j]) + (-p0[j] + p2[j]) * t + (2 * p0[j] - 5 * p1[j] + 4 * p2[j] - p3[j]) * t * t
                                    + (-p0[j] + 3 * p1[j] - 3 * p2[j] + p3[j]) * t ** 3) for j in range(2)))
    out.append(pts[-1])
    return out


def horn(sgn):
    path = catmull(HORN_PTS, 10)
    n = len(path)
    last = None
    placed = []
    for i, (px, py) in enumerate(path):
        t = i / (n - 1)
        th = snap(4.4 - 2.6 * t ** 0.85)
        cx, cy = snap(px), snap(py)
        key = (cx, cy, th)
        if last and abs(cx - last[0]) < 0.9 and abs(cy - last[1]) < 0.9:
            continue
        last = (cx, cy)
        placed.append((cx, cy, th, t))
    for (cx, cy, th, t) in placed:
        hz = snap(th * 0.5)
        x0, x1 = cx - th / 2, cx + th / 2
        y0, y1 = cy - th / 2, cy + th / 2
        if t < 0.74:
            mat, heat = 'horn', 0.0
        else:
            mat, heat = 'lava', max(0.0, 0.85 - (t - 0.74) / 0.26 * 0.85)
        if sgn > 0:
            B(mat, x0, y0, -hz, x1, y1, hz, heat)
        else:
            B(mat, -x1, y0, -hz, -x0, y1, hz, heat)


# ================================================================ текстуры
PAL = {
    'basalt': [(112, 102, 116), (86, 77, 90), (62, 54, 68), (40, 34, 46)],
    'plate': [(108, 98, 112), (82, 73, 86), (58, 51, 64), (36, 31, 42)],
    'horn': [(120, 108, 122), (92, 82, 96), (66, 58, 72), (42, 36, 48)],
    'hide': [(44, 38, 50), (32, 27, 38), (22, 18, 28), (14, 11, 18)],
    'void': [(18, 14, 22), (14, 11, 18), (10, 8, 14), (8, 6, 10)],
    'trim': [(226, 146, 84), (186, 108, 58), (140, 76, 44), (96, 50, 32)],
    'lava': [(255, 244, 150), (255, 196, 58), (255, 128, 28), (214, 66, 18)],
    'eye': [(255, 226, 110), (255, 170, 44), (240, 108, 26), (190, 58, 18)],
}


def _h(ix, iy, seed):
    n = (ix * 374761393 + iy * 668265263 + seed * 2147483647) & 0xFFFFFFFF
    n = ((n ^ (n >> 13)) * 1274126177) & 0xFFFFFFFF
    return ((n ^ (n >> 16)) & 0xFFFF) / 65535.0


def vnoise(x, y, seed, cell):
    gx, gy = x / cell, y / cell
    ix, iy = int(math.floor(gx)), int(math.floor(gy))
    fx, fy = gx - ix, gy - iy
    fx, fy = fx * fx * (3 - 2 * fx), fy * fy * (3 - 2 * fy)
    a, b = _h(ix, iy, seed), _h(ix + 1, iy, seed)
    c, d = _h(ix, iy + 1, seed), _h(ix + 1, iy + 1, seed)
    return (a * (1 - fx) + b * fx) * (1 - fy) + (c * (1 - fx) + d * fx) * fy


def face_img(mat, w, h, seed, heat=0.0, name='front'):
    """Пиксель-арт грань: мягкие пятна камня в 4 тона, фаска света сверху-слева, вдавленная панель на плитах."""
    P = PAL[mat]
    im = Image.new('RGBA', (w, h))
    for x in range(w):
        for y in range(h):
            if mat in ('lava', 'eye'):
                v = y / max(1, h - 1)
                n = vnoise(x, y, seed, 3) * 0.55 + vnoise(x, y, seed + 9, 1.6) * 0.45
                heat_v = heat + (v * 0.22 if mat == 'lava' else 0.0) + (n - 0.5) * 0.3
                if mat == 'eye':
                    heat_v = 0.0 + (n - 0.5) * 0.35 + (abs(x - w / 2) / max(1, w / 2)) * 0.5
                i = max(0, min(3, int(heat_v * 4)))
                if (x in (0, w - 1) or y in (0, h - 1)) and w > 2 and h > 2:
                    i = min(3, i + 1)
                im.putpixel((x, y), P[i] + (255,))
                continue
            n = vnoise(x, y, seed, 6) * 0.5 + vnoise(x, y, seed + 31, 2.4) * 0.3 + vnoise(x * 0.35, y * 1.6, seed + 5, 3) * 0.2
            i = 1
            if n < 0.38:
                i = 2
            elif n > 0.62:
                i = 0
            if n < 0.24:
                i = 3
            col = None
            if mat == 'horn':
                ring = (y + int(vnoise(x, y, seed + 2, 5) * 2)) % 5
                if ring == 0:
                    i = 3
                elif ring == 1:
                    i = max(i, 2)
                elif ring == 3:
                    i = max(0, i - 1)
                if x > w * 0.6:
                    i = min(3, i + 1)
                if x < w * 0.25 and ring in (2, 3):
                    i = 0
            if mat == 'trim':
                i = 1
                if y <= 1 and h > 3:
                    i = 0
                if y >= h - 2 and h > 3:
                    i = 2
                if n < 0.34:
                    i = min(3, i + 1)
                if n > 0.66:
                    i = 0
                if vnoise(x * 2.2, y * 0.6, seed + 77, 2) > 0.8:
                    i = 3
            if mat in ('hide', 'void'):
                i = 1 if n > 0.5 else 2
            if mat == 'plate' and w >= 8 and h >= 8:
                if 2 <= x <= w - 3 and 2 <= y <= h - 3:
                    if y == 2 or x == 2:
                        i = 3
                    elif y == h - 3 or x == w - 3:
                        i = 0
                    elif n < 0.5:
                        i = 2
                if (x in (4, w - 5)) and (y in (4, h - 5)):
                    i = 0
            if mat in ('basalt', 'plate', 'horn'):
                r = abs(vnoise(x, y, seed + 400, 7) - 0.5)
                r2 = abs(vnoise(x, y, seed + 401, 3.5) - 0.5)
                if r < 0.010 and r2 < 0.12 and w > 3 and h > 3:
                    col = (222, 92, 28) if r < 0.005 else (150, 52, 24)
                elif r2 < 0.012 and n < 0.4 and w > 4 and h > 4:
                    col = P[3]
            if mat not in ('hide', 'void', 'trim'):
                if (y == 0 or x == 0) and w > 2 and h > 2:
                    i = max(0, i - 1)
                if (y == h - 1 or x == w - 1) and w > 2 and h > 2:
                    i = min(3, i + 1)
            if mat == 'trim' and w > 3 and h > 3 and x % 5 == 2 and y % 5 == 2:
                col = (255, 214, 140)
            im.putpixel((x, y), (col or P[i]) + (255,))
    return im


def faces_uv(u, v, w, h, d):
    return {'top': (u + d, v, w, d), 'bottom': (u + d + w, v, w, d), 'right': (u, v + d, d, h), 'front': (u + d, v + d, w, h),
            'left': (u + d + w, v + d, d, h), 'back': (u + 2 * d + w, v + d, w, h)}


def sizes_of(c):
    x0, y0, z0, x1, y1, z1 = c['box']
    return (max(1, round((x1 - x0) * S)), max(1, round((y1 - y0) * S)), max(1, round((z1 - z0) * S)))


def pack():
    sizes = [sizes_of(c) for c in CUBES]
    uv = [None] * len(CUBES)
    sx = sy = row = 0
    for i in sorted(range(len(CUBES)), key=lambda i: -(sizes[i][1] + sizes[i][2])):
        w, h, d = sizes[i]
        fw, fh = 2 * (w + d), h + d
        if sx + fw > TW:
            sx, sy, row = 0, sy + row + 1, 0
        assert sy + fh <= TH, ('текстура заполнена', i)
        uv[i] = (sx, sy)
        sx += fw + 1
        row = max(row, fh)
    return sizes, uv


def paint(sizes, uv):
    tex = Image.new('RGBA', (TW, TH), (0, 0, 0, 0))
    for i, c in enumerate(CUBES):
        w, h, d = sizes[i]
        for nm, (fx, fy, fw, fh) in faces_uv(*uv[i], w, h, d).items():
            tex.paste(face_img(c['mat'], fw, fh, 100 + i * 7 + len(nm), c['heat'], nm), (fx, fy))
    return tex


# ================================================================ модель предмета (JSON)
def item_model(sizes, uv):
    k = 0.5
    els = []
    for i, c in enumerate(CUBES):
        x0, y0, z0, x1, y1, z1 = c['box']
        # x зеркалим: в JSON грань north читается слева направо в сторону -x, как у перёда модели
        fx0, fx1 = 8 - x1 * k, 8 - x0 * k
        fy0, fy1 = 8 - (y1 + 9.75) * k, 8 - (y0 + 9.75) * k
        fz0, fz1 = 8 + z0 * k, 8 + z1 * k
        u = faces_uv(*uv[i], *sizes[i])
        def r(name):
            ux, uy, uw, uh = u[name]
            return {'uv': [round(ux * 16 / TW, 4), round(uy * 16 / TH, 4), round((ux + uw) * 16 / TW, 4), round((uy + uh) * 16 / TH, 4)],
                    'texture': '#0'}
        els.append({'from': [round(fx0, 3), round(fy0, 3), round(fz0, 3)], 'to': [round(fx1, 3), round(fy1, 3), round(fz1, 3)],
                    'faces': {'north': r('front'), 'south': r('back'), 'east': r('right'), 'west': r('left'), 'up': r('top'), 'down': r('bottom')}})
    model = {'gui_light': 'front', 'textures': {'0': 'echoes:item/ashen_architect_helmet_3d', 'particle': 'echoes:item/ashen_architect_helmet_3d'},
             'elements': els,
             'display': {'gui': {'rotation': [24, 215, 0], 'translation': [0, -0.5, 0], 'scale': [0.9, 0.9, 0.9]},
                         'ground': {'rotation': [0, 0, 0], 'translation': [0, 2, 0], 'scale': [0.5, 0.5, 0.5]},
                         'fixed': {'rotation': [0, 180, 0], 'translation': [0, 0, 0], 'scale': [0.8, 0.8, 0.8]},
                         'thirdperson_righthand': {'rotation': [0, 0, 0], 'translation': [0, 3, 1], 'scale': [0.5, 0.5, 0.5]},
                         'firstperson_righthand': {'rotation': [0, 200, 0], 'translation': [1, 2, 0], 'scale': [0.6, 0.6, 0.6]},
                         'head': {'rotation': [0, 0, 0], 'translation': [0, 14, 0], 'scale': [1, 1, 1]}}}
    return model


# ================================================================ Java
def java_source(sizes, uv):
    def f(v):
        return ('%g' % v) + 'f'
    build_s = ''
    for nm in ('solid', 'glow'):
        build_s += f'        PartDefinition {nm}Data = root.addOrReplaceChild("{nm}", CubeListBuilder.create(), PartPose.ZERO);\n'
    for i, c in enumerate(CUBES):
        x0, y0, z0, x1, y1, z1 = c['box']
        w, h, d = sizes[i]
        u, v = uv[i]
        nm = 'glow' if c['glow'] else 'solid'
        build_s += (f'        {nm}Data.addOrReplaceChild("c{i}", CubeListBuilder.create().texOffs({u}, {v}).addBox('
                    f'{f(x0 * S)}, {f(y0 * S)}, {f(z0 * S)}, {w}, {h}, {d}), PartPose.ZERO);\n')
    tip_x = HORN_PTS[-1][0] * 0.5 / 16
    tip_y = (-HORN_PTS[-1][1] - 4) * 0.5 / 16
    return '''// Сгенерировано tools/gen_helmet.py (не править руками)
package dev.echoes.client;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.echoes.EchoesMod;
import net.minecraft.client.Minecraft;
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
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;

/** Шлем Пепельного Архитектора: тёмный базальт, медные рамки, лавовая полоса и рога с огненными кончиками. */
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
''' + build_s + f'''        ModelPart model = LayerDefinition.create(data, {TW}, {TH}).bakeRoot();
        solid = model.getChild("solid");
        glow = model.getChild("glow");
    }}

    @Override
    public void render(PoseStack matrices, MultiBufferSource consumers, int light,
                       AbstractClientPlayer player, float limbAngle, float limbDistance, float tickDelta,
                       float time, float headYaw, float headPitch) {{
        if (player.isInvisible() || !player.getItemBySlot(EquipmentSlot.HEAD).is(EchoesMod.ARCHITECT_HELM.get())) return;
        // искры над кончиками рогов (в первом лице у себя не рисуем, чтобы не мешали)
        Minecraft mc = Minecraft.getInstance();
        if (player.tickCount != lastTick && !(player == mc.player && mc.options.getCameraType().isFirstPerson())) {{
            lastTick = player.tickCount;
            var rnd = player.getRandom();
            if (rnd.nextFloat() < 0.3f) {{
                double a = Math.toRadians(player.yBodyRot);
                double sideSign = rnd.nextBoolean() ? 1 : -1;
                double ox = Math.cos(a) * {tip_x:.3f} * sideSign, oz = Math.sin(a) * {tip_x:.3f} * sideSign;
                player.level().addParticle(ParticleTypes.SMALL_FLAME, player.getX() + ox, player.getEyeY() + {tip_y:.3f} + rnd.nextFloat() * 0.1,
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


# ================================================================ базовый слой брони и иконка
def armor_layer():
    layer = Image.new('RGBA', (128, 64), (0, 0, 0, 0))
    rnd = 500

    def panel(x0, y0, kind):
        t = face_img('plate', 16, 16, rnd + x0 + y0)
        px = t.load()
        if kind == 'front':
            for x in range(16):
                for y in range(16):
                    px[x, y] = PAL['hide'][1] + (255,) if 5 <= y else px[x, y]
            for x in list(range(2, 7)) + list(range(9, 14)):
                for y in (5, 6):
                    px[x, y] = PAL['eye'][1 if y == 5 else 2] + (255,)
            for x in range(6, 10):
                for y in range(5, 16):
                    px[x, y] = PAL['void'][0] + (255,)
            for x in range(16):
                px[x, 3] = PAL['trim'][1] + (255,)
                px[x, 4] = PAL['trim'][2] + (255,)
        if kind == 'top':
            for y in range(16):
                for x in (7, 8):
                    px[x, y] = PAL['lava'][1] + (255,)
                for x in (6, 9):
                    px[x, y] = PAL['trim'][1] + (255,)
        if kind in ('right', 'left'):
            for x in range(16):
                px[x, 14] = PAL['trim'][1] + (255,)
                px[x, 15] = PAL['trim'][2] + (255,)
        if kind == 'back':
            for y in range(2, 14):
                for x in (7, 8):
                    px[x, y] = PAL['lava'][2] + (255,)
            for x in range(16):
                px[x, 14] = PAL['trim'][1] + (255,)
                px[x, 15] = PAL['trim'][2] + (255,)
        layer.paste(t, (x0, y0))
    panel(16, 0, 'top'); panel(0, 16, 'right'); panel(16, 16, 'front'); panel(32, 16, 'left'); panel(48, 16, 'back')
    return layer


def icon():
    ICON = ["...OY......YO...", "..YOR......ROY..", "..OR..KKKK..RO..", ".KMLK.KEEK.KLMK.", ".KMMLKKEEKKLMMK.",
            "..KMMLKEEKLMMK..", "..KLMMKKKKMMLK..", "..KMLEOKKOELMK..", "..KEEMKDDKMEEK..", "..KEMMKDDKMMEK..",
            "...KKKKDDKKKK...", "................", "................", "................", "................", "................"]
    ic_pal = {'K': (26, 21, 31), 'D': (14, 11, 18), 'M': (72, 63, 78), 'L': (112, 102, 116), 'E': (196, 112, 58),
              'O': (255, 150, 36), 'Y': (255, 236, 150), 'R': (220, 60, 10)}
    ic = Image.new('RGBA', (16, 16), (0, 0, 0, 0))
    for y, row in enumerate(ICON):
        for x, ch in enumerate(row):
            if ch != '.':
                ic.putpixel((x, y), ic_pal[ch] + (255,))
    return ic


# ================================================================ превью (честный растеризатор)
def rot_y_x(yaw, pit):
    cy, sy, cx, sx = math.cos(yaw), math.sin(yaw), math.cos(pit), math.sin(pit)
    Ry = np.array([[cy, 0, sy], [0, 1, 0], [-sy, 0, cy]])
    Rx = np.array([[1, 0, 0], [0, cx, -sx], [0, sx, cx]])
    return Rx @ Ry


FACE_N = {'front': (0, 0, -1), 'back': (0, 0, 1), 'right': (-1, 0, 0), 'left': (1, 0, 0), 'top': (0, -1, 0), 'bottom': (0, 1, 0)}
FACE_L = {'front': 1.0, 'back': 0.7, 'right': 0.85, 'left': 0.85, 'top': 1.15, 'bottom': 0.55}


def corners(b):
    x0, y0, z0, x1, y1, z1 = b
    P = lambda x, y, z: np.array([x, y, z], dtype=float)
    return {'front': (P(x0, y0, z0), P(x1, y0, z0), P(x0, y1, z0), P(x1, y1, z0)),
            'back': (P(x1, y0, z1), P(x0, y0, z1), P(x1, y1, z1), P(x0, y1, z1)),
            'right': (P(x0, y0, z1), P(x0, y0, z0), P(x0, y1, z1), P(x0, y1, z0)),
            'left': (P(x1, y0, z0), P(x1, y0, z1), P(x1, y1, z0), P(x1, y1, z1)),
            'top': (P(x0, y0, z1), P(x1, y0, z1), P(x0, y0, z0), P(x1, y0, z0)),
            'bottom': (P(x0, y1, z0), P(x1, y1, z0), P(x0, y1, z1), P(x1, y1, z1))}


def preview_view(tex, sizes, uv, yaw, pit=0.18, W=700, H=820, scale=17.0):
    V = rot_y_x(yaw, pit)
    img = np.zeros((H, W, 3), float)
    img[:] = (46, 44, 60)
    zbuf = np.full((H, W), 1e9)
    T = np.asarray(tex, float)
    cx, cy = W / 2, H * 0.62
    items = []
    # голова игрока и плечи для масштаба
    items.append(((-4, -8, -4, 4, 0, 4), None, (196, 150, 118)))
    items.append(((-6, 0, -3, 6, 6, 3), None, (60, 70, 96)))
    for i, c in enumerate(CUBES):
        items.append((c['box'], i, None))
    for box, idx, flat in items:
        rects = faces_uv(*uv[idx], *sizes[idx]) if idx is not None else None
        for face, cs in corners(box).items():
            n = V @ np.array(FACE_N[face], float)
            if n[2] >= 0:
                continue
            pts = [V @ (c + np.array([0, 4, 0])) for c in cs]
            for tri, uvs in (((0, 1, 2), ((0, 0), (1, 0), (0, 1))), ((1, 3, 2), ((1, 0), (1, 1), (0, 1)))):
                S3 = [(cx + pts[a][0] * scale, cy + pts[a][1] * scale, pts[a][2]) for a in tri]
                minx, maxx = max(0, int(min(s[0] for s in S3))), min(W - 1, int(max(s[0] for s in S3)) + 1)
                miny, maxy = max(0, int(min(s[1] for s in S3))), min(H - 1, int(max(s[1] for s in S3)) + 1)
                if minx > maxx or miny > maxy:
                    continue
                xs, ys = np.meshgrid(np.arange(minx, maxx + 1) + 0.5, np.arange(miny, maxy + 1) + 0.5)
                (x0_, y0_, z0_), (x1_, y1_, z1_), (x2_, y2_, z2_) = S3
                den = (y1_ - y2_) * (x0_ - x2_) + (x2_ - x1_) * (y0_ - y2_)
                if abs(den) < 1e-9:
                    continue
                l0 = ((y1_ - y2_) * (xs - x2_) + (x2_ - x1_) * (ys - y2_)) / den
                l1 = ((y2_ - y0_) * (xs - x2_) + (x0_ - x2_) * (ys - y2_)) / den
                l2 = 1 - l0 - l1
                inside = (l0 >= -1e-6) & (l1 >= -1e-6) & (l2 >= -1e-6)
                z = l0 * z0_ + l1 * z1_ + l2 * z2_
                ok = inside & (z < zbuf[miny:maxy + 1, minx:maxx + 1])
                if not ok.any():
                    continue
                if rects is None:
                    col = np.array(flat, float) * FACE_L[face]
                    img[miny:maxy + 1, minx:maxx + 1][ok] = col
                else:
                    u0, v0, fw, fh = rects[face]
                    s_ = l0 * uvs[0][0] + l1 * uvs[1][0] + l2 * uvs[2][0]
                    t_ = l0 * uvs[0][1] + l1 * uvs[1][1] + l2 * uvs[2][1]
                    tx = np.clip((u0 + s_ * fw).astype(int), 0, TW - 1)
                    ty = np.clip((v0 + t_ * fh).astype(int), 0, TH - 1)
                    texel = T[ty, tx]
                    ok &= texel[..., 3] > 0
                    shade = 1.0 if CUBES[idx]['glow'] else FACE_L[face]
                    img[miny:maxy + 1, minx:maxx + 1][ok] = np.clip(texel[..., :3][ok] * shade, 0, 255)
                zbuf[miny:maxy + 1, minx:maxx + 1][ok] = z[ok]
    return Image.fromarray(img.astype(np.uint8))


def main():
    build()
    sizes, uv = pack()
    tex = paint(sizes, uv)
    os.makedirs(ROOT + 'textures/entity', exist_ok=True)
    tex.save(ROOT + 'textures/entity/architect_helm.png')
    tex.save(ROOT + 'textures/item/ashen_architect_helmet_3d.png')
    json.dump(item_model(sizes, uv), open(ROOT + 'models/item/ashen_architect_helmet.json', 'w'), indent=1)
    open('src/main/java/dev/echoes/client/ArchitectHelmFeature.java', 'w').write(java_source(sizes, uv))
    armor_layer().save(ROOT + 'textures/models/armor/ashen_architect_layer_1.png')
    icon().save(ROOT + 'textures/item/ashen_architect_helmet.png')
    print('кубов:', len(CUBES))
    if len(sys.argv) > 1:
        views = [preview_view(tex, sizes, uv, yaw) for yaw in (0.0, 0.7, math.pi / 2, math.pi - 0.5)]
        w, h = views[0].size
        sheet = Image.new('RGB', (w * 2, h * 2))
        for i, v in enumerate(views):
            sheet.paste(v, ((i % 2) * w, (i // 2) * h))
        sheet.save(sys.argv[1])


if __name__ == '__main__':
    main()
