package dev.echoes;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;

/** Shift + ПКМ запоминает точку, ПКМ возвращает в неё за 3 уровня опыта. */
public class RiftAnchorItem extends Item {
    private static final int COST = 3;
    private static final int COOLDOWN = 20 * 60;

    public RiftAnchorItem(Properties settings) {
        super(settings);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level world, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (world.isClientSide) return InteractionResultHolder.success(stack);
        String dimension = world.dimension().location().toString();

        if (player.isShiftKeyDown()) {
            CustomData.update(DataComponents.CUSTOM_DATA, stack, nbt -> {
                nbt.putLong("Pos", player.blockPosition().asLong());
                nbt.putString("Dimension", dimension);
            });
            say(player, "saved");
            return InteractionResultHolder.success(stack);
        }

        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        if (data == null) return fail(player, stack, "empty");
        CompoundTag nbt = data.copyTag();
        if (!dimension.equals(nbt.getString("Dimension"))) return fail(player, stack, "dimension");
        if (!player.isCreative() && player.experienceLevel < COST) return fail(player, stack, "xp");

        BlockPos pos = BlockPos.of(nbt.getLong("Pos"));
        player.teleportTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5);
        player.fallDistance = 0;
        if (!player.isCreative()) player.giveExperienceLevels(-COST);
        player.getCooldowns().addCooldown(this, COOLDOWN);
        world.playSound(null, pos, SoundEvents.ENDERMAN_TELEPORT, player.getSoundSource(), 1.0f, 0.7f);
        return InteractionResultHolder.success(stack);
    }

    private InteractionResultHolder<ItemStack> fail(Player player, ItemStack stack, String key) {
        say(player, key);
        return InteractionResultHolder.fail(stack);
    }

    private void say(Player player, String key) {
        player.displayClientMessage(Component.translatable("item.echoes.rift_anchor." + key), true);
    }
}
