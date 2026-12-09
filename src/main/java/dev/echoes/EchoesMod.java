package dev.echoes;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import dev.echoes.world.EchoArenaPiece;
import dev.echoes.world.EchoArenaStructure;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

@Mod(EchoesMod.ID)
public class EchoesMod {
    public static final String ID = "echoes";
    public static EntityType<CorruptedEchoEntity> ECHO;
    public static EntityType<EchoOrb> ORB;
    public static EntityType<AshenArchitectEntity> ARCHITECT;
    public static EntityType<ElderEntity> ELDER;
    public static EntityType<SentinelEntity> SENTINEL;
    public static EntityType<SmithEntity> SMITH;
    public static EntityType<BuilderEntity> BUILDER;
    public static EntityType<VillagerEntity> VILLAGER;
    public static EntityType<EchoPlatform> PLATFORM;
    public static EntityType<HangingLoad> HANGING_LOAD;
    public static SimpleParticleType SPARK, FLAME, RUNE, SHARD_BIT, MARK;
    public static Block ALTAR;
    public static StructureType<EchoArenaStructure> ARENA_TYPE;
    public static StructurePieceType ARENA_PIECE;
    public static Block RESONATOR;
    public static Block FORGE_HEART, CRUCIBLE, ARCHITECT_FORGE, SUMMON_FURNACE;
    public static Block SPIKES;
    public static Item CUIRASS;

