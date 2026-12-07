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
        solidData.addOrReplaceChild("c0", CubeListBuilder.create().texOffs(0, 0).addBox(-5.5f, -8.6f, -6.6f, 11, 3, 11),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c1", CubeListBuilder.create().texOffs(66, 0).addBox(-6f, -5.7f, -6.8f, 12, 1, 12),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c2", CubeListBuilder.create().texOffs(34, 15).addBox(-4.5f, -9.4f, -4.5f, 9, 1, 9),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c3", CubeListBuilder.create().texOffs(71, 15).addBox(-1f, -5.2f, -6.6f, 2, 8, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c4", CubeListBuilder.create().texOffs(0, 15).addBox(-7f, -5f, -5.2f, 2, 7, 6),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c5", CubeListBuilder.create().texOffs(58, 29).addBox(-7.4f, -2.6f, -4.2f, 2, 1, 4),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c6", CubeListBuilder.create().texOffs(89, 37).addBox(-4.4f, -4.6f, -6.9f, 3, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c7", CubeListBuilder.create().texOffs(98, 37).addBox(-5.2f, -5.5f, -6.9f, 2, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c8", CubeListBuilder.create().texOffs(17, 15).addBox(5f, -5f, -5.2f, 2, 7, 6),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c9", CubeListBuilder.create().texOffs(71, 29).addBox(5.4f, -2.6f, -4.2f, 2, 1, 4),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c10", CubeListBuilder.create().texOffs(105, 37).addBox(1.4f, -4.6f, -6.9f, 3, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c11", CubeListBuilder.create().texOffs(114, 37).addBox(3.6f, -5.5f, -6.9f, 2, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c12", CubeListBuilder.create().texOffs(94, 29).addBox(-3f, -1.8f, -6.6f, 6, 3, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c13", CubeListBuilder.create().texOffs(31, 37).addBox(-1.5f, -1.4f, -6.9f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c14", CubeListBuilder.create().texOffs(36, 37).addBox(-0.5f, -1.4f, -6.9f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c15", CubeListBuilder.create().texOffs(41, 37).addBox(0.5f, -1.4f, -6.9f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c16", CubeListBuilder.create().texOffs(0, 42).addBox(-3.5f, -2f, -6.9f, 7, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c17", CubeListBuilder.create().texOffs(109, 29).addBox(-1.5f, 1.2f, -6.6f, 3, 2, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c18", CubeListBuilder.create().texOffs(45, 0).addBox(-1f, -15.4f, -4.5f, 2, 6, 8),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c19", CubeListBuilder.create().texOffs(78, 15).addBox(-1.5f, -10.6f, -4.5f, 3, 1, 8),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c20", CubeListBuilder.create().texOffs(46, 37).addBox(-0.5f, -2.5f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-6.4f, -3f, -3f, 0f, 0f, -0.9f));
        solidData.addOrReplaceChild("c21", CubeListBuilder.create().texOffs(120, 29).addBox(-0.5f, -2.5f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-6.6f, -4.8f, -1.5f, 0f, 0f, -1.1f));
        solidData.addOrReplaceChild("c22", CubeListBuilder.create().texOffs(51, 37).addBox(-0.5f, -2.5f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-6.2f, -6.4f, 0f, 0f, 0f, -0.6f));
        solidData.addOrReplaceChild("c23", CubeListBuilder.create().texOffs(56, 37).addBox(-0.5f, -2.5f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(6.4f, -3f, -3f, 0f, 0f, 0.9f));
        solidData.addOrReplaceChild("c24", CubeListBuilder.create().texOffs(0, 37).addBox(-0.5f, -2.5f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(6.6f, -4.8f, -1.5f, 0f, 0f, 1.1f));
        solidData.addOrReplaceChild("c25", CubeListBuilder.create().texOffs(61, 37).addBox(-0.5f, -2.5f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(6.2f, -6.4f, 0f, 0f, 0f, 0.6f));
        solidData.addOrReplaceChild("c26", CubeListBuilder.create().texOffs(32, 29).addBox(-1.5f, -3f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(-5f, -7f, -1.5f, 0f, 0f, -1.2f));
        solidData.addOrReplaceChild("c27", CubeListBuilder.create().texOffs(101, 15).addBox(-1f, -5f, -1f, 2, 5, 2),
                PartPose.offsetAndRotation(-7.79612f, -8.08707f, -1.5f, 0.1f, 0f, -0.55f));
        solidData.addOrReplaceChild("c28", CubeListBuilder.create().texOffs(5, 37).addBox(-1.5f, -2.5f, -1.5f, 3, 1, 3),
                PartPose.offsetAndRotation(-7.79612f, -8.08707f, -1.5f, 0.1f, 0f, -0.55f));
        solidData.addOrReplaceChild("c29", CubeListBuilder.create().texOffs(110, 15).addBox(-1f, -5f, -1f, 2, 5, 2),
                PartPose.offsetAndRotation(-10.3965f, -12.3284f, -1.99917f, 0.3f, 0f, -0.2f));
        solidData.addOrReplaceChild("c30", CubeListBuilder.create().texOffs(84, 29).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(-11.3455f, -17.0099f, -3.47677f, 0.55f, 0f, 0.1f));
        solidData.addOrReplaceChild("c31", CubeListBuilder.create().texOffs(45, 29).addBox(-1.5f, -3f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(5f, -7f, -1.5f, 0f, 0f, 1.2f));
        solidData.addOrReplaceChild("c32", CubeListBuilder.create().texOffs(119, 15).addBox(-1f, -5f, -1f, 2, 5, 2),
                PartPose.offsetAndRotation(7.79612f, -8.08707f, -1.5f, 0.1f, 0f, 0.55f));
        solidData.addOrReplaceChild("c33", CubeListBuilder.create().texOffs(18, 37).addBox(-1.5f, -2.5f, -1.5f, 3, 1, 3),
                PartPose.offsetAndRotation(7.79612f, -8.08707f, -1.5f, 0.1f, 0f, 0.55f));
        solidData.addOrReplaceChild("c34", CubeListBuilder.create().texOffs(0, 29).addBox(-1f, -5f, -1f, 2, 5, 2),
                PartPose.offsetAndRotation(10.3965f, -12.3284f, -1.99917f, 0.3f, 0f, 0.2f));
        solidData.addOrReplaceChild("c35", CubeListBuilder.create().texOffs(89, 29).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(11.3455f, -17.0099f, -3.47677f, 0.55f, 0f, -0.1f));
        solidData.addOrReplaceChild("c36", CubeListBuilder.create().texOffs(9, 29).addBox(-4.5f, -3f, 5f, 9, 5, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c37", CubeListBuilder.create().texOffs(66, 37).addBox(-4.5f, 2f, 5f, 9, 1, 2),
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
