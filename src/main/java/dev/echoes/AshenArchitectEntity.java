package dev.echoes;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.BossEvent;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.List;

/** Пепельный Архитектор: бьёт молотом и хватает игрока клешнёй, чтобы ударить по голове. Фазы появятся позже. */
public class AshenArchitectEntity extends Monster {
    /** длина замаха и тик, на котором молот касается пола */
    public static final int SWING = 40;
    public static final int IMPACT = 22;
    private static final byte SWING_EVENT = 70;
    /** захват: вся длина, длина при промахе, тик хватания и тик удара по голове */
    public static final int GRAB = 74;
    public static final int GRAB_MISS = 34;
    public static final int GRAB_CATCH = 14;
    public static final int GRAB_SMASH = 52;
    private static final byte GRAB_EVENT = 71;
    private static final byte MISS_EVENT = 72;
    private static final float GRAB_DAMAGE = 20;
    private static final int GRAB_COOLDOWN = 20 * 12;
    /** сколько урона должны нанести союзники, чтобы он выпустил игрока */
    private static final float FREE_DAMAGE = 30;

    // где держать игрока на тиках 14..52: {влево, вверх, вперёд}; посчитано из поз клешни
    private static final float[][] HOLD = {
            {0.33f, 1.91f, 5.48f}, {0.34f, 1.93f, 5.47f}, {0.35f, 1.98f, 5.45f}, {0.37f, 2.07f, 5.41f},
            {0.39f, 2.19f, 5.37f}, {0.41f, 2.33f, 5.31f}, {0.44f, 2.52f, 5.25f}, {0.46f, 2.73f, 5.19f},
            {0.49f, 2.96f, 5.13f}, {0.52f, 3.22f, 5.06f}, {0.54f, 3.49f, 5.00f}, {0.57f, 3.76f, 4.93f},
            {0.60f, 4.02f, 4.87f}, {0.64f, 4.27f, 4.80f}, {0.67f, 4.50f, 4.74f}, {0.70f, 4.69f, 4.69f},
            {0.73f, 4.84f, 4.64f}, {0.75f, 4.94f, 4.61f}, {0.75f, 4.98f, 4.60f}, {0.75f, 4.98f, 4.60f},
            {0.75f, 5.01f, 4.60f}, {0.75f, 5.05f, 4.59f}, {0.75f, 5.10f, 4.59f}, {0.75f, 5.16f, 4.58f},
            {0.75f, 5.22f, 4.57f}, {0.76f, 5.29f, 4.56f}, {0.76f, 5.36f, 4.56f}, {0.76f, 5.42f, 4.55f},
            {0.76f, 5.48f, 4.54f}, {0.76f, 5.53f, 4.53f}, {0.76f, 5.57f, 4.52f}, {0.76f, 5.59f, 4.52f},
            {0.76f, 5.60f, 4.52f}, {0.76f, 5.60f, 4.52f}, {0.76f, 5.56f, 4.53f}, {0.76f, 5.46f, 4.55f},
            {0.75f, 5.27f, 4.58f}, {0.75f, 4.95f, 4.62f}, {0.75f, 4.46f, 4.65f},
    };

    private final ServerBossEvent bossBar = new ServerBossEvent(
            Component.translatable("entity.echoes.ashen_architect"),
            BossEvent.BossBarColor.RED, BossEvent.BossBarOverlay.NOTCHED_10);
    private int swingTicks;
    /** куда смотрит замах: после начала удара босс больше не крутится */
    private float swingYaw;

    private int grabTicks;
    private boolean grabMissed;
    private int grabCooldown = 20 * 6;
    private int victimId = -1;
    private float freeDamage;
    /** пока true, игрока можно снять с клешни */
    private boolean releasing;

    public AshenArchitectEntity(EntityType<? extends AshenArchitectEntity> type, Level level) {
        super(type, level);
        xpReward = 500;
        setPersistenceRequired();
        // колосс не разворачивается мгновенно и стоит на месте, пока бьёт
        moveControl = new MoveControl(this) {
            @Override
            public void tick() {
                if (attacking()) {
                    mob.setZza(0);
                    mob.setXxa(0);
                    mob.setSpeed(0);
                    return;
                }
                float before = mob.getYRot();
                super.tick();
                float turn = Mth.wrapDegrees(mob.getYRot() - before);
                mob.setYRot(Mth.approachDegrees(before, mob.getYRot(), 9));
                // сначала разворачивается, потом идёт: иначе уезжает по дуге, как будто что-то обходит
                float lag = Math.abs(turn) - 9;
                if (lag > 8) mob.setSpeed(mob.getSpeed() * Mth.clamp(1 - lag / 60f, 0.15f, 1f));
            }
        };
    }

