package dev.echoes.quest;

import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.saveddata.SavedData;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.AddReloadListenerEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.BiPredicate;

/**
 * Логика квестов. Прогресс общий: любая засчитанная цель засчитывается всему миру,
 * а награду за выполненный квест получает каждый известный миру игрок (офлайн - при входе).
 */
public final class QuestManager {
    private QuestManager() {}

    public static void init() {
        NeoForge.EVENT_BUS.addListener((AddReloadListenerEvent e) -> e.addListener(new QuestRegistry()));
        NeoForge.EVENT_BUS.addListener((RegisterCommandsEvent e) -> QuestCommands.register(e.getDispatcher()));
        NeoForge.EVENT_BUS.addListener(QuestManager::onKill);
        NeoForge.EVENT_BUS.addListener(QuestManager::onInteract);
        NeoForge.EVENT_BUS.addListener(QuestManager::onTick);
        NeoForge.EVENT_BUS.addListener(QuestManager::onLogin);
    }

    public static QuestState state(MinecraftServer server) {
        return server.overworld().getDataStorage().computeIfAbsent(
                new SavedData.Factory<>(QuestState::new, QuestState::load, null), "echoes_quests");
    }

    // ---------- статус ----------

    public static boolean isDone(QuestState st, ResourceLocation id) {
        QuestState.Progress p = st.quests.get(id);
        return p != null && p.status == QuestState.Status.DONE;
    }

    public static boolean requirementsMet(QuestState st, Quest q) {
        for (ResourceLocation req : q.requires()) {
            if (!isDone(st, req)) return false;
        }
        return true;
    }

    private static boolean allDone(Quest q, QuestState.Progress p) {
        p.fit(q.objectives().size());
        for (int i = 0; i < q.objectives().size(); i++) {
            if (p.counts[i] < q.objectives().get(i).count()) return false;
        }
        return true;
    }

    // ---------- управление ----------

    /** Запускает квест для всего мира. force=true игнорирует требования. */
    public static boolean start(MinecraftServer server, Quest quest, boolean force) {
        QuestState st = state(server);
        if (st.quests.containsKey(quest.id())) return false;
        if (!force && !requirementsMet(st, quest)) return false;
        QuestState.Progress p = new QuestState.Progress();
        p.counts = new int[quest.objectives().size()];
        st.quests.put(quest.id(), p);
        st.setDirty();

        Component msg = Component.literal("Новое задание: ").withStyle(ChatFormatting.GOLD)
                .append(Component.literal(quest.title()).withStyle(ChatFormatting.YELLOW));
        broadcast(server, msg, SoundEvents.UI_TOAST_IN);
        if (!quest.description().isEmpty()) {
            broadcast(server, Component.literal(quest.description()).withStyle(ChatFormatting.GRAY), null);
        }
        for (Objective o : quest.objectives()) {
            broadcast(server, Component.literal(" - " + o.label()).withStyle(ChatFormatting.WHITE), null);
        }
        sync(server, null);
        return true;
    }

    /** Отправляет клиентам актуальный прогресс (для журнала и трекера). only=null: всем игрокам. */
    public static void sync(MinecraftServer server, ServerPlayer only) {
        QuestState st = state(server);
        List<QuestNet.QuestView> views = new ArrayList<>();
        for (var e : st.quests.entrySet()) {
            Quest q = QuestRegistry.get(e.getKey());
            if (q == null) continue;
            QuestState.Progress p = e.getValue();
            p.fit(q.objectives().size());
            List<QuestNet.ObjView> objs = new ArrayList<>();
            for (int i = 0; i < q.objectives().size(); i++) {
                Objective o = q.objectives().get(i);
                objs.add(new QuestNet.ObjView(o.label(), Math.min(p.counts[i], o.count()), o.count()));
            }
            views.add(new QuestNet.QuestView(q.id().toString(), q.title(), q.description(), q.main(),
                    p.status == QuestState.Status.DONE, objs));
        }
        QuestNet.SyncPacket packet = new QuestNet.SyncPacket(views);
        if (only != null) {
            PacketDistributor.sendToPlayer(only, packet);
        } else {
            PacketDistributor.sendToAllPlayers(packet);
        }
    }

    /** Принудительно засчитывает квест (команда или NPC). */
    public static boolean forceComplete(MinecraftServer server, Quest quest) {
        QuestState st = state(server);
        QuestState.Progress p = st.quests.get(quest.id());
        if (p != null && p.status == QuestState.Status.DONE) return false;
        if (p == null) {
            p = new QuestState.Progress();
            st.quests.put(quest.id(), p);
        }
        p.fit(quest.objectives().size());
        for (int i = 0; i < p.counts.length; i++) p.counts[i] = quest.objectives().get(i).count();
        complete(server, quest);
        return true;
    }

    public static boolean reset(MinecraftServer server, ResourceLocation id) {
        QuestState st = state(server);
        boolean removed = st.quests.remove(id) != null;
        for (List<ResourceLocation> list : st.pending.values()) list.remove(id);
        if (removed) {
            st.setDirty();
            sync(server, null);
        }
        return removed;
    }

    public static void resetAll(MinecraftServer server) {
        QuestState st = state(server);
        st.quests.clear();
        st.pending.clear();
        st.setDirty();
        sync(server, null);
    }

    /** Для диалогов NPC и кода боссов: отмечает цель-флаг выполненной. */
    public static void flag(MinecraftServer server, ResourceLocation questId, String key) {
        advance(server, (q, o) -> q.id().equals(questId) && o.type() == Objective.Type.FLAG && o.key().equals(key));
    }

    // ---------- ядро ----------

