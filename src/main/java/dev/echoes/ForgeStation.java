package dev.echoes;

import dev.echoes.world.FoundryArena;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

/**
 * Кузница Архитектора: поднимает зачарование выше предела ванили (на 2 уровня), но работает только когда босс мёртв
 * и Сердце кузни разбито. Цена: кристаллы Разлома и уровни опыта.
 */
public final class ForgeStation {
    private ForgeStation() {
    }

    public static void onUse(PlayerInteractEvent.RightClickBlock event) {
        if (event.getHand() != InteractionHand.MAIN_HAND || !(event.getLevel() instanceof ServerLevel level)) return;
        BlockState clickedState = level.getBlockState(event.getPos());
        if (!clickedState.is(EchoesMod.ARCHITECT_FORGE)) return;
        BlockPos pos = ArchitectForgeBlock.anchorOf(event.getPos(), clickedState);
        Player player = event.getEntity();
        event.setCancellationResult(InteractionResult.SUCCESS);
        event.setCanceled(true);

        boolean bossAlive = !level.getEntitiesOfClass(AshenArchitectEntity.class, new AABB(pos).inflate(120), LivingAlive.INSTANCE).isEmpty();
        BlockPos heart = pos.offset(-FoundryArena.FORGE_DX, -1, 0);
        BlockState hs = level.getBlockState(heart);
        if (bossAlive || (hs.is(EchoesMod.FORGE_HEART) && hs.getValue(ForgeHeartBlock.STAGE) == 1)) {
            player.displayClientMessage(Component.literal("Сердце кузни ещё активно, защита не снята."), true);
            return;
        }
        if (hs.is(EchoesMod.FORGE_HEART) && hs.getValue(ForgeHeartBlock.STAGE) == 0) {
            player.displayClientMessage(Component.literal("Кузница холодна: Сердце кузни спит. Разбудите его и победите Архитектора."), true);
            return;
        }
        ItemStack stack = player.getMainHandItem();
        ItemEnchantments ench = stack.getEnchantments();
        Holder<Enchantment> best = null;
        int bestLevel = 0;
        for (var entry : ench.entrySet()) {
            Holder<Enchantment> h = entry.getKey();
            int lvl = entry.getIntValue();
            int max = h.value().getMaxLevel();
            if (max <= 1 || lvl < max || lvl >= max + 2) continue;
            if (best == null || lvl > bestLevel) {
                best = h;
                bestLevel = lvl;
            }
        }
        if (best == null) {
            player.displayClientMessage(Component.literal("Возьмите в руку предмет с зачарованием на максимальном уровне (не выше +2 к ванили, одноуровневые не подходят)."), true);
            return;
        }
        int step = bestLevel - best.value().getMaxLevel() + 1;
        int crystals = 2 * step;
        int levels = 20 + 10 * (step - 1);
        boolean creative = player.getAbilities().instabuild;
        int have = player.getInventory().clearOrCountMatchingItems(s -> s.is(EchoesMod.RIFT_CRYSTAL.get()), 0, player.inventoryMenu.getCraftSlots());
        if (!creative && (have < crystals || player.experienceLevel < levels)) {
            player.displayClientMessage(Component.literal("Нужно: кристаллы Разлома x" + crystals + " и " + levels + " уровней опыта."), true);
            return;
        }
        if (!creative) {
            player.getInventory().clearOrCountMatchingItems(s -> s.is(EchoesMod.RIFT_CRYSTAL.get()), crystals, player.inventoryMenu.getCraftSlots());
            player.giveExperienceLevels(-levels);
        }
        final Holder<Enchantment> chosen = best;
        final int newLevel = bestLevel + 1;
        EnchantmentHelper.updateEnchantments(stack, m -> m.set(chosen, newLevel));
        level.playSound(null, pos, SoundEvents.ANVIL_USE, SoundSource.BLOCKS, 2.0f, 0.6f);
        level.playSound(null, pos, SoundEvents.BLASTFURNACE_FIRE_CRACKLE, SoundSource.BLOCKS, 2.0f, 0.8f);
        level.sendParticles(ParticleTypes.LAVA, pos.getX() + 0.5, pos.getY() + 1.1, pos.getZ() + 0.5, 20, 0.4, 0.2, 0.4, 0);
        level.sendParticles(ParticleTypes.FLAME, pos.getX() + 0.5, pos.getY() + 1.1, pos.getZ() + 0.5, 30, 0.4, 0.3, 0.4, 0.08);
        player.displayClientMessage(Component.literal("Перекована: ").append(Enchantment.getFullname(best, newLevel)), true);
    }

    private enum LivingAlive implements java.util.function.Predicate<AshenArchitectEntity> {
        INSTANCE;

        @Override
        public boolean test(AshenArchitectEntity e) {
            return e.isAlive();
        }
    }
}
