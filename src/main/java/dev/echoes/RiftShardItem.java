package dev.echoes;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.phys.Vec3;

/** Ключ разлома: вставляется в алтарь, а по ПКМ в воздух подсказывает, где ближайший. */
public class RiftShardItem extends Item {
    private static final TagKey<Structure> ARENA = TagKey.create(Registries.STRUCTURE, EchoesMod.id("echo_arena"));

    public RiftShardItem(Properties settings) {
        super(settings);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (level instanceof ServerLevel world && player instanceof ServerPlayer serverPlayer) {
            locate(world, serverPlayer);
            player.getCooldowns().addCooldown(this, 60);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }

    private void locate(ServerLevel world, ServerPlayer player) {
        if (world.dimension() != Level.END) {
            player.displayClientMessage(Component.translatable("item.echoes.rift_shard.silent"), true);
            return;
        }
        BlockPos found = world.findNearestMapStructure(ARENA, player.blockPosition(), 100, false);
        if (found == null) {
            player.displayClientMessage(Component.translatable("item.echoes.rift_shard.none"), true);
            return;
        }
        Vec3 way = new Vec3(found.getX() + 8 - player.getX(), 0, found.getZ() + 8 - player.getZ());
        player.displayClientMessage(Component.translatable("item.echoes.rift_shard.found",
                found.getX() + 8, found.getZ() + 8, (int) way.length()), false);
        // дорожка искр в сторону алтаря
        Vec3 dir = way.normalize();
        for (double d = 2; d < 14; d += 0.5) {
            world.sendParticles(player, ParticleTypes.END_ROD, true, player.getX() + dir.x * d,
                    player.getEyeY() - 0.4, player.getZ() + dir.z * d, 1, 0, 0, 0, 0);
        }
    }
}
