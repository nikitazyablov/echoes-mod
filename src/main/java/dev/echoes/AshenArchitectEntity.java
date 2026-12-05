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
import net.minecraft.world.phys.Vec3;

/** Пепельный Архитектор, «сток»: ходит, дышит и бьёт молотом. Спецатаки и фазы появятся позже. */
public class AshenArchitectEntity extends Monster {
    /** длина замаха и тик, на котором молот касается пола */
    public static final int SWING = 40;
    public static final int IMPACT = 22;
    private static final byte SWING_EVENT = 70;

    private final ServerBossEvent bossBar = new ServerBossEvent(
            Component.translatable("entity.echoes.ashen_architect"),
            BossEvent.BossBarColor.RED, BossEvent.BossBarOverlay.NOTCHED_10);
    private int swingTicks;
    /** куда смотрит замах: после начала удара босс больше не крутится */
    private float swingYaw;

    public AshenArchitectEntity(EntityType<? extends AshenArchitectEntity> type, Level level) {
        super(type, level);
        xpReward = 500;
        setPersistenceRequired();
        // колосс не разворачивается мгновенно и стоит на месте, пока бьёт
        moveControl = new MoveControl(this) {
            @Override
            public void tick() {
                if (swingTicks > 0) {
                    mob.setZza(0);
                    mob.setXxa(0);
                    mob.setSpeed(0);
                    return;
                }
                float before = mob.getYRot();
                super.tick();
                mob.setYRot(Mth.approachDegrees(before, mob.getYRot(), 6));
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
                .add(Attributes.STEP_HEIGHT, 1.25)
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
        if (swingTicks == 0) {
            swingTicks = SWING;
            swingYaw = yBodyRot;
            level().broadcastEntityEvent(this, SWING_EVENT);
            playSound(SoundEvents.BLASTFURNACE_FIRE_CRACKLE, 3.0f, 0.5f);
        }
        return false;
    }

    @Override
    public void handleEntityEvent(byte id) {
        if (id == SWING_EVENT) swingTicks = SWING;
        else super.handleEntityEvent(id);
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (swingTicks > 0 && isAlive()) {
            if (SWING - swingTicks == IMPACT && !level().isClientSide) slam();
            if (!level().isClientSide) aimSwing();
            swingTicks--;
        }
        if (level().isClientSide && isAlive()) smoke();
    }

    /** первую половину замаха доворачивается за целью, потом направление зафиксировано */
    private void aimSwing() {
        getNavigation().stop();
        LivingEntity target = getTarget();
        if (target != null && SWING - swingTicks < IMPACT - 8) {
            float wanted = (float) (Mth.atan2(target.getZ() - getZ(), target.getX() - getX()) * Mth.RAD_TO_DEG) - 90;
            swingYaw = Mth.approachDegrees(swingYaw, wanted, 7);
        }
        setYRot(swingYaw);
        yBodyRot = swingYaw;
        yHeadRot = swingYaw;
    }

    private void slam() {
        ServerLevel level = (ServerLevel) level();
        Vec3 forward = Vec3.directionFromRotation(0, yBodyRot);
        Vec3 point = position().add(forward.scale(2.8));
        BlockState floor = level.getBlockState(BlockPos.containing(point.x, getY() - 0.5, point.z));
        if (floor.isAir()) floor = Blocks.BLACKSTONE.defaultBlockState();
        level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, floor),
                point.x, getY() + 0.2, point.z, 60, 1.2, 0.2, 1.2, 0.15);
        level.sendParticles(ParticleTypes.LAVA, point.x, getY() + 0.3, point.z, 12, 0.8, 0.1, 0.8, 0);
        playSound(SoundEvents.ANVIL_LAND, 2.0f, 0.5f);

        for (LivingEntity victim : level.getEntitiesOfClass(LivingEntity.class,
                getBoundingBox().inflate(4.0), e -> e != this && e.isAlive())) {
            if (victim.position().subtract(point).horizontalDistance() > 2.8) continue;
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
            Vec3 pipe = position().add(forward.scale(-1.7)).add(side.scale((random.nextInt(3) - 1) * 0.9));
            level().addParticle(ParticleTypes.LARGE_SMOKE, pipe.x, getY() + 5.6, pipe.z, 0, 0.07, 0);
        }
        if (random.nextInt(5) == 0) {
            Vec3 furnace = position().add(forward.scale(1.1)).add(side.scale((random.nextDouble() - 0.5)));
            level().addParticle(ParticleTypes.SMALL_FLAME, furnace.x, getY() + 3.4 + random.nextDouble(), furnace.z,
                    forward.x * 0.03, 0.02, forward.z * 0.03);
        }
        if (random.nextInt(3) == 0) {
            level().addParticle(ParticleTypes.WHITE_ASH, getRandomX(1.4), getRandomY() + 1, getRandomZ(1.4), 0, 0, 0);
        }
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        bossBar.setProgress(getHealth() / getMaxHealth());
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
