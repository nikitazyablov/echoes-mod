package dev.echoes;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

/** Старец: Хранитель, переживший Разлом. */
public class ElderEntity extends NpcEntity {
    public ElderEntity(EntityType<? extends NpcEntity> type, Level level) {
        super(type, level);
    }

    @Override
    public String variant() {
        return "elder";
    }
}
