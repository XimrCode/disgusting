package com.ximr.disgusting.mixin;

import com.ximr.disgusting.utils.NewBlockInterface;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import java.util.HashSet;
import java.util.Set;

@Mixin(Block.class)
public abstract class BlockMixin implements NewBlockInterface {
    @Unique
    private boolean disgusting$isCockroachIn = false;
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
}
