// Сгенерировано tools/gen_cuirass.py
package dev.echoes.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.echoes.EchoesMod;
import net.minecraft.client.model.*;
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

/** Объёмные пластины, ядро и кристаллы поверх обычной брони. */
public class CuirassCrystalsFeature extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
    private static final ResourceLocation TEXTURE = EchoesMod.id("textures/entity/cuirass_crystals.png");
    private static final int FULL_BRIGHT = 0xF000F0;
    private final ModelPart chestSolid;
    private final ModelPart chestGlow;
    private final ModelPart leftSolid;
    private final ModelPart leftGlow;
    private final ModelPart rightSolid;
    private final ModelPart rightGlow;

    public CuirassCrystalsFeature(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> context) {
        super(context);
        MeshDefinition data = new MeshDefinition();
        PartDefinition root = data.getRoot();
        PartDefinition chestSolidData = root.addOrReplaceChild("chestSolid", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition chestGlowData = root.addOrReplaceChild("chestGlow", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition leftSolidData = root.addOrReplaceChild("leftSolid", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition leftGlowData = root.addOrReplaceChild("leftGlow", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition rightSolidData = root.addOrReplaceChild("rightSolid", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition rightGlowData = root.addOrReplaceChild("rightGlow", CubeListBuilder.create(), PartPose.ZERO);
        chestGlowData.addOrReplaceChild("c0", CubeListBuilder.create().texOffs(24, 17).addBox(-1f, -1f, -0.5f, 2, 2, 1),
                PartPose.offsetAndRotation(0f, 4.5f, -3.3f, 0f, 0f, 0.785398f));
        chestSolidData.addOrReplaceChild("c1", CubeListBuilder.create().texOffs(31, 17).addBox(-0.5f, -1.25f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(1.7f, 6.2f, -3f, 0f, 0f, -0.785398f));
        chestSolidData.addOrReplaceChild("c2", CubeListBuilder.create().texOffs(36, 17).addBox(-0.5f, -1.25f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(1.7f, 2.8f, -3f, 0f, 0f, 0.785398f));
        chestSolidData.addOrReplaceChild("c3", CubeListBuilder.create().texOffs(41, 17).addBox(-0.5f, -1.25f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-1.7f, 6.2f, -3f, 0f, 0f, 0.785398f));
        chestSolidData.addOrReplaceChild("c4", CubeListBuilder.create().texOffs(46, 17).addBox(-0.5f, -1.25f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-1.7f, 2.8f, -3f, 0f, 0f, -0.785398f));
        chestSolidData.addOrReplaceChild("c5", CubeListBuilder.create().texOffs(0, 22).addBox(-1.5f, -0.5f, -0.5f, 3, 1, 1),
                PartPose.offsetAndRotation(2.4f, 0f, -3.2f, 0f, 0f, -0.4f));
        chestSolidData.addOrReplaceChild("c6", CubeListBuilder.create().texOffs(51, 17).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(3.9f, -0.4f, -2.4f, 0f, 0f, 0.25f));
        chestSolidData.addOrReplaceChild("c7", CubeListBuilder.create().texOffs(9, 22).addBox(-1.5f, -0.5f, -0.5f, 3, 1, 1),
                PartPose.offsetAndRotation(-2.4f, 0f, -3.2f, 0f, 0f, 0.4f));
        chestSolidData.addOrReplaceChild("c8", CubeListBuilder.create().texOffs(56, 17).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-3.9f, -0.4f, -2.4f, 0f, 0f, -0.25f));
        chestGlowData.addOrReplaceChild("c9", CubeListBuilder.create().texOffs(31, 10).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(1.5f, 3f, 3f, -0.65f, 0f, 0.4f));
        chestGlowData.addOrReplaceChild("c10", CubeListBuilder.create().texOffs(36, 10).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-1.5f, 3f, 3f, -0.65f, 0f, -0.4f));
        leftSolidData.addOrReplaceChild("c11", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5f, -3.8f, -3.2f, 5, 3, 6),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        leftSolidData.addOrReplaceChild("c12", CubeListBuilder.create().texOffs(46, 0).addBox(4.5f, -2.8f, -2.4f, 2, 2, 4),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        leftSolidData.addOrReplaceChild("c13", CubeListBuilder.create().texOffs(41, 10).addBox(0f, -0.8f, -2f, 6, 1, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        leftSolidData.addOrReplaceChild("c14", CubeListBuilder.create().texOffs(18, 22).addBox(5.4f, -0.9f, -2.5f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        leftSolidData.addOrReplaceChild("c15", CubeListBuilder.create().texOffs(23, 22).addBox(5.4f, -0.9f, 1.1f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        leftGlowData.addOrReplaceChild("c16", CubeListBuilder.create().texOffs(28, 22).addBox(2.6f, -2.9f, -3.5f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        leftSolidData.addOrReplaceChild("c17", CubeListBuilder.create().texOffs(33, 22).addBox(1.8f, -3.9f, -3.4f, 2, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        leftGlowData.addOrReplaceChild("c18", CubeListBuilder.create().texOffs(40, 22).addBox(2.6f, -2.9f, 2.1f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        leftSolidData.addOrReplaceChild("c19", CubeListBuilder.create().texOffs(45, 22).addBox(1.8f, -3.9f, 2f, 2, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        leftSolidData.addOrReplaceChild("c20", CubeListBuilder.create().texOffs(13, 10).addBox(-1f, -2.5f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(1.4f, -3.6f, 0.6f, 0f, 0f, 0.35f));
        leftSolidData.addOrReplaceChild("c21", CubeListBuilder.create().texOffs(60, 10).addBox(-0.5f, -2.5f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(2.2f, -5.6f, 0.6f, 0f, 0f, 0.9f));
        rightSolidData.addOrReplaceChild("c22", CubeListBuilder.create().texOffs(23, 0).addBox(-4.5f, -3.8f, -3.2f, 5, 3, 6),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        rightSolidData.addOrReplaceChild("c23", CubeListBuilder.create().texOffs(0, 10).addBox(-6.5f, -2.8f, -2.4f, 2, 2, 4),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        rightSolidData.addOrReplaceChild("c24", CubeListBuilder.create().texOffs(0, 17).addBox(-6f, -0.8f, -2f, 6, 1, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        rightSolidData.addOrReplaceChild("c25", CubeListBuilder.create().texOffs(52, 22).addBox(-6.4f, -0.9f, -2.5f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        rightSolidData.addOrReplaceChild("c26", CubeListBuilder.create().texOffs(57, 22).addBox(-6.4f, -0.9f, 1.1f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        rightGlowData.addOrReplaceChild("c27", CubeListBuilder.create().texOffs(0, 25).addBox(-3.6f, -2.9f, -3.5f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        rightSolidData.addOrReplaceChild("c28", CubeListBuilder.create().texOffs(5, 25).addBox(-3.8f, -3.9f, -3.4f, 2, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        rightGlowData.addOrReplaceChild("c29", CubeListBuilder.create().texOffs(12, 25).addBox(-3.6f, -2.9f, 2.1f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        rightSolidData.addOrReplaceChild("c30", CubeListBuilder.create().texOffs(17, 25).addBox(-3.8f, -3.9f, 2f, 2, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        rightSolidData.addOrReplaceChild("c31", CubeListBuilder.create().texOffs(22, 10).addBox(-1f, -2.5f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(-1.4f, -3.6f, 0.6f, 0f, 0f, -0.35f));
        rightSolidData.addOrReplaceChild("c32", CubeListBuilder.create().texOffs(19, 17).addBox(-0.5f, -2.5f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-2.2f, -5.6f, 0.6f, 0f, 0f, -0.9f));
        ModelPart model = LayerDefinition.create(data, 64, 64).bakeRoot();
        chestSolid = model.getChild("chestSolid");
        chestGlow = model.getChild("chestGlow");
        leftSolid = model.getChild("leftSolid");
        leftGlow = model.getChild("leftGlow");
        rightSolid = model.getChild("rightSolid");
        rightGlow = model.getChild("rightGlow");
    }

    @Override
    public void render(PoseStack matrices, MultiBufferSource consumers, int light,
                       AbstractClientPlayer player, float limbAngle, float limbDistance, float tickDelta,
                       float time, float headYaw, float headPitch) {
        if (player.isInvisible() || !player.getItemBySlot(EquipmentSlot.CHEST).is(EchoesMod.CUIRASS)) return;
        var consumer = consumers.getBuffer(RenderType.entityCutoutNoCull(TEXTURE));
        draw(matrices, consumer, getParentModel().body, chestSolid, chestGlow, light);
        draw(matrices, consumer, getParentModel().leftArm, leftSolid, leftGlow, light);
        draw(matrices, consumer, getParentModel().rightArm, rightSolid, rightGlow, light);
    }

    private static void draw(PoseStack matrices, com.mojang.blaze3d.vertex.VertexConsumer consumer,
                             ModelPart bone, ModelPart solid, ModelPart glow, int light) {
        matrices.pushPose();
        bone.translateAndRotate(matrices);
        solid.render(matrices, consumer, light, OverlayTexture.NO_OVERLAY);
        glow.render(matrices, consumer, FULL_BRIGHT, OverlayTexture.NO_OVERLAY);
        matrices.popPose();
    }
}
