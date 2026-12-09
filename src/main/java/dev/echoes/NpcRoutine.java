package dev.echoes;

import dev.echoes.world.VillagePois;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Распорядок дня NPC (в духе RDR2): день делится на пять отрезков, на каждый отрезок NPC выбирает случайную «сценку»
 * (ковка, обход башен, поставка железа кузнецу, вечер в таверне...). Сценка состоит из шагов: дойти до точки деревни,
 * заняться делом, встретиться с другим NPC и поговорить. Выбор зависит от дня и NPC, поэтому каждый день по-разному.
 */
public class NpcRoutine {
    public enum Kind { GOTO, DO, MEET }

    /** Один шаг сценки. lines: реплики по очереди, начиная с самого NPC; give: передать железо собеседнику. */
    public record Beat(Kind kind, String poi, int activity, int ticks, String[] partners, String[] lines, boolean give) {
        public static Beat go(String poi) {
            return new Beat(Kind.GOTO, poi, NpcEntity.A_IDLE, 0, null, null, false);
        }

        public static Beat act(int activity, int ticks) {
            return new Beat(Kind.DO, null, activity, ticks, null, null, false);
        }

        public static Beat meet(String[] partners, boolean give, String... lines) {
            return new Beat(Kind.MEET, null, NpcEntity.A_TALK, 80 + lines.length * 70, partners, lines, give);
        }
    }

    public static final int SLOTS = 5;

    private final NpcEntity npc;
    private List<Beat> plan = new ArrayList<>();
    private int idx;
    private long beatStart;
    private boolean started;
    private long lastDay = -1;
    private int lastSlot = -1;
    private NpcEntity partner;
    private int meetPhase;

    private long busyUntil;
    private NpcEntity busyWith;

    public NpcRoutine(NpcEntity npc) {
        this.npc = npc;
    }

    public boolean isBusy(long now) {
        return now < busyUntil;
    }

    /** Другой NPC просит нас постоять и послушать. */
    public void pauseFor(long ticks, NpcEntity with, long now) {
        busyUntil = now + ticks;
        busyWith = with;
        npc.getNavigation().stop();
    }

    public void release() {
        busyUntil = 0;
        busyWith = null;
    }

    /** Игрок разговаривает с NPC: откладываем дела. */
    public void holdForPlayer() {
        beatStart++;
    }

    public static int slotOf(long timeOfDay) {
        if (timeOfDay < 4000) return 0;
        if (timeOfDay < 9000) return 1;
        if (timeOfDay < 12500) return 2;
        if (timeOfDay < 18000) return 3;
        return 4;
    }

    private BlockPos poi(String name) {
        if (name == null) return null;
        if (name.equals("home")) return npc.home();
        BlockPos p = VillagePois.get((ServerLevel) npc.level()).get(name);
        if (p == null || p.distSqr(npc.home()) > 220.0 * 220.0) return null;
        return p;
    }

    public void tick() {
        ServerLevel level = (ServerLevel) npc.level();
        long now = level.getGameTime();
        if (now < busyUntil) {
            if (busyWith != null) npc.getLookControl().setLookAt(busyWith, 30.0f, 30.0f);
            return;
        }
        long dayTime = level.getDayTime();
        long day = dayTime / 24000L;
        int slot = slotOf(dayTime % 24000L);
        if (day != lastDay || slot != lastSlot) {
            lastDay = day;
            lastSlot = slot;
            Random rnd = new Random(day * 1000003L + npc.getUUID().getLeastSignificantBits() * 31L + slot * 7919L);
            plan = Routines.plan(npc.variant(), slot, rnd);
            idx = 0;
            started = false;
            partner = null;
            meetPhase = 0;
        }
        if (idx >= plan.size()) {
            npc.setActivity(NpcEntity.A_IDLE);
            return;
        }
        Beat b = plan.get(idx);
        if (!started) {
            started = true;
            beatStart = now;
            meetPhase = 0;
            partner = null;
        }
        switch (b.kind()) {
            case GOTO -> tickGoto(b, now);
            case DO -> {
                npc.getNavigation().stop();
                npc.setActivity(b.activity());
                if (now - beatStart >= b.ticks()) next();
            }
            case MEET -> tickMeet(b, level, now);
        }
    }

    private void next() {
        idx++;
        started = false;
        npc.setActivity(NpcEntity.A_IDLE);
    }

