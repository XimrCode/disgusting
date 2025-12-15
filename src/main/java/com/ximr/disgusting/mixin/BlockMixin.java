package com.ximr.disgusting.mixin;

import com.ximr.disgusting.utils.NewBlockInterface;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.HashSet;
import java.util.Set;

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
        System.out.println("cockroach was inserted!");
        disgusting$infestedBlockPos.add(pos.asLong());
    }
    @Inject(method = "playerDestroy", at=@At("TAIL"))
    public void playerDestroy(Level p_49827_, Player p_49828_, BlockPos p_49829_, BlockState p_49830_, BlockEntity p_49831_, ItemStack p_49832_, CallbackInfo ci){
        if(!p_49827_.isClientSide){
            if(disgusting$isCockroachIn(p_49829_)){
                disgusting$infestedBlockPos.remove(p_49829_.asLong());
            }
            //here's cockroach summon event code
        }
    }
}
