package dev.echoes.world;

import java.util.ArrayList;
import java.util.List;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

/** Задачи, которым нужно тикать на сервере независимо от сущностей (обрушение арены, голограммы схем). */
public final class ServerTasks {
    public interface Task {
        /** @return false, когда задача закончена */
        boolean tick();
    }

    private static final List<Task> TASKS = new ArrayList<>();
    private static boolean inited;

    private ServerTasks() {
    }

    public static void init() {
        if (inited) return;
        inited = true;
        NeoForge.EVENT_BUS.addListener((ServerTickEvent.Post event) -> {
            if (TASKS.isEmpty()) return;
            List<Task> now = new ArrayList<>(TASKS);
            for (Task t : now) {
                boolean alive;
                try {
                    alive = t.tick();
                } catch (RuntimeException e) {
                    alive = false;
                }
                if (!alive) TASKS.remove(t);
            }
        });
    }

    public static void add(Task task) {
        TASKS.add(task);
    }
}
