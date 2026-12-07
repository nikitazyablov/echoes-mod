package dev.echoes;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

/** Кузнец: чинит оружие выживших и знает про кузню в Нижнем мире. */
public class SmithEntity extends NpcEntity {
    public SmithEntity(EntityType<? extends NpcEntity> type, Level level) {
        super(type, level);
    }

    @Override
    public String variant() {
        return "smith";
    }
}
