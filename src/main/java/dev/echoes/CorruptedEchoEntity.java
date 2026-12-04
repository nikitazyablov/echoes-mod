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
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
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
            TAIL = 6, DIVE = 7, ROAR = 8, RAIN = 9, VORTEX = 10,
            HELL = 11, ORBIT = 12, CINEMATIC = 13;
    private static final int PLATFORM_RADIUS = 14, LIFT = 40, FINALE_HP = 160;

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

    private boolean openingDone;
    private boolean finaleDone;
    private boolean lifted;
    private int special;          // счётчик внутри буллетхелла или синематики
    private int rageCooldown = 600;
    private int dashes;           // сколько рывков ярости осталось
    private Vec3 dashStart = Vec3.ZERO;
    private Vec3 dashEnd = Vec3.ZERO;
    private int liftHeight;
    private final Map<BlockPos, BlockState> islandOld = new HashMap<>(); // что вырвали из арены
    private final Map<BlockPos, BlockState> islandNew = new HashMap<>(); // из чего сложен остров
    private final Set<UUID> onIsland = new HashSet<>();
    private final Set<UUID> participants = new HashSet<>();
    private int emptyTicks;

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
        int key = state == TELEGRAPH ? 11 + entityData.get(NEXT)
                : state == HELL || state == CINEMATIC ? RAIN : state == ORBIT ? IDLE : state;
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
        noPhysics = false;
        tickSingularity(world);
        if (getAttackState() != CINEMATIC) tickResonators(world);
        if (lifted && getAttackState() != CINEMATIC && tickIsland(world)) return;

        int newPhase = getHealth() > 500 ? 1 : getHealth() > 250 ? 2 : 3;
        int busy = getAttackState();
        if (newPhase > phase && busy != HELL && busy != ORBIT && busy != CINEMATIC) {
            if (phase == 1) placeResonators(world);
            phase = newPhase;
            clearAttacks();
            echoTimer = 0;
            dashes = 0;
            setState(STUNNED, 60);
            playSound(SoundEvents.ENDER_DRAGON_GROWL, 3.0f, 0.6f);
            if (phase == 3) {
                playSound(SoundEvents.ENDER_DRAGON_GROWL, 4.0f, 1.2f);
                for (Player p : world.players()) {
                    if (p.distanceToSqr(this) < 64 * 64) {
                        p.displayClientMessage(Component.translatable("message.echoes.rage"), true);
                    }
                }
                if (arena && !lifted) startCinematic(world);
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

        if (getAttackState() == CINEMATIC) {
            tickCinematic(world);
            return;
        }
        if (rageCooldown > 0) rageCooldown--;

        if (getAttackState() == STUNNED) {
            // после рывков и буллетхеллов возвращается к центру, чтобы его можно было достать
            Vec3 back2 = new Vec3(home.getX() + 0.5 - getX(), 0, home.getZ() + 0.5 - getZ());
            if (back2.length() > 9) {
                noPhysics = true;
                setDeltaMovement(back2.normalize().scale(0.7));
                if (--timer <= 0) setState(IDLE, 40);
                return;
            }
            setDeltaMovement(0, getY() > home.getY() + 0.5 ? -0.15 : 0, 0);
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

        if (getAttackState() == HELL) {
            tickHell(world);
            return;
        }
        if (getAttackState() == ORBIT) {
            tickOrbit(world, target);
            return;
        }
        if (dashes > 0) {
            tickCharge(world, target);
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
                if (!openingDone && timer <= 1) {
                    startHell(world);
                } else if (!finaleDone && phase == 3 && getHealth() <= FINALE_HP) {
                    startOrbit(world);
                } else if (openingDone && rageCooldown == 0) {
                    startRage(world, target);
                } else if (close && tailCooldown == 0) {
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

    private void announce(ServerLevel world, String key) {
        for (Player p : world.players()) {
            if (p.distanceToSqr(this) < 80 * 80) p.displayClientMessage(Component.translatable(key), true);
        }
    }

    // плавный перелёт к точке сквозь колонны
    private void flyTo(Vec3 goal, double maxSpeed) {
        noPhysics = true;
        Vec3 move = goal.subtract(position()).scale(0.2);
        setDeltaMovement(move.length() > maxSpeed ? move.normalize().scale(maxSpeed) : move);
    }

    private void turnTo(float yaw) {
        setYRot(yaw);
        setYBodyRot(yaw);
        setYHeadRot(yaw);
    }

    private static float yawOf(Vec3 dir) {
        return (float) Math.toDegrees(Math.atan2(-dir.x, dir.z));
    }

    private Vec3 floorCenter() {
        return new Vec3(home.getX() + 0.5, home.getY(), home.getZ() + 0.5);
    }

    private List<Player> fighters(ServerLevel world) {
        return world.getEntitiesOfClass(Player.class, AABB.ofSize(floorCenter(), 80, 60, 80),
                p -> p.isAlive() && !p.isCreative() && !p.isSpectator());
    }

    // ---- ярость: серия рывков через всю арену ----

    private void startRage(ServerLevel world, LivingEntity target) {
        dashes = 2 + phase;
        rageCooldown = phase == 3 ? 600 : 900;
        announce(world, "message.echoes.fury");
        playSound(SoundEvents.ENDER_DRAGON_GROWL, 4.0f, 0.8f);
        planDash(target);
    }

    private void planDash(LivingEntity target) {
        List<Player> players = fighters((ServerLevel) level());
        if (!players.isEmpty()) target = players.get(random.nextInt(players.size()));
        double a = random.nextDouble() * Math.PI * 2;
        Vec3 dir = new Vec3(Math.cos(a), 0, Math.sin(a));
        Vec3 through = new Vec3(target.getX(), home.getY(), target.getZ());
        dashStart = through.subtract(dir.scale(20));
        dashEnd = through.add(dir.scale(20));
        diveDir = dir;
        nextAttack = DIVE;
        entityData.set(NEXT, DIVE);
        setState(TELEGRAPH, phase == 3 ? 20 : 28);
        playSound(SoundEvents.WARDEN_SONIC_CHARGE, 3.0f, 1.4f);
    }

    private void tickCharge(ServerLevel world, LivingEntity target) {
        noPhysics = true;
        turnTo(yawOf(diveDir));
        world.sendParticles(RAGE, getX(), getY() + 2.5, getZ(), 8, 1.5, 1.0, 1.5, 0);
        if (getAttackState() == TELEGRAPH) {
            flyTo(dashStart, 3.0);
            for (double d = 0; d < 40; d += 1.0) {
                Vec3 p = dashStart.add(diveDir.scale(d));
                if (tickCount % 2 == 0) world.sendParticles(RAGE, p.x, p.y + 0.15, p.z, 1, 0, 0, 0, 0);
            }
            if (--timer <= 0) {
                diveHit.clear();
                setPos(dashStart);
                setState(DIVE, 18);
                playSound(SoundEvents.ENDER_DRAGON_GROWL, 3.0f, 1.5f);
            }
            return;
        }
        if (getAttackState() != DIVE) {
            planDash(target);
            return;
        }
        setDeltaMovement(diveDir.scale(2.3));
        world.sendParticles(PURPLE, getX(), getY() + 2, getZ(), 12, 1.0, 0.8, 1.0, 0);
        for (Player p : world.getEntitiesOfClass(Player.class, getBoundingBox().inflate(1.2), Player::isAlive)) {
            if (diveHit.add(p.getUUID()) && p.hurt(damageSources().mobAttack(this), 12)) {
                p.push(diveDir.x * 0.8, 0.5, diveDir.z * 0.8);
                p.hurtMarked = true;
            }
        }
        if (--timer <= 0) {
            setDeltaMovement(Vec3.ZERO);
            if (--dashes > 0) {
                planDash(target);
            } else {
                setState(STUNNED, 90); // выдохся: окно для урона
            }
        }
    }

    // ---- буллетхелл на старте боя ----

    private void startHell(ServerLevel world) {
        openingDone = true;
        special = 0;
        setState(HELL, 300);
        announce(world, "message.echoes.hell");
        playSound(SoundEvents.ENDER_DRAGON_GROWL, 4.0f, 0.7f);
    }

    private void orb(ServerLevel world, int kind, Vec3 from, double angle, double speed, float curve) {
        EchoOrb.spawn(world, this, kind, from,
                new Vec3(Math.cos(angle) * speed, 0, Math.sin(angle) * speed), curve, -100000);
    }

    private void tickHell(ServerLevel world) {
        special++;
        timer--;
        Vec3 center = floorCenter();
        flyTo(center.add(0, 3, 0), 1.2);
        turnTo(getYRot() + 4);
        List<Player> players = fighters(world);
        if (timer <= 0 || players.isEmpty()) {
            setState(STUNNED, 70);
            return;
        }
        // под брюхом не спрятаться
        if (special % 15 == 0) {
            shockwave(world, center, 4, 6, 1.2);
        }
        if (special < 40) {
            ring(world, center, 3 + special % 10 * 0.2);
            return;
        }
        Vec3 chest = center.add(0, 1.0, 0);
        // спираль из четырёх рукавов: проходи между ними
        if (special % 4 == 0) {
            double spin = special * (special < 170 ? 0.055 : -0.055);
            for (int i = 0; i < 4; i++) {
                double a = spin + i * Math.PI / 2;
                orb(world, EchoOrb.ORB, chest.add(Math.cos(a) * 3, 0, Math.sin(a) * 3), a, 0.24, 0);
            }
        }
        // низкое красное кольцо: перепрыгни
        if (special % 55 == 0) {
            for (int i = 0; i < 40; i++) {
                double a = i * Math.PI / 20;
                orb(world, EchoOrb.RED, center.add(Math.cos(a) * 3, 0.15, Math.sin(a) * 3), a, 0.2, 0);
            }
            playSound(SoundEvents.WARDEN_SONIC_BOOM, 2.0f, 0.6f);
        }
        // иглы прицельно в игроков
        if (special % 45 == 20) {
            for (Player p : players) {
                double aimAt = Math.atan2(p.getZ() - center.z, p.getX() - center.x);
                for (int i = -2; i <= 2; i++) {
                    orb(world, EchoOrb.NEEDLE, chest, aimAt + i * 0.17, 0.55, 0);
                }
            }
            playSound(SoundEvents.ARROW_SHOOT, 3.0f, 0.5f);
        }
        // во второй половине добавляются закручивающиеся огоньки
        if (special > 150 && special % 30 == 0) {
            float curve = special % 60 == 0 ? 0.018f : -0.018f;
            for (int i = 0; i < 12; i++) {
                double a = i * Math.PI / 6 + special;
                orb(world, EchoOrb.WISP, chest.add(Math.cos(a) * 2, 0, Math.sin(a) * 2), a, 0.3, curve);
            }
        }
    }

    // ---- буллетхелл при низком здоровье: кружит за краем арены ----

    private void startOrbit(ServerLevel world) {
        finaleDone = true;
        special = 0;
        setState(ORBIT, 340);
        announce(world, "message.echoes.finale");
        playSound(SoundEvents.ENDER_DRAGON_GROWL, 4.0f, 1.4f);
    }

    private void tickOrbit(ServerLevel world, LivingEntity target) {
        special++;
        timer--;
        if (timer <= 0 || fighters(world).isEmpty()) {
            setState(STUNNED, 100);
            return;
        }
        Vec3 center = floorCenter();
        double radius = lifted ? 20 : 25;
        double a = special * 0.035;
        flyTo(center.add(Math.cos(a) * radius, 6, Math.sin(a) * radius), 2.0);
        turnTo(yawOf(center.subtract(position())));
        if (special < 30) return;
        Vec3 from = position().add(0, 3, 0);
        double inward = Math.atan2(center.z - getZ(), center.x - getX());
        double floor = home.getY() + 0.7;
        // веер игл: слетают вниз и стелются над полом
        if (special % 14 == 0) {
            for (int i = -3; i <= 3; i++) {
                double b = inward + i * 0.2 + (special % 28 == 0 ? 0.1 : 0);
                EchoOrb.spawn(world, this, EchoOrb.NEEDLE, from,
                        new Vec3(Math.cos(b) * 0.38, -0.2, Math.sin(b) * 0.38), 0, floor);
            }
            playSound(SoundEvents.ARROW_SHOOT, 3.0f, 0.7f);
        }
        // тяжёлые красные прямо в игрока
        if (special % 40 == 20) {
            Vec3 dir = target.position().add(0, 0.8, 0).subtract(from).normalize().scale(0.5);
            for (int i = -1; i <= 1; i++) {
                EchoOrb.spawn(world, this, EchoOrb.RED, from, dir.yRot(i * 0.22f), 0, floor);
            }
        }
        // кольцо огоньков из центра
        if (special % 60 == 0) {
            Vec3 chest = center.add(0, 1, 0);
            for (int i = 0; i < 18; i++) {
                double b = i * Math.PI / 9 + special * 0.1;
                orb(world, EchoOrb.WISP, chest, b, 0.2, 0.008f);
            }
            playSound(SoundEvents.AMETHYST_BLOCK_BREAK, 3.0f, 0.5f);
        }
    }

    // ---- синематика: дракон вырывает кусок арены и поднимает его ----

    private void startCinematic(ServerLevel world) {
        liftHeight = Math.min(LIFT, world.getMaxBuildHeight() - home.getY() - 24);
        if (liftHeight < 12) return;
        broken.forEach((pos, change) -> restore(world, pos, change));
        broken.clear();
        for (Entity e : world.getEntitiesOfClass(EchoOrb.class, getBoundingBox().inflate(80))) e.discard();
        special = 0;
        setState(CINEMATIC, 220);
        announce(world, "message.echoes.lift");
    }

    private void tickCinematic(ServerLevel world) {
        special++;
        Vec3 center = floorCenter();
        noPhysics = true;
        turnTo(getYRot() + 2);
        if (special < 30) {
            flyTo(center.add(0, 7, 0), 1.2);
        } else if (special < 50) {
            flyTo(center.add(0, 0.2, 0), 2.0); // врезается в пол
            if (special == 40) {
                playSound(SoundEvents.WITHER_BREAK_BLOCK, 4.0f, 0.4f);
                world.sendParticles(ParticleTypes.EXPLOSION_EMITTER, center.x, center.y + 1, center.z, 3, 2, 0, 2, 0);
            }
            if (special >= 40) {
                for (int i = 0; i < 60; i++) {
                    double a = i * Math.PI / 30;
                    world.sendParticles(RAGE, center.x + Math.cos(a) * PLATFORM_RADIUS, center.y + 0.2,
                            center.z + Math.sin(a) * PLATFORM_RADIUS, 2, 0.2, 0.3, 0.2, 0);
                }
            }
        } else if (special == 50) {
            ripPlatform(world); // home переезжает наверх
        } else if (special <= 50 + EchoPlatform.DURATION) {
            double rise = liftHeight * EchoPlatform.ease((special - 50.0) / EchoPlatform.DURATION);
            Vec3 above = center.add(0, rise - liftHeight + 9, 0);
            setPos(above);
            setDeltaMovement(Vec3.ZERO);
            for (int i = 0; i < 6; i++) { // нити, которыми он тащит остров
                double a = i * Math.PI / 3 + special * 0.03;
                Vec3 edge = new Vec3(center.x + Math.cos(a) * 11, center.y - liftHeight + rise,
                        center.z + Math.sin(a) * 11);
                line(world, edge, above.add(0, 2, 0), PURPLE);
            }
            if (special % 20 == 0) playSound(SoundEvents.WITHER_BREAK_BLOCK, 2.0f, 0.3f);
        } else {
            flyTo(center.add(0, 5, 0), 1.0);
            if (special == 185) playSound(SoundEvents.ENDER_DRAGON_GROWL, 5.0f, 0.5f);
        }
        if (--timer <= 0) {
            setState(IDLE, 30);
            rageCooldown = Math.max(rageCooldown, 200);
        }
    }

    private void ripPlatform(ServerLevel world) {
        BlockPos floor = home.below();
        List<EchoPlatform.Piece> pieces = new ArrayList<>();
        List<BlockPos> remove = new ArrayList<>();
        int r = PLATFORM_RADIUS;
        for (int x = -r; x <= r; x++) {
            for (int z = -r; z <= r; z++) {
                double d = Math.hypot(x, z);
                if (d > r + 0.4) continue;
                for (int y = -1; y <= 3; y++) {
                    BlockPos pos = floor.offset(x, y, z);
                    BlockState state = world.getBlockState(pos);
                    if (state.isAir() || state.hasBlockEntity()
                            || state.getDestroySpeed(world, pos) < 0 && !state.is(EchoesMod.ALTAR)) continue;
                    pieces.add(new EchoPlatform.Piece(x, y, z, state));
                    remove.add(pos);
                }
                // рваное каменное дно острова
                int depth = (int) ((r - 2 - d) * 0.55) + random.nextInt(2);
                for (int k = 0; k < depth; k++) {
                    if (d < r - 4 && k > 0 && k < depth - 2) continue; // внутри пусто, всё равно не видно
                    BlockState rock = random.nextInt(9) == 0 ? Blocks.CRYING_OBSIDIAN.defaultBlockState()
                            : random.nextBoolean() ? Blocks.BLACKSTONE.defaultBlockState()
                            : Blocks.DEEPSLATE.defaultBlockState();
                    pieces.add(new EchoPlatform.Piece(x, -2 - k, z, rock));
                }
            }
        }
        EchoPlatform platform = EchoesMod.PLATFORM.create(world);
        if (platform == null) return;
        platform.init(floor, liftHeight, pieces);

        List<Player> riders = world.getEntitiesOfClass(Player.class, AABB.ofSize(floorCenter(), 52, 30, 52),
                p -> p.isAlive() && !p.isSpectator());
        islandOld.clear();
        islandNew.clear();
        for (BlockPos pos : remove) {
            BlockState state = world.getBlockState(pos);
            if (!state.is(EchoesMod.RESONATOR)) islandOld.put(pos, state); // резонаторы ставятся заново
        }
        for (EchoPlatform.Piece piece : pieces) {
            islandNew.put(floor.offset(piece.x(), piece.y() + liftHeight, piece.z()), piece.state());
        }
        for (BlockPos pos : remove) {
            world.setBlock(pos, Blocks.AIR.defaultBlockState(), Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE);
        }
        world.addFreshEntity(platform);
        for (Player p : riders) {
            Vec3 off = new Vec3(p.getX() - platform.getX(), 0, p.getZ() - platform.getZ());
            if (off.length() > r - 3) off = off.normalize().scale(r - 3);
            p.stopRiding();
            p.teleportTo(platform.getX() + off.x, floor.getY() + 1, platform.getZ() + off.z);
            p.startRiding(platform, true);
        }
        for (int i = 0; i < resonators.size(); i++) {
            resonators.set(i, resonators.get(i).above(liftHeight));
        }
        home = home.above(liftHeight);
        lifted = true;
    }

    private boolean isOnIsland(Player p) {
        return p.isAlive() && !p.isSpectator() && p.getY() > home.getY() - 12 && p.getY() < home.getY() + 40
                && Math.hypot(p.getX() - home.getX(), p.getZ() - home.getZ()) < 48;
    }

    /**
     * Следит за теми, кто дерётся на острове. Упавших возвращает (с уроном), вернувшихся после смерти
     * поднимает к союзникам, а если наверху не осталось никого живого, сбрасывает бой.
     */
    private boolean tickIsland(ServerLevel world) {
        Vec3 center = floorCenter();
        boolean occupied = world.players().stream().anyMatch(this::isOnIsland);
        for (ServerPlayer p : world.players()) {
            UUID id = p.getUUID();
            if (!p.isAlive()) {
                if (onIsland.remove(id) && occupied) {
                    p.sendSystemMessage(Component.translatable("message.echoes.rejoin"));
                }
                continue;
            }
            if (!p.isCreative() && !p.isSpectator() && p.getY() <= home.getY() - 12
                    && Math.hypot(p.getX() - center.x, p.getZ() - center.z) < 48) {
                boolean fell = onIsland.contains(id);
                if (fell || occupied) {
                    p.teleportTo(center.x, center.y + 1, center.z);
                    p.resetFallDistance();
                    if (fell) p.hurt(damageSources().magic(), 8);
                    playSound(SoundEvents.ENDERMAN_TELEPORT, 3.0f, 0.7f);
                }
            }
            if (isOnIsland(p)) {
                onIsland.add(id);
                participants.add(id);
            }
        }
        boolean anyone = world.players().stream().anyMatch(this::isOnIsland);
        emptyTicks = anyone ? 0 : emptyTicks + 1;
        // tickCount: после загрузки мира даём игрокам время появиться
        if (emptyTicks > 10 && tickCount > 100 && !islandNew.isEmpty()) {
            resetFight(world);
            return true;
        }
        return false;
    }

    // все погибли на 3 фазе: арена на место, дракон снова во 2 фазе
    private void resetFight(ServerLevel world) {
        broken.forEach((pos, change) -> restore(world, pos, change));
        broken.clear();
        clearAttacks();
        history.clear();
        for (Entity e : world.getEntitiesOfClass(EchoOrb.class, getBoundingBox().inflate(96))) e.discard();
        for (BlockPos pos : resonators) {
            if (world.getBlockState(pos).is(EchoesMod.RESONATOR)) world.removeBlock(pos, false);
        }
        resonators.clear();

        int ground = home.getY() - liftHeight;
        // вещи и опыт погибших переезжают вниз вместе с ареной
        AABB area = new AABB(home.getX() - 28, ground - 4, home.getZ() - 28,
                home.getX() + 29, home.getY() + 20, home.getZ() + 29);
        for (ItemEntity item : world.getEntitiesOfClass(ItemEntity.class, area)) {
            item.teleportTo(item.getX(), ground + 0.5, item.getZ());
            item.setDeltaMovement(Vec3.ZERO);
            item.setExtendedLifetime();
        }
        for (ExperienceOrb xp : world.getEntitiesOfClass(ExperienceOrb.class, area)) {
            xp.teleportTo(xp.getX(), ground + 0.5, xp.getZ());
        }

        int flags = Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE;
        islandNew.forEach((pos, state) -> {
            // то, что игроки поставили сами, не трогаем
            if (world.getBlockState(pos).is(state.getBlock())) world.setBlock(pos, Blocks.AIR.defaultBlockState(), flags);
        });
        islandOld.forEach((pos, state) -> {
            if (world.getBlockState(pos).canBeReplaced()) world.setBlock(pos, state, flags);
        });
        islandNew.clear();
        islandOld.clear();
        onIsland.clear();
        home = home.below(liftHeight);
        lifted = false;
        emptyTicks = 0;

        Vec3 center = floorCenter();
        // кто стоял в кратере, не должен застрять в вернувшемся полу
        for (ServerPlayer p : world.players()) {
            if (!p.isSpectator() && p.getY() >= ground - 3 && p.getY() < ground
                    && Math.hypot(p.getX() - center.x, p.getZ() - center.z) < PLATFORM_RADIUS + 1) {
                p.teleportTo(p.getX(), ground + 0.1, p.getZ());
            }
        }

        phase = 2;
        setHealth(500);
        finaleDone = false;
        rageCooldown = 600;
        echoCooldown = 200;
        tailCooldown = 0;
        setTarget(null);
        setPos(center.add(0, 4, 0));
        setDeltaMovement(Vec3.ZERO);
        setState(IDLE, 60);
        placeResonators(world);
        for (UUID id : participants) {
            ServerPlayer p = world.getServer().getPlayerList().getPlayer(id);
            if (p != null) p.sendSystemMessage(Component.translatable("message.echoes.wipe"));
        }
        participants.clear();
        playSound(SoundEvents.ENDER_DRAGON_GROWL, 4.0f, 0.5f);
    }

    @Override
    public void die(DamageSource source) {
        super.die(source);
        if (lifted && level() instanceof ServerLevel world) {
            // чтобы можно было спуститься вниз
            for (Player p : fighters(world)) p.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 1200));
        }
    }

    @Override
    public ItemEntity spawnAtLocation(ItemStack stack, float offsetY) {
        if (!lifted || level().isClientSide || stack.isEmpty()) return super.spawnAtLocation(stack, offsetY);
        // с летающей арены добыча не должна улетать вниз
        ItemEntity item = new ItemEntity(level(), home.getX() + 0.5, home.getY() + 1.5, home.getZ() + 0.5, stack);
        item.setDefaultPickUpDelay();
        level().addFreshEntity(item);
        return item;
    }

    private void clearAttacks() {
        dashes = 0;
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
        if (!source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            if (getAttackState() == CINEMATIC) return false;
            if (getAttackState() == HELL || getAttackState() == ORBIT) amount *= 0.35f;
        }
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
            // на арене ставим прямо на пол: над ним нависают рёбра, карта высот увела бы на них
            BlockPos pos = arena ? home.offset(o[0], 0, o[1])
                    : world.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, home.offset(o[0], 0, o[1]));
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

    private static void saveBlocks(CompoundTag nbt, String key, Map<BlockPos, BlockState> blocks) {
        List<Map.Entry<BlockPos, BlockState>> list = new ArrayList<>(blocks.entrySet());
        nbt.putLongArray(key + "Pos", list.stream().mapToLong(e -> e.getKey().asLong()).toArray());
        nbt.putIntArray(key + "State", list.stream().mapToInt(e -> Block.getId(e.getValue())).toArray());
    }

    private static void loadBlocks(CompoundTag nbt, String key, Map<BlockPos, BlockState> blocks) {
        long[] positions = nbt.getLongArray(key + "Pos");
        int[] states = nbt.getIntArray(key + "State");
        blocks.clear();
        for (int i = 0; i < Math.min(positions.length, states.length); i++) {
            blocks.put(BlockPos.of(positions[i]), Block.stateById(states[i]));
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag nbt) {
        super.addAdditionalSaveData(nbt);
        nbt.putInt("Phase", phase);
        nbt.putBoolean("Arena", arena);
        nbt.putBoolean("Lifted", lifted);
        nbt.putInt("LiftHeight", liftHeight);
        saveBlocks(nbt, "IslandOld", islandOld);
        saveBlocks(nbt, "IslandNew", islandNew);
        nbt.putBoolean("OpeningDone", openingDone);
        nbt.putBoolean("FinaleDone", finaleDone);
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
        lifted = nbt.getBoolean("Lifted");
        liftHeight = nbt.getInt("LiftHeight");
        loadBlocks(nbt, "IslandOld", islandOld);
        loadBlocks(nbt, "IslandNew", islandNew);
        openingDone = nbt.getBoolean("OpeningDone");
        finaleDone = nbt.getBoolean("FinaleDone");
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
