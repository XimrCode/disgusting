package com.ximr.disgusting.provider;

import com.ximr.disgusting.CockroachInfestation;
import com.ximr.disgusting.utils.ICockroachInfestation;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraftforge.common.util.LazyOptional;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class CockroachInfestationProvider implements ICapabilityProvider, INBTSerializable<CompoundTag> {
    public static Capability<ICockroachInfestation> COCKROACH_IMFESTATION_CAPABILITY= CapabilityManager.get(new CapabilityToken<>(){});
    private ICockroachInfestation infestation=null;
    private LazyOptional<ICockroachInfestation> optional=LazyOptional.of(this::create);

    private ICockroachInfestation create(){
        if(infestation==null){
            infestation=new CockroachInfestation();
        }
        return infestation;
    }
    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        if(cap==COCKROACH_IMFESTATION_CAPABILITY){
            return optional.cast();
        }
        return LazyOptional.empty();
    }

    @Override
    public CompoundTag serializeNBT() {
        CompoundTag tag=new CompoundTag();
        create();
        tag.putInt("cockroach_infestation",infestation.getCockroachInfestation());
        return tag;
    }

    @Override
    public void deserializeNBT(CompoundTag nbt) {
        create();
        infestation.setCockroachInfestation(nbt.getInt("cockroach_infestation"));
    }
}
