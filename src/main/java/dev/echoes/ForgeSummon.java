package dev.echoes;

import dev.echoes.world.FoundryArena;
import dev.echoes.world.ServerTasks;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import org.joml.Vector3f;

/**
 * Призыв: печь Архитектора собирается на основании арены вокруг Сердца кузни, потом в Горнило заливают 20 вёдер лавы.
 * Схема (m: центр арены, на месте метки стоит Сердце кузни):
 * вокруг сердца на уровне пола 8 полированных кирпичей чёрного камня; на сердце Горнило;
 * по углам печи столбы из двух резных чёрных камней. Пустой рукой по метке или сердцу показывается голограмма схемы.
 */
public final class ForgeSummon {
    private static final int BUCKETS = 20;
    private static final Map<String, Integer> POURED = new HashMap<>();

    private ForgeSummon() {
    }

    private record Part(BlockPos pos, int rgb, String name) {
    }

    /** все блоки схемы, которых сейчас не хватает или которые стоят неверно */
    private static List<Part> missing(Level level, BlockPos m) {
        List<Part> out = new ArrayList<>();
        if (!level.getBlockState(m).is(EchoesMod.FORGE_HEART)) out.add(new Part(m, 0xff3a20, "Сердце кузни"));
        for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                if (dx == 0 && dz == 0) continue;
                BlockPos p = m.offset(dx, 0, dz);
                if (!level.getBlockState(p).is(Blocks.POLISHED_BLACKSTONE_BRICKS)) out.add(new Part(p, 0x9a9aa8, "Полированные кирпичи"));
            }
        }
        if (!level.getBlockState(m.above()).is(EchoesMod.CRUCIBLE)) out.add(new Part(m.above(), 0xffa030, "Горнило"));
        for (int sx = -1; sx <= 1; sx += 2) {
            for (int sz = -1; sz <= 1; sz += 2) {
                for (int h = 1; h <= 2; h++) {
                    BlockPos p = m.offset(sx, h, sz);
                    if (!level.getBlockState(p).is(Blocks.CHISELED_POLISHED_BLACKSTONE)) out.add(new Part(p, 0x58a0ff, "Резной чёрный камень"));
                }
            }
        }
        return out;
    }

    /** голограмма: 10 секунд светятся контуры недостающих блоков */
    private static void showSchematic(ServerPlayer player, BlockPos m) {
        ServerLevel level = player.serverLevel();
        player.displayClientMessage(Component.literal("Схема печи Архитектора показана контурами. "
                + "Красный: Сердце кузни (вместо метки), серый: 8 полированных кирпичей вокруг, оранжевый: Горнило сверху, "
                + "синий: столбы из двух резных чёрных камней по углам. Затем залейте в Горнило 20 вёдер лавы."), false);
        int[] left = {200};
        ServerTasks.add(() -> {
            if (!player.isAlive() || player.serverLevel() != level || --left[0] < 0) return false;
            if (left[0] % 10 != 0) return true;
            for (Part part : missing(level, m)) {
                DustParticleOptions dust = new DustParticleOptions(new Vector3f(((part.rgb >> 16) & 255) / 255f,
                        ((part.rgb >> 8) & 255) / 255f, (part.rgb & 255) / 255f), 0.8f);
                double x = part.pos.getX(), y = part.pos.getY(), z = part.pos.getZ();
                for (int i = 0; i < 8; i++) {
                    level.sendParticles(player, dust, true, x + (i & 1), y + ((i >> 1) & 1), z + ((i >> 2) & 1), 1, 0, 0, 0, 0);
                }
                for (int i = 0; i < 4; i++) {
                    double t = 0.25 + 0.5 * (i % 2);
                    level.sendParticles(player, dust, true, x + t, y + (i < 2 ? 0 : 1), z + (i < 2 ? 0 : 1), 1, 0, 0, 0, 0);
                    level.sendParticles(player, dust, true, x + (i < 2 ? 0 : 1), y + (i < 2 ? 0 : 1), z + t, 1, 0, 0, 0, 0);
                }
            }
            return true;
        });
    }

    public static void onUse(PlayerInteractEvent.RightClickBlock event) {
        if (event.getHand() != InteractionHand.MAIN_HAND || !(event.getLevel() instanceof ServerLevel level)) return;
        BlockPos pos = event.getPos();
        Player player = event.getEntity();
        ItemStack stack = event.getItemStack();
        BlockState clicked = level.getBlockState(pos);

        boolean marker = FoundryArena.isMarker(level, pos);
        boolean sleepingHeart = clicked.is(EchoesMod.FORGE_HEART) && clicked.getValue(ForgeHeartBlock.STAGE) == 0;
        if (stack.isEmpty() && (marker || sleepingHeart) && player instanceof ServerPlayer sp) {
            showSchematic(sp, pos);
            event.setCancellationResult(InteractionResult.SUCCESS);
            event.setCanceled(true);
            return;
        }
        // собранный мультиблок схлопывается в горн призыва (по клику на горнило)
        if (clicked.is(EchoesMod.CRUCIBLE)) {
            event.setCancellationResult(InteractionResult.SUCCESS);
            event.setCanceled(true);
            BlockPos m = pos.below();
            if (!valid(level, m)) {
                player.displayClientMessage(Component.literal("Печь собрана неверно. Нажмите пустой рукой на метку или Сердце кузни: покажу схему."), true);
                return;
            }
            net.minecraft.core.Direction facing = clicked.getValue(CrucibleBlock.FACING);
            SummonFurnaceBlock.form(level, m, facing);
            level.playSound(null, pos, SoundEvents.ANVIL_PLACE, SoundSource.BLOCKS, 2.0f, 0.5f);
            level.sendParticles(ParticleTypes.FLAME, pos.getX() + 0.5, pos.getY() + 1.0, pos.getZ() + 0.5, 40, 1.2, 0.8, 1.2, 0.05);
            player.displayClientMessage(Component.literal("Печь ожила. Заливайте лаву в горн: нужно " + BUCKETS + " вёдер."), true);
            return;
        }
        if (!clicked.is(EchoesMod.SUMMON_FURNACE) || !stack.is(Items.LAVA_BUCKET)) return;
        event.setCancellationResult(InteractionResult.SUCCESS);
        event.setCanceled(true);
        BlockPos m = SummonFurnaceBlock.anchorOf(pos, clicked);
        String key = level.dimension().location() + "@" + m.asLong();
        int poured = POURED.merge(key, 1, Integer::sum);
        if (!player.getAbilities().instabuild) player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.BUCKET));
        level.playSound(null, pos, SoundEvents.BUCKET_EMPTY_LAVA, SoundSource.BLOCKS, 1.5f, 0.8f);
        level.sendParticles(ParticleTypes.LAVA, pos.getX() + 0.5, pos.getY() + 1.1, pos.getZ() + 0.5, 8, 0.3, 0.1, 0.3, 0);
        player.displayClientMessage(Component.literal("Лава в горне: " + poured + " / " + BUCKETS), true);
        if (poured >= BUCKETS) {
            POURED.remove(key);
            SummonFurnaceBlock.removeAll(level, m, clicked.getValue(SummonFurnaceBlock.FACING), null);
            summon(level, m);
        }
    }

    /** m: позиция Сердца кузни */
    private static boolean valid(Level level, BlockPos m) {
        BlockState heart = level.getBlockState(m);
        if (!heart.is(EchoesMod.FORGE_HEART) || heart.getValue(ForgeHeartBlock.STAGE) != 0) return false;
        for (Part part : missing(level, m)) {
            if (!part.pos.equals(m)) return false;
        }
        return true;
    }

    private static void summon(ServerLevel level, BlockPos m) {
        // печь рассыпается, пол под ней остаётся целым, сердце оживает и остаётся в полу
        for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                if (dx == 0 && dz == 0) continue;
                level.setBlock(m.offset(dx, 0, dz), Blocks.BLACKSTONE.defaultBlockState(), 3);
            }
        }
        for (int sx = -1; sx <= 1; sx += 2) {
            for (int sz = -1; sz <= 1; sz += 2) {
                level.setBlock(m.offset(sx, 1, sz), Blocks.AIR.defaultBlockState(), 3);
                level.setBlock(m.offset(sx, 2, sz), Blocks.AIR.defaultBlockState(), 3);
            }
        }
        level.setBlock(m, EchoesMod.FORGE_HEART.defaultBlockState().setValue(ForgeHeartBlock.STAGE, 1), 3);
        level.sendParticles(ParticleTypes.EXPLOSION_EMITTER, m.getX() + 0.5, m.getY() + 2, m.getZ() + 0.5, 1, 0, 0, 0, 0);
        level.sendParticles(ParticleTypes.LAVA, m.getX() + 0.5, m.getY() + 2, m.getZ() + 0.5, 60, 1.5, 1.0, 1.5, 0);
        level.playSound(null, m, SoundEvents.DRAGON_FIREBALL_EXPLODE, SoundSource.HOSTILE, 5.0f, 0.5f);
        AshenArchitectEntity boss = EchoesMod.ARCHITECT.create(level);
        if (boss == null) return;
        boss.moveTo(m.getX() + 0.5, m.getY() + 1, m.getZ() + 0.5, 0, 0);
        boss.setHome(m);
        level.addFreshEntity(boss);
        boss.emerge();
    }
}
