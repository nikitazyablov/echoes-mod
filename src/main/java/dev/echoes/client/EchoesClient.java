package dev.echoes.client;

import dev.echoes.EchoesMod;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.resources.PlayerSkin;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@Mod(value = EchoesMod.ID, dist = Dist.CLIENT)
public class EchoesClient {
    public EchoesClient(IEventBus bus) {
        bus.addListener((EntityRenderersEvent.RegisterLayerDefinitions event) ->
                event.registerLayerDefinition(EchoModel.LAYER, EchoModel::getTexturedModelData));
        bus.addListener((EntityRenderersEvent.RegisterRenderers event) ->
                event.registerEntityRenderer(EchoesMod.ECHO, EchoRenderer::new));
        bus.addListener((EntityRenderersEvent.AddLayers event) -> {
            for (PlayerSkin.Model skin : event.getSkins()) {
                if (event.getSkin(skin) instanceof PlayerRenderer renderer) {
                    renderer.addLayer(new EchoWingsFeature(renderer));
                    renderer.addLayer(new CuirassCrystalsFeature(renderer));
                }
            }
        });
    }
}
