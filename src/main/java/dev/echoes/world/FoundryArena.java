package dev.echoes.world;

import dev.echoes.EchoesMod;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LanternBlock;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Руины кузни над лавовым озером: платформа диаметром ~52 блока, вокруг неё яма с лавой, четыре моста,
 * восемь обломанных колонн с балками и цепями, разломы в полу и основание для печи призыва в центре.
 */
public final class FoundryArena {
    public static final int PLATFORM_R = 26;
    public static final int PIT_R = 34;
    private static final int DEPTH = 9;
    private static final int CLEAR_H = 30;
    /** кузница стоит на западном мосту: смещение от центра и ворота-арка, за которую цепляется хук босса */
    public static final int FORGE_DX = -20;
    public static final int ARCH_DX = -24;
    public static final int ARCH_H = 9;
    private static final int FLAGS = Block.UPDATE_CLIENTS | Block.UPDATE_SUPPRESS_DROPS;

    private FoundryArena() {
    }

    /** floor: блок, в который ткнули яйцом; его верх станет верхом платформы, центр арены над ним */
    public static void build(ServerLevel level, BlockPos floor) {
        RandomSource random = RandomSource.create(floor.asLong());
        int cx = floor.getX(), cz = floor.getZ(), fy = floor.getY();
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();

        // 1. расчистка и яма с лавой
        for (int dx = -PIT_R; dx <= PIT_R; dx++) {
            for (int dz = -PIT_R; dz <= PIT_R; dz++) {
                double r = Math.sqrt(dx * dx + dz * dz);
                if (r > PIT_R) continue;
                for (int y = fy - DEPTH; y <= fy + CLEAR_H; y++) {
                    BlockState state;
                    if (y == fy - DEPTH) state = Blocks.BASALT.defaultBlockState();
                    else if (r > PIT_R - 2 && y <= fy) state = rim(random, y == fy);
                    else if (y < fy - 4) state = Blocks.LAVA.defaultBlockState();
                    else state = Blocks.AIR.defaultBlockState();
                    set(level, pos.set(cx + dx, y, cz + dz), state);
                }
            }
        }

        // 2. платформа: три слоя, поверх узор, в центре диск основания
        for (int dx = -PLATFORM_R; dx <= PLATFORM_R; dx++) {
            for (int dz = -PLATFORM_R; dz <= PLATFORM_R; dz++) {
                double r = Math.sqrt(dx * dx + dz * dz);
                if (r > PLATFORM_R) continue;
                set(level, pos.set(cx + dx, fy - 2, cz + dz), Blocks.BLACKSTONE.defaultBlockState());
                set(level, pos.set(cx + dx, fy - 1, cz + dz), Blocks.BLACKSTONE.defaultBlockState());
                set(level, pos.set(cx + dx, fy, cz + dz), floorBlock(random, dx, dz, r));
            }
        }

        // 3. разломы: провалы до лавы, но не на мостах и не в центре
        for (int i = 0; i < 16; i++) {
            double angle = random.nextDouble() * Math.PI * 2;
            if (nearAxis(angle, 0.3)) continue;
            double dist = 9 + random.nextDouble() * 15;
            double radius = 1.5 + random.nextDouble() * 2.2;
            int hx = (int) Math.round(Math.cos(angle) * dist);
            int hz = (int) Math.round(Math.sin(angle) * dist);
            int reach = (int) Math.ceil(radius);
            for (int dx = -reach; dx <= reach; dx++) {
                for (int dz = -reach; dz <= reach; dz++) {
                    double d = Math.sqrt(dx * dx + dz * dz);
                    if (d > radius) continue;
                    int x = hx + dx, z = hz + dz;
                    double r = Math.sqrt(x * x + z * z);
                    if (r > PLATFORM_R - 1 || r < 7) continue;
                    for (int y = fy - 2; y <= fy; y++) set(level, pos.set(cx + x, y, cz + z), Blocks.AIR.defaultBlockState());
                }
            }
        }

        // 4. мосты по сторонам света
        for (int dir = 0; dir < 4; dir++) {
            int sx = new int[]{1, 0, -1, 0}[dir];
            int sz = new int[]{0, 1, 0, -1}[dir];
            for (int along = PLATFORM_R - 1; along <= PIT_R + 1; along++) {
                for (int across = -2; across <= 2; across++) {
                    int x = cx + sx * along - sz * across;
                    int z = cz + sz * along + sx * across;
                    boolean edge = Math.abs(across) == 2;
                    set(level, pos.set(x, fy - 1, z), Blocks.BLACKSTONE.defaultBlockState());
                    set(level, pos.set(x, fy - 2, z), Blocks.BLACKSTONE.defaultBlockState());
                    set(level, pos.set(x, fy, z), random.nextInt(5) == 0
                            ? Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS.defaultBlockState()
                            : Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState());
                    if (edge && along % 2 == 0 && random.nextInt(6) != 0) {
                        set(level, pos.set(x, fy + 1, z), Blocks.POLISHED_BLACKSTONE_BRICK_WALL.defaultBlockState());
                    }
                }
            }
        }

        // 5. низкие обломки стены по краю платформы
        double angle = 0;
        while (angle < 360) {
            int length = 4 + random.nextInt(7);
            int height = 2 + random.nextInt(2);
            double span = Math.toDegrees(length / (double) PLATFORM_R);
            double mid = angle + span / 2;
            if (!nearAxis(Math.toRadians(mid), 0.32)) {
                for (double a = angle; a < angle + span; a += 1.2) {
                    int x = (int) Math.round(Math.cos(Math.toRadians(a)) * (PLATFORM_R - 1));
                    int z = (int) Math.round(Math.sin(Math.toRadians(a)) * (PLATFORM_R - 1));
                    int h = height - (random.nextInt(4) == 0 ? 1 : 0);
                    for (int y = 1; y <= h; y++) {
                        set(level, pos.set(cx + x, fy + y, cz + z), Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState());
                    }
                }
            }
            angle += span + 14 + random.nextInt(20);
        }

        // 6. колонны с балками и цепями
        int[] heights = new int[8];
        for (int k = 0; k < 8; k++) {
            double a = Math.toRadians(k * 45 + 22.5);
            int x = (int) Math.round(Math.cos(a) * 19);
            int z = (int) Math.round(Math.sin(a) * 19);
            heights[k] = 11 + random.nextInt(8);
            column(level, random, cx + x, fy, cz + z, heights[k]);
        }
        for (int k = 0; k < 8; k++) {
            int next = (k + 1) % 8;
            if (heights[k] < 12 || heights[next] < 12 || random.nextInt(4) == 0) continue;
            double a1 = Math.toRadians(k * 45 + 22.5);
            double a2 = Math.toRadians(next * 45 + 22.5);
            int x1 = (int) Math.round(Math.cos(a1) * 19), z1 = (int) Math.round(Math.sin(a1) * 19);
            int x2 = (int) Math.round(Math.cos(a2) * 19), z2 = (int) Math.round(Math.sin(a2) * 19);
            int beamY = fy + Math.min(heights[k], heights[next]) - 2;
            int steps = Math.max(Math.abs(x2 - x1), Math.abs(z2 - z1));
            for (int s = 0; s <= steps; s++) {
                int x = cx + x1 + Math.round((x2 - x1) * s / (float) steps);
                int z = cz + z1 + Math.round((z2 - z1) * s / (float) steps);
                if (random.nextInt(7) == 0 && s > 2 && s < steps - 2) continue;
                set(level, pos.set(x, beamY, z), Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState());
                if (s % 4 == 2 && random.nextBoolean()) {
                    int len = 3 + random.nextInt(4);
                    for (int c = 1; c <= len; c++) set(level, pos.set(x, beamY - c, z), Blocks.CHAIN.defaultBlockState());
                    set(level, pos.set(x, beamY - len - 1, z), Blocks.LANTERN.defaultBlockState().setValue(LanternBlock.HANGING, true));
                }
            }
        }

        // 6b. кузнечный помост на западном мосту, ворота-арка и сама кузница
        for (int dx = FORGE_DX - 3; dx <= FORGE_DX + 2; dx++) {
            for (int dz = -3; dz <= 3; dz++) {
                boolean border = dx == FORGE_DX - 3 || dx == FORGE_DX + 2 || Math.abs(dz) == 3;
                set(level, pos.set(cx + dx, fy, cz + dz), border ? Blocks.CHISELED_POLISHED_BLACKSTONE.defaultBlockState()
                        : Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState());
                set(level, pos.set(cx + dx, fy - 1, cz + dz), Blocks.BLACKSTONE.defaultBlockState());
                set(level, pos.set(cx + dx, fy - 2, cz + dz), Blocks.BLACKSTONE.defaultBlockState());
                for (int y = 1; y <= 4; y++) set(level, pos.set(cx + dx, fy + y, cz + dz), Blocks.AIR.defaultBlockState());
            }
        }
        for (int zs = -1; zs <= 1; zs += 2) {
            for (int a = 0; a < 2; a++) {
                for (int b = 0; b < 2; b++) {
                    int x = cx + ARCH_DX + a;
                    int z = cz + zs * (3 + b);
                    for (int y = 1; y <= ARCH_H; y++) {
                        set(level, pos.set(x, fy + y, z), y % 4 == 0 ? Blocks.CHISELED_POLISHED_BLACKSTONE.defaultBlockState()
                                : Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState());
                    }
                }
            }
        }
        for (int dz = -4; dz <= 4; dz++) {
            for (int a = 0; a < 2; a++) {
                set(level, pos.set(cx + ARCH_DX + a, fy + ARCH_H + 1, cz + dz), Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState());
            }
        }
        for (int dz = -1; dz <= 1; dz += 2) {
            for (int c = 1; c <= 3; c++) set(level, pos.set(cx + ARCH_DX, fy + ARCH_H - c + 1, cz + dz * 2), Blocks.CHAIN.defaultBlockState());
        }
        dev.echoes.ArchitectForgeBlock.form(level, new BlockPos(cx + FORGE_DX, fy + 1, cz), net.minecraft.core.Direction.EAST);
        for (int zs = -1; zs <= 1; zs += 2) {
            set(level, pos.set(cx + FORGE_DX - 2, fy + 1, cz + zs * 2), Blocks.POLISHED_BLACKSTONE_BRICK_WALL.defaultBlockState());
            set(level, pos.set(cx + FORGE_DX - 2, fy + 2, cz + zs * 2), Blocks.LANTERN.defaultBlockState());
        }

        // 6c. грузы на цепях стоят на арене с самого начала (с ними можно говорить; работают во 2 фазе боя)
        for (int i = 0; i < 4; i++) {
            double a = Math.PI / 4 + i * Math.PI / 2;
            dev.echoes.HangingLoad load = EchoesMod.HANGING_LOAD.create(level.getLevel());
            if (load == null) continue;
            load.setPos(cx + 0.5 + Math.cos(a) * 14, fy + 1, cz + 0.5 + Math.sin(a) * 14);
            level.getLevel().addFreshEntity(load);
        }

        // 6d. подиум-шестерня вокруг центра и лавовые каналы по осям N, E, S с решётками-переходами
        podium(level, cx, fy, cz);
        channels(level, cx, fy, cz);
        // 6e. кузнечная башня на севере: старая кузня внизу, кабинет главного кузнеца наверху
        tower(level, cx, fy, cz);

        // 7. основание под печь призыва: метка в центре и резные камни по углам
        set(level, pos.set(cx, fy, cz), Blocks.CRYING_OBSIDIAN.defaultBlockState());
        for (int sx = -2; sx <= 2; sx += 4) {
            for (int sz = -2; sz <= 2; sz += 4) {
                set(level, pos.set(cx + sx, fy, cz + sz), Blocks.CHISELED_POLISHED_BLACKSTONE.defaultBlockState());
            }
        }
    }

