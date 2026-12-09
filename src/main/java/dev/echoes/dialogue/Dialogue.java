package dev.echoes.dialogue;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.echoes.quest.Quest;
import dev.echoes.quest.QuestManager;
import dev.echoes.quest.QuestRegistry;
import dev.echoes.quest.QuestState;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/** Диалог с NPC: дерево реплик из data/echoes/dialogues/*.json. */
public record Dialogue(String speaker, List<StartEntry> start, Map<String, Node> nodes) {

    /** Условие показа. Все заданные поля должны выполняться одновременно. */
    public record Condition(ResourceLocation questDone, ResourceLocation questActive,
                            ResourceLocation questAvailable, ResourceLocation questNotStarted,
                            ResourceLocation hasItem, int hasCount) {
        public static final Condition ALWAYS = new Condition(null, null, null, null, null, 0);

        public boolean test(QuestState st, ServerPlayer player) {
            if (hasItem != null && countItem(player, hasItem) < hasCount) return false;
            if (questDone != null && !QuestManager.isDone(st, questDone)) return false;
            if (questActive != null) {
                QuestState.Progress p = st.quests.get(questActive);
                if (p == null || p.status != QuestState.Status.ACTIVE) return false;
            }
            if (questNotStarted != null && st.quests.containsKey(questNotStarted)) return false;
            if (questAvailable != null) {
                Quest q = QuestRegistry.get(questAvailable);
                if (q == null || st.quests.containsKey(questAvailable) || !QuestManager.requirementsMet(st, q)) {
                    return false;
                }
            }
            return true;
        }

        static Condition parse(JsonObject o) {
            ResourceLocation item = null;
            int count = 0;
            if (o.has("has_item")) {
                JsonObject h = GsonHelper.getAsJsonObject(o, "has_item");
                item = ResourceLocation.parse(GsonHelper.getAsString(h, "id"));
                count = Math.max(1, GsonHelper.getAsInt(h, "count", 1));
            }
            return new Condition(rl(o, "quest_done"), rl(o, "quest_active"),
                    rl(o, "quest_available"), rl(o, "quest_not_started"), item, count);
        }

        private static ResourceLocation rl(JsonObject o, String key) {
            return o.has(key) ? ResourceLocation.parse(GsonHelper.getAsString(o, key)) : null;
        }
    }

    public enum Kind { START_QUEST, COMPLETE_QUEST, FLAG, TAKE_ITEM, LOAD_CRUSH }

    public record Action(Kind kind, ResourceLocation quest, String key, ResourceLocation item, int count) {
        static Action parse(JsonObject o) {
            String name = GsonHelper.getAsString(o, "type");
            Kind kind;
            try {
                kind = Kind.valueOf(name.toUpperCase(Locale.ROOT));
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("unknown action type '" + name + "'");
            }
            if (kind == Kind.LOAD_CRUSH) return new Action(kind, null, "", null, 0);
            if (kind == Kind.TAKE_ITEM) {
                return new Action(kind, null, "", ResourceLocation.parse(GsonHelper.getAsString(o, "item")),
                        Math.max(1, GsonHelper.getAsInt(o, "count", 1)));
            }
            ResourceLocation quest = ResourceLocation.parse(GsonHelper.getAsString(o, "quest"));
            String key = kind == Kind.FLAG ? GsonHelper.getAsString(o, "key") : "";
            return new Action(kind, quest, key, null, 0);
        }
    }

    /** Сколько предметов с таким id лежит у игрока (инвентарь и вторая рука). */
    public static int countItem(ServerPlayer player, ResourceLocation id) {
        Item item = BuiltInRegistries.ITEM.get(id);
        int total = 0;
        for (ItemStack s : player.getInventory().items) if (s.is(item)) total += s.getCount();
        for (ItemStack s : player.getInventory().offhand) if (s.is(item)) total += s.getCount();
        return total;
    }

