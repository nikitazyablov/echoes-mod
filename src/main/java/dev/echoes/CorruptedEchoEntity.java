package dev.echoes;

import net.minecraft.entity.EntityType;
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
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import org.joml.Vector3f;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class CorruptedEchoEntity extends HostileEntity {
    public static final int IDLE = 0, TELEGRAPH = 1, BEAM = 2, SLAM = 3, VOLLEY = 4, STUNNED = 5;

    private static final TrackedData<Integer> STATE =
            DataTracker.registerData(CorruptedEchoEntity.class, TrackedDataHandlerRegistry.INTEGER);
    private static final ParticleEffect PURPLE = new DustParticleEffect(new Vector3f(0.6f, 0.1f, 1.0f), 1.6f);
    private static final ParticleEffect CYAN = new DustParticleEffect(new Vector3f(0.1f, 0.9f, 0.9f), 1.2f);

    private final ServerBossBar bossBar =
            new ServerBossBar(getDisplayName(), BossBar.Color.PURPLE, BossBar.Style.NOTCHED_10);
    private final ArrayDeque<Vec3d> history = new ArrayDeque<>();
    private final List<Shard> shards = new ArrayList<>();
    private int timer = 60;
    private int nextAttack = BEAM;
    private int attackIndex = 0;
    private int phase = 1;
    private int echoCooldown = 260;
    private int echoTimer = 0;
    private Vec3d echoPos;
    private Vec3d aim = Vec3d.ZERO;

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
    }

    public int getAttackState() {
        return dataTracker.get(STATE);
    }

    private void setState(int state, int ticks) {
        dataTracker.set(STATE, state);
        timer = ticks;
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

        int newPhase = getHealth() > 500 ? 1 : getHealth() > 250 ? 2 : 3;
        if (newPhase > phase) {
            phase = newPhase;
            shards.clear();
            echoTimer = 0;
            setState(STUNNED, 60);
            playSound(SoundEvents.ENTITY_ENDER_DRAGON_GROWL, 3.0f, 0.6f);
        }

        tickShards(world);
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
            shards.clear();
            echoTimer = 0;
            setState(IDLE, 40);
            return;
        }

        getLookControl().lookAt(target, 30, 30);
        setYaw((float) Math.toDegrees(Math.atan2(-(target.getX() - getX()), target.getZ() - getZ())));
        setBodyYaw(getYaw());
        setHeadYaw(getYaw());
        tickEcho(world, target.getPos());

        switch (getAttackState()) {
            case IDLE -> {
                // держится на расстоянии около 8 блоков и чуть выше цели
                Vec3d away = getPos().subtract(target.getPos()).multiply(1, 0, 1).normalize();
                Vec3d goal = target.getPos().add(away.multiply(11)).add(0, 1, 0);
                Vec3d move = goal.subtract(getPos());
                if (move.length() > 1) setVelocity(move.normalize().multiply(0.12 + phase * 0.05));
                if (--timer <= 0) {
                    int[] order = {BEAM, SLAM, VOLLEY};
                    nextAttack = order[attackIndex++ % order.length];
                    aim = target.getPos();
                    setState(TELEGRAPH, 22);
                    playSound(SoundEvents.ENTITY_WARDEN_SONIC_CHARGE, 3.0f, 0.8f);
                }
            }
            case TELEGRAPH -> {
                setVelocity(Vec3d.ZERO);
                ring(world, aim, nextAttack == SLAM ? 4 : 1.5);
                if (--timer <= 0) {
                    setState(nextAttack, nextAttack == BEAM ? 50 : 15);
                    if (nextAttack == SLAM) slam(world);
                    if (nextAttack == VOLLEY) volley(target.getEyePos());
                }
            }
            case BEAM -> {
                setVelocity(Vec3d.ZERO);
                beam(world, target.getPos().add(0, 1, 0));
                if (--timer <= 0) cooldown();
            }
            default -> {
                setVelocity(Vec3d.ZERO);
                if (--timer <= 0) cooldown();
            }
        }
    }

    private void cooldown() {
        setState(IDLE, 70 - phase * 12);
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
    }

    private void beam(ServerWorld world, Vec3d wanted) {
        // луч догоняет цель с ограниченной скоростью, от него можно убежать
        Vec3d delta = wanted.subtract(aim);
        double speed = 0.18 + phase * 0.05;
        aim = delta.length() <= speed ? wanted : aim.add(delta.normalize().multiply(speed));

        Vec3d start = mouth();
        // за спину из пасти не стреляем: слишком близкую точку отодвигаем вперёд
        Vec3d point = aim;
        if (Math.hypot(aim.x - getX(), aim.z - getZ()) < 6.5) {
            point = getPos().add(forward().multiply(6.5)).add(0, aim.y - getY(), 0);
        }
        Vec3d dir = point.subtract(start).normalize();
        Vec3d end = start.add(dir.multiply(40));
        HitResult hit = world.raycast(new RaycastContext(start, end,
                RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, this));
        double length = hit.getPos().distanceTo(start);
        for (double d = 0.2; d < length; d += 0.5) {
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

    // пасть на модели в позе атаки (считается в tools/gen_model.py)
    private Vec3d mouth() {
        return getPos().add(forward().multiply(5.28)).add(0, 2.43, 0);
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
                    p.damage(getDamageSources().mobAttack(this), 7);
                    done = true;
                }
            }
            s.pos = next;
            world.spawnParticles(CYAN, next.x, next.y, next.z, 4, 0.08, 0.08, 0.08, 0);
            if (done) it.remove();
        }
    }

    // Эхо-повтор: силуэт там, где игрок стоял 3 секунды назад, через 2 секунды взрывается
    private void tickEcho(ServerWorld world, Vec3d targetPos) {
        history.addLast(targetPos);
        if (history.size() > 60) history.removeFirst();

        if (echoTimer > 0) {
            for (double y = 0; y < 2; y += 0.25) {
                world.spawnParticles(y % 0.5 == 0 ? PURPLE : CYAN, echoPos.x, echoPos.y + y, echoPos.z,
                        2, 0.2, 0.05, 0.2, 0);
            }
            if (--echoTimer == 0) {
                world.spawnParticles(ParticleTypes.SWEEP_ATTACK, echoPos.x, echoPos.y + 1, echoPos.z, 6, 1, 0.5, 1, 0);
                playSound(SoundEvents.ENTITY_PLAYER_ATTACK_SWEEP, 3.0f, 0.5f);
                hurtAround(world, echoPos, 2.5, 10);
            }
        } else if (--echoCooldown <= 0 && history.size() >= 60) {
            echoPos = history.peekFirst();
            echoTimer = 40;
            echoCooldown = 300 - phase * 60;
        }
    }

    @Override
    public boolean damage(DamageSource source, float amount) {
        if (getAttackState() == STUNNED) amount *= 1.5f;
        return super.damage(source, amount);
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
