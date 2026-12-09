package dev.echoes;

import dev.echoes.dialogue.DialogueManager;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * Груз на цепи: огромная наковальня висит над ареной на лебёдке. Если ударить по лебёдке (мечом или стрелой),
 * цепь рвётся и груз падает вниз ровно над ней: на того, кто под ним, и, если повезёт, на Архитектора.
 */
public class HangingLoad extends Entity {
    /** на какой высоте над лебёдкой висит дно груза */
    public static final int HEIGHT = 13;
    private static final EntityDataAccessor<Float> DROP =
            SynchedEntityData.defineId(HangingLoad.class, EntityDataSerializers.FLOAT);

    private int cut = -1;
    private float fallSpeed;
    private int age;
    private float dropOld;
    private float dropNow;

    public HangingLoad(EntityType<? extends HangingLoad> type, Level level) {
        super(type, level);
        noCulling = true;
        setNoGravity(true);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(DROP, 0.0f);
    }

    /** сколько груз уже пролетел вниз (плавно, для рендера) */
    public float drop(float partialTick) {
        return dropOld + (dropNow - dropOld) * partialTick;
    }

    public boolean isHanging() {
        return entityData.get(DROP) == 0.0f;
    }

    @Override
    public boolean isPickable() {
        return !isRemoved();
    }

    private java.util.UUID crushId;

    /** диалог: «Мне говорили, что это может понадобиться позже» */
    @Override
    public InteractionResult interact(Player player, InteractionHand hand) {
        if (hand != InteractionHand.MAIN_HAND || cut >= 0 || crushId != null) return InteractionResult.PASS;
        if (!level().isClientSide && player instanceof ServerPlayer sp) {
            DialogueManager.open(sp, this, EchoesMod.id("load"));
        }
        return InteractionResult.sidedSuccess(level().isClientSide);
    }

    /** выбор «ослушаться»: игрока ставят под груз, взгляд вверх, цепь рвётся, и груз падает ему на голову */
    public void crush(ServerPlayer sp) {
        if (cut >= 0 || crushId != null) return;
        crushId = sp.getUUID();
        cut = 30;
        sp.connection.teleport(getX(), getY(), getZ(), sp.getYRot(), -90.0f);
        sp.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 10, false, false));
        sp.addEffect(new MobEffectInstance(MobEffects.JUMP, 60, 200, false, false));
        playSound(SoundEvents.CHAIN_BREAK, 3.0f, 0.6f);
        playSound(SoundEvents.WARDEN_HEARTBEAT, 4.0f, 0.6f);
    }

    private void crushTick(ServerLevel level) {
        if (level.getPlayerByUUID(crushId) instanceof ServerPlayer sp && sp.isAlive() && cut != 0) {
            // удержать под грузом и смотреть вверх, пока он падает
            if (sp.distanceToSqr(getX(), sp.getY(), getZ()) > 0.25) {
                sp.connection.teleport(getX(), sp.getY(), getZ(), sp.getYRot(), -90.0f);
            }
            if (cut > 0 && cut % 6 == 0) playSound(SoundEvents.CHAIN_PLACE, 3.0f, 0.5f);
        }
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (level().isClientSide || cut >= 0 || isRemoved()) return false;
        Entity attacker = source.getEntity();
        if (attacker == null || attacker instanceof AshenArchitectEntity) return false;
        cut = 12;
        playSound(SoundEvents.CHAIN_BREAK, 3.0f, 0.7f);
        ((ServerLevel) level()).sendParticles(ParticleTypes.CRIT, getX(), getY() + 1.5, getZ(), 20, 0.4, 0.5, 0.4, 0.3);
        return true;
    }

    @Override
    public void tick() {
        super.tick();
        dropOld = dropNow;
        dropNow = entityData.get(DROP);
        if (level().isClientSide) return;
        ServerLevel level = (ServerLevel) level();
        age++;
        if (crushId != null) crushTick(level);
        if (cut < 0) return;
        if (cut > 0) {
            cut--;
            // метка на земле: сюда упадёт
            if (cut % 2 == 0) {
                for (int i = 0; i < 12; i++) {
                    double a = i * Math.PI / 6 + age * 0.15;
                    level.sendParticles(ParticleTypes.FLAME, getX() + Math.cos(a) * 3.4, getY() + 0.1, getZ() + Math.sin(a) * 3.4, 1, 0, 0, 0, 0);
                }
            }
            return;
        }
        fallSpeed = Math.min(fallSpeed + 0.12f, 3.0f);
        float before = entityData.get(DROP);
        float after = Math.min(HEIGHT, before + fallSpeed);
        entityData.set(DROP, after);
        // груз в этот тик прошёл по высоте от before до after: ищем под ним Архитектора
        double bottom = getY() + HEIGHT - after;
        double top = getY() + HEIGHT - before + 3.2;
        AABB swept = new AABB(getX() - 1.6, bottom, getZ() - 1.6, getX() + 1.6, top, getZ() + 1.6);
        for (AshenArchitectEntity boss : level.getEntitiesOfClass(AshenArchitectEntity.class, swept)) {
            boss.loadHit(this);
            impact(level);
            return;
        }
        if (after >= HEIGHT) impact(level);
    }

    private void impact(ServerLevel level) {
        double y = getY();
        level.sendParticles(ParticleTypes.EXPLOSION_EMITTER, getX(), y + 0.5, getZ(), 1, 0, 0, 0, 0);
        level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.ANVIL.defaultBlockState()),
                getX(), y + 0.3, getZ(), 60, 1.8, 0.3, 1.8, 0.2);
        level.playSound(null, getX(), y, getZ(), SoundEvents.ANVIL_LAND, SoundSource.HOSTILE, 5.0f, 0.4f);
        for (LivingEntity victim : level.getEntitiesOfClass(LivingEntity.class,
                new AABB(getX() - 4.2, y - 1, getZ() - 4.2, getX() + 4.2, y + 3.5, getZ() + 4.2),
                e -> e.isAlive() && !(e instanceof AshenArchitectEntity))) {
            Vec3 away = victim.position().subtract(position());
            if (away.horizontalDistance() > 4.2) continue;
            victim.hurt(damageSources().anvil(this), 16);
            Vec3 push = new Vec3(away.x, 0, away.z).normalize();
            victim.push(push.x * 0.9, 0.5, push.z * 0.9);
            victim.hurtMarked = true;
        }
        if (crushId != null && level.getPlayerByUUID(crushId) instanceof ServerPlayer sp && sp.isAlive()) {
            sp.hurt(damageSources().anvil(this), 1000.0f);
            if (sp.isAlive() && !sp.isCreative()) sp.kill();
        }
        discard();
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
    }
}
