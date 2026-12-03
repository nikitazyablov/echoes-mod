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
        chestSolidData.addChild("c0", ModelPartBuilder.create().uv(80, 0).cuboid(0.5f, 0.5f, -3.4f, 4, 4, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c1", ModelPartBuilder.create().uv(27, 10).cuboid(0.5f, 0f, -3.5f, 4, 1, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c2", ModelPartBuilder.create().uv(120, 0).cuboid(1f, 2.5f, -3.7f, 1, 3, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c3", ModelPartBuilder.create().uv(91, 0).cuboid(-4.5f, 0.5f, -3.4f, 4, 4, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c4", ModelPartBuilder.create().uv(38, 10).cuboid(-4.5f, 0f, -3.5f, 4, 1, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c5", ModelPartBuilder.create().uv(0, 10).cuboid(-2f, 2.5f, -3.7f, 1, 3, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestGlowData.addChild("c6", ModelPartBuilder.create().uv(5, 10).cuboid(-1f, 2.5f, -3.6f, 2, 3, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestSolidData.addChild("c7", ModelPartBuilder.create().uv(49, 10).cuboid(-1f, 5.5f, -3.7f, 2, 1, 1),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        chestGlowData.addChild("c8", ModelPartBuilder.create().uv(12, 10).cuboid(-0.5f, -2f, -0.5f, 1, 2, 1),
                ModelTransform.of(0f, 2.4f, -3.4f, 0f, 0f, 0f));
        leftSolidData.addChild("c9", ModelPartBuilder.create().uv(0, 0).cuboid(0f, -3.4f, -3.2f, 4, 2, 7),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        leftSolidData.addChild("c10", ModelPartBuilder.create().uv(23, 0).cuboid(3f, -2f, -3.3f, 1, 2, 7),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        leftGlowData.addChild("c11", ModelPartBuilder.create().uv(102, 0).cuboid(-1f, -3f, -1f, 2, 3, 2),
                ModelTransform.of(2f, -3.2f, 0f, 0f, 0f, 0.45f));
        leftGlowData.addChild("c12", ModelPartBuilder.create().uv(56, 10).cuboid(-0.5f, -4f, -0.5f, 1, 1, 1),
                ModelTransform.of(2f, -3.2f, 0f, 0f, 0f, 0.45f));
        leftGlowData.addChild("c13", ModelPartBuilder.create().uv(17, 10).cuboid(-0.5f, -2f, -0.5f, 1, 2, 1),
                ModelTransform.of(3.4f, -2.6f, 1f, 0f, 0f, 0.95f));
        rightSolidData.addChild("c14", ModelPartBuilder.create().uv(40, 0).cuboid(-4f, -3.4f, -3.2f, 4, 2, 7),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        rightSolidData.addChild("c15", ModelPartBuilder.create().uv(63, 0).cuboid(-4f, -2f, -3.3f, 1, 2, 7),
                ModelTransform.of(0f, 0f, 0f, 0f, 0f, 0f));
        rightGlowData.addChild("c16", ModelPartBuilder.create().uv(111, 0).cuboid(-1f, -3f, -1f, 2, 3, 2),
                ModelTransform.of(-2f, -3.2f, 0f, 0f, 0f, -0.45f));
        rightGlowData.addChild("c17", ModelPartBuilder.create().uv(61, 10).cuboid(-0.5f, -4f, -0.5f, 1, 1, 1),
                ModelTransform.of(-2f, -3.2f, 0f, 0f, 0f, -0.45f));
        rightGlowData.addChild("c18", ModelPartBuilder.create().uv(22, 10).cuboid(-0.5f, -2f, -0.5f, 1, 2, 1),
                ModelTransform.of(-3.4f, -2.6f, 1f, 0f, 0f, -0.95f));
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
