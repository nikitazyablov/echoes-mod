package dev.echoes.client;

import com.mojang.blaze3d.platform.InputConstants;
import dev.echoes.quest.QuestNet;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import org.lwjgl.glfw.GLFW;

import java.util.List;

/** Клиентская копия общего прогресса квестов, клавиша журнала (J) и трекер цели на экране. */
public final class QuestClient {
    private QuestClient() {}

    public static final KeyMapping JOURNAL =
            new KeyMapping("key.echoes.journal", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_J, "key.categories.echoes");

    private static volatile List<QuestNet.QuestView> quests = List.of();

    public static void set(List<QuestNet.QuestView> list) {
        quests = list;
    }

    public static List<QuestNet.QuestView> quests() {
        return quests;
    }

    /** Что показывать в трекере: первое активное сюжетное задание, иначе первое активное. */
    public static QuestNet.QuestView tracked() {
        QuestNet.QuestView fallback = null;
        for (QuestNet.QuestView q : quests) {
            if (q.done()) continue;
            if (q.main()) return q;
            if (fallback == null) fallback = q;
        }
        return fallback;
    }

    public static void tick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        while (JOURNAL.consumeClick()) {
            if (mc.level != null && mc.screen == null) mc.setScreen(new JournalScreen());
        }
    }

    public static void renderHud(GuiGraphics g, DeltaTracker delta) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.options.hideGui || mc.screen instanceof JournalScreen || mc.getDebugOverlay().showDebugScreen()) return;
        QuestNet.QuestView q = tracked();
        if (q == null) return;
        Font font = mc.font;
        int x = 10;
        int y = 36;
        int maxW = 170;

        String title = font.plainSubstrByWidth(q.title(), maxW);
        int width = font.width(title);
        String[] lines = new String[q.objectives().size()];
        for (int i = 0; i < lines.length; i++) {
            QuestNet.ObjView o = q.objectives().get(i);
            String s = (o.have() >= o.need() ? "[x] " : "[ ] ") + o.text() + (o.need() > 1 ? " " + o.have() + "/" + o.need() : "");
            lines[i] = font.plainSubstrByWidth(s, maxW);
            width = Math.max(width, font.width(lines[i]));
        }
        int height = 12 + lines.length * 10;
        g.fill(x - 4, y - 4, x + width + 4, y + height, 0x88000000);
        g.fill(x - 4, y - 4, x - 2, y + height, q.main() ? 0xFFE9B84C : 0xFF8A9AB0);
        g.drawString(font, title, x, y, q.main() ? 0xFFFFD866 : 0xFFC8D4E8, true);
        for (int i = 0; i < lines.length; i++) {
            boolean done = q.objectives().get(i).have() >= q.objectives().get(i).need();
            g.drawString(font, lines[i], x, y + 12 + i * 10, done ? 0xFF7FD67F : 0xFFFFFFFF, true);
        }
    }
}
