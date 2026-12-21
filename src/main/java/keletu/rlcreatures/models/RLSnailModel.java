package keletu.rlcreatures.models;

import keletu.rlcreatures.RLCreatures;
import keletu.rlcreatures.entities.RLSnailEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;

public class RLSnailModel extends HierarchicalModel<RLSnailEntity> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(RLCreatures.MODID, "snail"), "main");

    private final ModelPart all;

    public RLSnailModel(ModelPart root) {
        all = root.getChild("all");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition all = mesh.getRoot().addOrReplaceChild("all", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition snail = all.addOrReplaceChild("Snail", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -1.0F));
        PartDefinition body = snail.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 15).addBox(-1.5F, -2.0F, -5.0F, 3.0F, 2.0F, 10.0F),
                PartPose.ZERO);
        body.addOrReplaceChild("left_eye", CubeListBuilder.create()
                .texOffs(19, 3).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F),
                PartPose.offset(1.0F, -2.0F, -4.0F));
        body.addOrReplaceChild("right_eye", CubeListBuilder.create()
                .texOffs(17, 3).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F),
                PartPose.offset(-1.0F, -2.0F, -4.0F));
        body.addOrReplaceChild("mucus", CubeListBuilder.create()
                .texOffs(-5, 0).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 0.0F, 5.0F),
                PartPose.offset(0.0F, -0.005F, 5.0F));
        snail.addOrReplaceChild("shell", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-2.5F, -8.0F, -3.5F, 5.0F, 8.0F, 7.0F),
                PartPose.offset(0.0F, -2.0F, 0.5F));
        return LayerDefinition.create(mesh, 32, 32);
    }

    @Override
    public ModelPart root() {
        return all;
    }

    @Override
    public void setupAnim(RLSnailEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }
}
