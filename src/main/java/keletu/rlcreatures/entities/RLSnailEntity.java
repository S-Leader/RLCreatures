package keletu.rlcreatures.entities;

import keletu.rlcreatures.RLConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public class RLSnailEntity extends PathfinderMob {
    public RLSnailEntity(EntityType<? extends RLSnailEntity> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 3.0D).add(Attributes.MOVEMENT_SPEED, 0.1D);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new RandomStrollGoal(this, 0.6D));
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        playSound(SoundEvents.SLIME_BLOCK_STEP, 0.05F, 1.0F);
    }

    @Override
    protected float getSoundVolume() {
        return 0.2F;
    }

    @Override
    public boolean canBreatheUnderwater() {
        return true;
    }

    @Override
    public void tick() {
        super.tick();
        if (!level().isClientSide && !RLConfig.SNAIL.enabled.get()) {
            discard();
        }
    }
}
