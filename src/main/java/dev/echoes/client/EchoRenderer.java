package dev.echoes.client;

import dev.echoes.CorruptedEchoEntity;
import dev.echoes.EchoesMod;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.feature.EyesFeatureRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class EchoRenderer extends MobEntityRenderer<CorruptedEchoEntity, EchoModel> {
    private static final Identifier TEXTURE = EchoesMod.id("textures/entity/echo.png");
    private static final RenderLayer GLOW = RenderLayer.getEyes(EchoesMod.id("textures/entity/echo_glow.png"));

    public EchoRenderer(EntityRendererFactory.Context context) {
        super(context, new EchoModel(context.getPart(EchoModel.LAYER)), 3.0f);
        addFeature(new EyesFeatureRenderer<CorruptedEchoEntity, EchoModel>(this) {
            @Override
            public RenderLayer getEyesTexture() {
                return GLOW;
            }
        });
    }

    @Override
    public Identifier getTexture(CorruptedEchoEntity entity) {
        return TEXTURE;
    }

    @Override
    protected float getLyingAngle(CorruptedEchoEntity entity) {
        return 0; // своя анимация смерти, на бок не заваливается
    }

    @Override
    protected void scale(CorruptedEchoEntity entity, MatrixStack matrices, float tickDelta) {
        matrices.scale(2.4f, 2.4f, 2.4f);
    }
}
