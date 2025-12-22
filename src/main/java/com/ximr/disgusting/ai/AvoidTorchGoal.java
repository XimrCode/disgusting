package com.ximr.disgusting.ai;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.Tag;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LightBlock;
import net.minecraft.world.level.block.TorchBlock;
import net.minecraft.world.phys.Vec3;

public class AvoidTorchGoal extends Goal {
    private final PathfinderMob mob;
    private final int distance;
    private final double speed;
    private final PathNavigation navigation;
    private BlockPos torch;

    public AvoidTorchGoal(PathfinderMob mob, int distance, double speed) {
        this.mob = mob;
        this.distance = distance;
        this.speed = speed;
        this.navigation = mob.getNavigation();
    }

    @Override
    public boolean canUse() {
        this.torch=findTorch(this.distance);
        if(this.torch==null){
            return false;
        }
        Vec3 nextPos= DefaultRandomPos.getPosAway(this.mob,7,7,new Vec3(this.torch.getX(),this.torch.getY(),this.torch.getZ()));
        if(nextPos==null){
            return false;
        }
        this.navigation.moveTo(nextPos.x,nextPos.y,nextPos.z,this.speed);
        return true;
    }

    public BlockPos findTorch(int radius){
        BlockPos centerPos = this.mob.blockPosition();
        Iterable<BlockPos> poss=BlockPos.betweenClosed(centerPos.offset(-radius,-radius,-radius), centerPos.offset(radius,radius,radius));
        for(BlockPos pos : poss){
            if(this.mob.level().getBlockState(pos).is(Blocks.TORCH)){
                return pos.immutable();
            }
        }
        return null;
    }

    @Override
    public boolean canContinueToUse() {
        return !this.navigation.isDone();
    }

    @Override
    public void stop() {
        this.torch=null;
        this.navigation.stop();
    }
}
