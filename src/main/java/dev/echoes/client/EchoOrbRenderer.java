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

public class EchoOrbRenderer extends EntityRenderer<EchoOrb> {
    private static final ResourceLocation[] TEXTURES = {
            EchoesMod.id("textures/entity/orb_purple.png"),
            EchoesMod.id("textures/entity/orb_needle.png"),
            EchoesMod.id("textures/entity/orb_red.png"),
            EchoesMod.id("textures/entity/orb_wisp.png")};
    private static final float[] SIZE = {0.8f, 0.7f, 1.0f, 0.8f};
    private static final float[] SPIN = {6, 0, -11, 17};

    public EchoOrbRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void render(EchoOrb orb, float yaw, float partialTick, PoseStack matrices,
                       MultiBufferSource buffers, int light) {
        int kind = orb.kind();
        matrices.pushPose();
        matrices.translate(0, 0.25, 0);
        matrices.mulPose(entityRenderDispatcher.cameraOrientation());
        matrices.mulPose(Axis.ZP.rotationDegrees((orb.tickCount + partialTick) * SPIN[kind]));
        matrices.scale(SIZE[kind], SIZE[kind], SIZE[kind]);
        PoseStack.Pose pose = matrices.last();
        VertexConsumer out = buffers.getBuffer(RenderType.entityCutoutNoCull(TEXTURES[kind]));
        vertex(out, pose, -0.5f, -0.5f, 0, 1);
        vertex(out, pose, 0.5f, -0.5f, 1, 1);
        vertex(out, pose, 0.5f, 0.5f, 1, 0);
        vertex(out, pose, -0.5f, 0.5f, 0, 0);
        matrices.popPose();
        super.render(orb, yaw, partialTick, matrices, buffers, light);
    }

    private static void vertex(VertexConsumer out, PoseStack.Pose pose, float x, float y, float u, float v) {
        out.addVertex(pose, x, y, 0).setColor(-1).setUv(u, v).setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(LightTexture.FULL_BRIGHT).setNormal(pose, 0, 1, 0);
    }

    @Override
    public ResourceLocation getTextureLocation(EchoOrb orb) {
        return TEXTURES[orb.kind()];
    }
}
