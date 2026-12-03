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
import net.minecraft.util.math.MathHelper;

public class EchoWingsFeature extends FeatureRenderer<AbstractClientPlayerEntity, PlayerEntityModel<AbstractClientPlayerEntity>> {
    private static final Identifier TEXTURE = EchoesMod.id("textures/entity/wings.png");
    private final ModelPart left;
    private final ModelPart right;

    public EchoWingsFeature(FeatureRendererContext<AbstractClientPlayerEntity, PlayerEntityModel<AbstractClientPlayerEntity>> context) {
        super(context);
        ModelData data = new ModelData();
        data.getRoot().addChild("left", ModelPartBuilder.create()
                .uv(0, 0).cuboid(0, -1, 0, 18, 2, 1)
                .uv(0, 8).cuboid(0, 1, 0.5f, 18, 16, 0), ModelTransform.pivot(1, 2, 2.5f));
        data.getRoot().addChild("right", ModelPartBuilder.create().mirrored()
                .uv(0, 0).cuboid(-18, -1, 0, 18, 2, 1)
                .uv(0, 8).cuboid(-18, 1, 0.5f, 18, 16, 0), ModelTransform.pivot(-1, 2, 2.5f));
        ModelPart root = TexturedModelData.of(data, 64, 64).createModel();
        left = root.getChild("left");
        right = root.getChild("right");
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumerProvider consumers, int light,
                       AbstractClientPlayerEntity player, float limbAngle, float limbDistance, float tickDelta,
                       float time, float headYaw, float headPitch) {
        if (player.isInvisible() || !player.getEquippedStack(EquipmentSlot.CHEST).isOf(EchoesMod.WINGS)) return;
        boolean flying = player.isFallFlying();
        float yaw = flying ? 0.2f : 1.15f;
        float roll = flying
                ? -0.1f + MathHelper.sin(time * 0.25f) * 0.12f
                : 0.35f + MathHelper.sin(time * 0.06f) * 0.05f;
        left.yaw = -yaw;
        right.yaw = yaw;
        left.roll = roll;
        right.roll = -roll;

        matrices.push();
        getContextModel().body.rotate(matrices);
        var consumer = consumers.getBuffer(RenderLayer.getEntityCutoutNoCull(TEXTURE));
        left.render(matrices, consumer, light, OverlayTexture.DEFAULT_UV);
        right.render(matrices, consumer, light, OverlayTexture.DEFAULT_UV);
        matrices.pop();
    }
}
