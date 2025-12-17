package com.ximr.disgusting.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.util.GoalUtils;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class CockroachEntity extends PathfinderMob {
    public CockroachEntity(EntityType<? extends PathfinderMob> p_27557_, Level p_27558_) {
        super(p_27557_, p_27558_);
    }
    public static AttributeSupplier.Builder attribute(){
        return PathfinderMob.createMobAttributes().add(Attributes.MAX_HEALTH,0.5).add(Attributes.MOVEMENT_SPEED,0.3).add(Attributes.ARMOR_TOUGHNESS,500);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1,new AvoidEntityGoal<>(this,Player.class,1.0f,1.5d,2.0d));
        this.goalSelector.addGoal(2,new RandomStrollGoal(this,0.6d));
    }
}
