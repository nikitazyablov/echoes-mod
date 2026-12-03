package dev.echoes;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.world.Difficulty;

public class RiftShardItem extends Item {
    public RiftShardItem(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        if (!(context.getWorld() instanceof ServerWorld world)) return ActionResult.SUCCESS;
        PlayerEntity player = context.getPlayer();
        if (player == null) return ActionResult.PASS;
        BlockPos center = context.getBlockPos();

        if (world.getDifficulty() == Difficulty.PEACEFUL
                || !world.getEntitiesByClass(CorruptedEchoEntity.class,
                new Box(center).expand(64), e -> e.isAlive()).isEmpty()) {
            player.sendMessage(Text.translatable("item.echoes.rift_shard.fail"), true);
            return ActionResult.FAIL;
        }
        CorruptedEchoEntity boss = EchoesMod.ECHO.create(world);
        if (boss == null) return ActionResult.FAIL;

        Arena.build(world, center);
        player.requestTeleport(center.getX() + 0.5, center.getY() + 1, center.getZ() + 12.5);
        boss.refreshPositionAndAngles(center.getX() + 0.5, center.getY() + 4, center.getZ() + 0.5, 0, 0);
        boss.setHome(center.up());
        world.spawnEntity(boss);
        if (!player.isCreative()) context.getStack().decrement(1);
        return ActionResult.SUCCESS;
    }
}
