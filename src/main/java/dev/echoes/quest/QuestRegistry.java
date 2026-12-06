package dev.echoes.quest;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.mojang.logging.LogUtils;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.GsonHelper;
import net.minecraft.util.profiling.ProfilerFiller;
import org.slf4j.Logger;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

/** Загружает квесты из датапака (data/<namespace>/quests/*.json) при старте мира и при /reload. */
public final class QuestRegistry extends SimpleJsonResourceReloadListener {
    private static final Logger LOGGER = LogUtils.getLogger();
    private static volatile Map<ResourceLocation, Quest> quests = Map.of();

    public QuestRegistry() {
        super(new Gson(), "quests");
    }

    @Override
    protected void apply(Map<ResourceLocation, JsonElement> files, ResourceManager manager, ProfilerFiller profiler) {
        Map<ResourceLocation, Quest> loaded = new LinkedHashMap<>();
        for (Map.Entry<ResourceLocation, JsonElement> e : files.entrySet()) {
            try {
                loaded.put(e.getKey(), Quest.parse(e.getKey(), GsonHelper.convertToJsonObject(e.getValue(), "quest")));
            } catch (Exception ex) {
                LOGGER.error("Echoes: quest {} skipped: {}", e.getKey(), ex.getMessage());
            }
        }
        quests = loaded;
        LOGGER.info("Echoes: loaded {} quests", loaded.size());
    }

    public static Quest get(ResourceLocation id) {
        return quests.get(id);
    }

    public static Collection<Quest> all() {
        return quests.values();
    }
}
