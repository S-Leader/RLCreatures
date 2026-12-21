package keletu.rlcreatures.entities;

import keletu.rlcreatures.RLConfig;
import keletu.rlcreatures.items.BugHabitatItem;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.FlyingMob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.animal.FlyingAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

public abstract class RLFlyingBugEntity extends FlyingMob implements FlyingAnimal {
    private static final EntityDataAccessor<Byte> TYPE = SynchedEntityData.defineId(RLFlyingBugEntity.class, EntityDataSerializers.BYTE);
    private final String typeKey;
    private final int variantCount;
    private final RLConfig.SpawnSettings settings;

    protected RLFlyingBugEntity(EntityType<? extends RLFlyingBugEntity> type, Level level, String typeKey,
                                int variantCount, RLConfig.SpawnSettings settings) {
        super(type, level);
        this.typeKey = typeKey;
        this.variantCount = variantCount;
        this.settings = settings;
        moveControl = new BugMoveControl();
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(3, new RandomFlightGoal());
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(TYPE, (byte) 0);
    }

    public int getVariant() {
        return entityData.get(TYPE);
    }

    public void setVariant(int variant) {
        entityData.set(TYPE, (byte) (variant >= 0 && variant < variantCount ? variant : 0));
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt(typeKey, getVariant());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setVariant(tag.getInt(typeKey));
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason,
                                        SpawnGroupData group, CompoundTag tag) {
        SpawnGroupData data = super.finalizeSpawn(level, difficulty, reason, group, tag);
        setVariant(random.nextInt(variantCount));
        return data;
    }

    @Override
    public void tick() {
        super.tick();
        if (!level().isClientSide && !settings.enabled.get()) {
            discard();
        }
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (BugHabitatItem.capture(this, player, hand)) {
            return InteractionResult.sidedSuccess(level().isClientSide);
        }
        return super.mobInteract(player, hand);
    }

    @Override
    public boolean isFlying() {
        return !onGround();
    }

    @Override
    public boolean canBeLeashed(Player player) {
        return false;
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    protected void pushEntities() {
    }

    @Override
    protected MovementEmission getMovementEmission() {
        return MovementEmission.NONE;
    }

    @Override
    public boolean isIgnoringBlockTriggers() {
        return true;
    }

    @Override
    public boolean causeFallDamage(float distance, float multiplier, DamageSource source) {
        return false;
    }

    protected abstract boolean chooseFlightTarget();

    protected boolean tryRandomDirection(double distance, double verticalScale, double downwardBias) {
        double dx = (random.nextDouble() * 2.0D - 1.0D) * distance;
        double dy = (random.nextDouble() * 2.0D - 1.0D - downwardBias) * distance * verticalScale;
        double dz = (random.nextDouble() * 2.0D - 1.0D) * distance;
        return tryFlying(new Vec3(dx, dy, dz));
    }

    protected boolean tryAxisDirections(double horizontal, double vertical) {
        for (Direction direction : Direction.allShuffled(random)) {
            double distance = random.nextDouble() * (direction.getAxis().isVertical() ? vertical : horizontal);
            if (tryFlying(Vec3.atLowerCornerOf(direction.getNormal()).scale(distance))) {
                return true;
            }
        }
        return false;
    }

    private boolean tryFlying(Vec3 offset) {
        if (!isPathClear(offset, 5.0D)) {
            return false;
        }
        Vec3 target = position().add(offset);
        moveControl.setWantedPosition(target.x, target.y, target.z, 1.0D);
        return true;
    }

    private boolean isPathClear(Vec3 offset, double range) {
        double distance = Math.min(offset.length(), range);
        Vec3 direction = offset.normalize();
        for (double step = 0.5D; step < distance; step++) {
            if (!level().noCollision(this, getBoundingBox().move(direction.scale(step)))) {
                return false;
            }
        }
        return level().noCollision(this, getBoundingBox().move(direction.scale(distance)));
    }

    protected double courseCheckRange() {
        return 5.0D;
    }

    protected int pauseAfterFlight() {
        return 0;
    }

    private class BugMoveControl extends MoveControl {
        private int courseChangeCooldown;

        BugMoveControl() {
            super(RLFlyingBugEntity.this);
        }

        @Override
        public void tick() {
            if (!hasWanted() || courseChangeCooldown-- > 0) {
                return;
            }
            courseChangeCooldown += random.nextInt(2) + 2;
            Vec3 offset = new Vec3(wantedX, wantedY, wantedZ).subtract(position());
            setDeltaMovement(getDeltaMovement().add(offset.normalize().scale(0.1D)));
            setYRot(-(float) Math.atan2(offset.x, offset.z) * Mth.RAD_TO_DEG);
            yBodyRot = getYRot();
            if (offset.lengthSqr() < 0.09D || !isPathClear(offset, courseCheckRange())) {
                operation = Operation.WAIT;
                courseChangeCooldown += pauseAfterFlight();
            }
        }
    }

    private class RandomFlightGoal extends Goal {
        RandomFlightGoal() {
            setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            return !moveControl.hasWanted();
        }

        @Override
        public boolean canContinueToUse() {
            return false;
        }

        @Override
        public void start() {
            chooseFlightTarget();
        }
    }
}
