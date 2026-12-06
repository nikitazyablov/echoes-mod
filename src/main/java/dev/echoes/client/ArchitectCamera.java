package dev.echoes.client;

import dev.echoes.AshenArchitectEntity;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.ViewportEvent;

/** Пока Архитектор держит игрока на цепи, камера смотрит ему в лицо: не отвернуться. */
public final class ArchitectCamera {
    private static CameraType saved;

    private ArchitectCamera() {
    }

    private static AshenArchitectEntity holder(Player player) {
        return player.getVehicle() instanceof AshenArchitectEntity boss && boss.isHolding() ? boss : null;
    }

    private static float[] angles(Player player, AshenArchitectEntity boss, float partial) {
        Vec3 eye = player.getEyePosition(partial);
        Vec3 to = boss.facePoint().subtract(eye);
        float yaw = (float) (Mth.atan2(to.z, to.x) * Mth.RAD_TO_DEG) - 90;
        float pitch = (float) -(Mth.atan2(to.y, to.horizontalDistance()) * Mth.RAD_TO_DEG);
        return new float[]{yaw, pitch};
    }

    public static void tick(ClientTickEvent.Post event) {
        Player player = Minecraft.getInstance().player;
        if (player == null) return;
        AshenArchitectEntity boss = holder(player);
        Minecraft mc = Minecraft.getInstance();
        // пока он держит, камера отъезжает назад: лицо босса вплотную закрывало бы весь экран
        if (boss == null) {
            if (saved != null) {
                mc.options.setCameraType(saved);
                saved = null;
            }
            return;
        }
        if (saved == null) {
            saved = mc.options.getCameraType();
            mc.options.setCameraType(CameraType.THIRD_PERSON_BACK);
        }
        float[] a = angles(player, boss, 1.0f);
        player.setYRot(a[0]);
        player.setXRot(a[1]);
        player.yRotO = a[0];
        player.xRotO = a[1];
        player.setYHeadRot(a[0]);
    }

    public static void camera(ViewportEvent.ComputeCameraAngles event) {
        Player player = Minecraft.getInstance().player;
        if (player == null) return;
        AshenArchitectEntity boss = holder(player);
        if (boss == null) return;
        float[] a = angles(player, boss, (float) event.getPartialTick());
        event.setYaw(a[0]);
        event.setPitch(a[1]);
    }
}
