package keletu.rlcreatures.models.render;

import keletu.rlcreatures.RLCreatures;
import keletu.rlcreatures.entities.RLPixieEntity;
import keletu.rlcreatures.models.RLPixieModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class RLPixieRenderer extends MobRenderer<RLPixieEntity, RLPixieModel> {
    private static final ResourceLocation[] TEXTURES = {
            new ResourceLocation(RLCreatures.MODID, "textures/entity/pixie/pink.png"),
            new ResourceLocation(RLCreatures.MODID, "textures/entity/pixie/blue.png"),
            new ResourceLocation(RLCreatures.MODID, "textures/entity/pixie/purple.png")
    };

    public RLPixieRenderer(EntityRendererProvider.Context context) {
        super(context, new RLPixieModel(context.bakeLayer(RLPixieModel.LAYER_LOCATION)), 0.0F);
    }

    @Override
    public ResourceLocation getTextureLocation(RLPixieEntity entity) {
        return TEXTURES[entity.getPixieType()];
    }
}
