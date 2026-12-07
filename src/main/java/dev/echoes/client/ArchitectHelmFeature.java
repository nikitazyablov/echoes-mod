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
        solidData.addOrReplaceChild("c0", CubeListBuilder.create().texOffs(5, 38).addBox(-5.5f, -6.5f, -6f, 11, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c1", CubeListBuilder.create().texOffs(23, 47).addBox(-5.5f, -6.9f, -6.1f, 11, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c2", CubeListBuilder.create().texOffs(30, 38).addBox(-4.5f, -4.6f, -5.6f, 9, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c3", CubeListBuilder.create().texOffs(48, 47).addBox(-3.8f, -4.2f, -5.9f, 3, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c4", CubeListBuilder.create().texOffs(0, 51).addBox(0.8f, -4.2f, -5.9f, 3, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c5", CubeListBuilder.create().texOffs(26, 11).addBox(-0.5f, -4.6f, -6.2f, 1, 5, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c6", CubeListBuilder.create().texOffs(17, 32).addBox(-3.5f, -1.8f, -5.6f, 7, 3, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c7", CubeListBuilder.create().texOffs(51, 38).addBox(-2.6f, -1.3f, -5.9f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c8", CubeListBuilder.create().texOffs(56, 38).addBox(-0.5f, -1.3f, -5.9f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c9", CubeListBuilder.create().texOffs(0, 43).addBox(1.6f, -1.3f, -5.9f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c10", CubeListBuilder.create().texOffs(9, 51).addBox(-3.5f, 1.2f, -5.7f, 7, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c11", CubeListBuilder.create().texOffs(0, 0).addBox(-6f, -4f, -4.5f, 1, 5, 5),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c12", CubeListBuilder.create().texOffs(26, 51).addBox(-6.6f, -2.5f, -3.2f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c13", CubeListBuilder.create().texOffs(31, 51).addBox(-6.6f, -0.5f, -1f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c14", CubeListBuilder.create().texOffs(13, 0).addBox(5f, -4f, -4.5f, 1, 5, 5),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c15", CubeListBuilder.create().texOffs(36, 51).addBox(5.6f, -2.5f, -3.2f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c16", CubeListBuilder.create().texOffs(41, 51).addBox(5.6f, -0.5f, -1f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c17", CubeListBuilder.create().texOffs(34, 32).addBox(-0.5f, -11f, -5f, 1, 2, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c18", CubeListBuilder.create().texOffs(47, 19).addBox(-0.5f, -12f, -3f, 1, 3, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c19", CubeListBuilder.create().texOffs(31, 11).addBox(-0.5f, -13f, -1f, 1, 4, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c20", CubeListBuilder.create().texOffs(54, 19).addBox(-0.5f, -12f, 1f, 1, 3, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c21", CubeListBuilder.create().texOffs(41, 32).addBox(-0.5f, -11f, 3f, 1, 2, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c22", CubeListBuilder.create().texOffs(5, 43).addBox(-0.5f, -13.6f, -1f, 1, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c23", CubeListBuilder.create().texOffs(12, 43).addBox(-3.2f, -10f, -3f, 1, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c24", CubeListBuilder.create().texOffs(48, 32).addBox(-3.2f, -11f, -0.4f, 1, 2, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c25", CubeListBuilder.create().texOffs(19, 43).addBox(-3.2f, -10f, 2.2f, 1, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c26", CubeListBuilder.create().texOffs(26, 43).addBox(2.2f, -10f, -3f, 1, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c27", CubeListBuilder.create().texOffs(55, 32).addBox(2.2f, -11f, -0.4f, 1, 2, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c28", CubeListBuilder.create().texOffs(33, 43).addBox(2.2f, -10f, 2.2f, 1, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c29", CubeListBuilder.create().texOffs(40, 43).addBox(-1f, -1f, -0.5f, 2, 2, 1),
                PartPose.offsetAndRotation(0f, -8f, -5.7f, 0f, 0f, 0.785398f));
        solidData.addOrReplaceChild("c30", CubeListBuilder.create().texOffs(47, 43).addBox(-0.5f, -1.25f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(1.6f, -6.4f, -5.5f, 0f, 0f, -0.785398f));
        solidData.addOrReplaceChild("c31", CubeListBuilder.create().texOffs(52, 43).addBox(-0.5f, -1.25f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(1.6f, -9.6f, -5.5f, 0f, 0f, 0.785398f));
        solidData.addOrReplaceChild("c32", CubeListBuilder.create().texOffs(57, 43).addBox(-0.5f, -1.25f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-1.6f, -6.4f, -5.5f, 0f, 0f, 0.785398f));
        solidData.addOrReplaceChild("c33", CubeListBuilder.create().texOffs(0, 47).addBox(-0.5f, -1.25f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-1.6f, -9.6f, -5.5f, 0f, 0f, -0.785398f));
        solidData.addOrReplaceChild("c34", CubeListBuilder.create().texOffs(26, 0).addBox(-2f, -3f, -2f, 4, 3, 4),
                PartPose.offsetAndRotation(-5.3f, -6.5f, -0.5f, 0f, 0f, -1.25f));
        solidData.addOrReplaceChild("c35", CubeListBuilder.create().texOffs(38, 11).addBox(-1.5f, -3f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(-8.14695f, -7.44597f, -0.5f, 0.2f, 0f, -0.85f));
        glowData.addOrReplaceChild("c36", CubeListBuilder.create().texOffs(46, 51).addBox(-0.5f, -1.2f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(-10.3559f, -9.38645f, -1.09601f, 0.2f, 0f, -0.85f));
        solidData.addOrReplaceChild("c37", CubeListBuilder.create().texOffs(51, 11).addBox(-1.5f, -3f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(-10.3559f, -9.38645f, -1.09601f, 0.5f, 0f, -0.35f));
        glowData.addOrReplaceChild("c38", CubeListBuilder.create().texOffs(51, 51).addBox(-0.5f, -1.2f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(-11.2586f, -11.8596f, -2.53428f, 0.5f, 0f, -0.35f));
        solidData.addOrReplaceChild("c39", CubeListBuilder.create().texOffs(0, 26).addBox(-1f, -3f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(-11.2586f, -11.8596f, -2.53428f, 0.85f, 0f, 0.2f));
        glowData.addOrReplaceChild("c40", CubeListBuilder.create().texOffs(56, 51).addBox(-0.5f, -1.2f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(-10.8653f, -13.8001f, -4.78813f, 0.85f, 0f, 0.2f));
        solidData.addOrReplaceChild("c41", CubeListBuilder.create().texOffs(43, 0).addBox(-2f, -3f, -2f, 4, 3, 4),
                PartPose.offsetAndRotation(5.3f, -6.5f, -0.5f, 0f, 0f, 1.25f));
        solidData.addOrReplaceChild("c42", CubeListBuilder.create().texOffs(0, 19).addBox(-1.5f, -3f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(8.14695f, -7.44597f, -0.5f, 0.2f, 0f, 0.85f));
        glowData.addOrReplaceChild("c43", CubeListBuilder.create().texOffs(0, 54).addBox(-0.5f, -1.2f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(10.3559f, -9.38645f, -1.09601f, 0.2f, 0f, 0.85f));
        solidData.addOrReplaceChild("c44", CubeListBuilder.create().texOffs(13, 19).addBox(-1.5f, -3f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(10.3559f, -9.38645f, -1.09601f, 0.5f, 0f, 0.35f));
        glowData.addOrReplaceChild("c45", CubeListBuilder.create().texOffs(5, 54).addBox(-0.5f, -1.2f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(11.2586f, -11.8596f, -2.53428f, 0.5f, 0f, 0.35f));
        solidData.addOrReplaceChild("c46", CubeListBuilder.create().texOffs(9, 26).addBox(-1f, -3f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(11.2586f, -11.8596f, -2.53428f, 0.85f, 0f, -0.2f));
        glowData.addOrReplaceChild("c47", CubeListBuilder.create().texOffs(10, 54).addBox(-0.5f, -1.2f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(10.8653f, -13.8001f, -4.78813f, 0.85f, 0f, -0.2f));
        solidData.addOrReplaceChild("c48", CubeListBuilder.create().texOffs(18, 26).addBox(-6.1f, -7.6f, -1.6f, 1, 2, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c49", CubeListBuilder.create().texOffs(27, 26).addBox(5.1f, -7.6f, -1.6f, 1, 2, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c50", CubeListBuilder.create().texOffs(0, 11).addBox(-4.1f, -13f, 1.5f, 3, 4, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c51", CubeListBuilder.create().texOffs(36, 26).addBox(-4.6f, -13.8f, 1f, 4, 1, 4),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c52", CubeListBuilder.create().texOffs(5, 47).addBox(-3.6f, -14.2f, 2f, 2, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c53", CubeListBuilder.create().texOffs(13, 11).addBox(1.1f, -13f, 1.5f, 3, 4, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c54", CubeListBuilder.create().texOffs(0, 32).addBox(0.6f, -13.8f, 1f, 4, 1, 4),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c55", CubeListBuilder.create().texOffs(14, 47).addBox(1.6f, -14.2f, 2f, 2, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c56", CubeListBuilder.create().texOffs(26, 19).addBox(-4.5f, -2.5f, 5f, 9, 5, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c57", CubeListBuilder.create().texOffs(15, 54).addBox(-4.5f, 2.5f, 5f, 9, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c58", CubeListBuilder.create().texOffs(0, 38).addBox(-0.5f, -1.5f, 6f, 1, 3, 1),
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
