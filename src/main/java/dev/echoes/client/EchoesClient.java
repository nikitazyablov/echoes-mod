package dev.echoes.client;

import dev.echoes.EchoesMod;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public class EchoesClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(EchoModel.LAYER, EchoModel::getTexturedModelData);
        EntityRendererRegistry.register(EchoesMod.ECHO, EchoRenderer::new);
    }
}
