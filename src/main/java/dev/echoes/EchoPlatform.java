package dev.echoes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.entity.IEntityWithComplexSpawn;
import net.neoforged.neoforge.event.entity.EntityMountEvent;

/** Вырванный кусок арены: пока летит это сущность, наверху снова становится блоками. */
public class EchoPlatform extends Entity implements IEntityWithComplexSpawn {
    public static final int DURATION = 120;

    public record Piece(int x, int y, int z, BlockState state) {
    }

    private final List<Piece> pieces = new ArrayList<>();
    private final Map<UUID, Vec3> offsets = new HashMap<>();
    private double startY;
    private int height;
    private int age;
    private boolean landing;

    public EchoPlatform(EntityType<? extends EchoPlatform> type, Level level) {
        super(type, level);
        noPhysics = true;
        noCulling = true;
    }

    public void init(BlockPos floor, int height, List<Piece> list) {
        setPos(floor.getX() + 0.5, floor.getY(), floor.getZ() + 0.5);
        this.startY = floor.getY();
        this.height = height;
        pieces.addAll(list);
    }

    /** Пока остров летит, с него нельзя слезть на шифт. */
    public static void onMount(EntityMountEvent event) {
        if (event.isDismounting() && !event.getLevel().isClientSide
                && event.getEntityBeingMounted() instanceof EchoPlatform platform
                && !platform.landing && !platform.isRemoved()
                && event.getEntityMounting() instanceof ServerPlayer player && player.isAlive() && !player.isRemoved()
                && !player.hasDisconnected()) {
            event.setCanceled(true);
        }
    }

    public List<Piece> pieces() {
        return pieces;
    }

    public static double ease(double t) {
        t = Math.max(0, Math.min(1, t));
        return t * t * (3 - 2 * t);
    }

    @Override
    public void tick() {
        super.tick();
        age++;
        setPos(getX(), startY + height * ease((double) age / DURATION), getZ());
        if (!level().isClientSide && age >= DURATION) land();
    }

    // превращается обратно в блоки и ставит пассажиров на пол
    private void land() {
        BlockPos floor = BlockPos.containing(getX(), startY + height, getZ());
        for (Piece piece : pieces) {
            BlockPos pos = floor.offset(piece.x(), piece.y(), piece.z());
            if (!level().getBlockState(pos).hasBlockEntity() && !level().isOutsideBuildHeight(pos)) {
                level().setBlock(pos, piece.state(), Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE);
            }
        }
        landing = true;
        for (Entity passenger : new ArrayList<>(getPassengers())) {
            Vec3 off = offset(passenger);
            passenger.stopRiding();
            passenger.teleportTo(getX() + off.x, floor.getY() + 1.05, getZ() + off.z);
            passenger.resetFallDistance();
        }
        discard();
    }

    private Vec3 offset(Entity passenger) {
        return offsets.computeIfAbsent(passenger.getUUID(),
                id -> new Vec3(passenger.getX() - getX(), 0, passenger.getZ() - getZ()));
    }

    @Override
    protected void positionRider(Entity passenger, MoveFunction move) {
        Vec3 off = offset(passenger);
        move.accept(passenger, getX() + off.x, getY() + 1.0, getZ() + off.z);
    }

    @Override
    protected boolean canAddPassenger(Entity passenger) {
        return true;
    }

    @Override
    public boolean shouldRiderSit() {
        return false;
    }

    @Override
    public void lerpTo(double x, double y, double z, float yRot, float xRot, int steps) {
    }

    @Override
    public boolean shouldRenderAtSqrDistance(double distance) {
        return true;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
    }

    @Override
    public void writeSpawnData(RegistryFriendlyByteBuf buf) {
        buf.writeDouble(startY);
        buf.writeVarInt(height);
        buf.writeVarInt(age);
        buf.writeVarInt(pieces.size());
        for (Piece p : pieces) {
            buf.writeByte(p.x());
            buf.writeByte(p.y());
            buf.writeByte(p.z());
            buf.writeVarInt(Block.getId(p.state()));
        }
    }

    @Override
    public void readSpawnData(RegistryFriendlyByteBuf buf) {
        startY = buf.readDouble();
        height = buf.readVarInt();
        age = buf.readVarInt();
        int count = buf.readVarInt();
        pieces.clear();
        for (int i = 0; i < count; i++) {
            pieces.add(new Piece(buf.readByte(), buf.readByte(), buf.readByte(), Block.stateById(buf.readVarInt())));
        }
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        tag.putDouble("StartY", startY);
        tag.putInt("Height", height);
        tag.putInt("Age", age);
        tag.putIntArray("Pieces", pieces.stream()
                .flatMapToInt(p -> java.util.stream.IntStream.of(p.x(), p.y(), p.z(), Block.getId(p.state())))
                .toArray());
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        startY = tag.getDouble("StartY");
        height = tag.getInt("Height");
        age = tag.getInt("Age");
        int[] data = tag.getIntArray("Pieces");
        pieces.clear();
        for (int i = 0; i + 3 < data.length; i += 4) {
            pieces.add(new Piece(data[i], data[i + 1], data[i + 2], Block.stateById(data[i + 3])));
        }
    }
}