    private void tickGoto(Beat b, long now) {
        npc.setActivity(NpcEntity.A_IDLE);
        BlockPos target = poi(b.poi());
        if (target == null || now - beatStart > 1500) {
            next();
            return;
        }
        double dx = npc.getX() - (target.getX() + 0.5), dz = npc.getZ() - (target.getZ() + 0.5);
        if (dx * dx + dz * dz < 2.5 && Math.abs(npc.getY() - target.getY()) < 3.0) {
            npc.getNavigation().stop();
            next();
            return;
        }
        if (npc.getNavigation().isDone() || (now - beatStart) % 60 == 0) {
            npc.getNavigation().moveTo(target.getX() + 0.5, target.getY(), target.getZ() + 0.5, 1.0);
        }
    }

    private NpcEntity findPartner(Beat b, long now) {
        List<NpcEntity> list = npc.level().getEntitiesOfClass(NpcEntity.class, npc.getBoundingBox().inflate(70.0), n -> {
            if (n == npc || n.routine().isBusy(now)) return false;
            for (String v : b.partners()) if (v.equals(n.variant())) return true;
            return false;
        });
        NpcEntity best = null;
        double bd = Double.MAX_VALUE;
        for (NpcEntity n : list) {
            double d = n.distanceToSqr(npc);
            if (d < bd) {
                bd = d;
                best = n;
            }
        }
        return best;
    }

    private void tickMeet(Beat b, ServerLevel level, long now) {
        long el = now - beatStart;
        if (meetPhase == 0) {
            if (partner == null) partner = findPartner(b, now);
            if (partner == null || !partner.isAlive() || el > 1500) {
                next();
                return;
            }
            npc.setActivity(NpcEntity.A_IDLE);
            if (npc.distanceToSqr(partner) < 6.0) {
                npc.getNavigation().stop();
                meetPhase = 1;
                beatStart = now;
                partner.routine().pauseFor(b.ticks() + 30L, npc, now);
            } else if (npc.getNavigation().isDone() || el % 40 == 0) {
                npc.getNavigation().moveTo(partner, 1.0);
            }
            return;
        }
        // разговор
        if (partner == null || !partner.isAlive()) {
            next();
            return;
        }
        npc.getNavigation().stop();
        npc.getLookControl().setLookAt(partner, 30.0f, 30.0f);
        partner.getLookControl().setLookAt(npc, 30.0f, 30.0f);
        String[] lines = b.lines();
        int per = Math.max(1, b.ticks() / Math.max(1, lines.length + 1));
        int line = (int) (el / per);
        boolean selfSpeaks = line % 2 == 0;
        boolean giveNow = b.give() && line == lines.length / 2;
        if (line < lines.length) {
            if (giveNow) {
                npc.setActivity(NpcEntity.A_GIVE);
                partner.setActivity(NpcEntity.A_LISTEN);
                if (el % per == 5) {
                    level.sendParticles(new ItemParticleOption(ParticleTypes.ITEM, new ItemStack(Items.IRON_INGOT)),
                            (npc.getX() + partner.getX()) / 2.0, npc.getY() + 1.2, (npc.getZ() + partner.getZ()) / 2.0,
                            8, 0.25, 0.15, 0.25, 0.04);
                }
            } else {
                npc.setActivity(selfSpeaks ? NpcEntity.A_TALK : NpcEntity.A_LISTEN);
                partner.setActivity(selfSpeaks ? NpcEntity.A_LISTEN : NpcEntity.A_TALK);
            }
            if (el % per == 2) say(level, selfSpeaks ? npc : partner, lines[line]);
        }
        if (el >= b.ticks()) {
            partner.setActivity(NpcEntity.A_IDLE);
            partner.routine().release();
            partner = null;
            next();
        }
    }

    /** Реплики слышат игроки рядом: подпись над хотбаром. */
    private static void say(ServerLevel level, NpcEntity who, String text) {
        Component c = Component.literal("").append(who.getName().copy().withStyle(net.minecraft.ChatFormatting.GOLD))
                .append(Component.literal(": " + text).withStyle(net.minecraft.ChatFormatting.WHITE));
        for (ServerPlayer sp : level.getEntitiesOfClass(ServerPlayer.class, who.getBoundingBox().inflate(14.0))) {
            sp.displayClientMessage(c, true);
        }
    }
}