    /** это центральная метка арены: рядом на расстоянии 2 по диагонали стоят резные камни */
    public static boolean isMarker(ServerLevel level, BlockPos pos) {
        return level.getBlockState(pos).is(Blocks.CRYING_OBSIDIAN)
                && level.getBlockState(pos.offset(2, 0, 2)).is(Blocks.CHISELED_POLISHED_BLACKSTONE)
                && level.getBlockState(pos.offset(-2, 0, -2)).is(Blocks.CHISELED_POLISHED_BLACKSTONE);
    }

    private static void column(ServerLevel level, RandomSource random, int x, int fy, int z, int height) {
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        for (int y = 1; y <= height; y++) {
            for (int dx = -1; dx <= 1; dx++) {
                for (int dz = -1; dz <= 1; dz++) {
                    boolean corner = dx != 0 && dz != 0;
                    boolean top = y > height - 2;
                    if (top && random.nextInt(5) < 2) continue;
                    BlockState state;
                    if (y % 6 == 0) state = Blocks.CHISELED_POLISHED_BLACKSTONE.defaultBlockState();
                    else if (!corner && !(dx == 0 && dz == 0) && y % 6 == 3) state = Blocks.SHROOMLIGHT.defaultBlockState();
                    else if (random.nextInt(8) == 0) state = Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS.defaultBlockState();
                    else state = Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState();
                    set(level, pos.set(x + dx, fy + y, z + dz), state);
                }
            }
        }
    }

