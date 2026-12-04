package dev.echoes;

import net.fabricmc.fabric.api.entity.event.v1.FabricElytraItem;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Equipable;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/** Планируют как элитры. Shift в полёте: рывок. Shift на земле: подсветка мобов. */
public class EchoWingsItem extends Item implements FabricElytraItem, Equipable {
    public EchoWingsItem(Properties settings) {
        super(settings);
    }

    @Override
    public EquipmentSlot getEquipmentSlot() {
        return EquipmentSlot.CHEST;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level world, Player player, InteractionHand hand) {
        return swapWithEquipmentSlot(this, world, player, hand);
    }

    @Override
    public boolean useCustomElytra(LivingEntity entity, ItemStack stack, boolean tickElytra) {
        if (tickElytra && entity.isShiftKeyDown() && entity instanceof Player player
                && player.level() instanceof ServerLevel world
                && !player.getCooldowns().isOnCooldown(this)) {
            Vec3 dash = player.getLookAngle().scale(1.8);
            player.setDeltaMovement(dash);
            player.hurtMarked = true;
            player.getCooldowns().addCooldown(this, 60);
            world.sendParticles(ParticleTypes.REVERSE_PORTAL, player.getX(), player.getY(), player.getZ(),
                    40, 0.4, 0.4, 0.4, 0.1);
            world.playSound(null, player.blockPosition(), SoundEvents.ENDER_DRAGON_FLAP,
                    player.getSoundSource(), 1.0f, 1.5f);
        }
        return FabricElytraItem.super.useCustomElytra(entity, stack, tickElytra);
    }

    @Override
    public void inventoryTick(ItemStack stack, Level world, Entity entity, int slot, boolean selected) {
        if (world.isClientSide || !(entity instanceof Player player) || player.tickCount % 10 != 0) return;
        if (player.getItemBySlot(EquipmentSlot.CHEST) != stack || !player.isShiftKeyDown() || !player.onGround()) return;
        for (LivingEntity mob : world.getEntitiesOfClass(LivingEntity.class,
                player.getBoundingBox().inflate(24), e -> e != player && e.isAlive())) {
            mob.addEffect(new MobEffectInstance(MobEffects.GLOWING, 30, 0, false, false));
        }
    }
}
