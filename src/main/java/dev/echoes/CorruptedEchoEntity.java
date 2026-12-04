package dev.echoes;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.RangedWeaponItem;
import net.minecraft.particle.BlockStateParticleEffect;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.entity.boss.ServerBossBar;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.Heightmap;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import org.joml.Vector3f;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public class CorruptedEchoEntity extends HostileEntity {
    public static final int IDLE = 0, TELEGRAPH = 1, BEAM = 2, SLAM = 3, VOLLEY = 4, STUNNED = 5,
            TAIL = 6, DIVE = 7, ROAR = 8, RAIN = 9, VORTEX = 10;

    private static final TrackedData<Integer> STATE =
            DataTracker.registerData(CorruptedEchoEntity.class, TrackedDataHandlerRegistry.INTEGER);
    private static final ParticleEffect PURPLE = new DustParticleEffect(new Vector3f(0.6f, 0.1f, 1.0f), 1.6f);
    private static final ParticleEffect RAGE = new DustParticleEffect(new Vector3f(1.0f, 0.1f, 0.25f), 1.8f);
    private static final ParticleEffect CYAN = new DustParticleEffect(new Vector3f(0.1f, 0.9f, 0.9f), 1.2f);

    private static final TrackedData<Integer> NEXT =
            DataTracker.registerData(CorruptedEchoEntity.class, TrackedDataHandlerRegistry.INTEGER);
    private static final TrackedData<Float> BEAM_PITCH =
            DataTracker.registerData(CorruptedEchoEntity.class, TrackedDataHandlerRegistry.FLOAT);
    public static final int POSES = 22; // 0..10 состояния, 11..21 замахи перед атаками

    // только на клиенте: веса поз для плавных переходов
    private final float[] pose = new float[POSES];
    private final float[] prevPose = new float[POSES];
    private int poseKey;
    private int poseAge;

    private final ServerBossBar bossBar =
            new ServerBossBar(getDisplayName(), BossBar.Color.PURPLE, BossBar.Style.NOTCHED_10);
    private final ArrayDeque<Sample> history = new ArrayDeque<>();
    private final List<Shard> shards = new ArrayList<>();
    private int timer = 60;
    private int nextAttack = BEAM;
    private int attackIndex = 0;
    private int phase = 1;
    private int echoCooldown = 260;
    private int echoTimer = 0;
    private Vec3d echoPos;
    private Vec3d aim = Vec3d.ZERO;
    private int tailCooldown = 0;
    private Vec3d diveDir = Vec3d.ZERO;
    private final Set<UUID> diveHit = new HashSet<>();
    private Vec3d roarCenter;
    private double roarRadius;
    private final Set<UUID> roarHit = new HashSet<>();
    private final List<Vec3d> rainSpots = new ArrayList<>();
    private int rainTimer = 0;
    private BlockPos home;
    private final List<BlockPos> resonators = new ArrayList<>();

    private record Sample(Vec3d pos, boolean swing, boolean shot) {
    }

    private static final class Broken {
        final BlockState original;
        final BlockState placed;
        int ticks;

        Broken(BlockState original, BlockState placed, int ticks) {
            this.original = original;
            this.placed = placed;
            this.ticks = ticks;
        }
    }

    private static final int ECHO_SWING = 0, ECHO_SHOT = 1, ECHO_DASH = 2;
    private final Map<BlockPos, Broken> broken = new HashMap<>();
    private boolean arena;
    private final List<BlockPos> spikeSpots = new ArrayList<>();
    private int spikeTimer;
    private int echoKind;
    private Vec3d echoEnd;

    private static final class Shard {
        Vec3d pos;
        Vec3d velocity;
        int life = 80;

        Shard(Vec3d pos, Vec3d velocity) {
            this.pos = pos;
            this.velocity = velocity;
        }
    }

    public CorruptedEchoEntity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
        setNoGravity(true);
        setPersistent();
        experiencePoints = 500;
        ignoreCameraFrustum = true; // крылья намного шире хитбокса
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 800)
                .add(EntityAttributes.GENERIC_ARMOR, 8)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 12)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 64)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 1.0);
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        super.initDataTracker(builder);
        builder.add(STATE, IDLE);
        builder.add(NEXT, BEAM);
        builder.add(BEAM_PITCH, 0f);
    }

    public int getAttackState() {
        return dataTracker.get(STATE);
    }

    private void setState(int state, int ticks) {
        dataTracker.set(STATE, state);
        timer = ticks;
    }

    @Override
    public void tick() {
        super.tick();
        // корпус и голова строго по курсу, иначе пасть на экране уезжает в сторону от луча
        bodyYaw = getYaw();
        headYaw = getYaw();
        if (!getWorld().isClient) return;
        int state = getAttackState();
        int key = state == TELEGRAPH ? 11 + dataTracker.get(NEXT) : state;
        if (key != poseKey) {
            poseKey = key;
            poseAge = 0;
        } else {
            poseAge++;
        }
        // удары срабатывают резко, всё остальное перетекает мягко
        float speed = key == SLAM || key == TAIL || key == DIVE || key == ROAR ? 0.4f : 0.16f;
        for (int i = 0; i < POSES; i++) {
            prevPose[i] = pose[i];
            pose[i] += ((i == key ? 1 : 0) - pose[i]) * speed;
        }
    }

    public float pose(int key, float tickDelta) {
        return prevPose[key] + (pose[key] - prevPose[key]) * tickDelta;
    }

    public float poseAge(float tickDelta) {
        return poseAge + tickDelta;
    }

    @Override
    protected void initGoals() {
        targetSelector.add(1, new ActiveTargetGoal<>(this, PlayerEntity.class, false));
    }

    @Override
    protected void mobTick() {
        super.mobTick();
        ServerWorld world = (ServerWorld) getWorld();
        bossBar.setPercent(getHealth() / getMaxHealth());
        bossBar.setName(getDisplayName().copy()
                .append("  " + (int) Math.ceil(getHealth()) + "/" + (int) getMaxHealth() + " HP"));

        if (home == null) home = getBlockPos();
        tickSingularity(world);
        tickResonators(world);

        int newPhase = getHealth() > 500 ? 1 : getHealth() > 250 ? 2 : 3;
        if (newPhase > phase) {
            if (phase == 1) placeResonators(world);
            phase = newPhase;
            clearAttacks();
            echoTimer = 0;
            setState(STUNNED, 60);
            playSound(SoundEvents.ENTITY_ENDER_DRAGON_GROWL, 3.0f, 0.6f);
            if (phase == 3) {
                playSound(SoundEvents.ENTITY_ENDER_DRAGON_GROWL, 4.0f, 1.2f);
                for (PlayerEntity p : world.getPlayers()) {
                    if (p.squaredDistanceTo(this) < 64 * 64) {
                        p.sendMessage(Text.translatable("message.echoes.rage"), true);
                    }
                }
            }
        }

        tickShards(world);
        tickBroken(world);
        tickSpikes(world);
        if (phase == 3) {
            world.spawnParticles(RAGE, getX(), getY() + 2.5, getZ(), 3, 1.8, 1.2, 1.8, 0);
        }
        tickRoar(world);
        tickRain(world);
        if (tailCooldown > 0) tailCooldown--;
        Vec3d back = getPos().subtract(forward().multiply(3));
        world.spawnParticles(PURPLE, back.x, back.y + 2, back.z, 1, 1.5, 1.0, 1.5, 0);
        if (age % 4 == 0) {
            world.spawnParticles(ParticleTypes.REVERSE_PORTAL, getX(), getY() + 0.5, getZ(), 3, 1.5, 0.3, 1.5, 0.02);
        }

        if (getAttackState() == STUNNED) {
            setVelocity(0, -0.05, 0);
            world.spawnParticles(ParticleTypes.SMOKE, getX(), getY() + 3, getZ(), 5, 0.4, 0.3, 0.4, 0.01);
            if (--timer <= 0) setState(IDLE, 40);
            return;
        }

        var target = getTarget();
        if (target == null || !target.isAlive()) {
            setVelocity(getVelocity().multiply(0.8));
            history.clear();
            clearAttacks();
            echoTimer = 0;
            setState(IDLE, 40);
            return;
        }

        // во время пикирования курс не меняется, поэтому можно отскочить вбок
        boolean locked = getAttackState() == DIVE || (getAttackState() == TELEGRAPH && nextAttack == DIVE);
        if (!locked) {
            // во время луча разворачиваемся за самим лучом, а не за игроком
            face((getAttackState() == BEAM ? aim : target.getPos()).subtract(getPos()));
        } else {
            face(diveDir);
        }
        tickEcho(world, target);

        switch (getAttackState()) {
            case IDLE -> {
                // держится на расстоянии около 8 блоков и чуть выше цели
                Vec3d away = getPos().subtract(target.getPos()).multiply(1, 0, 1).normalize();
                Vec3d goal = target.getPos().add(away.multiply(11)).add(0, 1, 0);
                Vec3d move = goal.subtract(getPos());
                Vec3d wantedVelocity = move.length() > 1
                        ? move.normalize().multiply((0.12 + phase * 0.05) * Math.min(1, move.length() / 4))
                        : Vec3d.ZERO;
                setVelocity(getVelocity().add(wantedVelocity.subtract(getVelocity()).multiply(0.12)));
                boolean close = Math.hypot(target.getX() - getX(), target.getZ() - getZ()) < 6;
                if (close && tailCooldown == 0) {
                    // подошёл вплотную: удар хвостом вне очереди
                    tailCooldown = phase == 3 ? 60 : 100;
                    telegraph(TAIL, getPos());
                } else if (--timer <= 0) {
                    int[] order = switch (phase) {
                        case 1 -> new int[]{BEAM, SLAM};
                        case 2 -> new int[]{DIVE, BEAM, ROAR, VOLLEY, SLAM};
                        default -> new int[]{RAIN, DIVE, VORTEX, BEAM, ROAR, VOLLEY, SLAM};
                    };
                    telegraph(order[attackIndex++ % order.length], target.getPos());
                    if (nextAttack == DIVE) {
                        diveDir = aim.subtract(getPos()).normalize();
                    }
                }
            }
            case TELEGRAPH -> {
                setVelocity(getVelocity().multiply(0.8));
                warn(world);
                if (--timer <= 0) startAttack(world, target.getEyePos(), target.getY());
            }
            case BEAM -> {
                setVelocity(Vec3d.ZERO);
                beam(world, target.getPos().add(0, 1, 0));
                if (--timer <= 0) cooldown();
            }
            case DIVE -> tickDive(world);
            case VORTEX -> {
                setVelocity(Vec3d.ZERO);
                tickVortex(world);
                if (--timer <= 0) {
                    world.spawnParticles(ParticleTypes.EXPLOSION_EMITTER, aim.x, aim.y + 1, aim.z, 1, 0, 0, 0, 0);
                    playSound(SoundEvents.ENTITY_WITHER_BREAK_BLOCK, 3.0f, 0.5f);
                    hurtAround(world, aim, 4.5, 16);
                    cooldown();
                }
            }
            default -> {
                setVelocity(Vec3d.ZERO);
                if (--timer <= 0) cooldown();
            }
        }
    }

    private void face(Vec3d dir) {
        float wanted = (float) Math.toDegrees(Math.atan2(-dir.x, dir.z));
        setYaw(getYaw() + MathHelper.clamp(MathHelper.wrapDegrees(wanted - getYaw()), -9f, 9f));
        setBodyYaw(getYaw());
        setHeadYaw(getYaw());
    }

    private void telegraph(int attack, Vec3d at) {
        nextAttack = attack;
        dataTracker.set(NEXT, attack);
        aim = at;
        setState(TELEGRAPH, attack == TAIL ? 14 : phase == 3 ? 17 : 24);
        playSound(SoundEvents.ENTITY_WARDEN_SONIC_CHARGE, 3.0f, attack == ROAR ? 0.5f : 0.9f);
    }

    private void warn(ServerWorld world) {
        switch (nextAttack) {
            case SLAM -> ring(world, aim, 4);
            case TAIL -> ring(world, getPos(), 7);
            case VORTEX -> ring(world, aim, 4.5);
            case DIVE -> {
                for (double d = 2; d < 24; d += 1) {
                    Vec3d p = getPos().add(diveDir.multiply(d));
                    world.spawnParticles(CYAN, p.x, p.y + 0.5, p.z, 1, 0, 0, 0, 0);
                }
            }
            case ROAR -> world.spawnParticles(ParticleTypes.REVERSE_PORTAL, getX(), getY() + 3, getZ(), 20, 1, 1, 1, 0.1);
            default -> ring(world, aim, 1.5);
        }
    }

    private void startAttack(ServerWorld world, Vec3d targetEyes, double groundY) {
        int duration = switch (nextAttack) {
            case BEAM -> 50;
            case DIVE -> 22;
            case ROAR -> 30;
            case RAIN -> 40;
            case VORTEX -> 60;
            default -> 15;
        };
        setState(nextAttack, duration);
        switch (nextAttack) {
            case SLAM -> slam(world);
            case VOLLEY -> volley(targetEyes);
            case TAIL -> {
                playSound(SoundEvents.ENTITY_PLAYER_ATTACK_SWEEP, 3.0f, 0.5f);
                world.spawnParticles(ParticleTypes.SWEEP_ATTACK, getX(), getY() + 1, getZ(), 30, 3.5, 0.5, 3.5, 0);
                shockwave(world, getPos(), 7, 10, 1.4);
            }
            case DIVE -> {
                diveHit.clear();
                playSound(SoundEvents.ENTITY_ENDER_DRAGON_GROWL, 3.0f, 1.3f);
            }
            case ROAR -> {
                roarCenter = new Vec3d(getX(), groundY, getZ());
                roarRadius = 1;
                roarHit.clear();
                playSound(SoundEvents.ENTITY_ENDER_DRAGON_GROWL, 4.0f, 0.5f);
            }
            case RAIN -> {
                rainSpots.clear();
                rainSpots.add(new Vec3d(aim.x, groundY, aim.z));
                for (int i = 0; i < 9; i++) {
                    rainSpots.add(new Vec3d(aim.x + random.nextDouble() * 16 - 8, groundY,
                            aim.z + random.nextDouble() * 16 - 8));
                }
                rainTimer = 30;
            }
            default -> { }
        }
    }

    // удар по всем вокруг с отбрасыванием от центра
    private void shockwave(ServerWorld world, Vec3d center, double radius, float amount, double push) {
        for (PlayerEntity p : world.getEntitiesByClass(PlayerEntity.class,
                Box.of(center, radius * 2, 8, radius * 2), PlayerEntity::isAlive)) {
            Vec3d away = p.getPos().subtract(center).multiply(1, 0, 1);
            if (away.length() <= radius && p.damage(getDamageSources().mobAttack(this), amount)) {
                Vec3d v = away.normalize().multiply(push);
                p.addVelocity(v.x, 0.5, v.z);
                p.velocityModified = true;
            }
        }
    }

    private void tickDive(ServerWorld world) {
        setVelocity(diveDir.multiply(1.1));
        world.spawnParticles(PURPLE, getX(), getY() + 2, getZ(), 20, 1.2, 1.0, 1.2, 0);
        for (PlayerEntity p : world.getEntitiesByClass(PlayerEntity.class,
                getBoundingBox().expand(1.2), PlayerEntity::isAlive)) {
            if (diveHit.add(p.getUuid()) && p.damage(getDamageSources().mobAttack(this), 15)) {
                p.addVelocity(diveDir.x, 0.6, diveDir.z);
                p.velocityModified = true;
            }
        }
        timer--;
        if (timer < 18 && horizontalCollision) {
            // врезался в стену: оглушён
            setVelocity(Vec3d.ZERO);
            playSound(SoundEvents.ENTITY_WITHER_BREAK_BLOCK, 3.0f, 0.8f);
            setState(STUNNED, 60);
        } else if (timer <= 0) {
            setVelocity(Vec3d.ZERO);
            cooldown();
        }
    }

    // кольцо рёва: его надо перепрыгнуть
    private void tickRoar(ServerWorld world) {
        if (roarCenter == null) return;
        roarRadius += 0.55;
        int points = (int) (roarRadius * 8);
        for (int i = 0; i < points; i++) {
            double a = Math.PI * 2 * i / points;
            world.spawnParticles(PURPLE, roarCenter.x + Math.cos(a) * roarRadius, roarCenter.y + 0.2,
                    roarCenter.z + Math.sin(a) * roarRadius, 1, 0, 0, 0, 0);
        }
        for (PlayerEntity p : world.getEntitiesByClass(PlayerEntity.class,
                Box.of(roarCenter, roarRadius * 2 + 2, 6, roarRadius * 2 + 2), PlayerEntity::isAlive)) {
            double distance = Math.hypot(p.getX() - roarCenter.x, p.getZ() - roarCenter.z);
            if (Math.abs(distance - roarRadius) < 0.6 && p.isOnGround() && roarHit.add(p.getUuid())
                    && p.damage(getDamageSources().indirectMagic(this, this), 10)) {
                p.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, 80));
            }
        }
        if (roarRadius > 20) roarCenter = null;
    }

    private void tickRain(ServerWorld world) {
        if (rainTimer <= 0) return;
        rainTimer--;
        for (Vec3d spot : rainSpots) {
            if (rainTimer > 0) {
                ring(world, spot, 2);
                world.spawnParticles(CYAN, spot.x, spot.y + rainTimer * 0.5, spot.z, 6, 0.15, 0.4, 0.15, 0);
            } else {
                world.spawnParticles(ParticleTypes.EXPLOSION, spot.x, spot.y + 0.5, spot.z, 2, 0.5, 0.2, 0.5, 0);
                world.spawnParticles(CYAN, spot.x, spot.y + 0.5, spot.z, 40, 1, 0.5, 1, 0);
                hurtAround(world, spot, 2, 12);
            }
        }
        if (rainTimer == 0) {
            playSound(SoundEvents.BLOCK_AMETHYST_BLOCK_BREAK, 3.0f, 0.5f);
            rainSpots.clear();
        }
    }

    private void tickVortex(ServerWorld world) {
        for (int i = 0; i < 30; i++) {
            double r = 0.5 + random.nextDouble() * 6;
            double a = r * 1.5 + age * 0.3 + (i % 3) * Math.PI * 2 / 3;
            world.spawnParticles(PURPLE, aim.x + Math.cos(a) * r, aim.y + 1.5 - r * 0.15,
                    aim.z + Math.sin(a) * r, 1, 0, 0, 0, 0);
        }
        if (timer % 3 != 0) return;
        for (PlayerEntity p : world.getEntitiesByClass(PlayerEntity.class,
                Box.of(aim, 28, 12, 28), PlayerEntity::isAlive)) {
            Vec3d pull = aim.subtract(p.getPos()).multiply(1, 0, 1);
            if (!p.isCreative() && !p.isSpectator() && pull.length() > 1 && pull.length() < 14) {
                Vec3d v = pull.normalize().multiply(0.22);
                p.setVelocity(v.x, p.isOnGround() ? 0.05 : -0.2, v.z);
                p.velocityModified = true;
            }
        }
    }

    private void clearAttacks() {
        shards.clear();
        rainSpots.clear();
        rainTimer = 0;
        spikeSpots.clear();
        spikeTimer = 0;
        roarCenter = null;
        echoTimer = 0;
        attackIndex = 0;
    }

    private void cooldown() {
        int last = getAttackState();
        boolean heavy = phase == 3 && (last == DIVE || last == VORTEX || last == RAIN);
        int pause = phase == 3 ? (heavy ? 35 : 14) : 70 - phase * 12;
        setState(IDLE, pause);
    }

    private void ring(ServerWorld world, Vec3d center, double radius) {
        for (int i = 0; i < 24; i++) {
            double a = Math.PI * 2 * i / 24;
            world.spawnParticles(CYAN, center.x + Math.cos(a) * radius, center.y + 0.1,
                    center.z + Math.sin(a) * radius, 1, 0, 0, 0, 0);
        }
    }

    private void hurtAround(ServerWorld world, Vec3d center, double radius, float amount) {
        Box box = Box.of(center, radius * 2, radius * 2, radius * 2);
        for (PlayerEntity p : world.getEntitiesByClass(PlayerEntity.class, box, PlayerEntity::isAlive)) {
            if (p.getPos().distanceTo(center) <= radius && p.damage(getDamageSources().mobAttack(this), amount)) {
                p.addVelocity(0, 0.4, 0);
                p.velocityModified = true;
            }
        }
    }

    private void slam(ServerWorld world) {
        world.spawnParticles(ParticleTypes.EXPLOSION, aim.x, aim.y + 0.5, aim.z, 8, 2, 0.2, 2, 0);
        world.spawnParticles(PURPLE, aim.x, aim.y + 0.5, aim.z, 150, 2.5, 0.5, 2.5, 0);
        playSound(SoundEvents.ENTITY_WITHER_BREAK_BLOCK, 3.0f, 0.6f);
        hurtAround(world, aim, 4, 14);
        breakFloor(world, aim);
        planSpikes(world, aim);
    }

    private void beam(ServerWorld world, Vec3d wanted) {
        // луч догоняет цель с ограниченной скоростью, от него можно убежать
        Vec3d delta = wanted.subtract(aim);
        double speed = 0.27 + phase * 0.06;
        aim = delta.length() <= speed ? wanted : aim.add(delta.normalize().multiply(speed));

        // за спину не стреляем: слишком близкую точку отодвигаем вперёд
        Vec3d point = aim;
        if (Math.hypot(aim.x - getX(), aim.z - getZ()) < 7) {
            point = getPos().add(forward().multiply(7)).add(0, aim.y - getY(), 0);
        }
        // голова наклоняется туда же, куда бьёт луч
        Vec3d rest = point.subtract(mouth(0));
        double down = Math.atan2(-rest.y, Math.hypot(rest.x, rest.z));
        float bend = (float) MathHelper.clamp(down - 0.4, -0.6, 0.8);
        dataTracker.set(BEAM_PITCH, bend);
        Vec3d start = mouth(bend);
        Vec3d dir = point.subtract(start).normalize();
        // луч идёт ровно из головы, без бокового скоса
        Vec3d ahead = forward().multiply(Math.hypot(dir.x, dir.z));
        dir = new Vec3d(ahead.x, dir.y, ahead.z);
        Vec3d end = start.add(dir.multiply(40));
        HitResult hit = world.raycast(new RaycastContext(start, end,
                RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, this));
        double length = hit.getPos().distanceTo(start);
        for (double d = 0; d < length; d += 0.4) {
            Vec3d p = start.add(dir.multiply(d));
            double spread = Math.min(0.25, 0.05 + d * 0.05); // у пасти луч узкий
            world.spawnParticles(PURPLE, p.x, p.y, p.z, 3, spread, spread, spread, 0);
            if (random.nextInt(8) == 0) {
                world.spawnParticles(CYAN, p.x, p.y, p.z, 1, 0.5, 0.5, 0.5, 0);
            }
        }
        if (timer % 10 == 0) {
            playSound(SoundEvents.ENTITY_WARDEN_SONIC_BOOM, 1.5f, 1.4f);
            for (PlayerEntity p : world.getEntitiesByClass(PlayerEntity.class,
                    new Box(start, hit.getPos()).expand(2), PlayerEntity::isAlive)) {
                if (p.getBoundingBox().expand(0.4).raycast(start, hit.getPos()).isPresent()) {
                    p.damage(getDamageSources().indirectMagic(this, this), 6);
                }
            }
        }
    }

    private Vec3d forward() {
        float rad = getYaw() * (float) (Math.PI / 180);
        return new Vec3d(-Math.sin(rad), 0, Math.cos(rad));
    }

    public float beamPitch() {
        return dataTracker.get(BEAM_PITCH);
    }

    // Положение пасти: та же цепочка суставов и поз, что в EchoModel во время луча
    private Vec3d mouth(float headBend) {
        double[] p = {4, -14};                  // {y, z} в пикселях модели, внутри головы
        p = joint(p, 0.35 + headBend, 0, -6);   // голова
        p = joint(p, 0.25, 0, -8);              // второй сегмент шеи
        p = joint(p, -0.2, -2, -10);            // первый сегмент шеи
        p = joint(p, 0, 2, 0);                  // корпус
        return getPos().add(forward().multiply(-p[1] / 16 * 2.4)).add(0, (1.501 - p[0] / 16) * 2.4, 0);
    }

    private static double[] joint(double[] p, double angle, double y, double z) {
        double cos = Math.cos(angle), sin = Math.sin(angle);
        return new double[]{cos * p[0] - sin * p[1] + y, sin * p[0] + cos * p[1] + z};
    }

    private void volley(Vec3d targetPos) {
        Vec3d start = getPos().add(0, 3.5, 0); // осколки летят из кристаллов на спине
        Vec3d dir = targetPos.subtract(start).normalize();
        int side = 1 + phase;
        for (int i = -side; i <= side; i++) {
            shards.add(new Shard(start, dir.rotateY(i * 0.18f).multiply(0.7)));
        }
        playSound(SoundEvents.BLOCK_AMETHYST_BLOCK_BREAK, 3.0f, 0.5f);
    }

    private void tickShards(ServerWorld world) {
        Iterator<Shard> it = shards.iterator();
        while (it.hasNext()) {
            Shard s = it.next();
            Vec3d next = s.pos.add(s.velocity);
            HitResult wall = world.raycast(new RaycastContext(s.pos, next,
                    RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, this));
            boolean done = --s.life <= 0 || wall.getType() != HitResult.Type.MISS;
            for (PlayerEntity p : world.getEntitiesByClass(PlayerEntity.class,
                    new Box(s.pos, next).expand(1), PlayerEntity::isAlive)) {
                if (!done && p.getBoundingBox().expand(0.3).raycast(s.pos, next).isPresent()) {
                    boolean blocking = p.isBlocking();
                    p.damage(getDamageSources().mobAttack(this), 7);
                    if (blocking) {
                        p.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 40, 1));
                        playSound(SoundEvents.BLOCK_AMETHYST_BLOCK_BREAK, 2.0f, 2.0f);
                    }
                    done = true;
                }
            }
            for (PlayerEntity p : world.getPlayers()) {
                Vec3d toShard = next.subtract(p.getEyePos());
                if (!done && p.handSwinging && toShard.length() < 4
                        && toShard.normalize().dotProduct(p.getRotationVector()) > 0.85) {
                    done = true;
                    world.spawnParticles(ParticleTypes.CRIT, next.x, next.y, next.z, 15, 0.2, 0.2, 0.2, 0.2);
                    playSound(SoundEvents.BLOCK_AMETHYST_BLOCK_BREAK, 2.0f, 1.5f);
                }
            }
            s.pos = next;
            world.spawnParticles(CYAN, next.x, next.y, next.z, 4, 0.08, 0.08, 0.08, 0);
            if (done) it.remove();
        }
    }

    // Эхо-повтор: силуэт там, где игрок был 3 секунды назад, повторяет то, что он тогда делал
    private void tickEcho(ServerWorld world, LivingEntity target) {
        boolean shot = target.isUsingItem() && target.getActiveItem().getItem() instanceof RangedWeaponItem;
        history.addLast(new Sample(target.getPos(), target.handSwinging, shot));
        if (history.size() > 60) history.removeFirst();

        if (echoTimer > 0) {
            ParticleEffect color = echoKind == ECHO_SHOT ? CYAN : PURPLE;
            for (double y = 0; y < 2; y += 0.2) {
                world.spawnParticles(color, echoPos.x, echoPos.y + y, echoPos.z,
                        2, y > 1.5 ? 0.15 : 0.25, 0.03, y > 1.5 ? 0.15 : 0.12, 0);
            }
            if (echoKind == ECHO_DASH) line(world, echoPos, echoEnd, CYAN);
            if (--echoTimer == 0) releaseEcho(world, target);
        } else if (--echoCooldown <= 0 && history.size() >= 60) {
            List<Sample> past = new ArrayList<>(history).subList(0, 20);
            echoPos = past.get(0).pos();
            echoEnd = past.get(19).pos();
            if (past.stream().anyMatch(Sample::shot)) {
                echoKind = ECHO_SHOT;
            } else if (echoPos.distanceTo(echoEnd) > 3) {
                echoKind = ECHO_DASH;
            } else {
                echoKind = ECHO_SWING;
            }
            echoTimer = 40;
            echoCooldown = phase == 3 ? 90 : 300 - phase * 60;
            playSound(SoundEvents.ENTITY_WARDEN_SONIC_CHARGE, 2.0f, 1.8f);
        }
    }

    private void releaseEcho(ServerWorld world, LivingEntity target) {
        switch (echoKind) {
            case ECHO_SHOT -> {
                Vec3d from = echoPos.add(0, 1.5, 0);
                Vec3d dir = target.getEyePos().subtract(from).normalize();
                for (int i = -1; i <= 1; i++) {
                    shards.add(new Shard(from, dir.rotateY(i * 0.12f).multiply(0.8)));
                }
                playSound(SoundEvents.ENTITY_ARROW_SHOOT, 3.0f, 0.6f);
            }
            case ECHO_DASH -> {
                line(world, echoPos, echoEnd, PURPLE);
                int steps = (int) Math.ceil(echoPos.distanceTo(echoEnd));
                for (int i = 0; i <= steps; i++) {
                    Vec3d at = echoPos.lerp(echoEnd, (double) i / Math.max(1, steps));
                    hurtAround(world, at, 1.5, 10);
                }
                playSound(SoundEvents.ENTITY_ENDERMAN_TELEPORT, 3.0f, 0.5f);
            }
            default -> {
                world.spawnParticles(ParticleTypes.SWEEP_ATTACK, echoPos.x, echoPos.y + 1, echoPos.z, 6, 1, 0.5, 1, 0);
                playSound(SoundEvents.ENTITY_PLAYER_ATTACK_SWEEP, 3.0f, 0.5f);
                hurtAround(world, echoPos, 3, 10);
            }
        }
    }

    private void line(ServerWorld world, Vec3d from, Vec3d to, ParticleEffect effect) {
        int steps = (int) (from.distanceTo(to) * 2);
        for (int i = 0; i <= steps; i++) {
            Vec3d at = from.lerp(to, (double) i / Math.max(1, steps));
            world.spawnParticles(effect, at.x, at.y + 0.3, at.z, 1, 0, 0, 0, 0);
        }
    }

    // после удара в случайных местах лезут шипы; сначала на полу появляется предупреждение
    private void planSpikes(ServerWorld world, Vec3d center) {
        spikeSpots.clear();
        int wanted = 6 + phase * 4;
        for (int i = 0; i < wanted * 3 && spikeSpots.size() < wanted; i++) {
            BlockPos start = BlockPos.ofFloored(center.x + random.nextInt(21) - 10, center.y + 2,
                    center.z + random.nextInt(21) - 10);
            for (int down = 0; down < 6; down++) {
                BlockPos pos = start.down(down);
                if (world.getBlockState(pos).isAir()
                        && world.getBlockState(pos.down()).isSideSolidFullSquare(world, pos.down(), Direction.UP)) {
                    spikeSpots.add(pos);
                    break;
                }
            }
        }
        spikeTimer = 20;
    }

    private void tickSpikes(ServerWorld world) {
        if (spikeTimer <= 0) return;
        spikeTimer--;
        for (BlockPos pos : spikeSpots) {
            if (spikeTimer > 0) {
                world.spawnParticles(RAGE, pos.getX() + 0.5, pos.getY() + 0.1, pos.getZ() + 0.5, 2, 0.3, 0, 0.3, 0);
            } else if (world.getBlockState(pos).isAir()) {
                change(world, pos, EchoesMod.SPIKES.getDefaultState());
            }
        }
        if (spikeTimer == 0) {
            playSound(SoundEvents.BLOCK_AMETHYST_BLOCK_BREAK, 3.0f, 0.7f);
            spikeSpots.clear();
        }
    }

    // удар по арене: часть плит проваливается, часть встаёт укрытиями, потом всё возвращается
    private void breakFloor(ServerWorld world, Vec3d at) {
        if (!arena) return;
        BlockPos center = BlockPos.ofFloored(at.x, home.getY() - 1, at.z);
        for (int i = 0; i < 16; i++) {
            BlockPos floor = center.add(random.nextInt(9) - 4, 0, random.nextInt(9) - 4);
            if (i % 2 == 0) {
                change(world, floor, Blocks.AIR.getDefaultState());
            } else if (world.getBlockState(floor.up()).isAir()
                    && world.getEntitiesByClass(PlayerEntity.class, new Box(floor.up()).expand(0.5, 1, 0.5),
                    PlayerEntity::isAlive).isEmpty()) {
                change(world, floor.up(), Blocks.CRACKED_DEEPSLATE_TILES.getDefaultState());
            }
        }
    }

    private void change(ServerWorld world, BlockPos pos, BlockState state) {
        BlockState old = world.getBlockState(pos);
        if (broken.containsKey(pos) || old.hasBlockEntity() || old.getHardness(world, pos) < 0) return;
        world.spawnParticles(new BlockStateParticleEffect(ParticleTypes.BLOCK, Blocks.CRYING_OBSIDIAN.getDefaultState()),
                pos.getX() + 0.5, pos.getY() + 1, pos.getZ() + 0.5, 8, 0.3, 0.3, 0.3, 0.1);
        world.setBlockState(pos, state);
        broken.put(pos, new Broken(old, state, 160));
    }

    private void tickBroken(ServerWorld world) {
        Iterator<Map.Entry<BlockPos, Broken>> it = broken.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<BlockPos, Broken> entry = it.next();
            if (--entry.getValue().ticks <= 0) {
                restore(world, entry.getKey(), entry.getValue());
                it.remove();
            }
        }
    }

    private void restore(ServerWorld world, BlockPos pos, Broken change) {
        // если игрок сам что-то поставил на это место, не трогаем
        if (world.getBlockState(pos).equals(change.placed)) {
            world.setBlockState(pos, change.original);
        }
    }

    @Override
    public boolean damage(DamageSource source, float amount) {
        if (getAttackState() == STUNNED) amount *= 1.5f;
        if (!resonators.isEmpty() && !source.isIn(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            amount *= 0.2f; // пока целы резонаторы, босс под щитом
        }
        return super.damage(source, amount);
    }

    public void setHome(BlockPos pos) {
        home = pos;
        arena = true; // пол ломается только на своей арене
    }

    // воронка в небе над местом боя
    private void tickSingularity(ServerWorld world) {
        for (int i = 0; i < 24; i++) {
            double r = 1 + random.nextDouble() * 8;
            double a = r * 0.7 - age * 0.08 + (i % 4) * Math.PI / 2;
            world.spawnParticles(PURPLE, home.getX() + Math.cos(a) * r, home.getY() + 17 + r * 0.15,
                    home.getZ() + Math.sin(a) * r, 1, 0, 0, 0, 0);
        }
    }

    private void placeResonators(ServerWorld world) {
        int[][] offsets = {{11, 0}, {-11, 0}, {0, 11}, {0, -11}};
        for (int[] o : offsets) {
            BlockPos pos = world.getTopPosition(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, home.add(o[0], 0, o[1]));
            if (world.getBlockState(pos).isReplaceable()) {
                world.setBlockState(pos, EchoesMod.RESONATOR.getDefaultState());
                resonators.add(pos);
            }
        }
        for (PlayerEntity p : world.getPlayers()) {
            if (p.squaredDistanceTo(this) < 64 * 64) {
                p.sendMessage(Text.translatable("message.echoes.resonators"), true);
            }
        }
    }

    private void tickResonators(ServerWorld world) {
        Iterator<BlockPos> it = resonators.iterator();
        while (it.hasNext()) {
            BlockPos pos = it.next();
            if (!world.getBlockState(pos).isOf(EchoesMod.RESONATOR)) {
                playSound(SoundEvents.BLOCK_AMETHYST_BLOCK_BREAK, 4.0f, 0.5f);
                it.remove();
                continue;
            }
            if (age % 3 != 0) continue;
            Vec3d from = Vec3d.ofCenter(pos).add(0, 0.9, 0); // из парящего кристалла
            Vec3d line = getPos().add(0, 3, 0).subtract(from);
            for (double t = 0; t < 1; t += 1 / Math.max(1, line.length())) {
                Vec3d p = from.add(line.multiply(t));
                world.spawnParticles(CYAN, p.x, p.y, p.z, 1, 0, 0, 0, 0);
            }
        }
    }

    @Override
    protected void updatePostDeath() {
        deathTime++;
        setVelocity(0, 0.02, 0);
        if (!(getWorld() instanceof ServerWorld world)) return;
        world.spawnParticles(ParticleTypes.END_ROD, getX(), getY() + 3, getZ(), 6 + deathTime / 4, 1.5, 1, 1.5, 0.15);
        world.spawnParticles(PURPLE, getX(), getY() + 3, getZ(), 20, 2.5, 2, 2.5, 0);
        if (deathTime % 10 == 0) {
            world.spawnParticles(ParticleTypes.EXPLOSION, getX(), getY() + 3, getZ(), 4, 1.5, 1, 1.5, 0);
            playSound(SoundEvents.BLOCK_AMETHYST_BLOCK_BREAK, 4.0f, 0.4f + deathTime * 0.01f);
        }
        if (deathTime >= 80) {
            world.spawnParticles(ParticleTypes.EXPLOSION_EMITTER, getX(), getY() + 3, getZ(), 3, 1, 1, 1, 0);
            world.spawnParticles(CYAN, getX(), getY() + 3, getZ(), 300, 4, 3, 4, 0);
            playSound(SoundEvents.ENTITY_ENDER_DRAGON_GROWL, 4.0f, 0.4f);
            remove(RemovalReason.KILLED);
        }
    }

    @Override
    public void remove(RemovalReason reason) {
        if (reason.shouldDestroy() && getWorld() instanceof ServerWorld world) {
            broken.forEach((pos, change) -> restore(world, pos, change));
            broken.clear();
            for (BlockPos pos : resonators) {
                if (world.getBlockState(pos).isOf(EchoesMod.RESONATOR)) world.removeBlock(pos, false);
            }
            resonators.clear();
        }
        super.remove(reason);
    }

    @Override
    public void writeCustomDataToNbt(NbtCompound nbt) {
        super.writeCustomDataToNbt(nbt);
        nbt.putInt("Phase", phase);
        nbt.putBoolean("Arena", arena);
        nbt.putLongArray("BrokenPos", broken.keySet().stream().mapToLong(BlockPos::asLong).toArray());
        nbt.putIntArray("BrokenOld", broken.values().stream().mapToInt(b -> Block.getRawIdFromState(b.original)).toArray());
        nbt.putIntArray("BrokenNew", broken.values().stream().mapToInt(b -> Block.getRawIdFromState(b.placed)).toArray());
        if (home != null) nbt.putLong("Home", home.asLong());
        nbt.putLongArray("Resonators", resonators.stream().mapToLong(BlockPos::asLong).toArray());
    }

    @Override
    public void readCustomDataFromNbt(NbtCompound nbt) {
        super.readCustomDataFromNbt(nbt);
        if (nbt.contains("Phase")) phase = nbt.getInt("Phase");
        if (nbt.contains("Home")) home = BlockPos.fromLong(nbt.getLong("Home"));
        arena = nbt.getBoolean("Arena");
        long[] positions = nbt.getLongArray("BrokenPos");
        int[] before = nbt.getIntArray("BrokenOld");
        int[] after = nbt.getIntArray("BrokenNew");
        broken.clear();
        for (int i = 0; i < Math.min(positions.length, Math.min(before.length, after.length)); i++) {
            broken.put(BlockPos.fromLong(positions[i]),
                    new Broken(Block.getStateFromRawId(before[i]), Block.getStateFromRawId(after[i]), 100));
        }
        resonators.clear();
        for (long value : nbt.getLongArray("Resonators")) {
            resonators.add(BlockPos.fromLong(value));
        }
    }

    @Override
    public boolean handleFallDamage(float distance, float multiplier, DamageSource source) {
        return false;
    }

    @Override
    public void onStartedTrackingBy(ServerPlayerEntity player) {
        super.onStartedTrackingBy(player);
        bossBar.addPlayer(player);
    }

    @Override
    public void onStoppedTrackingBy(ServerPlayerEntity player) {
        super.onStoppedTrackingBy(player);
        bossBar.removePlayer(player);
    }
}
