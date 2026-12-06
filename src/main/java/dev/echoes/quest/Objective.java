package dev.echoes.quest;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;

import java.util.Locale;

/**
 * Одна цель квеста. Типы:
 * KILL - убить count существ типа target (засчитывается убийство любым игроком);
 * INTERACT - ПКМ по существу типа target (например "найти свинью");
 * REACH - любой игрок подошёл к точке pos на расстояние radius;
 * FLAG - выполняется вручную: диалогом NPC, командой или кодом (QuestManager.flag).
 */
public record Objective(Type type, String key, ResourceLocation target, int count,
                        BlockPos pos, double radius, String dimension, String text) {

    public enum Type { KILL, INTERACT, REACH, FLAG }

    public static Objective parse(JsonObject o, int index) {
        String typeName = GsonHelper.getAsString(o, "type");
        Type type;
        try {
            type = Type.valueOf(typeName.toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("unknown objective type '" + typeName + "'");
        }
        ResourceLocation target = o.has("entity") ? ResourceLocation.parse(GsonHelper.getAsString(o, "entity")) : null;
        BlockPos pos = null;
        if (o.has("pos")) {
            JsonArray a = GsonHelper.getAsJsonArray(o, "pos");
            if (a.size() != 3) throw new IllegalArgumentException("'pos' must be [x, y, z]");
            pos = new BlockPos(a.get(0).getAsInt(), a.get(1).getAsInt(), a.get(2).getAsInt());
        }
        if ((type == Type.KILL || type == Type.INTERACT) && target == null) {
            throw new IllegalArgumentException(type + " objective needs 'entity'");
        }
        if (type == Type.REACH && pos == null) {
            throw new IllegalArgumentException("REACH objective needs 'pos'");
        }
        int count = type == Type.KILL ? Math.max(1, GsonHelper.getAsInt(o, "count", 1)) : 1;
        double radius = GsonHelper.getAsDouble(o, "radius", 8.0);
        String dimension = GsonHelper.getAsString(o, "dimension", "minecraft:overworld");
        String key = GsonHelper.getAsString(o, "key", "obj" + index);
        String text = GsonHelper.getAsString(o, "text", "");
        return new Objective(type, key, target, count, pos, radius, dimension, text);
    }

    /** Текст цели для игрока. Если в JSON не задан "text", показываем что-то техническое. */
    public String label() {
        if (!text.isEmpty()) return text;
        return switch (type) {
            case KILL -> "Убить: " + target;
            case INTERACT -> "Найти: " + target;
            case REACH -> "Дойти до точки " + pos.getX() + " " + pos.getY() + " " + pos.getZ();
            case FLAG -> key;
        };
    }
}
