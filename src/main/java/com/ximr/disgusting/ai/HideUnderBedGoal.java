package com.ximr.disgusting.ai;

import com.ximr.disgusting.CockroachInfestation;
import com.ximr.disgusting.provider.CockroachInfestationProvider;
import com.ximr.disgusting.utils.GoalUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.Vec3;

public class HideUnderBedGoal extends Goal {
    private final PathfinderMob mob;
    private final Level level;
    private final int distance;
    private final double speed;
    private final PathNavigation navigation;
    private BlockPos bedPos =null;
    private BlockEntity bedBlock=null;
    private Boolean flag;

    public HideUnderBedGoal(PathfinderMob mob, Level level, int distance, double speed) {
        this.mob = mob;
        this.level = level;
        this.distance = distance;
        this.speed = speed;
        this.navigation = mob.getNavigation();
    }

    @Override
    public boolean canUse() {
        flag=false;
        this.bedPos = GoalUtils.findBlock(this.mob,this.distance, Blocks.WHITE_BED);
        if(this.bedPos ==null){
            return false;
        }
        this.bedBlock=level.getBlockEntity(this.bedPos);
        if(this.bedBlock==null){
            return false;
        }
        this.bedBlock.getCapability(CockroachInfestationProvider.COCKROACH_IMFESTATION_CAPABILITY).ifPresent(infestation -> {
            if(infestation.getCockroachInfestation() >= infestation.getMaxCockroachInfestation()){
                flag=true;
            }
        });
        if(flag==true){
            return false;
        }
        Vec3 nextPos= DefaultRandomPos.getPosTowards(this.mob,this.distance,this.distance, new Vec3(this.bedPos.getX(),this.bedPos.getY(),this.bedPos.getZ()),Math.PI/3);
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
        this.bedPos =null;
        this.navigation.stop();
    }
}
