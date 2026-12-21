package keletu.rlcreatures.init;

import keletu.rlcreatures.RLCreatures;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class RLEntityTabs {
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, RLCreatures.MODID);

    public static final RegistryObject<CreativeModeTab> TAB = TABS.register("rlcreatures",
            () -> CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)
                    .icon(() -> new ItemStack(Items.WHEAT))
                    .title(Component.translatable("creativetab.rlcreatures"))
                    .displayItems((params, output) -> RLEntityItems.ITEMS.getEntries().forEach(ro -> output.accept(ro.get())))
                    .build()
    );
}
