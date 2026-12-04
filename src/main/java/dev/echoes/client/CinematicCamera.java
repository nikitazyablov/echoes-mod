package dev.echoes.client;

import dev.echoes.CorruptedEchoEntity;
import dev.echoes.EchoPlatform;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Marker;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RenderHandEvent;

/** Облёт камерой, пока дракон вырывает кусок арены. */
public final class CinematicCamera {
    private static Marker camera;
    private static CameraType previousType;
    private static int ticks;

    private CinematicCamera() {
    }

    public static void tick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) {
            camera = null;
            return;
        }
        if (mc.isPaused()) return;
        CorruptedEchoEntity boss = null;
        EchoPlatform platform = null;
        for (Entity e : mc.level.entitiesForRendering()) {
            if (e instanceof CorruptedEchoEntity echo && echo.isAlive()
                    && echo.getAttackState() == CorruptedEchoEntity.CINEMATIC
                    && echo.distanceToSqr(mc.player) < 96 * 96) {
                boss = echo;
            } else if (e instanceof EchoPlatform found) {
                platform = found;
            }
        }
        if (boss == null || !mc.player.isAlive()) {
            stop(mc);
            return;
        }
        boolean fresh = camera == null || camera.level() != mc.level;
        if (fresh) {
            camera = new Marker(EntityType.MARKER, mc.level);
            previousType = mc.options.getCameraType();
            ticks = 0;
        }
        ticks++;
        Vec3 focus = platform != null ? platform.position().add(0, 4, 0) : boss.position().add(0, 1, 0);
        float angle = 40 + ticks * 0.7f;
        double distance = 30;
        double rad = angle * Mth.DEG_TO_RAD;
        Vec3 at = focus.add(Math.cos(rad) * distance, 11, Math.sin(rad) * distance);
        float yaw = angle + 90;
        float pitch = (float) Math.toDegrees(Math.atan2(at.y - focus.y, distance));
        if (fresh) {
            camera.setPos(at);
            camera.setYRot(yaw);
            camera.setXRot(pitch);
        }
        camera.setOldPosAndRot();
        camera.setPos(at);
        camera.setYRot(yaw);
        camera.setXRot(pitch);
        mc.options.setCameraType(CameraType.FIRST_PERSON);
        if (mc.getCameraEntity() != camera) mc.setCameraEntity(camera);
    }

    private static void stop(Minecraft mc) {
        if (camera == null) return;
        camera = null;
        mc.setCameraEntity(mc.player);
        mc.options.setCameraType(previousType);
    }

    public static void hideHand(RenderHandEvent event) {
        if (camera != null) event.setCanceled(true);
    }
}
