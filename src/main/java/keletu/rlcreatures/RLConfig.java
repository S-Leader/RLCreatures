package keletu.rlcreatures;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.common.world.MobSpawnSettingsBuilder;

import java.util.List;

public class RLConfig {
    public static final ForgeConfigSpec COMMON_SPEC;
    public static final SpawnSettings DEER;
    public static final SpawnSettings TURKEY;
    public static final SpawnSettings BUTTERFLY;
    public static final SpawnSettings DRAGONFLY;
    public static final SpawnSettings PIXIE;
    public static final SpawnSettings SNAIL;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
        DEER = new SpawnSettings(builder, "deer", 8, 2, 4, List.of(
                "minecraft:birch_forest", "minecraft:old_growth_birch_forest",
                "minecraft:forest", "minecraft:windswept_forest",
                "minecraft:taiga", "minecraft:mega_taiga", "minecraft:old_growth_spruce_taiga",
                "minecraft:windswept_hills", "minecraft:windswept_gravelly_hills",
                "minecraft:dark_forest",
                "traverse:autumnal_woods", "traverse:snowy_coniferous_forest", "traverse:woodlands"));
        TURKEY = new SpawnSettings(builder, "turkey", 10, 3, 4, List.of(
                "minecraft:birch_forest", "minecraft:old_growth_birch_forest",
                "minecraft:forest", "minecraft:windswept_forest",
                "minecraft:taiga", "minecraft:mega_taiga", "minecraft:old_growth_spruce_taiga",
                "minecraft:windswept_hills", "minecraft:windswept_gravelly_hills",
                "minecraft:dark_forest",
                "traverse:autumnal_woods", "traverse:snowy_coniferous_forest", "traverse:woodlands"));
        BUTTERFLY = new SpawnSettings(builder, "butterfly", 1, 2, 4, List.of(
                "minecraft:plains", "minecraft:sunflower_plains", "minecraft:forest",
                "minecraft:flower_forest", "minecraft:jungle", "minecraft:sparse_jungle",
                "minecraft:cherry_grove", "minecraft:meadow"));
        DRAGONFLY = new SpawnSettings(builder, "dragonfly", 1, 1, 2, List.of(
                "minecraft:swamp", "minecraft:mangrove_swamp",
                "traverse:lush_swamp"));
        PIXIE = new SpawnSettings(builder, "pixie", 1, 1, 1, List.of(
                "minecraft:flower_forest"));
        SNAIL = new SpawnSettings(builder, "snail", 1, 1, 1, List.of(
                "minecraft:swamp", "minecraft:mangrove_swamp",
                "traverse:lush_swamp"));
        COMMON_SPEC = builder.build();
    }

    public static class SpawnSettings {
        public final ForgeConfigSpec.BooleanValue enabled;
        private final ForgeConfigSpec.IntValue weight;
        private final ForgeConfigSpec.IntValue min;
        private final ForgeConfigSpec.IntValue max;
        private final ForgeConfigSpec.ConfigValue<List<? extends String>> biomes;

        private SpawnSettings(ForgeConfigSpec.Builder builder, String name, int weight, int min, int max, List<String> biomes) {
            builder.push(name);
            enabled = builder.define("enabled", true);
            this.weight = builder.defineInRange("weight", weight, 0, Integer.MAX_VALUE);
            this.min = builder.defineInRange("minGroupSize", min, 0, Integer.MAX_VALUE);
            this.max = builder.defineInRange("maxGroupSize", max, 0, Integer.MAX_VALUE);
            this.biomes = builder.defineListAllowEmpty("biomes", biomes,
                    value -> value instanceof String id && ResourceLocation.tryParse(id) != null);
            builder.pop();
        }

        public void addSpawn(MobSpawnSettingsBuilder spawns, String biome, EntityType<?> type) {
            if (enabled.get() && weight.get() > 0 && max.get() > 0 && biomes.get().contains(biome)) {
                int minimum = Math.max(1, min.get());
                spawns.addSpawn(type.getCategory(), new MobSpawnSettings.SpawnerData(type, weight.get(),
                        minimum, Math.max(minimum, max.get())));
            }
        }
    }
}
