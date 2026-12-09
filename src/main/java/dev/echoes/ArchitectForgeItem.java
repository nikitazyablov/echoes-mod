package dev.echoes;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;

/** Ставит кузницу великана целиком (5x4x3); перед смотрит на игрока. */
public class ArchitectForgeItem extends Item {
    public ArchitectForgeItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        var level = context.getLevel();
        BlockPos at = level.getBlockState(context.getClickedPos()).canBeReplaced() ? context.getClickedPos()
                : context.getClickedPos().relative(context.getClickedFace());
        var facing = context.getHorizontalDirection().getOpposite();
        if (!ArchitectForgeBlock.canForm(level, at, facing)) {
            if (context.getPlayer() != null) {
                context.getPlayer().displayClientMessage(Component.literal("Не хватает места: кузнице нужно 5 x 4 x 3 блока."), true);
            }
            return InteractionResult.FAIL;
        }
        if (!level.isClientSide) {
            ArchitectForgeBlock.form(level, at, facing);
            if (context.getPlayer() == null || !context.getPlayer().getAbilities().instabuild) context.getItemInHand().shrink(1);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
