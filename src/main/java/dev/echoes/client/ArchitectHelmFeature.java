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
        solidData.addOrReplaceChild("c0", CubeListBuilder.create().texOffs(5, 34).addBox(-4.5f, -8f, -6.6f, 9, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c1", CubeListBuilder.create().texOffs(26, 34).addBox(-1.5f, -0.5f, -0.5f, 3, 1, 1),
                PartPose.offsetAndRotation(-2.6f, -6.9f, -6.6f, 0f, 0f, -0.35f));
        solidData.addOrReplaceChild("c2", CubeListBuilder.create().texOffs(52, 19).addBox(-4.5f, -7f, -6.2f, 4, 2, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c3", CubeListBuilder.create().texOffs(33, 25).addBox(-3.6f, -5.1f, -6.1f, 3, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c4", CubeListBuilder.create().texOffs(35, 34).addBox(-3f, -4.6f, -6.5f, 2, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c5", CubeListBuilder.create().texOffs(42, 34).addBox(-1.5f, -0.5f, -0.5f, 3, 1, 1),
                PartPose.offsetAndRotation(2.6f, -6.9f, -6.6f, 0f, 0f, 0.35f));
        solidData.addOrReplaceChild("c6", CubeListBuilder.create().texOffs(0, 25).addBox(0.5f, -7f, -6.2f, 4, 2, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c7", CubeListBuilder.create().texOffs(42, 25).addBox(0.6f, -5.1f, -6.1f, 3, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c8", CubeListBuilder.create().texOffs(51, 34).addBox(1f, -4.6f, -6.5f, 2, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c9", CubeListBuilder.create().texOffs(26, 0).addBox(-3f, -4f, -8.5f, 6, 3, 4),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c10", CubeListBuilder.create().texOffs(51, 25).addBox(-1.5f, -4.6f, -8.2f, 3, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c11", CubeListBuilder.create().texOffs(58, 34).addBox(-2f, -3.4f, -8.8f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c12", CubeListBuilder.create().texOffs(0, 38).addBox(1f, -3.4f, -8.8f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c13", CubeListBuilder.create().texOffs(0, 19).addBox(-3f, -0.8f, -8f, 6, 1, 4),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c14", CubeListBuilder.create().texOffs(0, 30).addBox(-2.6f, -1f, -8.2f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c15", CubeListBuilder.create().texOffs(5, 38).addBox(-2.6f, 0f, -8.2f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c16", CubeListBuilder.create().texOffs(5, 30).addBox(1.6f, -1f, -8.2f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c17", CubeListBuilder.create().texOffs(10, 38).addBox(1.6f, 0f, -8.2f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c18", CubeListBuilder.create().texOffs(15, 38).addBox(-2.8f, -1.9f, -8.2f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c19", CubeListBuilder.create().texOffs(20, 38).addBox(1.8f, -1.9f, -8.2f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c20", CubeListBuilder.create().texOffs(0, 0).addBox(-6f, -5f, -5f, 1, 5, 5),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c21", CubeListBuilder.create().texOffs(10, 30).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-6.2f, -1.5f, -3.5f, 0f, 0f, 0.9f));
        solidData.addOrReplaceChild("c22", CubeListBuilder.create().texOffs(15, 30).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-6.2f, -3.3f, -4.2f, 0f, 0f, 0.9f));
        solidData.addOrReplaceChild("c23", CubeListBuilder.create().texOffs(13, 0).addBox(5f, -5f, -5f, 1, 5, 5),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c24", CubeListBuilder.create().texOffs(20, 30).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(6.2f, -1.5f, -3.5f, 0f, 0f, -0.9f));
        solidData.addOrReplaceChild("c25", CubeListBuilder.create().texOffs(25, 30).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(6.2f, -3.3f, -4.2f, 0f, 0f, -0.9f));
        glowData.addOrReplaceChild("c26", CubeListBuilder.create().texOffs(30, 30).addBox(-1f, -1f, -0.5f, 2, 2, 1),
                PartPose.offsetAndRotation(0f, -8.8f, -5.6f, 0f, 0f, 0.785398f));
        solidData.addOrReplaceChild("c27", CubeListBuilder.create().texOffs(37, 30).addBox(-0.5f, -1.25f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(1.6f, -7.2f, -5.4f, 0f, 0f, -0.785398f));
        solidData.addOrReplaceChild("c28", CubeListBuilder.create().texOffs(42, 30).addBox(-0.5f, -1.25f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(1.6f, -10.4f, -5.4f, 0f, 0f, 0.785398f));
        solidData.addOrReplaceChild("c29", CubeListBuilder.create().texOffs(47, 30).addBox(-0.5f, -1.25f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-1.6f, -7.2f, -5.4f, 0f, 0f, 0.785398f));
        solidData.addOrReplaceChild("c30", CubeListBuilder.create().texOffs(52, 30).addBox(-0.5f, -1.25f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-1.6f, -10.4f, -5.4f, 0f, 0f, -0.785398f));
        solidData.addOrReplaceChild("c31", CubeListBuilder.create().texOffs(57, 30).addBox(-0.5f, -11f, -4f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c32", CubeListBuilder.create().texOffs(13, 25).addBox(-0.5f, -12f, -2f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c33", CubeListBuilder.create().texOffs(21, 19).addBox(-0.5f, -13f, 0f, 1, 4, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c34", CubeListBuilder.create().texOffs(18, 25).addBox(-0.5f, -12f, 2f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c35", CubeListBuilder.create().texOffs(0, 34).addBox(-0.5f, -11f, 4f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c36", CubeListBuilder.create().texOffs(13, 11).addBox(-1.5f, -3f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(-4.8f, -7.4f, 0f, -0.15f, 0f, -0.95f));
        solidData.addOrReplaceChild("c37", CubeListBuilder.create().texOffs(47, 0).addBox(-1.5f, -4f, -1.5f, 3, 4, 3),
                PartPose.offsetAndRotation(-7.21285f, -9.12545f, 0.448314f, -0.45f, 0f, -0.55f));
        solidData.addOrReplaceChild("c38", CubeListBuilder.create().texOffs(26, 11).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(-9.09545f, -12.1961f, 2.18818f, -0.75f, 0f, -0.3f));
        solidData.addOrReplaceChild("c39", CubeListBuilder.create().texOffs(23, 25).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-9.96037f, -14.9921f, 4.91473f, -1f, 0f, -0.05f));
        solidData.addOrReplaceChild("c40", CubeListBuilder.create().texOffs(35, 11).addBox(-1.5f, -3f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(4.8f, -7.4f, 0f, -0.15f, 0f, 0.95f));
        solidData.addOrReplaceChild("c41", CubeListBuilder.create().texOffs(0, 11).addBox(-1.5f, -4f, -1.5f, 3, 4, 3),
                PartPose.offsetAndRotation(7.21285f, -9.12545f, 0.448314f, -0.45f, 0f, 0.55f));
        solidData.addOrReplaceChild("c42", CubeListBuilder.create().texOffs(48, 11).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(9.09545f, -12.1961f, 2.18818f, -0.75f, 0f, 0.3f));
        solidData.addOrReplaceChild("c43", CubeListBuilder.create().texOffs(28, 25).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(9.96037f, -14.9921f, 4.91473f, -1f, 0f, 0.05f));
        solidData.addOrReplaceChild("c44", CubeListBuilder.create().texOffs(26, 19).addBox(-4.5f, -3f, 5f, 9, 4, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c45", CubeListBuilder.create().texOffs(47, 19).addBox(-0.5f, -3f, 6f, 1, 4, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        ModelPart model = LayerDefinition.create(data, 64, 64).bakeRoot();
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
