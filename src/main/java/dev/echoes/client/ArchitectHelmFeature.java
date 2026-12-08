// Сгенерировано tools/gen_helmet.py (не править руками)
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
        PartDefinition solidData = root.addOrReplaceChild("solid", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition glowData = root.addOrReplaceChild("glow", CubeListBuilder.create(), PartPose.ZERO);
        solidData.addOrReplaceChild("c0", CubeListBuilder.create().texOffs(298, 0).addBox(-10f, -19f, -10f, 20, 3, 20), PartPose.ZERO);
        solidData.addOrReplaceChild("c1", CubeListBuilder.create().texOffs(0, 0).addBox(8f, -16f, -9f, 2, 17, 18), PartPose.ZERO);
        solidData.addOrReplaceChild("c2", CubeListBuilder.create().texOffs(41, 0).addBox(-10.4f, -16f, -9f, 2, 17, 18), PartPose.ZERO);
        solidData.addOrReplaceChild("c3", CubeListBuilder.create().texOffs(0, 36).addBox(-10f, -16f, 8f, 20, 17, 2), PartPose.ZERO);
        solidData.addOrReplaceChild("c4", CubeListBuilder.create().texOffs(82, 0).addBox(-8f, -16f, -8f, 16, 17, 16), PartPose.ZERO);
        glowData.addOrReplaceChild("c5", CubeListBuilder.create().texOffs(245, 0).addBox(-2f, -20.8f, -10.8f, 4, 2, 22), PartPose.ZERO);
        solidData.addOrReplaceChild("c6", CubeListBuilder.create().texOffs(147, 0).addBox(2f, -21.6f, -11.2f, 2, 3, 22), PartPose.ZERO);
        solidData.addOrReplaceChild("c7", CubeListBuilder.create().texOffs(196, 0).addBox(-3.8f, -21.6f, -11.2f, 2, 3, 22), PartPose.ZERO);
        solidData.addOrReplaceChild("c8", CubeListBuilder.create().texOffs(366, 73).addBox(-3.8f, -21.6f, -11.8f, 8, 3, 2), PartPose.ZERO);
        solidData.addOrReplaceChild("c9", CubeListBuilder.create().texOffs(387, 73).addBox(-3.8f, -21.6f, 10.2f, 8, 3, 2), PartPose.ZERO);
        glowData.addOrReplaceChild("c10", CubeListBuilder.create().texOffs(408, 73).addBox(-2f, -19f, -11.8f, 4, 4, 1), PartPose.ZERO);
        solidData.addOrReplaceChild("c11", CubeListBuilder.create().texOffs(236, 73).addBox(2f, -19.6f, -12f, 2, 5, 2), PartPose.ZERO);
        solidData.addOrReplaceChild("c12", CubeListBuilder.create().texOffs(245, 73).addBox(-3.8f, -19.6f, -12f, 2, 5, 2), PartPose.ZERO);
        glowData.addOrReplaceChild("c13", CubeListBuilder.create().texOffs(25, 73).addBox(-2f, -19f, 10.4f, 4, 10, 1), PartPose.ZERO);
        solidData.addOrReplaceChild("c14", CubeListBuilder.create().texOffs(248, 56).addBox(2f, -19.6f, 10f, 2, 11, 2), PartPose.ZERO);
        solidData.addOrReplaceChild("c15", CubeListBuilder.create().texOffs(257, 56).addBox(-3.8f, -19.6f, 10f, 2, 11, 2), PartPose.ZERO);
        solidData.addOrReplaceChild("c16", CubeListBuilder.create().texOffs(254, 73).addBox(5f, -23f, -7f, 2, 4, 2), PartPose.ZERO);
        solidData.addOrReplaceChild("c17", CubeListBuilder.create().texOffs(263, 73).addBox(-7f, -23f, -7f, 2, 4, 2), PartPose.ZERO);
        solidData.addOrReplaceChild("c18", CubeListBuilder.create().texOffs(116, 86).addBox(5.5f, -24f, -6.5f, 1, 1, 1), PartPose.ZERO);
        solidData.addOrReplaceChild("c19", CubeListBuilder.create().texOffs(121, 86).addBox(-6.5f, -24f, -6.5f, 1, 1, 1), PartPose.ZERO);
        solidData.addOrReplaceChild("c20", CubeListBuilder.create().texOffs(150, 73).addBox(5f, -25f, -1f, 2, 6, 2), PartPose.ZERO);
        solidData.addOrReplaceChild("c21", CubeListBuilder.create().texOffs(159, 73).addBox(-7f, -25f, -1f, 2, 6, 2), PartPose.ZERO);
        solidData.addOrReplaceChild("c22", CubeListBuilder.create().texOffs(126, 86).addBox(5.5f, -26f, -0.5f, 1, 1, 1), PartPose.ZERO);
        solidData.addOrReplaceChild("c23", CubeListBuilder.create().texOffs(131, 86).addBox(-6.5f, -26f, -0.5f, 1, 1, 1), PartPose.ZERO);
        solidData.addOrReplaceChild("c24", CubeListBuilder.create().texOffs(272, 73).addBox(5f, -23f, 5f, 2, 4, 2), PartPose.ZERO);
        solidData.addOrReplaceChild("c25", CubeListBuilder.create().texOffs(281, 73).addBox(-7f, -23f, 5f, 2, 4, 2), PartPose.ZERO);
        solidData.addOrReplaceChild("c26", CubeListBuilder.create().texOffs(136, 86).addBox(5.5f, -24f, 5.5f, 1, 1, 1), PartPose.ZERO);
        solidData.addOrReplaceChild("c27", CubeListBuilder.create().texOffs(141, 86).addBox(-6.5f, -24f, 5.5f, 1, 1, 1), PartPose.ZERO);
        solidData.addOrReplaceChild("c28", CubeListBuilder.create().texOffs(290, 73).addBox(3.6f, -15.6f, -11.6f, 7, 3, 3), PartPose.ZERO);
        solidData.addOrReplaceChild("c29", CubeListBuilder.create().texOffs(311, 73).addBox(-10.8f, -15.6f, -11.6f, 7, 3, 3), PartPose.ZERO);
        solidData.addOrReplaceChild("c30", CubeListBuilder.create().texOffs(419, 73).addBox(1.2f, -14f, -11.6f, 2, 2, 3), PartPose.ZERO);
        solidData.addOrReplaceChild("c31", CubeListBuilder.create().texOffs(430, 73).addBox(-3.6f, -14f, -11.6f, 2, 2, 3), PartPose.ZERO);
        solidData.addOrReplaceChild("c32", CubeListBuilder.create().texOffs(146, 86).addBox(3.6f, -15.8f, -11.9f, 7, 1, 1), PartPose.ZERO);
        solidData.addOrReplaceChild("c33", CubeListBuilder.create().texOffs(163, 86).addBox(-11f, -15.8f, -11.9f, 7, 1, 1), PartPose.ZERO);
        solidData.addOrReplaceChild("c34", CubeListBuilder.create().texOffs(459, 73).addBox(2.8f, -11.6f, -9.6f, 6, 3, 1), PartPose.ZERO);
        solidData.addOrReplaceChild("c35", CubeListBuilder.create().texOffs(474, 73).addBox(-8.8f, -11.6f, -9.6f, 6, 3, 1), PartPose.ZERO);
        glowData.addOrReplaceChild("c36", CubeListBuilder.create().texOffs(9, 86).addBox(3.2f, -11f, -10f, 5, 2, 1), PartPose.ZERO);
        glowData.addOrReplaceChild("c37", CubeListBuilder.create().texOffs(22, 86).addBox(-8.4f, -11f, -10f, 5, 2, 1), PartPose.ZERO);
        solidData.addOrReplaceChild("c38", CubeListBuilder.create().texOffs(266, 56).addBox(3.2f, -8.8f, -10.6f, 7, 10, 2), PartPose.ZERO);
        solidData.addOrReplaceChild("c39", CubeListBuilder.create().texOffs(285, 56).addBox(-10.4f, -8.8f, -10.6f, 7, 10, 2), PartPose.ZERO);
        solidData.addOrReplaceChild("c40", CubeListBuilder.create().texOffs(180, 86).addBox(2.8f, -9.4f, -11.2f, 8, 1, 1), PartPose.ZERO);
        solidData.addOrReplaceChild("c41", CubeListBuilder.create().texOffs(199, 86).addBox(-10.8f, -9.4f, -11.2f, 8, 1, 1), PartPose.ZERO);
        solidData.addOrReplaceChild("c42", CubeListBuilder.create().texOffs(304, 56).addBox(9.6f, -9.2f, -11.2f, 1, 11, 1), PartPose.ZERO);
        solidData.addOrReplaceChild("c43", CubeListBuilder.create().texOffs(309, 56).addBox(-11f, -9.2f, -11.2f, 1, 11, 1), PartPose.ZERO);
        solidData.addOrReplaceChild("c44", CubeListBuilder.create().texOffs(219, 56).addBox(2.8f, -9.2f, -11.6f, 1, 12, 2), PartPose.ZERO);
        solidData.addOrReplaceChild("c45", CubeListBuilder.create().texOffs(226, 56).addBox(-4.2f, -9.2f, -11.6f, 1, 12, 2), PartPose.ZERO);
        solidData.addOrReplaceChild("c46", CubeListBuilder.create().texOffs(218, 86).addBox(2.8f, 0.4f, -11.2f, 8, 1, 1), PartPose.ZERO);
        solidData.addOrReplaceChild("c47", CubeListBuilder.create().texOffs(237, 86).addBox(-11f, 0.4f, -11.2f, 8, 1, 1), PartPose.ZERO);
        solidData.addOrReplaceChild("c48", CubeListBuilder.create().texOffs(35, 86).addBox(6f, -5.2f, -11f, 2, 2, 1), PartPose.ZERO);
        solidData.addOrReplaceChild("c49", CubeListBuilder.create().texOffs(42, 86).addBox(-8f, -5.2f, -11f, 2, 2, 1), PartPose.ZERO);
        solidData.addOrReplaceChild("c50", CubeListBuilder.create().texOffs(233, 56).addBox(-3.2f, -11.6f, -9.6f, 6, 13, 1), PartPose.ZERO);
        solidData.addOrReplaceChild("c51", CubeListBuilder.create().texOffs(379, 0).addBox(9.6f, 0.4f, -11.2f, 2, 1, 22), PartPose.ZERO);
        solidData.addOrReplaceChild("c52", CubeListBuilder.create().texOffs(428, 0).addBox(-11.2f, 0.4f, -11.2f, 2, 1, 22), PartPose.ZERO);
        solidData.addOrReplaceChild("c53", CubeListBuilder.create().texOffs(49, 86).addBox(-11.2f, 0.4f, 9.6f, 22, 1, 2), PartPose.ZERO);
        solidData.addOrReplaceChild("c54", CubeListBuilder.create().texOffs(45, 36).addBox(10.4f, -15.2f, -9.2f, 1, 1, 18), PartPose.ZERO);
        solidData.addOrReplaceChild("c55", CubeListBuilder.create().texOffs(84, 36).addBox(-11.8f, -15.2f, -9.2f, 1, 1, 18), PartPose.ZERO);
        solidData.addOrReplaceChild("c56", CubeListBuilder.create().texOffs(123, 36).addBox(10.4f, -0.6f, -9.2f, 1, 1, 18), PartPose.ZERO);
        solidData.addOrReplaceChild("c57", CubeListBuilder.create().texOffs(162, 36).addBox(-11.8f, -0.6f, -9.2f, 1, 1, 18), PartPose.ZERO);
        solidData.addOrReplaceChild("c58", CubeListBuilder.create().texOffs(251, 36).addBox(10.4f, -15.2f, -9.2f, 1, 16, 1), PartPose.ZERO);
        solidData.addOrReplaceChild("c59", CubeListBuilder.create().texOffs(256, 36).addBox(-11.8f, -15.2f, -9.2f, 1, 16, 1), PartPose.ZERO);
        solidData.addOrReplaceChild("c60", CubeListBuilder.create().texOffs(261, 36).addBox(10.4f, -15.2f, 7.8f, 1, 16, 1), PartPose.ZERO);
        solidData.addOrReplaceChild("c61", CubeListBuilder.create().texOffs(266, 36).addBox(-11.8f, -15.2f, 7.8f, 1, 16, 1), PartPose.ZERO);
        solidData.addOrReplaceChild("c62", CubeListBuilder.create().texOffs(489, 73).addBox(10.8f, -8.4f, -1.2f, 1, 2, 2), PartPose.ZERO);
        solidData.addOrReplaceChild("c63", CubeListBuilder.create().texOffs(496, 73).addBox(-12f, -8.4f, -1.2f, 1, 2, 2), PartPose.ZERO);
        solidData.addOrReplaceChild("c64", CubeListBuilder.create().texOffs(332, 73).addBox(10.4f, -7.6f, 0.8f, 4, 2, 4), PartPose.ZERO);
        solidData.addOrReplaceChild("c65", CubeListBuilder.create().texOffs(349, 73).addBox(-14.8f, -7.6f, 0.8f, 4, 2, 4), PartPose.ZERO);
        solidData.addOrReplaceChild("c66", CubeListBuilder.create().texOffs(98, 86).addBox(14.8f, -7.2f, 2f, 2, 1, 2), PartPose.ZERO);
        solidData.addOrReplaceChild("c67", CubeListBuilder.create().texOffs(107, 86).addBox(-17.2f, -7.2f, 2f, 2, 1, 2), PartPose.ZERO);
        solidData.addOrReplaceChild("c68", CubeListBuilder.create().texOffs(256, 86).addBox(17.2f, -6.8f, 2.6f, 2, 1, 1), PartPose.ZERO);
        solidData.addOrReplaceChild("c69", CubeListBuilder.create().texOffs(263, 86).addBox(-18.8f, -6.8f, 2.6f, 2, 1, 1), PartPose.ZERO);
        solidData.addOrReplaceChild("c70", CubeListBuilder.create().texOffs(201, 36).addBox(9.2f, -19.6f, -4.8f, 2, 8, 10), PartPose.ZERO);
        solidData.addOrReplaceChild("c71", CubeListBuilder.create().texOffs(226, 36).addBox(-11.6f, -19.6f, -4.8f, 2, 8, 10), PartPose.ZERO);
        solidData.addOrReplaceChild("c72", CubeListBuilder.create().texOffs(271, 36).addBox(5.5f, -20.5f, -4f, 9, 9, 8), PartPose.ZERO);
        solidData.addOrReplaceChild("c73", CubeListBuilder.create().texOffs(341, 36).addBox(8f, -20f, -4f, 8, 8, 8), PartPose.ZERO);
        solidData.addOrReplaceChild("c74", CubeListBuilder.create().texOffs(374, 36).addBox(10f, -20f, -4f, 8, 8, 8), PartPose.ZERO);
        solidData.addOrReplaceChild("c75", CubeListBuilder.create().texOffs(407, 36).addBox(12f, -21f, -4f, 8, 8, 8), PartPose.ZERO);
        solidData.addOrReplaceChild("c76", CubeListBuilder.create().texOffs(33, 56).addBox(13.5f, -22.5f, -4f, 7, 7, 8), PartPose.ZERO);
        solidData.addOrReplaceChild("c77", CubeListBuilder.create().texOffs(64, 56).addBox(15.5f, -23.5f, -4f, 7, 7, 8), PartPose.ZERO);
        solidData.addOrReplaceChild("c78", CubeListBuilder.create().texOffs(95, 56).addBox(15.5f, -25.5f, -4f, 7, 7, 8), PartPose.ZERO);
        solidData.addOrReplaceChild("c79", CubeListBuilder.create().texOffs(314, 56).addBox(17f, -27f, -3f, 6, 6, 6), PartPose.ZERO);
        solidData.addOrReplaceChild("c80", CubeListBuilder.create().texOffs(339, 56).addBox(18f, -29f, -3f, 6, 6, 6), PartPose.ZERO);
        solidData.addOrReplaceChild("c81", CubeListBuilder.create().texOffs(364, 56).addBox(18f, -31f, -3f, 6, 6, 6), PartPose.ZERO);
        solidData.addOrReplaceChild("c82", CubeListBuilder.create().texOffs(389, 56).addBox(17f, -33f, -3f, 6, 6, 6), PartPose.ZERO);
        solidData.addOrReplaceChild("c83", CubeListBuilder.create().texOffs(36, 73).addBox(17.5f, -34.5f, -2f, 5, 5, 4), PartPose.ZERO);
        solidData.addOrReplaceChild("c84", CubeListBuilder.create().texOffs(55, 73).addBox(16.5f, -36.5f, -2f, 5, 5, 4), PartPose.ZERO);
        glowData.addOrReplaceChild("c85", CubeListBuilder.create().texOffs(74, 73).addBox(15.5f, -38.5f, -2f, 5, 5, 4), PartPose.ZERO);
        glowData.addOrReplaceChild("c86", CubeListBuilder.create().texOffs(168, 73).addBox(14f, -40f, -2f, 4, 4, 4), PartPose.ZERO);
        glowData.addOrReplaceChild("c87", CubeListBuilder.create().texOffs(185, 73).addBox(12f, -42f, -2f, 4, 4, 4), PartPose.ZERO);
        solidData.addOrReplaceChild("c88", CubeListBuilder.create().texOffs(306, 36).addBox(-14.5f, -20.5f, -4f, 9, 9, 8), PartPose.ZERO);
        solidData.addOrReplaceChild("c89", CubeListBuilder.create().texOffs(440, 36).addBox(-16f, -20f, -4f, 8, 8, 8), PartPose.ZERO);
        solidData.addOrReplaceChild("c90", CubeListBuilder.create().texOffs(473, 36).addBox(-18f, -20f, -4f, 8, 8, 8), PartPose.ZERO);
        solidData.addOrReplaceChild("c91", CubeListBuilder.create().texOffs(0, 56).addBox(-20f, -21f, -4f, 8, 8, 8), PartPose.ZERO);
        solidData.addOrReplaceChild("c92", CubeListBuilder.create().texOffs(126, 56).addBox(-20.5f, -22.5f, -4f, 7, 7, 8), PartPose.ZERO);
        solidData.addOrReplaceChild("c93", CubeListBuilder.create().texOffs(157, 56).addBox(-22.5f, -23.5f, -4f, 7, 7, 8), PartPose.ZERO);
        solidData.addOrReplaceChild("c94", CubeListBuilder.create().texOffs(188, 56).addBox(-22.5f, -25.5f, -4f, 7, 7, 8), PartPose.ZERO);
        solidData.addOrReplaceChild("c95", CubeListBuilder.create().texOffs(414, 56).addBox(-23f, -27f, -3f, 6, 6, 6), PartPose.ZERO);
        solidData.addOrReplaceChild("c96", CubeListBuilder.create().texOffs(439, 56).addBox(-24f, -29f, -3f, 6, 6, 6), PartPose.ZERO);
        solidData.addOrReplaceChild("c97", CubeListBuilder.create().texOffs(464, 56).addBox(-24f, -31f, -3f, 6, 6, 6), PartPose.ZERO);
        solidData.addOrReplaceChild("c98", CubeListBuilder.create().texOffs(0, 73).addBox(-23f, -33f, -3f, 6, 6, 6), PartPose.ZERO);
        solidData.addOrReplaceChild("c99", CubeListBuilder.create().texOffs(93, 73).addBox(-22.5f, -34.5f, -2f, 5, 5, 4), PartPose.ZERO);
        solidData.addOrReplaceChild("c100", CubeListBuilder.create().texOffs(112, 73).addBox(-21.5f, -36.5f, -2f, 5, 5, 4), PartPose.ZERO);
        glowData.addOrReplaceChild("c101", CubeListBuilder.create().texOffs(131, 73).addBox(-20.5f, -38.5f, -2f, 5, 5, 4), PartPose.ZERO);
        glowData.addOrReplaceChild("c102", CubeListBuilder.create().texOffs(202, 73).addBox(-18f, -40f, -2f, 4, 4, 4), PartPose.ZERO);
        glowData.addOrReplaceChild("c103", CubeListBuilder.create().texOffs(219, 73).addBox(-16f, -42f, -2f, 4, 4, 4), PartPose.ZERO);
        solidData.addOrReplaceChild("c104", CubeListBuilder.create().texOffs(503, 73).addBox(4.4f, -20.8f, 5.8f, 2, 2, 2), PartPose.ZERO);
        solidData.addOrReplaceChild("c105", CubeListBuilder.create().texOffs(0, 86).addBox(-6.4f, -20.8f, 5.8f, 2, 2, 2), PartPose.ZERO);
        solidData.addOrReplaceChild("c106", CubeListBuilder.create().texOffs(441, 73).addBox(4.4f, -22f, 8.2f, 2, 3, 2), PartPose.ZERO);
        solidData.addOrReplaceChild("c107", CubeListBuilder.create().texOffs(450, 73).addBox(-6.4f, -22f, 8.2f, 2, 3, 2), PartPose.ZERO);
        ModelPart model = LayerDefinition.create(data, 512, 512).bakeRoot();
        solid = model.getChild("solid");
        glow = model.getChild("glow");
    }

    @Override
    public void render(PoseStack matrices, MultiBufferSource consumers, int light,
                       AbstractClientPlayer player, float limbAngle, float limbDistance, float tickDelta,
                       float time, float headYaw, float headPitch) {
        if (player.isInvisible() || !player.getItemBySlot(EquipmentSlot.HEAD).is(EchoesMod.ARCHITECT_HELM.get())) return;
        // искры над кончиками рогов (в первом лице у себя не рисуем, чтобы не мешали)
        Minecraft mc = Minecraft.getInstance();
        if (player.tickCount != lastTick && !(player == mc.player && mc.options.getCameraType().isFirstPerson())) {
            lastTick = player.tickCount;
            var rnd = player.getRandom();
            if (rnd.nextFloat() < 0.3f) {
                double a = Math.toRadians(player.yBodyRot);
                double sideSign = rnd.nextBoolean() ? 1 : -1;
                double ox = Math.cos(a) * 0.206 * sideSign, oz = Math.sin(a) * 0.206 * sideSign;
                player.level().addParticle(ParticleTypes.SMALL_FLAME, player.getX() + ox, player.getEyeY() + 0.512 + rnd.nextFloat() * 0.1,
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
