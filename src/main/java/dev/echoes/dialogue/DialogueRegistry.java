package dev.echoes.dialogue;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.mojang.logging.LogUtils;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.GsonHelper;
import net.minecraft.util.profiling.ProfilerFiller;
import org.slf4j.Logger;

import java.util.LinkedHashMap;
import java.util.Map;

/** Загружает диалоги из data/<namespace>/dialogues/*.json при старте мира и при /reload. */
public final class DialogueRegistry extends SimpleJsonResourceReloadListener {
    private static final Logger LOGGER = LogUtils.getLogger();
    private static volatile Map<ResourceLocation, Dialogue> dialogues = Map.of();

    public DialogueRegistry() {
        super(new Gson(), "dialogues");
    }

    @Override
    protected void apply(Map<ResourceLocation, JsonElement> files, ResourceManager manager, ProfilerFiller profiler) {
        Map<ResourceLocation, Dialogue> loaded = new LinkedHashMap<>();
        for (Map.Entry<ResourceLocation, JsonElement> e : files.entrySet()) {
            try {
                loaded.put(e.getKey(), Dialogue.parse(GsonHelper.convertToJsonObject(e.getValue(), "dialogue")));
            } catch (Exception ex) {
                LOGGER.error("Echoes: dialogue {} skipped: {}", e.getKey(), ex.getMessage());
            }
        }
        dialogues = loaded;
        LOGGER.info("Echoes: loaded {} dialogues", loaded.size());
    }

    public static Dialogue get(ResourceLocation id) {
        return dialogues.get(id);
    }
}