    private static void advance(MinecraftServer server, BiPredicate<Quest, Objective> match) {
        QuestState st = state(server);
        List<Quest> finished = new ArrayList<>();
        boolean anyChanged = false;
        for (var e : st.quests.entrySet()) {
            QuestState.Progress p = e.getValue();
            if (p.status != QuestState.Status.ACTIVE) continue;
            Quest q = QuestRegistry.get(e.getKey());
            if (q == null) continue;
            p.fit(q.objectives().size());
            boolean changed = false;
            for (int i = 0; i < q.objectives().size(); i++) {
                Objective o = q.objectives().get(i);
                if (p.counts[i] >= o.count() || !match.test(q, o)) continue;
                p.counts[i]++;
                changed = true;
                progressMessage(server, o, p.counts[i]);
            }
            if (changed) {
                anyChanged = true;
                st.setDirty();
                if (allDone(q, p)) finished.add(q);
            }
        }
        for (Quest q : finished) complete(server, q);
        if (anyChanged) sync(server, null);
    }

    private static void complete(MinecraftServer server, Quest quest) {
        QuestState st = state(server);
        QuestState.Progress p = st.quests.get(quest.id());
        if (p == null) return;
        p.status = QuestState.Status.DONE;
        st.setDirty();

        broadcast(server, Component.literal("Задание выполнено: ").withStyle(ChatFormatting.GREEN)
                .append(Component.literal(quest.title()).withStyle(ChatFormatting.YELLOW)),
                SoundEvents.UI_TOAST_CHALLENGE_COMPLETE);

        for (java.util.UUID uuid : new ArrayList<>(st.players)) {
            ServerPlayer sp = server.getPlayerList().getPlayer(uuid);
            if (sp != null) {
                giveRewards(sp, quest);
            } else {
                st.pending.computeIfAbsent(uuid, k -> new ArrayList<>()).add(quest.id());
            }
        }

        // квесты, у которых теперь выполнены все требования и стоит "auto": true
        for (Quest next : new ArrayList<>(QuestRegistry.all())) {
            if (next.auto()) start(server, next, false);
        }
        sync(server, null);
    }

    private static void giveRewards(ServerPlayer sp, Quest quest) {
        boolean any = false;
        for (Quest.RewardItem r : quest.items()) {
            Optional<Item> item = BuiltInRegistries.ITEM.getOptional(r.id());
            if (item.isEmpty()) continue;
            ItemStack stack = new ItemStack(item.get(), r.count());
            if (!sp.getInventory().add(stack)) sp.drop(stack, false);
            any = true;
        }
        if (quest.xp() > 0) {
            sp.giveExperiencePoints(quest.xp());
            any = true;
        }
        if (any) {
            sp.sendSystemMessage(Component.literal("Награда за «" + quest.title() + "» получена").withStyle(ChatFormatting.AQUA));
        }
    }

    private static void progressMessage(MinecraftServer server, Objective o, int n) {
        String suffix = o.count() > 1 ? " " + n + "/" + o.count() : (n >= o.count() ? " (выполнено)" : "");
        Component c = Component.literal(o.label() + suffix).withStyle(ChatFormatting.YELLOW);
        for (ServerPlayer p : server.getPlayerList().getPlayers()) p.displayClientMessage(c, true);
    }

    private static void broadcast(MinecraftServer server, Component msg, SoundEvent sound) {
        for (ServerPlayer p : server.getPlayerList().getPlayers()) {
            p.sendSystemMessage(msg);
            if (sound != null) p.playNotifySound(sound, SoundSource.PLAYERS, 1.0f, 1.0f);
        }
    }

    // ---------- события ----------

    private static void onKill(LivingDeathEvent event) {
        if (event.getEntity().level().isClientSide()) return;
        if (!(event.getSource().getEntity() instanceof ServerPlayer sp)) return;
        MinecraftServer server = sp.getServer();
        if (server == null) return;
        ResourceLocation type = BuiltInRegistries.ENTITY_TYPE.getKey(event.getEntity().getType());
        advance(server, (q, o) -> o.type() == Objective.Type.KILL && type.equals(o.target()));
    }

    private static void onInteract(PlayerInteractEvent.EntityInteract event) {
        if (event.getLevel().isClientSide() || event.getHand() != InteractionHand.MAIN_HAND) return;
        if (!(event.getEntity() instanceof ServerPlayer sp)) return;
        MinecraftServer server = sp.getServer();
        if (server == null) return;
        ResourceLocation type = BuiltInRegistries.ENTITY_TYPE.getKey(event.getTarget().getType());
        advance(server, (q, o) -> o.type() == Objective.Type.INTERACT && type.equals(o.target()));
    }

    private static void onTick(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer sp) || sp.tickCount % 20 != 0 || sp.isSpectator()) return;
        MinecraftServer server = sp.getServer();
        if (server == null) return;
        String dim = sp.level().dimension().location().toString();
        advance(server, (q, o) -> o.type() == Objective.Type.REACH
                && dim.equals(o.dimension())
                && sp.blockPosition().distSqr(o.pos()) <= o.radius() * o.radius());
    }

    private static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer sp)) return;
        MinecraftServer server = sp.getServer();
        if (server == null) return;
        QuestState st = state(server);
        if (st.players.add(sp.getUUID())) st.setDirty();
        List<ResourceLocation> owed = st.pending.remove(sp.getUUID());
        if (owed != null) {
            st.setDirty();
            for (ResourceLocation id : owed) {
                Quest q = QuestRegistry.get(id);
                if (q != null) giveRewards(sp, q);
            }
        }
        for (Quest next : new ArrayList<>(QuestRegistry.all())) {
            if (next.auto()) start(server, next, false);
        }
        sync(server, sp);
    }
}
