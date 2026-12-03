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

/** Объёмные кристаллы на плечах и ядро на груди поверх обычной брони. */
public class CuirassCrystalsFeature extends FeatureRenderer<AbstractClientPlayerEntity, PlayerEntityModel<AbstractClientPlayerEntity>> {
    private static final Identifier TEXTURE = EchoesMod.id("textures/entity/cuirass_crystals.png");
    private static final int FULL_BRIGHT = 0xF000F0;
    private final ModelPart chest;
    private final ModelPart left;
    private final ModelPart right;

    public CuirassCrystalsFeature(FeatureRendererContext<AbstractClientPlayerEntity, PlayerEntityModel<AbstractClientPlayerEntity>> context) {
        super(context);
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();

        ModelPartData chestData = root.addChild("chest", ModelPartBuilder.create()
                .uv(0, 16).cuboid(-1.5f, 3, -3.6f, 3, 3, 1), ModelTransform.NONE);
        crystal(chestData, "top", 0, 3, -3.2f, 0, 1, 3);
        crystal(chestData, "top_left", 1.5f, 3.2f, -3.1f, 0.5f, 1, 2);
        crystal(chestData, "top_right", -1.5f, 3.2f, -3.1f, -0.5f, 1, 2);
        crystal(chestData, "bottom", 0, 10, -3.2f, 0, 1, 3);

        ModelPartData leftData = root.addChild("left", ModelPartBuilder.create(), ModelTransform.NONE);
        ModelPartData rightData = root.addChild("right", ModelPartBuilder.create(), ModelTransform.NONE);
        for (int s : new int[]{1, -1}) {
            ModelPartData side = s > 0 ? leftData : rightData;
            crystal(side, "big", s * 1.5f, -2.5f, 0, s * 0.55f, 2, 7);
            crystal(side, "middle", s * 3.0f, -1.5f, -1, s * 1.0f, 2, 5);
            crystal(side, "small", s * 0.2f, -2.8f, 1, s * 0.15f, 1, 4);
        }

        ModelPart model = TexturedModelData.of(data, 32, 32).createModel();
        chest = model.getChild("chest");
        left = model.getChild("left");
        right = model.getChild("right");
    }

    private static void crystal(ModelPartData parent, String name, float x, float y, float z,
                                float roll, int width, int height) {
        float half = width / 2f;
        parent.addChild(name, ModelPartBuilder.create().uv(0, 0).cuboid(-half, -height, -half, width, height, width),
                ModelTransform.of(x, y, z, 0, 0, roll));
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumerProvider consumers, int light,
                       AbstractClientPlayerEntity player, float limbAngle, float limbDistance, float tickDelta,
                       float time, float headYaw, float headPitch) {
        if (player.isInvisible() || !player.getEquippedStack(EquipmentSlot.CHEST).isOf(EchoesMod.CUIRASS)) return;
        var consumer = consumers.getBuffer(RenderLayer.getEntityCutoutNoCull(TEXTURE));
        ModelPart[] parts = {chest, left, right};
        ModelPart[] bones = {getContextModel().body, getContextModel().leftArm, getContextModel().rightArm};
        for (int i = 0; i < parts.length; i++) {
            matrices.push();
            bones[i].rotate(matrices);
            parts[i].render(matrices, consumer, FULL_BRIGHT, OverlayTexture.DEFAULT_UV);
            matrices.pop();
        }
    }
}
