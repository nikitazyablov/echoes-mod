package dev.echoes.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import dev.echoes.AshenArchitectEntity;
import dev.echoes.EchoesMod;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class ArchitectRenderer extends MobRenderer<AshenArchitectEntity, ArchitectModel> {
    private static final ResourceLocation TEXTURE = EchoesMod.id("textures/entity/architect.png");
    private static final RenderType GLOW = RenderType.eyes(EchoesMod.id("textures/entity/architect_glow.png"));

    public ArchitectRenderer(EntityRendererProvider.Context context) {
        super(context, new ArchitectModel(context.bakeLayer(ArchitectModel.LAYER)), 3.5f);
        addLayer(new EyesLayer<AshenArchitectEntity, ArchitectModel>(this) {
            @Override
            public RenderType renderType() {
                return GLOW;
            }
        });
    }

    /** Клешня на цепи: пока она летит, на руке её нет, и рисуется она здесь, там где крюк, вместе с цепью из звеньев. */
    @Override
    public void render(AshenArchitectEntity entity, float yaw, float partialTick, PoseStack pose,
                       MultiBufferSource buffer, int light) {
        super.render(entity, yaw, partialTick, pose, buffer, light);
        if (!entity.clawThrown()) return;
        Vec3 claw = entity.thrownClawPos(partialTick);
        Vec3 start = entity.chainStart();
        Vec3 dir = claw.subtract(start);
        if (dir.lengthSqr() < 1.0E-4) return;
        dir = dir.normalize();
        Vec3 at = claw.subtract(dir.scale(1.2));
        Vec3 self = new Vec3(Mth.lerp(partialTick, entity.xOld, entity.getX()), Mth.lerp(partialTick, entity.yOld, entity.getY()),
                Mth.lerp(partialTick, entity.zOld, entity.getZ()));
        Vec3 camera = Minecraft.getInstance().gameRenderer.getMainCamera().getPosition();
        VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(TEXTURE));
        Quaternionf turn = new Quaternionf().rotationTo(0, -1, 0, (float) dir.x, (float) dir.y, (float) dir.z);

        // звенья от руки до клешни; те, что оказались вплотную к камере, не рисуем: они закрывали бы экран
        double length = start.distanceTo(at);
        int links = Math.max(1, (int) Math.ceil(length / 0.9));
        double spacing = length / links;
        for (int i = 0; i < links; i++) {
            Vec3 p = start.add(dir.scale(spacing * i));
            if (p.add(dir.scale(spacing * 0.5)).distanceToSqr(camera) < 2.0 * 2.0) continue;
            drawPart(pose, consumer, light, getModel().hookLink(i), p.subtract(self), turn);
        }
        if (at.distanceToSqr(camera) < 2.5 * 2.5) return;
        drawPart(pose, consumer, light, getModel().clawPart(), at.subtract(self), turn);
    }

    private static void drawPart(PoseStack pose, VertexConsumer consumer, int light, ModelPart part, Vec3 rel, Quaternionf turn) {
        PartPose saved = part.storePose();
        part.setPos(0, 0, 0);
        part.setRotation(0, 0, 0);
        part.visible = true;
        pose.pushPose();
        pose.translate(rel.x, rel.y, rel.z);
        // «вниз» в модели это +y, он должен смотреть вдоль цепи
        pose.mulPose(turn);
        pose.scale(-2.4f, -2.4f, 2.4f);
        part.render(pose, consumer, light, OverlayTexture.NO_OVERLAY);
        pose.popPose();
        part.loadPose(saved);
        part.visible = false;
    }

    /** тот же масштаб, что и у дракона */
    @Override
    protected void scale(AshenArchitectEntity entity, PoseStack pose, float partialTick) {
        pose.scale(2.4f, 2.4f, 2.4f);
    }

    @Override
    public ResourceLocation getTextureLocation(AshenArchitectEntity entity) {
        return TEXTURE;
    }

    @Override
    protected float getFlipDegrees(AshenArchitectEntity entity) {
        return 0; // оседает, а не заваливается на бок
    }
}
