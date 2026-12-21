package keletu.rlcreatures.entities;

import keletu.rlcreatures.RLConfig;
import keletu.rlcreatures.init.RLEntitySounds;
import keletu.rlcreatures.init.RLEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class RLTurkeyEntity extends Animal {
    private static final Ingredient FOOD_ITEMS = Ingredient.of(Items.WHEAT_SEEDS, Items.MELON_SEEDS, Items.PUMPKIN_SEEDS, Items.BEETROOT_SEEDS, Items.TORCHFLOWER_SEEDS, Items.PITCHER_POD);
    private static final EntityDataAccessor<Boolean> TYPE = SynchedEntityData.defineId(RLTurkeyEntity.class, EntityDataSerializers.BOOLEAN);
    public float flap;
    public float flapSpeed;
    public float oFlapSpeed;
    public float oFlap;
    public float flapping = 1.0F;

    public RLTurkeyEntity(EntityType<? extends Animal> type, Level level) {
        super(type, level);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(TYPE, true);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new PanicGoal(this, 1.0D));
        this.goalSelector.addGoal(2, new BreedGoal(this, 1.0D));
        this.goalSelector.addGoal(3, new TemptGoal(this, 1.0D, FOOD_ITEMS, false));
        this.goalSelector.addGoal(4, new FollowParentGoal(this, 1.1D));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(6, new RandomLookAroundGoal(this));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 7.0D).add(Attributes.MOVEMENT_SPEED, 0.25D);
    }

    @Override
    public void tick() {
        super.tick();
        if (!level().isClientSide && !RLConfig.TURKEY.enabled.get()) {
            discard();
        }
    }

    @Override
    public void aiStep() {
        super.aiStep();
        this.oFlap = this.flap;
        this.oFlapSpeed = this.flapSpeed;
        this.flapSpeed += (this.onGround() ? -1.0F : 4.0F) * 0.3F;
        this.flapSpeed = Mth.clamp(this.flapSpeed, 0.0F, 1.0F);
        if (!this.onGround() && this.flapping < 1.0F) {
            this.flapping = 1.0F;
        }

        this.flapping *= 0.9F;
        Vec3 vec3 = this.getDeltaMovement();
        if (!this.onGround() && vec3.y < 0.0D) {
            this.setDeltaMovement(vec3.multiply(1.0D, 0.6D, 1.0D));
        }

        this.flap += this.flapping * 2.0F;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return RLEntitySounds.TURKEY_AMBIENT.get();
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return RLEntitySounds.TURKEY_HURT.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return RLEntitySounds.TURKEY_DEAD.get();
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState blockIn) {
        this.playSound(RLEntitySounds.TURKEY_WALK.get(), 0.15F, 1.0F);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tagCompound) {
        super.addAdditionalSaveData(tagCompound);
        tagCompound.putBoolean("TurkeyGender", this.getTurkeyGender());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tagCompund) {
        super.readAdditionalSaveData(tagCompund);
        this.setTurkeyGender(tagCompund.getBoolean("TurkeyGender"));
    }

    @Override
    public boolean isFood(ItemStack pStack) {
        return FOOD_ITEMS.test(pStack);
    }

    protected boolean canMate() {
        return !this.isBaby() && this.getHealth() >= this.getMaxHealth() && this.isInLove();
    }

    @Override
    public boolean canMate(Animal otherAnimal) {
        if (otherAnimal instanceof RLTurkeyEntity turkey) {
            if (this.getTurkeyGender() != turkey.getTurkeyGender()) {
                return this.canMate() && turkey.canMate();
            }
        }

        return false;
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor accessor, DifficultyInstance difficulty, MobSpawnType type, SpawnGroupData livingdata, CompoundTag compoundTag) {
        livingdata = super.finalizeSpawn(accessor, difficulty, type, livingdata, compoundTag);
        boolean i = this.level().random.nextBoolean();

        livingdata = new RLTurkeyEntity.TurkeyTypeData(i);
        this.setTurkeyGender(i);

        return livingdata;
    }

    @Override
    public @Nullable AgeableMob getBreedOffspring(ServerLevel pLevel, AgeableMob pOtherParent) {
        return RLEntityTypes.TURKEY.get().create(pLevel);
    }

    public boolean getTurkeyGender() {
        return this.entityData.get(TYPE);
    }

    public void setTurkeyGender(boolean turkeyTypeId) {
        this.entityData.set(TYPE, turkeyTypeId);
    }

    public record TurkeyTypeData(boolean typeData) implements SpawnGroupData {
    }
}