package keletu.rlcreatures.entities;

import keletu.rlcreatures.RLConfig;
import keletu.rlcreatures.init.RLEntitySounds;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class RLPixieEntity extends RLFlyingBugEntity {
    private static final DustParticleOptions[] TRAILS = {
            new DustParticleOptions(Vec3.fromRGB24(0xFF80FF).toVector3f(), 1.0F),
            new DustParticleOptions(Vec3.fromRGB24(0x80EAFF).toVector3f(), 1.0F),
            new DustParticleOptions(Vec3.fromRGB24(0x9180FF).toVector3f(), 1.0F)
    };

    public RLPixieEntity(EntityType<? extends RLPixieEntity> type, Level level) {
        super(type, level, "PixieType", 3, RLConfig.PIXIE);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 2.0D);
    }

    public int getPixieType() {
        return getVariant();
    }

    public void setPixieType(int type) {
        setVariant(type);
    }

    @Override
    protected boolean chooseFlightTarget() {
        return tryRandomDirection(6.0D, 1.0D, 0.1D)
                || tryRandomDirection(2.0D, 1.0D, 0.1D)
                || tryAxisDirections(1.0D, 1.0D);
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return RLEntitySounds.PIXIE_AMBIENT.get();
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return RLEntitySounds.PIXIE_HURT.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return RLEntitySounds.PIXIE_HURT.get();
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (level().isClientSide && random.nextInt(4) == 0) {
            level().addParticle(TRAILS[getPixieType()], getRandomX(0.5D), getRandomY(), getRandomZ(0.5D),
                    random.nextDouble() * 0.06D - 0.03D, -0.02D, random.nextDouble() * 0.06D - 0.03D);
        }
    }
}
