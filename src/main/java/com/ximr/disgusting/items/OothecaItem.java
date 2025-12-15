package com.ximr.disgusting.items;

import com.ximr.disgusting.utils.NewBlockInterface;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.Tag;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;

public class OothecaItem extends Item {

    public OothecaItem(Properties p_41383_) {
        super(p_41383_);
    }

    @Override
    public InteractionResult useOn(UseOnContext context){
        Level level = context.getLevel();
        if (!level.isClientSide) {
            Player player = context.getPlayer();
            BlockPos pos = context.getClickedPos();
            BlockState blockState = level.getBlockState(pos);
            Block block = blockState.getBlock();
            System.out.println("this block's mixin has loaded");
            if(block instanceof NewBlockInterface) {
                if (blockState.is(BlockTags.PLANKS)) {
                    System.out.println("it's plank!"+((NewBlockInterface) block).disgusting$isCockroachIn(pos));
                    if(!((NewBlockInterface) block).disgusting$isCockroachIn(pos)){
                        ((NewBlockInterface) block).disgusting$insertCockroach(pos);
                        System.out.println("clicked!");
                    }
                }
            }
        }
        return InteractionResult.SUCCESS;
    }
}
