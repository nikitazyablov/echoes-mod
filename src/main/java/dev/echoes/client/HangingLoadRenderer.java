package dev.echoes.client;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.echoes.HangingLoad;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.level.block.Blocks;

/** Лебёдка на земле, цепь вверх и огромная наковальня на её конце. */
public class HangingLoadRenderer extends EntityRenderer<HangingLoad> {
    private final BlockRenderDispatcher blocks;

    public HangingLoadRenderer(EntityRendererProvider.Context context) {
        super(context);
        blocks = context.getBlockRenderDispatcher();
        shadowRadius = 0;
    }

    @Override
    public void render(HangingLoad load, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light) {
        int bright = LightTexture.pack(13, 13);
        float bottom = HangingLoad.HEIGHT - load.drop(partialTick);

        pose.pushPose();
        pose.translate(-0.5, 0, -0.5);
        blocks.renderSingleBlock(Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState(), pose, buffers, bright, OverlayTexture.NO_OVERLAY);
        pose.popPose();

        if (load.isHanging()) {
            for (int y = 1; y < bottom; y++) {
                pose.pushPose();
                pose.translate(-0.5, y, -0.5);
                blocks.renderSingleBlock(Blocks.CHAIN.defaultBlockState(), pose, buffers, bright, OverlayTexture.NO_OVERLAY);
                pose.popPose();
            }
        }

        pose.pushPose();
        pose.translate(0, bottom, 0);
        pose.scale(3.2f, 3.2f, 3.2f);
        pose.translate(-0.5, 0, -0.5);
        blocks.renderSingleBlock(Blocks.ANVIL.defaultBlockState(), pose, buffers, bright, OverlayTexture.NO_OVERLAY);
        pose.popPose();
    }

    @Override
    public ResourceLocation getTextureLocation(HangingLoad load) {
        return InventoryMenu.BLOCK_ATLAS;
    }
}
