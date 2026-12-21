package keletu.rlcreatures.models;

import keletu.rlcreatures.RLCreatures;
import keletu.rlcreatures.entities.RLDragonflyEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class RLDragonflyModel extends HierarchicalModel<RLDragonflyEntity> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(RLCreatures.MODID, "dragonfly"), "main");

    private final ModelPart all;
    private final ModelPart leftFrontWing;
    private final ModelPart leftBackWing;
    private final ModelPart rightFrontWing;
    private final ModelPart rightBackWing;

    public RLDragonflyModel(ModelPart root) {
        super(RenderType::entityTranslucent);
        all = root.getChild("all");
        ModelPart body = all.getChild("Dragonfly").getChild("body");
        leftFrontWing = body.getChild("left_front_wing");
        leftBackWing = body.getChild("left_back_wing");
        rightFrontWing = body.getChild("right_front_wing");
        rightBackWing = body.getChild("right_back_wing");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition all = mesh.getRoot().addOrReplaceChild("all", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition dragonfly = all.addOrReplaceChild("Dragonfly", CubeListBuilder.create(), PartPose.offset(0.0F, -5.0F, -3.5F));
        PartDefinition body = dragonfly.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(12, 1).addBox(-1.0F, -1.0F, -3.5F, 2.0F, 2.0F, 7.0F, new CubeDeformation(0.005F)),
                PartPose.ZERO);
        body.addOrReplaceChild("left_front_wing", CubeListBuilder.create()
                .texOffs(-4, 20).addBox(0.0F, 0.0F, -1.5F, 9.0F, 0.0F, 4.0F),
                PartPose.offset(1.0F, -1.0F, -1.0F));
        body.addOrReplaceChild("left_back_wing", CubeListBuilder.create()
                .texOffs(-5, 24).addBox(0.0F, 0.0F, -1.0F, 9.0F, 0.0F, 5.0F),
                PartPose.offset(1.0F, -1.0F, 2.5F));
        body.addOrReplaceChild("right_front_wing", CubeListBuilder.create()
                .texOffs(-4, 11).addBox(-9.0F, 0.0F, -1.5F, 9.0F, 0.0F, 4.0F),
                PartPose.offset(-1.0F, -1.0F, -1.0F));
        body.addOrReplaceChild("right_back_wing", CubeListBuilder.create()
                .texOffs(-5, 15).addBox(-9.0F, 0.0F, 2.5F, 9.0F, 0.0F, 5.0F),
                PartPose.offset(-1.0F, -1.0F, -1.0F));
        body.addOrReplaceChild("right_eye", CubeListBuilder.create()
                .texOffs(0, 4).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F),
                PartPose.offset(-1.5F, -0.5F, -3.5F));
        body.addOrReplaceChild("left_eye", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F),
                PartPose.offset(1.5F, -0.5F, -3.5F));
        body.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 10.0F),
                PartPose.offset(0.0F, -0.5F, 3.5F));
        return LayerDefinition.create(mesh, 32, 32);
    }

    @Override
    public ModelPart root() {
        return all;
    }

    @Override
    public void setupAnim(RLDragonflyEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float flap = Mth.cos(ageInTicks * 5.0F) * Mth.PI * 0.15F;
        leftFrontWing.zRot = flap;
        leftBackWing.zRot = flap;
        rightFrontWing.zRot = -flap;
        rightBackWing.zRot = -flap;
    }
}
