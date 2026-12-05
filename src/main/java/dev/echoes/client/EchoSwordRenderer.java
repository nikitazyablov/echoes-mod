package dev.echoes.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.echoes.EchoesMod;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

/** Эхо-клинок: неподвижное тело и четыре осколка, которые парят вокруг лезвия. */
public class EchoSwordRenderer extends BlockEntityWithoutLevelRenderer {
    public static final ModelResourceLocation BODY = model("echo_sword_body");
    public static final ModelResourceLocation[] SHARDS = {
            model("echo_sword_shard0"), model("echo_sword_shard1"),
            model("echo_sword_shard2"), model("echo_sword_shard3")};

    private static ModelResourceLocation model(String name) {
        return ModelResourceLocation.standalone(ResourceLocation.fromNamespaceAndPath(EchoesMod.ID, "item/" + name));
    }

    public EchoSwordRenderer() {
        super(Minecraft.getInstance().getBlockEntityRenderDispatcher(), Minecraft.getInstance().getEntityModels());
    }

    @Override
    public void renderByItem(ItemStack stack, ItemDisplayContext context, PoseStack pose,
                             MultiBufferSource buffers, int light, int overlay) {
        VertexConsumer buffer = ItemRenderer.getFoilBufferDirect(
                buffers, Sheets.translucentCullBlockSheet(), true, stack.hasFoil());
        draw(BODY, stack, pose, buffer, light, overlay);
        // период 2.4 с, как у анимации текстуры (24 кадра по 2 тика)
        double time = (Util.getMillis() % 2400L) / 2400.0;
        for (int i = 0; i < SHARDS.length; i++) {
            double bob = Math.sin(2 * Math.PI * (time + i * 0.27)) * 0.9 / 16.0;
            pose.pushPose();
            pose.translate(0.0, bob, 0.0);
            draw(SHARDS[i], stack, pose, buffer, light, overlay);
            pose.popPose();
        }
    }

    private static void draw(ModelResourceLocation id, ItemStack stack, PoseStack pose,
                             VertexConsumer buffer, int light, int overlay) {
        Minecraft client = Minecraft.getInstance();
        client.getItemRenderer().renderModelLists(
                client.getModelManager().getModel(id), stack, light, overlay, pose, buffer);
    }
}