    private static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Registries.BLOCK, ID);
    private static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, ID);
    private static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(Registries.ENTITY_TYPE, ID);
    private static final DeferredRegister<ArmorMaterial> MATERIALS = DeferredRegister.create(Registries.ARMOR_MATERIAL, ID);

    private static final DeferredRegister<StructureType<?>> STRUCTURES = DeferredRegister.create(Registries.STRUCTURE_TYPE, ID);
    private static final DeferredRegister<StructurePieceType> PIECES = DeferredRegister.create(Registries.STRUCTURE_PIECE, ID);

    private static final DeferredRegister<net.minecraft.sounds.SoundEvent> SOUNDS = DeferredRegister.create(Registries.SOUND_EVENT, ID);
    /** озвучка босса: файлы кладутся в assets/echoes/sounds/architect/*.ogg (см. sounds.json) */
    public static Supplier<net.minecraft.sounds.SoundEvent> VOICE_SPAWN = SOUNDS.register("architect_spawn",
            () -> net.minecraft.sounds.SoundEvent.createVariableRangeEvent(id("architect_spawn")));
    private static final DeferredRegister<ParticleType<?>> PARTICLES = DeferredRegister.create(Registries.PARTICLE_TYPE, ID);

    static {
        PARTICLES.register("echo_spark", () -> SPARK = new SimpleParticleType(false));
        PARTICLES.register("echo_flame", () -> FLAME = new SimpleParticleType(false));
        PARTICLES.register("echo_rune", () -> RUNE = new SimpleParticleType(false));
        PARTICLES.register("echo_shard", () -> SHARD_BIT = new SimpleParticleType(false));
        PARTICLES.register("echo_mark", () -> MARK = new SimpleParticleType(false));
    }

    private static final DeferredHolder<EntityType<?>, EntityType<CorruptedEchoEntity>> ECHO_HOLDER =
            ENTITIES.register("corrupted_echo", () -> ECHO = EntityType.Builder
                    .of(CorruptedEchoEntity::new, MobCategory.MONSTER)
                    .sized(3.5f, 4.5f).clientTrackingRange(10).build("corrupted_echo"));

    private static final DeferredHolder<EntityType<?>, EntityType<AshenArchitectEntity>> ARCHITECT_HOLDER =
            ENTITIES.register("ashen_architect", () -> ARCHITECT = EntityType.Builder
                    .of(AshenArchitectEntity::new, MobCategory.MONSTER)
                    .sized(4.5f, 9.5f).clientTrackingRange(10).fireImmune().build("ashen_architect"));

    private static final DeferredHolder<EntityType<?>, EntityType<ElderEntity>> ELDER_HOLDER =
            ENTITIES.register("elder", () -> ELDER = EntityType.Builder
                    .of(ElderEntity::new, MobCategory.MISC)
                    .sized(0.6f, 1.95f).clientTrackingRange(10).build("elder"));

    private static final DeferredHolder<EntityType<?>, EntityType<SentinelEntity>> SENTINEL_HOLDER =
            ENTITIES.register("sentinel", () -> SENTINEL = EntityType.Builder
                    .of(SentinelEntity::new, MobCategory.MISC)
                    .sized(0.6f, 1.95f).clientTrackingRange(10).build("sentinel"));

    private static final DeferredHolder<EntityType<?>, EntityType<BuilderEntity>> BUILDER_HOLDER =
            ENTITIES.register("builder", () -> BUILDER = EntityType.Builder
                    .of(BuilderEntity::new, MobCategory.MISC)
                    .sized(0.6f, 1.95f).clientTrackingRange(10).build("builder"));

    private static final DeferredHolder<EntityType<?>, EntityType<VillagerEntity>> VILLAGER_HOLDER =
            ENTITIES.register("villager", () -> VILLAGER = EntityType.Builder
                    .of(VillagerEntity::new, MobCategory.MISC)
                    .sized(0.6f, 1.95f).clientTrackingRange(10).build("villager"));

    private static final DeferredHolder<EntityType<?>, EntityType<SmithEntity>> SMITH_HOLDER =
            ENTITIES.register("smith", () -> SMITH = EntityType.Builder
                    .of(SmithEntity::new, MobCategory.MISC)
                    .sized(0.65f, 1.95f).clientTrackingRange(10).build("smith"));

    static {
        ENTITIES.register("echo_orb", () -> ORB = EntityType.Builder
                .<EchoOrb>of(EchoOrb::new, MobCategory.MISC)
                .sized(0.5f, 0.5f).clientTrackingRange(8).updateInterval(20).noSave().build("echo_orb"));
        ENTITIES.register("hanging_load", () -> HANGING_LOAD = EntityType.Builder
                .<HangingLoad>of(HangingLoad::new, MobCategory.MISC)
                .sized(1.4f, 2.0f).clientTrackingRange(10).updateInterval(1).fireImmune().build("hanging_load"));
        ENTITIES.register("echo_platform", () -> PLATFORM = EntityType.Builder
                .<EchoPlatform>of(EchoPlatform::new, MobCategory.MISC)
                .sized(1.0f, 1.0f).clientTrackingRange(10).updateInterval(20).fireImmune().build("echo_platform"));
    }

    private static final Holder<ArmorMaterial> VOID_ECHO = MATERIALS.register("void_echo",
            () -> new ArmorMaterial(Map.of(ArmorItem.Type.CHESTPLATE, 9), 20, SoundEvents.ARMOR_EQUIP_NETHERITE,
                    () -> Ingredient.EMPTY, List.of(new ArmorMaterial.Layer(id("void_echo"))), 4.0f, 0.15f));
    private static final Holder<ArmorMaterial> ASHEN = MATERIALS.register("ashen_architect",
            () -> new ArmorMaterial(Map.of(ArmorItem.Type.HELMET, 4), 25, SoundEvents.ARMOR_EQUIP_NETHERITE,
                    () -> Ingredient.EMPTY, List.of(new ArmorMaterial.Layer(id("ashen_architect"))), 3.0f, 0.1f));

    static {
        BLOCKS.register("rift_altar", () -> ALTAR = new RiftAltarBlock(BlockBehaviour.Properties.of()
                .strength(-1.0f, 3600000.0f).noLootTable().noOcclusion().lightLevel(state -> 12).sound(SoundType.AMETHYST)));
        STRUCTURES.register("echo_arena", () -> ARENA_TYPE = () -> EchoArenaStructure.CODEC);
        PIECES.register("echo_arena", () -> ARENA_PIECE = (StructurePieceType.ContextlessType) EchoArenaPiece::new);
        BLOCKS.register("resonator", () -> RESONATOR = new ResonatorBlock(BlockBehaviour.Properties.of()
                .strength(1.5f).noOcclusion().lightLevel(state -> 15).sound(SoundType.AMETHYST)));
        BLOCKS.register("forge_heart", () -> FORGE_HEART = new ForgeHeartBlock(BlockBehaviour.Properties.of()
                .strength(4.0f, 1200.0f).lightLevel(ForgeHeartBlock::light).sound(SoundType.NETHERITE_BLOCK)));
        BLOCKS.register("forge_crucible", () -> CRUCIBLE = new CrucibleBlock(BlockBehaviour.Properties.of()
                .strength(3.5f, 1200.0f).lightLevel(state -> 9).sound(SoundType.NETHERITE_BLOCK)));
        BLOCKS.register("summon_furnace", () -> SUMMON_FURNACE = new SummonFurnaceBlock(BlockBehaviour.Properties.of()
                .strength(6.0f, 1200.0f).noOcclusion().lightLevel(state -> 12).sound(SoundType.NETHERITE_BLOCK)));
        BLOCKS.register("architect_forge", () -> ARCHITECT_FORGE = new ArchitectForgeBlock(BlockBehaviour.Properties.of()
                .strength(50.0f, 1200.0f).noOcclusion().lightLevel(state -> 10).sound(SoundType.ANVIL)));
        BLOCKS.register("echo_spikes", () -> SPIKES = new EchoSpikesBlock(BlockBehaviour.Properties.of()
                .noCollission().noOcclusion().strength(1.0f).lightLevel(state -> 9).sound(SoundType.AMETHYST_CLUSTER)));
    }

    private static final Supplier<Item> ALTAR_ITEM = ITEMS.register("rift_altar",
            () -> new BlockItem(ALTAR, new Item.Properties().rarity(Rarity.EPIC)));
    private static final Supplier<Item> HEART_ITEM = ITEMS.register("forge_heart",
            () -> new BlockItem(FORGE_HEART, new Item.Properties().rarity(Rarity.EPIC)));
    private static final Supplier<Item> CRUCIBLE_ITEM = ITEMS.register("forge_crucible",
            () -> new BlockItem(CRUCIBLE, new Item.Properties().rarity(Rarity.RARE)));
    private static final Supplier<Item> FORGE_ITEM = ITEMS.register("architect_forge",
            () -> new ArchitectForgeItem(new Item.Properties().rarity(Rarity.EPIC)));
    public static final Supplier<Item> FORGE_ITEM_HOLDER = FORGE_ITEM;
    public static Supplier<Item> RIFT_CRYSTAL;
    private static final Supplier<Item> SHARD = ITEMS.register("rift_shard",
            () -> new RiftShardItem(new Item.Properties().rarity(Rarity.EPIC).stacksTo(16)));
    private static final Supplier<Item> SWORD = ITEMS.register("echo_sword",
            () -> new EchoSwordItem(new Item.Properties().rarity(Rarity.EPIC).fireResistant()
                    .attributes(SwordItem.createAttributes(Tiers.NETHERITE, 5, -2.4f))));
    private static final Supplier<Item> ANCHOR = ITEMS.register("rift_anchor",
            () -> new RiftAnchorItem(new Item.Properties().rarity(Rarity.RARE).stacksTo(1)));
    private static final Supplier<Item> CUIRASS_HOLDER = ITEMS.register("void_cuirass",
            () -> CUIRASS = new VoidCuirassItem(VOID_ECHO,
                    new Item.Properties().stacksTo(1).rarity(Rarity.EPIC).fireResistant()));
    public static Supplier<Item> ARCHITECT_HELM;
    private static final Supplier<Item> ARCHITECT_HELM_HOLDER = ARCHITECT_HELM = ITEMS.register("ashen_architect_helmet",
            () -> new ArchitectHelmItem(ASHEN, new Item.Properties().stacksTo(1).rarity(Rarity.EPIC).fireResistant()
                    .durability(ArmorItem.Type.HELMET.getDurability(40))));
    private static final Supplier<Item> EGG = ITEMS.register("corrupted_echo_spawn_egg",
            () -> new DeferredSpawnEggItem(ECHO_HOLDER, 0x1a0f2e, 0xd04cff, new Item.Properties()));
    private static final Supplier<Item> ARCHITECT_EGG = ITEMS.register("ashen_architect_spawn_egg",
            () -> new DeferredSpawnEggItem(ARCHITECT_HOLDER, 0x2a2528, 0xff8a20, new Item.Properties()));
    private static final Supplier<Item> ELDER_EGG = ITEMS.register("elder_spawn_egg",
            () -> new DeferredSpawnEggItem(ELDER_HOLDER, 0x3a2a5c, 0xe4e4ee, new Item.Properties()));
    private static final Supplier<Item> SENTINEL_EGG = ITEMS.register("sentinel_spawn_egg",
            () -> new DeferredSpawnEggItem(SENTINEL_HOLDER, 0x4a4a62, 0xa060d8, new Item.Properties()));
    private static final Supplier<Item> BUILDER_EGG = ITEMS.register("builder_spawn_egg",
            () -> new DeferredSpawnEggItem(BUILDER_HOLDER, 0x7a6a4a, 0xd8a838, new Item.Properties()));
    private static final Supplier<Item> VILLAGER_EGG = ITEMS.register("villager_spawn_egg",
            () -> new DeferredSpawnEggItem(VILLAGER_HOLDER, 0x6a5e48, 0xb8744e, new Item.Properties()));
    private static final Supplier<Item> SMITH_EGG = ITEMS.register("smith_spawn_egg",
            () -> new DeferredSpawnEggItem(SMITH_HOLDER, 0x6a4830, 0xff8e2c, new Item.Properties()));
    private static final Supplier<Item> FOUNDRY_EGG = ITEMS.register("foundry_egg",
            () -> new FoundryEggItem(new Item.Properties().rarity(Rarity.RARE).stacksTo(16)));
    private static final Supplier<Item> HEART = ITEMS.register("echo_heart",
            () -> new Item(new Item.Properties().rarity(Rarity.EPIC).fireResistant()));
    private static final Supplier<Item> CRYSTAL = RIFT_CRYSTAL = ITEMS.register("rift_crystal",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE)));

    public EchoesMod(IEventBus bus) {
        BLOCKS.register(bus);
        ENTITIES.register(bus);
        STRUCTURES.register(bus);
        PIECES.register(bus);
        PARTICLES.register(bus);
        SOUNDS.register(bus);
        MATERIALS.register(bus);
        ITEMS.register(bus);
        bus.addListener((EntityAttributeCreationEvent event) -> {
            event.put(ECHO, CorruptedEchoEntity.createAttributes().build());
            event.put(ARCHITECT, AshenArchitectEntity.createAttributes().build());
            event.put(ELDER, NpcEntity.createAttributes().build());
            event.put(SENTINEL, NpcEntity.createAttributes().build());
            event.put(SMITH, NpcEntity.createAttributes().build());
            event.put(BUILDER, NpcEntity.createAttributes().build());
            event.put(VILLAGER, NpcEntity.createAttributes().build());
        });
        bus.addListener(dev.echoes.dialogue.DialogueNet::register);
        bus.addListener(EchoesMod::fillTabs);
        EchoSwordItem.register();
        dev.echoes.quest.QuestManager.init();
        dev.echoes.dialogue.DialogueManager.init();
        dev.echoes.world.VillageCommands.init();
        dev.echoes.world.ServerTasks.init();
        NeoForge.EVENT_BUS.addListener(EchoPlatform::onMount);
        NeoForge.EVENT_BUS.addListener(ArchitectGrab::onMount);
        NeoForge.EVENT_BUS.addListener(ForgeSummon::onUse);
        NeoForge.EVENT_BUS.addListener(ForgeStation::onUse);
        NeoForge.EVENT_BUS.addListener(ArchitectGrab::onLogout);
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(ID, path);
    }

    private static void fillTabs(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
            event.accept(SHARD.get());
            event.accept(ALTAR_ITEM.get());
            event.accept(EGG.get());
            event.accept(ARCHITECT_EGG.get());
            event.accept(ELDER_EGG.get());
            event.accept(SENTINEL_EGG.get());
            event.accept(SMITH_EGG.get());
            event.accept(BUILDER_EGG.get());
            event.accept(VILLAGER_EGG.get());
            event.accept(FOUNDRY_EGG.get());
            event.accept(HEART_ITEM.get());
            event.accept(CRUCIBLE_ITEM.get());
            event.accept(FORGE_ITEM.get());
        } else if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            event.accept(SWORD.get());
            event.accept(CUIRASS_HOLDER.get());
            event.accept(ARCHITECT_HELM_HOLDER.get());
        } else if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(ANCHOR.get());
        } else if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(HEART.get());
            event.accept(CRYSTAL.get());
        }
    }
}
