package dev.echoes.client;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.echoes.EchoesMod;
import dev.echoes.NpcEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

/** Старец: модель нарисована вручную в Blockbench (tools/bb2java.py превращает .bbmodel в Java). */
public class ElderRenderer extends MobRenderer<NpcEntity, ElderModel> {
    private static final ResourceLocation TEXTURE = EchoesMod.id("textures/entity/elder_bb.png");

    public ElderRenderer(EntityRendererProvider.Context context) {
        super(context, new ElderModel(context.bakeLayer(ElderModel.LAYER)), 0.45f);
    }

    @Override
    public ResourceLocation getTextureLocation(NpcEntity entity) {
        return TEXTURE;
    }

    @Override
    protected boolean shouldShowName(NpcEntity entity) {
        return !NpcRenderer.suppressName && super.shouldShowName(entity);
    }

    @Override
    protected void scale(NpcEntity entity, PoseStack pose, float partialTick) {
        pose.scale(0.88f, 0.88f, 0.88f);
    }
}
