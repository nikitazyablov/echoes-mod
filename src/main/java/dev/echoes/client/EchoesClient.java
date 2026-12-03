package dev.echoes.client;

import dev.echoes.EchoesMod;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.client.render.RenderLayer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.minecraft.client.render.entity.PlayerEntityRenderer;

public class EchoesClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(EchoModel.LAYER, EchoModel::getTexturedModelData);
        BlockRenderLayerMap.INSTANCE.putBlock(EchoesMod.SPIKES, RenderLayer.getCutout());
        EntityRendererRegistry.register(EchoesMod.ECHO, EchoRenderer::new);
        LivingEntityFeatureRendererRegistrationCallback.EVENT.register((type, renderer, helper, context) -> {
            if (renderer instanceof PlayerEntityRenderer playerRenderer) {
                helper.register(new EchoWingsFeature(playerRenderer));
                helper.register(new CuirassCrystalsFeature(playerRenderer));
            }
        });
    }
}
