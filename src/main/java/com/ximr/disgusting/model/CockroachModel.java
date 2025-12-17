package com.ximr.disgusting.model;// Made with Blockbench 5.0.5
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.ximr.disgusting.Disgusting;
import com.ximr.disgusting.entity.CockroachEntity;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;

public class CockroachModel<T extends CockroachEntity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Disgusting.MODID, "cockroach"), "main");
	private final ModelPart head;
	private final ModelPart body;
	private final ModelPart legs;
	private final ModelPart left;
	private final ModelPart right;

	public CockroachModel(ModelPart root) {
		this.head = root.getChild("head");
		this.body = root.getChild("body");
		this.legs = root.getChild("legs");
		this.left = this.legs.getChild("left");
		this.right = this.legs.getChild("right");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(48, 24).addBox(-1.5F, -3.25F, -9.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 1.5F));

		PartDefinition l_antennae_r1 = head.addOrReplaceChild("l_antennae_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, 0.0F, -18.5F, 5.0F, 0.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, -3.0F, -9.0F, -0.0873F, -0.6545F, 0.0F));

		PartDefinition r_antennae_r1 = head.addOrReplaceChild("r_antennae_r1", CubeListBuilder.create().texOffs(0, 19).addBox(-4.5F, 0.0F, -18.5F, 5.0F, 0.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, -3.0F, -9.0F, -0.0873F, 0.6545F, 0.0F));

		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 38).addBox(-11.0F, -4.0F, -3.5F, 8.0F, 3.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(48, 10).addBox(-10.5F, -3.5F, 6.05F, 7.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(48, 29).addBox(-9.5F, -3.25F, 8.8F, 5.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(37, 48).addBox(-8.5F, -2.75F, 8.8F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(48, 15).addBox(-10.0F, -3.75F, -4.95F, 6.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(50, 48).addBox(-9.5F, -3.5F, -5.95F, 5.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(7.0F, 24.0F, 0.0F));

		PartDefinition legs = partdefinition.addOrReplaceChild("legs", CubeListBuilder.create(), PartPose.offset(4.0F, 21.0F, -2.25F));

		PartDefinition left = legs.addOrReplaceChild("left", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition front_r1 = left.addOrReplaceChild("front_r1", CubeListBuilder.create().texOffs(48, 32).addBox(0.0F, 0.0F, -1.0F, 5.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.048F, 0.5597F, 0.6761F));

		PartDefinition middle_r1 = left.addOrReplaceChild("middle_r1", CubeListBuilder.create().texOffs(48, 20).addBox(0.0F, 0.0F, -1.0F, 6.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 3.25F, -0.0848F, -0.1943F, 0.5341F));

		PartDefinition back_r1 = left.addOrReplaceChild("back_r1", CubeListBuilder.create().texOffs(38, 38).addBox(0.0F, 0.0F, -2.0F, 3.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 8.25F, -0.394F, 0.0806F, -0.0335F));

		PartDefinition right = legs.addOrReplaceChild("right", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition back_r2 = right.addOrReplaceChild("back_r2", CubeListBuilder.create().texOffs(48, 0).addBox(-3.0F, 0.0F, -2.0F, 3.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.0F, 0.0F, 8.25F, -0.394F, -0.0806F, 0.0335F));

		PartDefinition front_r2 = right.addOrReplaceChild("front_r2", CubeListBuilder.create().texOffs(48, 34).addBox(-5.0F, 0.0F, -1.0F, 5.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.0F, 0.0F, 0.0F, 0.0345F, -0.5662F, -0.6658F));

		PartDefinition middle_r2 = right.addOrReplaceChild("middle_r2", CubeListBuilder.create().texOffs(48, 22).addBox(-6.0F, 0.0F, -1.0F, 6.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.0F, 0.0F, 3.25F, -0.1104F, 0.1886F, -0.534F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(CockroachEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		legs.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}