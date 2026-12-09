package dev.echoes.world;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;

import java.util.HashMap;
import java.util.Map;

/** Именованные точки деревни (кузница, таверна, площадь...), по которым ходят NPC. Хранятся в мире. */
public class VillagePois extends SavedData {
    private final Map<String, BlockPos> points = new HashMap<>();

    public static VillagePois get(ServerLevel level) {
        return level.getServer().overworld().getDataStorage()
                .computeIfAbsent(new SavedData.Factory<>(VillagePois::new, VillagePois::load, null), "echoes_village_pois");
    }

    private static VillagePois load(CompoundTag tag, HolderLookup.Provider registries) {
        VillagePois p = new VillagePois();
        CompoundTag all = tag.getCompound("points");
        for (String key : all.getAllKeys()) {
            int[] c = all.getIntArray(key);
            if (c.length == 3) p.points.put(key, new BlockPos(c[0], c[1], c[2]));
        }
        return p;
    }

    @Override
    public CompoundTag save(CompoundTag tag, HolderLookup.Provider registries) {
        CompoundTag all = new CompoundTag();
        points.forEach((k, v) -> all.putIntArray(k, new int[]{v.getX(), v.getY(), v.getZ()}));
        tag.put("points", all);
        return tag;
    }

    public BlockPos get(String name) {
        return points.get(name);
    }

    public void set(String name, BlockPos pos) {
        points.put(name, pos);
        setDirty();
    }

    public Map<String, BlockPos> all() {
        return points;
    }
}
