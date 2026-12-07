package dev.echoes.client;

import dev.echoes.EchoesMod;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.neoforged.neoforge.client.event.CustomizeGuiOverlayEvent;

/**
 * Своя полоска здоровья боссов мода: текстурная рамка (рога, крылья, эмблема, подвесная пластина),
 * текстурная заливка с бегущим бликом, бледный «хвост» после удара, камни-засечки фаз и число ХП.
 * Текстуры рисует tools/gen_bars.py. Чужие боссы рисуются как обычно.
 */
public final class BossBars {
    // жёлоб внутри рамки 256x48 (см. gen_bars.py)
    private static final int GX = 37, GY = 11, GW = 182, GH = 5;

    private record Style(String tex, float[] marks, int glow, int text, boolean charge, int maxHp,
                         ResourceLocation frame, ResourceLocation fill) {
        Style(String tex, float[] marks, int glow, int text, boolean charge, int maxHp) {
            this(tex, marks, glow, text, charge, maxHp,
                    EchoesMod.id("textures/gui/bossbar/" + tex + "_frame.png"),
                    EchoesMod.id("textures/gui/bossbar/" + tex + "_fill.png"));
        }
    }

    private static final Style ARCHITECT = new Style("architect", new float[]{600 / 950f, 250 / 950f, 95 / 950f},
            0xFF7A1A, 0xFFFFD9A8, false, 950);
    private static final Style ECHO = new Style("echo", new float[]{500 / 800f, 250 / 800f, 160 / 800f},
            0xB45CFF, 0xFFEBD3FF, false, 800);
    private static final Style FORGE = new Style("forge", new float[0], 0xFFD04A, 0xFFFFE9A0, true, 0);

    /** хвост урона: {сколько показываем, до какого момента держим, прошлое значение} */
    private static final Map<UUID, float[]> GHOST = new HashMap<>();

    private BossBars() {
    }

    public static void onBar(CustomizeGuiOverlayEvent.BossEventProgress event) {
        Style st = styleOf(event.getBossEvent().getName());
        if (st == null) return;
        event.setCanceled(true);
        event.setIncrement(st.maxHp > 0 ? 48 : 30);
        GuiGraphics g = event.getGuiGraphics();
        Minecraft mc = Minecraft.getInstance();
        int cx = event.getX() + 91;
        int tx = cx - 128;
        int ty = event.getY() + 6;
        int x = tx + GX, y = ty + GY;
        long now = System.currentTimeMillis();
        float time = now / 1000.0f;
        float progress = Mth.clamp(event.getBossEvent().getProgress(), 0, 1);

        float[] ghost = GHOST.computeIfAbsent(event.getBossEvent().getId(), id -> new float[]{progress, 0, progress});
        if (progress < ghost[2] - 0.0005f) ghost[1] = now + 450;
        ghost[2] = progress;
        if (progress >= ghost[0]) ghost[0] = progress;
        else if (now > ghost[1]) ghost[0] = Math.max(progress, ghost[0] - 0.006f);

        // имя
        g.drawCenteredString(mc.font, event.getBossEvent().getName(), cx, event.getY() - 1, st.text);

        // тёмный жёлоб, хвост урона, заливка
        g.fill(x, y, x + GW, y + GH, 0xFF140C0E);
        int fillW = Math.round(GW * progress);
        int ghostW = Math.round(GW * ghost[0]);
        if (ghostW > fillW) g.fill(x + fillW, y, x + ghostW, y + GH, 0xCCF3E3CF);
        if (fillW > 0) {
            g.blit(st.fill, x, y, 0, 0, fillW, GH, GW, GH);
            // бегущий блик
            float bp = (time * 0.45f) % 1.6f - 0.3f;
            int bx = x + Math.round(bp * GW);
            for (int i = 0; i < 14; i++) {
                int px = bx + i;
                if (px < x || px >= x + fillW) continue;
                int a = (int) (70 * (1 - Math.abs(i - 7) / 7f));
                g.fill(px, y, px + 1, y + GH, (a << 24) | 0xFFFFFF);
            }
            // раскалённая кромка
            g.fill(Math.max(x, x + fillW - 2), y, x + fillW, y + GH, 0x66FFFFFF);
            // искры
            for (int i = 0; i < 5; i++) {
                float phase = (time * 0.9f + i * 0.37f) % 1.0f;
                int sx = x + fillW - 4 - (i * 29 + (int) (time * 7) % 11) % Math.max(8, Math.min(120, fillW));
                int sy = y - 1 - (int) (phase * 11);
                if (sx > x) g.fill(sx, sy, sx + 1, sy + 1, ((int) (255 * (1 - phase)) << 24) | st.glow);
            }
        }

        // засечки фаз: камни, пройденные вспыхивают
        for (float mark : st.marks) {
            int mx = x + Math.round(GW * mark);
            boolean passed = progress < mark;
            g.fill(mx - 1, y - 1, mx + 1, y + GH + 1, passed ? (0xFF000000 | st.glow) : 0xFF0F0A0B);
            if (passed) g.fill(mx - 3, y + 1, mx + 3, y + GH - 1, 0x44000000 | st.glow);
        }

        // рамка поверх
        g.blit(st.frame, tx, ty, 0, 0, 256, 40, 256, 40);

        if (st.maxHp > 0) {
            String hp = Math.round(progress * st.maxHp) + " / " + st.maxHp;
            g.drawCenteredString(mc.font, hp, cx, ty + 36, st.text);
        } else if (st.charge) {
            g.drawCenteredString(mc.font, Math.round(progress * 100) + "%", cx, y - 1, 0xFFFFFFFF);
        }
        if (GHOST.size() > 16) GHOST.keySet().removeIf(id -> !id.equals(event.getBossEvent().getId()));
    }

    private static Style styleOf(Component name) {
        if (name.getContents() instanceof TranslatableContents contents) {
            return switch (contents.getKey()) {
                case "entity.echoes.ashen_architect" -> ARCHITECT;
                case "entity.echoes.corrupted_echo" -> ECHO;
                case "bossbar.echoes.forge" -> FORGE;
                default -> null;
            };
        }
        return null;
    }
}
