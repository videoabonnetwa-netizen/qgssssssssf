package com.gilla;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

/** Clic droit avec la carte d'acces : la porte disparait (la carte est consommee). */
public class LockedDoorBlock extends Block {
    public LockedDoorBlock(BlockBehaviour.Properties props) {
        super(props);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
                                          Player player, InteractionHand hand, BlockHitResult hit) {
        if (stack.is(ModItems.KEYCARD)) {
            if (!level.isClientSide()) {
                stack.shrink(1);
                level.destroyBlock(pos, false);
            }
            return InteractionResult.SUCCESS;
        }
        if (!level.isClientSide()) {
            player.displayClientMessage(Component.literal("Verrouille. Il faut une carte d'acces."), true);
        }
        return InteractionResult.SUCCESS;
    }
}
