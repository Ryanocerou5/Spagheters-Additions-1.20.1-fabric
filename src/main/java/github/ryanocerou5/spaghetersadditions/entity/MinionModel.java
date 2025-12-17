package github.ryanocerou5.spaghetersadditions.entity;

import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;

public class MinionModel<T extends MinionEntity> extends SinglePartEntityModel<T> {
	private final ModelPart Minion;
	private final ModelPart Body;
	private final ModelPart Head;
	private final ModelPart Goggles;
	private final ModelPart L;
	private final ModelPart R;
	private final ModelPart eyes;
	private final ModelPart eyeL;
	private final ModelPart eyeR;
	private final ModelPart Chest;
	private final ModelPart Clothing;
	private final ModelPart ArmL;
	private final ModelPart ArmR;
	private final ModelPart LegL;
	private final ModelPart LegR;
	public MinionModel(ModelPart root) {
		this.Minion = root.getChild("Minion");
		this.Body = this.Minion.getChild("Body");
		this.Head = this.Body.getChild("Head");
		this.Goggles = this.Head.getChild("Goggles");
		this.L = this.Goggles.getChild("L");
		this.R = this.Goggles.getChild("R");
		this.eyes = this.Head.getChild("eyes");
		this.eyeL = this.eyes.getChild("eyeL");
		this.eyeR = this.eyes.getChild("eyeR");
		this.Chest = this.Body.getChild("Chest");
		this.Clothing = this.Body.getChild("Clothing");
		this.ArmL = this.Body.getChild("ArmL");
		this.ArmR = this.Body.getChild("ArmR");
		this.LegL = this.Body.getChild("LegL");
		this.LegR = this.Body.getChild("LegR");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData Minion = modelPartData.addChild("Minion", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 24.0F, 0.0F));

