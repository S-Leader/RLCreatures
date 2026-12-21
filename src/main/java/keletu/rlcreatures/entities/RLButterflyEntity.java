package keletu.rlcreatures.entities;

import keletu.rlcreatures.RLConfig;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;

public class RLButterflyEntity extends RLFlyingBugEntity {
    public RLButterflyEntity(EntityType<? extends RLButterflyEntity> type, Level level) {
        super(type, level, "ButterflyType", 5, RLConfig.BUTTERFLY);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 1.0D);
    }

    public int getButterflyType() {
        return getVariant();
    }

    public void setButterflyType(int type) {
        setVariant(type);
    }

    @Override
    protected boolean chooseFlightTarget() {
        return tryRandomDirection(2.0D, 1.0D, 0.1D)
                || tryRandomDirection(2.0D, 1.0D, 0.1D)
                || tryAxisDirections(1.0D, 1.0D);
    }
}
