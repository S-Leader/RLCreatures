package keletu.rlcreatures.models;

import keletu.rlcreatures.RLCreatures;
import keletu.rlcreatures.entities.RLButterflyEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class RLButterflyModel extends HierarchicalModel<RLButterflyEntity> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(RLCreatures.MODID, "butterfly"), "main");

    private final ModelPart all;
    private final ModelPart leftWing;
    private final ModelPart rightWing;

    public RLButterflyModel(ModelPart root) {
        all = root.getChild("all");
        ModelPart body = all.getChild("Butterfly").getChild("body");
        leftWing = body.getChild("left_wing");
        rightWing = body.getChild("right_wing");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition all = mesh.getRoot().addOrReplaceChild("all", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition butterfly = all.addOrReplaceChild("Butterfly", CubeListBuilder.create(), PartPose.offset(0.0F, -2.5F, 0.0F));
        PartDefinition body = butterfly.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(10, 0).addBox(-0.5F, -0.5F, -3.0F, 1.0F, 1.0F, 6.0F)
                .texOffs(-10, 20).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 0.0F, 10.0F),
                PartPose.ZERO);
        body.addOrReplaceChild("left_wing", CubeListBuilder.create()
                .texOffs(-10, 10).addBox(0.0F, 0.0F, -4.0F, 5.0F, 0.0F, 10.0F),
                PartPose.offsetAndRotation(0.5F, 0.0F, 0.0F, 0.0F, 0.0F, -0.39269908F));
        body.addOrReplaceChild("right_wing", CubeListBuilder.create()
                .texOffs(-10, 0).addBox(-5.0F, 0.0F, -4.0F, 5.0F, 0.0F, 10.0F),
                PartPose.offsetAndRotation(-0.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.39269908F));
        return LayerDefinition.create(mesh, 32, 32);
    }

    @Override
    public ModelPart root() {
        return all;
    }

    @Override
    public void setupAnim(RLButterflyEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float flap = Mth.cos(ageInTicks * 1.7F) * Mth.PI * 0.2F;
        leftWing.zRot = leftWing.getInitialPose().zRot + flap;
        rightWing.zRot = rightWing.getInitialPose().zRot - flap;
    }
}
