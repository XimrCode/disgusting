package com.ximr.disgusting.utils;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import javax.swing.text.html.parser.Entity;

public class GoalUtils {
    public static BlockPos findBlock(PathfinderMob mob, int radius, Block targetBlock){
        BlockPos centerPos = mob.blockPosition();
        Iterable<BlockPos> poss=BlockPos.betweenClosed(centerPos.offset(-radius,-radius,-radius), centerPos.offset(radius,radius,radius));
        for(BlockPos pos : poss){
            if(mob.level().getBlockState(pos).is(targetBlock)){
                return pos.immutable();
            }
        }
        return null;
    }
}
