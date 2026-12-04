package dev.echoes.client;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.echoes.EchoPlatform;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.InventoryMenu;

public class EchoPlatformRenderer extends EntityRenderer<EchoPlatform> {
    private final BlockRenderDispatcher blocks;

    public EchoPlatformRenderer(EntityRendererProvider.Context context) {
        super(context);
        blocks = context.getBlockRenderDispatcher();
    }

    @Override
    public void render(EchoPlatform platform, float yaw, float partialTick, PoseStack matrices,
                       MultiBufferSource buffers, int light) {
        for (EchoPlatform.Piece piece : platform.pieces()) {
            matrices.pushPose();
            matrices.translate(piece.x() - 0.5, piece.y(), piece.z() - 0.5);
            blocks.renderSingleBlock(piece.state(), matrices, buffers, light, OverlayTexture.NO_OVERLAY);
            matrices.popPose();
        }
    }

    @Override
    protected int getBlockLightLevel(EchoPlatform platform, BlockPos pos) {
        return 10;
    }

    @Override
    public ResourceLocation getTextureLocation(EchoPlatform platform) {
        return InventoryMenu.BLOCK_ATLAS;
    }
}
