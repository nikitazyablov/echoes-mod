package dev.echoes.client;

import dev.echoes.NpcEntity;
import dev.echoes.EchoesMod;
import dev.echoes.dialogue.DialogueNet;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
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
    private static final int PORT = 88;
    /** Портрет: false = нарисованный 2D, true = живая 3D-голова NPC. Запоминается до выхода из игры. */
    private static boolean portrait3d = false;

    private final int entityId;
    private NpcEntity npc;
    private int textX;

    private final String speaker;
    private final String text;
    private final List<String> choices;

    private final List<String> lines = new ArrayList<>();
    private final List<Button> buttons = new ArrayList<>();
    private int total;
    private int shown;
    private boolean sent;
    private int panelX, panelW, panelTop, panelH;

    public DialogueScreen(int entityId, String speaker, String text, List<String> choices) {
        super(Component.literal(speaker));
        this.entityId = entityId;
        this.speaker = speaker;
        this.text = text;
        this.choices = choices;
    }

    @Override
    protected void init() {
        panelW = Math.min(width - 40, 480);
        panelX = (width - panelW) / 2;
        Entity found = Minecraft.getInstance().level != null ? Minecraft.getInstance().level.getEntity(entityId) : null;
        npc = found instanceof NpcEntity n ? n : null;
        textX = panelX + 12 + (npc != null ? PORT + 8 : 0);

        lines.clear();
        total = 0;
        for (FormattedText line : font.getSplitter().splitLines(text, panelX + panelW - 12 - textX, Style.EMPTY)) {
            String s = line.getString();
            lines.add(s);
            total += s.length();
        }

        int rows = Math.max(1, choices.size());
        panelH = 24 + lines.size() * LINE_H + 8 + rows * 24 + 4;
        if (npc != null) panelH = Math.max(panelH, PORT + 16);
        panelTop = height - panelH - 20;

        buttons.clear();
        int y = panelTop + 24 + lines.size() * LINE_H + 8;
        if (choices.isEmpty()) {
            buttons.add(addRenderableWidget(Button.builder(Component.literal("Закрыть"), b -> onClose())
                    .bounds(textX, y, panelX + panelW - 12 - textX, 20).build()));
        } else {
            for (int i = 0; i < choices.size(); i++) {
                final int index = i;
                buttons.add(addRenderableWidget(
                        Button.builder(Component.literal((i + 1) + ". " + choices.get(i)), b -> pick(index))
                                .bounds(textX, y + i * 24, panelX + panelW - 12 - textX, 20).build()));
            }
        }
        if (npc != null) {
            addRenderableWidget(Button.builder(Component.literal(portrait3d ? "2D" : "3D"), b -> {
                portrait3d = !portrait3d;
                b.setMessage(Component.literal(portrait3d ? "2D" : "3D"));
            }).bounds(panelX + 8 + PORT - 24, panelTop + 8 + PORT - 14, 22, 12).build());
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

    private void renderPortrait(GuiGraphics g, int mouseX, int mouseY) {
        int x = panelX + 8, y = panelTop + 8;
        if (portrait3d) {
            g.fill(x, y, x + PORT, y + PORT, 0xFF1A1424);
            NpcRenderer.suppressName = true;
            try {
                // голова NPC крупным планом: центр головы ~1.62 блока от земли, следит за курсором
                InventoryScreen.renderEntityInInventoryFollowsMouse(g, x, y, x + PORT, y + PORT, 150, 1.62f - npc.getBbHeight() / 2.0f,
                        mouseX, mouseY, npc);
            } finally {
                NpcRenderer.suppressName = false;
            }
            g.renderOutline(x, y, PORT, PORT, 0xFFD8C8A0);
        } else {
            ResourceLocation tex = EchoesMod.id("textures/gui/portrait_" + npc.skin() + ".png");
            g.blit(tex, x, y, PORT, PORT, 0.0f, 0.0f, 192, 192, 192, 192);
        }
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        g.fill(panelX, panelTop, panelX + panelW, panelTop + panelH, 0xD8100818);
        g.renderOutline(panelX, panelTop, panelW, panelH, 0xFF8A4CD0);
        if (npc != null) renderPortrait(g, mouseX, mouseY);
        g.drawString(font, speaker, textX, panelTop + 8, 0xFFE9B8FF, true);

        int remaining = shown;
        for (int i = 0; i < lines.size() && remaining > 0; i++) {
            String line = lines.get(i);
            int n = Math.min(remaining, line.length());
            g.drawString(font, line.substring(0, n), textX, panelTop + 24 + i * LINE_H, 0xFFFFFFFF, false);
            remaining -= line.length();
        }

        if (!complete()) {
            String hint = "Пробел: пропустить";
            g.drawString(font, hint, panelX + panelW - 12 - font.width(hint), panelTop + 8, 0xFF8A7A9A, false);
        }
        super.render(g, mouseX, mouseY, partialTick);
    }
}
