package com.ximr.disgusting.model;// Made with Blockbench 5.0.5
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.ximr.disgusting.Disgusting;
import com.ximr.disgusting.animation.CockroachAnimation;
import com.ximr.disgusting.entity.CockroachEntity;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class CockroachModel<T extends CockroachEntity> extends HierarchicalModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Disgusting.MODID, "cockroach"), "main");
	private final ModelPart root;
	private final ModelPart head;
	private final ModelPart l_antennae;
	private final ModelPart r_antennae;
	private final ModelPart body;
	private final ModelPart legs;
	private final ModelPart left;
	private final ModelPart back;
	private final ModelPart middle;
	private final ModelPart front;
	private final ModelPart right;
	private final ModelPart middle2;
	private final ModelPart front2;
	private final ModelPart back2;

	public CockroachModel(ModelPart root) {
		this.root=root;
		this.head = root.getChild("head");
		this.l_antennae = this.head.getChild("l_antennae");
		this.r_antennae = this.head.getChild("r_antennae");
		this.body = root.getChild("body");
		this.legs = root.getChild("legs");
		this.left = this.legs.getChild("left");
		this.back = this.left.getChild("back");
		this.middle = this.left.getChild("middle");
		this.front = this.left.getChild("front");
		this.right = this.legs.getChild("right");
		this.middle2 = this.right.getChild("middle2");
		this.front2 = this.right.getChild("front2");
		this.back2 = this.right.getChild("back2");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(48, 24).addBox(-1.5F, -3.25F, -9.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 1.5F));

		PartDefinition l_antennae = head.addOrReplaceChild("l_antennae", CubeListBuilder.create(), PartPose.offset(1.75F, -3.0F, -9.0F));

		PartDefinition l_antennae_r1 = l_antennae.addOrReplaceChild("l_antennae_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, 0.0F, -18.5F, 5.0F, 0.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.25F, 0.0F, 0.0F, -0.0873F, -0.6545F, 0.0F));

		PartDefinition r_antennae = head.addOrReplaceChild("r_antennae", CubeListBuilder.create(), PartPose.offset(-1.75F, -3.0F, -9.0F));

		PartDefinition r_antennae_r1 = r_antennae.addOrReplaceChild("r_antennae_r1", CubeListBuilder.create().texOffs(0, 19).addBox(-4.5F, 0.0F, -18.5F, 5.0F, 0.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.25F, 0.0F, 0.0F, -0.0873F, 0.6545F, 0.0F));

		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 38).addBox(-11.0F, -4.0F, -3.5F, 8.0F, 3.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(48, 10).addBox(-10.5F, -3.5F, 6.05F, 7.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(48, 29).addBox(-9.5F, -3.25F, 8.8F, 5.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(37, 48).addBox(-8.5F, -2.75F, 8.8F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(48, 15).addBox(-10.0F, -3.75F, -4.95F, 6.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(50, 48).addBox(-9.5F, -3.5F, -5.95F, 5.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(7.0F, 24.0F, 0.0F));

		PartDefinition legs = partdefinition.addOrReplaceChild("legs", CubeListBuilder.create(), PartPose.offset(4.0F, 21.0F, -2.25F));

		PartDefinition left = legs.addOrReplaceChild("left", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition back = left.addOrReplaceChild("back", CubeListBuilder.create(), PartPose.offset(0.0F, -0.5F, 6.75F));

		PartDefinition back_r1 = back.addOrReplaceChild("back_r1", CubeListBuilder.create().texOffs(38, 38).addBox(0.0F, 0.0F, -2.0F, 3.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, -0.394F, 0.0806F, -0.0335F));

		PartDefinition middle = left.addOrReplaceChild("middle", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 3.0F));

		PartDefinition middle_r1 = middle.addOrReplaceChild("middle_r1", CubeListBuilder.create().texOffs(48, 20).addBox(0.0F, 0.0F, -1.0F, 6.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.25F, -0.0848F, -0.1943F, 0.5341F));

		PartDefinition front = left.addOrReplaceChild("front", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition front_r1 = front.addOrReplaceChild("front_r1", CubeListBuilder.create().texOffs(48, 32).addBox(0.0F, 0.0F, -1.0F, 5.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.048F, 0.5597F, 0.6761F));

		PartDefinition right = legs.addOrReplaceChild("right", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition middle2 = right.addOrReplaceChild("middle2", CubeListBuilder.create(), PartPose.offset(-8.0F, 0.0F, 3.0F));

		PartDefinition middle_r2 = middle2.addOrReplaceChild("middle_r2", CubeListBuilder.create().texOffs(48, 22).addBox(-6.0F, 0.0F, -1.0F, 6.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.25F, -0.1104F, 0.1886F, -0.534F));

		PartDefinition front2 = right.addOrReplaceChild("front2", CubeListBuilder.create(), PartPose.offset(-8.0F, 0.0F, 0.0F));

		PartDefinition front_r2 = front2.addOrReplaceChild("front_r2", CubeListBuilder.create().texOffs(48, 34).addBox(-5.0F, 0.0F, -1.0F, 5.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0345F, -0.5662F, -0.6658F));

		PartDefinition back2 = right.addOrReplaceChild("back2", CubeListBuilder.create(), PartPose.offset(-8.0F, -0.5F, 6.75F));

		PartDefinition back_r2 = back2.addOrReplaceChild("back_r2", CubeListBuilder.create().texOffs(48, 0).addBox(-3.0F, 0.0F, -2.0F, 3.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, -0.394F, -0.0806F, 0.0335F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(CockroachEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.root().getAllParts().forEach(ModelPart::resetPose);
		this.animate(entity.idleAnimationState, CockroachAnimation.idol_animation,ageInTicks);
		this.animate(entity.walkingAnimationState,CockroachAnimation.walking_animation,ageInTicks,1.0f);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		legs.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	@Override
	public @NotNull ModelPart root() {
		return this.root;
	}
}