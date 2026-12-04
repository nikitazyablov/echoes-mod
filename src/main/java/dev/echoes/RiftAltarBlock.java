package dev.echoes;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Пьедестал в центре арены: с ключом в руке призывает дракона. */
public class RiftAltarBlock extends Block {
    private static final VoxelShape SHAPE = Shapes.or(
            Block.box(0, 0, 0, 16, 3, 16), Block.box(3, 3, 3, 13, 10, 13), Block.box(2, 10, 2, 14, 13, 14));

    public RiftAltarBlock(Properties settings) {
        super(settings);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
                                              Player player, InteractionHand hand, BlockHitResult hit) {
        if (!(stack.getItem() instanceof RiftShardItem)) {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        if (level instanceof ServerLevel world) summon(world, pos, player, stack);
        return ItemInteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
                                               BlockHitResult hit) {
        if (!level.isClientSide) {
            player.displayClientMessage(Component.translatable("block.echoes.rift_altar.need"), true);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    private void summon(ServerLevel world, BlockPos pos, Player player, ItemStack key) {
        if (world.getDifficulty() == Difficulty.PEACEFUL
                || !world.getEntitiesOfClass(CorruptedEchoEntity.class,
                new AABB(pos).inflate(96), e -> e.isAlive()).isEmpty()) {
            player.displayClientMessage(Component.translatable("item.echoes.rift_shard.fail"), true);
            return;
        }
        CorruptedEchoEntity boss = EchoesMod.ECHO.create(world);
        if (boss == null) return;
        boss.moveTo(pos.getX() + 0.5, pos.getY() + 4, pos.getZ() + 0.5, 0, 0);
        boss.setHome(pos);
        world.addFreshEntity(boss);
        if (!player.isCreative()) key.shrink(1);
        world.sendParticles(ParticleTypes.EXPLOSION_EMITTER, pos.getX() + 0.5, pos.getY() + 3, pos.getZ() + 0.5,
                2, 1, 1, 1, 0);
        world.sendParticles(ParticleTypes.REVERSE_PORTAL, pos.getX() + 0.5, pos.getY() + 2, pos.getZ() + 0.5,
                400, 1, 2, 1, 0.6);
        world.playSound(null, pos, SoundEvents.END_PORTAL_SPAWN, SoundSource.HOSTILE, 2.0f, 0.7f);
        world.playSound(null, pos, SoundEvents.ENDER_DRAGON_GROWL, SoundSource.HOSTILE, 4.0f, 0.6f);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        for (int i = 0; i < 2; i++) {
            level.addParticle(ParticleTypes.REVERSE_PORTAL, pos.getX() + 0.2 + random.nextDouble() * 0.6,
                    pos.getY() + 1.0, pos.getZ() + 0.2 + random.nextDouble() * 0.6, 0, 0.05, 0);
        }
        if (random.nextInt(4) == 0) {
            level.addParticle(ParticleTypes.END_ROD, pos.getX() + 0.5, pos.getY() + 1.3, pos.getZ() + 0.5,
                    (random.nextDouble() - 0.5) * 0.03, 0.04, (random.nextDouble() - 0.5) * 0.03);
        }
    }
}
