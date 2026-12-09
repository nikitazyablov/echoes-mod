package dev.echoes.client;

import dev.echoes.dialogue.DialogueNet;
import net.minecraft.client.Minecraft;

/** Клиентские обработчики пакетов диалога. Отдельный класс, чтобы сервер его не загружал. */
public final class DialogueClient {
    private DialogueClient() {}

    public static void open(DialogueNet.OpenPacket p) {
        Minecraft.getInstance().setScreen(new DialogueScreen(p.entityId(), p.speaker(), p.text(), p.choices()));
    }

    public static void close() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.screen instanceof DialogueScreen) mc.setScreen(null);
    }
}
