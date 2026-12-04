package dev.echoes;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import java.util.List;
import java.util.Map;

public class EchoesMod implements ModInitializer {
    public static final String ID = "echoes";
    public static EntityType<CorruptedEchoEntity> ECHO;
    public static Block RESONATOR;
    public static Item WINGS;
    public static Item CUIRASS;
    public static Block SPIKES;

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(ID, path);
    }

    @Override
    public void onInitialize() {
        ECHO = Registry.register(BuiltInRegistries.ENTITY_TYPE, id("corrupted_echo"),
                EntityType.Builder.of(CorruptedEchoEntity::new, MobCategory.MONSTER)
                        .sized(3.5f, 4.5f).clientTrackingRange(10).build("corrupted_echo"));
        FabricDefaultAttributeRegistry.register(ECHO, CorruptedEchoEntity.createAttributes());

        RESONATOR = Registry.register(BuiltInRegistries.BLOCK, id("resonator"),
                new ResonatorBlock(BlockBehaviour.Properties.of().strength(1.5f).noOcclusion()
                        .lightLevel(state -> 15).sound(SoundType.AMETHYST)));
        SPIKES = Registry.register(BuiltInRegistries.BLOCK, id("echo_spikes"),
                new EchoSpikesBlock(BlockBehaviour.Properties.of().noCollission().noOcclusion().strength(1.0f)
                        .lightLevel(state -> 9).sound(SoundType.AMETHYST_CLUSTER)));
        Item shard = item("rift_shard", new RiftShardItem(new Item.Properties().rarity(Rarity.EPIC).stacksTo(16)));
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.SPAWN_EGGS).register(e -> e.accept(shard));

        Item sword = item("echo_sword", new EchoSwordItem(new Item.Properties().rarity(Rarity.EPIC).fireResistant()
                .attributes(SwordItem.createAttributes(Tiers.NETHERITE, 5, -2.4f))));
        Item anchor = item("rift_anchor", new RiftAnchorItem(new Item.Properties().rarity(Rarity.RARE).stacksTo(1)));
        EchoSwordItem.register();
        WINGS = item("echo_wings", new EchoWingsItem(new Item.Properties().durability(600)
                .rarity(Rarity.EPIC).fireResistant()));
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(e -> e.accept(WINGS));
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COMBAT).register(e -> e.accept(sword));
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(e -> e.accept(anchor));

        Holder<ArmorMaterial> voidEcho = Registry.registerForHolder(BuiltInRegistries.ARMOR_MATERIAL, id("void_echo"),
                new ArmorMaterial(Map.of(ArmorItem.Type.CHESTPLATE, 9), 20, SoundEvents.ARMOR_EQUIP_NETHERITE,
                        () -> Ingredient.EMPTY, List.of(new ArmorMaterial.Layer(id("void_echo"))), 4.0f, 0.15f));
        CUIRASS = item("void_cuirass", new VoidCuirassItem(voidEcho,
                new Item.Properties().stacksTo(1).rarity(Rarity.EPIC).fireResistant()));
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COMBAT).register(e -> e.accept(CUIRASS));

        Item egg = item("corrupted_echo_spawn_egg", new SpawnEggItem(ECHO, 0x1a0f2e, 0xd04cff, new Item.Properties()));
        Item heart = item("echo_heart", new Item(new Item.Properties().rarity(Rarity.EPIC).fireResistant()));
        Item crystal = item("rift_crystal", new Item(new Item.Properties().rarity(Rarity.RARE)));
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.SPAWN_EGGS).register(e -> e.accept(egg));
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS).register(e -> {
            e.accept(heart);
            e.accept(crystal);
        });
    }

    private static Item item(String name, Item item) {
        return Registry.register(BuiltInRegistries.ITEM, id(name), item);
    }
}
