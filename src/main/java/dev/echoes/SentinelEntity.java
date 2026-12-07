package dev.echoes;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

/** Часовой: солдат окопов, охраняет убежище выживших. */
public class SentinelEntity extends NpcEntity {
    public SentinelEntity(EntityType<? extends NpcEntity> type, Level level) {
        super(type, level);
    }

    @Override
    public String variant() {
        return "sentinel";
    }
}
