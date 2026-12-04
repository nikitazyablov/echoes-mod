package dev.echoes;

import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStoppedEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/** Через полсекунды после удара повторяет его «эхом». */
public class EchoSwordItem extends SwordItem {
    private static final List<Echo> PENDING = new ArrayList<>();

    private static final class Echo {
        final LivingEntity target;
        final LivingEntity attacker;
        int ticks = 11; // чуть дольше неуязвимости после удара

        Echo(LivingEntity target, LivingEntity attacker) {
            this.target = target;
            this.attacker = attacker;
        }
    }

    public EchoSwordItem(Properties settings) {
        super(Tiers.NETHERITE, settings);
    }

    public static void register() {
        NeoForge.EVENT_BUS.addListener((ServerTickEvent.Post event) -> tick());
        NeoForge.EVENT_BUS.addListener((ServerStoppedEvent event) -> PENDING.clear());
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (!target.level().isClientSide && PENDING.stream().noneMatch(e -> e.target == target && e.attacker == attacker)) {
            PENDING.add(new Echo(target, attacker));
        }
        return super.hurtEnemy(stack, target, attacker);
    }

    private static void tick() {
        Iterator<Echo> it = PENDING.iterator();
        while (it.hasNext()) {
            Echo e = it.next();
            if (--e.ticks > 0) continue;
            it.remove();
            if (!e.target.isAlive() || !(e.target.level() instanceof ServerLevel world)) continue;
            e.target.hurt(world.damageSources().indirectMagic(e.attacker, e.attacker), 6);
            world.sendParticles(ParticleTypes.SWEEP_ATTACK, e.target.getX(), e.target.getY(0.5),
                    e.target.getZ(), 2, 0.3, 0.3, 0.3, 0);
            world.playSound(null, e.target.blockPosition(), SoundEvents.AMETHYST_BLOCK_BREAK,
                    SoundSource.PLAYERS, 1.0f, 1.4f);
        }
    }
}
