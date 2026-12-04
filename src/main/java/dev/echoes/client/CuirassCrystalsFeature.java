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
        chestSolidData.addOrReplaceChild("c0", CubeListBuilder.create().texOffs(161, 11).addBox(0.4f, 0.2f, -3.7f, 4, 5, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addOrReplaceChild("c1", CubeListBuilder.create().texOffs(27, 21).addBox(0.4f, 5.2f, -3.5f, 3, 4, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addOrReplaceChild("c2", CubeListBuilder.create().texOffs(181, 21).addBox(0.4f, -0.6f, -4f, 5, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addOrReplaceChild("c3", CubeListBuilder.create().texOffs(194, 21).addBox(1.4f, 2f, -4.3f, 3, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addOrReplaceChild("c4", CubeListBuilder.create().texOffs(203, 21).addBox(3.4f, 1f, -4.1f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addOrReplaceChild("c5", CubeListBuilder.create().texOffs(208, 21).addBox(1.4f, 4.4f, -4.3f, 3, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addOrReplaceChild("c6", CubeListBuilder.create().texOffs(217, 21).addBox(3.4f, 3.4f, -4.1f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addOrReplaceChild("c7", CubeListBuilder.create().texOffs(222, 21).addBox(1.4f, 6.8f, -4.3f, 2, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addOrReplaceChild("c8", CubeListBuilder.create().texOffs(229, 21).addBox(2.4f, 5.8f, -4.1f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addOrReplaceChild("c9", CubeListBuilder.create().texOffs(139, 21).addBox(3.6f, 9.2f, -4f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addOrReplaceChild("c10", CubeListBuilder.create().texOffs(126, 11).addBox(4.2f, 0f, -2f, 1, 2, 5),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addOrReplaceChild("c11", CubeListBuilder.create().texOffs(172, 11).addBox(-4.4f, 0.2f, -3.7f, 4, 5, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addOrReplaceChild("c12", CubeListBuilder.create().texOffs(36, 21).addBox(-3.4f, 5.2f, -3.5f, 3, 4, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addOrReplaceChild("c13", CubeListBuilder.create().texOffs(234, 21).addBox(-5.4f, -0.6f, -4f, 5, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addOrReplaceChild("c14", CubeListBuilder.create().texOffs(247, 21).addBox(-4.4f, 2f, -4.3f, 3, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addOrReplaceChild("c15", CubeListBuilder.create().texOffs(0, 28).addBox(-4.4f, 1f, -4.1f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addOrReplaceChild("c16", CubeListBuilder.create().texOffs(5, 28).addBox(-4.4f, 4.4f, -4.3f, 3, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addOrReplaceChild("c17", CubeListBuilder.create().texOffs(14, 28).addBox(-4.4f, 3.4f, -4.1f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addOrReplaceChild("c18", CubeListBuilder.create().texOffs(19, 28).addBox(-3.4f, 6.8f, -4.3f, 2, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addOrReplaceChild("c19", CubeListBuilder.create().texOffs(26, 28).addBox(-3.4f, 5.8f, -4.1f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addOrReplaceChild("c20", CubeListBuilder.create().texOffs(144, 21).addBox(-4.6f, 9.2f, -4f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addOrReplaceChild("c21", CubeListBuilder.create().texOffs(139, 11).addBox(-5.2f, 0f, -2f, 1, 2, 5),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        chestGlowData.addOrReplaceChild("c22", CubeListBuilder.create().texOffs(45, 21).addBox(-1.5f, 2.6f, -4.5f, 3, 4, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addOrReplaceChild("c23", CubeListBuilder.create().texOffs(31, 28).addBox(-0.5f, 1.6f, -4.6f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addOrReplaceChild("c24", CubeListBuilder.create().texOffs(149, 21).addBox(-0.5f, 6.6f, -4.6f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addOrReplaceChild("c25", CubeListBuilder.create().texOffs(76, 0).addBox(-4.5f, 10f, -3.6f, 9, 2, 7),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        chestGlowData.addOrReplaceChild("c26", CubeListBuilder.create().texOffs(154, 21).addBox(-1f, 9.8f, -4.2f, 2, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addOrReplaceChild("c27", CubeListBuilder.create().texOffs(23, 11).addBox(-2f, 12f, -3.5f, 4, 7, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addOrReplaceChild("c28", CubeListBuilder.create().texOffs(0, 0).addBox(-2f, 0f, 0f, 4, 9, 1),
                PartPose.offsetAndRotation(2.2f, 12f, 3.3f, 0.18f, 0f, -0.08f));
        chestSolidData.addOrReplaceChild("c29", CubeListBuilder.create().texOffs(11, 0).addBox(-2f, 0f, 0f, 4, 9, 1),
                PartPose.offsetAndRotation(-2.2f, 12f, 3.3f, 0.18f, 0f, 0.08f));
        chestGlowData.addOrReplaceChild("c30", CubeListBuilder.create().texOffs(152, 11).addBox(-1f, -5f, -1f, 2, 5, 2),
                PartPose.offsetAndRotation(0f, 1.5f, 3.2f, -0.95f, 0f, 0f));
        chestGlowData.addOrReplaceChild("c31", CubeListBuilder.create().texOffs(161, 21).addBox(-0.5f, -7f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 1.5f, 3.2f, -0.95f, 0f, 0f));
        chestGlowData.addOrReplaceChild("c32", CubeListBuilder.create().texOffs(183, 11).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(0f, 4.5f, 3.2f, -0.95f, 0f, 0f));
        chestGlowData.addOrReplaceChild("c33", CubeListBuilder.create().texOffs(166, 21).addBox(-0.5f, -6f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 4.5f, 3.2f, -0.95f, 0f, 0f));
        chestGlowData.addOrReplaceChild("c34", CubeListBuilder.create().texOffs(90, 21).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, 7.5f, 3.2f, -0.95f, 0f, 0f));
        chestSolidData.addOrReplaceChild("c35", CubeListBuilder.create().texOffs(109, 0).addBox(-3f, 0.5f, 2.8f, 6, 8, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        leftSolidData.addOrReplaceChild("c36", CubeListBuilder.create().texOffs(22, 0).addBox(-0.6f, -4.4f, -3.5f, 6, 3, 7),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        leftSolidData.addOrReplaceChild("c37", CubeListBuilder.create().texOffs(192, 11).addBox(0.4f, -5.4f, -2.5f, 4, 1, 5),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        leftSolidData.addOrReplaceChild("c38", CubeListBuilder.create().texOffs(124, 0).addBox(-0.8f, -1.6f, -3.8f, 7, 1, 8),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        leftSolidData.addOrReplaceChild("c39", CubeListBuilder.create().texOffs(155, 0).addBox(1.6f, -0.8f, -3.2f, 3, 3, 6),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        leftSolidData.addOrReplaceChild("c40", CubeListBuilder.create().texOffs(34, 11).addBox(1.8f, 2f, -3.5f, 3, 1, 7),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        leftGlowData.addOrReplaceChild("c41", CubeListBuilder.create().texOffs(95, 21).addBox(5f, -3.8f, -1f, 1, 2, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        leftSolidData.addOrReplaceChild("c42", CubeListBuilder.create().texOffs(211, 11).addBox(-1f, -3.5f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(4.2f, -3.4f, -2.2f, 0f, 0f, 1.05f));
        leftSolidData.addOrReplaceChild("c43", CubeListBuilder.create().texOffs(220, 11).addBox(-0.75f, -3.5f, -0.75f, 2, 4, 2),
                PartPose.offsetAndRotation(6.80227f, -4.89271f, -2.2f, 0f, 0f, 0.55f));
        leftSolidData.addOrReplaceChild("c44", CubeListBuilder.create().texOffs(102, 21).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(8.37033f, -7.45029f, -2.2f, 0f, 0f, 0.05f));
        leftSolidData.addOrReplaceChild("c45", CubeListBuilder.create().texOffs(54, 21).addBox(-1f, -2.8f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(4.2f, -3.4f, 2.2f, 0f, 0f, 1.05f));
        leftSolidData.addOrReplaceChild("c46", CubeListBuilder.create().texOffs(63, 21).addBox(-0.75f, -2.8f, -0.75f, 2, 3, 2),
                PartPose.offsetAndRotation(6.19507f, -4.54441f, 2.2f, 0f, 0f, 0.55f));
        leftSolidData.addOrReplaceChild("c47", CubeListBuilder.create().texOffs(107, 21).addBox(-0.5f, -2.4f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(7.39725f, -6.50522f, 2.2f, 0f, 0f, 0.05f));
        leftGlowData.addOrReplaceChild("c48", CubeListBuilder.create().texOffs(229, 11).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(1.8f, -5f, 0f, 0f, 0f, 0.35f));
        leftGlowData.addOrReplaceChild("c49", CubeListBuilder.create().texOffs(171, 21).addBox(-0.5f, -6f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(1.8f, -5f, 0f, 0f, 0f, 0.35f));
        leftGlowData.addOrReplaceChild("c50", CubeListBuilder.create().texOffs(112, 21).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0.4f, -4.6f, 1.2f, -0.3f, 0f, 0.05f));
        leftSolidData.addOrReplaceChild("c51", CubeListBuilder.create().texOffs(174, 0).addBox(-1.2f, 6.2f, -3.2f, 5, 3, 6),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        leftSolidData.addOrReplaceChild("c52", CubeListBuilder.create().texOffs(55, 11).addBox(-1.3f, 6f, -3.35f, 5, 1, 7),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        rightSolidData.addOrReplaceChild("c53", CubeListBuilder.create().texOffs(49, 0).addBox(-5.4f, -4.4f, -3.5f, 6, 3, 7),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        rightSolidData.addOrReplaceChild("c54", CubeListBuilder.create().texOffs(238, 11).addBox(-4.4f, -5.4f, -2.5f, 4, 1, 5),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        rightSolidData.addOrReplaceChild("c55", CubeListBuilder.create().texOffs(197, 0).addBox(-6.2f, -1.6f, -3.8f, 7, 1, 8),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        rightSolidData.addOrReplaceChild("c56", CubeListBuilder.create().texOffs(228, 0).addBox(-4.6f, -0.8f, -3.2f, 3, 3, 6),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        rightSolidData.addOrReplaceChild("c57", CubeListBuilder.create().texOffs(80, 11).addBox(-4.8f, 2f, -3.5f, 3, 1, 7),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        rightGlowData.addOrReplaceChild("c58", CubeListBuilder.create().texOffs(117, 21).addBox(-6f, -3.8f, -1f, 1, 2, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        rightSolidData.addOrReplaceChild("c59", CubeListBuilder.create().texOffs(0, 21).addBox(-1f, -3.5f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(-4.2f, -3.4f, -2.2f, 0f, 0f, -1.05f));
        rightSolidData.addOrReplaceChild("c60", CubeListBuilder.create().texOffs(9, 21).addBox(-0.75f, -3.5f, -0.75f, 2, 4, 2),
                PartPose.offsetAndRotation(-6.80227f, -4.89271f, -2.2f, 0f, 0f, -0.55f));
        rightSolidData.addOrReplaceChild("c61", CubeListBuilder.create().texOffs(124, 21).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-8.37033f, -7.45029f, -2.2f, 0f, 0f, -0.05f));
        rightSolidData.addOrReplaceChild("c62", CubeListBuilder.create().texOffs(72, 21).addBox(-1f, -2.8f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(-4.2f, -3.4f, 2.2f, 0f, 0f, -1.05f));
        rightSolidData.addOrReplaceChild("c63", CubeListBuilder.create().texOffs(81, 21).addBox(-0.75f, -2.8f, -0.75f, 2, 3, 2),
                PartPose.offsetAndRotation(-6.19507f, -4.54441f, 2.2f, 0f, 0f, -0.55f));
        rightSolidData.addOrReplaceChild("c64", CubeListBuilder.create().texOffs(129, 21).addBox(-0.5f, -2.4f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-7.39725f, -6.50522f, 2.2f, 0f, 0f, -0.05f));
        rightGlowData.addOrReplaceChild("c65", CubeListBuilder.create().texOffs(18, 21).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(-1.8f, -5f, 0f, 0f, 0f, -0.35f));
        rightGlowData.addOrReplaceChild("c66", CubeListBuilder.create().texOffs(176, 21).addBox(-0.5f, -6f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-1.8f, -5f, 0f, 0f, 0f, -0.35f));
        rightGlowData.addOrReplaceChild("c67", CubeListBuilder.create().texOffs(134, 21).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-0.4f, -4.6f, 1.2f, -0.3f, 0f, -0.05f));
        rightSolidData.addOrReplaceChild("c68", CubeListBuilder.create().texOffs(0, 11).addBox(-3.8f, 6.2f, -3.2f, 5, 3, 6),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        rightSolidData.addOrReplaceChild("c69", CubeListBuilder.create().texOffs(101, 11).addBox(-3.7f, 6f, -3.35f, 5, 1, 7),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        ModelPart model = LayerDefinition.create(data, 256, 256).bakeRoot();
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
