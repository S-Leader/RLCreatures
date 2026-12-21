package keletu.rlcreatures.event;

import keletu.rlcreatures.RLCreatures;
import keletu.rlcreatures.init.RLEntityItems;
import keletu.rlcreatures.init.RLEntityTypes;
import keletu.rlcreatures.models.RLButterflyModel;
import keletu.rlcreatures.models.RLDeerModel;
import keletu.rlcreatures.models.RLDragonflyModel;
import keletu.rlcreatures.models.RLPixieModel;
import keletu.rlcreatures.models.RLSnailModel;
import keletu.rlcreatures.models.RLTurkeyModel;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = RLCreatures.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientEvents {

    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(RLDeerModel.LAYER_LOCATION, RLDeerModel::createBodyLayer);
        event.registerLayerDefinition(RLTurkeyModel.LAYER_LOCATION, RLTurkeyModel::createBodyLayer);
        event.registerLayerDefinition(RLPixieModel.LAYER_LOCATION, RLPixieModel::createBodyLayer);
        event.registerLayerDefinition(RLSnailModel.LAYER_LOCATION, RLSnailModel::createBodyLayer);
        event.registerLayerDefinition(RLButterflyModel.LAYER_LOCATION, RLButterflyModel::createBodyLayer);
        event.registerLayerDefinition(RLDragonflyModel.LAYER_LOCATION, RLDragonflyModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerItemProperties(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            Item habitat = RLEntityItems.BUG_HABITAT.get();
            ItemProperties.register(habitat, new ResourceLocation(RLCreatures.MODID, "bug"), (stack, level, entity, seed) -> {
                if (!stack.hasTag()) {
                    return 0;
                }
                return switch (stack.getTag().getString("Bug")) {
                    case "butterfly" -> 1;
                    case "dragonfly" -> 2;
                    case "pixie" -> 3;
                    default -> 0;
                };
            });
            ItemProperties.register(habitat, new ResourceLocation(RLCreatures.MODID, "variant"), (stack, level, entity, seed) ->
                    stack.hasTag() && stack.getTag().contains("Bug") ? stack.getTag().getInt("Type") + 1 : 0);
        });
    }

    @SubscribeEvent
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        RLEntityTypes.registerRenderers(event);
    }
}
