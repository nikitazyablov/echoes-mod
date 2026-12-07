package dev.echoes.client;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.echoes.EchoesMod;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;

/** Объёмные рога, гребень, бровь и светящиеся глаза поверх шлема Архитектора. Текстуру рисует tools/gen_helm.py. */
public class ArchitectHelmFeature extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
    private static final ResourceLocation TEXTURE = EchoesMod.id("textures/entity/architect_helm.png");
    private static final int FULL_BRIGHT = 0xF000F0;
    private final ModelPart solid;
    private final ModelPart glow;

    public ArchitectHelmFeature(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> context) {
        super(context);
        MeshDefinition data = new MeshDefinition();
        PartDefinition root = data.getRoot();
        PartDefinition s = root.addOrReplaceChild("solid", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition g = root.addOrReplaceChild("glow", CubeListBuilder.create(), PartPose.ZERO);
        // зоны текстуры: железо (0,0), рог/латунь (32,0), свечение (0,16)
        final int IX = 0, IY = 0, BX = 32, BY = 0, GX = 0, GY = 16;
        for (int side = -1; side <= 1; side += 2) {
            float x = side * 4.3f;
            // рог: три сегмента, загибается наружу и вверх, потом вперёд
            s.addOrReplaceChild("h1_" + side, CubeListBuilder.create().texOffs(BX, BY).addBox(-1.5f, -3f, -1.5f, 3, 3, 3),
                    PartPose.offsetAndRotation(x, -6f, 0f, 0f, 0f, side * 0.7f));
            s.addOrReplaceChild("h2_" + side, CubeListBuilder.create().texOffs(BX, BY).addBox(-1f, -3f, -1f, 2, 3, 2),
                    PartPose.offsetAndRotation(side * 6.6f, -8.4f, 0f, 0f, 0f, side * 0.25f));
            s.addOrReplaceChild("h3_" + side, CubeListBuilder.create().texOffs(BX, BY).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                    PartPose.offsetAndRotation(side * 7.1f, -11.2f, 0f, -0.35f, 0f, -side * 0.35f));
            // наплыв у основания рога
            s.addOrReplaceChild("ring_" + side, CubeListBuilder.create().texOffs(BX, BY).addBox(-1f, -1f, -2f, 2, 2, 4),
                    PartPose.offset(side * 4.4f, -6.5f, 0f));
            // щёчная пластина
            s.addOrReplaceChild("cheek_" + side, CubeListBuilder.create().texOffs(IX, IY).addBox(-0.5f, 0f, -3f, 1, 3, 3),
                    PartPose.offset(side * 4.5f, -3f, -1f));
            // глаз
            g.addOrReplaceChild("eye_" + side, CubeListBuilder.create().texOffs(GX, GY).addBox(-1f, -0.5f, -0.3f, 2, 1, 1),
                    PartPose.offset(side * 2.0f, -3.4f, -4.4f));
        }
        // бровь-козырёк и гребень
        s.addOrReplaceChild("brow", CubeListBuilder.create().texOffs(IX, IY).addBox(-4.5f, -1f, -1f, 9, 1, 2),
                PartPose.offset(0f, -4.6f, -4.1f));
        s.addOrReplaceChild("nose", CubeListBuilder.create().texOffs(IX, IY).addBox(-0.5f, 0f, -0.5f, 1, 3, 1),
                PartPose.offset(0f, -4.2f, -4.4f));
        for (int i = 0; i < 4; i++) {
            s.addOrReplaceChild("crest" + i, CubeListBuilder.create().texOffs(IX, IY).addBox(-0.5f, -2f - (i == 1 || i == 2 ? 1 : 0), -0.75f, 1, 2 + (i == 1 || i == 2 ? 1 : 0), 1.5f),
                    PartPose.offset(0f, -8f, -3f + i * 2.2f));
        }
        g.addOrReplaceChild("gem", CubeListBuilder.create().texOffs(GX, GY).addBox(-0.75f, -0.75f, -0.4f, 1.5f, 1.5f, 1),
                PartPose.offset(0f, -6.6f, -4.5f));
        ModelPart model = LayerDefinition.create(data, 64, 32).bakeRoot();
        solid = model.getChild("solid");
        glow = model.getChild("glow");
    }

    @Override
    public void render(PoseStack matrices, MultiBufferSource consumers, int light,
                       AbstractClientPlayer player, float limbAngle, float limbDistance, float tickDelta,
                       float time, float headYaw, float headPitch) {
        if (player.isInvisible() || !player.getItemBySlot(EquipmentSlot.HEAD).is(EchoesMod.ARCHITECT_HELM.get())) return;
        var consumer = consumers.getBuffer(RenderType.entityCutoutNoCull(TEXTURE));
        matrices.pushPose();
        getParentModel().head.translateAndRotate(matrices);
        solid.render(matrices, consumer, light, OverlayTexture.NO_OVERLAY);
        glow.render(matrices, consumer, FULL_BRIGHT, OverlayTexture.NO_OVERLAY);
        matrices.popPose();
    }
}
