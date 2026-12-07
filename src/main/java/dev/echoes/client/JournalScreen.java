package dev.echoes.client;

import dev.echoes.quest.QuestNet;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.Style;

import java.util.ArrayList;
import java.util.List;

/** Журнал заданий (клавиша J): вкладки «Сюжет» и «Побочные», слева список, справа описание и цели. */
public class JournalScreen extends Screen {
    private static final int ROW_H = 14;

    private boolean mainTab = true;
    private int selected;
    private int scroll;
    private int panelX, panelY, panelW, panelH, listW;

    public JournalScreen() {
        super(Component.literal("Журнал заданий"));
    }

    @Override
    protected void init() {
        panelW = Math.min(width - 24, 420);
        panelH = Math.min(height - 24, 240);
        panelX = (width - panelW) / 2;
        panelY = (height - panelH) / 2;
        listW = Math.min(150, panelW / 3);
        int half = (listW - 2) / 2;
        addRenderableWidget(Button.builder(Component.literal("Сюжет"), b -> switchTab(true))
                .bounds(panelX + 8, panelY + 22, half, 16).build());
        addRenderableWidget(Button.builder(Component.literal("Побочные"), b -> switchTab(false))
                .bounds(panelX + 10 + half, panelY + 22, half, 16).build());
    }

    private void switchTab(boolean main) {
        mainTab = main;
        selected = 0;
        scroll = 0;
    }

    /** Задания вкладки: сначала идущие, потом выполненные. */
    private List<QuestNet.QuestView> list() {
        List<QuestNet.QuestView> out = new ArrayList<>();
        for (QuestNet.QuestView q : QuestClient.quests()) if (q.main() == mainTab && !q.done()) out.add(q);
        for (QuestNet.QuestView q : QuestClient.quests()) if (q.main() == mainTab && q.done()) out.add(q);
        return out;
    }

    private int visibleRows() {
        return Math.max(1, (panelH - 50) / ROW_H);
    }

    @Override
    public boolean mouseClicked(double mx, double my, int button) {
        int listTop = panelY + 44;
        if (mx >= panelX + 8 && mx < panelX + 8 + listW && my >= listTop && my < listTop + visibleRows() * ROW_H) {
            int index = scroll + (int) ((my - listTop) / ROW_H);
            if (index < list().size()) {
                selected = index;
                return true;
            }
        }
        return super.mouseClicked(mx, my, button);
    }

    @Override
    public boolean mouseScrolled(double mx, double my, double scrollX, double scrollY) {
        int max = Math.max(0, list().size() - visibleRows());
        scroll = Math.max(0, Math.min(max, scroll - (int) Math.signum(scrollY)));
        return true;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    /** Панель рисуется как фон, чтобы кнопки вкладок оказались поверх неё. */
    @Override
    public void renderBackground(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        super.renderBackground(g, mouseX, mouseY, partialTick);
        g.fill(panelX, panelY, panelX + panelW, panelY + panelH, 0xE0100818);
        g.renderOutline(panelX, panelY, panelW, panelH, 0xFF8A4CD0);
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        super.render(g, mouseX, mouseY, partialTick);
        g.drawString(font, title, panelX + 8, panelY + 8, 0xFFE9B8FF, true);
        g.drawString(font, "J: закрыть", panelX + panelW - 8 - font.width("J: закрыть"), panelY + 8, 0xFF8A7A9A, false);

        List<QuestNet.QuestView> list = list();
        if (selected >= list.size()) selected = Math.max(0, list.size() - 1);

        int listTop = panelY + 44;
        g.fill(panelX + 8, listTop, panelX + 8 + listW, panelY + panelH - 8, 0x60000000);
        if (list.isEmpty()) {
            g.drawString(font, "Пока пусто", panelX + 12, listTop + 4, 0xFF8A7A9A, false);
        }
        for (int i = 0; i < visibleRows() && scroll + i < list.size(); i++) {
            QuestNet.QuestView q = list.get(scroll + i);
            int y = listTop + i * ROW_H;
            if (scroll + i == selected) g.fill(panelX + 8, y, panelX + 8 + listW, y + ROW_H, 0x80804CC0);
            String name = font.plainSubstrByWidth((q.done() ? "[x] " : "") + q.title(), listW - 8);
            g.drawString(font, name, panelX + 12, y + 3, q.done() ? 0xFF7FD67F : 0xFFFFFFFF, false);
        }

        int dx = panelX + 8 + listW + 10;
        int dw = panelX + panelW - 8 - dx;
        if (list.isEmpty()) return;
        QuestNet.QuestView q = list.get(selected);
        int y = panelY + 26;
        g.drawString(font, font.plainSubstrByWidth(q.title(), dw), dx, y, 0xFFFFD866, true);
        y += 14;
        g.drawString(font, q.done() ? "Выполнено" : "В процессе", dx, y, q.done() ? 0xFF7FD67F : 0xFFC8D4E8, false);
        y += 14;
        for (FormattedText line : font.getSplitter().splitLines(q.description(), dw, Style.EMPTY)) {
            if (y > panelY + panelH - 12) break;
            g.drawString(font, line.getString(), dx, y, 0xFFB8B8C8, false);
            y += 10;
        }
        y += 6;
        for (QuestNet.ObjView o : q.objectives()) {
            if (y > panelY + panelH - 12) break;
            boolean done = o.have() >= o.need();
            String s = (done ? "[x] " : "[ ] ") + o.text() + (o.need() > 1 ? " " + o.have() + "/" + o.need() : "");
            for (FormattedText line : font.getSplitter().splitLines(s, dw, Style.EMPTY)) {
                if (y > panelY + panelH - 12) break;
                g.drawString(font, line.getString(), dx, y, done ? 0xFF7FD67F : 0xFFFFFFFF, false);
                y += 10;
            }
        }
    }
}
