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
        chestSolidData.addChild("c0", ModelPartBuilder.create().uv(50, 31).cuboid(1f, 0f, -4f, 4, 4, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c1", ModelPartBuilder.create().uv(105, 31).cuboid(2f, 4f, -3.8f, 3, 3, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c2", ModelPartBuilder.create().uv(61, 31).cuboid(3f, 7f, -3.6f, 2, 4, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c3", ModelPartBuilder.create().uv(39, 45).cuboid(1f, -1f, -4.2f, 4, 1, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c4", ModelPartBuilder.create().uv(50, 21).cuboid(4f, -2f, -3f, 2, 2, 6),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c5", ModelPartBuilder.create().uv(0, 0).cuboid(5f, 8f, -3.4f, 1, 3, 7),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c6", ModelPartBuilder.create().uv(50, 45).cuboid(0f, 1.6f, -4.9f, 2, 1, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c7", ModelPartBuilder.create().uv(114, 31).cuboid(2f, 2.4f, -4.9f, 1, 3, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c8", ModelPartBuilder.create().uv(56, 40).cuboid(1f, 5.2f, -4.9f, 1, 2, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestGlowData.addChild("c9", ModelPartBuilder.create().uv(57, 45).cuboid(3f, 1f, -4.4f, 1, 1, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c10", ModelPartBuilder.create().uv(68, 31).cuboid(-5f, 0f, -4f, 4, 4, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c11", ModelPartBuilder.create().uv(119, 31).cuboid(-5f, 4f, -3.8f, 3, 3, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c12", ModelPartBuilder.create().uv(79, 31).cuboid(-5f, 7f, -3.6f, 2, 4, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c13", ModelPartBuilder.create().uv(62, 45).cuboid(-5f, -1f, -4.2f, 4, 1, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c14", ModelPartBuilder.create().uv(67, 21).cuboid(-6f, -2f, -3f, 2, 2, 6),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c15", ModelPartBuilder.create().uv(17, 0).cuboid(-6f, 8f, -3.4f, 1, 3, 7),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c16", ModelPartBuilder.create().uv(73, 45).cuboid(-2f, 1.6f, -4.9f, 2, 1, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c17", ModelPartBuilder.create().uv(0, 40).cuboid(-3f, 2.4f, -4.9f, 1, 3, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c18", ModelPartBuilder.create().uv(61, 40).cuboid(-2f, 5.2f, -4.9f, 1, 2, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestGlowData.addChild("c19", ModelPartBuilder.create().uv(80, 45).cuboid(-4f, 1f, -4.4f, 1, 1, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestGlowData.addChild("c20", ModelPartBuilder.create().uv(5, 40).cuboid(-2f, 2.5f, -4.6f, 4, 3, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestGlowData.addChild("c21", ModelPartBuilder.create().uv(85, 45).cuboid(-1f, 5.5f, -4.6f, 2, 1, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c22", ModelPartBuilder.create().uv(92, 45).cuboid(-1f, 6.8f, -4.9f, 2, 1, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c23", ModelPartBuilder.create().uv(66, 40).cuboid(-5f, 11f, -3.6f, 10, 2, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c24", ModelPartBuilder.create().uv(89, 40).cuboid(-5f, 11f, 2.6f, 10, 2, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c25", ModelPartBuilder.create().uv(16, 40).cuboid(-2f, 12f, -4f, 4, 3, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c26", ModelPartBuilder.create().uv(0, 11).cuboid(-3f, 1f, 3f, 6, 8, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestGlowData.addChild("c27", ModelPartBuilder.create().uv(9, 31).cuboid(-0.5f, 2f, 3.4f, 1, 6, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestGlowData.addChild("c28", ModelPartBuilder.create().uv(86, 31).cuboid(-1f, -3f, -1f, 2, 3, 2),
                ModelTransform.of(0f, 2.2f, -4.2f, 0f, 0f, 0f));
        chestGlowData.addChild("c29", ModelPartBuilder.create().uv(112, 40).cuboid(-0.5f, -5f, -0.5f, 1, 2, 1),
                ModelTransform.of(0f, 2.2f, -4.2f, 0f, 0f, 0f));
        chestGlowData.addChild("c30", ModelPartBuilder.create().uv(27, 40).cuboid(-0.5f, -3f, -0.5f, 1, 3, 1),
                ModelTransform.of(1.8f, 2.4f, -4f, 0f, 0f, 0.55f));
        chestGlowData.addChild("c31", ModelPartBuilder.create().uv(32, 40).cuboid(-0.5f, -3f, -0.5f, 1, 3, 1),
                ModelTransform.of(-1.8f, 2.4f, -4f, 0f, 0f, -0.55f));
        chestGlowData.addChild("c32", ModelPartBuilder.create().uv(37, 40).cuboid(-1f, -2f, -1f, 2, 2, 2),
                ModelTransform.of(0f, 11f, -4.2f, 0f, 0f, 3.14159f));
        chestGlowData.addChild("c33", ModelPartBuilder.create().uv(117, 40).cuboid(-0.5f, -4f, -0.5f, 1, 2, 1),
                ModelTransform.of(0f, 11f, -4.2f, 0f, 0f, 3.14159f));
        chestGlowData.addChild("c34", ModelPartBuilder.create().uv(14, 31).cuboid(-1f, -4f, -1f, 2, 4, 2),
                ModelTransform.of(2f, 3f, 4f, -0.6f, 0f, 0.4f));
        chestGlowData.addChild("c35", ModelPartBuilder.create().uv(122, 40).cuboid(-0.5f, -6f, -0.5f, 1, 2, 1),
                ModelTransform.of(2f, 3f, 4f, -0.6f, 0f, 0.4f));
        chestGlowData.addChild("c36", ModelPartBuilder.create().uv(23, 31).cuboid(-1f, -4f, -1f, 2, 4, 2),
                ModelTransform.of(-2f, 3f, 4f, -0.6f, 0f, -0.4f));
        chestGlowData.addChild("c37", ModelPartBuilder.create().uv(0, 45).cuboid(-0.5f, -6f, -0.5f, 1, 2, 1),
                ModelTransform.of(-2f, 3f, 4f, -0.6f, 0f, -0.4f));
        leftSolidData.addChild("c38", ModelPartBuilder.create().uv(15, 11).cuboid(0f, -4f, -3.5f, 5, 2, 7),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        leftSolidData.addChild("c39", ModelPartBuilder.create().uv(34, 0).cuboid(4f, -3f, -4f, 2, 2, 8),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        leftSolidData.addChild("c40", ModelPartBuilder.create().uv(55, 0).cuboid(3f, -1f, -3.5f, 3, 3, 7),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        leftSolidData.addChild("c41", ModelPartBuilder.create().uv(40, 11).cuboid(3f, 2f, -4f, 3, 1, 8),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        leftSolidData.addChild("c42", ModelPartBuilder.create().uv(84, 21).cuboid(3f, 3f, -3f, 2, 2, 6),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        leftGlowData.addChild("c43", ModelPartBuilder.create().uv(99, 45).cuboid(1f, -3f, -3.8f, 3, 1, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        leftSolidData.addChild("c44", ModelPartBuilder.create().uv(63, 11).cuboid(-1f, 7f, -3.4f, 6, 2, 7),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        leftGlowData.addChild("c45", ModelPartBuilder.create().uv(5, 45).cuboid(4.4f, 7.5f, -1f, 1, 1, 2),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        leftGlowData.addChild("c46", ModelPartBuilder.create().uv(101, 21).cuboid(-1f, -6f, -1f, 2, 6, 2),
                ModelTransform.of(2.2f, -3.5f, 0f, 0f, 0f, 0.5f));
        leftGlowData.addChild("c47", ModelPartBuilder.create().uv(12, 45).cuboid(-0.5f, -8f, -0.5f, 1, 2, 1),
                ModelTransform.of(2.2f, -3.5f, 0f, 0f, 0f, 0.5f));
        leftGlowData.addChild("c48", ModelPartBuilder.create().uv(32, 31).cuboid(-1f, -4f, -1f, 2, 4, 2),
                ModelTransform.of(4.2f, -3f, -1.5f, 0f, 0f, 0.95f));
        leftGlowData.addChild("c49", ModelPartBuilder.create().uv(17, 45).cuboid(-0.5f, -6f, -0.5f, 1, 2, 1),
                ModelTransform.of(4.2f, -3f, -1.5f, 0f, 0f, 0.95f));
        leftGlowData.addChild("c50", ModelPartBuilder.create().uv(95, 31).cuboid(-0.5f, -4f, -0.5f, 1, 4, 1),
                ModelTransform.of(1f, -3.5f, 1.8f, -0.3f, 0f, 0.2f));
        leftGlowData.addChild("c51", ModelPartBuilder.create().uv(46, 40).cuboid(-0.5f, -3f, -0.5f, 1, 3, 1),
                ModelTransform.of(5f, -2.5f, 1.5f, 0f, 0f, 1.25f));
        rightSolidData.addChild("c52", ModelPartBuilder.create().uv(90, 11).cuboid(-5f, -4f, -3.5f, 5, 2, 7),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        rightSolidData.addChild("c53", ModelPartBuilder.create().uv(76, 0).cuboid(-6f, -3f, -4f, 2, 2, 8),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        rightSolidData.addChild("c54", ModelPartBuilder.create().uv(97, 0).cuboid(-6f, -1f, -3.5f, 3, 3, 7),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        rightSolidData.addChild("c55", ModelPartBuilder.create().uv(0, 21).cuboid(-6f, 2f, -4f, 3, 1, 8),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        rightSolidData.addChild("c56", ModelPartBuilder.create().uv(110, 21).cuboid(-5f, 3f, -3f, 2, 2, 6),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        rightGlowData.addChild("c57", ModelPartBuilder.create().uv(108, 45).cuboid(-4f, -3f, -3.8f, 3, 1, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        rightSolidData.addChild("c58", ModelPartBuilder.create().uv(23, 21).cuboid(-5f, 7f, -3.4f, 6, 2, 7),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        rightGlowData.addChild("c59", ModelPartBuilder.create().uv(22, 45).cuboid(-5.4f, 7.5f, -1f, 1, 1, 2),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        rightGlowData.addChild("c60", ModelPartBuilder.create().uv(0, 31).cuboid(-1f, -6f, -1f, 2, 6, 2),
                ModelTransform.of(-2.2f, -3.5f, 0f, 0f, 0f, -0.5f));
        rightGlowData.addChild("c61", ModelPartBuilder.create().uv(29, 45).cuboid(-0.5f, -8f, -0.5f, 1, 2, 1),
                ModelTransform.of(-2.2f, -3.5f, 0f, 0f, 0f, -0.5f));
        rightGlowData.addChild("c62", ModelPartBuilder.create().uv(41, 31).cuboid(-1f, -4f, -1f, 2, 4, 2),
                ModelTransform.of(-4.2f, -3f, -1.5f, 0f, 0f, -0.95f));
        rightGlowData.addChild("c63", ModelPartBuilder.create().uv(34, 45).cuboid(-0.5f, -6f, -0.5f, 1, 2, 1),
                ModelTransform.of(-4.2f, -3f, -1.5f, 0f, 0f, -0.95f));
        rightGlowData.addChild("c64", ModelPartBuilder.create().uv(100, 31).cuboid(-0.5f, -4f, -0.5f, 1, 4, 1),
                ModelTransform.of(-1f, -3.5f, 1.8f, -0.3f, 0f, -0.2f));
        rightGlowData.addChild("c65", ModelPartBuilder.create().uv(51, 40).cuboid(-0.5f, -3f, -0.5f, 1, 3, 1),
                ModelTransform.of(-5f, -2.5f, 1.5f, 0f, 0f, -1.25f));
        ModelPart model = TexturedModelData.of(data, 128, 128).createModel();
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
