package dev.echoes;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;

/** Разрушенный амфитеатр. Сундуки, печи и прочие блоки с содержимым не трогает. */
public final class Arena {
    private static final int RADIUS = 22;

    private Arena() {
    }

    public static void build(ServerWorld world, BlockPos center) {
        for (int x = -RADIUS; x <= RADIUS; x++) {
            for (int z = -RADIUS; z <= RADIUS; z++) {
                double r = Math.hypot(x, z);
                if (r > RADIUS + 0.5) continue;
                for (int y = 1; y <= 18; y++) {
                    set(world, center.add(x, y, z), Blocks.AIR.getDefaultState());
                }
                set(world, center.add(x, -1, z), Blocks.DEEPSLATE.getDefaultState());
                set(world, center.add(x, 0, z), floor(world, x, z, r));
                if (r > RADIUS - 1.5 && world.random.nextInt(3) > 0) {
                    set(world, center.add(x, 1, z), Blocks.DEEPSLATE_BRICKS.getDefaultState());
                }
            }
        }
        // 8 колонн, между каждой второй парой арка
        BlockPos[] columns = new BlockPos[8];
        for (int i = 0; i < 8; i++) {
            double a = Math.PI * 2 * i / 8 + Math.PI / 8;
            columns[i] = center.add((int) Math.round(Math.cos(a) * 17), 0, (int) Math.round(Math.sin(a) * 17));
            column(world, columns[i]);
        }
        for (int i = 0; i < 8; i += 2) {
            arch(world, columns[i], columns[i + 1]);
        }
    }

    private static BlockState floor(ServerWorld world, int x, int z, double r) {
        boolean ring = Math.abs(r - 7) < 0.5 || Math.abs(r - 14) < 0.5;
        boolean spoke = r > 3 && r < 14 && (x == 0 || z == 0 || Math.abs(x) == Math.abs(z));
        if (r < 2.5 || ring || spoke) {
            return world.random.nextInt(4) == 0
                    ? Blocks.AMETHYST_BLOCK.getDefaultState() : Blocks.CRYING_OBSIDIAN.getDefaultState();
        }
        return switch (world.random.nextInt(6)) {
            case 0 -> Blocks.CRACKED_DEEPSLATE_TILES.getDefaultState();
            case 1 -> Blocks.POLISHED_BLACKSTONE_BRICKS.getDefaultState();
            case 2 -> Blocks.CRACKED_DEEPSLATE_BRICKS.getDefaultState();
            default -> Blocks.DEEPSLATE_TILES.getDefaultState();
        };
    }

    private static void column(ServerWorld world, BlockPos base) {
        for (int x = -1; x <= 1; x++) {
            for (int z = -1; z <= 1; z++) {
                set(world, base.add(x, 1, z), Blocks.CHISELED_STONE_BRICKS.getDefaultState());
                set(world, base.add(x, 9, z), Blocks.CHISELED_STONE_BRICKS.getDefaultState());
            }
        }
        for (int y = 2; y <= 8; y++) {
            set(world, base.up(y), Blocks.QUARTZ_PILLAR.getDefaultState());
        }
        set(world, base.up(10), Blocks.SOUL_LANTERN.getDefaultState());
    }

    private static void arch(ServerWorld world, BlockPos from, BlockPos to) {
        int steps = 16;
        for (int i = 0; i <= steps; i++) {
            double t = (double) i / steps;
            int x = (int) Math.round(from.getX() + (to.getX() - from.getX()) * t);
            int z = (int) Math.round(from.getZ() + (to.getZ() - from.getZ()) * t);
            int y = from.getY() + 9 + (int) Math.round(Math.sin(Math.PI * t) * 3);
            set(world, new BlockPos(x, y, z), Blocks.STONE_BRICKS.getDefaultState());
        }
    }

    private static void set(ServerWorld world, BlockPos pos, BlockState state) {
        BlockState old = world.getBlockState(pos);
        if (old.hasBlockEntity() || old.getHardness(world, pos) < 0 || world.isOutOfHeightLimit(pos)) return;
        world.setBlockState(pos, state, Block.NOTIFY_LISTENERS);
    }
}
