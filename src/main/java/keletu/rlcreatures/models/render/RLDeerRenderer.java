package keletu.rlcreatures.models.render;

import keletu.rlcreatures.RLCreatures;
import keletu.rlcreatures.entities.RLDeerEntity;
import keletu.rlcreatures.models.RLDeerModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class RLDeerRenderer<T extends RLDeerEntity> extends MobRenderer<RLDeerEntity, RLDeerModel<RLDeerEntity>> {
    private static final ResourceLocation MALE = new ResourceLocation(RLCreatures.MODID, "textures/entity/deer_male.png");
    private static final ResourceLocation FEMALE = new ResourceLocation(RLCreatures.MODID, "textures/entity/deer_female.png");

    public RLDeerRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new RLDeerModel<>(pContext.bakeLayer(RLDeerModel.LAYER_LOCATION)), 0.65F);
    }

    @Override
    public ResourceLocation getTextureLocation(RLDeerEntity entity) {
        return entity.getDeerGender() ? MALE : FEMALE;
    }
}
