package keletu.rlcreatures.models;

import keletu.rlcreatures.RLCreatures;
import keletu.rlcreatures.entities.RLPixieEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class RLPixieModel extends HierarchicalModel<RLPixieEntity> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(RLCreatures.MODID, "pixie"), "main");

    private final ModelPart all;
    private final ModelPart leftWing;
    private final ModelPart rightWing;

    public RLPixieModel(ModelPart root) {
        super(RenderType::entityTranslucentEmissive);
        all = root.getChild("all");
        ModelPart body = all.getChild("Pixie").getChild("body");
        leftWing = body.getChild("left_wing");
        rightWing = body.getChild("right_wing");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition all = mesh.getRoot().addOrReplaceChild("all", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition pixie = all.addOrReplaceChild("Pixie", CubeListBuilder.create(), PartPose.offset(0.0F, -5.5F, -1.0F));
        PartDefinition body = pixie.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1.5F, -2.5F, -1.0F, 3.0F, 4.0F, 2.0F),
                PartPose.ZERO);
        body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(10, 0).addBox(-2.5F, -5.0F, -3.0F, 5.0F, 5.0F, 5.0F),
                PartPose.offset(0.0F, -1.5F, 0.0F));
        body.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(0, 6).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 4.0F, 0.0F),
                PartPose.offset(0.0F, 1.5F, 1.0F));
        body.addOrReplaceChild("left_wing", CubeListBuilder.create()
                .texOffs(0, 16).addBox(0.0F, -4.0F, 0.0F, 8.0F, 8.0F, 0.0F),
                PartPose.offsetAndRotation(1.5F, -2.5F, 1.0F, 0.0F, -0.78539816F, 0.0F));
        body.addOrReplaceChild("right_wing", CubeListBuilder.create()
                .texOffs(0, 24).addBox(-8.0F, -4.0F, 0.0F, 8.0F, 8.0F, 0.0F),
                PartPose.offsetAndRotation(-1.5F, -2.5F, 1.0F, 0.0F, 0.78539816F, 0.0F));
        return LayerDefinition.create(mesh, 32, 32);
    }

    @Override
    public ModelPart root() {
        return all;
    }

    @Override
    public void setupAnim(RLPixieEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float flap = Mth.cos(ageInTicks * 1.7F) * Mth.PI * 0.25F;
        leftWing.yRot = leftWing.getInitialPose().yRot + flap;
        rightWing.yRot = rightWing.getInitialPose().yRot - flap;
    }
}
