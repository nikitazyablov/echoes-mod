package dev.echoes.quest;

import dev.echoes.EchoesMod;
import dev.echoes.client.QuestClient;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

import java.util.ArrayList;
import java.util.List;

/** Синхронизация общего прогресса квестов с клиентами: из неё рисуются журнал и трекер. */
public final class QuestNet {
    private QuestNet() {}

    public record ObjView(String text, int have, int need) {}

    public record QuestView(String id, String title, String description, boolean main, boolean done,
                            List<ObjView> objectives) {}

    public record SyncPacket(List<QuestView> quests) implements CustomPacketPayload {
        public static final Type<SyncPacket> TYPE = new Type<>(EchoesMod.id("quest_sync"));
        public static final StreamCodec<RegistryFriendlyByteBuf, SyncPacket> CODEC =
                new StreamCodec<RegistryFriendlyByteBuf, SyncPacket>() {
                    @Override
                    public SyncPacket decode(RegistryFriendlyByteBuf buf) {
                        int n = buf.readVarInt();
                        List<QuestView> quests = new ArrayList<>(n);
                        for (int i = 0; i < n; i++) {
                            String id = buf.readUtf();
                            String title = buf.readUtf();
                            String description = buf.readUtf();
                            boolean main = buf.readBoolean();
                            boolean done = buf.readBoolean();
                            int m = buf.readVarInt();
                            List<ObjView> objectives = new ArrayList<>(m);
                            for (int j = 0; j < m; j++) {
                                objectives.add(new ObjView(buf.readUtf(), buf.readVarInt(), buf.readVarInt()));
                            }
                            quests.add(new QuestView(id, title, description, main, done, objectives));
                        }
                        return new SyncPacket(quests);
                    }

                    @Override
                    public void encode(RegistryFriendlyByteBuf buf, SyncPacket packet) {
                        buf.writeVarInt(packet.quests().size());
                        for (QuestView q : packet.quests()) {
                            buf.writeUtf(q.id());
                            buf.writeUtf(q.title());
                            buf.writeUtf(q.description());
                            buf.writeBoolean(q.main());
                            buf.writeBoolean(q.done());
                            buf.writeVarInt(q.objectives().size());
                            for (ObjView o : q.objectives()) {
                                buf.writeUtf(o.text());
                                buf.writeVarInt(o.have());
                                buf.writeVarInt(o.need());
                            }
                        }
                    }
                };

        @Override
        public Type<SyncPacket> type() {
            return TYPE;
        }
    }

    /** Вызывается из DialogueNet.register с общим регистратором мода. */
    public static void register(PayloadRegistrar registrar) {
        // клиентский класс упоминается только внутри лямбды: на сервере она не выполняется
        registrar.playToClient(SyncPacket.TYPE, SyncPacket.CODEC, (packet, ctx) -> QuestClient.set(packet.quests()));
    }
}
