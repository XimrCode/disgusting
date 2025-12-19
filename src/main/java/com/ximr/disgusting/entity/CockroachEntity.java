package com.ximr.disgusting.entity;

import com.ximr.disgusting.ai.AvoidPlayerGoal;
import com.ximr.disgusting.ai.AvoidSyncGoal;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageSources;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.navigation.WallClimberNavigation;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

public class CockroachEntity extends PathfinderMob {
    public boolean escaping=false;
    public final AnimationState idleAnimationState=new AnimationState();
    public final AnimationState walkingAnimationState=new AnimationState();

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
        this.goalSelector.addGoal(2,new AvoidSyncGoal(this,10d,1.6d));
        this.goalSelector.addGoal(3,new RandomStrollGoal(this,0.8d));
    }

    @Override
    public void push(@NotNull Entity p_21294_) {}

    @Override
    protected void doPush(@NotNull Entity p_20971_) {}

    @Override
    public void tick() {
        super.tick();
        boolean isMoving=this.getDeltaMovement().horizontalDistanceSqr()>0.001d;
        if(isMoving){
            this.idleAnimationState.stop();
            this.walkingAnimationState.startIfStopped(this.tickCount);
        }else{
            this.idleAnimationState.startIfStopped(this.tickCount);
            this.walkingAnimationState.stop();
        }
    }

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
