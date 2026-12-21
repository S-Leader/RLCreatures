package keletu.rlcreatures.models.render;

import keletu.rlcreatures.RLCreatures;
import keletu.rlcreatures.entities.RLDragonflyEntity;
import keletu.rlcreatures.models.RLDragonflyModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class RLDragonflyRenderer extends MobRenderer<RLDragonflyEntity, RLDragonflyModel> {
    private static final ResourceLocation[] TEXTURES = {
            new ResourceLocation(RLCreatures.MODID, "textures/entity/dragonfly/blue.png"),
            new ResourceLocation(RLCreatures.MODID, "textures/entity/dragonfly/red.png"),
            new ResourceLocation(RLCreatures.MODID, "textures/entity/dragonfly/green.png"),
            new ResourceLocation(RLCreatures.MODID, "textures/entity/dragonfly/banded.png")
    };

    public RLDragonflyRenderer(EntityRendererProvider.Context context) {
        super(context, new RLDragonflyModel(context.bakeLayer(RLDragonflyModel.LAYER_LOCATION)), 0.0F);
    }

    @Override
    public ResourceLocation getTextureLocation(RLDragonflyEntity entity) {
        return TEXTURES[entity.getDragonflyType()];
    }
}
