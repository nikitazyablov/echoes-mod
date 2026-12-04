package dev.echoes.client;

import dev.echoes.EchoesMod;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;

public class EchoesClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(EchoModel.LAYER, EchoModel::getTexturedModelData);
        BlockRenderLayerMap.INSTANCE.putBlock(EchoesMod.SPIKES, RenderType.cutout());
        EntityRendererRegistry.register(EchoesMod.ECHO, EchoRenderer::new);
        LivingEntityFeatureRendererRegistrationCallback.EVENT.register((type, renderer, helper, context) -> {
            if (renderer instanceof PlayerRenderer playerRenderer) {
                helper.register(new EchoWingsFeature(playerRenderer));
                helper.register(new CuirassCrystalsFeature(playerRenderer));
            }
        });
    }
}
