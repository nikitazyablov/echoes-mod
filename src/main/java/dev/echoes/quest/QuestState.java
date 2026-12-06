package dev.echoes.quest;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.saveddata.SavedData;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/**
 * Общий прогресс квестов на весь мир (хранится в данных Верхнего мира).
 * Выполнил цель один игрок, засчитывается всем.
 */
public class QuestState extends SavedData {
    public enum Status { ACTIVE, DONE }

    public static final class Progress {
        public Status status = Status.ACTIVE;
        public int[] counts = new int[0];

        public void fit(int size) {
            if (counts.length != size) counts = Arrays.copyOf(counts, size);
        }
    }

    public final Map<ResourceLocation, Progress> quests = new LinkedHashMap<>();
    /** Все игроки, которые заходили в этот мир: каждому положена своя награда. */
    public final Set<UUID> players = new LinkedHashSet<>();
    /** Награды для тех, кого не было онлайн в момент выполнения. */
    public final Map<UUID, List<ResourceLocation>> pending = new HashMap<>();

    @Override
    public CompoundTag save(CompoundTag tag, HolderLookup.Provider registries) {
        ListTag questList = new ListTag();
        for (Map.Entry<ResourceLocation, Progress> e : quests.entrySet()) {
            CompoundTag t = new CompoundTag();
            t.putString("id", e.getKey().toString());
            t.putString("status", e.getValue().status.name());
            t.putIntArray("counts", e.getValue().counts);
            questList.add(t);
        }
        tag.put("quests", questList);

        ListTag playerList = new ListTag();
        for (UUID u : players) playerList.add(StringTag.valueOf(u.toString()));
        tag.put("players", playerList);

        ListTag pendingList = new ListTag();
        for (Map.Entry<UUID, List<ResourceLocation>> e : pending.entrySet()) {
            CompoundTag t = new CompoundTag();
            t.putString("player", e.getKey().toString());
            ListTag ids = new ListTag();
            for (ResourceLocation id : e.getValue()) ids.add(StringTag.valueOf(id.toString()));
            t.put("quests", ids);
            pendingList.add(t);
        }
        tag.put("pending", pendingList);
        return tag;
    }

    public static QuestState load(CompoundTag tag, HolderLookup.Provider registries) {
        QuestState s = new QuestState();
        ListTag questList = tag.getList("quests", Tag.TAG_COMPOUND);
        for (int i = 0; i < questList.size(); i++) {
            CompoundTag t = questList.getCompound(i);
            ResourceLocation id = ResourceLocation.tryParse(t.getString("id"));
            if (id == null) continue;
            Progress p = new Progress();
            try {
                p.status = Status.valueOf(t.getString("status"));
            } catch (IllegalArgumentException ignored) {
            }
            p.counts = t.getIntArray("counts");
            s.quests.put(id, p);
        }
        ListTag playerList = tag.getList("players", Tag.TAG_STRING);
        for (int i = 0; i < playerList.size(); i++) {
            try {
                s.players.add(UUID.fromString(playerList.getString(i)));
            } catch (IllegalArgumentException ignored) {
            }
        }
        ListTag pendingList = tag.getList("pending", Tag.TAG_COMPOUND);
        for (int i = 0; i < pendingList.size(); i++) {
            CompoundTag t = pendingList.getCompound(i);
            try {
                UUID player = UUID.fromString(t.getString("player"));
                List<ResourceLocation> ids = new ArrayList<>();
                ListTag idList = t.getList("quests", Tag.TAG_STRING);
                for (int j = 0; j < idList.size(); j++) {
                    ResourceLocation id = ResourceLocation.tryParse(idList.getString(j));
                    if (id != null) ids.add(id);
                }
                s.pending.put(player, ids);
            } catch (IllegalArgumentException ignored) {
            }
        }
        return s;
    }
}
