package dev.echoes;

import dev.echoes.world.FoundryArena;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

/**
 * Призыв: печь Архитектора собирается из блоков на основании арены, потом в неё заливают 20 вёдер лавы.
 * Схема (F, доменная печь): под ней магма; вокруг магмы 8 полированных кирпичей чёрного камня;
 * по углам печи столбы из двух резных чёрных камней.
 */
public final class ForgeSummon {
    private static final int BUCKETS = 20;
    private static final Map<String, Integer> POURED = new HashMap<>();

    private ForgeSummon() {
    }

    public static void onUse(PlayerInteractEvent.RightClickBlock event) {
        if (event.getHand() != InteractionHand.MAIN_HAND || !(event.getLevel() instanceof ServerLevel level)) return;
        BlockPos pos = event.getPos();
        Player player = event.getEntity();
        ItemStack stack = event.getItemStack();

        if (stack.isEmpty() && FoundryArena.isMarker(level, pos)) {
            player.displayClientMessage(Component.literal("Основание печи Архитектора. Вместо метки: магма. "
                    + "Вокруг неё 8 полированных кирпичей чёрного камня. На магму: доменная печь, "
                    + "по её углам столбы из двух резных чёрных камней. Залейте в печь 20 вёдер лавы."), false);
            event.setCancellationResult(InteractionResult.SUCCESS);
            event.setCanceled(true);
            return;
        }
        if (!level.getBlockState(pos).is(Blocks.BLAST_FURNACE) || !stack.is(Items.LAVA_BUCKET)) return;
        event.setCancellationResult(InteractionResult.SUCCESS);
        event.setCanceled(true);
        if (!valid(level, pos)) {
            player.displayClientMessage(Component.literal("Печь собрана неверно. Схема: нажмите пустой рукой на метку арены."), true);
            return;
        }
        String key = level.dimension().location() + "@" + pos.asLong();
        int poured = POURED.merge(key, 1, Integer::sum);
        if (!player.getAbilities().instabuild) player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.BUCKET));
        level.playSound(null, pos, SoundEvents.BUCKET_EMPTY_LAVA, SoundSource.BLOCKS, 1.5f, 0.8f);
        level.sendParticles(ParticleTypes.LAVA, pos.getX() + 0.5, pos.getY() + 1.1, pos.getZ() + 0.5, 8, 0.3, 0.1, 0.3, 0);
        player.displayClientMessage(Component.literal("Лава в печи: " + poured + " / " + BUCKETS), true);
        if (poured >= BUCKETS) {
            POURED.remove(key);
            summon(level, pos);
        }
    }

    /** f: позиция доменной печи */
    private static boolean valid(Level level, BlockPos f) {
        if (!level.getBlockState(f.below()).is(Blocks.MAGMA_BLOCK)) return false;
        for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                if (dx == 0 && dz == 0) continue;
                if (!level.getBlockState(f.offset(dx, -1, dz)).is(Blocks.POLISHED_BLACKSTONE_BRICKS)) return false;
            }
        }
        for (int sx = -1; sx <= 1; sx += 2) {
            for (int sz = -1; sz <= 1; sz += 2) {
                if (!level.getBlockState(f.offset(sx, 0, sz)).is(Blocks.CHISELED_POLISHED_BLACKSTONE)) return false;
                if (!level.getBlockState(f.offset(sx, 1, sz)).is(Blocks.CHISELED_POLISHED_BLACKSTONE)) return false;
            }
        }
        return true;
    }

    private static void summon(ServerLevel level, BlockPos f) {
        // печь рассыпается, пол под ней остаётся целым
        for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                level.setBlock(f.offset(dx, -1, dz), Blocks.BLACKSTONE.defaultBlockState(), 3);
            }
        }
        level.setBlock(f, Blocks.AIR.defaultBlockState(), 3);
        for (int sx = -1; sx <= 1; sx += 2) {
            for (int sz = -1; sz <= 1; sz += 2) {
                level.setBlock(f.offset(sx, 0, sz), Blocks.AIR.defaultBlockState(), 3);
                level.setBlock(f.offset(sx, 1, sz), Blocks.AIR.defaultBlockState(), 3);
            }
        }
        level.sendParticles(ParticleTypes.EXPLOSION_EMITTER, f.getX() + 0.5, f.getY() + 1, f.getZ() + 0.5, 1, 0, 0, 0, 0);
        level.sendParticles(ParticleTypes.LAVA, f.getX() + 0.5, f.getY() + 1, f.getZ() + 0.5, 60, 1.5, 1.0, 1.5, 0);
        level.playSound(null, f, SoundEvents.DRAGON_FIREBALL_EXPLODE, SoundSource.HOSTILE, 5.0f, 0.5f);
        AshenArchitectEntity boss = EchoesMod.ARCHITECT.create(level);
        if (boss == null) return;
        boss.moveTo(f.getX() + 0.5, f.getY(), f.getZ() + 0.5, 0, 0);
        level.addFreshEntity(boss);
        boss.emerge();
    }
}
