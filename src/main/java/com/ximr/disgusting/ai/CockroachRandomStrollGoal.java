package com.ximr.disgusting.ai;

import com.ximr.disgusting.entity.CockroachEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;

public class CockroachRandomStrollGoal extends RandomStrollGoal {
    public CockroachRandomStrollGoal(PathfinderMob p_25734_, double p_25735_) {
        super(p_25734_, p_25735_);
    }

    @Override
    public boolean canUse() {
        if(this.mob instanceof CockroachEntity cockroach) {
            if(cockroach.checkGoalCooldown()){
                return false;
            }
        }
        return super.canUse();
    }

    @Override
    public boolean canContinueToUse() {
        return super.canContinueToUse();
    }
}
