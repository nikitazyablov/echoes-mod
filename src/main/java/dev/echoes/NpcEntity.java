package dev.echoes;

import dev.echoes.dialogue.DialogueManager;
import net.minecraft.nbt.CompoundTag;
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
    private static final int TALK_TICKS = 60;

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
                .add(Attributes.MOVEMENT_SPEED, 0.0);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(TALK, 0);
    }

    /** Пока идёт разговор, модель жестикулирует. */
    public boolean isTalking() {
        return entityData.get(TALK) > 0;
    }

    public void talkTo(Player player) {
        entityData.set(TALK, TALK_TICKS);
        getLookControl().setLookAt(player);
    }

    @Override
    public void tick() {
        super.tick();
        if (!level().isClientSide()) {
            int t = entityData.get(TALK);
            if (t > 0) entityData.set(TALK, t - 1);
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
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("Dialogue")) dialogue = tag.getString("Dialogue");
    }
}