		ModelPartData Body = Minion.addChild("Body", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

		ModelPartData Head = Body.addChild("Head", ModelPartBuilder.create().uv(22, 25).cuboid(-2.5F, -12.0F, -2.5F, 5.0F, 1.0F, 5.0F, new Dilation(0.0F))
		.uv(0, 0).cuboid(-3.0F, -11.0F, -3.0F, 6.0F, 5.0F, 6.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

		ModelPartData Goggles = Head.addChild("Goggles", ModelPartBuilder.create().uv(18, 17).cuboid(-3.2F, -9.45F, -3.2F, 6.4F, 0.9F, 6.4F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -0.5F, 0.0F));

		ModelPartData L = Goggles.addChild("L", ModelPartBuilder.create().uv(37, 25).cuboid(0.0F, -17.4142F, -1.1F, 1.0F, 0.3142F, 0.5F, new Dilation(0.0F))
		.uv(37, 25).cuboid(0.0F, -15.3142F, -1.1F, 1.0F, 0.3142F, 0.5F, new Dilation(0.0F)), ModelTransform.pivot(0.6F, 7.2F, -2.4F));

		ModelPartData cube_r1 = L.addChild("cube_r1", ModelPartBuilder.create().uv(38, 15).cuboid(-1.0F, 1.6858F, -1.1F, 1.0F, 0.3142F, 0.5F, new Dilation(0.0F))
		.uv(38, 15).cuboid(-1.0F, -0.4142F, -1.1F, 1.0F, 0.3142F, 0.5F, new Dilation(0.0F)), ModelTransform.of(0.2929F, -17.1213F, 0.0F, 0.0F, 0.0F, -0.7854F));

		ModelPartData cube_r2 = L.addChild("cube_r2", ModelPartBuilder.create().uv(7, 34).cuboid(0.0F, 1.6858F, -1.1F, 1.0F, 0.3142F, 0.5F, new Dilation(0.0F))
		.uv(7, 34).cuboid(0.0F, -0.4142F, -1.1F, 1.0F, 0.3142F, 0.5F, new Dilation(0.0F)), ModelTransform.of(0.7071F, -17.1213F, 0.0F, 0.0F, 0.0F, 0.7854F));

		ModelPartData cube_r3 = L.addChild("cube_r3", ModelPartBuilder.create().uv(38, 4).cuboid(0.0F, -0.7284F, -1.1F, 1.0F, 0.3142F, 0.5F, new Dilation(0.0F))
		.uv(38, 4).cuboid(0.0F, -2.8284F, -1.1F, 1.0F, 0.3142F, 0.5F, new Dilation(0.0F)), ModelTransform.of(-1.1213F, -16.7071F, 0.0F, 0.0F, 0.0F, 1.5708F));

		ModelPartData R = Goggles.addChild("R", ModelPartBuilder.create().uv(37, 25).mirrored().cuboid(0.7F, -10.2142F, -3.5F, 1.0F, 0.3142F, 0.5F, new Dilation(0.0F)).mirrored(false)
		.uv(37, 25).mirrored().cuboid(0.7F, -8.1142F, -3.5F, 1.0F, 0.3142F, 0.5F, new Dilation(0.0F)).mirrored(false), ModelTransform.pivot(-2.3F, 0.0F, 0.0F));

		ModelPartData cube_r4 = R.addChild("cube_r4", ModelPartBuilder.create().uv(38, 15).mirrored().cuboid(0.0F, 1.6858F, -1.1F, 1.0F, 0.3142F, 0.5F, new Dilation(0.0F)).mirrored(false)
		.uv(38, 15).mirrored().cuboid(0.0F, -0.4142F, -1.1F, 1.0F, 0.3142F, 0.5F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(1.4071F, -9.9213F, -2.4F, 0.0F, 0.0F, 0.7854F));

		ModelPartData cube_r5 = R.addChild("cube_r5", ModelPartBuilder.create().uv(7, 34).mirrored().cuboid(-1.0F, 1.6858F, -1.1F, 1.0F, 0.3142F, 0.5F, new Dilation(0.0F)).mirrored(false)
		.uv(7, 34).mirrored().cuboid(-1.0F, -0.4142F, -1.1F, 1.0F, 0.3142F, 0.5F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(0.9929F, -9.9213F, -2.4F, 0.0F, 0.0F, -0.7854F));

		ModelPartData cube_r6 = R.addChild("cube_r6", ModelPartBuilder.create().uv(38, 4).mirrored().cuboid(-1.0F, -0.7284F, -1.1F, 1.0F, 0.3142F, 0.5F, new Dilation(0.0F)).mirrored(false)
		.uv(38, 4).mirrored().cuboid(-1.0F, -2.8284F, -1.1F, 1.0F, 0.3142F, 0.5F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(2.8213F, -9.5071F, -2.4F, 0.0F, 0.0F, -1.5708F));

		ModelPartData eyes = Head.addChild("eyes", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

		ModelPartData eyeL = eyes.addChild("eyeL", ModelPartBuilder.create().uv(53, 31).cuboid(-0.2929F, 0.0071F, -0.9F, 1.0F, 1.8142F, 0.3F, new Dilation(0.0F))
		.uv(51, 43).cuboid(-0.3F, 0.6F, -1.0F, 0.8F, 0.8F, 0.3F, new Dilation(0.0F))
		.uv(49, 45).cuboid(-0.1F, 0.8F, -1.025F, 0.4F, 0.4F, 0.3F, new Dilation(0.0F)), ModelTransform.pivot(0.8929F, -10.4213F, -2.4F));

		ModelPartData cube_r7 = eyeL.addChild("cube_r7", ModelPartBuilder.create().uv(55, 36).cuboid(-1.0F, -0.1142F, -0.9F, 1.0F, 1.8142F, 0.3F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

		ModelPartData cube_r8 = eyeL.addChild("cube_r8", ModelPartBuilder.create().uv(55, 28).cuboid(0.0F, -0.1142F, -0.9F, 1.0F, 1.8142F, 0.3F, new Dilation(0.0F)), ModelTransform.of(0.4142F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

		ModelPartData cube_r9 = eyeL.addChild("cube_r9", ModelPartBuilder.create().uv(55, 20).cuboid(0.0F, -2.5284F, -0.9F, 1.0F, 1.8142F, 0.3F, new Dilation(0.0F)), ModelTransform.of(-1.4142F, 0.4142F, 0.0F, 0.0F, 0.0F, 1.5708F));

		ModelPartData eyeR = eyes.addChild("eyeR", ModelPartBuilder.create().uv(53, 31).cuboid(-0.2929F, 0.0071F, -0.9F, 1.0F, 1.8142F, 0.3F, new Dilation(0.0F))
		.uv(51, 43).cuboid(-0.1F, 0.6F, -1.0F, 0.8F, 0.8F, 0.3F, new Dilation(0.0F))
		.uv(49, 45).cuboid(0.1F, 0.8F, -1.025F, 0.4F, 0.4F, 0.3F, new Dilation(0.0F)), ModelTransform.pivot(-1.3071F, -10.4213F, -2.4F));

		ModelPartData cube_r10 = eyeR.addChild("cube_r10", ModelPartBuilder.create().uv(55, 36).cuboid(-1.0F, -0.1142F, -0.9F, 1.0F, 1.8142F, 0.3F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

		ModelPartData cube_r11 = eyeR.addChild("cube_r11", ModelPartBuilder.create().uv(55, 28).cuboid(0.0F, -0.1142F, -0.9F, 1.0F, 1.8142F, 0.3F, new Dilation(0.0F)), ModelTransform.of(0.4142F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

		ModelPartData cube_r12 = eyeR.addChild("cube_r12", ModelPartBuilder.create().uv(55, 20).cuboid(0.0F, -2.5284F, -0.9F, 1.0F, 1.8142F, 0.3F, new Dilation(0.0F)), ModelTransform.of(-1.4142F, 0.4142F, 0.0F, 0.0F, 0.0F, 1.5708F));

		ModelPartData Chest = Body.addChild("Chest", ModelPartBuilder.create().uv(0, 12).cuboid(-3.0F, -6.0F, -3.0F, 6.0F, 4.0F, 6.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

		ModelPartData Clothing = Body.addChild("Clothing", ModelPartBuilder.create().uv(19, 6).cuboid(-3.1F, -4.0F, -3.1F, 6.2F, 2.1F, 6.2F, new Dilation(0.0F))
		.uv(5, 49).cuboid(-0.8F, -5.3F, -3.3F, 1.7F, 1.4F, 0.1F, new Dilation(0.0F))
		.uv(0, 23).cuboid(-2.1F, -5.8F, -3.2F, 4.2F, 3.8F, 6.4F, new Dilation(0.0F))
		.uv(7, 36).cuboid(2.6076F, -6.5892F, -3.2F, 0.4836F, 0.7591F, 6.4F, new Dilation(0.0F))
		.uv(0, 34).cuboid(-3.0912F, -6.5892F, -3.2F, 0.4836F, 0.7591F, 6.4F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

		ModelPartData cube_r13 = Clothing.addChild("cube_r13", ModelPartBuilder.create().uv(15, 32).cuboid(-1.6F, -0.45F, -0.15F, 1.6F, 0.9F, 6.4F, new Dilation(0.0F)), ModelTransform.of(-1.5F, -5.35F, -3.05F, 0.0F, 0.0F, 0.5672F));

		ModelPartData cube_r14 = Clothing.addChild("cube_r14", ModelPartBuilder.create().uv(32, 32).cuboid(0.0F, -0.45F, -0.15F, 1.6F, 0.9F, 6.4F, new Dilation(0.0F)), ModelTransform.of(1.5F, -5.35F, -3.05F, 0.0F, 0.0F, -0.5672F));

		ModelPartData ArmL = Body.addChild("ArmL", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

		ModelPartData cube_r15 = ArmL.addChild("cube_r15", ModelPartBuilder.create().uv(26, 32).cuboid(-0.7F, 1.9945F, -0.6F, 1.3F, 1.6055F, 1.2F, new Dilation(0.0F))
		.uv(0, 12).cuboid(-0.6F, -0.0055F, -0.5F, 1.1F, 3.3055F, 1.0F, new Dilation(0.0F)), ModelTransform.of(3.5F, -4.8F, 0.0F, 0.0F, 0.0F, -0.1309F));

		ModelPartData cube_r16 = ArmL.addChild("cube_r16", ModelPartBuilder.create().uv(31, 32).cuboid(-0.6F, -1.1F, -0.5F, 1.0F, 1.4F, 1.0F, new Dilation(0.0F)), ModelTransform.of(3.5F, -4.8F, 0.0F, 0.0F, 0.0F, -0.7854F));

		ModelPartData ArmR = Body.addChild("ArmR", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

		ModelPartData cube_r17 = ArmR.addChild("cube_r17", ModelPartBuilder.create().uv(0, 23).cuboid(-0.6F, 1.9945F, -0.6F, 1.3F, 1.6055F, 1.2F, new Dilation(0.0F))
		.uv(0, 0).cuboid(-0.5F, -0.0055F, -0.5F, 1.1F, 3.3055F, 1.0F, new Dilation(0.0F)), ModelTransform.of(-3.5F, -4.8F, 0.0F, 0.0F, 0.0F, 0.1309F));

		ModelPartData cube_r18 = ArmR.addChild("cube_r18", ModelPartBuilder.create().uv(19, 15).cuboid(-0.4F, -1.1F, -0.5F, 1.0F, 1.4F, 1.0F, new Dilation(0.0F)), ModelTransform.of(-3.5F, -4.8F, 0.0F, 0.0F, 0.0F, 0.7854F));

		ModelPartData LegL = Body.addChild("LegL", ModelPartBuilder.create().uv(29, 0).cuboid(0.5F, -1.9F, -0.5F, 1.5F, 1.3F, 1.5F, new Dilation(0.0F))
		.uv(24, 2).cuboid(0.6F, -0.6F, -1.2F, 1.3F, 0.6F, 2.2F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

		ModelPartData LegR = Body.addChild("LegR", ModelPartBuilder.create().uv(19, 0).cuboid(-1.9F, -0.6F, -1.2F, 1.3F, 0.6F, 2.2F, new Dilation(0.0F))
		.uv(15, 25).cuboid(-2.0F, -1.9F, -0.5F, 1.5F, 1.3F, 1.5F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 0.0F));
		return TexturedModelData.of(modelData, 64, 64);
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		Minion.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}

	@Override
	public ModelPart getPart() {
		return Minion;
	}

	@Override
	public void setAngles(MinionEntity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {

	}
}