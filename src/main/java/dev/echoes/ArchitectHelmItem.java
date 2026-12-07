package dev.echoes;

import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

/** Шлем Пепельного Архитектора: пока он на голове, огонь и лава не страшны. */
public class ArchitectHelmItem extends ArmorItem {
    public ArchitectHelmItem(Holder<ArmorMaterial> material, Properties settings) {
        super(material, Type.HELMET, settings);
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slot, boolean selected) {
        if (level.isClientSide || !(entity instanceof Player player)) return;
        if (player.getItemBySlot(EquipmentSlot.HEAD) == stack && player.tickCount % 20 == 0) {
            player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 60, 0, true, false, true));
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag type) {
        tooltip.add(Component.translatable("item.echoes.ashen_architect_helmet.legendary").withStyle(ChatFormatting.GOLD));
        tooltip.add(Component.translatable("item.echoes.ashen_architect_helmet.fire").withStyle(ChatFormatting.GRAY));
    }
}
