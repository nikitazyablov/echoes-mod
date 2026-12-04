package dev.echoes.client;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;

/** Все пиксельные партиклы мода: искры, пламя ярости, руны, осколки и метки на полу. */
public class EchoParticle extends TextureSheetParticle {
    public enum Style { SPARK, FLAME, RUNE, SHARD, MARK }

    private final SpriteSet sprites;
    private final Style style;

    private EchoParticle(ClientLevel level, double x, double y, double z, double dx, double dy, double dz,
                         SpriteSet sprites, Style style) {
        super(level, x, y, z);
        this.sprites = sprites;
        this.style = style;
        hasPhysics = false;
        friction = 0.9f;
        xd = dx;
        yd = dy;
        zd = dz;
        switch (style) {
            case SPARK -> {
                lifetime = 10 + random.nextInt(8);
                quadSize = 0.11f + random.nextFloat() * 0.07f;
                yd += 0.008;
            }
            case FLAME -> {
                lifetime = 10 + random.nextInt(7);
                quadSize = 0.14f + random.nextFloat() * 0.08f;
                yd += 0.035;
            }
            case RUNE -> {
                lifetime = 14 + random.nextInt(9);
                quadSize = 0.10f + random.nextFloat() * 0.05f;
                yd += 0.015;
            }
            case SHARD -> {
                lifetime = 20 + random.nextInt(16);
                quadSize = 0.12f + random.nextFloat() * 0.12f;
                hasPhysics = true;
                gravity = 1.0f;
                friction = 0.96f;
                xd = dx + (random.nextDouble() - 0.5) * 0.35;
                yd = dy + 0.15 + random.nextDouble() * 0.3;
                zd = dz + (random.nextDouble() - 0.5) * 0.35;
                roll = oRoll = random.nextFloat() * Mth.TWO_PI;
            }
            case MARK -> {
                lifetime = 6;
                quadSize = 0.55f;
                xd = yd = zd = 0;
                // поворот зависит от места, чтобы трещины не повторялись и не мигали
                roll = oRoll = (((int) Math.floor(x * 3) * 7 + (int) Math.floor(z * 3) * 13) & 7) * Mth.HALF_PI / 2;
            }
        }
        if (style == Style.SHARD) {
            pickSprite(sprites);   // форма осколка выбирается один раз
        } else {
            setSpriteFromAge(sprites);
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (removed) return;
        if (style != Style.SHARD) setSpriteFromAge(sprites);
        if (style == Style.SHARD) {
            oRoll = roll;
            if (!onGround) roll += 0.35f;
        }
    }

    @Override
    public SingleQuadParticle.FacingCameraMode getFacingCameraMode() {
        // метка лежит на полу, остальное смотрит в камеру
        return style == Style.MARK ? (rotation, camera, partialTick) -> rotation.rotationX(-Mth.HALF_PI)
                : super.getFacingCameraMode();
    }

    @Override
    protected int getLightColor(float partialTick) {
        return LightTexture.FULL_BRIGHT;
    }

    @Override
    public ParticleRenderType getRenderType() {
        return style == Style.RUNE || style == Style.MARK
                ? ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT : ParticleRenderType.PARTICLE_SHEET_OPAQUE;
    }

    public static ParticleProvider<SimpleParticleType> provider(SpriteSet sprites, Style style) {
        return (type, level, x, y, z, dx, dy, dz) -> new EchoParticle(level, x, y, z, dx, dy, dz, sprites, style);
    }
}
