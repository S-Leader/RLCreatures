package keletu.rlcreatures.models;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import keletu.rlcreatures.RLCreatures;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public class RLTurkeyModel<T extends Entity> extends EntityModel<T> {

    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(RLCreatures.MODID, "turkey_male"), "main");
    private final ModelPart all;
    private final ModelPart Turkey;
    private final ModelPart body_big;
    private final ModelPart plume;
    private final ModelPart left_wing;
    private final ModelPart right_wing;
    private final ModelPart body_small;
    private final ModelPart head;
    private final ModelPart left_leg;
    private final ModelPart right_leg;

    public RLTurkeyModel(ModelPart root) {
        this.all = root.getChild("all");
        this.Turkey = this.all.getChild("Turkey");
        this.body_big = this.Turkey.getChild("body_big");
        this.plume = this.body_big.getChild("cube_r1");
        this.left_wing = this.body_big.getChild("left_wing");
        this.right_wing = this.body_big.getChild("right_wing");
        this.body_small = this.Turkey.getChild("body_small");
        this.head = this.body_small.getChild("head");
        this.left_leg = this.Turkey.getChild("left_leg");
        this.right_leg = this.Turkey.getChild("right_leg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition all = partdefinition.addOrReplaceChild("all", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition Turkey = all.addOrReplaceChild("Turkey", CubeListBuilder.create(), PartPose.offset(0.0F, -2.0F, 0.0F));

        PartDefinition body_big = Turkey.addOrReplaceChild("body_big", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -3.0F, -5.0F, 8.0F, 6.0F, 10.0F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0.0F, -4.0F, 1.0F, 0.2182F, 0.0F, 0.0F));

        PartDefinition cube_r1 = body_big.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 16).addBox(-7.0F, -7.0F, 0.0F, 14.0F, 11.0F, 0.0F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0.0F, -3.0F, 5.0F, -0.4363F, 0.0F, 0.0F));

        PartDefinition left_wing = body_big.addOrReplaceChild("left_wing", CubeListBuilder.create().texOffs(32, 16).addBox(0.0F, 0.0F, -3.0F, 1.0F, 6.0F, 6.0F, new CubeDeformation(0F)), PartPose.offset(4.0F, -3.0F, 0.0F));

        PartDefinition right_wing = body_big.addOrReplaceChild("right_wing", CubeListBuilder.create().texOffs(18, 27).addBox(-1.0F, 0.0F, -3.0F, 1.0F, 6.0F, 6.0F, new CubeDeformation(0F)), PartPose.offset(-4.0F, -3.0F, 0.0F));

        PartDefinition body_small = Turkey.addOrReplaceChild("body_small", CubeListBuilder.create().texOffs(0, 27).addBox(-2.5F, -4.0F, -2.0F, 5.0F, 5.0F, 4.0F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0.0F, -3.75F, -4.0F, -0.3927F, 0.0F, 0.0F));

        PartDefinition head = body_small.addOrReplaceChild("head", CubeListBuilder.create().texOffs(28, 16).addBox(-0.5F, -2.0F, -2.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0F)).texOffs(36, 9).addBox(-1.0F, -4.0F, -3.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0F)).texOffs(36, 0).addBox(-1.5F, -6.0F, -1.0F, 3.0F, 7.0F, 2.0F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0.0F, -2.0F, -2.0F, 0.3927F, 0.0F, 0.0F));

        PartDefinition left_leg = Turkey.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(32, 28).addBox(-1.5F, -1.0F, -3.0F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0F)), PartPose.offset(1.5F, -2.0F, 1.0F));

        PartDefinition right_leg = Turkey.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(0, 36).addBox(-1.5F, -1.0F, -3.0F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0F)), PartPose.offset(-1.5F, -2.0F, 1.0F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    @Override
    public void setupAnim(T pEntity, float pLimbSwing, float pLimbSwingAmount, float flapAngle, float pNetHeadYaw, float pHeadPitch) {
        this.all.xScale = this.all.yScale = this.all.zScale = this.young ? 0.6F : 1.0F;
        this.plume.visible = !this.young;
        this.body_small.yRot = pNetHeadYaw * Mth.DEG_TO_RAD;
        this.head.xRot = this.head.getInitialPose().xRot + pHeadPitch * Mth.DEG_TO_RAD;
        this.right_leg.xRot = Mth.cos(pLimbSwing * 0.6662F) * 1.4F * pLimbSwingAmount;
        this.left_leg.xRot = Mth.cos(pLimbSwing * 0.6662F + (float) Math.PI) * 1.4F * pLimbSwingAmount;
        this.right_wing.zRot = flapAngle;
        this.left_wing.zRot = -flapAngle;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        all.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
