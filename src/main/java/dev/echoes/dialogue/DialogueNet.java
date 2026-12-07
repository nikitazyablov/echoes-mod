package dev.echoes.dialogue;

import dev.echoes.EchoesMod;
import dev.echoes.client.DialogueClient;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

import java.util.List;

/** Пакеты диалога: сервер присылает реплику и варианты ответа, клиент возвращает номер выбранного. */
public final class DialogueNet {
    private DialogueNet() {}

    /** Сервер -> клиент: показать реплику. */
    public record OpenPacket(int entityId, String speaker, String text, List<String> choices)
            implements CustomPacketPayload {
        public static final Type<OpenPacket> TYPE = new Type<>(EchoesMod.id("dialogue_open"));
        public static final StreamCodec<RegistryFriendlyByteBuf, OpenPacket> CODEC = StreamCodec.composite(
                ByteBufCodecs.VAR_INT, OpenPacket::entityId,
                ByteBufCodecs.STRING_UTF8, OpenPacket::speaker,
                ByteBufCodecs.STRING_UTF8, OpenPacket::text,
                ByteBufCodecs.STRING_UTF8.apply(ByteBufCodecs.list()), OpenPacket::choices,
                OpenPacket::new);

        @Override
        public Type<OpenPacket> type() {
            return TYPE;
        }
    }

    /** Сервер -> клиент: закрыть окно диалога. */
    public record ClosePacket() implements CustomPacketPayload {
        public static final Type<ClosePacket> TYPE = new Type<>(EchoesMod.id("dialogue_close"));
        public static final StreamCodec<RegistryFriendlyByteBuf, ClosePacket> CODEC =
                StreamCodec.unit(new ClosePacket());

        @Override
        public Type<ClosePacket> type() {
            return TYPE;
        }
    }

    /** Клиент -> сервер: выбран вариант ответа с таким номером. */
    public record ChoosePacket(int index) implements CustomPacketPayload {
        public static final Type<ChoosePacket> TYPE = new Type<>(EchoesMod.id("dialogue_choose"));
        public static final StreamCodec<RegistryFriendlyByteBuf, ChoosePacket> CODEC = StreamCodec.composite(
                ByteBufCodecs.VAR_INT, ChoosePacket::index,
                ChoosePacket::new);

        @Override
        public Type<ChoosePacket> type() {
            return TYPE;
        }
    }

    public static void register(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("1");
        // обращение к клиентскому классу только внутри лямбды: на сервере она не выполняется
        registrar.playToClient(OpenPacket.TYPE, OpenPacket.CODEC, (packet, ctx) -> DialogueClient.open(packet));
        registrar.playToClient(ClosePacket.TYPE, ClosePacket.CODEC, (packet, ctx) -> DialogueClient.close());
        registrar.playToServer(ChoosePacket.TYPE, ChoosePacket.CODEC, (packet, ctx) -> {
            if (ctx.player() instanceof ServerPlayer sp) DialogueManager.choose(sp, packet.index());
        });
        dev.echoes.quest.QuestNet.register(registrar);
    }
}
