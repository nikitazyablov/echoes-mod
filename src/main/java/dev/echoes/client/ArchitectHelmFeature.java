// Сгенерировано tools/gen_helm3d.py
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
        PartDefinition solidData = root.addOrReplaceChild("solid", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition glowData = root.addOrReplaceChild("glow", CubeListBuilder.create(), PartPose.ZERO);
        solidData.addOrReplaceChild("c0", CubeListBuilder.create().texOffs(0, 14).addBox(-5.5f, -9.8f, -5.5f, 11, 1, 11),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c1", CubeListBuilder.create().texOffs(0, 0).addBox(-5.8f, -8.4f, -5.8f, 12, 1, 12),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c2", CubeListBuilder.create().texOffs(49, 0).addBox(-5.8f, -0.8f, -5.8f, 12, 1, 12),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c3", CubeListBuilder.create().texOffs(51, 35).addBox(-4.5f, -5.6f, -6f, 9, 3, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c4", CubeListBuilder.create().texOffs(101, 14).addBox(-1.5f, -6.6f, -6f, 3, 6, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c5", CubeListBuilder.create().texOffs(75, 14).addBox(-1f, -7.2f, -6.5f, 2, 9, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c6", CubeListBuilder.create().texOffs(107, 35).addBox(-4.2f, -4.8f, -6.4f, 3, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c7", CubeListBuilder.create().texOffs(116, 35).addBox(-4.2f, -3.8f, -6.4f, 2, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c8", CubeListBuilder.create().texOffs(45, 14).addBox(-6f, -6f, -3f, 1, 5, 6),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c9", CubeListBuilder.create().texOffs(93, 35).addBox(-6.6f, -4.2f, -0.8f, 1, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c10", CubeListBuilder.create().texOffs(0, 42).addBox(1.2f, -4.8f, -6.4f, 3, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c11", CubeListBuilder.create().texOffs(9, 42).addBox(1.2f, -3.8f, -6.4f, 2, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c12", CubeListBuilder.create().texOffs(60, 14).addBox(5f, -6f, -3f, 1, 5, 6),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c13", CubeListBuilder.create().texOffs(100, 35).addBox(5.6f, -4.2f, -0.8f, 1, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c14", CubeListBuilder.create().texOffs(16, 42).addBox(-3.5f, -1.8f, -6f, 7, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c15", CubeListBuilder.create().texOffs(33, 42).addBox(-2f, -1.8f, -6.4f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c16", CubeListBuilder.create().texOffs(38, 42).addBox(-0.5f, -1.8f, -6.4f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c17", CubeListBuilder.create().texOffs(43, 42).addBox(1f, -1.8f, -6.4f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c18", CubeListBuilder.create().texOffs(82, 14).addBox(-1f, -11.6f, -3.5f, 2, 2, 7),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c19", CubeListBuilder.create().texOffs(110, 14).addBox(-0.5f, -11.9f, -3f, 1, 1, 6),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c20", CubeListBuilder.create().texOffs(26, 27).addBox(-4f, -10.1f, -2.5f, 2, 1, 5),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c21", CubeListBuilder.create().texOffs(48, 42).addBox(-6.5f, -5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c22", CubeListBuilder.create().texOffs(53, 42).addBox(-6.5f, -3f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c23", CubeListBuilder.create().texOffs(41, 27).addBox(2f, -10.1f, -2.5f, 2, 1, 5),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c24", CubeListBuilder.create().texOffs(58, 42).addBox(5.5f, -5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c25", CubeListBuilder.create().texOffs(63, 42).addBox(5.5f, -3f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c26", CubeListBuilder.create().texOffs(56, 27).addBox(-1.5f, -3f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(-5f, -8f, 0f, 0f, 0f, -1.15f));
        solidData.addOrReplaceChild("c27", CubeListBuilder.create().texOffs(0, 27).addBox(-1.5f, -4f, -1.5f, 3, 4, 3),
                PartPose.offsetAndRotation(-7.73829f, -9.22546f, 0f, 0.05f, 0f, -0.7f));
        solidData.addOrReplaceChild("c28", CubeListBuilder.create().texOffs(17, 35).addBox(-2f, -2.5f, -2f, 4, 1, 4),
                PartPose.offsetAndRotation(-7.73829f, -9.22546f, 0f, 0.05f, 0f, -0.7f));
        solidData.addOrReplaceChild("c29", CubeListBuilder.create().texOffs(69, 27).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(-10.3119f, -12.281f, -0.199917f, 0.2f, 0f, -0.3f));
        solidData.addOrReplaceChild("c30", CubeListBuilder.create().texOffs(78, 27).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(-11.4705f, -16.0262f, -0.994594f, 0.45f, 0f, 0.05f));
        solidData.addOrReplaceChild("c31", CubeListBuilder.create().texOffs(87, 27).addBox(-1.5f, -3f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(5f, -8f, 0f, 0f, 0f, 1.15f));
        solidData.addOrReplaceChild("c32", CubeListBuilder.create().texOffs(13, 27).addBox(-1.5f, -4f, -1.5f, 3, 4, 3),
                PartPose.offsetAndRotation(7.73829f, -9.22546f, 0f, 0.05f, 0f, 0.7f));
        solidData.addOrReplaceChild("c33", CubeListBuilder.create().texOffs(34, 35).addBox(-2f, -2.5f, -2f, 4, 1, 4),
                PartPose.offsetAndRotation(7.73829f, -9.22546f, 0f, 0.05f, 0f, 0.7f));
        solidData.addOrReplaceChild("c34", CubeListBuilder.create().texOffs(100, 27).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(10.3119f, -12.281f, -0.199917f, 0.2f, 0f, 0.3f));
        solidData.addOrReplaceChild("c35", CubeListBuilder.create().texOffs(109, 27).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(11.4705f, -16.0262f, -0.994594f, 0.45f, 0f, -0.05f));
        solidData.addOrReplaceChild("c36", CubeListBuilder.create().texOffs(72, 35).addBox(-4.5f, -3f, 5f, 9, 3, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c37", CubeListBuilder.create().texOffs(0, 35).addBox(-3.5f, -9f, 5f, 7, 5, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        ModelPart model = LayerDefinition.create(data, 128, 128).bakeRoot();
        solid = model.getChild("solid");
        glow = model.getChild("glow");
    }

    @Override
    public void render(PoseStack matrices, MultiBufferSource consumers, int light,
                       AbstractClientPlayer player, float limbAngle, float limbDistance, float tickDelta,
                       float time, float headYaw, float headPitch) {
        if (player.isInvisible() || !player.getItemBySlot(EquipmentSlot.HEAD).is(EchoesMod.ARCHITECT_HELM.get())) return;
        var consumer = consumers.getBuffer(RenderType.entityCutoutNoCull(TEXTURE));
        matrices.pushPose();
        getParentModel().head.translateAndRotate(matrices);
        solid.render(matrices, consumer, light, OverlayTexture.NO_OVERLAY);
        glow.render(matrices, consumer, FULL_BRIGHT, OverlayTexture.NO_OVERLAY);
        matrices.popPose();
    }
}
