package com.ximr.disgusting.mixin;

import com.ximr.disgusting.utils.NewBlockInterface;
import net.minecraft.world.level.block.Block;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(Block.class)
public abstract class BlockMixin implements NewBlockInterface {
    @Unique
    private boolean disgusting$isCockroachIn = false;
    @Override
    public boolean disgusting$isCockroachIn() {
        if(disgusting$isCockroachIn) {
            return true;
        }
        return false;
    }
    @Override
    public void disgusting$insertCockroach(){
        System.out.println("cockroach was inserted!");
        disgusting$isCockroachIn=true;
    }
}
