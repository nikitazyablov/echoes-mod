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
        solidData.addOrReplaceChild("c0", CubeListBuilder.create().texOffs(0, 0).addBox(-5.5f, -9.8f, -5.5f, 11, 1, 11),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c1", CubeListBuilder.create().texOffs(0, 13).addBox(-1f, -10.8f, -4.5f, 2, 1, 9),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c2", CubeListBuilder.create().texOffs(75, 0).addBox(-2f, -10.8f, -5f, 1, 1, 10),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c3", CubeListBuilder.create().texOffs(98, 0).addBox(1f, -10.8f, -5f, 1, 1, 10),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c4", CubeListBuilder.create().texOffs(0, 37).addBox(-2f, -10.8f, -5.6f, 4, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c5", CubeListBuilder.create().texOffs(11, 37).addBox(-2f, -10.8f, 4.6f, 4, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c6", CubeListBuilder.create().texOffs(96, 32).addBox(-3.8f, -11.8f, -3f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c7", CubeListBuilder.create().texOffs(118, 24).addBox(-3.8f, -12.8f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c8", CubeListBuilder.create().texOffs(101, 32).addBox(-3.8f, -11.8f, 2f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c9", CubeListBuilder.create().texOffs(106, 32).addBox(2.8f, -11.8f, -3f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c10", CubeListBuilder.create().texOffs(123, 24).addBox(2.8f, -12.8f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c11", CubeListBuilder.create().texOffs(111, 32).addBox(2.8f, -11.8f, 2f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c12", CubeListBuilder.create().texOffs(0, 32).addBox(-4.5f, -6f, -6f, 9, 3, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c13", CubeListBuilder.create().texOffs(23, 13).addBox(-1f, -6.2f, -6.6f, 2, 9, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c14", CubeListBuilder.create().texOffs(22, 37).addBox(-4f, -4.9f, -6.4f, 3, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c15", CubeListBuilder.create().texOffs(21, 32).addBox(-2f, -1f, -1f, 4, 2, 2),
                PartPose.offsetAndRotation(-2.6f, -6.3f, -6.2f, 0f, 0f, 0.3f));
        solidData.addOrReplaceChild("c16", CubeListBuilder.create().texOffs(70, 24).addBox(-5f, -3f, -6.2f, 4, 4, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c17", CubeListBuilder.create().texOffs(31, 37).addBox(-5.5f, -3.6f, -6.6f, 5, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c18", CubeListBuilder.create().texOffs(17, 24).addBox(-5.5f, -3.6f, -6.6f, 1, 5, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c19", CubeListBuilder.create().texOffs(45, 0).addBox(-6f, -6f, -3f, 1, 6, 6),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c20", CubeListBuilder.create().texOffs(30, 13).addBox(-6.6f, -6.2f, -3.4f, 1, 1, 7),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c21", CubeListBuilder.create().texOffs(47, 13).addBox(-6.6f, -6.2f, -3.4f, 1, 7, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c22", CubeListBuilder.create().texOffs(34, 32).addBox(-0.5f, -2f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-6.2f, -4f, -2f, 0f, 0f, 1.2f));
        glowData.addOrReplaceChild("c23", CubeListBuilder.create().texOffs(44, 37).addBox(1f, -4.9f, -6.4f, 3, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c24", CubeListBuilder.create().texOffs(39, 32).addBox(-2f, -1f, -1f, 4, 2, 2),
                PartPose.offsetAndRotation(2.6f, -6.3f, -6.2f, 0f, 0f, -0.3f));
        solidData.addOrReplaceChild("c25", CubeListBuilder.create().texOffs(81, 24).addBox(1f, -3f, -6.2f, 4, 4, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c26", CubeListBuilder.create().texOffs(53, 37).addBox(1.5f, -3.6f, -6.6f, 5, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c27", CubeListBuilder.create().texOffs(22, 24).addBox(4.5f, -3.6f, -6.6f, 1, 5, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c28", CubeListBuilder.create().texOffs(60, 0).addBox(5f, -6f, -3f, 1, 6, 6),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c29", CubeListBuilder.create().texOffs(52, 13).addBox(5.6f, -6.2f, -3.4f, 1, 1, 7),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c30", CubeListBuilder.create().texOffs(69, 13).addBox(5.6f, -6.2f, -3.4f, 1, 7, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c31", CubeListBuilder.create().texOffs(52, 32).addBox(-0.5f, -2f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(6.2f, -4f, -2f, 0f, 0f, -1.2f));
        solidData.addOrReplaceChild("c32", CubeListBuilder.create().texOffs(116, 32).addBox(-1.5f, 1f, -6.2f, 3, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c33", CubeListBuilder.create().texOffs(108, 13).addBox(-2f, -3f, -2f, 4, 3, 4),
                PartPose.offsetAndRotation(-5f, -7.5f, 0f, 0f, 0f, -1.25f));
        solidData.addOrReplaceChild("c34", CubeListBuilder.create().texOffs(74, 13).addBox(-2f, -4f, -2f, 4, 4, 4),
                PartPose.offsetAndRotation(-7.84695f, -8.44597f, 0f, 0f, 0f, -0.75f));
        solidData.addOrReplaceChild("c35", CubeListBuilder.create().texOffs(27, 24).addBox(-1.5f, -3f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(-10.5735f, -11.3727f, 0f, 0f, 0f, -0.25f));
        glowData.addOrReplaceChild("c36", CubeListBuilder.create().texOffs(92, 24).addBox(-1.5f, -2f, -1.5f, 3, 2, 3),
                PartPose.offsetAndRotation(-11.3157f, -14.2795f, 0f, 0f, 0f, 0.25f));
        glowData.addOrReplaceChild("c37", CubeListBuilder.create().texOffs(57, 32).addBox(-1f, -2f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(-10.8209f, -16.2173f, 0f, 0f, 0f, 0.3f));
        solidData.addOrReplaceChild("c38", CubeListBuilder.create().texOffs(0, 24).addBox(-2f, -3f, -2f, 4, 3, 4),
                PartPose.offsetAndRotation(5f, -7.5f, 0f, 0f, 0f, 1.25f));
        solidData.addOrReplaceChild("c39", CubeListBuilder.create().texOffs(91, 13).addBox(-2f, -4f, -2f, 4, 4, 4),
                PartPose.offsetAndRotation(7.84695f, -8.44597f, 0f, 0f, 0f, 0.75f));
        solidData.addOrReplaceChild("c40", CubeListBuilder.create().texOffs(40, 24).addBox(-1.5f, -3f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(10.5735f, -11.3727f, 0f, 0f, 0f, 0.25f));
        glowData.addOrReplaceChild("c41", CubeListBuilder.create().texOffs(105, 24).addBox(-1.5f, -2f, -1.5f, 3, 2, 3),
                PartPose.offsetAndRotation(11.3157f, -14.2795f, 0f, 0f, 0f, -0.25f));
        glowData.addOrReplaceChild("c42", CubeListBuilder.create().texOffs(66, 32).addBox(-1f, -2f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(10.8209f, -16.2173f, 0f, 0f, 0f, -0.3f));
        solidData.addOrReplaceChild("c43", CubeListBuilder.create().texOffs(75, 32).addBox(-4.5f, -3f, 5f, 9, 3, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c44", CubeListBuilder.create().texOffs(53, 24).addBox(-3.5f, -9f, 5f, 7, 5, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c45", CubeListBuilder.create().texOffs(66, 37).addBox(-4.5f, -9.4f, 5.6f, 9, 1, 1),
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
