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
        solidData.addOrReplaceChild("c0", CubeListBuilder.create().texOffs(0, 0).addBox(-11f, -19.6f, -11f, 22, 2, 22),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c1", CubeListBuilder.create().texOffs(0, 25).addBox(-2f, -21.6f, -9f, 4, 2, 18),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c2", CubeListBuilder.create().texOffs(147, 0).addBox(-4f, -21.6f, -10f, 2, 2, 20),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c3", CubeListBuilder.create().texOffs(192, 0).addBox(2f, -21.6f, -10f, 2, 2, 20),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c4", CubeListBuilder.create().texOffs(0, 70).addBox(-4f, -21.6f, -11.2f, 8, 2, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c5", CubeListBuilder.create().texOffs(21, 70).addBox(-4f, -21.6f, 9.2f, 8, 2, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c6", CubeListBuilder.create().texOffs(184, 61).addBox(-7.6f, -23.6f, -6f, 2, 4, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c7", CubeListBuilder.create().texOffs(226, 46).addBox(-7.6f, -25.6f, -1f, 2, 6, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c8", CubeListBuilder.create().texOffs(193, 61).addBox(-7.6f, -23.6f, 4f, 2, 4, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c9", CubeListBuilder.create().texOffs(202, 61).addBox(5.6f, -23.6f, -6f, 2, 4, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c10", CubeListBuilder.create().texOffs(235, 46).addBox(5.6f, -25.6f, -1f, 2, 6, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c11", CubeListBuilder.create().texOffs(211, 61).addBox(5.6f, -23.6f, 4f, 2, 4, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c12", CubeListBuilder.create().texOffs(0, 61).addBox(-9f, -12f, -12f, 18, 6, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c13", CubeListBuilder.create().texOffs(45, 25).addBox(-2f, -12.4f, -13.2f, 4, 18, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c14", CubeListBuilder.create().texOffs(42, 70).addBox(-8f, -9.8f, -12.8f, 6, 2, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c15", CubeListBuilder.create().texOffs(41, 61).addBox(-4f, -2f, -2f, 8, 4, 4),
                PartPose.offsetAndRotation(-5.2f, -12.6f, -12.4f, 0f, 0f, 0.3f));
        solidData.addOrReplaceChild("c16", CubeListBuilder.create().texOffs(134, 46).addBox(-10f, -6f, -12.4f, 8, 8, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c17", CubeListBuilder.create().texOffs(59, 70).addBox(-11f, -7.2f, -13.2f, 10, 2, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c18", CubeListBuilder.create().texOffs(33, 46).addBox(-11f, -7.2f, -13.2f, 2, 10, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c19", CubeListBuilder.create().texOffs(89, 0).addBox(-12f, -12f, -6f, 2, 12, 12),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c20", CubeListBuilder.create().texOffs(58, 25).addBox(-13.2f, -12.4f, -6.8f, 2, 2, 14),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c21", CubeListBuilder.create().texOffs(91, 25).addBox(-13.2f, -12.4f, -6.8f, 2, 14, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c22", CubeListBuilder.create().texOffs(66, 61).addBox(-1f, -4f, -1f, 2, 6, 2),
                PartPose.offsetAndRotation(-12.4f, -8f, -4f, 0f, 0f, 1.2f));
        glowData.addOrReplaceChild("c23", CubeListBuilder.create().texOffs(84, 70).addBox(2f, -9.8f, -12.8f, 6, 2, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c24", CubeListBuilder.create().texOffs(75, 61).addBox(-4f, -2f, -2f, 8, 4, 4),
                PartPose.offsetAndRotation(5.2f, -12.6f, -12.4f, 0f, 0f, -0.3f));
        solidData.addOrReplaceChild("c25", CubeListBuilder.create().texOffs(155, 46).addBox(2f, -6f, -12.4f, 8, 8, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c26", CubeListBuilder.create().texOffs(101, 70).addBox(3f, -7.2f, -13.2f, 10, 2, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c27", CubeListBuilder.create().texOffs(42, 46).addBox(9f, -7.2f, -13.2f, 2, 10, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c28", CubeListBuilder.create().texOffs(118, 0).addBox(10f, -12f, -6f, 2, 12, 12),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c29", CubeListBuilder.create().texOffs(100, 25).addBox(11.2f, -12.4f, -6.8f, 2, 2, 14),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c30", CubeListBuilder.create().texOffs(133, 25).addBox(11.2f, -12.4f, -6.8f, 2, 14, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c31", CubeListBuilder.create().texOffs(100, 61).addBox(-1f, -4f, -1f, 2, 6, 2),
                PartPose.offsetAndRotation(12.4f, -8f, -4f, 0f, 0f, -1.2f));
        solidData.addOrReplaceChild("c32", CubeListBuilder.create().texOffs(220, 61).addBox(-3f, 2f, -12.4f, 6, 4, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c33", CubeListBuilder.create().texOffs(208, 25).addBox(-4f, -6f, -4f, 8, 6, 8),
                PartPose.offsetAndRotation(-10f, -15f, 0f, 0f, 0f, -1.25f));
        solidData.addOrReplaceChild("c34", CubeListBuilder.create().texOffs(142, 25).addBox(-4f, -8f, -4f, 8, 8, 8),
                PartPose.offsetAndRotation(-15.6939f, -16.8919f, 0f, 0f, 0f, -0.75f));
        solidData.addOrReplaceChild("c35", CubeListBuilder.create().texOffs(51, 46).addBox(-3f, -6f, -3f, 6, 6, 6),
                PartPose.offsetAndRotation(-21.147f, -22.7454f, 0f, 0f, 0f, -0.25f));
        glowData.addOrReplaceChild("c36", CubeListBuilder.create().texOffs(176, 46).addBox(-3f, -4f, -3f, 6, 4, 6),
                PartPose.offsetAndRotation(-22.6314f, -28.5589f, 0f, 0f, 0f, 0.25f));
        glowData.addOrReplaceChild("c37", CubeListBuilder.create().texOffs(109, 61).addBox(-2f, -4f, -2f, 4, 4, 4),
                PartPose.offsetAndRotation(-21.6418f, -32.4346f, 0f, 0f, 0f, 0.3f));
        solidData.addOrReplaceChild("c38", CubeListBuilder.create().texOffs(0, 46).addBox(-4f, -6f, -4f, 8, 6, 8),
                PartPose.offsetAndRotation(10f, -15f, 0f, 0f, 0f, 1.25f));
        solidData.addOrReplaceChild("c39", CubeListBuilder.create().texOffs(175, 25).addBox(-4f, -8f, -4f, 8, 8, 8),
                PartPose.offsetAndRotation(15.6939f, -16.8919f, 0f, 0f, 0f, 0.75f));
        solidData.addOrReplaceChild("c40", CubeListBuilder.create().texOffs(76, 46).addBox(-3f, -6f, -3f, 6, 6, 6),
                PartPose.offsetAndRotation(21.147f, -22.7454f, 0f, 0f, 0f, 0.25f));
        glowData.addOrReplaceChild("c41", CubeListBuilder.create().texOffs(201, 46).addBox(-3f, -4f, -3f, 6, 4, 6),
                PartPose.offsetAndRotation(22.6314f, -28.5589f, 0f, 0f, 0f, -0.25f));
        glowData.addOrReplaceChild("c42", CubeListBuilder.create().texOffs(126, 61).addBox(-2f, -4f, -2f, 4, 4, 4),
                PartPose.offsetAndRotation(21.6418f, -32.4346f, 0f, 0f, 0f, -0.3f));
        solidData.addOrReplaceChild("c43", CubeListBuilder.create().texOffs(143, 61).addBox(-9f, -6f, 10f, 18, 6, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c44", CubeListBuilder.create().texOffs(101, 46).addBox(-7f, -18f, 10f, 14, 10, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c45", CubeListBuilder.create().texOffs(126, 70).addBox(-9f, -18.8f, 11.2f, 18, 2, 2),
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
        var consumer = consumers.getBuffer(RenderType.entityCutoutNoCull(TEXTURE));
        matrices.pushPose();
        getParentModel().head.translateAndRotate(matrices);
        matrices.scale(0.5f, 0.5f, 0.5f);
        solid.render(matrices, consumer, light, OverlayTexture.NO_OVERLAY);
        glow.render(matrices, consumer, FULL_BRIGHT, OverlayTexture.NO_OVERLAY);
        matrices.popPose();
    }
}
