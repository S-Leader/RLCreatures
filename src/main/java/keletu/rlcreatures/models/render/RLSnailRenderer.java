package keletu.rlcreatures.models.render;

import keletu.rlcreatures.RLCreatures;
import keletu.rlcreatures.entities.RLSnailEntity;
import keletu.rlcreatures.models.RLSnailModel;
import net.minecraft.ChatFormatting;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class RLSnailRenderer extends MobRenderer<RLSnailEntity, RLSnailModel> {
    private static final ResourceLocation NORMAL = new ResourceLocation(RLCreatures.MODID, "textures/entity/snail/snail.png");
    private static final ResourceLocation GARY = new ResourceLocation(RLCreatures.MODID, "textures/entity/snail/snail_gary.png");

    public RLSnailRenderer(EntityRendererProvider.Context context) {
        super(context, new RLSnailModel(context.bakeLayer(RLSnailModel.LAYER_LOCATION)), 0.25F);
    }

    @Override
    public ResourceLocation getTextureLocation(RLSnailEntity entity) {
        return entity.hasCustomName() && "Gary".equals(ChatFormatting.stripFormatting(entity.getCustomName().getString()))
                ? GARY : NORMAL;
    }
}
