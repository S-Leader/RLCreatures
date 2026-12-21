package keletu.rlcreatures.entities;

import keletu.rlcreatures.RLConfig;
import keletu.rlcreatures.init.RLEntitySounds;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;

public class RLDragonflyEntity extends RLFlyingBugEntity {
    public RLDragonflyEntity(EntityType<? extends RLDragonflyEntity> type, Level level) {
        super(type, level, "DragonflyType", 4, RLConfig.DRAGONFLY);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 1.0D);
    }

    public int getDragonflyType() {
        return getVariant();
    }

    public void setDragonflyType(int type) {
        setVariant(type);
    }

    @Override
    protected boolean chooseFlightTarget() {
        return tryRandomDirection(10.0D, 0.25D, 0.0D)
                || tryRandomDirection(10.0D, 0.25D, 0.0D)
                || tryAxisDirections(10.0D, 2.5D);
    }

    @Override
    protected double courseCheckRange() {
        return 1.0D;
    }

    @Override
    protected int pauseAfterFlight() {
        return random.nextInt(30) + 15;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return RLEntitySounds.DRAGONFLY_AMBIENT.get();
    }

    @Override
    public int getAmbientSoundInterval() {
        return 80;
    }

    @Override
    public void playAmbientSound() {
        playSound(getAmbientSound(), 0.5F, 1.0F);
    }
}
