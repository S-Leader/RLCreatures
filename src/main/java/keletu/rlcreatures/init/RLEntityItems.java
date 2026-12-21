package keletu.rlcreatures.init;

import keletu.rlcreatures.RLCreatures;
import keletu.rlcreatures.items.BugHabitatItem;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class RLEntityItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, RLCreatures.MODID);

    public static final RegistryObject<Item> BUG_NET = ITEMS.register("bug_net", () -> new Item(new Item.Properties().durability(64)));
    public static final RegistryObject<BugHabitatItem> BUG_HABITAT = ITEMS.register("bug_habitat", BugHabitatItem::new);
    public static final RegistryObject<Item> PIXIE_DUST = ITEMS.register("pixie_dust", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SNAIL_SHELL = ITEMS.register("snail_shell", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> TURKEY_LEG_RAW = ITEMS.register("turkey_leg_raw",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(1).saturationMod(0.25F).meat()
                    .effect(() -> new MobEffectInstance(MobEffects.HUNGER, 600), 0.3F).build())));
    public static final RegistryObject<Item> TURKEY_LEG_COOKED = ITEMS.register("turkey_leg_cooked",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(5).saturationMod(0.5F).meat().build())));
    public static final RegistryObject<Item> VENISON_RAW = ITEMS.register("venison_raw",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(3).saturationMod(0.3F).meat().build())));
    public static final RegistryObject<Item> VENISON_COOKED = ITEMS.register("venison_cooked",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(8).saturationMod(0.8F).meat().build())));

    public static final RegistryObject<Item> DEER_SPAWN_EGG = ITEMS.register("deer_spawn_egg",
            () -> new ForgeSpawnEggItem(RLEntityTypes.DEER, 0x634a29, 0xccbfae, new Item.Properties()));
    public static final RegistryObject<Item> TURKEY_SPAWN_EGG = ITEMS.register("turkey_spawn_egg",
            () -> new ForgeSpawnEggItem(RLEntityTypes.TURKEY, 0x402b16, 0xb5b4b1, new Item.Properties()));
    public static final RegistryObject<Item> BUTTERFLY_SPAWN_EGG = ITEMS.register("butterfly_spawn_egg",
            () -> new ForgeSpawnEggItem(RLEntityTypes.BUTTERFLY, 0x282828, 0xEF6F1F, new Item.Properties()));
    public static final RegistryObject<Item> DRAGONFLY_SPAWN_EGG = ITEMS.register("dragonfly_spawn_egg",
            () -> new ForgeSpawnEggItem(RLEntityTypes.DRAGONFLY, 0x34406D, 0x51A1CC, new Item.Properties()));
    public static final RegistryObject<Item> PIXIE_SPAWN_EGG = ITEMS.register("pixie_spawn_egg",
            () -> new ForgeSpawnEggItem(RLEntityTypes.PIXIE, 0xFF99E9, 0xFFFFFF, new Item.Properties()));
    public static final RegistryObject<Item> SNAIL_SPAWN_EGG = ITEMS.register("snail_spawn_egg",
            () -> new ForgeSpawnEggItem(RLEntityTypes.SNAIL, 0xA694BC, 0xCDA26E, new Item.Properties()));
}
