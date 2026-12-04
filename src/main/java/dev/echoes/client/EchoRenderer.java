package dev.echoes.client;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.echoes.CorruptedEchoEntity;
import dev.echoes.EchoesMod;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class EchoRenderer extends MobRenderer<CorruptedEchoEntity, EchoModel> {
    private static final ResourceLocation TEXTURE = EchoesMod.id("textures/entity/echo.png");
    private static final RenderType GLOW = RenderType.eyes(EchoesMod.id("textures/entity/echo_glow.png"));

    public EchoRenderer(EntityRendererProvider.Context context) {
        super(context, new EchoModel(context.bakeLayer(EchoModel.LAYER)), 3.0f);
        addLayer(new EyesLayer<CorruptedEchoEntity, EchoModel>(this) {
            @Override
            public RenderType renderType() {
                return GLOW;
            }
        });
    }

    @Override
    public ResourceLocation getTextureLocation(CorruptedEchoEntity entity) {
        return TEXTURE;
    }

    @Override
    protected float getFlipDegrees(CorruptedEchoEntity entity) {
        return 0; // своя анимация смерти, на бок не заваливается
    }

    @Override
    protected void scale(CorruptedEchoEntity entity, PoseStack matrices, float tickDelta) {
        matrices.scale(2.4f, 2.4f, 2.4f);
    }
}
