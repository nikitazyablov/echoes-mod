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
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;

public class EchoWingsFeature extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
    private static final ResourceLocation TEXTURE = EchoesMod.id("textures/entity/wings.png");
    private final ModelPart left;
    private final ModelPart right;

    public EchoWingsFeature(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> context) {
        super(context);
        MeshDefinition data = new MeshDefinition();
        data.getRoot().addOrReplaceChild("left", CubeListBuilder.create()
                .texOffs(0, 0).addBox(0, -1, 0, 18, 2, 1)
                .texOffs(0, 8).addBox(0, 1, 0.5f, 18, 16, 0), PartPose.offset(1, 2, 2.5f));
        data.getRoot().addOrReplaceChild("right", CubeListBuilder.create().mirror()
                .texOffs(0, 0).addBox(-18, -1, 0, 18, 2, 1)
                .texOffs(0, 8).addBox(-18, 1, 0.5f, 18, 16, 0), PartPose.offset(-1, 2, 2.5f));
        ModelPart root = LayerDefinition.create(data, 64, 64).bakeRoot();
        left = root.getChild("left");
        right = root.getChild("right");
    }

    @Override
    public void render(PoseStack matrices, MultiBufferSource consumers, int light,
                       AbstractClientPlayer player, float limbAngle, float limbDistance, float tickDelta,
                       float time, float headYaw, float headPitch) {
        if (player.isInvisible() || !player.getItemBySlot(EquipmentSlot.CHEST).is(EchoesMod.WINGS)) return;
        boolean flying = player.isFallFlying();
        float yaw = flying ? 0.2f : 1.15f;
        float roll = flying
                ? -0.1f + Mth.sin(time * 0.25f) * 0.12f
                : 0.35f + Mth.sin(time * 0.06f) * 0.05f;
        left.yRot = -yaw;
        right.yRot = yaw;
        left.zRot = roll;
        right.zRot = -roll;

        matrices.pushPose();
        getParentModel().body.translateAndRotate(matrices);
        var consumer = consumers.getBuffer(RenderType.entityCutoutNoCull(TEXTURE));
        left.render(matrices, consumer, light, OverlayTexture.NO_OVERLAY);
        right.render(matrices, consumer, light, OverlayTexture.NO_OVERLAY);
        matrices.popPose();
    }
}
