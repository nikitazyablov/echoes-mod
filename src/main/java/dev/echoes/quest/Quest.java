package dev.echoes.quest;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;

import java.util.ArrayList;
import java.util.List;

/** Описание квеста, загружается из data/echoes/quests/*.json. */
public record Quest(ResourceLocation id, String title, String description, boolean main, boolean auto,
                    List<ResourceLocation> requires, List<Objective> objectives,
                    List<RewardItem> items, int xp) {

    public record RewardItem(ResourceLocation id, int count) {}

    public static Quest parse(ResourceLocation id, JsonObject o) {
        String title = GsonHelper.getAsString(o, "title");
        String description = GsonHelper.getAsString(o, "description", "");
        boolean main = "main".equalsIgnoreCase(GsonHelper.getAsString(o, "type", "side"));
        boolean auto = GsonHelper.getAsBoolean(o, "auto", false);

        List<ResourceLocation> requires = new ArrayList<>();
        if (o.has("requires")) {
            for (JsonElement el : GsonHelper.getAsJsonArray(o, "requires")) {
                requires.add(ResourceLocation.parse(GsonHelper.convertToString(el, "requires entry")));
            }
        }

        List<Objective> objectives = new ArrayList<>();
        int index = 0;
        for (JsonElement el : GsonHelper.getAsJsonArray(o, "objectives")) {
            objectives.add(Objective.parse(GsonHelper.convertToJsonObject(el, "objective"), index++));
        }
        if (objectives.isEmpty()) throw new IllegalArgumentException("quest has no objectives");

        JsonObject rewards = o.has("rewards") ? GsonHelper.getAsJsonObject(o, "rewards") : new JsonObject();
        int xp = GsonHelper.getAsInt(rewards, "xp", 0);
        List<RewardItem> items = new ArrayList<>();
        if (rewards.has("items")) {
            for (JsonElement el : GsonHelper.getAsJsonArray(rewards, "items")) {
                JsonObject io = GsonHelper.convertToJsonObject(el, "reward item");
                items.add(new RewardItem(ResourceLocation.parse(GsonHelper.getAsString(io, "id")),
                        Math.max(1, GsonHelper.getAsInt(io, "count", 1))));
            }
        }
        return new Quest(id, title, description, main, auto, requires, objectives, items, xp);
    }
}
