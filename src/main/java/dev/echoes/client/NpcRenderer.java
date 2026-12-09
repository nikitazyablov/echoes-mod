package dev.echoes.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.echoes.EchoesMod;
import dev.echoes.NpcEntity;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

import java.util.HashMap;
import java.util.Map;

/** Рисует всех NPC одной моделью: персонажи различаются текстурой и видимыми деталями. */
public class NpcRenderer extends MobRenderer<NpcEntity, NpcModel> {
    private static final Map<String, ResourceLocation> TEXTURES = new HashMap<>();
    private static final Map<String, RenderType> GLOWS = new HashMap<>();

    private static ResourceLocation texture(String variant) {
        return TEXTURES.computeIfAbsent(variant, v -> EchoesMod.id("textures/entity/npc_" + v + ".png"));
    }

    private static RenderType glow(String variant) {
        return GLOWS.computeIfAbsent(variant,
                v -> RenderType.eyes(EchoesMod.id("textures/entity/npc_" + v + "_glow.png")));
    }

    /** Включается на время рисования портрета в окне диалога, чтобы над головой не висела табличка с именем. */
    public static boolean suppressName = false;
    /** Стройный силуэт: узкие плечи, вытянутый рост. */
    public static final float SLIM_X = 0.86f, SLIM_Y = 1.06f, SLIM_Z = 0.9f;

    @Override
    protected boolean shouldShowName(NpcEntity entity) {
        return !suppressName && super.shouldShowName(entity);
    }

    public NpcRenderer(EntityRendererProvider.Context context) {
        super(context, new NpcModel(context.bakeLayer(NpcModel.LAYER)), 0.45f);
        addLayer(new GlowLayer(this));
    }

    @Override
    public ResourceLocation getTextureLocation(NpcEntity entity) {
        return texture(entity.skin());
    }

    /** Размер как у игрока (0.9375), кузнец чуть шире и крупнее. */
    @Override
    protected void scale(NpcEntity entity, PoseStack pose, float partialTick) {
        float s = ("smith".equals(entity.variant()) ? 1.04f : "builder".equals(entity.variant()) ? 0.98f : 0.9375f) / NpcModel.RES;
        pose.scale(s * SLIM_X, s * SLIM_Y, s * SLIM_Z);
        // модель нарисована в RES раз крупнее: опускаем ноги на землю (ModelPart делит на 16, ниже ещё идёт -1.501)
        pose.translate(0.0f, -1.5f * (NpcModel.RES - 1), 0.0f);
    }

    /** Светящиеся детали (посох, руны, горячий металл) поверх основной модели. */
    private static final class GlowLayer extends RenderLayer<NpcEntity, NpcModel> {
        GlowLayer(RenderLayerParent<NpcEntity, NpcModel> parent) {
            super(parent);
        }

        @Override
        public void render(PoseStack pose, MultiBufferSource buffer, int light, NpcEntity entity, float limbSwing,
                           float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw,
                           float headPitch) {
            if (entity.isInvisible()) return;
            VertexConsumer vc = buffer.getBuffer(glow(entity.skin()));
            getParentModel().root().render(pose, vc, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY);
        }
    }
}
