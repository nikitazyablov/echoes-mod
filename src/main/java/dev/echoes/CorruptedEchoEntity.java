package dev.echoes;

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
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ProjectileWeaponItem;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class CorruptedEchoEntity extends Monster {
    public static final int IDLE = 0, TELEGRAPH = 1, BEAM = 2, SLAM = 3, VOLLEY = 4, STUNNED = 5,
            TAIL = 6, DIVE = 7, ROAR = 8, RAIN = 9, VORTEX = 10;

    private static final EntityDataAccessor<Integer> STATE =
            SynchedEntityData.defineId(CorruptedEchoEntity.class, EntityDataSerializers.INT);
    private static final ParticleOptions PURPLE = new DustParticleOptions(new Vector3f(0.6f, 0.1f, 1.0f), 1.6f);
    private static final ParticleOptions RAGE = new DustParticleOptions(new Vector3f(1.0f, 0.1f, 0.25f), 1.8f);
    private static final ParticleOptions CYAN = new DustParticleOptions(new Vector3f(0.1f, 0.9f, 0.9f), 1.2f);

    private static final EntityDataAccessor<Integer> NEXT =
            SynchedEntityData.defineId(CorruptedEchoEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Float> BEAM_PITCH =
            SynchedEntityData.defineId(CorruptedEchoEntity.class, EntityDataSerializers.FLOAT);
    public static final int POSES = 22; // 0..10 состояния, 11..21 замахи перед атаками

    // только на клиенте: веса поз для плавных переходов
    private final float[] pose = new float[POSES];
    private final float[] prevPose = new float[POSES];
    private int poseKey;
    private int poseAge;

    private final ServerBossEvent bossBar =
            new ServerBossEvent(getDisplayName(), BossEvent.BossBarColor.PURPLE, BossEvent.BossBarOverlay.NOTCHED_10);
    private final ArrayDeque<Sample> history = new ArrayDeque<>();
    private final List<Shard> shards = new ArrayList<>();
    private int timer = 60;
    private int nextAttack = BEAM;
    private int attackIndex = 0;
    private int phase = 1;
    private int echoCooldown = 260;
    private int echoTimer = 0;
    private Vec3 echoPos;
    private Vec3 aim = Vec3.ZERO;
    private int tailCooldown = 0;
    private Vec3 diveDir = Vec3.ZERO;
    private final Set<UUID> diveHit = new HashSet<>();
    private Vec3 roarCenter;
    private double roarRadius;
    private final Set<UUID> roarHit = new HashSet<>();
    private final List<Vec3> rainSpots = new ArrayList<>();
    private int rainTimer = 0;
    private BlockPos home;
    private final List<BlockPos> resonators = new ArrayList<>();

    private record Sample(Vec3 pos, boolean swing, boolean shot) {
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
    private Vec3 echoEnd;

    private static final class Shard {
        Vec3 pos;
        Vec3 velocity;
        int life = 80;

        Shard(Vec3 pos, Vec3 velocity) {
            this.pos = pos;
            this.velocity = velocity;
        }
    }

    public CorruptedEchoEntity(EntityType<? extends Monster> type, Level world) {
        super(type, world);
        setNoGravity(true);
        setPersistenceRequired();
        xpReward = 500;
        noCulling = true; // крылья намного шире хитбокса
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 800)
                .add(Attributes.ARMOR, 8)
                .add(Attributes.ATTACK_DAMAGE, 12)
                .add(Attributes.FOLLOW_RANGE, 64)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(STATE, IDLE);
        builder.define(NEXT, BEAM);
        builder.define(BEAM_PITCH, 0f);
    }

    public int getAttackState() {
        return entityData.get(STATE);
    }

    private void setState(int state, int ticks) {
        entityData.set(STATE, state);
        timer = ticks;
    }

    @Override
    public void tick() {
        super.tick();
        // корпус и голова строго по курсу, иначе пасть на экране уезжает в сторону от луча
        yBodyRot = getYRot();
        yHeadRot = getYRot();
        if (!level().isClientSide) return;
        int state = getAttackState();
        int key = state == TELEGRAPH ? 11 + entityData.get(NEXT) : state;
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
    protected void registerGoals() {
        targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, false));
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        ServerLevel world = (ServerLevel) level();
        bossBar.setProgress(getHealth() / getMaxHealth());
        bossBar.setName(getDisplayName().copy()
                .append("  " + (int) Math.ceil(getHealth()) + "/" + (int) getMaxHealth() + " HP"));

        if (home == null) home = blockPosition();
        tickSingularity(world);
        tickResonators(world);

        int newPhase = getHealth() > 500 ? 1 : getHealth() > 250 ? 2 : 3;
        if (newPhase > phase) {
            if (phase == 1) placeResonators(world);
            phase = newPhase;
            clearAttacks();
            echoTimer = 0;
            setState(STUNNED, 60);
            playSound(SoundEvents.ENDER_DRAGON_GROWL, 3.0f, 0.6f);
            if (phase == 3) {
                playSound(SoundEvents.ENDER_DRAGON_GROWL, 4.0f, 1.2f);
                for (Player p : world.players()) {
                    if (p.distanceToSqr(this) < 64 * 64) {
                        p.displayClientMessage(Component.translatable("message.echoes.rage"), true);
                    }
                }
            }
        }

        tickShards(world);
        tickBroken(world);
        tickSpikes(world);
        if (phase == 3) {
            world.sendParticles(RAGE, getX(), getY() + 2.5, getZ(), 3, 1.8, 1.2, 1.8, 0);
        }
        tickRoar(world);
        tickRain(world);
        if (tailCooldown > 0) tailCooldown--;
        Vec3 back = position().subtract(forward().scale(3));
        world.sendParticles(PURPLE, back.x, back.y + 2, back.z, 1, 1.5, 1.0, 1.5, 0);
        if (tickCount % 4 == 0) {
            world.sendParticles(ParticleTypes.REVERSE_PORTAL, getX(), getY() + 0.5, getZ(), 3, 1.5, 0.3, 1.5, 0.02);
        }

        if (getAttackState() == STUNNED) {
            setDeltaMovement(0, -0.05, 0);
            world.sendParticles(ParticleTypes.SMOKE, getX(), getY() + 3, getZ(), 5, 0.4, 0.3, 0.4, 0.01);
            if (--timer <= 0) setState(IDLE, 40);
            return;
        }

        var target = getTarget();
        if (target == null || !target.isAlive()) {
            setDeltaMovement(getDeltaMovement().scale(0.8));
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
            face((getAttackState() == BEAM ? aim : target.position()).subtract(position()));
        } else {
            face(diveDir);
        }
        tickEcho(world, target);

        switch (getAttackState()) {
            case IDLE -> {
                // держится на расстоянии около 8 блоков и чуть выше цели
                Vec3 away = position().subtract(target.position()).multiply(1, 0, 1).normalize();
                Vec3 goal = target.position().add(away.scale(11)).add(0, 1, 0);
                Vec3 move = goal.subtract(position());
                Vec3 wantedVelocity = move.length() > 1
                        ? move.normalize().scale((0.12 + phase * 0.05) * Math.min(1, move.length() / 4))
                        : Vec3.ZERO;
                setDeltaMovement(getDeltaMovement().add(wantedVelocity.subtract(getDeltaMovement()).scale(0.12)));
                boolean close = Math.hypot(target.getX() - getX(), target.getZ() - getZ()) < 6;
                if (close && tailCooldown == 0) {
                    // подошёл вплотную: удар хвостом вне очереди
                    tailCooldown = phase == 3 ? 60 : 100;
                    telegraph(TAIL, position());
                } else if (--timer <= 0) {
                    int[] order = switch (phase) {
                        case 1 -> new int[]{BEAM, SLAM};
                        case 2 -> new int[]{DIVE, BEAM, ROAR, VOLLEY, SLAM};
                        default -> new int[]{RAIN, DIVE, VORTEX, BEAM, ROAR, VOLLEY, SLAM};
                    };
                    telegraph(order[attackIndex++ % order.length], target.position());
                    if (nextAttack == DIVE) {
                        diveDir = aim.subtract(position()).normalize();
                    }
                }
            }
            case TELEGRAPH -> {
                setDeltaMovement(getDeltaMovement().scale(0.8));
                warn(world);
                if (--timer <= 0) startAttack(world, target.getEyePosition(), target.getY());
            }
            case BEAM -> {
                setDeltaMovement(Vec3.ZERO);
                beam(world, target.position().add(0, 1, 0));
                if (--timer <= 0) cooldown();
            }
            case DIVE -> tickDive(world);
            case VORTEX -> {
                setDeltaMovement(Vec3.ZERO);
                tickVortex(world);
                if (--timer <= 0) {
                    world.sendParticles(ParticleTypes.EXPLOSION_EMITTER, aim.x, aim.y + 1, aim.z, 1, 0, 0, 0, 0);
                    playSound(SoundEvents.WITHER_BREAK_BLOCK, 3.0f, 0.5f);
                    hurtAround(world, aim, 4.5, 16);
                    cooldown();
                }
            }
            default -> {
                setDeltaMovement(Vec3.ZERO);
                if (--timer <= 0) cooldown();
            }
        }
    }

    private void face(Vec3 dir) {
        float wanted = (float) Math.toDegrees(Math.atan2(-dir.x, dir.z));
        setYRot(getYRot() + Mth.clamp(Mth.wrapDegrees(wanted - getYRot()), -9f, 9f));
        setYBodyRot(getYRot());
        setYHeadRot(getYRot());
    }

    private void telegraph(int attack, Vec3 at) {
        nextAttack = attack;
        entityData.set(NEXT, attack);
        aim = at;
        setState(TELEGRAPH, attack == TAIL ? 14 : phase == 3 ? 17 : 24);
        playSound(SoundEvents.WARDEN_SONIC_CHARGE, 3.0f, attack == ROAR ? 0.5f : 0.9f);
    }

    private void warn(ServerLevel world) {
        switch (nextAttack) {
            case SLAM -> ring(world, aim, 4);
            case TAIL -> ring(world, position(), 7);
            case VORTEX -> ring(world, aim, 4.5);
            case DIVE -> {
                for (double d = 2; d < 24; d += 1) {
                    Vec3 p = position().add(diveDir.scale(d));
                    world.sendParticles(CYAN, p.x, p.y + 0.5, p.z, 1, 0, 0, 0, 0);
                }
            }
            case ROAR -> world.sendParticles(ParticleTypes.REVERSE_PORTAL, getX(), getY() + 3, getZ(), 20, 1, 1, 1, 0.1);
            default -> ring(world, aim, 1.5);
        }
    }

    private void startAttack(ServerLevel world, Vec3 targetEyes, double groundY) {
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
                playSound(SoundEvents.PLAYER_ATTACK_SWEEP, 3.0f, 0.5f);
                world.sendParticles(ParticleTypes.SWEEP_ATTACK, getX(), getY() + 1, getZ(), 30, 3.5, 0.5, 3.5, 0);
                shockwave(world, position(), 7, 10, 1.4);
            }
            case DIVE -> {
                diveHit.clear();
                playSound(SoundEvents.ENDER_DRAGON_GROWL, 3.0f, 1.3f);
            }
            case ROAR -> {
                roarCenter = new Vec3(getX(), groundY, getZ());
                roarRadius = 1;
                roarHit.clear();
                playSound(SoundEvents.ENDER_DRAGON_GROWL, 4.0f, 0.5f);
            }
            case RAIN -> {
                rainSpots.clear();
                rainSpots.add(new Vec3(aim.x, groundY, aim.z));
                for (int i = 0; i < 9; i++) {
                    rainSpots.add(new Vec3(aim.x + random.nextDouble() * 16 - 8, groundY,
                            aim.z + random.nextDouble() * 16 - 8));
                }
                rainTimer = 30;
            }
            default -> { }
        }
    }

    // удар по всем вокруг с отбрасыванием от центра
    private void shockwave(ServerLevel world, Vec3 center, double radius, float amount, double push) {
        for (Player p : world.getEntitiesOfClass(Player.class,
                AABB.ofSize(center, radius * 2, 8, radius * 2), Player::isAlive)) {
            Vec3 away = p.position().subtract(center).multiply(1, 0, 1);
            if (away.length() <= radius && p.hurt(damageSources().mobAttack(this), amount)) {
                Vec3 v = away.normalize().scale(push);
                p.push(v.x, 0.5, v.z);
                p.hurtMarked = true;
            }
        }
    }

    private void tickDive(ServerLevel world) {
        setDeltaMovement(diveDir.scale(1.1));
        world.sendParticles(PURPLE, getX(), getY() + 2, getZ(), 20, 1.2, 1.0, 1.2, 0);
        for (Player p : world.getEntitiesOfClass(Player.class,
                getBoundingBox().inflate(1.2), Player::isAlive)) {
            if (diveHit.add(p.getUUID()) && p.hurt(damageSources().mobAttack(this), 15)) {
                p.push(diveDir.x, 0.6, diveDir.z);
                p.hurtMarked = true;
            }
        }
        timer--;
        if (timer < 18 && horizontalCollision) {
            // врезался в стену: оглушён
            setDeltaMovement(Vec3.ZERO);
            playSound(SoundEvents.WITHER_BREAK_BLOCK, 3.0f, 0.8f);
            setState(STUNNED, 60);
        } else if (timer <= 0) {
            setDeltaMovement(Vec3.ZERO);
            cooldown();
        }
    }

    // кольцо рёва: его надо перепрыгнуть
    private void tickRoar(ServerLevel world) {
        if (roarCenter == null) return;
        roarRadius += 0.55;
        int points = (int) (roarRadius * 8);
        for (int i = 0; i < points; i++) {
            double a = Math.PI * 2 * i / points;
            world.sendParticles(PURPLE, roarCenter.x + Math.cos(a) * roarRadius, roarCenter.y + 0.2,
                    roarCenter.z + Math.sin(a) * roarRadius, 1, 0, 0, 0, 0);
        }
        for (Player p : world.getEntitiesOfClass(Player.class,
                AABB.ofSize(roarCenter, roarRadius * 2 + 2, 6, roarRadius * 2 + 2), Player::isAlive)) {
            double distance = Math.hypot(p.getX() - roarCenter.x, p.getZ() - roarCenter.z);
            if (Math.abs(distance - roarRadius) < 0.6 && p.onGround() && roarHit.add(p.getUUID())
                    && p.hurt(damageSources().indirectMagic(this, this), 10)) {
                p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 80));
            }
        }
        if (roarRadius > 20) roarCenter = null;
    }

    private void tickRain(ServerLevel world) {
        if (rainTimer <= 0) return;
        rainTimer--;
        for (Vec3 spot : rainSpots) {
            if (rainTimer > 0) {
                ring(world, spot, 2);
                world.sendParticles(CYAN, spot.x, spot.y + rainTimer * 0.5, spot.z, 6, 0.15, 0.4, 0.15, 0);
            } else {
                world.sendParticles(ParticleTypes.EXPLOSION, spot.x, spot.y + 0.5, spot.z, 2, 0.5, 0.2, 0.5, 0);
                world.sendParticles(CYAN, spot.x, spot.y + 0.5, spot.z, 40, 1, 0.5, 1, 0);
                hurtAround(world, spot, 2, 12);
            }
        }
        if (rainTimer == 0) {
            playSound(SoundEvents.AMETHYST_BLOCK_BREAK, 3.0f, 0.5f);
            rainSpots.clear();
        }
    }

    private void tickVortex(ServerLevel world) {
        for (int i = 0; i < 30; i++) {
            double r = 0.5 + random.nextDouble() * 6;
            double a = r * 1.5 + tickCount * 0.3 + (i % 3) * Math.PI * 2 / 3;
            world.sendParticles(PURPLE, aim.x + Math.cos(a) * r, aim.y + 1.5 - r * 0.15,
                    aim.z + Math.sin(a) * r, 1, 0, 0, 0, 0);
        }
        if (timer % 3 != 0) return;
        for (Player p : world.getEntitiesOfClass(Player.class,
                AABB.ofSize(aim, 28, 12, 28), Player::isAlive)) {
            Vec3 pull = aim.subtract(p.position()).multiply(1, 0, 1);
            if (!p.isCreative() && !p.isSpectator() && pull.length() > 1 && pull.length() < 14) {
                Vec3 v = pull.normalize().scale(0.22);
                p.setDeltaMovement(v.x, p.onGround() ? 0.05 : -0.2, v.z);
                p.hurtMarked = true;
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

    private void ring(ServerLevel world, Vec3 center, double radius) {
        for (int i = 0; i < 24; i++) {
            double a = Math.PI * 2 * i / 24;
            world.sendParticles(CYAN, center.x + Math.cos(a) * radius, center.y + 0.1,
                    center.z + Math.sin(a) * radius, 1, 0, 0, 0, 0);
        }
    }

    private void hurtAround(ServerLevel world, Vec3 center, double radius, float amount) {
        AABB box = AABB.ofSize(center, radius * 2, radius * 2, radius * 2);
        for (Player p : world.getEntitiesOfClass(Player.class, box, Player::isAlive)) {
            if (p.position().distanceTo(center) <= radius && p.hurt(damageSources().mobAttack(this), amount)) {
                p.push(0, 0.4, 0);
                p.hurtMarked = true;
            }
        }
    }

    private void slam(ServerLevel world) {
        world.sendParticles(ParticleTypes.EXPLOSION, aim.x, aim.y + 0.5, aim.z, 8, 2, 0.2, 2, 0);
        world.sendParticles(PURPLE, aim.x, aim.y + 0.5, aim.z, 150, 2.5, 0.5, 2.5, 0);
        playSound(SoundEvents.WITHER_BREAK_BLOCK, 3.0f, 0.6f);
        hurtAround(world, aim, 4, 14);
        breakFloor(world, aim);
        planSpikes(world, aim);
    }

    private void beam(ServerLevel world, Vec3 wanted) {
        // луч догоняет цель с ограниченной скоростью, от него можно убежать
        Vec3 delta = wanted.subtract(aim);
        double speed = 0.27 + phase * 0.06;
        aim = delta.length() <= speed ? wanted : aim.add(delta.normalize().scale(speed));

        // за спину не стреляем: слишком близкую точку отодвигаем вперёд
        Vec3 point = aim;
        if (Math.hypot(aim.x - getX(), aim.z - getZ()) < 7) {
            point = position().add(forward().scale(7)).add(0, aim.y - getY(), 0);
        }
        // голова наклоняется туда же, куда бьёт луч
        Vec3 rest = point.subtract(mouth(0));
        double down = Math.atan2(-rest.y, Math.hypot(rest.x, rest.z));
        float bend = (float) Mth.clamp(down - 0.4, -0.6, 0.8);
        entityData.set(BEAM_PITCH, bend);
        Vec3 start = mouth(bend);
        Vec3 dir = point.subtract(start).normalize();
        // луч идёт ровно из головы, без бокового скоса
        Vec3 ahead = forward().scale(Math.hypot(dir.x, dir.z));
        dir = new Vec3(ahead.x, dir.y, ahead.z);
        Vec3 end = start.add(dir.scale(40));
        HitResult hit = world.clip(new ClipContext(start, end,
                ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
        double length = hit.getLocation().distanceTo(start);
        for (double d = 0; d < length; d += 0.4) {
            Vec3 p = start.add(dir.scale(d));
            double spread = Math.min(0.25, 0.05 + d * 0.05); // у пасти луч узкий
            world.sendParticles(PURPLE, p.x, p.y, p.z, 3, spread, spread, spread, 0);
            if (random.nextInt(8) == 0) {
                world.sendParticles(CYAN, p.x, p.y, p.z, 1, 0.5, 0.5, 0.5, 0);
            }
        }
        if (timer % 10 == 0) {
            playSound(SoundEvents.WARDEN_SONIC_BOOM, 1.5f, 1.4f);
            for (Player p : world.getEntitiesOfClass(Player.class,
                    new AABB(start, hit.getLocation()).inflate(2), Player::isAlive)) {
                if (p.getBoundingBox().inflate(0.4).clip(start, hit.getLocation()).isPresent()) {
                    p.hurt(damageSources().indirectMagic(this, this), 6);
                }
            }
        }
    }

    private Vec3 forward() {
        float rad = getYRot() * (float) (Math.PI / 180);
        return new Vec3(-Math.sin(rad), 0, Math.cos(rad));
    }

    public float beamPitch() {
        return entityData.get(BEAM_PITCH);
    }

    // Положение пасти: та же цепочка суставов и поз, что в EchoModel во время луча
    private Vec3 mouth(float headBend) {
        double[] p = {4, -14};                  // {y, z} в пикселях модели, внутри головы
        p = joint(p, 0.35 + headBend, 0, -6);   // голова
        p = joint(p, 0.25, 0, -8);              // второй сегмент шеи
        p = joint(p, -0.2, -2, -10);            // первый сегмент шеи
        p = joint(p, 0, 2, 0);                  // корпус
        return position().add(forward().scale(-p[1] / 16 * 2.4)).add(0, (1.501 - p[0] / 16) * 2.4, 0);
    }

    private static double[] joint(double[] p, double angle, double y, double z) {
        double cos = Math.cos(angle), sin = Math.sin(angle);
        return new double[]{cos * p[0] - sin * p[1] + y, sin * p[0] + cos * p[1] + z};
    }

    private void volley(Vec3 targetPos) {
        Vec3 start = position().add(0, 3.5, 0); // осколки летят из кристаллов на спине
        Vec3 dir = targetPos.subtract(start).normalize();
        int side = 1 + phase;
        for (int i = -side; i <= side; i++) {
            shards.add(new Shard(start, dir.yRot(i * 0.18f).scale(0.7)));
        }
        playSound(SoundEvents.AMETHYST_BLOCK_BREAK, 3.0f, 0.5f);
    }

    private void tickShards(ServerLevel world) {
        Iterator<Shard> it = shards.iterator();
        while (it.hasNext()) {
            Shard s = it.next();
            Vec3 next = s.pos.add(s.velocity);
            HitResult wall = world.clip(new ClipContext(s.pos, next,
                    ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
            boolean done = --s.life <= 0 || wall.getType() != HitResult.Type.MISS;
            for (Player p : world.getEntitiesOfClass(Player.class,
                    new AABB(s.pos, next).inflate(1), Player::isAlive)) {
                if (!done && p.getBoundingBox().inflate(0.3).clip(s.pos, next).isPresent()) {
                    boolean blocking = p.isBlocking();
                    p.hurt(damageSources().mobAttack(this), 7);
                    if (blocking) {
                        p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 1));
                        playSound(SoundEvents.AMETHYST_BLOCK_BREAK, 2.0f, 2.0f);
                    }
                    done = true;
                }
            }
            for (Player p : world.players()) {
                Vec3 toShard = next.subtract(p.getEyePosition());
                if (!done && p.swinging && toShard.length() < 4
                        && toShard.normalize().dot(p.getLookAngle()) > 0.85) {
                    done = true;
                    world.sendParticles(ParticleTypes.CRIT, next.x, next.y, next.z, 15, 0.2, 0.2, 0.2, 0.2);
                    playSound(SoundEvents.AMETHYST_BLOCK_BREAK, 2.0f, 1.5f);
                }
            }
            s.pos = next;
            world.sendParticles(CYAN, next.x, next.y, next.z, 4, 0.08, 0.08, 0.08, 0);
            if (done) it.remove();
        }
    }

    // Эхо-повтор: силуэт там, где игрок был 3 секунды назад, повторяет то, что он тогда делал
    private void tickEcho(ServerLevel world, LivingEntity target) {
        boolean shot = target.isUsingItem() && target.getUseItem().getItem() instanceof ProjectileWeaponItem;
        history.addLast(new Sample(target.position(), target.swinging, shot));
        if (history.size() > 60) history.removeFirst();

        if (echoTimer > 0) {
            ParticleOptions color = echoKind == ECHO_SHOT ? CYAN : PURPLE;
            for (double y = 0; y < 2; y += 0.2) {
                world.sendParticles(color, echoPos.x, echoPos.y + y, echoPos.z,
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
            playSound(SoundEvents.WARDEN_SONIC_CHARGE, 2.0f, 1.8f);
        }
    }

    private void releaseEcho(ServerLevel world, LivingEntity target) {
        switch (echoKind) {
            case ECHO_SHOT -> {
                Vec3 from = echoPos.add(0, 1.5, 0);
                Vec3 dir = target.getEyePosition().subtract(from).normalize();
                for (int i = -1; i <= 1; i++) {
                    shards.add(new Shard(from, dir.yRot(i * 0.12f).scale(0.8)));
                }
                playSound(SoundEvents.ARROW_SHOOT, 3.0f, 0.6f);
            }
            case ECHO_DASH -> {
                line(world, echoPos, echoEnd, PURPLE);
                int steps = (int) Math.ceil(echoPos.distanceTo(echoEnd));
                for (int i = 0; i <= steps; i++) {
                    Vec3 at = echoPos.lerp(echoEnd, (double) i / Math.max(1, steps));
                    hurtAround(world, at, 1.5, 10);
                }
                playSound(SoundEvents.ENDERMAN_TELEPORT, 3.0f, 0.5f);
            }
            default -> {
                world.sendParticles(ParticleTypes.SWEEP_ATTACK, echoPos.x, echoPos.y + 1, echoPos.z, 6, 1, 0.5, 1, 0);
                playSound(SoundEvents.PLAYER_ATTACK_SWEEP, 3.0f, 0.5f);
                hurtAround(world, echoPos, 3, 10);
            }
        }
    }

    private void line(ServerLevel world, Vec3 from, Vec3 to, ParticleOptions effect) {
        int steps = (int) (from.distanceTo(to) * 2);
        for (int i = 0; i <= steps; i++) {
            Vec3 at = from.lerp(to, (double) i / Math.max(1, steps));
            world.sendParticles(effect, at.x, at.y + 0.3, at.z, 1, 0, 0, 0, 0);
        }
    }

    // после удара в случайных местах лезут шипы; сначала на полу появляется предупреждение
    private void planSpikes(ServerLevel world, Vec3 center) {
        spikeSpots.clear();
        int wanted = 6 + phase * 4;
        for (int i = 0; i < wanted * 3 && spikeSpots.size() < wanted; i++) {
            BlockPos start = BlockPos.containing(center.x + random.nextInt(21) - 10, center.y + 2,
                    center.z + random.nextInt(21) - 10);
            for (int down = 0; down < 6; down++) {
                BlockPos pos = start.below(down);
                if (world.getBlockState(pos).isAir()
                        && world.getBlockState(pos.below()).isFaceSturdy(world, pos.below(), Direction.UP)) {
                    spikeSpots.add(pos);
                    break;
                }
            }
        }
        spikeTimer = 20;
    }

    private void tickSpikes(ServerLevel world) {
        if (spikeTimer <= 0) return;
        spikeTimer--;
        for (BlockPos pos : spikeSpots) {
            if (spikeTimer > 0) {
                world.sendParticles(RAGE, pos.getX() + 0.5, pos.getY() + 0.1, pos.getZ() + 0.5, 2, 0.3, 0, 0.3, 0);
            } else if (world.getBlockState(pos).isAir()) {
                change(world, pos, EchoesMod.SPIKES.defaultBlockState());
            }
        }
        if (spikeTimer == 0) {
            playSound(SoundEvents.AMETHYST_BLOCK_BREAK, 3.0f, 0.7f);
            spikeSpots.clear();
        }
    }

    // удар по арене: часть плит проваливается, часть встаёт укрытиями, потом всё возвращается
    private void breakFloor(ServerLevel world, Vec3 at) {
        if (!arena) return;
        BlockPos center = BlockPos.containing(at.x, home.getY() - 1, at.z);
        for (int i = 0; i < 16; i++) {
            BlockPos floor = center.offset(random.nextInt(9) - 4, 0, random.nextInt(9) - 4);
            if (i % 2 == 0) {
                change(world, floor, Blocks.AIR.defaultBlockState());
            } else if (world.getBlockState(floor.above()).isAir()
                    && world.getEntitiesOfClass(Player.class, new AABB(floor.above()).inflate(0.5, 1, 0.5),
                    Player::isAlive).isEmpty()) {
                change(world, floor.above(), Blocks.CRACKED_DEEPSLATE_TILES.defaultBlockState());
            }
        }
    }

    private void change(ServerLevel world, BlockPos pos, BlockState state) {
        BlockState old = world.getBlockState(pos);
        if (broken.containsKey(pos) || old.hasBlockEntity() || old.getDestroySpeed(world, pos) < 0) return;
        world.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.CRYING_OBSIDIAN.defaultBlockState()),
                pos.getX() + 0.5, pos.getY() + 1, pos.getZ() + 0.5, 8, 0.3, 0.3, 0.3, 0.1);
        world.setBlockAndUpdate(pos, state);
        broken.put(pos, new Broken(old, state, 160));
    }

    private void tickBroken(ServerLevel world) {
        Iterator<Map.Entry<BlockPos, Broken>> it = broken.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<BlockPos, Broken> entry = it.next();
            if (--entry.getValue().ticks <= 0) {
                restore(world, entry.getKey(), entry.getValue());
                it.remove();
            }
        }
    }

    private void restore(ServerLevel world, BlockPos pos, Broken change) {
        // если игрок сам что-то поставил на это место, не трогаем
        if (world.getBlockState(pos).equals(change.placed)) {
            world.setBlockAndUpdate(pos, change.original);
        }
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (getAttackState() == STUNNED) amount *= 1.5f;
        if (!resonators.isEmpty() && !source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            amount *= 0.2f; // пока целы резонаторы, босс под щитом
        }
        return super.hurt(source, amount);
    }

    public void setHome(BlockPos pos) {
        home = pos;
        arena = true; // пол ломается только на своей арене
    }

    // воронка в небе над местом боя
    private void tickSingularity(ServerLevel world) {
        for (int i = 0; i < 24; i++) {
            double r = 1 + random.nextDouble() * 8;
            double a = r * 0.7 - tickCount * 0.08 + (i % 4) * Math.PI / 2;
            world.sendParticles(PURPLE, home.getX() + Math.cos(a) * r, home.getY() + 17 + r * 0.15,
                    home.getZ() + Math.sin(a) * r, 1, 0, 0, 0, 0);
        }
    }

    private void placeResonators(ServerLevel world) {
        int[][] offsets = {{11, 0}, {-11, 0}, {0, 11}, {0, -11}};
        for (int[] o : offsets) {
            BlockPos pos = world.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, home.offset(o[0], 0, o[1]));
            if (world.getBlockState(pos).canBeReplaced()) {
                world.setBlockAndUpdate(pos, EchoesMod.RESONATOR.defaultBlockState());
                resonators.add(pos);
            }
        }
        for (Player p : world.players()) {
            if (p.distanceToSqr(this) < 64 * 64) {
                p.displayClientMessage(Component.translatable("message.echoes.resonators"), true);
            }
        }
    }

    private void tickResonators(ServerLevel world) {
        Iterator<BlockPos> it = resonators.iterator();
        while (it.hasNext()) {
            BlockPos pos = it.next();
            if (!world.getBlockState(pos).is(EchoesMod.RESONATOR)) {
                playSound(SoundEvents.AMETHYST_BLOCK_BREAK, 4.0f, 0.5f);
                it.remove();
                continue;
            }
            if (tickCount % 3 != 0) continue;
            Vec3 from = Vec3.atCenterOf(pos).add(0, 0.9, 0); // из парящего кристалла
            Vec3 line = position().add(0, 3, 0).subtract(from);
            for (double t = 0; t < 1; t += 1 / Math.max(1, line.length())) {
                Vec3 p = from.add(line.scale(t));
                world.sendParticles(CYAN, p.x, p.y, p.z, 1, 0, 0, 0, 0);
            }
        }
    }

    @Override
    protected void tickDeath() {
        deathTime++;
        setDeltaMovement(0, 0.02, 0);
        if (!(level() instanceof ServerLevel world)) return;
        world.sendParticles(ParticleTypes.END_ROD, getX(), getY() + 3, getZ(), 6 + deathTime / 4, 1.5, 1, 1.5, 0.15);
        world.sendParticles(PURPLE, getX(), getY() + 3, getZ(), 20, 2.5, 2, 2.5, 0);
        if (deathTime % 10 == 0) {
            world.sendParticles(ParticleTypes.EXPLOSION, getX(), getY() + 3, getZ(), 4, 1.5, 1, 1.5, 0);
            playSound(SoundEvents.AMETHYST_BLOCK_BREAK, 4.0f, 0.4f + deathTime * 0.01f);
        }
        if (deathTime >= 80) {
            world.sendParticles(ParticleTypes.EXPLOSION_EMITTER, getX(), getY() + 3, getZ(), 3, 1, 1, 1, 0);
            world.sendParticles(CYAN, getX(), getY() + 3, getZ(), 300, 4, 3, 4, 0);
            playSound(SoundEvents.ENDER_DRAGON_GROWL, 4.0f, 0.4f);
            remove(RemovalReason.KILLED);
        }
    }

    @Override
    public void remove(RemovalReason reason) {
        if (reason.shouldDestroy() && level() instanceof ServerLevel world) {
            broken.forEach((pos, change) -> restore(world, pos, change));
            broken.clear();
            for (BlockPos pos : resonators) {
                if (world.getBlockState(pos).is(EchoesMod.RESONATOR)) world.removeBlock(pos, false);
            }
            resonators.clear();
        }
        super.remove(reason);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag nbt) {
        super.addAdditionalSaveData(nbt);
        nbt.putInt("Phase", phase);
        nbt.putBoolean("Arena", arena);
        nbt.putLongArray("BrokenPos", broken.keySet().stream().mapToLong(BlockPos::asLong).toArray());
        nbt.putIntArray("BrokenOld", broken.values().stream().mapToInt(b -> Block.getId(b.original)).toArray());
        nbt.putIntArray("BrokenNew", broken.values().stream().mapToInt(b -> Block.getId(b.placed)).toArray());
        if (home != null) nbt.putLong("Home", home.asLong());
        nbt.putLongArray("Resonators", resonators.stream().mapToLong(BlockPos::asLong).toArray());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag nbt) {
        super.readAdditionalSaveData(nbt);
        if (nbt.contains("Phase")) phase = nbt.getInt("Phase");
        if (nbt.contains("Home")) home = BlockPos.of(nbt.getLong("Home"));
        arena = nbt.getBoolean("Arena");
        long[] positions = nbt.getLongArray("BrokenPos");
        int[] before = nbt.getIntArray("BrokenOld");
        int[] after = nbt.getIntArray("BrokenNew");
        broken.clear();
        for (int i = 0; i < Math.min(positions.length, Math.min(before.length, after.length)); i++) {
            broken.put(BlockPos.of(positions[i]),
                    new Broken(Block.stateById(before[i]), Block.stateById(after[i]), 100));
        }
        resonators.clear();
        for (long value : nbt.getLongArray("Resonators")) {
            resonators.add(BlockPos.of(value));
        }
    }

    @Override
    public boolean causeFallDamage(float distance, float multiplier, DamageSource source) {
        return false;
    }

    @Override
    public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        bossBar.addPlayer(player);
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        bossBar.removePlayer(player);
    }
}