    private static BlockState rim(RandomSource random, boolean top) {
        if (top) return Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState();
        return random.nextInt(6) == 0 ? Blocks.MAGMA_BLOCK.defaultBlockState() : Blocks.BLACKSTONE.defaultBlockState();
    }

    private static BlockState floorBlock(RandomSource random, int dx, int dz, double r) {
        if (r <= 1.6) return Blocks.POLISHED_BASALT.defaultBlockState();
        if (r <= 3.6) return Blocks.POLISHED_BLACKSTONE.defaultBlockState();
        if (r >= 13.5 && r <= 15) return Blocks.POLISHED_BASALT.defaultBlockState();
        if (r >= 24.5) return random.nextInt(7) == 0 ? Blocks.GILDED_BLACKSTONE.defaultBlockState() : Blocks.POLISHED_BLACKSTONE.defaultBlockState();
        // восемь лучей из резного камня от центра к краю
        double angle = Math.atan2(dz, dx);
        double spoke = Math.abs(((Math.toDegrees(angle) % 45) + 45) % 45);
        if (r > 4.5 && (spoke < 1.4 || spoke > 43.6) && r < 24) return Blocks.CHISELED_POLISHED_BLACKSTONE.defaultBlockState();
        float roll = random.nextFloat();
        if (roll < 0.58f) return Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState();
        if (roll < 0.82f) return Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS.defaultBlockState();
        if (roll < 0.93f) return Blocks.BLACKSTONE.defaultBlockState();
        if (roll < 0.97f) return Blocks.BASALT.defaultBlockState();
        return Blocks.MAGMA_BLOCK.defaultBlockState();
    }

