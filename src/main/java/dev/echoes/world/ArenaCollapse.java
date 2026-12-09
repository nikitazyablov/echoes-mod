package dev.echoes.world;

import dev.echoes.EchoesMod;
import dev.echoes.ForgeHeartBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

/**
 * Смерть Архитектора: сердце кузни раскалывается, и от центра наружу идёт волна обрушения. Остаётся центральный островок
 * и западная дорога с кузницей: по ней можно уйти, а на кузнице успеть поработать.
 */
public final class ArenaCollapse implements ServerTasks.Task {
    private static final int BUILDUP = 70;
    private static final int DURATION = 20 * 75;
    private static final double R0 = 4.6;
    private static final int FLAGS = Block.UPDATE_CLIENTS | Block.UPDATE_SUPPRESS_DROPS;

    private final ServerLevel level;
    private final BlockPos center;
    private final RandomSource random = RandomSource.create();
    private int age;

    private ArenaCollapse(ServerLevel level, BlockPos center) {
        this.level = level;
        this.center = center;
    }

    /** найти живое сердце рядом с точкой (на случай, если босс не помнит, откуда вышел) */
    public static BlockPos findHeart(ServerLevel level, BlockPos near) {
        for (int dx = -8; dx <= 8; dx++) {
            for (int dz = -8; dz <= 8; dz++) {
                for (int dy = -4; dy <= 2; dy++) {
                    BlockPos p = near.offset(dx, dy, dz);
                    BlockState s = level.getBlockState(p);
                    if (s.is(EchoesMod.FORGE_HEART) && s.getValue(ForgeHeartBlock.STAGE) == 1) return p;
                }
            }
        }
        return null;
    }

    public static void start(ServerLevel level, BlockPos heart) {
        BlockState state = level.getBlockState(heart);
        if (!state.is(EchoesMod.FORGE_HEART)) return;
        level.setBlock(heart, state.setValue(ForgeHeartBlock.STAGE, 2), 3);
        level.sendParticles(ParticleTypes.EXPLOSION_EMITTER, heart.getX() + 0.5, heart.getY() + 1, heart.getZ() + 0.5, 1, 0, 0, 0, 0);
        level.sendParticles(ParticleTypes.LAVA, heart.getX() + 0.5, heart.getY() + 1, heart.getZ() + 0.5, 50, 1.2, 0.6, 1.2, 0);
        level.playSound(null, heart, SoundEvents.DRAGON_FIREBALL_EXPLODE, SoundSource.BLOCKS, 6.0f, 0.5f);
        tell(level, heart, "Сердце кузни раскололось! Кузня рушится. Уходите по западному мосту: там стоит Кузница Архитектора.");
        ServerTasks.add(new ArenaCollapse(level, heart));
    }

    private static void tell(ServerLevel level, BlockPos at, String text) {
        for (ServerPlayer p : level.getPlayers(pl -> pl.blockPosition().closerThan(at, 90))) {
            p.displayClientMessage(Component.literal(text), false);
        }
    }

    /** эта колонна не рушится: центральный островок и западная дорога с помостом и аркой */
    private boolean safe(int dx, int dz) {
        if (dx * dx + dz * dz <= R0 * R0) return true;
        return dx <= -4 && Math.abs(dz) <= 4;
    }

    @Override
    public boolean tick() {
        age++;
        double cx = center.getX() + 0.5, cz = center.getZ() + 0.5, cy = center.getY();
        if (age <= BUILDUP) {
            if (age % 4 == 0) {
                for (int i = 0; i < 6; i++) {
                    double a = random.nextDouble() * Math.PI * 2, d = 2 + random.nextDouble() * 10;
                    level.sendParticles(ParticleTypes.FLAME, cx + Math.cos(a) * d, cy + 1.1, cz + Math.sin(a) * d, 2, 0.1, 0.2, 0.1, 0.03);
                    level.sendParticles(ParticleTypes.LARGE_SMOKE, cx + Math.cos(a) * d, cy + 1.2, cz + Math.sin(a) * d, 1, 0.1, 0.2, 0.1, 0.02);
                }
            }
            if (age % 20 == 1) level.playSound(null, center, SoundEvents.WARDEN_HEARTBEAT, SoundSource.BLOCKS, 6.0f, 0.5f);
            return true;
        }
        double radius = Mth.lerp(Math.min(1.0, (age - BUILDUP) / (double) DURATION), R0, FoundryArena.PIT_R + 2);
        if (age % 2 == 0) {
            for (int i = 0; i < 70; i++) {
                double a = random.nextDouble() * Math.PI * 2;
                double d = radius + random.nextDouble() * 8;
                if (d > FoundryArena.PIT_R + 1) continue;
                int dx = (int) Math.round(Math.cos(a) * d), dz = (int) Math.round(Math.sin(a) * d);
                if (safe(dx, dz)) continue;
                crumble(center.getX() + dx, center.getZ() + dz, (dx * 31 + dz * 17) % 11 == 0);
            }
        }
        if (age % 12 == 0) {
            double a = random.nextDouble() * Math.PI * 2;
            level.playSound(null, cx + Math.cos(a) * radius, cy, cz + Math.sin(a) * radius, SoundEvents.DRAGON_FIREBALL_EXPLODE,
                    SoundSource.BLOCKS, 4.0f, 0.55f);
        }
        if (age % 3 == 0) {
            double a = random.nextDouble() * Math.PI * 2;
            level.sendParticles(ParticleTypes.LAVA, cx + Math.cos(a) * radius, cy + 0.5, cz + Math.sin(a) * radius, 4, 1.5, 0.3, 1.5, 0);
        }
        if (age - BUILDUP >= DURATION + 20) {
            tell(level, center, "Кузня обрушилась. Остался только западный мост.");
            return false;
        }
        return true;
    }

    /** колонна: снести всё от дна платформы до верха колонн; stone: оставить плиты платформы (островок-ступенька) */
    private void crumble(int x, int z, boolean stone) {
        int fy = center.getY();
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        boolean any = false;
        for (int y = fy + 30; y >= fy - 2; y--) {
            if (stone && y <= fy) break;
            BlockState s = level.getBlockState(pos.set(x, y, z));
            if (s.isAir() || !s.getFluidState().isEmpty() || s.is(Blocks.BEDROCK)) continue;
            level.setBlock(pos, Blocks.AIR.defaultBlockState(), FLAGS);
            if (!any && y >= fy - 1) {
                level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, s), x + 0.5, y + 0.5, z + 0.5, 6, 0.4, 0.4, 0.4, 0.1);
            }
            any = true;
        }
        if (any && random.nextInt(4) == 0) level.sendParticles(ParticleTypes.LAVA, x + 0.5, fy + 0.5, z + 0.5, 2, 0.3, 0.2, 0.3, 0);
    }
}
