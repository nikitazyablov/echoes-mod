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
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

/**
 * Кузница Архитектора: огромное сооружение 5x4x3 блока из ячеек-частей, по модели на ячейку
 * (tools/gen_giant_forge.py режет большую модель по ячейкам). Рабочая только после смерти босса (см. ForgeStation).
 * Якорь это нижняя ячейка в середине ширины и глубины; от него считаются все остальные.
 */
public class ArchitectForgeBlock extends Block {
    public static final int W = 5, H = 4, D = 3;
    public static final int AX = 2, AZ = 1;
    public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;
    public static final IntegerProperty PART = IntegerProperty.create("part", 0, W * H * D - 1);
    private static boolean cascading;

    public ArchitectForgeBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(PART, AX + W * AZ * H));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, PART);
    }

    /** поворот смещения (dx, dz) от якоря по сторонам света; перед модели смотрит на север при FACING=north */
    private static int[] rotate(Direction facing, int dx, int dz) {
        return switch (facing) {
            case EAST -> new int[]{-dz, dx};
            case SOUTH -> new int[]{-dx, -dz};
            case WEST -> new int[]{dz, -dx};
            default -> new int[]{dx, dz};
        };
    }

    public static BlockPos cellPos(BlockPos anchor, Direction facing, int cx, int cy, int cz) {
        int[] r = rotate(facing, cx - AX, cz - AZ);
        return anchor.offset(r[0], cy, r[1]);
    }

    public static BlockPos anchorOf(BlockPos pos, BlockState state) {
        int part = state.getValue(PART);
        int cx = part % W, cy = (part / W) % H, cz = part / (W * H);
        int[] r = rotate(state.getValue(FACING), cx - AX, cz - AZ);
        return pos.offset(-r[0], -cy, -r[1]);
    }

    /** все ячейки, в которых есть геометрия (список выдал генератор модели) */
    private static final int[] PARTS = ForgeParts.PARTS;

    public static boolean canForm(Level level, BlockPos anchor, Direction facing) {
        for (int part : PARTS) {
            BlockPos p = cellPos(anchor, facing, part % W, (part / W) % H, part / (W * H));
            if (!level.getBlockState(p).canBeReplaced() || level.isOutsideBuildHeight(p)) return false;
        }
        return true;
    }

    public static void form(Level level, BlockPos anchor, Direction facing) {
        for (int part : PARTS) {
            BlockPos p = cellPos(anchor, facing, part % W, (part / W) % H, part / (W * H));
            level.setBlock(p, EchoesMod.ARCHITECT_FORGE.defaultBlockState().setValue(FACING, facing).setValue(PART, part), 3);
        }
    }

    private static void destroyAll(Level level, BlockPos pos, BlockState state, boolean drop) {
        if (cascading) return;
        cascading = true;
        try {
            Direction facing = state.getValue(FACING);
            BlockPos anchor = anchorOf(pos, state);
            for (int part : PARTS) {
                BlockPos p = cellPos(anchor, facing, part % W, (part / W) % H, part / (W * H));
                BlockState s = level.getBlockState(p);
                if (s.is(EchoesMod.ARCHITECT_FORGE) && s.getValue(PART) == part && !p.equals(pos)) {
                    level.setBlock(p, net.minecraft.world.level.block.Blocks.AIR.defaultBlockState(), 3);
                }
            }
            if (drop && !level.isClientSide) {
                level.addFreshEntity(new ItemEntity(level, anchor.getX() + 0.5, anchor.getY() + 1, anchor.getZ() + 0.5,
                        new ItemStack(EchoesMod.FORGE_ITEM_HOLDER.get())));
            }
        } finally {
            cascading = false;
        }
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        destroyAll(level, pos, state, !player.isCreative());
        return super.playerWillDestroy(level, pos, state, player);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        int part = state.getValue(PART);
        int cx = part % W, cy = (part / W) % H;
        // дымок из трубы (над ячейками трубы) и искры из горна
        if (cy == 3 && random.nextInt(4) == 0) {
            level.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, pos.getX() + 0.5, pos.getY() + 1.0, pos.getZ() + 0.5, 0, 0.05, 0);
        }
        if (cy == 1 && random.nextInt(8) == 0) {
            level.addParticle(ParticleTypes.SMALL_FLAME, pos.getX() + 0.2 + random.nextDouble() * 0.6, pos.getY() + 0.5,
                    pos.getZ() + 0.5, 0, 0.02, 0);
        }
    }
}
