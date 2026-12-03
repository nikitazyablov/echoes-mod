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
        chestSolidData.addChild("c0", ModelPartBuilder.create().uv(89, 10).cuboid(0.5f, 0.3f, -3.6f, 4, 4, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c1", ModelPartBuilder.create().uv(41, 19).cuboid(1f, 4.3f, -3.45f, 3, 3, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c2", ModelPartBuilder.create().uv(50, 19).cuboid(1.5f, 7.3f, -3.3f, 2, 3, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c3", ModelPartBuilder.create().uv(10, 25).cuboid(0.5f, -0.5f, -3.8f, 4, 1, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c4", ModelPartBuilder.create().uv(100, 10).cuboid(3.8f, 0.3f, -3.8f, 1, 4, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c5", ModelPartBuilder.create().uv(105, 10).cuboid(1.2f, 2.2f, -4.2f, 1, 4, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c6", ModelPartBuilder.create().uv(21, 25).cuboid(0.2f, 6f, -4.2f, 1, 1, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c7", ModelPartBuilder.create().uv(110, 10).cuboid(-4.5f, 0.3f, -3.6f, 4, 4, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c8", ModelPartBuilder.create().uv(57, 19).cuboid(-4f, 4.3f, -3.45f, 3, 3, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c9", ModelPartBuilder.create().uv(66, 19).cuboid(-3.5f, 7.3f, -3.3f, 2, 3, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c10", ModelPartBuilder.create().uv(26, 25).cuboid(-4.5f, -0.5f, -3.8f, 4, 1, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c11", ModelPartBuilder.create().uv(121, 10).cuboid(-4.8f, 0.3f, -3.8f, 1, 4, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c12", ModelPartBuilder.create().uv(0, 19).cuboid(-2.2f, 2.2f, -4.2f, 1, 4, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c13", ModelPartBuilder.create().uv(37, 25).cuboid(-1.2f, 6f, -4.2f, 1, 1, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestGlowData.addChild("c14", ModelPartBuilder.create().uv(73, 19).cuboid(-1.5f, 2.5f, -4.1f, 3, 3, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestGlowData.addChild("c15", ModelPartBuilder.create().uv(42, 25).cuboid(-0.5f, 5.5f, -4f, 1, 1, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c16", ModelPartBuilder.create().uv(47, 25).cuboid(-1.5f, 1.6f, -4.2f, 3, 1, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c17", ModelPartBuilder.create().uv(0, 10).cuboid(-4.5f, 10.2f, -3.5f, 9, 1, 7),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestGlowData.addChild("c18", ModelPartBuilder.create().uv(82, 19).cuboid(-0.5f, -3f, -0.5f, 1, 3, 1),
                ModelTransform.of(0f, 2f, -3.9f, 0f, 0f, 0f));
        chestGlowData.addChild("c19", ModelPartBuilder.create().uv(97, 19).cuboid(-0.5f, -2f, -0.5f, 1, 2, 1),
                ModelTransform.of(1.5f, 2.2f, -3.7f, 0f, 0f, 0.55f));
        chestGlowData.addChild("c20", ModelPartBuilder.create().uv(102, 19).cuboid(-0.5f, -2f, -0.5f, 1, 2, 1),
                ModelTransform.of(-1.5f, 2.2f, -3.7f, 0f, 0f, -0.55f));
        chestGlowData.addChild("c21", ModelPartBuilder.create().uv(5, 19).cuboid(-1f, -3f, -1f, 2, 3, 2),
                ModelTransform.of(1.8f, 3f, 3f, -0.65f, 0f, 0.4f));
        chestGlowData.addChild("c22", ModelPartBuilder.create().uv(107, 19).cuboid(-0.5f, -5f, -0.5f, 1, 2, 1),
                ModelTransform.of(1.8f, 3f, 3f, -0.65f, 0f, 0.4f));
        chestGlowData.addChild("c23", ModelPartBuilder.create().uv(14, 19).cuboid(-1f, -3f, -1f, 2, 3, 2),
                ModelTransform.of(-1.8f, 3f, 3f, -0.65f, 0f, -0.4f));
        chestGlowData.addChild("c24", ModelPartBuilder.create().uv(112, 19).cuboid(-0.5f, -5f, -0.5f, 1, 2, 1),
                ModelTransform.of(-1.8f, 3f, 3f, -0.65f, 0f, -0.4f));
        leftSolidData.addChild("c25", ModelPartBuilder.create().uv(0, 0).cuboid(-0.2f, -3.6f, -3.3f, 5, 2, 7),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        leftSolidData.addChild("c26", ModelPartBuilder.create().uv(25, 0).cuboid(4f, -3.2f, -3.5f, 1, 2, 7),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        leftSolidData.addChild("c27", ModelPartBuilder.create().uv(42, 0).cuboid(2f, -1.4f, -3.2f, 2, 3, 6),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        leftSolidData.addChild("c28", ModelPartBuilder.create().uv(33, 10).cuboid(2f, 1.4f, -3.4f, 2, 1, 7),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        leftGlowData.addChild("c29", ModelPartBuilder.create().uv(71, 10).cuboid(-1f, -5f, -1f, 2, 5, 2),
                ModelTransform.of(2f, -3.4f, 0f, 0f, 0f, 0.5f));
        leftGlowData.addChild("c30", ModelPartBuilder.create().uv(117, 19).cuboid(-0.5f, -7f, -0.5f, 1, 2, 1),
                ModelTransform.of(2f, -3.4f, 0f, 0f, 0f, 0.5f));
        leftGlowData.addChild("c31", ModelPartBuilder.create().uv(23, 19).cuboid(-1f, -3f, -1f, 2, 3, 2),
                ModelTransform.of(3.9f, -3f, -1.2f, 0f, 0f, 0.95f));
        leftGlowData.addChild("c32", ModelPartBuilder.create().uv(122, 19).cuboid(-0.5f, -5f, -0.5f, 1, 2, 1),
                ModelTransform.of(3.9f, -3f, -1.2f, 0f, 0f, 0.95f));
        leftGlowData.addChild("c33", ModelPartBuilder.create().uv(87, 19).cuboid(-0.5f, -3f, -0.5f, 1, 3, 1),
                ModelTransform.of(1.2f, -3.4f, 1.8f, -0.3f, 0f, 0.2f));
        rightSolidData.addChild("c34", ModelPartBuilder.create().uv(59, 0).cuboid(-4.8f, -3.6f, -3.3f, 5, 2, 7),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        rightSolidData.addChild("c35", ModelPartBuilder.create().uv(84, 0).cuboid(-5f, -3.2f, -3.5f, 1, 2, 7),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        rightSolidData.addChild("c36", ModelPartBuilder.create().uv(101, 0).cuboid(-4f, -1.4f, -3.2f, 2, 3, 6),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        rightSolidData.addChild("c37", ModelPartBuilder.create().uv(52, 10).cuboid(-4f, 1.4f, -3.4f, 2, 1, 7),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        rightGlowData.addChild("c38", ModelPartBuilder.create().uv(80, 10).cuboid(-1f, -5f, -1f, 2, 5, 2),
                ModelTransform.of(-2f, -3.4f, 0f, 0f, 0f, -0.5f));
        rightGlowData.addChild("c39", ModelPartBuilder.create().uv(0, 25).cuboid(-0.5f, -7f, -0.5f, 1, 2, 1),
                ModelTransform.of(-2f, -3.4f, 0f, 0f, 0f, -0.5f));
        rightGlowData.addChild("c40", ModelPartBuilder.create().uv(32, 19).cuboid(-1f, -3f, -1f, 2, 3, 2),
                ModelTransform.of(-3.9f, -3f, -1.2f, 0f, 0f, -0.95f));
        rightGlowData.addChild("c41", ModelPartBuilder.create().uv(5, 25).cuboid(-0.5f, -5f, -0.5f, 1, 2, 1),
                ModelTransform.of(-3.9f, -3f, -1.2f, 0f, 0f, -0.95f));
        rightGlowData.addChild("c42", ModelPartBuilder.create().uv(92, 19).cuboid(-0.5f, -3f, -0.5f, 1, 3, 1),
                ModelTransform.of(-1.2f, -3.4f, 1.8f, -0.3f, 0f, -0.2f));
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