    /** угол близок к одной из четырёх осей (там мосты) */
    private static boolean nearAxis(double angle, double tolerance) {
        double quarter = Math.PI / 2;
        double d = Math.abs(((angle % quarter) + quarter) % quarter);
        return d < tolerance || d > quarter - tolerance;
    }


    private static void fill(ServerLevel level, int x0, int y0, int z0, int x1, int y1, int z1, BlockState state) {
        BlockPos.MutableBlockPos p = new BlockPos.MutableBlockPos();
        for (int x = Math.min(x0, x1); x <= Math.max(x0, x1); x++) {
            for (int y = Math.min(y0, y1); y <= Math.max(y0, y1); y++) {
                for (int z = Math.min(z0, z1); z <= Math.max(z0, z1); z++) set(level, p.set(x, y, z), state);
            }
        }
    }

    /** центральный диск: узор из чёрного камня, медное кольцо и двенадцать медных зубьев шестерни */
    private static void podium(ServerLevel level, int cx, int fy, int cz) {
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        BlockState copper = Blocks.WAXED_CUT_COPPER.defaultBlockState();
        for (int dx = -14; dx <= 14; dx++) {
            for (int dz = -14; dz <= 14; dz++) {
                double r = Math.sqrt(dx * dx + dz * dz);
                if (r < 3.7 || r > 13.5) continue;
                BlockState state = null;
                if (r >= 10 && r < 11.5) state = copper;
                else if (r >= 11.5) {
                    double a = Math.toDegrees(Math.atan2(dz, dx));
                    double d = Math.abs(((a % 30) + 30) % 30 - 15);
                    // зуб: узкий сектор шириной в блок-полтора на расстоянии 11.5..13.5
                    if (d > 15 - Math.toDegrees(0.95 / r)) state = copper;
                } else if (r >= 8 && r < 9) state = Blocks.CHISELED_POLISHED_BLACKSTONE.defaultBlockState();
                else if (r >= 5.5 && r < 6.3) state = copper;
                else if (r > 3.7 && r < 5.5) state = Blocks.POLISHED_BLACKSTONE.defaultBlockState();
                if (state != null) set(level, pos.set(cx + dx, fy, cz + dz), state);
            }
        }
    }

