package dev.echoes;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/** Разрушенный амфитеатр. Сундуки, печи и прочие блоки с содержимым не трогает. */
public final class Arena {
    private static final int RADIUS = 22;

    private Arena() {
    }

    public static void build(ServerLevel world, BlockPos center) {
        for (int x = -RADIUS; x <= RADIUS; x++) {
            for (int z = -RADIUS; z <= RADIUS; z++) {
                double r = Math.hypot(x, z);
                if (r > RADIUS + 0.5) continue;
                for (int y = 1; y <= 18; y++) {
                    set(world, center.offset(x, y, z), Blocks.AIR.defaultBlockState());
                }
                set(world, center.offset(x, -1, z), Blocks.DEEPSLATE.defaultBlockState());
                set(world, center.offset(x, 0, z), floor(world, x, z, r));
                if (r > RADIUS - 1.5 && world.random.nextInt(3) > 0) {
                    set(world, center.offset(x, 1, z), Blocks.DEEPSLATE_BRICKS.defaultBlockState());
                }
            }
        }
        // 8 колонн, между каждой второй парой арка
        BlockPos[] columns = new BlockPos[8];
        for (int i = 0; i < 8; i++) {
            double a = Math.PI * 2 * i / 8 + Math.PI / 8;
            columns[i] = center.offset((int) Math.round(Math.cos(a) * 17), 0, (int) Math.round(Math.sin(a) * 17));
            column(world, columns[i]);
        }
        for (int i = 0; i < 8; i += 2) {
            arch(world, columns[i], columns[i + 1]);
        }
    }

    private static BlockState floor(ServerLevel world, int x, int z, double r) {
        boolean ring = Math.abs(r - 7) < 0.5 || Math.abs(r - 14) < 0.5;
        boolean spoke = r > 3 && r < 14 && (x == 0 || z == 0 || Math.abs(x) == Math.abs(z));
        if (r < 2.5 || ring || spoke) {
            return world.random.nextInt(4) == 0
                    ? Blocks.AMETHYST_BLOCK.defaultBlockState() : Blocks.CRYING_OBSIDIAN.defaultBlockState();
        }
        return switch (world.random.nextInt(6)) {
            case 0 -> Blocks.CRACKED_DEEPSLATE_TILES.defaultBlockState();
            case 1 -> Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState();
            case 2 -> Blocks.CRACKED_DEEPSLATE_BRICKS.defaultBlockState();
            default -> Blocks.DEEPSLATE_TILES.defaultBlockState();
        };
    }

    private static void column(ServerLevel world, BlockPos base) {
        for (int x = -1; x <= 1; x++) {
            for (int z = -1; z <= 1; z++) {
                set(world, base.offset(x, 1, z), Blocks.CHISELED_STONE_BRICKS.defaultBlockState());
                set(world, base.offset(x, 9, z), Blocks.CHISELED_STONE_BRICKS.defaultBlockState());
            }
        }
        for (int y = 2; y <= 8; y++) {
            set(world, base.above(y), Blocks.QUARTZ_PILLAR.defaultBlockState());
        }
        set(world, base.above(10), Blocks.SOUL_LANTERN.defaultBlockState());
    }

    private static void arch(ServerLevel world, BlockPos from, BlockPos to) {
        int steps = 16;
        for (int i = 0; i <= steps; i++) {
            double t = (double) i / steps;
            int x = (int) Math.round(from.getX() + (to.getX() - from.getX()) * t);
            int z = (int) Math.round(from.getZ() + (to.getZ() - from.getZ()) * t);
            int y = from.getY() + 9 + (int) Math.round(Math.sin(Math.PI * t) * 3);
            set(world, new BlockPos(x, y, z), Blocks.STONE_BRICKS.defaultBlockState());
        }
    }

    private static void set(ServerLevel world, BlockPos pos, BlockState state) {
        BlockState old = world.getBlockState(pos);
        if (old.hasBlockEntity() || old.getDestroySpeed(world, pos) < 0 || world.isOutsideBuildHeight(pos)) return;
        world.setBlock(pos, state, Block.UPDATE_CLIENTS);
    }
}
