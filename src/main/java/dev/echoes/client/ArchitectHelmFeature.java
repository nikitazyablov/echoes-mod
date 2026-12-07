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
        solidData.addOrReplaceChild("c5", CubeListBuilder.create().texOffs(92, 29).addBox(-7.4f, -2.6f, -4.2f, 2, 1, 4),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c6", CubeListBuilder.create().texOffs(78, 38).addBox(-4.2f, -4.6f, -6.9f, 3, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c7", CubeListBuilder.create().texOffs(119, 38).addBox(-5.2f, -5.6f, -6.9f, 2, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c8", CubeListBuilder.create().texOffs(17, 15).addBox(5f, -5f, -5.2f, 2, 7, 6),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c9", CubeListBuilder.create().texOffs(105, 29).addBox(5.4f, -2.6f, -4.2f, 2, 1, 4),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c10", CubeListBuilder.create().texOffs(87, 38).addBox(1.2f, -4.6f, -6.9f, 3, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c11", CubeListBuilder.create().texOffs(0, 44).addBox(3.6f, -5.6f, -6.9f, 2, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c12", CubeListBuilder.create().texOffs(52, 38).addBox(-3f, -1.8f, -6.6f, 6, 3, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c13", CubeListBuilder.create().texOffs(7, 44).addBox(-2f, -0.8f, -6.9f, 4, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c14", CubeListBuilder.create().texOffs(67, 38).addBox(-1.5f, 1.2f, -6.6f, 3, 2, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c15", CubeListBuilder.create().texOffs(45, 0).addBox(-1f, -15.4f, -4.5f, 2, 6, 8),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c16", CubeListBuilder.create().texOffs(78, 15).addBox(-1.5f, -10.6f, -4.5f, 3, 1, 8),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c17", CubeListBuilder.create().texOffs(101, 15).addBox(-2f, -4f, -2f, 4, 4, 4),
                PartPose.offsetAndRotation(-5f, -7f, -1.5f, 0f, 0f, -1.35f));
        solidData.addOrReplaceChild("c18", CubeListBuilder.create().texOffs(17, 29).addBox(-1.5f, -4f, -1.5f, 3, 4, 3),
                PartPose.offsetAndRotation(-8.90289f, -7.87603f, -1.5f, 0.15f, 0f, -0.85f));
        solidData.addOrReplaceChild("c19", CubeListBuilder.create().texOffs(0, 38).addBox(-2f, -2.5f, -2f, 4, 1, 4),
                PartPose.offsetAndRotation(-8.90289f, -7.87603f, -1.5f, 0.15f, 0f, -0.85f));
        solidData.addOrReplaceChild("c20", CubeListBuilder.create().texOffs(30, 29).addBox(-1.5f, -4f, -1.5f, 3, 4, 3),
                PartPose.offsetAndRotation(-11.8743f, -10.4863f, -2.09775f, 0.45f, 0f, -0.35f));
        solidData.addOrReplaceChild("c21", CubeListBuilder.create().texOffs(17, 38).addBox(-1f, -3f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(-13.1093f, -13.8697f, -3.83761f, 0.8f, 0f, 0.15f));
        solidData.addOrReplaceChild("c22", CubeListBuilder.create().texOffs(0, 29).addBox(-2f, -4f, -2f, 4, 4, 4),
                PartPose.offsetAndRotation(5f, -7f, -1.5f, 0f, 0f, 1.35f));
        solidData.addOrReplaceChild("c23", CubeListBuilder.create().texOffs(43, 29).addBox(-1.5f, -4f, -1.5f, 3, 4, 3),
                PartPose.offsetAndRotation(8.90289f, -7.87603f, -1.5f, 0.15f, 0f, 0.85f));
        solidData.addOrReplaceChild("c24", CubeListBuilder.create().texOffs(26, 38).addBox(-2f, -2.5f, -2f, 4, 1, 4),
                PartPose.offsetAndRotation(8.90289f, -7.87603f, -1.5f, 0.15f, 0f, 0.85f));
        solidData.addOrReplaceChild("c25", CubeListBuilder.create().texOffs(56, 29).addBox(-1.5f, -4f, -1.5f, 3, 4, 3),
                PartPose.offsetAndRotation(11.8743f, -10.4863f, -2.09775f, 0.45f, 0f, 0.35f));
        solidData.addOrReplaceChild("c26", CubeListBuilder.create().texOffs(43, 38).addBox(-1f, -3f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(13.1093f, -13.8697f, -3.83761f, 0.8f, 0f, -0.15f));
        solidData.addOrReplaceChild("c27", CubeListBuilder.create().texOffs(69, 29).addBox(-4.5f, -3f, 5f, 9, 5, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c28", CubeListBuilder.create().texOffs(96, 38).addBox(-4.5f, 2f, 5f, 9, 1, 2),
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
