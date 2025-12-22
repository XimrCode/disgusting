package com.ximr.disgusting.ai;

import com.ximr.disgusting.utils.GoalUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

public class HideUnderBedGoal extends Goal {
    private final PathfinderMob mob;
    private final int distance;
    private final double speed;
    private final PathNavigation navigation;
    private BlockPos bed;

    public HideUnderBedGoal(PathfinderMob mob, int distance, double speed) {
        this.mob = mob;
        this.distance = distance;
        this.speed = speed;
        this.navigation = mob.getNavigation();
    }

    @Override
    public boolean canUse() {
        this.bed= GoalUtils.findBlock(this.mob,this.distance, Blocks.WHITE_BED);
        if(this.bed==null){
            return false;
        }
        Vec3 nextPos= DefaultRandomPos.getPosTowards(this.mob,this.distance,this.distance, new Vec3(this.bed.getX(),this.bed.getY(),this.bed.getZ()),3d);
        if(nextPos==null){
            return false;
        }
        this.navigation.moveTo(nextPos.x,nextPos.y,nextPos.z,this.speed);
        return true;
    }
    @Override
    public boolean canContinueToUse() {
        return !this.navigation.isDone();
    }

    @Override
    public void stop() {
        this.bed=null;
        this.navigation.stop();
    }
}
