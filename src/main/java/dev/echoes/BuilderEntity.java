package dev.echoes;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

/** Строитель: распределяет участки под дома игроков и отстраивает деревню. */
public class BuilderEntity extends NpcEntity {
    public BuilderEntity(EntityType<? extends NpcEntity> type, Level level) {
        super(type, level);
    }

    @Override
    public String variant() {
        return "builder";
    }
}
