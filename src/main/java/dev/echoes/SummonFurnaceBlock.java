package dev.echoes;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

/**
 * Горн призыва 3x3x3: собранный игроком мультиблок (кольцо, горнило, столбы) схлопывается в него.
 * Якорь: нижняя ячейка по центру, там стоит Сердце кузни (оно остаётся отдельным блоком).
 */
public class SummonFurnaceBlock extends Block {
    public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;
    public static final IntegerProperty PART = IntegerProperty.create("part", 0, 26);
    private static boolean cascading;

    public SummonFurnaceBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(PART, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, PART);
    }

    private static int[] rotate(Direction facing, int dx, int dz) {
        return switch (facing) {
            case EAST -> new int[]{-dz, dx};
            case SOUTH -> new int[]{-dx, -dz};
            case WEST -> new int[]{dz, -dx};
            default -> new int[]{dx, dz};
        };
    }

    public static BlockPos cellPos(BlockPos anchor, Direction facing, int part) {
        int cx = part % 3, cy = (part / 3) % 3, cz = part / 9;
        int[] r = rotate(facing, cx - 1, cz - 1);
        return anchor.offset(r[0], cy, r[1]);
    }

    public static BlockPos anchorOf(BlockPos pos, BlockState state) {
        int part = state.getValue(PART);
        int cx = part % 3, cy = (part / 3) % 3, cz = part / 9;
        int[] r = rotate(state.getValue(FACING), cx - 1, cz - 1);
        return pos.offset(-r[0], -cy, -r[1]);
    }

    public static void form(Level level, BlockPos anchor, Direction facing) {
        for (int part : FurnaceParts.PARTS) {
            level.setBlock(cellPos(anchor, facing, part),
                    EchoesMod.SUMMON_FURNACE.defaultBlockState().setValue(FACING, facing).setValue(PART, part), 3);
        }
    }

    /** убрать все ячейки горна (кроме указанной позиции, если она ломается самим игроком) */
    public static void removeAll(Level level, BlockPos anchor, Direction facing, BlockPos except) {
        if (cascading) return;
        cascading = true;
        try {
            for (int part : FurnaceParts.PARTS) {
                BlockPos p = cellPos(anchor, facing, part);
                BlockState s = level.getBlockState(p);
                if (s.is(EchoesMod.SUMMON_FURNACE) && s.getValue(PART) == part && !p.equals(except)) {
                    level.setBlock(p, Blocks.AIR.defaultBlockState(), 3);
                }
            }
        } finally {
            cascading = false;
        }
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        if (!cascading) {
            BlockPos anchor = anchorOf(pos, state);
            removeAll(level, anchor, state.getValue(FACING), pos);
            if (!level.isClientSide && !player.isCreative()) {
                level.addFreshEntity(new ItemEntity(level, anchor.getX() + 0.5, anchor.getY() + 1, anchor.getZ() + 0.5,
                        new ItemStack(EchoesMod.CRUCIBLE.asItem())));
            }
        }
        return super.playerWillDestroy(level, pos, state, player);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (state.getValue(PART) / 9 == 2 && random.nextInt(3) == 0) {
            level.addParticle(ParticleTypes.FLAME, pos.getX() + 0.2 + random.nextDouble() * 0.6, pos.getY() + 0.9,
                    pos.getZ() + 0.2 + random.nextDouble() * 0.6, 0, 0.04, 0);
        }
    }
}
