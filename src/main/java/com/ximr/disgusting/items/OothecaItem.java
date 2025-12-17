package com.ximr.disgusting.items;

import com.ximr.disgusting.utils.NewBlockInterface;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

public class OothecaItem extends Item {

    public OothecaItem(Properties p_41383_) {
        super(p_41383_);
    }

    @Override
    public @NotNull InteractionResult useOn(UseOnContext context){
        Level level = context.getLevel();
        if (!level.isClientSide) {
            Player player = context.getPlayer();
            BlockPos pos = context.getClickedPos();
            BlockState blockState = level.getBlockState(pos);
            Block block = blockState.getBlock();
            if(block instanceof NewBlockInterface) {
                if (blockState.is(BlockTags.PLANKS)) {
                    if(!((NewBlockInterface) block).disgusting$isCockroachIn(pos)){
                        ((NewBlockInterface) block).disgusting$insertCockroach(pos);
                    }
                    return InteractionResult.SUCCESS;
                }
            }
        }
        return InteractionResult.FAIL;
    }
}
