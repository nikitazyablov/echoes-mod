package dev.echoes;

import net.fabricmc.fabric.api.entity.event.v1.FabricElytraItem;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Equipment;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

/** Планируют как элитры. Shift в полёте: рывок. Shift на земле: подсветка мобов. */
public class EchoWingsItem extends Item implements FabricElytraItem, Equipment {
    public EchoWingsItem(Settings settings) {
        super(settings);
    }

    @Override
    public EquipmentSlot getSlotType() {
        return EquipmentSlot.CHEST;
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity player, Hand hand) {
        return equipAndSwap(this, world, player, hand);
    }

    @Override
    public boolean useCustomElytra(LivingEntity entity, ItemStack stack, boolean tickElytra) {
        if (tickElytra && entity.isSneaking() && entity instanceof PlayerEntity player
                && player.getWorld() instanceof ServerWorld world
                && !player.getItemCooldownManager().isCoolingDown(this)) {
            Vec3d dash = player.getRotationVector().multiply(1.8);
            player.setVelocity(dash);
            player.velocityModified = true;
            player.getItemCooldownManager().set(this, 60);
            world.spawnParticles(ParticleTypes.REVERSE_PORTAL, player.getX(), player.getY(), player.getZ(),
                    40, 0.4, 0.4, 0.4, 0.1);
            world.playSound(null, player.getBlockPos(), SoundEvents.ENTITY_ENDER_DRAGON_FLAP,
                    player.getSoundCategory(), 1.0f, 1.5f);
        }
        return FabricElytraItem.super.useCustomElytra(entity, stack, tickElytra);
    }

    @Override
    public void inventoryTick(ItemStack stack, World world, Entity entity, int slot, boolean selected) {
        if (world.isClient || !(entity instanceof PlayerEntity player) || player.age % 10 != 0) return;
        if (player.getEquippedStack(EquipmentSlot.CHEST) != stack || !player.isSneaking() || !player.isOnGround()) return;
        for (LivingEntity mob : world.getEntitiesByClass(LivingEntity.class,
                player.getBoundingBox().expand(24), e -> e != player && e.isAlive())) {
            mob.addStatusEffect(new StatusEffectInstance(StatusEffects.GLOWING, 30, 0, false, false));
        }
    }
}
