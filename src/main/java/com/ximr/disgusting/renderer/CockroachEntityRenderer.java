package com.ximr.disgusting.renderer;

import com.ximr.disgusting.Disgusting;
import com.ximr.disgusting.entity.CockroachEntity;
import net.minecraft.client.model.SilverfishModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class CockroachEntityRenderer extends MobRenderer<CockroachEntity, SilverfishModel<CockroachEntity>> {
    public CockroachEntityRenderer(EntityRendererProvider.Context context){
        super(context, new SilverfishModel<>(context.bakeLayer(ModelLayers.SILVERFISH)),0.3f);

    }
    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull CockroachEntity p_114482_) {
        return ResourceLocation.fromNamespaceAndPath(Disgusting.MODID, "texture/entity/silverfish.png");
    }
}
