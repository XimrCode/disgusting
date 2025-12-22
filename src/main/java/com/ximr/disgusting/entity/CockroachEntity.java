package com.ximr.disgusting.entity;

import com.ximr.disgusting.ai.AvoidPlayerGoal;
import com.ximr.disgusting.ai.AvoidSyncGoal;
import com.ximr.disgusting.ai.AvoidTorchGoal;
import com.ximr.disgusting.ai.CockroachRandomStrollGoal;
import com.ximr.disgusting.utils.GoalUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.NotNull;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class CockroachEntity extends PathfinderMob {
    public boolean escaping=false;
    public final AnimationState idleAnimationState=new AnimationState();
    public final AnimationState walkingAnimationState=new AnimationState();
    public int goalCooldown=0;
    private BlockPos bedPos;

    //public static final EntityDataAccessor<Boolean> isClimbing= SynchedEntityData.defineId(CockroachEntity.class, EntityDataSerializers.BOOLEAN);

    public CockroachEntity(EntityType<? extends PathfinderMob> p_27557_, Level p_27558_) {
        super(p_27557_, p_27558_);

    }

    public static AttributeSupplier.Builder attribute(){
        return PathfinderMob.createMobAttributes().add(Attributes.MAX_HEALTH,0.5f).add(Attributes.MOVEMENT_SPEED,0.3f).add(Attributes.ARMOR_TOUGHNESS,0.5f);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1,new AvoidPlayerGoal(this,3f,1.8d));
        this.goalSelector.addGoal(2,new AvoidTorchGoal(this,5,1.6d));
        this.goalSelector.addGoal(3,new AvoidSyncGoal(this,10d,1.6d));
        this.goalSelector.addGoal(4,new CockroachRandomStrollGoal(this,0.8d));
    }

    @Override
    public void push(@NotNull Entity p_21294_) {}

    @Override
    protected void doPush(@NotNull Entity p_20971_) {}

    @Override
    public void tick() {
        super.tick();
        boolean isMoving=this.getDeltaMovement().horizontalDistanceSqr()>0.001d;
        if(level().isClientSide) {
            if (isMoving) {
                this.idleAnimationState.stop();
                this.walkingAnimationState.startIfStopped(this.tickCount);
            } else {
                this.idleAnimationState.startIfStopped(this.tickCount);
                this.walkingAnimationState.stop();
            }
        }
        if(!level().isClientSide) {
            if (this.goalCooldown > 0) {
                this.goalCooldown--;
            }
        }
    }

    //unused
//    public void jitterMovement(){
//        double jitter=0.1d;
//        double jitterX=jitter* ThreadLocalRandom.current().nextDouble(-1.9d,2);
//        double jitterZ=jitter* ThreadLocalRandom.current().nextDouble(-1.9d,2);
//        this.setDeltaMovement(jitterX,0,jitterZ);
//    }

    @Override
    public boolean isInvulnerableTo(DamageSource p_20122_) {
        if(p_20122_.is(DamageTypes.DROWN)){
            return true;
        }
        if(p_20122_.is(DamageTypes.FALL)){
            return true;
        }
        if(p_20122_.is(DamageTypes.IN_WALL)){
            return true;
        }
        if(p_20122_.is(DamageTypes.CRAMMING)){
            return true;
        }
        return super.isInvulnerableTo(p_20122_);
    }
    public void setGoalCooldown(int timer){
        this.goalCooldown=timer;
    }
    public boolean checkGoalCooldown(){
        return this.goalCooldown > 0;
    }

    //    disabled wall-climbing code
//    @Override
//    protected void defineSynchedData() {
//        super.defineSynchedData();
//        this.entityData.define(isClimbing,false);
//    }
//
//    @Override
//    public void tick() {
//        super.tick();
//        if(!this.level().isClientSide){
//            this.climbing(this.horizontalCollision);
//        }
//        if(this.isClimbing()&&this.horizontalCollision){
//            Vec3 motion=this.getDeltaMovement();
//            this.setDeltaMovement(motion.x,0.4d,motion.y);
//        }
//    }
//
//    @Override
//    protected @NotNull PathNavigation createNavigation(@NotNull Level p_21480_) {
//        return new WallClimberNavigation(this,level());
//    }
//
//    public boolean isClimbing(){
//        return this.entityData.get(isClimbing);
//    }
//    public void climbing(boolean bool){
//        this.entityData.set(isClimbing,bool);
//    }
//    @Override
//    public boolean onClimbable() {
//        return this.isClimbing();
//    }
}
