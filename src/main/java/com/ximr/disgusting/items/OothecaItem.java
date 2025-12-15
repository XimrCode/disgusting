package com.ximr.disgusting.items;

import com.ximr.disgusting.NewBlockInterface;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;

public class OothecaItem extends Item {

    public OothecaItem(Properties p_41383_) {
        super(p_41383_);
    }
    public InteractionResult UseOn(UseOnContext context){
        System.out.println("clicked!");
        Player player = context.getPlayer();
        Level level = context.getLevel();
        if(!level.isClientSide){
            BlockPos pos = context.getClickedPos();
            BlockState block = level.getBlockState(pos);
            if(block.getSoundType().equals(SoundType.WOOD) && !((NewBlockInterface)block).disgusting$isCockroachIn()){
              ((NewBlockInterface)block).disgusting$insertCockroach();

            }
        }
        return InteractionResult.FAIL;
    }
}
