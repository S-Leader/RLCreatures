package keletu.rlcreatures.models;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import keletu.rlcreatures.RLCreatures;
import keletu.rlcreatures.entities.RLDeerEntity;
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

public class RLDeerModel<T extends RLDeerEntity> extends EntityModel<T> {

    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(RLCreatures.MODID, "deer_male"), "main");

    private final ModelPart all;
    private final ModelPart Deer;
    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart left_ear;
    private final ModelPart right_ear;
    private final ModelPart left_antler;
    private final ModelPart right_antler;
    private final ModelPart tail;
    private final ModelPart legs;
    private final ModelPart left_front_leg;
    private final ModelPart left_back_leg;
    private final ModelPart right_front_leg;
    private final ModelPart right_back_leg;

    public RLDeerModel(ModelPart root) {
        this.all = root.getChild("all");
        this.Deer = this.all.getChild("Deer");
        this.body = this.Deer.getChild("body");
        this.head = this.body.getChild("head");
        this.left_ear = this.head.getChild("left_ear");
        this.right_ear = this.head.getChild("right_ear");
        this.left_antler = this.head.getChild("left_antler");
        this.right_antler = this.head.getChild("right_antler");
        this.tail = this.body.getChild("tail");
        this.legs = this.Deer.getChild("legs");
        this.left_front_leg = this.legs.getChild("left_front_leg");
        this.left_back_leg = this.legs.getChild("left_back_leg");
        this.right_front_leg = this.legs.getChild("right_front_leg");
        this.right_back_leg = this.legs.getChild("right_back_leg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition all = partdefinition.addOrReplaceChild("all", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition Deer = all.addOrReplaceChild("Deer", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition body = Deer.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-3.5F, -3.5F, -7.0F, 7.0F, 7.0F, 14.0F, new CubeDeformation(0F)), PartPose.offset(0.0F, -12.5F, 1.0F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 35).addBox(-2.5F, -8.0F, -3.0F, 5.0F, 11.0F, 4.0F, new CubeDeformation(0F)).texOffs(42, 14).addBox(-1.5F, -6.0F, -7.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0F)), PartPose.offset(0.0F, -3.5F, -7.0F));
        PartDefinition left_ear = head.addOrReplaceChild("left_ear", CubeListBuilder.create().texOffs(26, 49).addBox(0.0F, -1.0F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0F)), PartPose.offset(2.5F, -7.0F, 0.5F));
        PartDefinition right_ear = head.addOrReplaceChild("right_ear", CubeListBuilder.create().texOffs(18, 49).addBox(-3.0F, -1.0F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0F)), PartPose.offset(-2.5F, -7.0F, 0.5F));
        PartDefinition left_antler = head.addOrReplaceChild("left_antler", CubeListBuilder.create(), PartPose.offset(2.0F, -8.0F, 0.0F));

        PartDefinition cube_r1 = left_antler.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 21).addBox(-1.0F, -7.0F, -1.0F, 6.0F, 7.0F, 7.0F, new CubeDeformation(0F)), PartPose.offsetAndRotation(-0.5F, 0.0F, 1.0F, 0.2182F, 0.0F, 0.0F));
        PartDefinition right_antler = head.addOrReplaceChild("right_antler", CubeListBuilder.create(), PartPose.offset(-2.0F, -8.0F, 0.0F));

        PartDefinition cube_r2 = right_antler.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(26, 21).addBox(-1.0F, -7.0F, -1.0F, 6.0F, 7.0F, 7.0F, new CubeDeformation(0F)), PartPose.offsetAndRotation(-3.5F, 0.0F, 1.0F, 0.2182F, 0.0F, 0.0F));

        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, -3).addBox(0.0F, -1.5F, -1.5F, 0.0F, 7.0F, 3.0F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0.0F, -1.5F, 7.0F, 0.2182F, 0.0F, 0.0F));

        PartDefinition legs = Deer.addOrReplaceChild("legs", CubeListBuilder.create(), PartPose.offset(0.0F, -12.5F, 1.0F));

        PartDefinition left_front_leg = legs.addOrReplaceChild("left_front_leg", CubeListBuilder.create().texOffs(42, 35).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 11.0F, 3.0F, new CubeDeformation(0F)), PartPose.offset(2.5F, 3.0F, -4.5F));

        PartDefinition left_back_leg = legs.addOrReplaceChild("left_back_leg", CubeListBuilder.create().texOffs(18, 35).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 11.0F, 3.0F, new CubeDeformation(0F)), PartPose.offset(2.5F, 3.0F, 6.5F));

        PartDefinition right_front_leg = legs.addOrReplaceChild("right_front_leg", CubeListBuilder.create().texOffs(42, 0).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 11.0F, 3.0F, new CubeDeformation(0F)), PartPose.offset(-2.5F, 3.0F, -4.5F));

        PartDefinition right_back_leg = legs.addOrReplaceChild("right_back_leg", CubeListBuilder.create().texOffs(30, 35).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 11.0F, 3.0F, new CubeDeformation(0F)), PartPose.offset(-2.5F, 3.0F, 6.5F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    @Override
    public void setupAnim(T pEntity, float pLimbSwing, float pLimbSwingAmount, float pAgeInTicks, float pNetHeadYaw, float pHeadPitch) {
        this.all.xScale = this.all.yScale = this.all.zScale = this.young ? 0.5F : 1.0F;
        this.left_antler.visible = this.right_antler.visible = !this.young;
        this.head.xRot = pHeadPitch * ((float) Math.PI / 180F);
        this.head.yRot = pNetHeadYaw * ((float) Math.PI / 180F);
        this.right_back_leg.xRot = Mth.cos(pLimbSwing * 0.6662F) * 1.4F * pLimbSwingAmount;
        this.left_back_leg.xRot = Mth.cos(pLimbSwing * 0.6662F + (float) Math.PI) * 1.4F * pLimbSwingAmount;
        this.right_front_leg.xRot = Mth.cos(pLimbSwing * 0.6662F + (float) Math.PI) * 1.4F * pLimbSwingAmount;
        this.left_front_leg.xRot = Mth.cos(pLimbSwing * 0.6662F) * 1.4F * pLimbSwingAmount;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        all.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
