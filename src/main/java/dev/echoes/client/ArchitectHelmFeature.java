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
        solidData.addOrReplaceChild("c0", CubeListBuilder.create().texOffs(0, 0).addBox(-5.5f, -8.5f, -5.6f, 11, 3, 10),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c1", CubeListBuilder.create().texOffs(0, 14).addBox(-6f, -5.6f, -6.3f, 12, 1, 11),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c2", CubeListBuilder.create().texOffs(34, 27).addBox(-1f, -5.5f, -6.3f, 2, 8, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c3", CubeListBuilder.create().texOffs(47, 14).addBox(-7f, -4.6f, -5.2f, 2, 6, 5),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c4", CubeListBuilder.create().texOffs(31, 48).addBox(-4.2f, -4.2f, -5.9f, 3, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c5", CubeListBuilder.create().texOffs(49, 48).addBox(-5f, -5.4f, -5.9f, 2, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c6", CubeListBuilder.create().texOffs(0, 27).addBox(5f, -4.6f, -5.2f, 2, 6, 5),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c7", CubeListBuilder.create().texOffs(40, 48).addBox(1.2f, -4.2f, -5.9f, 3, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        glowData.addOrReplaceChild("c8", CubeListBuilder.create().texOffs(56, 48).addBox(3.5f, -5.4f, -5.9f, 2, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c9", CubeListBuilder.create().texOffs(15, 27).addBox(-1f, -13f, -4.5f, 2, 4, 7),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        solidData.addOrReplaceChild("c10", CubeListBuilder.create().texOffs(41, 27).addBox(-2f, -4f, -2f, 4, 4, 4),
                PartPose.offsetAndRotation(-5.3f, -6.5f, -0.5f, 0f, 0f, -1.3f));
        solidData.addOrReplaceChild("c11", CubeListBuilder.create().texOffs(17, 39).addBox(-1.5f, -4f, -1.5f, 3, 4, 3),
                PartPose.offsetAndRotation(-9.15423f, -7.57f, -0.5f, 0.2f, 0f, -0.8f));
        solidData.addOrReplaceChild("c12", CubeListBuilder.create().texOffs(30, 39).addBox(-1.5f, -4f, -1.5f, 3, 4, 3),
                PartPose.offsetAndRotation(-11.9665f, -10.3013f, -1.29468f, 0.5f, 0f, -0.3f));
        solidData.addOrReplaceChild("c13", CubeListBuilder.create().texOffs(13, 48).addBox(-1f, -3f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(-13.0038f, -13.6548f, -3.21238f, 0.9f, 0f, 0.2f));
        solidData.addOrReplaceChild("c14", CubeListBuilder.create().texOffs(0, 39).addBox(-2f, -4f, -2f, 4, 4, 4),
                PartPose.offsetAndRotation(5.3f, -6.5f, -0.5f, 0f, 0f, 1.3f));
        solidData.addOrReplaceChild("c15", CubeListBuilder.create().texOffs(43, 39).addBox(-1.5f, -4f, -1.5f, 3, 4, 3),
                PartPose.offsetAndRotation(9.15423f, -7.57f, -0.5f, 0.2f, 0f, 0.8f));
        solidData.addOrReplaceChild("c16", CubeListBuilder.create().texOffs(0, 48).addBox(-1.5f, -4f, -1.5f, 3, 4, 3),
                PartPose.offsetAndRotation(11.9665f, -10.3013f, -1.29468f, 0.5f, 0f, 0.3f));
        solidData.addOrReplaceChild("c17", CubeListBuilder.create().texOffs(22, 48).addBox(-1f, -3f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(13.0038f, -13.6548f, -3.21238f, 0.9f, 0f, -0.2f));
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
