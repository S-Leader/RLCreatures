package keletu.rlcreatures.init;

import keletu.rlcreatures.RLCreatures;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class RLEntitySounds {

    public static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(Registries.SOUND_EVENT, RLCreatures.MODID);

    public static final RegistryObject<SoundEvent> DEER_WALK =
            SOUNDS.register("deer_walk", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(RLCreatures.MODID, "deer_walk")));
    public static final RegistryObject<SoundEvent> DEER_HURT =
            SOUNDS.register("deer_hurt", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(RLCreatures.MODID, "deer_hurt")));
    public static final RegistryObject<SoundEvent> DEER_DEAD =
            SOUNDS.register("deer_dead", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(RLCreatures.MODID, "deer_dead")));


    public static final RegistryObject<SoundEvent> TURKEY_AMBIENT =
            SOUNDS.register("turkey_ambient", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(RLCreatures.MODID, "turkey_ambient")));
    public static final RegistryObject<SoundEvent> TURKEY_WALK =
            SOUNDS.register("turkey_walk", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(RLCreatures.MODID, "turkey_walk")));
    public static final RegistryObject<SoundEvent> TURKEY_HURT =
            SOUNDS.register("turkey_hurt", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(RLCreatures.MODID, "turkey_hurt")));
    public static final RegistryObject<SoundEvent> TURKEY_DEAD =
            SOUNDS.register("turkey_dead", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(RLCreatures.MODID, "turkey_dead")));

    public static final RegistryObject<SoundEvent> PIXIE_AMBIENT =
            SOUNDS.register("pixie_ambient", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(RLCreatures.MODID, "pixie_ambient")));
    public static final RegistryObject<SoundEvent> PIXIE_HURT =
            SOUNDS.register("pixie_hurt", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(RLCreatures.MODID, "pixie_hurt")));
    public static final RegistryObject<SoundEvent> DRAGONFLY_AMBIENT =
            SOUNDS.register("dragonfly_ambient", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(RLCreatures.MODID, "dragonfly_ambient")));
}
