package dev.echoes;

import dev.echoes.NpcRoutine.Beat;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static dev.echoes.NpcEntity.*;

/**
 * Каталог сценок. Для каждого NPC и отрезка дня (0 утро, 1 день, 2 после обеда, 3 вечер, 4 ночь) выбирается одна из них.
 * Названия точек: smithy, tavern, shop, bakery, builder, plaza, tower_w, tower_e, archive, chapel, home...
 */
public final class Routines {
    private Routines() {}

    private static final String[] VILLAGERS = {"villager"};
    private static final String[] SMITH = {"smith"};

    private static List<Beat> list(Beat... beats) {
        List<Beat> l = new ArrayList<>();
        for (Beat b : beats) l.add(b);
        return l;
    }

    private static <T> T pick(Random r, T... options) {
        return options[r.nextInt(options.length)];
    }

    public static List<Beat> plan(String variant, int slot, Random r) {
        // ночь: все дома спят, кроме часового
        if (slot == 4) {
            if (variant.equals("sentinel")) return list(Beat.go(pick(r, "tower_w", "tower_e")), Beat.act(A_WATCH, 6000));
            return list(Beat.go("home"), Beat.act(A_SLEEP, 6000));
        }
        // вечер: таверна
        if (slot == 3 && !variant.equals("sentinel")) {
            int drink = 1800 + r.nextInt(1500);
            return switch (variant) {
                case "elder" -> r.nextInt(3) == 0
                        ? list(Beat.go("tavern"), Beat.act(A_DRINK, 900), Beat.go("home"), Beat.act(A_IDLE, 3000))
                        : list(Beat.go("home"), Beat.act(A_IDLE, 4000));
                default -> list(Beat.go("tavern"), Beat.act(A_DRINK, drink), Beat.go("plaza"), Beat.act(A_IDLE, 900));
            };
        }
        return switch (variant) {
            case "smith" -> smith(slot, r);
            case "builder" -> builder(slot, r);
            case "sentinel" -> sentinel(slot, r);
            case "elder" -> elder(slot, r);
            default -> villager(slot, r);
        };
    }

    private static List<Beat> smith(int slot, Random r) {
        return switch (r.nextInt(3)) {
            case 0 -> list(Beat.go("smithy"), Beat.act(A_FORGE, 2400));
            case 1 -> list(Beat.go("smithy"), Beat.act(A_WORK, 500), Beat.act(A_FORGE, 1600),
                    Beat.act(A_IDLE, 400), Beat.act(A_FORGE, 800));
            default -> slot == 2
                    ? list(Beat.go("builder"), Beat.meet(new String[]{"builder"}, false,
                            "Гвозди закончились? Сегодня докую.", "Буду ждать. Без них крыша не встанет."),
                            Beat.go("smithy"), Beat.act(A_FORGE, 1800))
                    : list(Beat.go("plaza"), Beat.act(A_IDLE, 700), Beat.go("smithy"), Beat.act(A_FORGE, 1800));
        };
    }

    private static List<Beat> builder(int slot, Random r) {
        return switch (r.nextInt(3)) {
            case 0 -> list(Beat.go("builder"), Beat.act(A_MEASURE, 900), Beat.act(A_HAMMER, 1500));
            case 1 -> list(Beat.go("builder"), Beat.act(A_HAMMER, 2400));
            default -> list(Beat.go("plaza"), Beat.meet(new String[]{"elder", "villager"}, false,
                            "Как продвигается отстройка?", "Идёт помаленьку. Ещё пара участков, и ряд закроем."),
                    Beat.go("builder"), Beat.act(A_MEASURE, 700), Beat.act(A_HAMMER, 1500));
        };
    }

    private static List<Beat> sentinel(int slot, Random r) {
        return switch (r.nextInt(3)) {
            case 0 -> list(Beat.go("tower_w"), Beat.act(A_WATCH, 2200), Beat.go("tower_e"), Beat.act(A_WATCH, 2200));
            case 1 -> list(Beat.go("tower_e"), Beat.act(A_WATCH, 2600), Beat.go("plaza"), Beat.act(A_WATCH, 900));
            default -> list(Beat.go("plaza"), Beat.meet(VILLAGERS, false,
                            "Всё тихо?", "Тихо. Только сны плохие, часовой."),
                    Beat.go("tower_w"), Beat.act(A_WATCH, 2400));
        };
    }

    private static List<Beat> elder(int slot, Random r) {
        return switch (r.nextInt(3)) {
            case 0 -> list(Beat.go("plaza"), Beat.act(A_IDLE, 2200), Beat.go("home"), Beat.act(A_IDLE, 1200));
            case 1 -> list(Beat.go("plaza"), Beat.meet(new String[]{"sentinel", "builder"}, false,
                    "Что видят твои глаза с башни?", "Пока ничего, Старец. Но небо стало другим."), Beat.go("home"), Beat.act(A_IDLE, 1500));
            default -> list(Beat.go("archive"), Beat.act(A_MEASURE, 1600), Beat.go("home"), Beat.act(A_IDLE, 1000));
        };
    }

    private static List<Beat> villager(int slot, Random r) {
        return switch (r.nextInt(5)) {
            case 0 -> list(Beat.go("bakery"), Beat.act(A_IDLE, 500), Beat.go("shop"), Beat.act(A_WORK, 900));
            case 1 -> list(Beat.go("plaza"), Beat.meet(VILLAGERS, false,
                            "Слышал, что вчера говорили у кузницы?", "Слышал. Страшные времена, а мы всё живём."),
                    Beat.act(A_IDLE, 600));
            case 2 -> list(Beat.go("smithy"), Beat.meet(SMITH, true,
                            "Принёс тебе железо, мастер.", "Давно пора. Сейчас выкую что-нибудь путное."),
                    Beat.go("plaza"), Beat.act(A_IDLE, 500));
            case 3 -> list(Beat.go("builder"), Beat.meet(new String[]{"builder"}, false,
                            "Бревна к вечеру подвезут.", "Спасибо. Без них стою."),
                    Beat.go("home"), Beat.act(A_WORK, 900));
            default -> list(Beat.go("home"), Beat.act(A_WORK, 1500), Beat.go("plaza"), Beat.act(A_IDLE, 700));
        };
    }
}
