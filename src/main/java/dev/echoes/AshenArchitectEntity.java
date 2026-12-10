package dev.echoes;

import dev.echoes.world.FoundryArena;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.MagmaCube;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/**
 * Пепельный Архитектор. Три фазы (950, 600 и 250 HP).
 * Атаки: удар кувалдой, хук (цепь с клешнёй, как у Пуджа: притягивает и бьёт по голове),
 * огненные трещины, базальтовые стены, ударная волна по земле.
 */
public class AshenArchitectEntity extends Monster {
    /** длина замаха и тик, на котором молот касается пола */
    public static final int SWING = 40;
    public static final int IMPACT = 22;
    private static final byte SWING_EVENT = 70;

    /** шагов-циклов на единицу limbSwing и доля цикла, когда нога в воздухе: общие для модели и пыли из-под ног */
    public static final float STEP_K = 0.042f;
    public static final float STEP_SWING = 0.42f;
    /** клиент ставит сюда реакцию на шаг (тряска камеры), чтобы сущность не знала про клиентские классы */
    public static java.util.function.BiConsumer<AshenArchitectEntity, Float> stepHook;

    public static final int STATE_IDLE = 0;
    public static final int STATE_WINDUP = 1;
    public static final int STATE_FLIGHT = 2;
    public static final int STATE_RETRACT = 3;
    public static final int STATE_PULL = 4;
    public static final int STATE_HOLD = 5;
    public static final int STATE_ROAR = 6;
    public static final int STATE_SWEEP = 7;
    public static final int STATE_BLAST = 8;
    public static final int STATE_RAIN = 9;
    /** оглушён: стоит на колене с открытым горнилом, получает больше урона */
    public static final int STATE_STUN = 10;
    /** кует усиленный молот: стоит и колотит по наковальне, пока его не собьют */
    public static final int STATE_FORGE = 11;
    /** подтягивается хуком к арке у кузницы: замах, полёт крюка, рывок */
    public static final int STATE_ZIP = 12;
    public static final int ZIP_LAUNCH = 12;
    public static final int STUN_LEN = 100;
    public static final int FORGE_LEN = 150;
    public static final int FORGE_CHARGE = 130;
    public static final int FORGE_PERIOD = 13;

    public static final int WINDUP = 12;
    public static final int RETRACT = 14;
    /** захват: общая длина и тик удара по голове */
    public static final int HOLD_LEN = 58;
    public static final int HOLD_SMASH = 40;
    public static final int ROAR_LEN = 70;
    public static final int ROAR_SLAM = 40;
    /** вихрь: раскрутка, вращение, остановка */
    public static final int SWEEP_LEN = 72;
    public static final int SWEEP_FROM = 16;
    public static final int SWEEP_TO = 58;
    /** огненный выдох: накал, струя, передышка */
    public static final int BLAST_LEN = 84;
    public static final int BLAST_FROM = 26;
    public static final int BLAST_TO = 68;
    /** шлаковый дождь: руки вверх, метки, падение */
    public static final int RAIN_LEN = 96;
    public static final int RAIN_CAST = 20;

    private static final int A_HOOK = 0, A_BLAST = 1, A_FISSURE = 2, A_WALLS = 3, A_SWEEP = 4, A_RAIN = 5, A_COMBO = 6, A_FORGE = 7;

    private static final double HOOK_SPEED = 1.3;
    private static final double HOOK_RANGE = 26;
    private static final double HOOK_RADIUS = 0.7;
    private static final int FISSURE_DELAY = 28;
    private static final int WALL_LIFE = 20 * 8;
    private static final float FREE_DAMAGE = 30;
    private static final float[] PHASE_HP = {0, 600, 250};

