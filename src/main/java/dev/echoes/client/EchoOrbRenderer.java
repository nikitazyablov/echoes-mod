package dev.echoes.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import dev.echoes.EchoOrb;
import dev.echoes.EchoesMod;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

/**
 * Объёмные снаряды из граней: сначала плотное ядро, потом полупрозрачное свечение.
 * Порядок важен: два буфера нельзя заполнять вперемешку.
 */
public class EchoOrbRenderer extends EntityRenderer<EchoOrb> {
    private static final ResourceLocation WHITE = EchoesMod.id("textures/entity/white.png");

    public EchoOrbRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void render(EchoOrb orb, float yaw, float partialTick, PoseStack matrices,
                       MultiBufferSource buffers, int light) {
        float time = orb.tickCount + partialTick + orb.getId() * 7;
        matrices.pushPose();
        matrices.translate(0, 0.25, 0);
        switch (orb.kind()) {
            case EchoOrb.NEEDLE -> needle(orb, time, matrices, buffers);
            case EchoOrb.RED -> mine(time, matrices, buffers);
            case EchoOrb.WISP -> wisp(orb, time, matrices, buffers);
            default -> voidOrb(time, matrices, buffers);
        }
        matrices.popPose();
        super.render(orb, yaw, partialTick, matrices, buffers, light);
    }

    private static VertexConsumer solid(MultiBufferSource buffers) {
        return buffers.getBuffer(RenderType.entityCutoutNoCull(WHITE));
    }

    private static VertexConsumer glow(MultiBufferSource buffers) {
        return buffers.getBuffer(RenderType.entityTranslucentEmissive(WHITE));
    }

    // сфера пустоты: белое ядро, две вращающиеся оболочки и три спутника
    private static void voidOrb(float time, PoseStack m, MultiBufferSource buffers) {
        VertexConsumer out = solid(buffers);
        spun(m, time * 11, time * 7, () -> cube(out, m, 0.11f, 0xFFF0FF, 255));
        for (int i = 0; i < 3; i++) {
            float a = time * 0.35f + i * Mth.TWO_PI / 3;
            m.pushPose();
            m.translate(Mth.cos(a) * 0.33, Mth.sin(a * 1.3f) * 0.12, Mth.sin(a) * 0.33);
            cube(out, m, 0.035f, 0xF08CFF, 255);
            m.popPose();
        }
        VertexConsumer shell = glow(buffers);
        spun(m, -time * 9, time * 13, () -> cube(shell, m, 0.17f, 0xD250F0, 140));
        spun(m, time * 6, -time * 8 + 45, () -> cube(shell, m, 0.24f, 0x7A1EC8, 80));
    }

    // кристальная игла, смотрит туда, куда летит
    private static void needle(EchoOrb orb, float time, PoseStack m, MultiBufferSource buffers) {
        aim(m, orb.velocity());
        m.mulPose(Axis.ZP.rotationDegrees(time * 14));
        VertexConsumer out = solid(buffers);
        spike(out, m, 0.09f, 0.50f, 0x46C8DC, 0xE6FFFF, 255);
        m.pushPose();
        m.mulPose(Axis.YP.rotationDegrees(180));
        spike(out, m, 0.09f, 0.28f, 0x46C8DC, 0x2A5AA0, 255);
        m.popPose();
        VertexConsumer shell = glow(buffers);
        spike(shell, m, 0.17f, 0.66f, 0x50E6F0, 0x50E6F0, 70);
        m.mulPose(Axis.YP.rotationDegrees(180));
        spike(shell, m, 0.17f, 0.55f, 0x50E6F0, 0x3250C8, 60);
    }

    // шипастая мина ярости
    private static void mine(float time, PoseStack m, MultiBufferSource buffers) {
        m.mulPose(Axis.YP.rotationDegrees(time * 9));
        m.mulPose(Axis.XP.rotationDegrees(time * 6));
        VertexConsumer out = solid(buffers);
        cube(out, m, 0.15f, 0x3C0818, 255);
        float[][] sides = {{0, 0}, {90, 0}, {180, 0}, {270, 0}, {0, 90}, {0, -90}};
        for (float[] side : sides) {
            m.pushPose();
            m.mulPose(Axis.YP.rotationDegrees(side[0]));
            m.mulPose(Axis.XP.rotationDegrees(side[1]));
            m.translate(0, 0, 0.15);
            spike(out, m, 0.085f, 0.28f, 0xDC1E3C, 0xFFC882, 255);
            m.popPose();
        }
        float pulse = 0.18f + Mth.sin(time * 0.5f) * 0.02f;
        cube(glow(buffers), m, pulse, 0xFF3246, 75);
    }

