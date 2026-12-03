package dev.echoes;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterials;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;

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

    public EchoSwordItem(Settings settings) {
        super(ToolMaterials.NETHERITE, settings);
    }

    public static void register() {
        ServerTickEvents.END_SERVER_TICK.register(server -> tick());
        ServerLifecycleEvents.SERVER_STOPPED.register(server -> PENDING.clear());
    }

    @Override
    public boolean postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (!target.getWorld().isClient && PENDING.stream().noneMatch(e -> e.target == target && e.attacker == attacker)) {
            PENDING.add(new Echo(target, attacker));
        }
        return super.postHit(stack, target, attacker);
    }

    private static void tick() {
        Iterator<Echo> it = PENDING.iterator();
        while (it.hasNext()) {
            Echo e = it.next();
            if (--e.ticks > 0) continue;
            it.remove();
            if (!e.target.isAlive() || !(e.target.getWorld() instanceof ServerWorld world)) continue;
            e.target.damage(world.getDamageSources().indirectMagic(e.attacker, e.attacker), 6);
            world.spawnParticles(ParticleTypes.SWEEP_ATTACK, e.target.getX(), e.target.getBodyY(0.5),
                    e.target.getZ(), 2, 0.3, 0.3, 0.3, 0);
            world.playSound(null, e.target.getBlockPos(), SoundEvents.BLOCK_AMETHYST_BLOCK_BREAK,
                    SoundCategory.PLAYERS, 1.0f, 1.4f);
        }
    }
}