    /** Забирает предметы у игрока. Возвращает false, если их не хватило (тогда ничего не забирается). */
    public static boolean takeItem(ServerPlayer player, ResourceLocation id, int count) {
        if (countItem(player, id) < count) return false;
        Item item = BuiltInRegistries.ITEM.get(id);
        int left = count;
        for (ItemStack s : player.getInventory().items) {
            if (left <= 0) break;
            if (s.is(item)) {
                int n = Math.min(left, s.getCount());
                s.shrink(n);
                left -= n;
            }
        }
        for (ItemStack s : player.getInventory().offhand) {
            if (left <= 0) break;
            if (s.is(item)) {
                int n = Math.min(left, s.getCount());
                s.shrink(n);
                left -= n;
            }
        }
        return true;
    }

    public record Choice(String text, String next, boolean end, Condition cond, List<Action> actions) {}

    public record Node(String text, List<Choice> choices) {}

    public record StartEntry(Condition cond, String node) {}

    /** Первая реплика, условие которой выполнено. */
    public String pickStart(QuestState st, ServerPlayer player) {
        for (StartEntry e : start) {
            if (e.cond().test(st, player)) return e.node();
        }
        return null;
    }

    public static Dialogue parse(JsonObject o) {
        String speaker = GsonHelper.getAsString(o, "speaker", "???");

        Map<String, Node> nodes = new LinkedHashMap<>();
        JsonObject nodesJson = GsonHelper.getAsJsonObject(o, "nodes");
        for (Map.Entry<String, JsonElement> e : nodesJson.entrySet()) {
            JsonObject n = GsonHelper.convertToJsonObject(e.getValue(), "node");
            List<Choice> choices = new ArrayList<>();
            if (n.has("choices")) {
                for (JsonElement ce : GsonHelper.getAsJsonArray(n, "choices")) {
                    JsonObject c = GsonHelper.convertToJsonObject(ce, "choice");
                    List<Action> actions = new ArrayList<>();
                    if (c.has("actions")) {
                        for (JsonElement ae : GsonHelper.getAsJsonArray(c, "actions")) {
                            actions.add(Action.parse(GsonHelper.convertToJsonObject(ae, "action")));
                        }
                    }
                    Condition cond = c.has("if") ? Condition.parse(GsonHelper.getAsJsonObject(c, "if")) : Condition.ALWAYS;
                    String next = c.has("next") ? GsonHelper.getAsString(c, "next") : null;
                    boolean end = GsonHelper.getAsBoolean(c, "end", false);
                    choices.add(new Choice(GsonHelper.getAsString(c, "text"), next, end, cond, actions));
                }
            }
            nodes.put(e.getKey(), new Node(GsonHelper.getAsString(n, "text"), choices));
        }

        List<StartEntry> start = new ArrayList<>();
        JsonElement startJson = o.get("start");
        if (startJson == null) throw new IllegalArgumentException("'start' is missing");
        if (startJson.isJsonPrimitive()) {
            start.add(new StartEntry(Condition.ALWAYS, startJson.getAsString()));
        } else {
            for (JsonElement se : GsonHelper.getAsJsonArray(o, "start")) {
                JsonObject s = GsonHelper.convertToJsonObject(se, "start entry");
                Condition cond = s.has("if") ? Condition.parse(GsonHelper.getAsJsonObject(s, "if")) : Condition.ALWAYS;
                start.add(new StartEntry(cond, GsonHelper.getAsString(s, "node")));
            }
        }

        // проверка ссылок, чтобы опечатка не ломала диалог молча
        for (StartEntry s : start) {
            if (!nodes.containsKey(s.node())) throw new IllegalArgumentException("start node '" + s.node() + "' not found");
        }
        for (Map.Entry<String, Node> e : nodes.entrySet()) {
            for (Choice c : e.getValue().choices()) {
                if (c.next() != null && !nodes.containsKey(c.next())) {
                    throw new IllegalArgumentException("node '" + e.getKey() + "' links to missing node '" + c.next() + "'");
                }
            }
        }
        return new Dialogue(speaker, start, nodes);
    }
}