    private static final EntityDataAccessor<Integer> STATE =
            SynchedEntityData.defineId(AshenArchitectEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> PHASE =
            SynchedEntityData.defineId(AshenArchitectEntity.class, EntityDataSerializers.INT);
    /** сколько ударов осталось у раскалённого молота */
    /** выкованная во 2 фазе броня: 2 = шлем и нагрудник, 1 = только нагрудник, 0 = нет */
    private static final EntityDataAccessor<Integer> ARMOR =
            SynchedEntityData.defineId(AshenArchitectEntity.class, EntityDataSerializers.INT);
    private static final String MINION_TAG = "echoes_architect_minion";
    private static final EntityDataAccessor<Integer> FORGED =
            SynchedEntityData.defineId(AshenArchitectEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Vector3f> HOOK =
            SynchedEntityData.defineId(AshenArchitectEntity.class, EntityDataSerializers.VECTOR3);

    private final ServerBossEvent bossBar = new ServerBossEvent(
            Component.translatable("entity.echoes.ashen_architect"),
            BossEvent.BossBarColor.RED, BossEvent.BossBarOverlay.NOTCHED_10);

    private final ServerBossEvent forgeBar = new ServerBossEvent(
            Component.translatable("bossbar.echoes.forge"),
            BossEvent.BossBarColor.YELLOW, BossEvent.BossBarOverlay.PROGRESS);
    private float forgeDamage;
    private float forgeNeed;
    private boolean collapse;
    private int collapseAge;
    private Vec3 collapseCenter = Vec3.ZERO;
    private int loadCd = 20 * 8;
    /** где стоит Сердце кузни, из которого он вышел (null: босс из яйца, обрушения не будет) */
    private BlockPos home;

    public void setHome(BlockPos pos) {
        home = pos;
    }

    private int swingTicks;
    private int swingKind;
    /** куда смотрит замах: после начала удара босс больше не крутится */
    private float swingYaw;

    /** тиков в текущем состоянии хука/рыка (считают и сервер, и клиент) */
    private int stateTicks;
    private Vec3 hookDir = Vec3.ZERO;
    private Vec3 retractFrom = Vec3.ZERO;
    private int victimId = -1;
    /** где клешня была на прошлом и на этом тике (клиент): чтобы летела плавно */
    private Vec3 hookPrev = Vec3.ZERO;
    private Vec3 hookCur = Vec3.ZERO;
    private float freeDamage;
    /** пока true, игрока можно снять с клешни */
    private boolean releasing;

    /** перезарядки атак (тики) и пауза между любыми двумя атаками */
    private final int[] cds = {20 * 5, 20 * 3, 20 * 9, 20 * 12, 20 * 6, 20 * 8, 20 * 6, 20 * 12};
    private int gap = 20 * 3;
    private int lastAttack = -1;
    private int comboNext = -1;
    private final Set<Integer> sweepHit = new HashSet<>();
    private final List<Meteor> meteors = new ArrayList<>();
    private float prevStep;

    private static final class Meteor {
        final Vec3 pos;
        final int delay;
        int age;

        Meteor(Vec3 pos, int delay) {
            this.pos = pos;
            this.delay = delay;
        }
    }

    private final List<Fissure> fissures = new ArrayList<>();
    private final List<Wall> walls = new ArrayList<>();
    private Vec3 ringOrigin = Vec3.ZERO;
    private int ringAge = -1;
    private final Set<Integer> ringHit = new HashSet<>();

    private static final class Fissure {
        final Vec3 from;
        final Vec3 dir;
        final double length;
        int age;

        Fissure(Vec3 from, Vec3 dir, double length) {
            this.from = from;
            this.dir = dir;
            this.length = length;
        }
    }

    private static final class Wall {
        final List<BlockPos> blocks;
        int ticks;

        Wall(List<BlockPos> blocks, int ticks) {
            this.blocks = blocks;
            this.ticks = ticks;
        }
    }

    public AshenArchitectEntity(EntityType<? extends AshenArchitectEntity> type, Level level) {
        super(type, level);
        forgeBar.setVisible(false);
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
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(STATE, STATE_IDLE);
        builder.define(PHASE, 1);
        builder.define(FORGED, 0);
        builder.define(ARMOR, 0);
        builder.define(HOOK, new Vector3f());
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        super.onSyncedDataUpdated(key);
        if (STATE.equals(key)) stateTicks = 0;
        if (HOOK.equals(key)) {
            hookPrev = hookCur;
            hookCur = hookPos();
        }
    }

    /** клешня сейчас летит на цепи или держит жертву, а не висит на руке */
    public boolean clawThrown() {
        int state = attackState();
        return state == STATE_FLIGHT || state == STATE_RETRACT || state == STATE_PULL
                || (state == STATE_HOLD && stateTicks < HOLD_SMASH)
                || (state == STATE_ZIP && stateTicks >= ZIP_LAUNCH);
    }

    public Vec3 thrownClawPos(float partialTick) {
        return hookPrev.lerp(hookCur, Mth.clamp(partialTick, 0, 1));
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
                .add(Attributes.MOVEMENT_SPEED, 0.20)
                .add(Attributes.ATTACK_DAMAGE, 16)
                .add(Attributes.ARMOR, 8)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0)
                .add(Attributes.STEP_HEIGHT, 2.0)
                .add(Attributes.FOLLOW_RANGE, 40);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(1, new CombatGoal());
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.7));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 20));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    /**
     * Держит цель: издалека идёт к ней, в зоне боя стоит и всегда смотрит на неё (не вертится вслед за маршрутом),
     * вблизи бьёт молотом не чаще раза в 2,5 секунды.
     */
    private final class CombatGoal extends Goal {
        private int meleeCd;
        private int repath;
        private boolean chasing;
        private int stuck;
        private Vec3 lastPos = Vec3.ZERO;

        CombatGoal() {
            setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            LivingEntity target = getTarget();
            return target != null && target.isAlive();
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        @Override
        public void stop() {
            getNavigation().stop();
            chasing = false;
        }

        @Override
        public void tick() {
            LivingEntity target = getTarget();
            if (target == null || attacking()) {
                chasing = false;
                return;
            }
            if (meleeCd > 0) meleeCd--;
            double dist = target.position().subtract(position()).horizontalDistance();
            boolean sight = hasLineOfSight(target);
            // гистерезис: пошёл за целью дальше 10,5, остановился ближе 7,5, иначе дёргался на границе и вертелся
            if (chasing) {
                if (dist < 7.5 && sight) chasing = false;
            } else if (dist > 10.5 || (dist > 4.5 && !sight)) {
                chasing = true;
            }
            if (chasing) {
                // маршрут не пересчитывается каждый тик: от этого он метался между двумя путями
                if (--repath <= 0 || getNavigation().isDone()) {
                    repath = 12;
                    if (!getNavigation().moveTo(target, 1.0)) {
                        getMoveControl().setWantedPosition(target.getX(), target.getY(), target.getZ(), 1.0);
                    }
                }
                // упёрся и не двигается: идёт напролом к цели
                Vec3 now = position();
                stuck = now.distanceToSqr(lastPos) < 0.0025 ? stuck + 1 : 0;
                lastPos = now;
                if (stuck > 30) {
                    getNavigation().stop();
                    getMoveControl().setWantedPosition(target.getX(), target.getY(), target.getZ(), 1.0);
                    if (stuck > 90) stuck = 0;
                }
                return;
            }
            stuck = 0;
            getNavigation().stop();
            // в зоне боя доворачивается к цели плавно и не быстрее, чем может шагать модель
            float want = yawTo(target);
            float diff = Mth.wrapDegrees(want - getYRot());
            if (Math.abs(diff) > 4) {
                float yaw = Mth.approachDegrees(getYRot(), want, 4);
                setYRot(yaw);
                yBodyRot = yaw;
                yHeadRot = yaw;
            }
            if (dist <= 7.2 && meleeCd == 0 && Math.abs(diff) < 25 && Math.abs(target.getY() - getY()) < 4) {
                meleeCd = 50;
                startSwing(0);
            }
        }
    }

    // ---------- состояние для модели и клиента ----------

    public int attackState() {
        return entityData.get(STATE);
    }

    public int armor() {
        return entityData.get(ARMOR);
    }

    private boolean armorPending, armorForge, ignoreArmor;

    /** груз упал на босса: 1 фаза почти ничего, 2 фаза разбивает шлем, потом нагрудник, потом бьёт в полную силу */
    public void loadHit(HangingLoad load) {
        int ph = phase();
        ignoreArmor = true;
        try {
            if (ph == 1) {
                hurt(damageSources().anvil(load), 12);
                tellNearby("Груз лишь скользнул по Архитектору: брони на нём ещё нет. Грузы пригодятся позже.");
            } else if (ph == 2) {
                int a = armor();
                ServerLevel sl = (ServerLevel) level();
                if (a == 2) {
                    entityData.set(ARMOR, 1);
                    hurt(damageSources().anvil(load), 30);
                    tellNearby("Шлем Архитектора раскололся!");
                    sl.sendParticles(ParticleTypes.CRIT, getX(), getY() + 6.5, getZ(), 40, 1.0, 0.6, 1.0, 0.4);
                } else if (a == 1) {
                    entityData.set(ARMOR, 0);
                    hurt(damageSources().anvil(load), 30);
                    tellNearby("Нагрудник Архитектора разбит! Он оглушён.");
                    sl.sendParticles(ParticleTypes.CRIT, getX(), getY() + 4, getZ(), 50, 1.4, 1.0, 1.4, 0.4);
                    stagger();
                } else {
                    hurt(damageSources().anvil(load), 70);
                    stagger();
                }
                playSound(SoundEvents.ANVIL_BREAK, 4.0f, 0.5f);
            }
        } finally {
            ignoreArmor = false;
        }
    }

    private void clearMinions() {
        for (Mob m : level().getEntitiesOfClass(Mob.class, getBoundingBox().inflate(90), e -> e.getTags().contains(MINION_TAG))) {
            ((ServerLevel) level()).sendParticles(ParticleTypes.SMOKE, m.getX(), m.getY() + 1, m.getZ(), 12, 0.3, 0.5, 0.3, 0.02);
            m.discard();
        }
    }

    private void clearLoads() {
        for (HangingLoad l : level().getEntitiesOfClass(HangingLoad.class, getBoundingBox().inflate(90))) l.discard();
    }

    private void spawnMinions() {
        ServerLevel level = (ServerLevel) level();
        for (int i = 0; i < 4; i++) {
            net.minecraft.world.entity.monster.WitherSkeleton m = EntityType.WITHER_SKELETON.create(level);
            if (m == null) continue;
            double a = i * Math.PI / 2 + Math.PI / 4;
            m.moveTo(getX() + Math.cos(a) * 9, getY() + 1, getZ() + Math.sin(a) * 9, random.nextFloat() * 360, 0);
            m.addTag(MINION_TAG);
            m.setPersistenceRequired();
            level.addFreshEntity(m);
            level.sendParticles(ParticleTypes.LARGE_SMOKE, m.getX(), m.getY() + 1, m.getZ(), 15, 0.4, 0.8, 0.4, 0.03);
        }
        tellNearby("Архитектор созвал кузнечных слуг и идёт ковать броню. Задержите его или готовьте грузы!");
    }

    public int forged() {
        return entityData.get(FORGED);
    }

    public int phase() {
        return entityData.get(PHASE);
    }

    /** Сколько тиков прошло в текущем состоянии хука или рыка. */
    public float stateTime(float partialTick) {
        return attackState() == STATE_IDLE ? 0 : stateTicks + partialTick;
    }

    /** Сколько тиков прошло с начала замаха; 0, если босс не бьёт. */
    public float swingProgress(float partialTick) {
        return swingTicks > 0 ? SWING - swingTicks + partialTick : 0;
    }

    private void setState(int state) {
        stateTicks = 0;
        if (state != STATE_FORGE) forgeBar.setVisible(false);
        entityData.set(STATE, state);
    }

    private boolean attacking() {
        return swingTicks > 0 || attackState() != STATE_IDLE;
    }

    public boolean isReleasing() {
        return releasing;
    }

    /** игрок сейчас висит перед лицом: клиент разворачивает ему камеру к лицу босса */
    public boolean isHolding() {
        return attackState() == STATE_HOLD && stateTicks < HOLD_SMASH;
    }

    private static float smooth(float u) {
        u = Mth.clamp(u, 0, 1);
        return u * u * (3 - 2 * u);
    }

    private float holdBlend() {
        return smooth(stateTicks / 16.0f);
    }

    private Vec3 local(double left, double up, double forward) {
        Vec3 f = Vec3.directionFromRotation(0, yBodyRot);
        Vec3 l = new Vec3(f.z, 0, -f.x);
        return position().add(l.scale(left)).add(0, up, 0).add(f.scale(forward));
    }

    /** откуда цепь выходит из клешни (посчитано по позам модели) */
    public Vec3 chainStart() {
        if (attackState() == STATE_HOLD) {
            float b = holdBlend();
            return local(1.3, Mth.lerp(b, 6.3f, 4.6f), Mth.lerp(b, 3.4f, 3.8f));
        }
        return local(1.3, 6.3, 3.4);
    }

    /** где у босса лицо (центр головы) */
    public Vec3 facePoint() {
        float b = holdBlend();
        return local(0, Mth.lerp(b, 8.04f, 6.04f), Mth.lerp(b, 2.59f, 3.69f));
    }

    /** где держать игрока: поднимает с земли к лицу и держит перед ним */
    private Vec3 holdPoint(int ticks) {
        float b = smooth(ticks / 16.0f);
        return local(0, Mth.lerp(b, 0.0f, 2.85f), Mth.lerp(b, 5.8f, 5.3f));
    }

    private static boolean canGrab(Player player) {
        return player.isAlive() && !player.isCreative() && !player.isSpectator() && !player.isPassenger();
    }

    // ---------- удар молотом ----------

    /** Урон не мгновенный: сначала замах, чтобы удар можно было увидеть и отойти. */
    @Override
    public boolean doHurtTarget(Entity target) {
        if (!attacking()) startSwing(0);
        return false;
    }

    /** kind: 0 обычный удар, 1 огненные трещины, 2 базальтовые стены */
    private void startSwing(int kind) {
        swingTicks = SWING;
        swingKind = kind;
        swingYaw = yBodyRot;
        level().broadcastEntityEvent(this, SWING_EVENT);
        playSound(SoundEvents.BLASTFURNACE_FIRE_CRACKLE, 3.0f, 0.5f);
    }

    @Override
    public void handleEntityEvent(byte id) {
        if (id == SWING_EVENT) swingTicks = SWING;
        else super.handleEntityEvent(id);
    }

    @Override
    public boolean isWithinMeleeAttackRange(LivingEntity target) {
        Vec3 to = target.position().subtract(position());
        return to.horizontalDistance() < 7.5 && Math.abs(to.y) < 4;
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (swingTicks > 0 && isAlive()) {
            if (SWING - swingTicks == IMPACT && !level().isClientSide) slam();
            if (!level().isClientSide) aim(getTarget(), SWING - swingTicks < IMPACT - 8);
            swingTicks--;
            if (swingTicks == 0 && comboNext >= 0 && !level().isClientSide) {
                int kind = comboNext;
                comboNext = -1;
                startSwing(kind);
            }
        }
        if (!level().isClientSide && isAlive()) {
            if (attackState() != STATE_IDLE) stateTick();
            else if (!getPassengers().isEmpty()) release();
            tickFissures();
            tickRing();
            tickWalls();
            tickMeteors();
            tickCollapse();
        }
        if (attackState() != STATE_IDLE) stateTicks++;
        if (level().isClientSide && isAlive()) {
            smoke();
            footfalls();
        }
    }

    /** в начале атаки доворачивается за целью, потом направление зафиксировано */
    private void aim(Entity target, boolean follow) {
        aim(target, follow, 7);
    }

    private void aim(Entity target, boolean follow, float rate) {
        getNavigation().stop();
        if (target != null && follow) swingYaw = Mth.approachDegrees(swingYaw, yawTo(target), rate);
        setYRot(swingYaw);
        yBodyRot = swingYaw;
        yHeadRot = swingYaw;
    }

    private float yawTo(Entity target) {
        return (float) (Mth.atan2(target.getZ() - getZ(), target.getX() - getX()) * Mth.RAD_TO_DEG) - 90;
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

        if (swingKind == 1) {
            castFissures(point);
            return;
        }
        if (swingKind == 2) {
            castWalls();
            return;
        }
        int forgedLeft = forged();
        float hammerDamage = (float) getAttributeValue(Attributes.ATTACK_DAMAGE) * (forgedLeft > 0 ? 1.6f : 1.0f);
        double reach = forgedLeft > 0 ? 5.0 : 3.5;
        for (LivingEntity victim : level.getEntitiesOfClass(LivingEntity.class,
                getBoundingBox().inflate(8.0, 3.0, 8.0), e -> e != this && e.isAlive())) {
            // достаётся всем у бойка и тем, кто прижался спереди под рукоятью
            Vec3 to = victim.position().subtract(position());
            boolean close = to.horizontalDistance() < 4.0 && to.dot(forward) > 0;
            if (!close && victim.position().subtract(point).horizontalDistance() > reach) continue;
            if (victim.hurt(damageSources().mobAttack(this), hammerDamage)) {
                victim.push(forward.x * 0.8, 0.55, forward.z * 0.8);
                victim.hurtMarked = true;
            }
        }
        if (forgedLeft > 0) {
            // раскалённый молот: из места удара ещё и расходятся огненные трещины
            entityData.set(FORGED, forgedLeft - 1);
            level.sendParticles(ParticleTypes.EXPLOSION, point.x, getY() + 1, point.z, 3, 1.5, 0.3, 1.5, 0);
            level.sendParticles(ParticleTypes.FLAME, point.x, getY() + 0.5, point.z, 40, 1.8, 0.4, 1.8, 0.12);
            castFissures(point);
        }
        // со второй фазы от удара по земле расходится волна: её перепрыгивают
        if (phase() >= 2) {
            ringOrigin = point;
            ringAge = 0;
            ringHit.clear();
        }
    }

    // ---------- хук ----------

    private void scheduleAttacks() {
        for (int i = 0; i < cds.length; i++) if (cds[i] > 0) cds[i]--;
        if (gap > 0) gap--;
        LivingEntity target = getTarget();
        if (target == null || !target.isAlive() || attacking() || !isAlive() || gap > 0) return;
        double dist = target.position().subtract(position()).horizontalDistance();
        int phase = phase();
        if (armorPending && phase == 2 && armor() == 0) {
            armorPending = false;
            armorForge = true;
            beginAttack(A_FORGE, target, phase);
            return;
        }
        boolean sight = hasLineOfSight(target);
        int[] w = new int[cds.length];
        if (cds[A_HOOK] == 0 && dist >= 7 && dist <= HOOK_RANGE - 2 && sight) w[A_HOOK] = 3;
        if (cds[A_BLAST] == 0 && dist >= 3 && dist <= 13 && sight) w[A_BLAST] = 3;
        if (phase >= 2 && cds[A_FISSURE] == 0 && dist >= 5) w[A_FISSURE] = 2;
        if (phase >= 2 && cds[A_SWEEP] == 0 && dist <= 9) w[A_SWEEP] = dist < 6 ? 5 : 3;
        if (phase >= 3 && cds[A_RAIN] == 0 && dist <= 30) w[A_RAIN] = 3;
        if (phase >= 3 && cds[A_COMBO] == 0 && dist >= 3 && dist <= 9) w[A_COMBO] = 3;
        if (phase >= 3 && cds[A_FORGE] == 0 && forged() == 0 && dist >= 8 && dist <= 30) w[A_FORGE] = 3;
        if (lastAttack >= 0) w[lastAttack] = 0;
        int total = 0;
        for (int v : w) total += v;
        if (total == 0) return;
        int roll = random.nextInt(total);
        int pick = 0;
        while (roll >= w[pick]) roll -= w[pick++];
        beginAttack(pick, target, phase);
    }

    private void beginAttack(int attack, LivingEntity target, int phase) {
        lastAttack = attack;
        int base = collapse ? 6 : phase == 1 ? 50 : phase == 2 ? 35 : 20;
        victimId = target.getId();
        swingYaw = yBodyRot;
        switch (attack) {
            case A_HOOK -> {
                cds[A_HOOK] = 20 * (phase == 1 ? 10 : phase == 2 ? 8 : 6);
                gap = base + 90;
                setState(STATE_WINDUP);
                playSound(SoundEvents.CHAIN_PLACE, 3.0f, 0.5f);
            }
            case A_BLAST -> {
                cds[A_BLAST] = 20 * (phase == 1 ? 9 : phase == 2 ? 7 : 5);
                gap = base + BLAST_LEN;
                setState(STATE_BLAST);
                playSound(SoundEvents.BLASTFURNACE_FIRE_CRACKLE, 3.0f, 0.4f);
            }
            case A_FISSURE -> {
                cds[A_FISSURE] = 20 * (phase == 2 ? 15 : 10);
                gap = base + SWING;
                startSwing(1);
            }
            case A_WALLS -> {
                cds[A_WALLS] = 20 * (phase == 2 ? 28 : 18);
                gap = base + SWING;
                startSwing(2);
            }
            case A_SWEEP -> {
                cds[A_SWEEP] = 20 * (phase == 2 ? 14 : 10);
                gap = base + SWEEP_LEN;
                sweepHit.clear();
                setState(STATE_SWEEP);
                playSound(SoundEvents.CHAIN_PLACE, 3.0f, 0.4f);
            }
            case A_RAIN -> {
                cds[A_RAIN] = 20 * 22;
                gap = base + RAIN_LEN;
                setState(STATE_RAIN);
                playSound(SoundEvents.WARDEN_ROAR, 3.0f, 0.6f);
            }
            case A_FORGE -> {
                cds[A_FORGE] = 20 * 50;
                gap = base + FORGE_LEN;
                if (home != null) {
                    // хук к арке над кузницей, рывок к ней и ковка у наковальни
                    gap += 80;
                    forgeAfter = true;
                    setState(STATE_ZIP);
                    playSound(SoundEvents.CHAIN_PLACE, 3.0f, 0.4f);
                } else {
                    setState(STATE_FORGE);
                }
            }
            default -> {
                cds[A_COMBO] = 20 * 12;
                gap = base + SWING * 2;
                comboNext = 1;
                startSwing(0);
            }
        }
    }

    private void stateTick() {
        switch (attackState()) {
            case STATE_WINDUP -> {
                aim(level().getEntity(victimId), stateTicks < WINDUP - 4);
                if (stateTicks >= WINDUP) launchHook();
            }
            case STATE_FLIGHT -> {
                aim(null, false);
                flyHook();
            }
            case STATE_RETRACT -> {
                aim(null, false);
                float u = smooth(stateTicks / (float) RETRACT);
                setHook(retractFrom.lerp(chainStart(), u));
                if (stateTicks >= RETRACT) {
                    boolean forge = forgeAfter;
                    forgeAfter = false;
                    setState(forge ? STATE_FORGE : STATE_IDLE);
                }
            }
            case STATE_PULL -> pullVictim();
            case STATE_HOLD -> holdVictim();
            case STATE_ROAR -> roarTick();
            case STATE_SWEEP -> sweepTick();
            case STATE_BLAST -> blastTick();
            case STATE_RAIN -> rainTick();
            case STATE_STUN -> stunTick();
            case STATE_FORGE -> forgeTick();
            case STATE_ZIP -> zipTick();
            default -> {
            }
        }
    }

    private void setHook(Vec3 pos) {
        entityData.set(HOOK, pos.toVector3f());
    }

    private Vec3 hookPos() {
        Vector3f h = entityData.get(HOOK);
        return new Vec3(h.x, h.y, h.z);
    }

    private void launchHook() {
        Entity victim = level().getEntity(victimId);
        Vec3 start = chainStart();
        Vec3 dir = Vec3.directionFromRotation(0, yBodyRot);
        if (victim != null) {
            dir = victim.position().add(0, 1.0, 0).subtract(start).normalize();
            dir = new Vec3(dir.x, Mth.clamp(dir.y, -0.3, 0.3), dir.z).normalize();
        }
        hookDir = dir;
        setHook(start);
        setState(STATE_FLIGHT);
        playSound(SoundEvents.CHAIN_BREAK, 3.0f, 0.6f);
        playSound(SoundEvents.CROSSBOW_SHOOT, 2.0f, 0.5f);
    }

    private void startRetract() {
        retractFrom = hookPos();
        setState(STATE_RETRACT);
    }

    private void flyHook() {
        Vec3 prev = hookPos();
        Vec3 next = prev.add(hookDir.scale(HOOK_SPEED));
        BlockHitResult hit = level().clip(new ClipContext(prev, next, ClipContext.Block.COLLIDER,
                ClipContext.Fluid.NONE, this));
        if (hit.getType() != HitResult.Type.MISS) {
            setHook(hit.getLocation());
            playSound(SoundEvents.CHAIN_HIT, 3.0f, 0.7f);
            startRetract();
            return;
        }
        setHook(next);
        AABB sweep = new AABB(prev, next).inflate(HOOK_RADIUS + 1.0);
        for (Player p : level().getEntitiesOfClass(Player.class, sweep, AshenArchitectEntity::canGrab)) {
            AABB box = p.getBoundingBox().inflate(HOOK_RADIUS);
            if (box.contains(next) || box.clip(prev, next).isPresent()) {
                victimId = p.getId();
                setState(STATE_PULL);
                playSound(SoundEvents.CHAIN_PLACE, 3.0f, 0.4f);
                playSound(SoundEvents.IRON_GOLEM_ATTACK, 3.0f, 0.5f);
                return;
            }
        }
        if (next.distanceTo(chainStart()) > HOOK_RANGE) startRetract();
    }

    /** крюк зацепил: тащит жертву к себе; зацепиться за что-то на пути — оторвался */
    private void pullVictim() {
        Entity victim = level().getEntity(victimId);
        if (!(victim instanceof Player player) || !canGrab(player)) {
            startRetract();
            return;
        }
        aim(player, true);
        setHook(player.position().add(0, 1.0, 0));
        Vec3 target = holdPoint(0);
        Vec3 to = target.subtract(player.position());
        double dist = to.length();
        if (dist < 1.4) {
            if (player.startRiding(this, true)) {
                playSound(SoundEvents.IRON_GOLEM_ATTACK, 3.0f, 0.5f);
                freeDamage = 0;
                setState(STATE_HOLD);
            } else {
                startRetract();
            }
            return;
        }
        if (stateTicks > 60) {
            startRetract();
            return;
        }
        Vec3 pull = to.scale(1.0 / dist).scale(Math.min(1.7, dist));
        player.setDeltaMovement(pull.x, pull.y + 0.08, pull.z);
        player.hurtMarked = true;
        player.fallDistance = 0;
    }

    private void holdVictim() {
        aim(null, false);
        if (getFirstPassenger() != null) setHook(getFirstPassenger().position().add(0, 1.0, 0));
        if (stateTicks == HOLD_SMASH) smashHead();
        if (stateTicks >= HOLD_LEN) {
            setState(STATE_IDLE);
            cds[A_HOOK] = Math.max(cds[A_HOOK], 20 * 3);
        }
    }

    private float smashDamage() {
        return 20 + 4 * (phase() - 1);
    }

    private void smashHead() {
        playSound(SoundEvents.ANVIL_LAND, 3.0f, 0.6f);
        if (!(getFirstPassenger() instanceof LivingEntity victim)) return; // вырвали из клешни: бьёт мимо
        Vec3 forward = Vec3.directionFromRotation(0, yBodyRot);
        ServerLevel level = (ServerLevel) level();
        level.sendParticles(ParticleTypes.CRIT, victim.getX(), victim.getY() + 1.8, victim.getZ(), 40, 0.4, 0.2, 0.4, 0.6);
        level.sendParticles(ParticleTypes.LAVA, victim.getX(), victim.getY() + 1.8, victim.getZ(), 10, 0.3, 0.1, 0.3, 0);
        release();
        if (victim.hurt(damageSources().mobAttack(this), smashDamage())) {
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
        Vec3 point = holdPoint(attackState() == STATE_HOLD ? stateTicks : 0);
        move.accept(passenger, point.x, point.y, point.z);
    }

    /** игрок висит на цепи, а не сидит верхом */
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

    // ---------- рёв и фазы ----------

    /** выходит из печи: сначала рёв, пока он неуязвим */
    public void emerge() {
        startRoar(1);
        level().playSound(null, getX(), getY(), getZ(), EchoesMod.VOICE_SPAWN.get(), net.minecraft.sounds.SoundSource.HOSTILE, 8.0f, 1.0f);
    }

    private void startRoar(int newPhase) {
        swingTicks = 0;
        forgeAfter = false;
        release();
        fissures.clear();
        ringAge = -1;
        setPhase(newPhase);
        if (newPhase >= 3) {
            if (armor() > 0) tellNearby("Броня Архитектора расплавилась в его ярости. Грузы больше не нужны: цепи сорваны.");
            entityData.set(ARMOR, 0);
            armorPending = false;
            armorForge = false;
            clearLoads();
            clearMinions();
        }
        setState(STATE_ROAR);
        swingYaw = yBodyRot;
        cds[A_HOOK] = 20 * 6;
        cds[A_FISSURE] = 20 * 7;
        cds[A_WALLS] = 20 * 12;
        cds[A_BLAST] = 20 * 4;
        cds[A_SWEEP] = 20 * 5;
        cds[A_RAIN] = 20 * 10;
        cds[A_COMBO] = 20 * 8;
        cds[A_FORGE] = 20 * 14;
        gap = 20 * 3;
        comboNext = -1;
        lastAttack = -1;
        playSound(SoundEvents.WARDEN_ROAR, 5.0f, 0.5f);
    }

    private void roarTick() {
        aim(null, false);
        if (stateTicks == ROAR_SLAM) {
            ServerLevel level = (ServerLevel) level();
            level.sendParticles(ParticleTypes.EXPLOSION_EMITTER, getX(), getY() + 0.5, getZ(), 1, 0, 0, 0, 0);
            level.sendParticles(ParticleTypes.LAVA, getX(), getY() + 0.5, getZ(), 40, 4.0, 0.2, 4.0, 0);
            playSound(SoundEvents.DRAGON_FIREBALL_EXPLODE, 5.0f, 0.5f);
            if (phase() == 2) {
                spawnMinions();
                armorPending = true;
            }
            if (phase() >= 3) {
                phaseThreeArena();
                tellNearby("Архитектор: «Пол — это тоже заготовка.»");
                for (int i = 0; i < 3; i++) {
                    MagmaCube cube = EntityType.MAGMA_CUBE.create(level);
                    if (cube == null) continue;
                    double angle = i * Math.PI * 2 / 3 + random.nextDouble();
                    cube.moveTo(getX() + Math.cos(angle) * 6, getY() + 1, getZ() + Math.sin(angle) * 6, random.nextFloat() * 360, 0);
                    cube.setSize(2, true);
                    level.addFreshEntity(cube);
                }
            }
            for (LivingEntity victim : level.getEntitiesOfClass(LivingEntity.class,
                    getBoundingBox().inflate(16, 4, 16), e -> e != this && e.isAlive())) {
                Vec3 away = victim.position().subtract(position());
                Vec3 push = new Vec3(away.x, 0, away.z).normalize();
                victim.hurt(damageSources().mobAttack(this), 10);
                victim.push(push.x * 1.8, 0.6, push.z * 1.8);
                victim.hurtMarked = true;
            }
        }
        if (stateTicks >= ROAR_LEN) setState(STATE_IDLE);
    }

    // ---------- вихрь ----------

    private void sweepTick() {
        int t = stateTicks;
        if (t < SWEEP_FROM) {
            aim(level().getEntity(victimId), t < SWEEP_FROM - 6);
        } else if (t < SWEEP_TO) {
            float ramp = Math.min(1, (t - SWEEP_FROM) / 8.0f) * Math.min(1, (SWEEP_TO - t) / 10.0f);
            swingYaw += 27 * Math.max(ramp, 0.05f);
            getNavigation().stop();
            setYRot(swingYaw);
            yBodyRot = swingYaw;
            yHeadRot = swingYaw;
            if ((t - SWEEP_FROM) % 12 == 0) sweepHit.clear();
            if ((t - SWEEP_FROM) % 2 == 0) sweepStrike();
        } else {
            aim(null, false);
        }
        if (t >= SWEEP_LEN) setState(STATE_IDLE);
    }

    private void sweepStrike() {
        ServerLevel level = (ServerLevel) level();
        float damage = 9 + 2 * (phase() - 1);
        AABB box = new AABB(getX() - 9, getY() - 1, getZ() - 9, getX() + 9, getY() + 5, getZ() + 9);
        for (LivingEntity victim : level.getEntitiesOfClass(LivingEntity.class, box,
                e -> e != this && e.isAlive() && !(e instanceof Enemy))) {
            Vec3 away = victim.position().subtract(position());
            if (away.horizontalDistance() > 9 || sweepHit.contains(victim.getId())) continue;
            sweepHit.add(victim.getId());
            victim.hurt(damageSources().mobAttack(this), damage);
            Vec3 push = new Vec3(away.x, 0, away.z).normalize();
            victim.push(push.x * 1.5, 0.55, push.z * 1.5);
            victim.hurtMarked = true;
        }
        Vec3 f = Vec3.directionFromRotation(0, swingYaw);
        for (int i = 0; i < 2; i++) {
            double sign = i == 0 ? 1 : -1;
            Vec3 tip = position().add(f.scale(7.2 * sign));
            level.sendParticles(ParticleTypes.FLAME, tip.x, getY() + 2.2, tip.z, 3, 0.3, 0.3, 0.3, 0.02);
            level.sendParticles(ParticleTypes.LARGE_SMOKE, tip.x, getY() + 0.5, tip.z, 2, 0.4, 0.1, 0.4, 0.02);
        }
        level.sendParticles(ParticleTypes.SWEEP_ATTACK, getX() + f.x * 5, getY() + 1.5, getZ() + f.z * 5, 1, 0, 0, 0, 0);
        if (stateTicks % 8 == 0) playSound(SoundEvents.PLAYER_ATTACK_SWEEP, 3.0f, 0.4f);
    }

    // ---------- огненный выдох ----------

    private void blastTick() {
        int t = stateTicks;
        Entity target = level().getEntity(victimId);
        if (t < BLAST_FROM + 14) aim(target, true, t < BLAST_FROM ? 7 : 1.6f);
        else aim(null, false);
        ServerLevel level = (ServerLevel) level();
        Vec3 origin = local(0, 5.6, 2.4);
        if (t < BLAST_FROM) {
            level.sendParticles(ParticleTypes.SMALL_FLAME, origin.x, origin.y, origin.z, 2, 0.4, 0.5, 0.2, 0.02);
            if (t == 8) playSound(SoundEvents.BLAZE_BURN, 3.0f, 0.4f);
        } else if (t < BLAST_TO) {
            Vec3 f = Vec3.directionFromRotation(0, yBodyRot);
            Vec3 dir = new Vec3(f.x, -0.1, f.z).normalize();
            for (int i = 0; i < 7; i++) {
                double speed = 0.5 + random.nextDouble() * 0.6;
                Vec3 spread = dir.add((random.nextDouble() - 0.5) * 0.28, (random.nextDouble() - 0.5) * 0.2,
                        (random.nextDouble() - 0.5) * 0.28);
                level.sendParticles(i < 5 ? ParticleTypes.FLAME : ParticleTypes.LARGE_SMOKE,
                        origin.x, origin.y, origin.z, 0, spread.x, spread.y, spread.z, speed);
            }
            if (t % 6 == 0) playSound(SoundEvents.BLAZE_SHOOT, 3.0f, 0.5f);
            if (t % 4 == 0) blastDamage(origin, dir);
        }
        if (t >= BLAST_LEN) setState(STATE_IDLE);
    }

    private void blastDamage(Vec3 origin, Vec3 dir) {
        ServerLevel level = (ServerLevel) level();
        AABB box = new AABB(origin, origin.add(dir.scale(14))).inflate(5);
        for (LivingEntity victim : level.getEntitiesOfClass(LivingEntity.class, box,
                e -> e != this && e.isAlive() && !(e instanceof Enemy))) {
            Vec3 center = victim.position().add(0, victim.getBbHeight() / 2, 0);
            Vec3 to = center.subtract(origin);
            double len = to.length();
            if (len > 14 || len < 0.5 || to.normalize().dot(dir) < 0.88) continue;
            // базальтовая стена или любой блок закрывают от огня
            if (level.clip(new ClipContext(origin, center, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this))
                    .getType() != HitResult.Type.MISS) continue;
            victim.hurt(damageSources().mobAttack(this), 4 + phase() * 1.5f);
            victim.setRemainingFireTicks(Math.max(victim.getRemainingFireTicks(), 80));
        }
    }

    // ---------- шлаковый дождь ----------

    private void rainTick() {
        aim(null, false);
        if (stateTicks == RAIN_CAST) castRain();
        if (stateTicks >= RAIN_LEN) setState(STATE_IDLE);
    }

    private void castRain() {
        ServerLevel level = (ServerLevel) level();
        for (Player player : level.getEntitiesOfClass(Player.class, getBoundingBox().inflate(40),
                p -> p.isAlive() && !p.isSpectator())) {
            Vec3 lead = player.position().add(player.getDeltaMovement().scale(18));
            meteors.add(new Meteor(groundAt(lead), 34));
            for (int i = 0; i < 5; i++) {
                double angle = random.nextDouble() * Math.PI * 2;
                double radius = 2.5 + random.nextDouble() * 5;
                Vec3 spot = player.position().add(Math.cos(angle) * radius, 0, Math.sin(angle) * radius);
                meteors.add(new Meteor(groundAt(spot), 26 + random.nextInt(30)));
            }
        }
    }

    private Vec3 groundAt(Vec3 p) {
        BlockPos pos = BlockPos.containing(p.x, p.y + 2, p.z);
        for (int i = 0; i < 10; i++) {
            if (!level().getBlockState(pos).getCollisionShape(level(), pos).isEmpty()) return new Vec3(p.x, pos.getY() + 1, p.z);
            pos = pos.below();
        }
        return p;
    }

    private void tickMeteors() {
        if (meteors.isEmpty()) return;
        ServerLevel level = (ServerLevel) level();
        for (Iterator<Meteor> it = meteors.iterator(); it.hasNext(); ) {
            Meteor m = it.next();
            m.age++;
            double left = m.delay - m.age;
            // метка на земле
            if (m.age % 2 == 0) {
                for (int i = 0; i < 10; i++) {
                    double a = i * Math.PI / 5 + m.age * 0.1;
                    level.sendParticles(ParticleTypes.FLAME, m.pos.x + Math.cos(a) * 2.6, m.pos.y + 0.1,
                            m.pos.z + Math.sin(a) * 2.6, 1, 0, 0, 0, 0);
                }
            }
            // падающий сгусток
            double height = left * 1.4;
            if (height > 0) {
                level.sendParticles(ParticleTypes.LAVA, m.pos.x, m.pos.y + height, m.pos.z, 3, 0.3, 0.3, 0.3, 0);
                level.sendParticles(ParticleTypes.FLAME, m.pos.x, m.pos.y + height, m.pos.z, 4, 0.4, 0.5, 0.4, 0.02);
                level.sendParticles(ParticleTypes.LARGE_SMOKE, m.pos.x, m.pos.y + height + 1, m.pos.z, 1, 0.2, 0.3, 0.2, 0.01);
            }
            if (m.age < m.delay) continue;
            it.remove();
            level.sendParticles(ParticleTypes.EXPLOSION, m.pos.x, m.pos.y + 0.8, m.pos.z, 2, 0.8, 0.3, 0.8, 0);
            level.sendParticles(ParticleTypes.LAVA, m.pos.x, m.pos.y + 0.5, m.pos.z, 18, 1.4, 0.2, 1.4, 0);
            level.sendParticles(ParticleTypes.FLAME, m.pos.x, m.pos.y + 0.5, m.pos.z, 25, 1.4, 0.4, 1.4, 0.08);
            level.playSound(null, m.pos.x, m.pos.y, m.pos.z, SoundEvents.DRAGON_FIREBALL_EXPLODE, net.minecraft.sounds.SoundSource.HOSTILE, 2.5f, 0.7f);
            for (LivingEntity victim : level.getEntitiesOfClass(LivingEntity.class, new AABB(m.pos, m.pos).inflate(2.8, 2.5, 2.8),
                    e -> e != this && e.isAlive() && !(e instanceof Enemy))) {
                if (victim.position().subtract(m.pos).horizontalDistance() > 2.8) continue;
                victim.hurt(damageSources().mobAttack(this), 12);
                victim.setRemainingFireTicks(Math.max(victim.getRemainingFireTicks(), 100));
                Vec3 away = victim.position().subtract(m.pos);
                Vec3 push = new Vec3(away.x, 0, away.z).normalize();
                victim.push(push.x * 0.7, 0.45, push.z * 0.7);
                victim.hurtMarked = true;
            }
        }
    }

    // ---------- оглушение ----------

    /** Сбить с ног: на пять секунд босс встаёт на колено, горнило открыто, урон по нему на 50% больше. */
    public void stagger() {
        if (armorForge) {
            armorForge = false;
            armorPending = true;
        }
        if (level().isClientSide || !isAlive() || attackState() == STATE_ROAR) return;
        swingTicks = 0;
        forgeAfter = false;
        comboNext = -1;
        release();
        setState(STATE_STUN);
        ServerLevel level = (ServerLevel) level();
        level.sendParticles(ParticleTypes.CLOUD, getX(), getY() + 6, getZ(), 40, 1.5, 2.0, 1.5, 0.06);
        level.sendParticles(ParticleTypes.EXPLOSION, getX(), getY() + 5, getZ(), 3, 1.5, 1.5, 1.5, 0);
        playSound(SoundEvents.ANVIL_LAND, 4.0f, 0.4f);
        playSound(SoundEvents.IRON_GOLEM_DEATH, 4.0f, 0.5f);
    }

    private void stunTick() {
        aim(null, false);
        ServerLevel level = (ServerLevel) level();
        if (stateTicks % 4 == 0) {
            Vec3 furnace = local(0, 4.6, 2.4);
            level.sendParticles(ParticleTypes.CLOUD, furnace.x, furnace.y, furnace.z, 3, 0.5, 0.5, 0.3, 0.02);
            level.sendParticles(ParticleTypes.LAVA, furnace.x, furnace.y, furnace.z, 1, 0.4, 0.4, 0.2, 0);
        }
        if (stateTicks >= STUN_LEN) {
            setState(STATE_IDLE);
            gap = Math.max(gap, 30);
        }
    }

    // ---------- ковка ----------

    private void forgeTick() {
        int t = stateTicks;
        aim(null, false);
        ServerLevel level = (ServerLevel) level();
        Vec3 forward = Vec3.directionFromRotation(0, yBodyRot);
        Vec3 anvil = position().add(forward.scale(5.9)).add(new Vec3(-forward.z, 0, forward.x).scale(0.8));
        if (t == 0) {
            int players = level.getEntitiesOfClass(Player.class, getBoundingBox().inflate(50),
                    p -> p.isAlive() && !p.isSpectator()).size();
            forgeDamage = 0;
            forgeNeed = 110 + 90 * Math.max(0, players - 1);
            forgeBar.setProgress(0);
            forgeBar.setVisible(true);
            tellNearby(armorForge ? "Архитектор кует себе броню. Бейте его, пока не закончил!"
                    : "Архитектор кует раскалённый молот. Бейте его, пока не закончил!");
        }
        if (t < FORGE_CHARGE) {
            forgeBar.setProgress(t / (float) FORGE_CHARGE);
            float heat = t / (float) FORGE_CHARGE;
            if (t % FORGE_PERIOD == 10) {
                playSound(SoundEvents.ANVIL_USE, 3.0f, 0.6f + heat * 0.5f);
                level.sendParticles(ParticleTypes.LAVA, anvil.x, getY() + 0.6, anvil.z, 4 + (int) (heat * 8), 0.5, 0.2, 0.5, 0);
                level.sendParticles(ParticleTypes.FLAME, anvil.x, getY() + 0.4, anvil.z, 10, 0.7, 0.2, 0.7, 0.1);
            }
            if (t % 3 == 0) level.sendParticles(ParticleTypes.SMALL_FLAME, anvil.x, getY() + 0.3, anvil.z, 2, 0.6, 0.1, 0.6, 0.01);
        } else if (t == FORGE_CHARGE) {
            if (armorForge) entityData.set(ARMOR, 2);
            else entityData.set(FORGED, 3);
            forgeBar.setVisible(false);
            level.sendParticles(ParticleTypes.EXPLOSION_EMITTER, anvil.x, getY() + 1, anvil.z, 1, 0, 0, 0, 0);
            level.sendParticles(ParticleTypes.FLAME, getX(), getY() + 5, getZ(), 60, 2.0, 2.0, 2.0, 0.1);
            playSound(SoundEvents.DRAGON_FIREBALL_EXPLODE, 4.0f, 0.7f);
            if (armorForge) {
                armorForge = false;
                tellNearby("Броня выкована: шлем и нагрудник! Подведите Архитектора под груз и перерубите цепь.");
            } else {
                tellNearby("Молот раскалён! Три удара будут бить сильнее и раскалывать пол.");
            }
        }
        if (t >= FORGE_LEN) setState(STATE_IDLE);
    }

    private boolean forgeAfter;

    private Vec3 forgeStand() {
        return new Vec3(home.getX() + 0.5 + FoundryArena.FORGE_DX + 6, home.getY() + 1, home.getZ() + 0.5);
    }

    private Vec3 archPoint() {
        return new Vec3(home.getX() + 0.5 + FoundryArena.ARCH_DX + 1.0, home.getY() + FoundryArena.ARCH_H + 1.6, home.getZ() + 0.5);
    }

    /** хук улетает в балку арки над кузницей, потом тянет босса к наковальне; встал: отпускает цепь и начинает ковать */
    private void zipTick() {
        int t = stateTicks;
        Vec3 arch = archPoint();
        Vec3 stand = forgeStand();
        if (t < ZIP_LAUNCH) {
            float want = (float) (Mth.atan2(arch.z - getZ(), arch.x - getX()) * Mth.RAD_TO_DEG) - 90;
            swingYaw = Mth.approachDegrees(swingYaw, want, 12);
            aim(null, false);
            return;
        }
        aim(null, false);
        if (t == ZIP_LAUNCH) {
            setHook(chainStart());
            playSound(SoundEvents.CHAIN_BREAK, 3.0f, 0.6f);
            playSound(SoundEvents.CROSSBOW_SHOOT, 2.0f, 0.5f);
        }
        Vec3 hook = hookPos();
        Vec3 toArch = arch.subtract(hook);
        if (toArch.length() > 2.0 && t < ZIP_LAUNCH + 30) {
            setHook(hook.add(toArch.normalize().scale(2.4)));
            return;
        }
        setHook(arch);
        Vec3 flat = new Vec3(stand.x - getX(), 0, stand.z - getZ());
        double d = flat.length();
        if (d < 1.0 || t > ZIP_LAUNCH + 90) {
            setDeltaMovement(0, getDeltaMovement().y, 0);
            swingYaw = 90;
            forgeAfter = true;
            playSound(SoundEvents.ANVIL_LAND, 3.0f, 0.5f);
            ((ServerLevel) level()).sendParticles(ParticleTypes.CLOUD, getX(), getY() + 0.3, getZ(), 30, 2.0, 0.2, 2.0, 0.05);
            startRetract();
            return;
        }
        Vec3 v = flat.normalize().scale(Math.min(1.6, d * 0.5 + 0.35));
        setDeltaMovement(v.x, getDeltaMovement().y, v.z);
        if (t % 4 == 0) ((ServerLevel) level()).sendParticles(ParticleTypes.CLOUD, getX(), getY() + 0.3, getZ(), 6, 1.5, 0.1, 1.5, 0.02);
    }

    private int rescueCd;

    /** «ещё не время»: упавшего в лаву игрока босс выбрасывает обратно на платформу */
    private void notYetTick() {
        if (home == null || phase() == 0 || tickCount % 4 != 0) return;
        if (rescueCd > 0) {
            rescueCd -= 4;
            return;
        }
        double floor = home.getY() - 3;
        double cx = home.getX() + 0.5, cz = home.getZ() + 0.5;
        for (Player player : level().getEntitiesOfClass(Player.class, getBoundingBox().inflate(60))) {
            if (player.isCreative() || player.isSpectator() || !player.isAlive()) continue;
            double dx = player.getX() - cx, dz = player.getZ() - cz;
            if (dx * dx + dz * dz > 34 * 34) continue;
            if (player.getY() > floor && !(player.isInLava() && player.getY() < home.getY() - 0.5)) continue;
            double len = Math.max(0.1, Math.sqrt(dx * dx + dz * dz));
            double tx = cx + dx / len * 21, tz = cz + dz / len * 21;
            double ty = floor + 3.2;
            if (player instanceof ServerPlayer sp) {
                sp.teleportTo((ServerLevel) level(), tx, ty, tz, sp.getYRot(), sp.getXRot());
                sp.setDeltaMovement(-dx / len * 0.3, 0.5, -dz / len * 0.3);
                sp.hurtMarked = true;
            }
            player.clearFire();
            player.fallDistance = 0;
            player.hurt(damageSources().magic(), 4);
            tellNearby("Архитектор: «Ещё не время.»");
            playSound(SoundEvents.ANVIL_LAND, 4.0f, 0.5f);
            ((ServerLevel) level()).sendParticles(ParticleTypes.FLAME, tx, ty, tz, 30, 0.5, 0.8, 0.5, 0.05);
            rescueCd = 60;
            break;
        }
    }

    /** фаза 3: кольцо платформы проваливается в лаву, остаются камни-островки */
    private void phaseThreeArena() {
        if (home == null) return;
        ServerLevel lvl = (ServerLevel) level();
        net.minecraft.core.BlockPos.MutableBlockPos pos = new net.minecraft.core.BlockPos.MutableBlockPos();
        for (int dx = -16; dx <= 16; dx++) {
            for (int dz = -16; dz <= 16; dz++) {
                double r = Math.sqrt(dx * dx + dz * dz);
                if (r < 9 || r > 15.5) continue;
                if (dx <= -4 && Math.abs(dz) <= 4 || random.nextInt(4) == 0) continue;
                for (int y = home.getY() + 3; y >= home.getY() - 4; y--) {
                    pos.set(home.getX() + dx, y, home.getZ() + dz);
                    net.minecraft.world.level.block.state.BlockState st = lvl.getBlockState(pos);
                    if (st.isAir() || !st.getFluidState().isEmpty()) continue;
                    if (!st.isSolidRender(lvl, pos) && st.getCollisionShape(lvl, pos).isEmpty()) continue;
                    for (int k = 0; k < 3; k++) {
                        lvl.setBlock(pos.below(k), net.minecraft.world.level.block.Blocks.LAVA.defaultBlockState(), 2);
                    }
                    break;
                }
            }
        }
        lvl.sendParticles(ParticleTypes.LAVA, home.getX() + 0.5, home.getY() + 1, home.getZ() + 0.5, 80, 12, 0.5, 12, 0);
    }

    private void tellNearby(String text) {
        for (Player player : level().getEntitiesOfClass(Player.class, getBoundingBox().inflate(60))) {
            player.displayClientMessage(Component.literal(text), true);
        }
    }

    // ---------- обвал арены ----------

    private void startCollapse() {
        collapse = true;
        collapseAge = 0;
        collapseCenter = position();
        bossBar.setName(Component.translatable("entity.echoes.ashen_architect").append(Component.translatable("bossbar.echoes.collapse")));
        for (int i = 0; i < cds.length; i++) cds[i] = Math.min(cds[i], 20 * 3);
        gap = Math.min(gap, 20);
        playSound(SoundEvents.WARDEN_ROAR, 5.0f, 0.5f);
        tellNearby("Пол раскалывается! Добейте Архитектора, пока есть куда встать!");
    }

    /** Граница безопасной земли: сужается от 28 до 7 блоков за 45 секунд. */
    private double collapseRadius() {
        return Mth.lerp(Math.min(1.0f, collapseAge / (20.0f * 45)), 28.0, 7.0);
    }

    private void tickCollapse() {
        if (!collapse) return;
        collapseAge++;
        ServerLevel level = (ServerLevel) level();
        double r = collapseRadius();
        double cy = collapseCenter.y + 0.15;
        for (int i = 0; i < 10; i++) {
            double a = random.nextDouble() * Math.PI * 2;
            level.sendParticles(ParticleTypes.FLAME, collapseCenter.x + Math.cos(a) * r, cy, collapseCenter.z + Math.sin(a) * r,
                    2, 0.2, 0.3, 0.2, 0.02);
        }
        for (int i = 0; i < 8; i++) {
            double a = random.nextDouble() * Math.PI * 2;
            double d = r + 1 + random.nextDouble() * 14;
            level.sendParticles(i % 3 == 0 ? ParticleTypes.LAVA : ParticleTypes.FLAME,
                    collapseCenter.x + Math.cos(a) * d, cy, collapseCenter.z + Math.sin(a) * d, 2, 0.4, 0.1, 0.4, 0.01);
            if (i % 4 == 0) level.sendParticles(ParticleTypes.LARGE_SMOKE, collapseCenter.x + Math.cos(a) * d, cy + 0.5,
                    collapseCenter.z + Math.sin(a) * d, 1, 0.3, 0.3, 0.3, 0.02);
        }
        if (collapseAge % 40 == 0) {
            level.playSound(null, collapseCenter.x, collapseCenter.y, collapseCenter.z, SoundEvents.LAVA_AMBIENT,
                    net.minecraft.sounds.SoundSource.HOSTILE, 4.0f, 0.6f);
        }
        if (collapseAge % 10 != 0) return;
        AABB box = new AABB(collapseCenter, collapseCenter).inflate(r + 24, 6, r + 24);
        for (LivingEntity victim : level.getEntitiesOfClass(LivingEntity.class, box,
                e -> e != this && e.isAlive() && !(e instanceof Enemy) && !e.isSpectator())) {
            double dx = victim.getX() - collapseCenter.x;
            double dz = victim.getZ() - collapseCenter.z;
            if (Math.sqrt(dx * dx + dz * dz) <= r || victim.getY() - collapseCenter.y > 1.6) continue;
            victim.hurt(damageSources().lava(), 4);
            victim.setRemainingFireTicks(Math.max(victim.getRemainingFireTicks(), 60));
        }
    }

    // ---------- грузы на цепях ----------

    private void spawnLoads() {
        ServerLevel level = (ServerLevel) level();
        int count = phase() == 1 ? 4 : 3;
        for (int i = 0; i < count; i++) {
            double angle = random.nextDouble() * Math.PI * 2;
            double radius = 8 + random.nextDouble() * 7;
            Vec3 spot = groundAt(position().add(Math.cos(angle) * radius, 0, Math.sin(angle) * radius));
            HangingLoad load = EchoesMod.HANGING_LOAD.create(level);
            if (load == null) continue;
            load.setPos(spot.x, spot.y, spot.z);
            level.addFreshEntity(load);
        }
        if (phase() == 2) tellNearby("Над ареной повисли грузы: перерубите цепь, когда Архитектор окажется под ним!");
    }

    // ---------- шаги ----------

    /** тяжёлая ступня вбивается в пол: пыль и глухой удар (клиент; фаза та же, что в модели) */
    private void footfalls() {
        float pos = walkAnimation.position();
        float now = pos * STEP_K;
        float before = prevStep;
        prevStep = now;
        if (walkAnimation.speed() < 0.12f || attackState() != STATE_IDLE) return;
        for (int foot = 0; foot < 2; foot++) {
            float edge = STEP_SWING + (foot == 0 ? 0 : 0.5f);
            // ступня встала, если фаза пересекла границу «воздух → опора»
            if (Math.floor(now - edge) > Math.floor(before - edge)) {
                Vec3 f = Vec3.directionFromRotation(0, yBodyRot);
                Vec3 side = new Vec3(-f.z, 0, f.x).scale(foot == 0 ? 2.6 : -2.6);
                Vec3 at = position().add(side).add(f.scale(-1.0));
                BlockState floor = level().getBlockState(BlockPos.containing(at.x, getY() - 0.5, at.z));
                if (floor.isAir()) floor = Blocks.BASALT.defaultBlockState();
                for (int i = 0; i < 14; i++) {
                    level().addParticle(new BlockParticleOption(ParticleTypes.BLOCK, floor), at.x + random.nextGaussian() * 0.8,
                            getY() + 0.15, at.z + random.nextGaussian() * 0.8, random.nextGaussian() * 0.1, 0.12, random.nextGaussian() * 0.1);
                }
                level().playLocalSound(at.x, getY(), at.z, SoundEvents.ANVIL_LAND, net.minecraft.sounds.SoundSource.HOSTILE, 0.9f, 0.55f, false);
                if (stepHook != null) stepHook.accept(this, 0.3f);
            }
        }
    }

    private void setPhase(int phase) {
        entityData.set(PHASE, phase);
        bossBar.setColor(phase == 1 ? BossEvent.BossBarColor.RED
                : phase == 2 ? BossEvent.BossBarColor.YELLOW : BossEvent.BossBarColor.PURPLE);
        AttributeModifier rage = new AttributeModifier(EchoesMod.id("architect_rage"), 0.25,
                AttributeModifier.Operation.ADD_MULTIPLIED_BASE);
        if (phase >= 3) {
            getAttribute(Attributes.MOVEMENT_SPEED).addOrReplacePermanentModifier(rage);
            getAttribute(Attributes.ATTACK_DAMAGE).addOrReplacePermanentModifier(rage);
        }
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (attackState() == STATE_ROAR && !source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) return false;
        float before = getHealth();
        if (attackState() == STATE_STUN) amount *= 1.5f;
        if (!ignoreArmor && armor() > 0) amount *= armor() == 2 ? 0.45f : 0.7f;
        boolean hurt = super.hurt(source, amount);
        if (!hurt || level().isClientSide) return hurt;
        if (attackState() == STATE_FORGE) {
            forgeDamage += before - getHealth();
            if (forgeDamage >= forgeNeed) {
                tellNearby("Ковка сорвана! Архитектор оглушён!");
                stagger();
            }
        }
        Entity held = getFirstPassenger();
        if (held != null && source.getEntity() instanceof Player helper && helper != held) {
            freeDamage += before - getHealth();
            if (freeDamage >= FREE_DAMAGE) {
                release();
                playSound(SoundEvents.CHAIN_BREAK, 3.0f, 0.8f);
            }
        }
        int phase = phase();
        if (isAlive() && phase < 3 && getHealth() <= PHASE_HP[phase]) startRoar(phase + 1);
        else if (isAlive() && phase >= 3 && !collapse && getHealth() <= getMaxHealth() * 0.10f) startCollapse();
        return hurt;
    }

    @Override
    public void die(DamageSource source) {
        if (!level().isClientSide) {
            release();
            clearWalls();
            clearLoads();
            clearMinions();
            ServerLevel sl = (ServerLevel) level();
            BlockPos heart = home;
            if (heart == null || !sl.getBlockState(heart).is(EchoesMod.FORGE_HEART)) {
                heart = dev.echoes.world.ArenaCollapse.findHeart(sl, blockPosition());
            }
            if (heart != null) dev.echoes.world.ArenaCollapse.start(sl, heart);
        }
        super.die(source);
    }

    @Override
    public void remove(Entity.RemovalReason reason) {
        if (!level().isClientSide && reason.shouldDestroy()) clearWalls();
        super.remove(reason);
    }

    // ---------- огненные трещины ----------

    private void castFissures(Vec3 origin) {
        List<Player> targets = new ArrayList<>(level().getEntitiesOfClass(Player.class,
                getBoundingBox().inflate(32), p -> p.isAlive() && !p.isSpectator()));
        targets.sort((a, b) -> Double.compare(a.distanceToSqr(this), b.distanceToSqr(this)));
        int lines = phase() == 2 ? 3 : 5;
        Vec3 from = new Vec3(origin.x, getY(), origin.z);
        for (int i = 0; i < lines; i++) {
            Vec3 dir;
            double length = 22;
            if (i < targets.size()) {
                Vec3 to = targets.get(i).position().subtract(from);
                dir = new Vec3(to.x, 0, to.z).normalize();
                length = Math.min(24, to.horizontalDistance() + 4);
            } else {
                double angle = random.nextDouble() * Math.PI * 2;
                dir = new Vec3(Math.cos(angle), 0, Math.sin(angle));
            }
            fissures.add(new Fissure(from, dir, length));
        }
        playSound(SoundEvents.LAVA_POP, 3.0f, 0.5f);
    }

    private void tickFissures() {
        if (fissures.isEmpty()) return;
        ServerLevel level = (ServerLevel) level();
        for (Iterator<Fissure> it = fissures.iterator(); it.hasNext(); ) {
            Fissure f = it.next();
            if (f.age < FISSURE_DELAY) {
                if (f.age % 2 == 0) {
                    for (double d = 1; d < f.length; d += 1.0) {
                        Vec3 p = f.from.add(f.dir.scale(d));
                        level.sendParticles(ParticleTypes.SMALL_FLAME, p.x, f.from.y + 0.1, p.z, 1, 0.15, 0, 0.15, 0.0);
                        if (f.age % 6 == 0) {
                            level.sendParticles(ParticleTypes.LARGE_SMOKE, p.x, f.from.y + 0.2, p.z, 1, 0.1, 0.1, 0.1, 0.01);
                        }
                    }
                }
            } else if (f.age == FISSURE_DELAY) {
                for (double d = 1; d < f.length; d += 1.0) {
                    Vec3 p = f.from.add(f.dir.scale(d));
                    level.sendParticles(ParticleTypes.LAVA, p.x, f.from.y + 0.3, p.z, 3, 0.4, 0.2, 0.4, 0);
                    level.sendParticles(ParticleTypes.FLAME, p.x, f.from.y + 0.5, p.z, 8, 0.3, 1.0, 0.3, 0.05);
                }
                level.playSound(null, f.from.x + f.dir.x * f.length / 2, f.from.y, f.from.z + f.dir.z * f.length / 2,
                        SoundEvents.DRAGON_FIREBALL_EXPLODE, net.minecraft.sounds.SoundSource.HOSTILE, 3.0f, 0.8f);
                for (LivingEntity victim : level.getEntitiesOfClass(LivingEntity.class,
                        new AABB(f.from, f.from.add(f.dir.scale(f.length))).inflate(2.5, 3.0, 2.5),
                        e -> e != this && e.isAlive())) {
                    if (Math.abs(victim.getY() - f.from.y) > 3.5) continue;
                    if (distanceToSegment(victim.position(), f.from, f.dir, f.length) > 1.7) continue;
                    if (victim.hurt(damageSources().mobAttack(this), 12)) {
                        victim.igniteForSeconds(5);
                        victim.push(0, 0.8, 0);
                        victim.hurtMarked = true;
                    }
                }
            }
            if (++f.age > FISSURE_DELAY + 4) it.remove();
        }
    }

    private static double distanceToSegment(Vec3 p, Vec3 from, Vec3 dir, double length) {
        Vec3 to = p.subtract(from);
        double along = Mth.clamp(to.x * dir.x + to.z * dir.z, 0, length);
        double dx = to.x - dir.x * along;
        double dz = to.z - dir.z * along;
        return Math.sqrt(dx * dx + dz * dz);
    }

    // ---------- ударная волна по земле ----------

    private void tickRing() {
        if (ringAge < 0) return;
        ServerLevel level = (ServerLevel) level();
        double r = 2.5 + ringAge * 1.15;
        int points = (int) (r * 3);
        for (int i = 0; i < points; i++) {
            double a = Math.PI * 2 * i / points;
            double x = ringOrigin.x + Math.cos(a) * r;
            double z = ringOrigin.z + Math.sin(a) * r;
            level.sendParticles(ParticleTypes.POOF, x, getY() + 0.2, z, 1, 0.05, 0.05, 0.05, 0.02);
            if (phase() >= 3 && i % 3 == 0) level.sendParticles(ParticleTypes.FLAME, x, getY() + 0.3, z, 1, 0.1, 0.1, 0.1, 0.01);
        }
        float damage = phase() == 2 ? 10 : 14;
        for (LivingEntity victim : level.getEntitiesOfClass(LivingEntity.class,
                new AABB(ringOrigin, ringOrigin).inflate(r + 2, 3, r + 2), e -> e != this && e.isAlive())) {
            double dist = victim.position().subtract(ringOrigin).horizontalDistance();
            if (Math.abs(dist - r) > 1.4 || !victim.onGround() || ringHit.contains(victim.getId())) continue;
            ringHit.add(victim.getId());
            if (victim.hurt(damageSources().mobAttack(this), damage)) {
                Vec3 away = victim.position().subtract(ringOrigin);
                Vec3 push = new Vec3(away.x, 0, away.z).normalize();
                victim.push(push.x * 0.9, 0.45, push.z * 0.9);
                victim.hurtMarked = true;
            }
        }
        if (++ringAge > 12) ringAge = -1;
    }

    // ---------- базальтовые стены ----------

    private void castWalls() {
        ServerLevel level = (ServerLevel) level();
        List<Player> targets = level.getEntitiesOfClass(Player.class, getBoundingBox().inflate(24),
                p -> p.isAlive() && !p.isSpectator() && distanceToSqr(p) > 36);
        int count = Math.min(targets.size(), phase());
        for (int i = 0; i < count; i++) {
            Player target = targets.get(random.nextInt(targets.size()));
            Vec3 toBoss = position().subtract(target.position());
            Vec3 dir = new Vec3(toBoss.x, 0, toBoss.z).normalize();
            Vec3 tangent = new Vec3(-dir.z, 0, dir.x);
            Vec3 center = target.position().add(dir.scale(3.0));
            List<BlockPos> placed = new ArrayList<>();
            for (int w = -2; w <= 2; w++) {
                Vec3 column = center.add(tangent.scale(w));
                BlockPos base = BlockPos.containing(column.x, target.getY(), column.z);
                if (!level.getBlockState(base.below()).isFaceSturdy(level, base.below(), net.minecraft.core.Direction.UP)) continue;
                for (int h = 0; h < 4; h++) {
                    BlockPos pos = base.above(h);
                    BlockState old = level.getBlockState(pos);
                    if (!(old.isAir() || old.canBeReplaced()) || !old.getFluidState().isEmpty()) break;
                    if (!level.getEntitiesOfClass(LivingEntity.class, new AABB(pos)).isEmpty()) break;
                    level.setBlockAndUpdate(pos, h == 3 ? Blocks.BASALT.defaultBlockState() : Blocks.BLACKSTONE.defaultBlockState());
                    placed.add(pos);
                }
            }
            if (!placed.isEmpty()) {
                walls.add(new Wall(placed, WALL_LIFE));
                level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.BLACKSTONE.defaultBlockState()),
                        center.x, target.getY() + 1.5, center.z, 50, 2.0, 1.5, 0.4, 0.1);
                level.playSound(null, center.x, target.getY(), center.z, SoundEvents.ANVIL_LAND,
                        net.minecraft.sounds.SoundSource.HOSTILE, 2.0f, 0.4f);
            }
        }
    }

    private void tickWalls() {
        for (Iterator<Wall> it = walls.iterator(); it.hasNext(); ) {
            Wall wall = it.next();
            if (--wall.ticks <= 0) {
                removeWall(wall);
                it.remove();
            }
        }
    }

    private void removeWall(Wall wall) {
        ServerLevel level = (ServerLevel) level();
        for (BlockPos pos : wall.blocks) {
            BlockState state = level.getBlockState(pos);
            if (state.is(Blocks.BLACKSTONE) || state.is(Blocks.BASALT)) level.destroyBlock(pos, false);
        }
    }

    private void clearWalls() {
        for (Wall wall : walls) removeWall(wall);
        walls.clear();
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("Phase", phase());
        if (home != null) tag.putLong("Home", home.asLong());
        tag.putInt("Armor", armor());
        tag.putBoolean("Collapse", collapse);
        tag.putInt("CollapseAge", collapseAge);
        tag.putDouble("CX", collapseCenter.x);
        tag.putDouble("CY", collapseCenter.y);
        tag.putDouble("CZ", collapseCenter.z);
        ListTag list = new ListTag();
        for (Wall wall : walls) {
            CompoundTag entry = new CompoundTag();
            entry.putInt("Ticks", wall.ticks);
            entry.putLongArray("Blocks", wall.blocks.stream().mapToLong(BlockPos::asLong).toArray());
            list.add(entry);
        }
        tag.put("Walls", list);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("Phase")) setPhase(Math.max(1, Math.min(3, tag.getInt("Phase"))));
        if (tag.contains("Home")) home = BlockPos.of(tag.getLong("Home"));
        entityData.set(ARMOR, tag.getInt("Armor"));
        collapse = tag.getBoolean("Collapse");
        collapseAge = tag.getInt("CollapseAge");
        collapseCenter = new Vec3(tag.getDouble("CX"), tag.getDouble("CY"), tag.getDouble("CZ"));
        walls.clear();
        for (Tag raw : tag.getList("Walls", Tag.TAG_COMPOUND)) {
            CompoundTag entry = (CompoundTag) raw;
            List<BlockPos> blocks = new ArrayList<>();
            for (long packed : entry.getLongArray("Blocks")) blocks.add(BlockPos.of(packed));
            walls.add(new Wall(blocks, entry.getInt("Ticks")));
        }
    }

    // ---------- эффекты ----------

    /** дым из труб на спине и искры из горнила */
    private void smoke() {
        if (forged() > 0 && tickCount % 2 == 0) {
            Vec3 head = local(-3.4, 3.2, 3.0);
            level().addParticle(ParticleTypes.FLAME, head.x + random.nextGaussian() * 0.5, head.y + random.nextDouble() * 1.5,
                    head.z + random.nextGaussian() * 0.5, 0, 0.05, 0);
            level().addParticle(ParticleTypes.LAVA, head.x, head.y + 1, head.z, 0, 0, 0);
        }
        Vec3 forward = Vec3.directionFromRotation(0, yBodyRot);
        Vec3 side = new Vec3(-forward.z, 0, forward.x);
        if (tickCount % 3 == 0) {
            Vec3 pipe = position().add(forward.scale(-1.3)).add(side.scale((random.nextInt(3) - 1) * 1.4));
            level().addParticle(ParticleTypes.LARGE_SMOKE, pipe.x, getY() + 10.1, pipe.z, 0, 0.07, 0);
        }
        if (random.nextInt(5) == 0) {
            Vec3 furnace = position().add(forward.scale(1.9)).add(side.scale((random.nextDouble() - 0.5) * 1.2));
            level().addParticle(ParticleTypes.SMALL_FLAME, furnace.x, getY() + 5.6 + random.nextDouble(),
                    furnace.z, forward.x * 0.03, 0.02, forward.z * 0.03);
        }
        if (random.nextInt(3) == 0) {
            level().addParticle(ParticleTypes.WHITE_ASH, getRandomX(1.2), getRandomY() + 1, getRandomZ(1.2), 0, 0, 0);
        }
        // в последней фазе он горит
        if (phase() >= 3 && random.nextInt(2) == 0) {
            level().addParticle(ParticleTypes.FLAME, getRandomX(1.6), getY() + random.nextDouble() * 9, getRandomZ(1.6), 0, 0.05, 0);
        }
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        bossBar.setProgress(getHealth() / getMaxHealth());
        scheduleAttacks();
        notYetTick();
        if (phase() <= 2 && getTarget() != null && --loadCd <= 0
                && level().getEntitiesOfClass(HangingLoad.class, getBoundingBox().inflate(60)).isEmpty()) {
            loadCd = 20 * 30;
            spawnLoads();
        }
    }

    @Override
    public AABB getBoundingBoxForCulling() {
        return super.getBoundingBoxForCulling().inflate(6, 3, 6);
    }

    @Override
    public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        bossBar.addPlayer(player);
        forgeBar.addPlayer(player);
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        bossBar.removePlayer(player);
        forgeBar.removePlayer(player);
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
