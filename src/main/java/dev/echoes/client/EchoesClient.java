package dev.echoes.client;

import dev.echoes.EchoesMod;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.common.NeoForge;

@Mod(value = EchoesMod.ID, dist = Dist.CLIENT)
public class EchoesClient {
    public EchoesClient(IEventBus bus) {
        bus.addListener((EntityRenderersEvent.RegisterLayerDefinitions event) ->
                event.registerLayerDefinition(EchoModel.LAYER, EchoModel::getTexturedModelData));
        bus.addListener((EntityRenderersEvent.RegisterRenderers event) ->
                event.registerEntityRenderer(EchoesMod.ECHO, EchoRenderer::new));
        bus.addListener((EntityRenderersEvent.RegisterLayerDefinitions event) ->
                event.registerLayerDefinition(ArchitectModel.LAYER, ArchitectModel::createLayer));
        bus.addListener((EntityRenderersEvent.RegisterLayerDefinitions event) ->
                event.registerLayerDefinition(NpcModel.LAYER, NpcModel::createLayer));
        bus.addListener((EntityRenderersEvent.RegisterLayerDefinitions event) ->
                event.registerLayerDefinition(ElderModel.LAYER, ElderModel::createLayer));
        bus.addListener((EntityRenderersEvent.RegisterRenderers event) -> {
            event.registerEntityRenderer(EchoesMod.ARCHITECT, ArchitectRenderer::new);
            event.registerEntityRenderer(EchoesMod.ORB, EchoOrbRenderer::new);
            event.registerEntityRenderer(EchoesMod.PLATFORM, EchoPlatformRenderer::new);
            event.registerEntityRenderer(EchoesMod.ELDER, ElderRenderer::new);
            event.registerEntityRenderer(EchoesMod.SENTINEL, NpcRenderer::new);
            event.registerEntityRenderer(EchoesMod.SMITH, NpcRenderer::new);
            event.registerEntityRenderer(EchoesMod.BUILDER, NpcRenderer::new);
            event.registerEntityRenderer(EchoesMod.VILLAGER, NpcRenderer::new);
            event.registerEntityRenderer(EchoesMod.HANGING_LOAD, HangingLoadRenderer::new);
        });
        bus.addListener((RegisterParticleProvidersEvent event) -> {
            event.registerSpriteSet(EchoesMod.SPARK, s -> EchoParticle.provider(s, EchoParticle.Style.SPARK));
            event.registerSpriteSet(EchoesMod.FLAME, s -> EchoParticle.provider(s, EchoParticle.Style.FLAME));
            event.registerSpriteSet(EchoesMod.RUNE, s -> EchoParticle.provider(s, EchoParticle.Style.RUNE));
            event.registerSpriteSet(EchoesMod.SHARD_BIT, s -> EchoParticle.provider(s, EchoParticle.Style.SHARD));
            event.registerSpriteSet(EchoesMod.MARK, s -> EchoParticle.provider(s, EchoParticle.Style.MARK));
        });
        bus.addListener((ModelEvent.RegisterAdditional event) -> {
            event.register(EchoSwordRenderer.BODY);
            for (var shard : EchoSwordRenderer.SHARDS) event.register(shard);
        });
        bus.addListener((RegisterClientExtensionsEvent event) -> event.registerItem(new IClientItemExtensions() {
            private EchoSwordRenderer renderer;

            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                if (renderer == null) renderer = new EchoSwordRenderer();
                return renderer;
            }
        }, BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath(EchoesMod.ID, "echo_sword"))));
        bus.addListener((RegisterKeyMappingsEvent event) -> event.register(QuestClient.JOURNAL));
        bus.addListener((RegisterGuiLayersEvent event) ->
                event.registerAboveAll(EchoesMod.id("quest_tracker"), QuestClient::renderHud));
        NeoForge.EVENT_BUS.addListener(QuestClient::tick);
        NeoForge.EVENT_BUS.addListener(CinematicCamera::tick);
        NeoForge.EVENT_BUS.addListener(ArchitectCamera::tick);
        NeoForge.EVENT_BUS.addListener(ArchitectCamera::camera);
        NeoForge.EVENT_BUS.addListener(BossBars::onBar);
        dev.echoes.AshenArchitectEntity.stepHook = ArchitectCamera::rumble;
        NeoForge.EVENT_BUS.addListener(CinematicCamera::hideHand);
        bus.addListener((EntityRenderersEvent.AddLayers event) -> {
            for (PlayerSkin.Model skin : event.getSkins()) {
                if (event.getSkin(skin) instanceof PlayerRenderer renderer) {
                    renderer.addLayer(new CuirassCrystalsFeature(renderer));
                    renderer.addLayer(new ArchitectHelmFeature(renderer));
                }
            }
        });
    }
}
