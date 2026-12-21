package keletu.rlcreatures.models.render;

import keletu.rlcreatures.RLCreatures;
import keletu.rlcreatures.entities.RLTurkeyEntity;
import keletu.rlcreatures.models.RLTurkeyModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class RLTurkeyRenderer<T extends RLTurkeyEntity> extends MobRenderer<RLTurkeyEntity, RLTurkeyModel<RLTurkeyEntity>> {
    private static final ResourceLocation MALE = new ResourceLocation(RLCreatures.MODID, "textures/entity/turkey_male.png");
    private static final ResourceLocation FEMALE = new ResourceLocation(RLCreatures.MODID, "textures/entity/turkey_female.png");

    public RLTurkeyRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new RLTurkeyModel<>(pContext.bakeLayer(RLTurkeyModel.LAYER_LOCATION)), 0.35F);
    }

    @Override
    protected float getBob(RLTurkeyEntity turkey, float partialTick) {
        float flap = Mth.lerp(partialTick, turkey.oFlap, turkey.flap);
        float speed = Mth.lerp(partialTick, turkey.oFlapSpeed, turkey.flapSpeed);
        return (Mth.sin(flap) + 1.0F) * speed;
    }

    @Override
    public ResourceLocation getTextureLocation(RLTurkeyEntity entity) {
        return entity.getTurkeyGender() ? MALE : FEMALE;
    }
}
