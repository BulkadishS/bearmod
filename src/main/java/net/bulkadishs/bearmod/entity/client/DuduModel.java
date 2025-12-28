package net.bulkadishs.bearmod.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.Entity;

public class DuduModel<T extends Entity> extends EntityModel<T> {
	private final ModelPart dudu;
	private final ModelPart body;
	private final ModelPart torso;
	private final ModelPart middle;
	private final ModelPart arms;
	private final ModelPart right_arm;
	private final ModelPart left_arm;
	private final ModelPart carcass;
	private final ModelPart back;
	private final ModelPart header;
	private final ModelPart head;
	private final ModelPart ears;
	private final ModelPart right_part;
	private final ModelPart left_part;
	private final ModelPart face;
	private final ModelPart eyes;
	private final ModelPart right_eye;
	private final ModelPart left_eye;
	private final ModelPart left_leg;
	private final ModelPart right_leg;

	public DuduModel(ModelPart root) {
		this.dudu = root.getChild("dudu");
		this.body = this.dudu.getChild("body");
		this.torso = this.body.getChild("torso");
		this.middle = this.torso.getChild("middle");
		this.arms = this.middle.getChild("arms");
		this.right_arm = this.arms.getChild("right_arm");
		this.left_arm = this.arms.getChild("left_arm");
		this.carcass = this.middle.getChild("carcass");
		this.back = this.carcass.getChild("back");
		this.header = this.torso.getChild("header");
		this.head = this.header.getChild("head");
		this.ears = this.head.getChild("ears");
		this.right_part = this.ears.getChild("right_part");
		this.left_part = this.ears.getChild("left_part");
		this.face = this.head.getChild("face");
		this.eyes = this.face.getChild("eyes");
		this.right_eye = this.eyes.getChild("right_eye");
		this.left_eye = this.eyes.getChild("left_eye");
		this.left_leg = this.body.getChild("left_leg");
		this.right_leg = this.body.getChild("right_leg");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition dudu = partdefinition.addOrReplaceChild("dudu", CubeListBuilder.create(), PartPose.offset(0.0F, 21.0F, 0.0F));

		PartDefinition body = dudu.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition middle = torso.addOrReplaceChild("middle", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition arms = middle.addOrReplaceChild("arms", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition right_arm = arms.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.offset(0.0F, -1.0F, 0.0F));

		PartDefinition arm_r1 = right_arm.addOrReplaceChild("arm_r1", CubeListBuilder.create().texOffs(43, 46).addBox(-2.0F, 0.0F, -2.0F, 3.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -3.0F, 0.0F, 0.0F, 0.0F, 0.4363F));

		PartDefinition left_arm = arms.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition arm_r2 = left_arm.addOrReplaceChild("arm_r2", CubeListBuilder.create().texOffs(26, 42).addBox(-3.0F, 0.0F, -2.0F, 5.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, -4.0F, 0.0F, 0.0F, 0.0F, -0.4363F));

		PartDefinition carcass = middle.addOrReplaceChild("carcass", CubeListBuilder.create().texOffs(0, 23).addBox(-6.0F, -9.0F, -4.0F, 12.0F, 10.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(0, 42).addBox(-5.0F, -4.0F, -5.0F, 10.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition back = carcass.addOrReplaceChild("back", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r1 = back.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(50, 19).addBox(-2.0F, -1.0F, 0.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.1309F, 0.0F, 0.0F));

		PartDefinition header = torso.addOrReplaceChild("header", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition head = header.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-7.0F, -17.0F, -5.0F, 14.0F, 12.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition ears = head.addOrReplaceChild("ears", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition right_part = ears.addOrReplaceChild("right_part", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition ear_r1 = right_part.addOrReplaceChild("ear_r1", CubeListBuilder.create().texOffs(0, 49).addBox(-3.0F, -3.0F, -2.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -16.0F, -1.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition left_part = ears.addOrReplaceChild("left_part", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition ear_r2 = left_part.addOrReplaceChild("ear_r2", CubeListBuilder.create().texOffs(50, 0).addBox(-1.0F, -3.0F, -2.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, -16.0F, -1.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition face = head.addOrReplaceChild("face", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition eyes = face.addOrReplaceChild("eyes", CubeListBuilder.create(), PartPose.offset(0.0F, 1.0F, 0.0F));

		PartDefinition right_eye = eyes.addOrReplaceChild("right_eye", CubeListBuilder.create().texOffs(50, 7).addBox(-5.0F, -13.0F, -6.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition left_eye = eyes.addOrReplaceChild("left_eye", CubeListBuilder.create().texOffs(50, 13).addBox(2.0F, -13.0F, -6.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition left_leg = body.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(42, 23).addBox(2.0F, 1.0F, -3.0F, 3.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition right_leg = body.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(44, 35).addBox(-5.0F, 1.0F, -2.0F, 3.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		dudu.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}