package dev.echoes;

import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.event.entity.EntityMountEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

/** Правила клешни Архитектора: из захвата не выйти на шифт, при выходе из игры игрока отпускают. */
public final class ArchitectGrab {
    private ArchitectGrab() {
    }

    public static void onMount(EntityMountEvent event) {
        if (event.isDismounting() && !event.getLevel().isClientSide
                && event.getEntityBeingMounted() instanceof AshenArchitectEntity boss
                && !boss.isReleasing() && boss.isAlive() && !boss.isRemoved()
                && event.getEntityMounting() instanceof ServerPlayer player && player.isAlive() && !player.isRemoved()
                && !player.hasDisconnected() && !player.isSpectator()) {
            event.setCanceled(true);
        }
    }

    /** до сохранения игрока, иначе босс записался бы в его файл и пропал из мира вместе с ним */
    public static void onLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        if (event.getEntity().getVehicle() instanceof AshenArchitectEntity boss) boss.release();
    }
}
