package dev.echoes;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

/** Обычный житель деревни: одна из четырёх внешностей и случайное имя. */
public class VillagerEntity extends NpcEntity {
    private static final EntityDataAccessor<Integer> STYLE = SynchedEntityData.defineId(VillagerEntity.class, EntityDataSerializers.INT);
    private static final String[] NAMES = {"Горан", "Мирей", "Тобиас", "Лена", "Хельга", "Ивар", "Орса", "Бран", "Талия", "Ёрик", "Дагна", "Всеслав"};

    public VillagerEntity(EntityType<? extends NpcEntity> type, Level level) {
        super(type, level);
        if (!level.isClientSide()) {
            entityData.set(STYLE, random.nextInt(4));
            setCustomName(Component.literal(NAMES[random.nextInt(NAMES.length)]));
        }
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(STYLE, 0);
    }

    @Override
    public String variant() {
        return "villager";
    }

    @Override
    public String skin() {
        return "villager_" + Math.floorMod(entityData.get(STYLE), 4);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("Style", entityData.get(STYLE));
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("Style")) entityData.set(STYLE, tag.getInt("Style"));
    }
}
