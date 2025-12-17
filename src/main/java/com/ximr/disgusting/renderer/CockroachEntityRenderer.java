package com.ximr.disgusting.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.ximr.disgusting.Disgusting;
import com.ximr.disgusting.entity.CockroachEntity;
import com.ximr.disgusting.model.CockroachModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class CockroachEntityRenderer extends MobRenderer<CockroachEntity, CockroachModel<CockroachEntity>> {
    public CockroachEntityRenderer(EntityRendererProvider.Context context){
        super(context, new CockroachModel<>(context.bakeLayer(CockroachModel.LAYER_LOCATION)),0.17f);
        this.shadowRadius=0.0f;
    }
    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull CockroachEntity p_114482_) {
        return ResourceLocation.fromNamespaceAndPath(Disgusting.MODID, "texture/entity/cockroach.png");
    }

    @Override
    protected void scale(@NotNull CockroachEntity p_115314_, @NotNull PoseStack p_115315_, float p_115316_) {
        float size=0.14f;
        p_115315_.scale(size,size,size);
    }
}
