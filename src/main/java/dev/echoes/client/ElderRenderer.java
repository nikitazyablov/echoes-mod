package dev.echoes.client;

import dev.echoes.ElderEntity;
import dev.echoes.EchoesMod;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.resources.ResourceLocation;

/** Старец: гуманоидная модель игрока с собственной текстурой. */
public class ElderRenderer extends HumanoidMobRenderer<ElderEntity, HumanoidModel<ElderEntity>> {
    private static final ResourceLocation TEXTURE = EchoesMod.id("textures/entity/elder.png");

    public ElderRenderer(EntityRendererProvider.Context context) {
        super(context, new HumanoidModel<>(context.bakeLayer(ModelLayers.PLAYER)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(ElderEntity entity) {
        return TEXTURE;
    }
}
