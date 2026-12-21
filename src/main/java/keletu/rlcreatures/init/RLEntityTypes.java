package keletu.rlcreatures.init;

import com.mojang.serialization.Codec;
import keletu.rlcreatures.RLConfig;
import keletu.rlcreatures.RLCreatures;
import keletu.rlcreatures.entities.*;
import keletu.rlcreatures.models.render.*;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.common.world.BiomeModifier;
import net.minecraftforge.common.world.MobSpawnSettingsBuilder;
import net.minecraftforge.common.world.ModifiableBiomeInfo;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class RLEntityTypes {
    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, RLCreatures.MODID);
    public static final DeferredRegister<Codec<? extends BiomeModifier>> BIOME_MODIFIERS =
            DeferredRegister.create(ForgeRegistries.Keys.BIOME_MODIFIER_SERIALIZERS, RLCreatures.MODID);
    private static final RegistryObject<Codec<CreatureSpawns>> SPAWNS = BIOME_MODIFIERS.register("creature_spawns",
            () -> Codec.unit(CreatureSpawns.INSTANCE));

    public static final RegistryObject<EntityType<RLDeerEntity>> DEER = RLEntityTypes.ENTITIES
            .register("deer", () -> EntityType.Builder.of(RLDeerEntity::new, MobCategory.CREATURE)
                    .sized(1.0F, 1.6F)
                    .clientTrackingRange(8).build(RLCreatures.MODID + ".deer"));
    public static final RegistryObject<EntityType<RLTurkeyEntity>> TURKEY = RLEntityTypes.ENTITIES
            .register("turkey", () -> EntityType.Builder.of(RLTurkeyEntity::new, MobCategory.CREATURE)
                    .sized(0.9F, 1.0F)
                    .clientTrackingRange(8).build(RLCreatures.MODID + ".turkey"));
    public static final RegistryObject<EntityType<RLPixieEntity>> PIXIE = ENTITIES.register("pixie",
            () -> EntityType.Builder.of(RLPixieEntity::new, MobCategory.AMBIENT).sized(0.7F, 0.7F)
                    .clientTrackingRange(5).updateInterval(3).build(RLCreatures.MODID + ":pixie"));
    public static final RegistryObject<EntityType<RLSnailEntity>> SNAIL = ENTITIES.register("snail",
            () -> EntityType.Builder.of(RLSnailEntity::new, MobCategory.AMBIENT).sized(0.5F, 0.5F)
                    .clientTrackingRange(5).updateInterval(3).build(RLCreatures.MODID + ":snail"));
    public static final RegistryObject<EntityType<RLButterflyEntity>> BUTTERFLY = ENTITIES.register("butterfly",
            () -> EntityType.Builder.of(RLButterflyEntity::new, MobCategory.AMBIENT).sized(0.7F, 0.7F)
                    .clientTrackingRange(5).updateInterval(3).build(RLCreatures.MODID + ":butterfly"));
    public static final RegistryObject<EntityType<RLDragonflyEntity>> DRAGONFLY = ENTITIES.register("dragonfly",
            () -> EntityType.Builder.of(RLDragonflyEntity::new, MobCategory.AMBIENT).sized(0.7F, 0.7F)
                    .clientTrackingRange(5).updateInterval(3).build(RLCreatures.MODID + ":dragonfly"));

    public static void registerEntityAttributes(EntityAttributeCreationEvent event) {
        event.put(DEER.get(), RLDeerEntity.createAttributes().build());
        event.put(TURKEY.get(), RLTurkeyEntity.createAttributes().build());
        event.put(PIXIE.get(), RLPixieEntity.createAttributes().build());
        event.put(SNAIL.get(), RLSnailEntity.createAttributes().build());
        event.put(BUTTERFLY.get(), RLButterflyEntity.createAttributes().build());
        event.put(DRAGONFLY.get(), RLDragonflyEntity.createAttributes().build());
    }

    public static void registerSpawnPlacements(SpawnPlacementRegisterEvent event) {
        Heightmap.Types heightmap = Heightmap.Types.MOTION_BLOCKING_NO_LEAVES;
        SpawnPlacementRegisterEvent.Operation replace = SpawnPlacementRegisterEvent.Operation.REPLACE;
        event.register(PIXIE.get(), SpawnPlacements.Type.ON_GROUND, heightmap, RLEntityTypes::canSpawnFlyingBug, replace);
        event.register(BUTTERFLY.get(), SpawnPlacements.Type.ON_GROUND, heightmap, RLEntityTypes::canSpawnFlyingBug, replace);
        event.register(DRAGONFLY.get(), SpawnPlacements.Type.ON_GROUND, heightmap, RLEntityTypes::canSpawnFlyingBug, replace);
        event.register(SNAIL.get(), SpawnPlacements.Type.ON_GROUND, heightmap, Mob::checkMobSpawnRules, replace);
    }

    private static boolean canSpawnFlyingBug(EntityType<? extends Mob> type, ServerLevelAccessor level,
                                             MobSpawnType reason, BlockPos pos, RandomSource random) {
        return pos.getY() > level.getSeaLevel() && pos.getY() < 90 && level.getMaxLocalRawBrightness(pos) > 8
                && Mob.checkMobSpawnRules(type, level, reason, pos, random);
    }

    private enum CreatureSpawns implements BiomeModifier {
        INSTANCE;

        @Override
        public void modify(Holder<Biome> biome, Phase phase, ModifiableBiomeInfo.BiomeInfo.Builder builder) {
            if (phase != Phase.ADD || biome.unwrapKey().isEmpty()) {
                return;
            }
            String id = biome.unwrapKey().get().location().toString();
            MobSpawnSettingsBuilder spawns = builder.getMobSpawnSettings();
            RLConfig.DEER.addSpawn(spawns, id, DEER.get());
            RLConfig.TURKEY.addSpawn(spawns, id, TURKEY.get());
            RLConfig.PIXIE.addSpawn(spawns, id, PIXIE.get());
            RLConfig.SNAIL.addSpawn(spawns, id, SNAIL.get());
            RLConfig.BUTTERFLY.addSpawn(spawns, id, BUTTERFLY.get());
            RLConfig.DRAGONFLY.addSpawn(spawns, id, DRAGONFLY.get());
        }

        @Override
        public Codec<? extends BiomeModifier> codec() {
            return SPAWNS.get();
        }
    }

    @OnlyIn(Dist.CLIENT)
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(DEER.get(), RLDeerRenderer::new);
        event.registerEntityRenderer(TURKEY.get(), RLTurkeyRenderer::new);
        event.registerEntityRenderer(PIXIE.get(), RLPixieRenderer::new);
        event.registerEntityRenderer(SNAIL.get(), RLSnailRenderer::new);
        event.registerEntityRenderer(BUTTERFLY.get(), RLButterflyRenderer::new);
        event.registerEntityRenderer(DRAGONFLY.get(), RLDragonflyRenderer::new);
    }
}
