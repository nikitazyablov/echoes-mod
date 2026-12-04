package dev.echoes;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Алтарь-резонатор: каменный фонарь с кристаллом внутри. */
public class ResonatorBlock extends Block {
    private static final VoxelShape SHAPE = Shapes.or(
            Block.box(1, 0, 1, 15, 12, 15),
            Block.box(0, 12, 0, 16, 14, 16),
            Block.box(2, 14, 2, 14, 24, 14),
            Block.box(0, 24, 0, 16, 28, 16));

    public ResonatorBlock(Properties settings) {
        super(settings);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }
}
