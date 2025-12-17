package com.ximr.disgusting.mixin;

import com.ximr.disgusting.Disgusting;
import com.ximr.disgusting.entity.CockroachEntity;
import com.ximr.disgusting.utils.NewBlockInterface;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;

@Mixin(Block.class)
public abstract class BlockMixin implements NewBlockInterface {
    @Unique
    private Set<Long> disgusting$infestedBlockPos =new HashSet<>();

    @Override
    public boolean disgusting$isCockroachIn(BlockPos pos) {
        return disgusting$infestedBlockPos.contains(pos.asLong());
    }
    @Override
    public void disgusting$insertCockroach(BlockPos pos){
        System.out.println("CockroachModel was inserted!");
        disgusting$infestedBlockPos.add(pos.asLong());
    }
    @Inject(method = "playerDestroy", at=@At("TAIL"))
    public void playerDestroy(Level p_49827_, Player p_49828_, BlockPos p_49829_, BlockState p_49830_, BlockEntity p_49831_, ItemStack p_49832_, CallbackInfo ci){
        if(!p_49827_.isClientSide){
            if(remove(p_49829_)) {
                int rand= ThreadLocalRandom.current().nextInt(1,4);
                CockroachEntity cockroach = Disgusting.COCKROACH.get().create(p_49827_);
                if(cockroach!=null) {
                    Vec3 vec = p_49829_.getCenter().add(0d,-0.5d,0d);
                    cockroach.moveTo(vec);
                    for(int i=0;i<rand;i++) {
                        p_49827_.addFreshEntity(cockroach);
                    }
                }
            }
        }
    }
    @Inject(method="wasExploded", at=@At("TAIL"))
    public void wasExploded(Level p_49844_, BlockPos p_49845_, Explosion p_49846_, CallbackInfo ci){
        if(!p_49844_.isClientSide){
            remove(p_49845_);
        }
    }

    private boolean remove(BlockPos pos){
        if(disgusting$isCockroachIn(pos)){
            disgusting$infestedBlockPos.remove(pos.asLong());
            return true;
        }
        return false;
    }
}
