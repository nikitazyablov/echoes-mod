package dev.echoes.client;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.util.Mth;
import net.neoforged.neoforge.client.event.CustomizeGuiOverlayEvent;

/**
 * Своя полоска здоровья для боссов мода: рамка с заклёпками, раскалённая заливка с мерцанием и искрами,
 * бледный «хвост» после удара и засечки на границах фаз. Чужие боссы рисуются как обычно.
 */
public final class BossBars {
    private static final int WIDTH = 264;
    private static final int HEIGHT = 14;

    private record Style(float[] marks, int top, int bottom, int glow, int frame, int rim, int text, boolean charge) {
    }

    private static final Style ARCHITECT = new Style(new float[]{600 / 950f, 250 / 950f, 95 / 950f},
            0xFFFFC15A, 0xFFC8300A, 0xFFFF7A1A, 0xFF140E10, 0xFF4A3B3C, 0xFFFFD9A8, false);
    private static final Style ECHO = new Style(new float[]{500 / 800f, 250 / 800f, 160 / 800f},
            0xFFE2A8FF, 0xFF5E1BA6, 0xFFB45CFF, 0xFF0D0B18, 0xFF3C3556, 0xFFEBD3FF, false);
    private static final Style FORGE = new Style(new float[0],
            0xFFFFF2B0, 0xFFE08A12, 0xFFFFD04A, 0xFF140E10, 0xFF4A3B3C, 0xFFFFE9A0, true);

    /** хвост урона: {сколько показываем, до какого момента держим, прошлое значение} */
    private static final Map<UUID, float[]> GHOST = new HashMap<>();

    private BossBars() {
    }

    public static void onBar(CustomizeGuiOverlayEvent.BossEventProgress event) {
        Style style = styleOf(event.getBossEvent().getName());
        if (style == null) return;
        event.setCanceled(true);
        event.setIncrement(32);
        GuiGraphics g = event.getGuiGraphics();
        Minecraft mc = Minecraft.getInstance();
        int cx = event.getX() + 91;
        int x = cx - WIDTH / 2;
        int y = event.getY() + 11;
        long now = System.currentTimeMillis();
        float time = now / 1000.0f;
        float progress = Mth.clamp(event.getBossEvent().getProgress(), 0, 1);

        float[] ghost = GHOST.computeIfAbsent(event.getBossEvent().getId(), id -> new float[]{progress, 0, progress});
        if (progress < ghost[2] - 0.0005f) ghost[1] = now + 450;
        ghost[2] = progress;
        if (progress >= ghost[0]) ghost[0] = progress;
        else if (now > ghost[1]) ghost[0] = Math.max(progress, ghost[0] - 0.006f);

        // имя
        Component name = event.getBossEvent().getName();
        g.drawCenteredString(mc.font, name, cx, event.getY() - 1, style.text);

        // рамка и жёлоб
        g.fill(x - 3, y - 3, x + WIDTH + 3, y + HEIGHT + 3, style.frame);
        g.fill(x - 3, y - 3, x + WIDTH + 3, y - 2, style.rim);
        g.fill(x - 3, y + HEIGHT + 2, x + WIDTH + 3, y + HEIGHT + 3, 0xFF000000);
        g.fill(x, y, x + WIDTH, y + HEIGHT, 0xFF1C1214);
        g.fill(x, y, x + WIDTH, y + 2, 0xFF0B0708);

        int fillEnd = x + Math.round(WIDTH * progress);
        int ghostEnd = x + Math.round(WIDTH * ghost[0]);
        if (ghostEnd > fillEnd) g.fill(fillEnd, y + 1, ghostEnd, y + HEIGHT - 1, 0xCCF3E3CF);

        // заливка с бегущим жаром
        for (int px = x; px < fillEnd; px += 2) {
            float wave = Mth.sin(px * 0.16f + time * 3.0f) * 0.5f + Mth.sin(px * 0.05f - time * 1.7f) * 0.5f;
            int end = Math.min(px + 2, fillEnd);
            g.fillGradient(px, y + 1, end, y + HEIGHT - 1, shade(style.top, wave * 0.14f), shade(style.bottom, wave * 0.1f));
        }
        if (progress > 0.002f) {
            g.fill(Math.max(x, fillEnd - 2), y + 1, fillEnd, y + HEIGHT - 1,
                    shade(style.top, 0.25f + Mth.sin(time * 14.0f) * 0.08f));
            // блик на верхней кромке
            g.fill(x, y + 1, fillEnd, y + 2, shade(style.top, 0.18f));
            // искры над раскалённой кромкой
            for (int i = 0; i < 5; i++) {
                float phase = (time * 0.9f + i * 0.37f) % 1.0f;
                float sx = fillEnd - 6 - (i * 29 + (int) (time * 7) % 11) % Math.max(8, Math.min(120, fillEnd - x));
                int sy = y - 1 - (int) (phase * 13);
                int alpha = (int) (255 * (1 - phase));
                if (sx > x) g.fill((int) sx, sy, (int) sx + 1, sy + 1, (alpha << 24) | (style.glow & 0xFFFFFF));
            }
        }

        // засечки фаз: пройденные трескаются и светятся
        for (float mark : style.marks) {
            int mx = x + Math.round(WIDTH * mark);
            boolean passed = progress < mark;
            g.fill(mx - 1, y - 1, mx + 1, y + HEIGHT + 1, passed ? style.glow : style.frame);
            g.fill(mx - 1, y - 3, mx + 1, y - 1, style.rim);
            g.fill(mx - 1, y + HEIGHT + 1, mx + 1, y + HEIGHT + 3, style.rim);
            if (passed) g.fill(mx - 2, y + 2, mx + 2, y + HEIGHT - 2, 0x55000000 | (style.glow & 0xFFFFFF));
        }

        // заклёпки по углам
        int[] rx = {x - 2, x + WIDTH + 1};
        for (int rivetX : rx) {
            g.fill(rivetX, y - 2, rivetX + 1, y - 1, 0xFF8A7466);
            g.fill(rivetX, y + HEIGHT + 1, rivetX + 1, y + HEIGHT + 2, 0xFF8A7466);
        }

        if (style.charge) {
            String text = Math.round(progress * 100) + "%";
            g.drawCenteredString(mc.font, text, cx, y + 3, 0xFFFFFFFF);
        }
        // чистим хвосты закончившихся боёв понемногу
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

    /** осветлить (amount > 0) или затемнить цвет */
    private static int shade(int argb, float amount) {
        int a = argb >>> 24;
        int r = Mth.clamp(Math.round(((argb >> 16) & 0xFF) * (1 + amount) + (amount > 0 ? amount * 60 : 0)), 0, 255);
        int gr = Mth.clamp(Math.round(((argb >> 8) & 0xFF) * (1 + amount) + (amount > 0 ? amount * 60 : 0)), 0, 255);
        int b = Mth.clamp(Math.round((argb & 0xFF) * (1 + amount) + (amount > 0 ? amount * 60 : 0)), 0, 255);
        return (a << 24) | (r << 16) | (gr << 8) | b;
    }
}
