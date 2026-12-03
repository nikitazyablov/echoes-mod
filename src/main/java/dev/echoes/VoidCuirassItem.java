package dev.echoes;

import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import java.util.List;

/** Нагрудник дракона. У него нет прочности, поэтому сломать его нельзя. */
public class VoidCuirassItem extends ArmorItem {
    public VoidCuirassItem(RegistryEntry<ArmorMaterial> material, Settings settings) {
        super(material, Type.CHESTPLATE, settings);
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        tooltip.add(Text.translatable("item.echoes.void_cuirass.legendary").formatted(Formatting.GOLD));
        tooltip.add(Text.translatable("item.echoes.void_cuirass.unbreakable").formatted(Formatting.GRAY));
    }
}
