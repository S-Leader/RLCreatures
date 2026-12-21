package keletu.rlcreatures;

import com.mojang.logging.LogUtils;
import keletu.rlcreatures.init.RLEntityItems;
import keletu.rlcreatures.init.RLEntitySounds;
import keletu.rlcreatures.init.RLEntityTabs;
import keletu.rlcreatures.init.RLEntityTypes;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(RLCreatures.MODID)
public class RLCreatures {
    public static final String MODID = "rlcreatures";
    public static final Logger LOGGER = LogUtils.getLogger();

    public RLCreatures() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        RLEntityItems.ITEMS.register(modEventBus);
        RLEntityTypes.ENTITIES.register(modEventBus);
        RLEntitySounds.SOUNDS.register(modEventBus);
        RLEntityTypes.BIOME_MODIFIERS.register(modEventBus);
        modEventBus.addListener(RLEntityTypes::registerEntityAttributes);
        modEventBus.addListener(RLEntityTypes::registerSpawnPlacements);

        RLEntityTabs.TABS.register(modEventBus);

        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, RLConfig.COMMON_SPEC);
    }
}