    private static void channels(ServerLevel level, int cx, int fy, int cz) {
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        int[][] dirs = {{0, -1}, {1, 0}, {0, 1}};
        for (int[] d : dirs) {
            for (int along = 14; along <= 23; along++) {
                for (int across = -1; across <= 1; across++) {
                    int x = cx + d[0] * along - d[1] * across;
                    int z = cz + d[1] * along + d[0] * across;
                    set(level, pos.set(x, fy - 1, z), Blocks.LAVA.defaultBlockState());
                    if (along == 18 || along == 19) set(level, pos.set(x, fy, z), Blocks.COPPER_GRATE.defaultBlockState());
                    else set(level, pos.set(x, fy, z), Blocks.AIR.defaultBlockState());
                }
                // кайма канала
                for (int side = -2; side <= 2; side += 4) {
                    int x = cx + d[0] * along - d[1] * side;
                    int z = cz + d[1] * along + d[0] * side;
                    set(level, pos.set(x, fy, z), Blocks.CHISELED_POLISHED_BLACKSTONE.defaultBlockState());
                }
            }
        }
    }

    private static void tower(ServerLevel level, int cx, int fy, int cz) {
        BlockState brick = Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState();
        BlockState chisel = Blocks.CHISELED_POLISHED_BLACKSTONE.defaultBlockState();
        BlockState air = Blocks.AIR.defaultBlockState();
        BlockState black = Blocks.BLACKSTONE.defaultBlockState();
        final int x0 = cx - 6, x1 = cx + 6, zb = cz - 33, zf = cz - 24;   // зб: задняя стена, зф: фасад на арену
        // фундамент до дна ямы, внутри полы
        fill(level, x0, fy - 8, zb, x1, fy - 1, zf, black);
        fill(level, x0, fy, zb, x1, fy, zf, brick);
        // стены двух этажей и крыша
        fill(level, x0, fy + 1, zb, x1, fy + 17, zf, brick);
        fill(level, x0 + 1, fy + 1, zb + 1, x1 - 1, fy + 17, zf - 1, air);
        fill(level, x0, fy + 9, zb, x1, fy + 9, zf, brick);          // перекрытие между этажами
        fill(level, x0 + 1, fy + 9, zb + 1, x1 - 1, fy + 9, zf - 1, brick);
        fill(level, x0 - 1, fy + 18, zb - 1, x1 + 1, fy + 18, zf + 1, black);   // крыша
        // пояса и угловые столбы из резного камня
        for (int y = fy + 1; y <= fy + 17; y += 4) {
            fill(level, x0, y, zb, x1, y, zb, chisel);
            fill(level, x0, y, zf, x1, y, zf, chisel);
            fill(level, x0, y, zb, x0, y, zf, chisel);
            fill(level, x1, y, zb, x1, y, zf, chisel);
        }
        for (int[] c : new int[][]{{x0, zb}, {x1, zb}, {x0, zf}, {x1, zf}}) fill(level, c[0], fy + 1, c[1], c[0], fy + 18, c[1], chisel);
        // вход на 1 этаж и окно кабинета на 2 этаже (фасад смотрит на арену)
        fill(level, cx - 1, fy + 1, zf, cx + 1, fy + 3, zf, air);
        fill(level, cx - 3, fy + 11, zf, cx + 3, fy + 15, zf, air);
        fill(level, cx - 3, fy + 10, zf, cx + 3, fy + 10, zf, Blocks.POLISHED_BLACKSTONE_BRICK_WALL.defaultBlockState());
        for (int dx = -4; dx <= 4; dx += 4) set(level, new BlockPos(cx + dx, fy + 6, zf), Blocks.SHROOMLIGHT.defaultBlockState());
        // лестница на 2 этаж внутри: лаз в перекрытии
        for (int y = fy + 1; y <= fy + 9; y++) {
            set(level, new BlockPos(x0 + 1, y, zb + 1), Blocks.LADDER.defaultBlockState()
                    .setValue(net.minecraft.world.level.block.LadderBlock.FACING, net.minecraft.core.Direction.SOUTH));
        }
        set(level, new BlockPos(x0 + 1, fy + 9, zb + 1), Blocks.LADDER.defaultBlockState()
                .setValue(net.minecraft.world.level.block.LadderBlock.FACING, net.minecraft.core.Direction.SOUTH));

        // 1 этаж: старая кузня
        net.minecraft.core.Direction south = net.minecraft.core.Direction.SOUTH;
        set(level, new BlockPos(cx - 3, fy + 1, zb + 1), Blocks.BLAST_FURNACE.defaultBlockState()
                .setValue(net.minecraft.world.level.block.BlastFurnaceBlock.FACING, south));
        set(level, new BlockPos(cx - 1, fy + 1, zb + 1), Blocks.BLAST_FURNACE.defaultBlockState()
                .setValue(net.minecraft.world.level.block.BlastFurnaceBlock.FACING, south));
        set(level, new BlockPos(cx + 3, fy + 1, cz - 29), Blocks.ANVIL.defaultBlockState());
        set(level, new BlockPos(cx + 4, fy + 1, zb + 1), Blocks.LAVA_CAULDRON.defaultBlockState());
        set(level, new BlockPos(cx + 4, fy + 1, zb + 2), Blocks.SMITHING_TABLE.defaultBlockState());
        set(level, new BlockPos(cx - 4, fy + 1, zf - 1), Blocks.BARREL.defaultBlockState());
        set(level, new BlockPos(cx + 4, fy + 1, zf - 1), Blocks.BARREL.defaultBlockState());
        set(level, new BlockPos(cx, fy + 8, cz - 28), Blocks.CHAIN.defaultBlockState());
        set(level, new BlockPos(cx, fy + 7, cz - 28), Blocks.LANTERN.defaultBlockState().setValue(LanternBlock.HANGING, true));

        // 2 этаж: кабинет главного кузнеца
        int fl = fy + 10;
        fill(level, x0 + 1, fl, zb + 1, x1 - 1, fl + 2, zb + 1, Blocks.BOOKSHELF.defaultBlockState());   // задняя стена в книгах
        fill(level, x0 + 1, fl, zb + 2, x0 + 1, fl + 1, zf - 2, Blocks.BOOKSHELF.defaultBlockState());
        fill(level, x1 - 1, fl, zb + 2, x1 - 1, fl + 1, zf - 2, Blocks.BOOKSHELF.defaultBlockState());
        fill(level, cx - 3, fl, zb + 1, cx - 2, fl, zb + 1, Blocks.BARREL.defaultBlockState());
        set(level, new BlockPos(x0 + 1, fl, zb + 1), air);
        set(level, new BlockPos(x0 + 1, fl + 1, zb + 1), air);
        set(level, new BlockPos(x0 + 1, fl + 2, zb + 1), air);
        set(level, new BlockPos(cx, fl, cz - 29), Blocks.SMITHING_TABLE.defaultBlockState());
        set(level, new BlockPos(cx - 2, fl, cz - 29), Blocks.ANVIL.defaultBlockState());
        set(level, new BlockPos(cx + 2, fl, cz - 29), Blocks.LECTERN.defaultBlockState()
                .setValue(net.minecraft.world.level.block.LecternBlock.FACING, south)
                .setValue(net.minecraft.world.level.block.LecternBlock.HAS_BOOK, true));
        if (level.getBlockEntity(new BlockPos(cx + 2, fl, cz - 29)) instanceof net.minecraft.world.level.block.entity.LecternBlockEntity lectern) {
            lectern.setBook(diary());
        }
        set(level, new BlockPos(cx + 3, fl + 1, cz - 29), Blocks.CANDLE.defaultBlockState());
        set(level, new BlockPos(cx, fl + 1, cz - 29), Blocks.LANTERN.defaultBlockState());
        for (int dx = -3; dx <= 3; dx += 3) {
            set(level, new BlockPos(cx + dx, fl + 7, cz - 28), Blocks.CHAIN.defaultBlockState());
            set(level, new BlockPos(cx + dx, fl + 6, cz - 28), Blocks.LANTERN.defaultBlockState().setValue(LanternBlock.HANGING, true));
        }
        // кольцо для хука над окном
        set(level, new BlockPos(cx, fy + 17, zf + 1), Blocks.CHAIN.defaultBlockState());
        set(level, new BlockPos(cx, fy + 16, zf + 1), Blocks.CHAIN.defaultBlockState());
        set(level, new BlockPos(cx, fy + 18, zf + 1), Blocks.CHAIN.defaultBlockState());
        // скелет главного кузнеца за столом
        net.minecraft.world.entity.monster.Skeleton smith = net.minecraft.world.entity.EntityType.SKELETON.create(level);
        if (smith != null) {
            smith.moveTo(cx + 0.5, fl, cz - 27.5, 0, 0);
            smith.setNoAi(true);
            smith.setPersistenceRequired();
            smith.setInvulnerable(true);
            smith.setSilent(true);
            smith.setCustomName(net.minecraft.network.chat.Component.literal("Главный кузнец"));
            smith.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND,
                    new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.IRON_PICKAXE));
            level.addFreshEntity(smith);
        }
    }

    /** книга на кафедре: дневник главного кузнеца */
    private static net.minecraft.world.item.ItemStack diary() {
        net.minecraft.world.item.ItemStack book = new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.WRITTEN_BOOK);
        java.util.List<net.minecraft.server.network.Filterable<net.minecraft.network.chat.Component>> pages = new java.util.ArrayList<>();
        for (String text : new String[]{
                "Дневник главного кузнеца\n\nЯ сложил этот горн своими руками. Лавы здесь хватит на века, а вот людей не хватило.",
                "Я назвал его Архитектором. Он должен был строить, а не ломать. Его сердце я зажёг сам и сам же не смог потушить.",
                "Если ты читаешь это, то он ещё стоит там внизу. Не трогай грузы на цепях, пока не придёт время: они были выкованы ему на погибель.",
                "Моя кузница твоя. Только торопись: когда сердце расколется, всё здесь обвалится."}) {
            pages.add(net.minecraft.server.network.Filterable.passThrough(net.minecraft.network.chat.Component.literal(text)));
        }
        book.set(net.minecraft.core.component.DataComponents.WRITTEN_BOOK_CONTENT,
                new net.minecraft.world.item.component.WrittenBookContent(
                        net.minecraft.server.network.Filterable.passThrough("Дневник кузнеца"), "Главный кузнец", 0, pages, true));
        return book;
    }

    private static void set(ServerLevel level, BlockPos pos, BlockState state) {
        level.setBlock(pos, state, FLAGS);
    }
}
