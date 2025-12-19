package com.ximr.disgusting.ai;

import com.ximr.disgusting.entity.CockroachEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

public class AvoidSyncGoal extends Goal {
    private final PathfinderMob mob;
    private final double distance;
    private final double speed;
    private final PathNavigation navigation;
    private CockroachEntity cockroach;
    private Player player;

    public AvoidSyncGoal(PathfinderMob mob, double distance, double speed){
        this.mob=mob;
        this.distance=distance;
        this.speed=speed;
        this.navigation=mob.getNavigation();
        this.setFlags(EnumSet.of(Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        this.cockroach=this.mob.level().getNearestEntity(
                CockroachEntity.class,
                TargetingConditions.forNonCombat(),
                this.mob,
                this.mob.getX(),
                this.mob.getY(),
                this.mob.getZ(),
                this.mob.getBoundingBox().deflate(this.distance)
        );
        if(this.cockroach==null||!this.cockroach.escaping){
            return false;
        }
        this.player = this.mob.level().getNearestPlayer(
                this.mob.getX(),
                this.mob.getY(),
                this.mob.getZ(),
                10d,
                true
        );

        if(this.player==null){
            return false;
        }

        Vec3 nextPos= DefaultRandomPos.getPosAway(this.mob,16,3,this.player.position());

        if(nextPos==null){
            return false;
        }

        this.navigation.moveTo(nextPos.x,nextPos.y,nextPos.z,this.speed);
        return true;
    }
    @Override
    public boolean canContinueToUse(){
        return !this.navigation.isDone()&&this.player!=null;
    }

    @Override
    public void stop() {
        this.cockroach=null;
        this.player=null;
        if(this.mob instanceof CockroachEntity cockroachMob){
            cockroachMob.setGoalCooldown(60);
        }
    }
}