    @Override
    public int getHeadRotSpeed() {
        return 4;
    }

    @Override
    public int getMaxHeadYRot() {
        return 40;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 950)
                .add(Attributes.MOVEMENT_SPEED, 0.22)
                .add(Attributes.ATTACK_DAMAGE, 16)
                .add(Attributes.ARMOR, 8)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0)
                .add(Attributes.STEP_HEIGHT, 2.0)
                .add(Attributes.FOLLOW_RANGE, 40);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.0, true));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.7));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 20));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    /** Сколько тиков прошло с начала замаха; 0, если босс не бьёт. */
    public float swingProgress(float partialTick) {
        return swingTicks > 0 ? SWING - swingTicks + partialTick : 0;
    }

    /** Урон не мгновенный: сначала замах, чтобы удар можно было увидеть и отойти. */
    @Override
    public boolean doHurtTarget(Entity target) {
        if (!attacking()) {
            swingTicks = SWING;
            swingYaw = yBodyRot;
            level().broadcastEntityEvent(this, SWING_EVENT);
            playSound(SoundEvents.BLASTFURNACE_FIRE_CRACKLE, 3.0f, 0.5f);
        }
        return false;
    }

    @Override
    public void handleEntityEvent(byte id) {
        if (id == SWING_EVENT) {
            swingTicks = SWING;
        } else if (id == GRAB_EVENT) {
            grabTicks = GRAB;
            grabMissed = false;
        } else if (id == MISS_EVENT) {
            grabMissed = true;
            grabTicks = GRAB_MISS - GRAB_CATCH;
        } else {
            super.handleEntityEvent(id);
        }
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (swingTicks > 0 && isAlive()) {
            if (SWING - swingTicks == IMPACT && !level().isClientSide) slam();
            if (!level().isClientSide) aim(getTarget(), SWING - swingTicks < IMPACT - 8);
            swingTicks--;
        }
        if (grabTicks > 0 && isAlive()) {
            if (!level().isClientSide) grabStep();
            grabTicks--;
        } else if (!level().isClientSide && !getPassengers().isEmpty()) {
            release();
        }
        if (level().isClientSide && isAlive()) smoke();
    }

    /** в начале атаки доворачивается за целью, потом направление зафиксировано */
    private void aim(Entity target, boolean follow) {
        getNavigation().stop();
        if (target != null && follow) swingYaw = Mth.approachDegrees(swingYaw, yawTo(target), 7);
        setYRot(swingYaw);
        yBodyRot = swingYaw;
        yHeadRot = swingYaw;
    }

    private float yawTo(Entity target) {
        return (float) (Mth.atan2(target.getZ() - getZ(), target.getX() - getX()) * Mth.RAD_TO_DEG) - 90;
    }

    private boolean attacking() {
        return swingTicks > 0 || grabTicks > 0;
    }

    /** во время атаки корпус смотрит ровно туда же, куда и сервер, иначе клешня и игрок разъедутся */
    @Override
    protected float tickHeadTurn(float yRot, float animStep) {
        if (attacking()) {
            yBodyRot = getYRot();
            yHeadRot = getYRot();
            return animStep;
        }
        return super.tickHeadTurn(yRot, animStep);
    }

    // ---------- захват ----------

    /** Сколько тиков прошло с начала захвата; 0, если босс не хватает. */
    public float grabProgress(float partialTick) {
        if (grabTicks <= 0) return 0;
        return (grabMissed ? GRAB_MISS : GRAB) - grabTicks + partialTick;
    }

    public boolean grabMissed() {
        return grabMissed;
    }

    public boolean isReleasing() {
        return releasing;
    }

    private static boolean canGrab(Player player) {
        return player.isAlive() && !player.isCreative() && !player.isSpectator() && !player.isPassenger();
    }

    private void tryStartGrab() {
        if (grabCooldown > 0) {
            grabCooldown--;
            return;
        }
        if (attacking() || getTarget() == null) return;
        List<Player> near = level().getEntitiesOfClass(Player.class, getBoundingBox().inflate(7.0),
                p -> canGrab(p) && distanceToSqr(p) < 81 && hasLineOfSight(p));
        if (near.isEmpty()) return;
        Player victim = near.get(random.nextInt(near.size()));
        victimId = victim.getId();
        grabTicks = GRAB;
        grabMissed = false;
        freeDamage = 0;
        swingYaw = yBodyRot;
        level().broadcastEntityEvent(this, GRAB_EVENT);
        playSound(SoundEvents.CHAIN_BREAK, 3.0f, 0.5f);
    }

    private void grabStep() {
        int t = GRAB - grabTicks;
        if (grabMissed) {
            aim(null, false);
            return;
        }
        Entity victim = level().getEntity(victimId);
        aim(victim, t < GRAB_CATCH - 4);
        if (t == GRAB_CATCH) {
            if (victim instanceof Player player && canGrab(player) && inReach(player) && player.startRiding(this, true)) {
                playSound(SoundEvents.CHAIN_PLACE, 3.0f, 0.5f);
                playSound(SoundEvents.IRON_GOLEM_ATTACK, 2.0f, 0.5f);
            } else {
                grabMissed = true;
                grabTicks = GRAB_MISS - GRAB_CATCH;
                grabCooldown = GRAB_COOLDOWN / 2;
                level().broadcastEntityEvent(this, MISS_EVENT);
            }
        } else if (t == GRAB_SMASH) {
            smashHead();
        }
        if (t == GRAB - 1) grabCooldown = GRAB_COOLDOWN;
    }

    /** клешня достаёт только перед собой: отбежал или ушёл вбок — промах */
    private boolean inReach(Entity target) {
        Vec3 forward = Vec3.directionFromRotation(0, yBodyRot);
        Vec3 left = new Vec3(forward.z, 0, -forward.x);
        Vec3 to = target.position().subtract(position());
        double ahead = to.dot(forward);
        double side = to.dot(left);
        return ahead > 0 && ahead < 7.5 && Math.abs(side - 0.4) < 2.4 && Math.abs(to.y) < 3.5;
    }

    private void smashHead() {
        playSound(SoundEvents.ANVIL_LAND, 3.0f, 0.6f);
        if (!(getFirstPassenger() instanceof LivingEntity victim)) return; // вырвали из клешни — бьёт мимо
        Vec3 forward = Vec3.directionFromRotation(0, yBodyRot);
        ServerLevel level = (ServerLevel) level();
        level.sendParticles(ParticleTypes.CRIT, victim.getX(), victim.getY() + 1.8, victim.getZ(), 40, 0.4, 0.2, 0.4, 0.6);
        level.sendParticles(ParticleTypes.LAVA, victim.getX(), victim.getY() + 1.8, victim.getZ(), 10, 0.3, 0.1, 0.3, 0);
        release();
        if (victim.hurt(damageSources().mobAttack(this), GRAB_DAMAGE)) {
            victim.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 100), this);
        }
        victim.setDeltaMovement(forward.x * 0.9, 0.15, forward.z * 0.9);
        victim.hurtMarked = true;
    }

    public void release() {
        releasing = true;
        ejectPassengers();
        releasing = false;
    }

    @Override
    protected void positionRider(Entity passenger, Entity.MoveFunction move) {
        int index = Mth.clamp((grabMissed ? 0 : GRAB - grabTicks) - GRAB_CATCH, 0, HOLD.length - 1);
        float[] at = HOLD[index];
        Vec3 forward = Vec3.directionFromRotation(0, yBodyRot);
        Vec3 left = new Vec3(forward.z, 0, -forward.x);
        Vec3 point = position().add(left.scale(at[0])).add(0, at[1], 0).add(forward.scale(at[2]));
        move.accept(passenger, point.x, point.y, point.z);
    }

    /** игрок висит в клешне, а не сидит верхом */
    @Override
    public boolean shouldRiderSit() {
        return false;
    }

    @Override
    public LivingEntity getControllingPassenger() {
        return null;
    }

    /** отпускает там, где держал, а не закидывает себе на макушку */
    @Override
    public Vec3 getDismountLocationForPassenger(LivingEntity passenger) {
        return passenger.position();
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        float before = getHealth();
        boolean hurt = super.hurt(source, amount);
        Entity held = getFirstPassenger();
        if (hurt && !level().isClientSide && held != null
                && source.getEntity() instanceof Player helper && helper != held) {
            freeDamage += before - getHealth();
            if (freeDamage >= FREE_DAMAGE) {
                release();
                playSound(SoundEvents.CHAIN_BREAK, 3.0f, 0.8f);
            }
        }
        return hurt;
    }

    @Override
    public void die(DamageSource source) {
        if (!level().isClientSide) release();
        super.die(source);
    }

    // ---------- удар молотом ----------

    @Override
    public boolean isWithinMeleeAttackRange(LivingEntity target) {
        Vec3 to = target.position().subtract(position());
        return to.horizontalDistance() < 7.5 && Math.abs(to.y) < 4;
    }

    private void slam() {
        ServerLevel level = (ServerLevel) level();
        Vec3 forward = Vec3.directionFromRotation(0, yBodyRot);
        // боёк падает чуть правее и в 6 блоках впереди
        Vec3 point = position().add(forward.scale(5.9)).add(new Vec3(-forward.z, 0, forward.x).scale(0.8));
        BlockState floor = level.getBlockState(BlockPos.containing(point.x, getY() - 0.5, point.z));
        if (floor.isAir()) floor = Blocks.BLACKSTONE.defaultBlockState();
        level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, floor),
                point.x, getY() + 0.2, point.z, 60, 1.2, 0.2, 1.2, 0.15);
        level.sendParticles(ParticleTypes.LAVA, point.x, getY() + 0.3, point.z, 12, 0.8, 0.1, 0.8, 0);
        playSound(SoundEvents.ANVIL_LAND, 2.0f, 0.5f);

        for (LivingEntity victim : level.getEntitiesOfClass(LivingEntity.class,
                getBoundingBox().inflate(8.0, 3.0, 8.0), e -> e != this && e.isAlive())) {
            // достаётся всем у бойка и тем, кто прижался спереди под рукоятью
            Vec3 to = victim.position().subtract(position());
            boolean close = to.horizontalDistance() < 4.0 && to.dot(forward) > 0;
            if (!close && victim.position().subtract(point).horizontalDistance() > 3.5) continue;
            if (victim.hurt(damageSources().mobAttack(this), (float) getAttributeValue(Attributes.ATTACK_DAMAGE))) {
                victim.push(forward.x * 0.8, 0.55, forward.z * 0.8);
                victim.hurtMarked = true;
            }
        }
    }

    /** дым из труб на спине и искры из горнила */
    private void smoke() {
        Vec3 forward = Vec3.directionFromRotation(0, yBodyRot);
        Vec3 side = new Vec3(-forward.z, 0, forward.x);
        if (tickCount % 3 == 0) {
            Vec3 pipe = position().add(forward.scale(-1.3)).add(side.scale((random.nextInt(3) - 1) * 1.4));
            level().addParticle(ParticleTypes.LARGE_SMOKE, pipe.x, getY() + 10.1, pipe.z, 0, 0.07, 0);
        }
        if (random.nextInt(5) == 0) {
            Vec3 furnace = position().add(forward.scale(1.9)).add(side.scale((random.nextDouble() - 0.5) * 1.2));
            level().addParticle(ParticleTypes.SMALL_FLAME, furnace.x, getY() + 5.6 + random.nextDouble(), furnace.z,
                    forward.x * 0.03, 0.02, forward.z * 0.03);
        }
        if (random.nextInt(3) == 0) {
            level().addParticle(ParticleTypes.WHITE_ASH, getRandomX(1.2), getRandomY() + 1, getRandomZ(1.2), 0, 0, 0);
        }
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        tryStartGrab();
        bossBar.setProgress(getHealth() / getMaxHealth());
    }

    @Override
    public AABB getBoundingBoxForCulling() {
        return super.getBoundingBoxForCulling().inflate(6, 3, 6);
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

    @Override
    public boolean causeFallDamage(float distance, float multiplier, DamageSource source) {
        return false;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.BLASTFURNACE_FIRE_CRACKLE;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.IRON_GOLEM_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.IRON_GOLEM_DEATH;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        playSound(SoundEvents.IRON_GOLEM_STEP, 1.5f, 0.6f);
    }

    @Override
    public float getVoicePitch() {
        return 0.6f;
    }
}
