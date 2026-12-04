package dev.echoes;

import net.fabricmc.api.ModInitializer;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.sound.BlockSoundGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.Item;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvents;
import java.util.List;
import java.util.Map;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterials;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

public class EchoesMod implements ModInitializer {
    public static final String ID = "echoes";
    public static EntityType<CorruptedEchoEntity> ECHO;
    public static Block RESONATOR;
    public static Item WINGS;
    public static Item CUIRASS;
    public static Block SPIKES;

    public static Identifier id(String path) {
        return Identifier.of(ID, path);
    }

    @Override
    public void onInitialize() {
        ECHO = Registry.register(Registries.ENTITY_TYPE, id("corrupted_echo"),
                EntityType.Builder.create(CorruptedEchoEntity::new, SpawnGroup.MONSTER)
                        .dimensions(3.5f, 4.5f).maxTrackingRange(10).build("corrupted_echo"));
        FabricDefaultAttributeRegistry.register(ECHO, CorruptedEchoEntity.createAttributes());

        RESONATOR = Registry.register(Registries.BLOCK, id("resonator"),
                new ResonatorBlock(AbstractBlock.Settings.create().strength(1.5f).nonOpaque()
                        .luminance(state -> 15).sounds(BlockSoundGroup.AMETHYST_BLOCK)));
        SPIKES = Registry.register(Registries.BLOCK, id("echo_spikes"),
                new EchoSpikesBlock(AbstractBlock.Settings.create().noCollision().nonOpaque().strength(1.0f)
                        .luminance(state -> 9).sounds(BlockSoundGroup.AMETHYST_CLUSTER)));
        Item shard = item("rift_shard", new RiftShardItem(new Item.Settings().rarity(Rarity.EPIC).maxCount(16)));
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.SPAWN_EGGS).register(e -> e.add(shard));

        Item sword = item("echo_sword", new EchoSwordItem(new Item.Settings().rarity(Rarity.EPIC).fireproof()
                .attributeModifiers(SwordItem.createAttributeModifiers(ToolMaterials.NETHERITE, 5, -2.4f))));
        Item anchor = item("rift_anchor", new RiftAnchorItem(new Item.Settings().rarity(Rarity.RARE).maxCount(1)));
        EchoSwordItem.register();
        WINGS = item("echo_wings", new EchoWingsItem(new Item.Settings().maxDamage(600)
                .rarity(Rarity.EPIC).fireproof()));
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(e -> e.add(WINGS));
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(e -> e.add(sword));
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(e -> e.add(anchor));

        RegistryEntry<ArmorMaterial> voidEcho = Registry.registerReference(Registries.ARMOR_MATERIAL, id("void_echo"),
                new ArmorMaterial(Map.of(ArmorItem.Type.CHESTPLATE, 9), 20, SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE,
                        () -> Ingredient.EMPTY, List.of(new ArmorMaterial.Layer(id("void_echo"))), 4.0f, 0.15f));
        CUIRASS = item("void_cuirass", new VoidCuirassItem(voidEcho,
                new Item.Settings().maxCount(1).rarity(Rarity.EPIC).fireproof()));
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(e -> e.add(CUIRASS));

        Item egg = item("corrupted_echo_spawn_egg", new SpawnEggItem(ECHO, 0x1a0f2e, 0xd04cff, new Item.Settings()));
        Item heart = item("echo_heart", new Item(new Item.Settings().rarity(Rarity.EPIC).fireproof()));
        Item crystal = item("rift_crystal", new Item(new Item.Settings().rarity(Rarity.RARE)));
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.SPAWN_EGGS).register(e -> e.add(egg));
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(e -> {
            e.add(heart);
            e.add(crystal);
        });
    }

    private static Item item(String name, Item item) {
        return Registry.register(Registries.ITEM, id(name), item);
    }
}
