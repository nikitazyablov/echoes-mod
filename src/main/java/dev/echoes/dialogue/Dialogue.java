package dev.echoes.dialogue;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.echoes.quest.Quest;
import dev.echoes.quest.QuestManager;
import dev.echoes.quest.QuestRegistry;
import dev.echoes.quest.QuestState;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/** Диалог с NPC: дерево реплик из data/echoes/dialogues/*.json. */
public record Dialogue(String speaker, List<StartEntry> start, Map<String, Node> nodes) {

    /** Условие показа. Все заданные поля должны выполняться одновременно. */
    public record Condition(ResourceLocation questDone, ResourceLocation questActive,
                            ResourceLocation questAvailable, ResourceLocation questNotStarted) {
        public static final Condition ALWAYS = new Condition(null, null, null, null);

        public boolean test(QuestState st) {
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
            return new Condition(rl(o, "quest_done"), rl(o, "quest_active"),
                    rl(o, "quest_available"), rl(o, "quest_not_started"));
        }

        private static ResourceLocation rl(JsonObject o, String key) {
            return o.has(key) ? ResourceLocation.parse(GsonHelper.getAsString(o, key)) : null;
        }
    }

    public enum Kind { START_QUEST, COMPLETE_QUEST, FLAG }

    public record Action(Kind kind, ResourceLocation quest, String key) {
        static Action parse(JsonObject o) {
            String name = GsonHelper.getAsString(o, "type");
            Kind kind;
            try {
                kind = Kind.valueOf(name.toUpperCase(Locale.ROOT));
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("unknown action type '" + name + "'");
            }
            ResourceLocation quest = ResourceLocation.parse(GsonHelper.getAsString(o, "quest"));
            String key = kind == Kind.FLAG ? GsonHelper.getAsString(o, "key") : "";
            return new Action(kind, quest, key);
        }
    }

    public record Choice(String text, String next, boolean end, Condition cond, List<Action> actions) {}

    public record Node(String text, List<Choice> choices) {}

    public record StartEntry(Condition cond, String node) {}

    /** Первая реплика, условие которой выполнено. */
    public String pickStart(QuestState st) {
        for (StartEntry e : start) {
            if (e.cond().test(st)) return e.node();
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
