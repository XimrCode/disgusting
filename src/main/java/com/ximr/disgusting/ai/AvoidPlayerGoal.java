package com.ximr.disgusting.ai;

import com.ximr.disgusting.entity.CockroachEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

public class AvoidPlayerGoal extends Goal {

    private final CockroachEntity mob;
    private final float distance;
    private final double speed;
    private final PathNavigation navigation;
    private Player player;

    public AvoidPlayerGoal(CockroachEntity mob, float distance, double speed){
        this.mob=mob;
        this.distance=distance;
        this.speed=speed;
        this.navigation=mob.getNavigation();
        this.setFlags(EnumSet.of(Flag.MOVE,Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        if(this.mob.level().getRawBrightness(this.mob.getOnPos().above(), this.mob.level().getSkyDarken())<=4){
            return false;
        }
        this.player=this.mob.level().getNearestPlayer(
                this.mob.getX(),
                this.mob.getY(),
                this.mob.getZ(),
                this.distance,
                true
        );
        if(this.player==null)return false;

        Vec3 nextPos= DefaultRandomPos.getPosAway(this.mob,16,7,this.player.position());

        if(nextPos==null){
            nextPos=DefaultRandomPos.getPos(this.mob,10,7);
            if(nextPos==null)return false;
        }

        this.navigation.moveTo(nextPos.x,nextPos.y,nextPos.z,this.speed);
        return true;
    }

    //needs reworked
    @Override
    public void tick() {
        if(this.player==null)return;
        this.mob.getLookControl().setLookAt(this.player,30f,30f);
        if(this.mob.getDeltaMovement().lengthSqr()<0.001d){
            Vec3 nextPos= DefaultRandomPos.getPosAway(this.mob,16,3,this.player.position());
            if(nextPos==null){
                nextPos=DefaultRandomPos.getPos(this.mob,10,3);
                if(nextPos==null)return;
            }
            this.navigation.moveTo(nextPos.x,nextPos.y,nextPos.z,this.speed);
        }
    }

    @Override
    public void start() {
        super.start();
        this.mob.escaping=true;
    }

    @Override
    public boolean canContinueToUse(){
        return !this.navigation.isDone()&&this.player!=null;
    }

    @Override
    public void stop() {
        this.player=null;
        this.navigation.stop();
        this.mob.escaping=false;
        this.mob.setGoalCooldown(60);
    }
}
