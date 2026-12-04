package dev.echoes;

import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

/** Нагрудник дракона. У него нет прочности, поэтому сломать его нельзя. */
public class VoidCuirassItem extends ArmorItem {
    public VoidCuirassItem(Holder<ArmorMaterial> material, Properties settings) {
        super(material, Type.CHESTPLATE, settings);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag type) {
        tooltip.add(Component.translatable("item.echoes.void_cuirass.legendary").withStyle(ChatFormatting.GOLD));
        tooltip.add(Component.translatable("item.echoes.void_cuirass.unbreakable").withStyle(ChatFormatting.GRAY));
    }
}
