package keletu.rlcreatures.models.render;

import keletu.rlcreatures.RLCreatures;
import keletu.rlcreatures.entities.RLButterflyEntity;
import keletu.rlcreatures.models.RLButterflyModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class RLButterflyRenderer extends MobRenderer<RLButterflyEntity, RLButterflyModel> {
    private static final ResourceLocation[] TEXTURES = {
            new ResourceLocation(RLCreatures.MODID, "textures/entity/butterfly/orange.png"),
            new ResourceLocation(RLCreatures.MODID, "textures/entity/butterfly/blue.png"),
            new ResourceLocation(RLCreatures.MODID, "textures/entity/butterfly/purple.png"),
            new ResourceLocation(RLCreatures.MODID, "textures/entity/butterfly/white.png"),
            new ResourceLocation(RLCreatures.MODID, "textures/entity/butterfly/yellow.png")
    };

    public RLButterflyRenderer(EntityRendererProvider.Context context) {
        super(context, new RLButterflyModel(context.bakeLayer(RLButterflyModel.LAYER_LOCATION)), 0.0F);
    }

    @Override
    public ResourceLocation getTextureLocation(RLButterflyEntity entity) {
        return TEXTURES[entity.getButterflyType()];
    }
}
