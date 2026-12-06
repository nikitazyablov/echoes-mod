package dev.echoes.quest;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.commands.arguments.ResourceLocationArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

/**
 * /echoquest list
 * /echoquest start <id>      запустить для всего мира (игнорирует требования)
 * /echoquest complete <id>   засчитать и выдать награды
 * /echoquest flag <id> <key> отметить цель типа FLAG
 * /echoquest reset <id>      сбросить один квест
 * /echoquest reset_all       сбросить все
 */
public final class QuestCommands {
    private QuestCommands() {}

    private static final SuggestionProvider<CommandSourceStack> QUEST_IDS = (ctx, builder) ->
            SharedSuggestionProvider.suggestResource(QuestRegistry.all().stream().map(Quest::id), builder);

    public static void register(CommandDispatcher<CommandSourceStack> d) {
        d.register(Commands.literal("echoquest")
                .requires(s -> s.hasPermission(2))
                .then(Commands.literal("list").executes(ctx -> list(ctx.getSource())))
                .then(Commands.literal("start")
                        .then(Commands.argument("quest", ResourceLocationArgument.id()).suggests(QUEST_IDS)
                                .executes(ctx -> start(ctx.getSource(), ResourceLocationArgument.getId(ctx, "quest")))))
                .then(Commands.literal("complete")
                        .then(Commands.argument("quest", ResourceLocationArgument.id()).suggests(QUEST_IDS)
                                .executes(ctx -> complete(ctx.getSource(), ResourceLocationArgument.getId(ctx, "quest")))))
                .then(Commands.literal("flag")
                        .then(Commands.argument("quest", ResourceLocationArgument.id()).suggests(QUEST_IDS)
                                .then(Commands.argument("key", StringArgumentType.word())
                                        .executes(ctx -> {
                                            QuestManager.flag(ctx.getSource().getServer(),
                                                    ResourceLocationArgument.getId(ctx, "quest"),
                                                    StringArgumentType.getString(ctx, "key"));
                                            return 1;
                                        }))))
                .then(Commands.literal("reset")
                        .then(Commands.argument("quest", ResourceLocationArgument.id()).suggests(QUEST_IDS)
                                .executes(ctx -> reset(ctx.getSource(), ResourceLocationArgument.getId(ctx, "quest")))))
                .then(Commands.literal("reset_all").executes(ctx -> {
                    QuestManager.resetAll(ctx.getSource().getServer());
                    ctx.getSource().sendSuccess(() -> Component.literal("Все квесты сброшены"), true);
                    return 1;
                })));
    }

    private static int list(CommandSourceStack src) {
        QuestState st = QuestManager.state(src.getServer());
        if (QuestRegistry.all().isEmpty()) {
            src.sendSuccess(() -> Component.literal("Квестов нет (data/<namespace>/quests/*.json)"), false);
            return 0;
        }
        for (Quest q : QuestRegistry.all()) {
            QuestState.Progress p = st.quests.get(q.id());
            String status;
            if (p == null) {
                status = QuestManager.requirementsMet(st, q) ? "доступен" : "закрыт";
            } else if (p.status == QuestState.Status.DONE) {
                status = "выполнен";
            } else {
                p.fit(q.objectives().size());
                int done = 0;
                for (int i = 0; i < q.objectives().size(); i++) {
                    if (p.counts[i] >= q.objectives().get(i).count()) done++;
                }
                status = "идёт " + done + "/" + q.objectives().size();
            }
            String line = q.id() + " [" + (q.main() ? "сюжет" : "побочка") + "] " + q.title() + ": " + status;
            src.sendSuccess(() -> Component.literal(line), false);
        }
        return QuestRegistry.all().size();
    }

    private static int start(CommandSourceStack src, ResourceLocation id) {
        Quest q = QuestRegistry.get(id);
        if (q == null) {
            src.sendFailure(Component.literal("Нет такого квеста: " + id));
            return 0;
        }
        if (!QuestManager.start(src.getServer(), q, true)) {
            src.sendFailure(Component.literal("Квест уже запущен или выполнен: " + id));
            return 0;
        }
        return 1;
    }

    private static int complete(CommandSourceStack src, ResourceLocation id) {
        Quest q = QuestRegistry.get(id);
        if (q == null) {
            src.sendFailure(Component.literal("Нет такого квеста: " + id));
            return 0;
        }
        if (!QuestManager.forceComplete(src.getServer(), q)) {
            src.sendFailure(Component.literal("Квест уже выполнен: " + id));
            return 0;
        }
        return 1;
    }

    private static int reset(CommandSourceStack src, ResourceLocation id) {
        if (!QuestManager.reset(src.getServer(), id)) {
            src.sendFailure(Component.literal("Этот квест не начат: " + id));
            return 0;
        }
        src.sendSuccess(() -> Component.literal("Квест сброшен: " + id), true);
        return 1;
    }
}
