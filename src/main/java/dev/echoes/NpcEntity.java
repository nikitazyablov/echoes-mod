package dev.echoes;

import dev.echoes.dialogue.DialogueManager;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

/**
 * Основа всех NPC: неподвижный бессмертный персонаж, ПКМ открывает диалог (data/echoes/dialogues/*.json).
 * Диалог по умолчанию называется так же, как вариант NPC (echoes:elder); другой можно задать тегом:
 * /summon echoes:elder ~ ~ ~ {Dialogue:"echoes:другой_диалог"}
 */
public abstract class NpcEntity extends PathfinderMob {
    private static final EntityDataAccessor<Integer> TALK = SynchedEntityData.defineId(NpcEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> ACTIVITY = SynchedEntityData.defineId(NpcEntity.class, EntityDataSerializers.INT);
    private static final int TALK_TICKS = 60;

    /** Занятия NPC (синхронизируются на клиент, по ним модель выбирает позу). */
    public static final int A_IDLE = 0, A_FORGE = 1, A_HAMMER = 2, A_TALK = 3, A_LISTEN = 4, A_WATCH = 5, A_MEASURE = 6,
            A_DRINK = 7, A_SLEEP = 8, A_GIVE = 9, A_WORK = 10;

    private final NpcRoutine routine = new NpcRoutine(this);
    private BlockPos home;

    private String dialogue;

    protected NpcEntity(EntityType<? extends NpcEntity> type, Level level) {
        super(type, level);
        setPersistenceRequired();
        setInvulnerable(true);
        setCustomName(Component.translatable("entity.echoes." + variant()));
        setCustomNameVisible(true);
    }

    /** elder, sentinel, smith, builder или villager: по нему выбираются текстура, детали модели и диалог. */
    public abstract String variant();

    /** Ключ текстуры/модели: у большинства совпадает с variant(), у жителей зависит от внешности. */
    public String skin() {
        return variant();
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20.0)
                .add(Attributes.MOVEMENT_SPEED, 0.22);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(TALK, 0);
        builder.define(ACTIVITY, 0);
    }

    /** Пока идёт разговор, модель жестикулирует. */
    public boolean isTalking() {
        return entityData.get(TALK) > 0 || activity() == A_TALK;
    }

    public int activity() {
        return entityData.get(ACTIVITY);
    }

    public void setActivity(int a) {
        if (entityData.get(ACTIVITY) != a) entityData.set(ACTIVITY, a);
    }

    public NpcRoutine routine() {
        return routine;
    }

    /** Дом NPC: место, где он появился (или куда его поставили). */
    public BlockPos home() {
        return home != null ? home : blockPosition();
    }

    public void talkTo(Player player) {
        entityData.set(TALK, TALK_TICKS);
        getLookControl().setLookAt(player);
    }

    @Override
    public void tick() {
        super.tick();
        if (!level().isClientSide()) {
            if (home == null) home = blockPosition();
            int t = entityData.get(TALK);
            if (t > 0) {
                entityData.set(TALK, t - 1);
                getNavigation().stop();
                routine.holdForPlayer();
            } else {
                routine.tick();
            }
            workEffects();
        }
    }

    /** Звуки и искры в такт анимации (кузнец бьёт молотом на 41-м тике 72-тикового цикла, строитель на 24-м из 40). */
    private void workEffects() {
        int a = activity();
        if (a == A_FORGE && tickCount % 72 == 41) {
            level().playSound(null, blockPosition(), SoundEvents.ANVIL_PLACE, SoundSource.NEUTRAL, 0.35f, 1.5f);
            if (level() instanceof net.minecraft.server.level.ServerLevel sl) {
                double r = Math.toRadians(yBodyRot);
                sl.sendParticles(ParticleTypes.LAVA, getX() - Math.sin(r) * 0.9, getY() + 0.9, getZ() + Math.cos(r) * 0.9, 3, 0.1, 0.1, 0.1, 0.0);
            }
        } else if (a == A_HAMMER && tickCount % 40 == 24) {
            level().playSound(null, blockPosition(), SoundEvents.WOOD_PLACE, SoundSource.NEUTRAL, 0.5f, 1.1f);
        }
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new LookAtPlayerGoal(this, Player.class, 8.0f));
        goalSelector.addGoal(2, new RandomLookAroundGoal(this));
    }

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (hand != InteractionHand.MAIN_HAND) return InteractionResult.PASS;
        if (!level().isClientSide() && player instanceof ServerPlayer sp) {
            ResourceLocation id = ResourceLocation.tryParse(dialogue != null ? dialogue : "echoes:" + variant());
            if (id != null) {
                talkTo(player);
                DialogueManager.open(sp, this, id);
            }
        }
        return InteractionResult.sidedSuccess(level().isClientSide());
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    public boolean removeWhenFarAway(double distanceSqr) {
        return false;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (dialogue != null) tag.putString("Dialogue", dialogue);
        if (home != null) tag.putIntArray("Home", new int[]{home.getX(), home.getY(), home.getZ()});
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("Dialogue")) dialogue = tag.getString("Dialogue");
        int[] h = tag.getIntArray("Home");
        if (h.length == 3) home = new BlockPos(h[0], h[1], h[2]);
    }
}
