package dev.echoes;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

/** Снаряд буллетхелла. Летит одинаково на сервере и клиенте, поэтому не дёргается. */
public class EchoOrb extends Entity {
    public static final int ORB = 0, NEEDLE = 1, RED = 2, WISP = 3;
    private static final float[] DAMAGE = {5, 6, 7, 5};
    private static final double[] RADIUS = {0.25, 0.15, 0.3, 0.25};
    private static final float NO_FLOOR = -100000;

    private static final EntityDataAccessor<Integer> KIND =
            SynchedEntityData.defineId(EchoOrb.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Vector3f> VELOCITY =
            SynchedEntityData.defineId(EchoOrb.class, EntityDataSerializers.VECTOR3);
    private static final EntityDataAccessor<Float> CURVE =
            SynchedEntityData.defineId(EchoOrb.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> FLOOR =
            SynchedEntityData.defineId(EchoOrb.class, EntityDataSerializers.FLOAT);

    private LivingEntity owner;
    private Vec3 velocity;
    private int life = 130;

    public EchoOrb(EntityType<? extends EchoOrb> type, Level level) {
        super(type, level);
        noPhysics = true;
    }

    /** floor: высота, дойдя до которой снаряд летит дальше горизонтально. */
    public static void spawn(Level level, LivingEntity owner, int kind, Vec3 from, Vec3 velocity,
                             float curve, double floor) {
        EchoOrb orb = EchoesMod.ORB.create(level);
        if (orb == null) return;
        orb.owner = owner;
        orb.entityData.set(KIND, kind);
        orb.entityData.set(VELOCITY, velocity.toVector3f());
        orb.entityData.set(CURVE, curve);
        orb.entityData.set(FLOOR, (float) floor);
        orb.setPos(from);
        level.addFreshEntity(orb);
    }

    public Vec3 velocity() {
        return velocity != null ? velocity : new Vec3(entityData.get(VELOCITY));
    }

    public int kind() {
        return entityData.get(KIND);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(KIND, ORB);
        builder.define(VELOCITY, new Vector3f());
        builder.define(CURVE, 0f);
        builder.define(FLOOR, NO_FLOOR);
    }

    @Override
    public void tick() {
        super.tick();
        if (velocity == null) velocity = new Vec3(entityData.get(VELOCITY));
        float curve = entityData.get(CURVE);
        if (curve != 0) velocity = velocity.yRot(curve);
        float floor = entityData.get(FLOOR);
        if (velocity.y < 0 && getY() + velocity.y <= floor) {
            double speed = velocity.length();
            velocity = new Vec3(velocity.x, 0, velocity.z).normalize().scale(speed);
            setPos(getX(), floor, getZ());
        }
        Vec3 from = position();
        Vec3 to = from.add(velocity);
        setPos(to);
        if (level().isClientSide) return;

        BlockPos pos = blockPosition();
        if (--life <= 0 || owner == null || !owner.isAlive()
                || !level().getBlockState(pos).getCollisionShape(level(), pos).isEmpty()) {
            discard();
            return;
        }
        double radius = RADIUS[kind()];
        for (Player p : level().getEntitiesOfClass(Player.class, new AABB(from, to).inflate(1), Player::isAlive)) {
            if (p.isCreative() || p.isSpectator()) continue;
            AABB box = p.getBoundingBox().inflate(radius);
            if (box.contains(to) || box.clip(from, to).isPresent()) {
                p.hurt(damageSources().mobProjectile(this, owner), DAMAGE[kind()]);
                discard();
                return;
            }
        }
    }

    @Override
    public void lerpTo(double x, double y, double z, float yRot, float xRot, int steps) {
        // позицию клиент считает сам
    }

    @Override
    public boolean shouldRenderAtSqrDistance(double distance) {
        return distance < 128 * 128;
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
    }
}
