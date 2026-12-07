package dev.echoes.client;

import dev.echoes.dialogue.DialogueNet;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.Style;
import net.neoforged.neoforge.network.PacketDistributor;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;

/**
 * Окно диалога: панель внизу экрана, имя говорящего, текст с эффектом печати и кнопки ответов.
 * Пробел, Enter или клик пропускают печать. Цифры 1-9 выбирают ответ, Esc закрывает окно.
 */
public class DialogueScreen extends Screen {
    private static final int LINE_H = 11;

    private final String speaker;
    private final String text;
    private final List<String> choices;

    private final List<String> lines = new ArrayList<>();
    private final List<Button> buttons = new ArrayList<>();
    private int total;
    private int shown;
    private boolean sent;
    private int panelX, panelW, panelTop, panelH;

    public DialogueScreen(String speaker, String text, List<String> choices) {
        super(Component.literal(speaker));
        this.speaker = speaker;
        this.text = text;
        this.choices = choices;
    }

    @Override
    protected void init() {
        panelW = Math.min(width - 40, 420);
        panelX = (width - panelW) / 2;

        lines.clear();
        total = 0;
        for (FormattedText line : font.getSplitter().splitLines(text, panelW - 24, Style.EMPTY)) {
            String s = line.getString();
            lines.add(s);
            total += s.length();
        }

        int rows = Math.max(1, choices.size());
        panelH = 24 + lines.size() * LINE_H + 8 + rows * 24 + 4;
        panelTop = height - panelH - 20;

        buttons.clear();
        int y = panelTop + 24 + lines.size() * LINE_H + 8;
        if (choices.isEmpty()) {
            buttons.add(addRenderableWidget(Button.builder(Component.literal("Закрыть"), b -> onClose())
                    .bounds(panelX + 12, y, panelW - 24, 20).build()));
        } else {
            for (int i = 0; i < choices.size(); i++) {
                final int index = i;
                buttons.add(addRenderableWidget(
                        Button.builder(Component.literal((i + 1) + ". " + choices.get(i)), b -> pick(index))
                                .bounds(panelX + 12, y + i * 24, panelW - 24, 20).build()));
            }
        }
        updateButtons();
    }

    private boolean complete() {
        return shown >= total;
    }

    private void updateButtons() {
        boolean show = complete();
        for (Button b : buttons) {
            b.visible = show;
            b.active = show && !sent;
        }
    }

    private void pick(int index) {
        if (sent) return;
        sent = true;
        PacketDistributor.sendToServer(new DialogueNet.ChoosePacket(index));
        updateButtons();
    }

    @Override
    public void tick() {
        if (!complete()) shown = Math.min(total, shown + 2);
        updateButtons();
    }

    @Override
    public boolean mouseClicked(double x, double y, int button) {
        if (!complete()) {
            shown = total;
            updateButtons();
            return true;
        }
        return super.mouseClicked(x, y, button);
    }

    @Override
    public boolean keyPressed(int key, int scan, int mods) {
        boolean confirm = key == GLFW.GLFW_KEY_SPACE || key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER;
        if (!complete()) {
            if (confirm) {
                shown = total;
                updateButtons();
                return true;
            }
        } else if (choices.isEmpty()) {
            if (confirm) {
                onClose();
                return true;
            }
        } else if (key >= GLFW.GLFW_KEY_1 && key <= GLFW.GLFW_KEY_9) {
            int index = key - GLFW.GLFW_KEY_1;
            if (index < choices.size()) {
                pick(index);
                return true;
            }
        }
        return super.keyPressed(key, scan, mods);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    /** Без затемнения и размытия: мир остаётся виден. */
    @Override
    public void renderBackground(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        g.fill(panelX, panelTop, panelX + panelW, panelTop + panelH, 0xD8100818);
        g.renderOutline(panelX, panelTop, panelW, panelH, 0xFF8A4CD0);
        g.drawString(font, speaker, panelX + 12, panelTop + 8, 0xFFE9B8FF, true);

        int remaining = shown;
        for (int i = 0; i < lines.size() && remaining > 0; i++) {
            String line = lines.get(i);
            int n = Math.min(remaining, line.length());
            g.drawString(font, line.substring(0, n), panelX + 12, panelTop + 24 + i * LINE_H, 0xFFFFFFFF, false);
            remaining -= line.length();
        }

        if (!complete()) {
            String hint = "Пробел: пропустить";
            g.drawString(font, hint, panelX + panelW - 12 - font.width(hint), panelTop + 8, 0xFF8A7A9A, false);
        }
        super.render(g, mouseX, mouseY, partialTick);
    }
}
