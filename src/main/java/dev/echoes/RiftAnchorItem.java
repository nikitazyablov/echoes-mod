package dev.echoes;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

/** Shift + ПКМ запоминает точку, ПКМ возвращает в неё за 3 уровня опыта. */
public class RiftAnchorItem extends Item {
    private static final int COST = 3;

    public RiftAnchorItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity player, Hand hand) {
        ItemStack stack = player.getStackInHand(hand);
        if (world.isClient) return TypedActionResult.success(stack);
        String dimension = world.getRegistryKey().getValue().toString();

        if (player.isSneaking()) {
            NbtComponent.set(DataComponentTypes.CUSTOM_DATA, stack, nbt -> {
                nbt.putLong("Pos", player.getBlockPos().asLong());
                nbt.putString("Dimension", dimension);
            });
            say(player, "saved");
            return TypedActionResult.success(stack);
        }

        NbtComponent data = stack.get(DataComponentTypes.CUSTOM_DATA);
        if (data == null) return fail(player, stack, "empty");
        NbtCompound nbt = data.copyNbt();
        if (!dimension.equals(nbt.getString("Dimension"))) return fail(player, stack, "dimension");
        if (!player.isCreative() && player.experienceLevel < COST) return fail(player, stack, "xp");

        BlockPos pos = BlockPos.fromLong(nbt.getLong("Pos"));
        player.requestTeleport(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5);
        player.fallDistance = 0;
        if (!player.isCreative()) player.addExperienceLevels(-COST);
        player.getItemCooldownManager().set(this, 200);
        world.playSound(null, pos, SoundEvents.ENTITY_ENDERMAN_TELEPORT, player.getSoundCategory(), 1.0f, 0.7f);
        return TypedActionResult.success(stack);
    }

    private TypedActionResult<ItemStack> fail(PlayerEntity player, ItemStack stack, String key) {
        say(player, key);
        return TypedActionResult.fail(stack);
    }

    private void say(PlayerEntity player, String key) {
        player.sendMessage(Text.translatable("item.echoes.rift_anchor." + key), true);
    }
}
