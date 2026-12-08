// Сгенерировано tools/gen_helm3d.py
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
        PartDefinition solidData = root.addOrReplaceChild("solid", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition glowData = root.addOrReplaceChild("glow", CubeListBuilder.create(), PartPose.ZERO);
        solidData.addOrReplaceChild("c0", CubeListBuilder.create().texOffs(0, 0).addBox(-11f, -19.6f, -11f, 22, 2, 22),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c1", CubeListBuilder.create().texOffs(0, 25).addBox(-3f, -21.8f, -9f, 6, 2, 18),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c2", CubeListBuilder.create().texOffs(89, 0).addBox(-5f, -22.2f, -10f, 2, 4, 20),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c3", CubeListBuilder.create().texOffs(134, 0).addBox(3f, -22.2f, -10f, 2, 4, 20),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c4", CubeListBuilder.create().texOffs(93, 74).addBox(-5f, -22.2f, -11.2f, 10, 4, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c5", CubeListBuilder.create().texOffs(118, 74).addBox(-5f, -22.2f, 9.2f, 10, 4, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c6", CubeListBuilder.create().texOffs(143, 74).addBox(-7.6f, -23.6f, -6f, 2, 4, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c7", CubeListBuilder.create().texOffs(160, 61).addBox(-7.6f, -25.6f, -1f, 2, 6, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c8", CubeListBuilder.create().texOffs(152, 74).addBox(-7.6f, -23.6f, 4f, 2, 4, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c9", CubeListBuilder.create().texOffs(161, 74).addBox(5.6f, -23.6f, -6f, 2, 4, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c10", CubeListBuilder.create().texOffs(169, 61).addBox(5.6f, -25.6f, -1f, 2, 6, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c11", CubeListBuilder.create().texOffs(170, 74).addBox(5.6f, -23.6f, 4f, 2, 4, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c12", CubeListBuilder.create().texOffs(51, 61).addBox(-3f, -20.8f, -12f, 6, 8, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c13", CubeListBuilder.create().texOffs(239, 46).addBox(-5f, -21.6f, -12.4f, 2, 10, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c14", CubeListBuilder.create().texOffs(248, 46).addBox(3f, -21.6f, -12.4f, 2, 10, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c15", CubeListBuilder.create().texOffs(178, 61).addBox(-9f, -12f, -12f, 18, 6, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c16", CubeListBuilder.create().texOffs(179, 74).addBox(-9.6f, -9.4f, -13f, 8, 2, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c17", CubeListBuilder.create().texOffs(200, 74).addBox(-9.6f, -7.4f, -12.9f, 8, 2, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c18", CubeListBuilder.create().texOffs(219, 61).addBox(-4f, -2f, -2f, 8, 4, 4),
                PartPose.offsetAndRotation(-5.2f, -12.6f, -12.4f, 0f, 0f, 0.3f));
        solidData.addOrReplaceChild("c19", CubeListBuilder.create().texOffs(68, 61).addBox(-10f, -6f, -12.4f, 8, 8, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c20", CubeListBuilder.create().texOffs(221, 74).addBox(-11f, -7.2f, -13.2f, 10, 2, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c21", CubeListBuilder.create().texOffs(0, 61).addBox(-11f, -7.2f, -13.2f, 2, 10, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c22", CubeListBuilder.create().texOffs(179, 0).addBox(-12f, -12f, -6f, 2, 12, 12),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c23", CubeListBuilder.create().texOffs(49, 25).addBox(-13.2f, -12.4f, -6.8f, 2, 2, 14),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c24", CubeListBuilder.create().texOffs(82, 25).addBox(-13.2f, -12.4f, -6.8f, 2, 14, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c25", CubeListBuilder.create().texOffs(244, 61).addBox(-1f, -4f, -1f, 2, 6, 2),
                PartPose.offsetAndRotation(-12.4f, -8f, -4f, 0f, 0f, 1.2f));
        glowData.addOrReplaceChild("c26", CubeListBuilder.create().texOffs(0, 83).addBox(1.6f, -9.4f, -13f, 8, 2, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c27", CubeListBuilder.create().texOffs(21, 83).addBox(1.6f, -7.4f, -12.9f, 8, 2, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c28", CubeListBuilder.create().texOffs(0, 74).addBox(-4f, -2f, -2f, 8, 4, 4),
                PartPose.offsetAndRotation(5.2f, -12.6f, -12.4f, 0f, 0f, -0.3f));
        solidData.addOrReplaceChild("c29", CubeListBuilder.create().texOffs(89, 61).addBox(2f, -6f, -12.4f, 8, 8, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c30", CubeListBuilder.create().texOffs(42, 83).addBox(3f, -7.2f, -13.2f, 10, 2, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c31", CubeListBuilder.create().texOffs(9, 61).addBox(9f, -7.2f, -13.2f, 2, 10, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c32", CubeListBuilder.create().texOffs(208, 0).addBox(10f, -12f, -6f, 2, 12, 12),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c33", CubeListBuilder.create().texOffs(91, 25).addBox(11.2f, -12.4f, -6.8f, 2, 2, 14),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c34", CubeListBuilder.create().texOffs(124, 25).addBox(11.2f, -12.4f, -6.8f, 2, 14, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c35", CubeListBuilder.create().texOffs(25, 74).addBox(-1f, -4f, -1f, 2, 6, 2),
                PartPose.offsetAndRotation(12.4f, -8f, -4f, 0f, 0f, -1.2f));
        solidData.addOrReplaceChild("c36", CubeListBuilder.create().texOffs(215, 25).addBox(-5f, -4f, -5f, 10, 4, 10),
                PartPose.offsetAndRotation(-10f, -14.4f, 0f, 0f, 0f, -1.3f));
        solidData.addOrReplaceChild("c37", CubeListBuilder.create().texOffs(133, 25).addBox(-5f, -6f, -5f, 10, 6, 10),
                PartPose.offsetAndRotation(-13.8542f, -15.47f, 0f, 0f, 0f, -0.9f));
        solidData.addOrReplaceChild("c38", CubeListBuilder.create().texOffs(0, 46).addBox(-4f, -6f, -4f, 8, 6, 8),
                PartPose.offsetAndRotation(-18.5542f, -19.1997f, 0f, 0f, 0f, -0.5f));
        solidData.addOrReplaceChild("c39", CubeListBuilder.create().texOffs(33, 46).addBox(-4f, -6f, -4f, 8, 6, 8),
                PartPose.offsetAndRotation(-21.4307f, -24.4652f, 0f, 0f, 0f, -0.15f));
        glowData.addOrReplaceChild("c40", CubeListBuilder.create().texOffs(66, 46).addBox(-4f, -6f, -4f, 8, 6, 8),
                PartPose.offsetAndRotation(-22.3274f, -30.3978f, 0f, 0f, 0f, 0.1f));
        glowData.addOrReplaceChild("c41", CubeListBuilder.create().texOffs(110, 61).addBox(-3f, -4f, -3f, 6, 4, 6),
                PartPose.offsetAndRotation(-21.7284f, -36.3678f, 0f, 0f, 0f, 0.25f));
        solidData.addOrReplaceChild("c42", CubeListBuilder.create().texOffs(99, 46).addBox(-5f, -4f, -5f, 10, 4, 10),
                PartPose.offsetAndRotation(10f, -14.4f, 0f, 0f, 0f, 1.3f));
        solidData.addOrReplaceChild("c43", CubeListBuilder.create().texOffs(174, 25).addBox(-5f, -6f, -5f, 10, 6, 10),
                PartPose.offsetAndRotation(13.8542f, -15.47f, 0f, 0f, 0f, 0.9f));
        solidData.addOrReplaceChild("c44", CubeListBuilder.create().texOffs(140, 46).addBox(-4f, -6f, -4f, 8, 6, 8),
                PartPose.offsetAndRotation(18.5542f, -19.1997f, 0f, 0f, 0f, 0.5f));
        solidData.addOrReplaceChild("c45", CubeListBuilder.create().texOffs(173, 46).addBox(-4f, -6f, -4f, 8, 6, 8),
                PartPose.offsetAndRotation(21.4307f, -24.4652f, 0f, 0f, 0f, 0.15f));
        glowData.addOrReplaceChild("c46", CubeListBuilder.create().texOffs(206, 46).addBox(-4f, -6f, -4f, 8, 6, 8),
                PartPose.offsetAndRotation(22.3274f, -30.3978f, 0f, 0f, 0f, -0.1f));
        glowData.addOrReplaceChild("c47", CubeListBuilder.create().texOffs(135, 61).addBox(-3f, -4f, -3f, 6, 4, 6),
                PartPose.offsetAndRotation(21.7284f, -36.3678f, 0f, 0f, 0f, -0.25f));
        solidData.addOrReplaceChild("c48", CubeListBuilder.create().texOffs(34, 74).addBox(-1f, -6f, -1f, 2, 6, 2),
                PartPose.offsetAndRotation(-4.8f, -19.6f, 6.4f, -0.55f, 0f, -0.15f));
        solidData.addOrReplaceChild("c49", CubeListBuilder.create().texOffs(43, 74).addBox(-1f, -6f, -1f, 2, 6, 2),
                PartPose.offsetAndRotation(4.8f, -19.6f, 6.4f, -0.55f, 0f, 0.15f));
        solidData.addOrReplaceChild("c50", CubeListBuilder.create().texOffs(52, 74).addBox(-9f, -6f, 10f, 18, 6, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c51", CubeListBuilder.create().texOffs(18, 61).addBox(-7f, -18f, 10f, 14, 10, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c52", CubeListBuilder.create().texOffs(67, 83).addBox(-9f, -18.8f, 11.2f, 18, 2, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        ModelPart model = LayerDefinition.create(data, 256, 256).bakeRoot();
        solid = model.getChild("solid");
        glow = model.getChild("glow");
    }

    @Override
    public void render(PoseStack matrices, MultiBufferSource consumers, int light,
                       AbstractClientPlayer player, float limbAngle, float limbDistance, float tickDelta,
                       float time, float headYaw, float headPitch) {
        if (player.isInvisible() || !player.getItemBySlot(EquipmentSlot.HEAD).is(EchoesMod.ARCHITECT_HELM.get())) return;
        // парящие угольки над рогами (не в первом лице у себя, чтобы не мешали)
        Minecraft mc = Minecraft.getInstance();
        if (player.tickCount != lastTick && !(player == mc.player && mc.options.getCameraType().isFirstPerson())) {
            lastTick = player.tickCount;
            var rnd = player.getRandom();
            if (rnd.nextFloat() < 0.22f) {
                double a = Math.toRadians(player.yBodyRot);
                double sideSign = rnd.nextBoolean() ? 1 : -1;
                double ox = Math.cos(a) * 0.33 * sideSign, oz = Math.sin(a) * 0.33 * sideSign;
                player.level().addParticle(ParticleTypes.SMALL_FLAME, player.getX() + ox, player.getEyeY() + 0.55 + rnd.nextFloat() * 0.15,
                        player.getZ() + oz, 0.0, 0.012 + rnd.nextFloat() * 0.01, 0.0);
            }
        }
        var consumer = consumers.getBuffer(RenderType.entityCutoutNoCull(TEXTURE));
        matrices.pushPose();
        getParentModel().head.translateAndRotate(matrices);
        matrices.scale(0.5f, 0.5f, 0.5f);
        solid.render(matrices, consumer, light, OverlayTexture.NO_OVERLAY);
        glow.render(matrices, consumer, FULL_BRIGHT, OverlayTexture.NO_OVERLAY);
        matrices.popPose();
    }
}