    // блуждающий огонёк с хвостом
    private static void wisp(EchoOrb orb, float time, PoseStack m, MultiBufferSource buffers) {
        Vec3 back = orb.velocity().normalize().scale(-1);
        VertexConsumer out = solid(buffers);
        spun(m, time * 15, time * 10, () -> cube(out, m, 0.10f, 0xE1FFF0, 255));
        VertexConsumer shell = glow(buffers);
        spun(m, -time * 12, time * 8, () -> cube(shell, m, 0.17f, 0x5AF0C8, 130));
        int[] colors = {0x50DCC8, 0x46AAD2, 0x5A78D2, 0x6E50BE};
        for (int i = 0; i < 4; i++) {
            m.pushPose();
            double d = 0.2 + i * 0.16;
            double wave = Math.sin(time * 0.6 - i * 1.2) * 0.06 * (i + 1) / 2;
            m.translate(back.x * d - back.z * wave, back.y * d, back.z * d + back.x * wave);
            float size = 0.12f - i * 0.022f;
            cube(shell, m, size, colors[i], 150 - i * 32);
            m.popPose();
        }
    }

    private static void aim(PoseStack m, Vec3 v) {
        m.mulPose(Axis.YP.rotation((float) Math.atan2(v.x, v.z)));
        m.mulPose(Axis.XP.rotation((float) -Math.atan2(v.y, Math.hypot(v.x, v.z))));
    }

    private static void spun(PoseStack m, float yaw, float pitch, Runnable draw) {
        m.pushPose();
        m.mulPose(Axis.YP.rotationDegrees(yaw));
        m.mulPose(Axis.XP.rotationDegrees(pitch));
        draw.run();
        m.popPose();
    }

    private static void cube(VertexConsumer out, PoseStack m, float h, int rgb, int alpha) {
        if (alpha <= 0) return;
        PoseStack.Pose p = m.last();
        quad(out, p, shade(rgb, 1.0f), alpha, -h, h, -h, -h, h, h, h, h, h, h, h, -h);
        quad(out, p, shade(rgb, 0.55f), alpha, -h, -h, -h, h, -h, -h, h, -h, h, -h, -h, h);
        quad(out, p, shade(rgb, 0.85f), alpha, -h, -h, h, h, -h, h, h, h, h, -h, h, h);
        quad(out, p, shade(rgb, 0.85f), alpha, -h, -h, -h, -h, h, -h, h, h, -h, h, -h, -h);
        quad(out, p, shade(rgb, 0.7f), alpha, h, -h, -h, h, h, -h, h, h, h, h, -h, h);
        quad(out, p, shade(rgb, 0.7f), alpha, -h, -h, -h, -h, -h, h, -h, h, h, -h, h, -h);
    }

    /** Пирамидка остриём вдоль +Z: основание цвета base, кончик цвета tip. */
    private static void spike(VertexConsumer out, PoseStack m, float w, float length, int base, int tip, int alpha) {
        PoseStack.Pose p = m.last();
        float[][] corners = {{w, 0}, {0, w}, {-w, 0}, {0, -w}};
        float[] light = {0.9f, 1.0f, 0.65f, 0.55f};
        for (int i = 0; i < 4; i++) {
            float[] a = corners[i];
            float[] b = corners[(i + 1) % 4];
            vertex(out, p, a[0], a[1], 0, shade(base, light[i]), alpha);
            vertex(out, p, b[0], b[1], 0, shade(base, light[i]), alpha);
            vertex(out, p, 0, 0, length, shade(tip, light[i]), alpha);
            vertex(out, p, 0, 0, length, shade(tip, light[i]), alpha);
        }
    }

    private static int shade(int rgb, float k) {
        int r = (int) ((rgb >> 16 & 255) * k);
        int g = (int) ((rgb >> 8 & 255) * k);
        int b = (int) ((rgb & 255) * k);
        return r << 16 | g << 8 | b;
    }

    private static void quad(VertexConsumer out, PoseStack.Pose p, int rgb, int alpha, float... v) {
        for (int i = 0; i < 12; i += 3) {
            vertex(out, p, v[i], v[i + 1], v[i + 2], rgb, alpha);
        }
    }

    private static void vertex(VertexConsumer out, PoseStack.Pose pose, float x, float y, float z,
                               int rgb, int alpha) {
        out.addVertex(pose, x, y, z).setColor(alpha << 24 | rgb).setUv(0.5f, 0.5f)
                .setOverlay(OverlayTexture.NO_OVERLAY).setLight(LightTexture.FULL_BRIGHT)
                .setNormal(pose, 0, 1, 0);
    }

    @Override
    public ResourceLocation getTextureLocation(EchoOrb orb) {
        return WHITE;
    }
}
