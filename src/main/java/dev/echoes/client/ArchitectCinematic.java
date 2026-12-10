package dev.echoes.client;

import dev.echoes.AshenArchitectEntity;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Marker;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RenderHandEvent;

/** Кат-сцена рёва Архитектора: выход из печи, переход в фазу 2 и в фазу 3. */
public final class ArchitectCinematic {
    private static Marker camera;
    private static CameraType previousType;
    private static int ticks;

    private ArchitectCinematic() {
    }

    public static void tick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) {
            camera = null;
            return;
        }
        if (mc.isPaused()) return;
        AshenArchitectEntity boss = null;
        for (Entity e : mc.level.entitiesForRendering()) {
            if (e instanceof AshenArchitectEntity b && b.isAlive() && b.attackState() == AshenArchitectEntity.STATE_ROAR
                    && b.distanceToSqr(mc.player) < 70 * 70) {
                boss = b;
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
        float t = ticks;
        float front = (boss.yBodyRot) * Mth.DEG_TO_RAD;
        // направление «перед боссом»: (-sin, cos)
        double fx = -Math.sin(front);
        double fz = Math.cos(front);
        float arc = t < 40 ? 0 : (t - 40) * 2.2f * Mth.DEG_TO_RAD;
        double cos = Math.cos(arc);
        double sin = Math.sin(arc);
        double dx = fx * cos - fz * sin;
        double dz = fx * sin + fz * cos;
        float push = Mth.clamp(t / 40.0f, 0, 1);
        float pull = Mth.clamp((t - 40) / 30.0f, 0, 1);
        double dist = t < 40 ? Mth.lerp(push, 17, 9) : Mth.lerp(pull, 9, 15);
        double height = t < 40 ? Mth.lerp(push, 0.4f, 2.0f) : Mth.lerp(pull, 2.0f, 6.5f);
        Vec3 feet = boss.position().add(0, 1.2, 0);
        Vec3 focus = feet.lerp(boss.facePoint(), Mth.clamp(t / 40.0f, 0, 1));
        Vec3 at = boss.position().add(dx * dist, height, dz * dist);
        Vec3 to = focus.subtract(at);
        float yaw = (float) (Mth.atan2(to.z, to.x) * Mth.RAD_TO_DEG) - 90;
        float pitch = (float) -(Mth.atan2(to.y, to.horizontalDistance()) * Mth.RAD_TO_DEG);
        if (fresh) {
            camera.setPos(at);
            camera.setYRot(yaw);
            camera.setXRot(pitch);
        }
        camera.setOldPosAndRot();
        camera.setPos(at);
        camera.setYRot(yaw);
        camera.setXRot(pitch);
        if (ticks == AshenArchitectEntity.ROAR_SLAM) ArchitectCamera.rumble(boss, 1.0f);
        mc.options.setCameraType(CameraType.FIRST_PERSON);
        if (mc.getCameraEntity() != camera) mc.setCameraEntity(camera);
    }

    private static void stop(Minecraft mc) {
        if (camera == null) return;
        camera = null;
        mc.setCameraEntity(mc.player);
        if (previousType != null) mc.options.setCameraType(previousType);
    }

    public static void hideHand(RenderHandEvent event) {
        if (camera != null) event.setCanceled(true);
    }
}
