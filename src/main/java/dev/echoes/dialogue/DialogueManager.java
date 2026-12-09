package dev.echoes.dialogue;

import dev.echoes.quest.Quest;
import dev.echoes.quest.QuestManager;
import dev.echoes.quest.QuestRegistry;
import dev.echoes.quest.QuestState;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.AddReloadListenerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/** Серверная часть диалогов: какая реплика сейчас у игрока, какие ответы ему показаны, что они запускают. */
public final class DialogueManager {
    private DialogueManager() {}

    private record Session(ResourceLocation dialogue, int entityId, List<Dialogue.Choice> visible) {}

    private static final Map<UUID, Session> SESSIONS = new HashMap<>();

    public static void init() {
        NeoForge.EVENT_BUS.addListener((AddReloadListenerEvent e) -> e.addListener(new DialogueRegistry()));
        NeoForge.EVENT_BUS.addListener((PlayerEvent.PlayerLoggedOutEvent e) -> SESSIONS.remove(e.getEntity().getUUID()));
    }

    /** Игрок нажал ПКМ по NPC. */
    public static void open(ServerPlayer sp, Entity npc, ResourceLocation dialogueId) {
        Dialogue d = DialogueRegistry.get(dialogueId);
        if (d == null) {
            sp.sendSystemMessage(Component.literal("Диалог не найден: " + dialogueId));
            return;
        }
        QuestState st = QuestManager.state(sp.getServer());
        String start = d.pickStart(st, sp);
        if (start == null) return;
        show(sp, npc, dialogueId, d, start);
    }

    private static void show(ServerPlayer sp, Entity npc, ResourceLocation dialogueId, Dialogue d, String nodeId) {
        Dialogue.Node node = d.nodes().get(nodeId);
        QuestState st = QuestManager.state(sp.getServer());
        List<Dialogue.Choice> visible = new ArrayList<>();
        for (Dialogue.Choice c : node.choices()) {
            if (c.cond().test(st, sp)) visible.add(c);
        }
        SESSIONS.put(sp.getUUID(), new Session(dialogueId, npc.getId(), visible));
        List<String> texts = new ArrayList<>();
        for (Dialogue.Choice c : visible) texts.add(c.text());
        PacketDistributor.sendToPlayer(sp, new DialogueNet.OpenPacket(npc.getId(), d.speaker(), node.text(), texts));
    }

    /** Игрок выбрал ответ. */
    public static void choose(ServerPlayer sp, int index) {
        Session s = SESSIONS.remove(sp.getUUID());
        if (s == null) return;
        Entity npc = sp.level().getEntity(s.entityId());
        if (npc == null || !npc.isAlive() || npc.distanceToSqr(sp) > 100.0 || index < 0 || index >= s.visible().size()) {
            PacketDistributor.sendToPlayer(sp, new DialogueNet.ClosePacket());
            return;
        }
        Dialogue.Choice choice = s.visible().get(index);
        MinecraftServer server = sp.getServer();
        // предметы забираем первыми: если их уже нет (выбросил, пока читал), остальные действия не выполняем
        for (Dialogue.Action a : choice.actions()) {
            if (a.kind() == Dialogue.Kind.TAKE_ITEM && !Dialogue.takeItem(sp, a.item(), a.count())) {
                sp.sendSystemMessage(Component.literal("Не хватает предметов").withStyle(net.minecraft.ChatFormatting.RED));
                PacketDistributor.sendToPlayer(sp, new DialogueNet.ClosePacket());
                return;
            }
        }
        for (Dialogue.Action a : choice.actions()) {
            switch (a.kind()) {
                case TAKE_ITEM -> { }
                case LOAD_CRUSH -> {
                    if (npc instanceof dev.echoes.HangingLoad load) load.crush(sp);
                }
                case START_QUEST -> {
                    Quest q = QuestRegistry.get(a.quest());
                    if (q != null) QuestManager.start(server, q, false);
                }
                case COMPLETE_QUEST -> {
                    Quest q = QuestRegistry.get(a.quest());
                    if (q != null) QuestManager.forceComplete(server, q);
                }
                case FLAG -> QuestManager.flag(server, a.quest(), a.key());
            }
        }
        Dialogue d = DialogueRegistry.get(s.dialogue());
        if (choice.end() || choice.next() == null || d == null || !d.nodes().containsKey(choice.next())) {
            PacketDistributor.sendToPlayer(sp, new DialogueNet.ClosePacket());
            return;
        }
        show(sp, npc, s.dialogue(), d, choice.next());
    }
}
