package com.ximr.disgusting.mixin;

import com.ximr.disgusting.Disgusting;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.fml.common.Mod;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(Block.class)
public abstract class BlockMixin implements NewBlockInterface{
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
        disgusting$isCockroachIn=true;
    }
}
