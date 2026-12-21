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
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class RLDeerEntity extends Animal {
    private static final Item TEMPTATION_ITEMS = Items.APPLE;
    private static final EntityDataAccessor<Boolean> MALE = SynchedEntityData.defineId(RLDeerEntity.class, EntityDataSerializers.BOOLEAN);

    public RLDeerEntity(EntityType<? extends Animal> type, Level level) {
        super(type, level);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(MALE, true);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new PanicGoal(this, 2.0D));
        this.goalSelector.addGoal(2, new BreedGoal(this, 1.0D));
        this.goalSelector.addGoal(3, new TemptGoal(this, 0.8D, Ingredient.of(Items.APPLE), true));
        this.goalSelector.addGoal(4, new FollowParentGoal(this, 1.25D));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(6, new AvoidEntityGoal<>(this, Player.class, 5.0F, 2.0D, 2.5D));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 9.0D).add(Attributes.MOVEMENT_SPEED, 0.2D);
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return RLEntitySounds.DEER_HURT.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return RLEntitySounds.DEER_DEAD.get();
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState blockIn) {
        this.playSound(RLEntitySounds.DEER_WALK.get(), 0.15F, 1.0F);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tagCompound) {
        super.addAdditionalSaveData(tagCompound);
        tagCompound.putBoolean("DeerGender", this.getDeerGender());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tagCompund) {
        super.readAdditionalSaveData(tagCompund);
        this.setDeerGender(tagCompund.getBoolean("DeerGender"));
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return TEMPTATION_ITEMS.equals(stack.getItem());
    }

    protected boolean canMate() {
        return !this.isBaby() && this.getHealth() >= this.getMaxHealth() && this.isInLove();
    }

    @Override
    public boolean canMate(Animal animal) {
        if (animal instanceof RLDeerEntity deer) {
            if (this.getDeerGender() != deer.getDeerGender()) {
                return this.canMate() && deer.canMate();
            }
        }

        return false;
    }

    @Override
    public void tick() {
        super.tick();
        if (!level().isClientSide && !RLConfig.DEER.enabled.get()) {
            discard();
        }
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor accessor, DifficultyInstance difficulty, MobSpawnType type, SpawnGroupData livingdata, CompoundTag compoundTag) {
        livingdata = super.finalizeSpawn(accessor, difficulty, type, livingdata, compoundTag);
        boolean gender = this.level().random.nextBoolean();
        int ii = this.level().random.nextInt(5);

        livingdata = new RLDeerEntity.DeerTypeData(gender);
        this.setDeerGender(gender);

        if (ii == 0) {
            this.setAge(-24000);
        }

        return livingdata;
    }

    @Override
    public @Nullable AgeableMob getBreedOffspring(ServerLevel level, AgeableMob parent) {
        return RLEntityTypes.DEER.get().create(level);
    }

    public boolean getDeerGender() {
        return this.entityData.get(MALE);
    }

    public void setDeerGender(boolean gender) {
        this.entityData.set(MALE, gender);
    }

    public record DeerTypeData(boolean gender) implements SpawnGroupData {
    }
}