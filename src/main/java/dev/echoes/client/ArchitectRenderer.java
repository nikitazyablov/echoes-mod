package dev.echoes.client;

import com.mojang.blaze3d.vertex.PoseStack;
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
