// Сгенерировано tools/gen_cuirass.py
package dev.echoes.client;

import dev.echoes.EchoesMod;
import net.minecraft.client.model.*;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.util.Identifier;

/** Объёмные пластины, ядро и кристаллы поверх обычной брони. */
public class CuirassCrystalsFeature extends FeatureRenderer<AbstractClientPlayerEntity, PlayerEntityModel<AbstractClientPlayerEntity>> {
    private static final Identifier TEXTURE = EchoesMod.id("textures/entity/cuirass_crystals.png");
    private static final int FULL_BRIGHT = 0xF000F0;
    private final ModelPart chestSolid;
    private final ModelPart chestGlow;
    private final ModelPart leftSolid;
    private final ModelPart leftGlow;
    private final ModelPart rightSolid;
    private final ModelPart rightGlow;

    public CuirassCrystalsFeature(FeatureRendererContext<AbstractClientPlayerEntity, PlayerEntityModel<AbstractClientPlayerEntity>> context) {
        super(context);
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        ModelPartData chestSolidData = root.addChild("chestSolid", ModelPartBuilder.create(), ModelTransform.NONE);
        ModelPartData chestGlowData = root.addChild("chestGlow", ModelPartBuilder.create(), ModelTransform.NONE);
        ModelPartData leftSolidData = root.addChild("leftSolid", ModelPartBuilder.create(), ModelTransform.NONE);
        ModelPartData leftGlowData = root.addChild("leftGlow", ModelPartBuilder.create(), ModelTransform.NONE);
        ModelPartData rightSolidData = root.addChild("rightSolid", ModelPartBuilder.create(), ModelTransform.NONE);
        ModelPartData rightGlowData = root.addChild("rightGlow", ModelPartBuilder.create(), ModelTransform.NONE);
        chestSolidData.addChild("c0", ModelPartBuilder.create().uv(161, 11).cuboid(0.4f, 0.2f, -3.7f, 4, 5, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c1", ModelPartBuilder.create().uv(27, 21).cuboid(0.4f, 5.2f, -3.5f, 3, 4, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c2", ModelPartBuilder.create().uv(181, 21).cuboid(0.4f, -0.6f, -4f, 5, 1, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c3", ModelPartBuilder.create().uv(194, 21).cuboid(1.4f, 2f, -4.3f, 3, 1, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c4", ModelPartBuilder.create().uv(203, 21).cuboid(3.4f, 1f, -4.1f, 1, 1, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c5", ModelPartBuilder.create().uv(208, 21).cuboid(1.4f, 4.4f, -4.3f, 3, 1, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c6", ModelPartBuilder.create().uv(217, 21).cuboid(3.4f, 3.4f, -4.1f, 1, 1, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c7", ModelPartBuilder.create().uv(222, 21).cuboid(1.4f, 6.8f, -4.3f, 2, 1, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c8", ModelPartBuilder.create().uv(229, 21).cuboid(2.4f, 5.8f, -4.1f, 1, 1, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c9", ModelPartBuilder.create().uv(139, 21).cuboid(3.6f, 9.2f, -4f, 1, 2, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c10", ModelPartBuilder.create().uv(126, 11).cuboid(4.2f, 0f, -2f, 1, 2, 5),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c11", ModelPartBuilder.create().uv(172, 11).cuboid(-4.4f, 0.2f, -3.7f, 4, 5, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c12", ModelPartBuilder.create().uv(36, 21).cuboid(-3.4f, 5.2f, -3.5f, 3, 4, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c13", ModelPartBuilder.create().uv(234, 21).cuboid(-5.4f, -0.6f, -4f, 5, 1, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c14", ModelPartBuilder.create().uv(247, 21).cuboid(-4.4f, 2f, -4.3f, 3, 1, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c15", ModelPartBuilder.create().uv(0, 28).cuboid(-4.4f, 1f, -4.1f, 1, 1, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c16", ModelPartBuilder.create().uv(5, 28).cuboid(-4.4f, 4.4f, -4.3f, 3, 1, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c17", ModelPartBuilder.create().uv(14, 28).cuboid(-4.4f, 3.4f, -4.1f, 1, 1, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c18", ModelPartBuilder.create().uv(19, 28).cuboid(-3.4f, 6.8f, -4.3f, 2, 1, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c19", ModelPartBuilder.create().uv(26, 28).cuboid(-3.4f, 5.8f, -4.1f, 1, 1, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c20", ModelPartBuilder.create().uv(144, 21).cuboid(-4.6f, 9.2f, -4f, 1, 2, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c21", ModelPartBuilder.create().uv(139, 11).cuboid(-5.2f, 0f, -2f, 1, 2, 5),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestGlowData.addChild("c22", ModelPartBuilder.create().uv(45, 21).cuboid(-1.5f, 2.6f, -4.5f, 3, 4, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c23", ModelPartBuilder.create().uv(31, 28).cuboid(-0.5f, 1.6f, -4.6f, 1, 1, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c24", ModelPartBuilder.create().uv(149, 21).cuboid(-0.5f, 6.6f, -4.6f, 1, 2, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c25", ModelPartBuilder.create().uv(76, 0).cuboid(-4.5f, 10f, -3.6f, 9, 2, 7),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestGlowData.addChild("c26", ModelPartBuilder.create().uv(154, 21).cuboid(-1f, 9.8f, -4.2f, 2, 2, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c27", ModelPartBuilder.create().uv(23, 11).cuboid(-2f, 12f, -3.5f, 4, 7, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c28", ModelPartBuilder.create().uv(0, 0).cuboid(-2f, 0f, 0f, 4, 9, 1),
                ModelTransform.of(2.2f, 12f, 3.3f, 0.18f, 0f, -0.08f));
        chestSolidData.addChild("c29", ModelPartBuilder.create().uv(11, 0).cuboid(-2f, 0f, 0f, 4, 9, 1),
                ModelTransform.of(-2.2f, 12f, 3.3f, 0.18f, 0f, 0.08f));
        chestGlowData.addChild("c30", ModelPartBuilder.create().uv(152, 11).cuboid(-1f, -5f, -1f, 2, 5, 2),
                ModelTransform.of(0f, 1.5f, 3.2f, -0.95f, 0f, 0f));
        chestGlowData.addChild("c31", ModelPartBuilder.create().uv(161, 21).cuboid(-0.5f, -7f, -0.5f, 1, 2, 1),
                ModelTransform.of(0f, 1.5f, 3.2f, -0.95f, 0f, 0f));
        chestGlowData.addChild("c32", ModelPartBuilder.create().uv(183, 11).cuboid(-1f, -4f, -1f, 2, 4, 2),
                ModelTransform.of(0f, 4.5f, 3.2f, -0.95f, 0f, 0f));
        chestGlowData.addChild("c33", ModelPartBuilder.create().uv(166, 21).cuboid(-0.5f, -6f, -0.5f, 1, 2, 1),
                ModelTransform.of(0f, 4.5f, 3.2f, -0.95f, 0f, 0f));
        chestGlowData.addChild("c34", ModelPartBuilder.create().uv(90, 21).cuboid(-0.5f, -3f, -0.5f, 1, 3, 1),
                ModelTransform.of(0f, 7.5f, 3.2f, -0.95f, 0f, 0f));
        chestSolidData.addChild("c35", ModelPartBuilder.create().uv(109, 0).cuboid(-3f, 0.5f, 2.8f, 6, 8, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        leftSolidData.addChild("c36", ModelPartBuilder.create().uv(22, 0).cuboid(-0.6f, -4.4f, -3.5f, 6, 3, 7),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        leftSolidData.addChild("c37", ModelPartBuilder.create().uv(192, 11).cuboid(0.4f, -5.4f, -2.5f, 4, 1, 5),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        leftSolidData.addChild("c38", ModelPartBuilder.create().uv(124, 0).cuboid(-0.8f, -1.6f, -3.8f, 7, 1, 8),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        leftSolidData.addChild("c39", ModelPartBuilder.create().uv(155, 0).cuboid(1.6f, -0.8f, -3.2f, 3, 3, 6),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        leftSolidData.addChild("c40", ModelPartBuilder.create().uv(34, 11).cuboid(1.8f, 2f, -3.5f, 3, 1, 7),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        leftGlowData.addChild("c41", ModelPartBuilder.create().uv(95, 21).cuboid(5f, -3.8f, -1f, 1, 2, 2),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        leftSolidData.addChild("c42", ModelPartBuilder.create().uv(211, 11).cuboid(-1f, -3.5f, -1f, 2, 4, 2),
                ModelTransform.of(4.2f, -3.4f, -2.2f, 0f, 0f, 1.05f));
        leftSolidData.addChild("c43", ModelPartBuilder.create().uv(220, 11).cuboid(-0.75f, -3.5f, -0.75f, 2, 4, 2),
                ModelTransform.of(6.80227f, -4.89271f, -2.2f, 0f, 0f, 0.55f));
        leftSolidData.addChild("c44", ModelPartBuilder.create().uv(102, 21).cuboid(-0.5f, -3f, -0.5f, 1, 3, 1),
                ModelTransform.of(8.37033f, -7.45029f, -2.2f, 0f, 0f, 0.05f));
        leftSolidData.addChild("c45", ModelPartBuilder.create().uv(54, 21).cuboid(-1f, -2.8f, -1f, 2, 3, 2),
                ModelTransform.of(4.2f, -3.4f, 2.2f, 0f, 0f, 1.05f));
        leftSolidData.addChild("c46", ModelPartBuilder.create().uv(63, 21).cuboid(-0.75f, -2.8f, -0.75f, 2, 3, 2),
                ModelTransform.of(6.19507f, -4.54441f, 2.2f, 0f, 0f, 0.55f));
        leftSolidData.addChild("c47", ModelPartBuilder.create().uv(107, 21).cuboid(-0.5f, -2.4f, -0.5f, 1, 3, 1),
                ModelTransform.of(7.39725f, -6.50522f, 2.2f, 0f, 0f, 0.05f));
        leftGlowData.addChild("c48", ModelPartBuilder.create().uv(229, 11).cuboid(-1f, -4f, -1f, 2, 4, 2),
                ModelTransform.of(1.8f, -5f, 0f, 0f, 0f, 0.35f));
        leftGlowData.addChild("c49", ModelPartBuilder.create().uv(171, 21).cuboid(-0.5f, -6f, -0.5f, 1, 2, 1),
                ModelTransform.of(1.8f, -5f, 0f, 0f, 0f, 0.35f));
        leftGlowData.addChild("c50", ModelPartBuilder.create().uv(112, 21).cuboid(-0.5f, -3f, -0.5f, 1, 3, 1),
                ModelTransform.of(0.4f, -4.6f, 1.2f, -0.3f, 0f, 0.05f));
        leftSolidData.addChild("c51", ModelPartBuilder.create().uv(174, 0).cuboid(-1.2f, 6.2f, -3.2f, 5, 3, 6),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        leftSolidData.addChild("c52", ModelPartBuilder.create().uv(55, 11).cuboid(-1.3f, 6f, -3.35f, 5, 1, 7),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        rightSolidData.addChild("c53", ModelPartBuilder.create().uv(49, 0).cuboid(-5.4f, -4.4f, -3.5f, 6, 3, 7),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        rightSolidData.addChild("c54", ModelPartBuilder.create().uv(238, 11).cuboid(-4.4f, -5.4f, -2.5f, 4, 1, 5),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        rightSolidData.addChild("c55", ModelPartBuilder.create().uv(197, 0).cuboid(-6.2f, -1.6f, -3.8f, 7, 1, 8),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        rightSolidData.addChild("c56", ModelPartBuilder.create().uv(228, 0).cuboid(-4.6f, -0.8f, -3.2f, 3, 3, 6),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        rightSolidData.addChild("c57", ModelPartBuilder.create().uv(80, 11).cuboid(-4.8f, 2f, -3.5f, 3, 1, 7),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        rightGlowData.addChild("c58", ModelPartBuilder.create().uv(117, 21).cuboid(-6f, -3.8f, -1f, 1, 2, 2),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        rightSolidData.addChild("c59", ModelPartBuilder.create().uv(0, 21).cuboid(-1f, -3.5f, -1f, 2, 4, 2),
                ModelTransform.of(-4.2f, -3.4f, -2.2f, 0f, 0f, -1.05f));
        rightSolidData.addChild("c60", ModelPartBuilder.create().uv(9, 21).cuboid(-0.75f, -3.5f, -0.75f, 2, 4, 2),
                ModelTransform.of(-6.80227f, -4.89271f, -2.2f, 0f, 0f, -0.55f));
        rightSolidData.addChild("c61", ModelPartBuilder.create().uv(124, 21).cuboid(-0.5f, -3f, -0.5f, 1, 3, 1),
                ModelTransform.of(-8.37033f, -7.45029f, -2.2f, 0f, 0f, -0.05f));
        rightSolidData.addChild("c62", ModelPartBuilder.create().uv(72, 21).cuboid(-1f, -2.8f, -1f, 2, 3, 2),
                ModelTransform.of(-4.2f, -3.4f, 2.2f, 0f, 0f, -1.05f));
        rightSolidData.addChild("c63", ModelPartBuilder.create().uv(81, 21).cuboid(-0.75f, -2.8f, -0.75f, 2, 3, 2),
                ModelTransform.of(-6.19507f, -4.54441f, 2.2f, 0f, 0f, -0.55f));
        rightSolidData.addChild("c64", ModelPartBuilder.create().uv(129, 21).cuboid(-0.5f, -2.4f, -0.5f, 1, 3, 1),
                ModelTransform.of(-7.39725f, -6.50522f, 2.2f, 0f, 0f, -0.05f));
        rightGlowData.addChild("c65", ModelPartBuilder.create().uv(18, 21).cuboid(-1f, -4f, -1f, 2, 4, 2),
                ModelTransform.of(-1.8f, -5f, 0f, 0f, 0f, -0.35f));
        rightGlowData.addChild("c66", ModelPartBuilder.create().uv(176, 21).cuboid(-0.5f, -6f, -0.5f, 1, 2, 1),
                ModelTransform.of(-1.8f, -5f, 0f, 0f, 0f, -0.35f));
        rightGlowData.addChild("c67", ModelPartBuilder.create().uv(134, 21).cuboid(-0.5f, -3f, -0.5f, 1, 3, 1),
                ModelTransform.of(-0.4f, -4.6f, 1.2f, -0.3f, 0f, -0.05f));
        rightSolidData.addChild("c68", ModelPartBuilder.create().uv(0, 11).cuboid(-3.8f, 6.2f, -3.2f, 5, 3, 6),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        rightSolidData.addChild("c69", ModelPartBuilder.create().uv(101, 11).cuboid(-3.7f, 6f, -3.35f, 5, 1, 7),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        ModelPart model = TexturedModelData.of(data, 256, 256).createModel();
        chestSolid = model.getChild("chestSolid");
        chestGlow = model.getChild("chestGlow");
        leftSolid = model.getChild("leftSolid");
        leftGlow = model.getChild("leftGlow");
        rightSolid = model.getChild("rightSolid");
        rightGlow = model.getChild("rightGlow");
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumerProvider consumers, int light,
                       AbstractClientPlayerEntity player, float limbAngle, float limbDistance, float tickDelta,
                       float time, float headYaw, float headPitch) {
        if (player.isInvisible() || !player.getEquippedStack(EquipmentSlot.CHEST).isOf(EchoesMod.CUIRASS)) return;
        var consumer = consumers.getBuffer(RenderLayer.getEntityCutoutNoCull(TEXTURE));
        draw(matrices, consumer, getContextModel().body, chestSolid, chestGlow, light);
        draw(matrices, consumer, getContextModel().leftArm, leftSolid, leftGlow, light);
        draw(matrices, consumer, getContextModel().rightArm, rightSolid, rightGlow, light);
    }

    private static void draw(MatrixStack matrices, net.minecraft.client.render.VertexConsumer consumer,
                             ModelPart bone, ModelPart solid, ModelPart glow, int light) {
        matrices.push();
        bone.rotate(matrices);
        solid.render(matrices, consumer, light, OverlayTexture.DEFAULT_UV);
        glow.render(matrices, consumer, FULL_BRIGHT, OverlayTexture.DEFAULT_UV);
        matrices.pop();
    }
}
