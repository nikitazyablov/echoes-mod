package dev.echoes;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.phys.AABB;

public class RiftShardItem extends Item {
    public RiftShardItem(Properties settings) {
        super(settings);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        if (!(context.getLevel() instanceof ServerLevel world)) return InteractionResult.SUCCESS;
        Player player = context.getPlayer();
        if (player == null) return InteractionResult.PASS;
        BlockPos center = context.getClickedPos();

        if (world.getDifficulty() == Difficulty.PEACEFUL
                || !world.getEntitiesOfClass(CorruptedEchoEntity.class,
                new AABB(center).inflate(64), e -> e.isAlive()).isEmpty()) {
            player.displayClientMessage(Component.translatable("item.echoes.rift_shard.fail"), true);
            return InteractionResult.FAIL;
        }
        CorruptedEchoEntity boss = EchoesMod.ECHO.create(world);
        if (boss == null) return InteractionResult.FAIL;

        Arena.build(world, center);
        player.teleportTo(center.getX() + 0.5, center.getY() + 1, center.getZ() + 12.5);
        boss.moveTo(center.getX() + 0.5, center.getY() + 4, center.getZ() + 0.5, 0, 0);
        boss.setHome(center.above());
        world.addFreshEntity(boss);
        if (!player.isCreative()) context.getItemInHand().shrink(1);
        return InteractionResult.SUCCESS;
    }
}
