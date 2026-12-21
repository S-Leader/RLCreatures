package keletu.rlcreatures.items;

import keletu.rlcreatures.entities.RLFlyingBugEntity;
import keletu.rlcreatures.init.RLEntityItems;
import keletu.rlcreatures.init.RLEntityTypes;
import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class BugHabitatItem extends Item {
    public BugHabitatItem() {
        super(new Properties().stacksTo(1));
    }

    public static boolean capture(RLFlyingBugEntity bug, Player player, InteractionHand hand) {
        ItemStack net = player.getItemInHand(hand);
        if (!net.is(RLEntityItems.BUG_NET.get()) || player.isCreative() || !bug.isAlive() || bug.isBaby()) {
            return false;
        }
        for (ItemStack habitat : player.getInventory().items) {
            if (!habitat.is(RLEntityItems.BUG_HABITAT.get()) || habitat.hasTag() && habitat.getTag().contains("Bug")) {
                continue;
            }
            if (!player.level().isClientSide) {
                CompoundTag tag = habitat.getOrCreateTag();
                tag.putString("Bug", EntityType.getKey(bug.getType()).getPath());
                tag.putInt("Type", bug.getVariant());
                if (bug.hasCustomName()) {
                    tag.putString("Name", bug.getCustomName().getString());
                }
                net.hurtAndBreak(1, player, owner -> owner.broadcastBreakEvent(hand));
                bug.discard();
            }
            return true;
        }
        return false;
    }

    @Override
    public String getDescriptionId(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        if (tag != null && tag.contains("Bug") && !tag.contains("Name")) {
            return getDescriptionId() + "_" + tag.getString("Bug");
        }
        return getDescriptionId();
    }

    @Override
    public Component getName(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        if (tag != null && tag.contains("Name")) {
            return Component.translatable(getDescriptionId()).append(" - ")
                    .append(Component.literal(tag.getString("Name")).withStyle(ChatFormatting.ITALIC));
        }
        return super.getName(stack);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        CompoundTag tag = stack.getTag();
        if (tag == null || !tag.contains("Bug")) {
            return InteractionResultHolder.fail(stack);
        }
        if (level.isClientSide) {
            return InteractionResultHolder.success(stack);
        }

        RLFlyingBugEntity bug = switch (tag.getString("Bug")) {
            case "butterfly" -> RLEntityTypes.BUTTERFLY.get().create(level);
            case "dragonfly" -> RLEntityTypes.DRAGONFLY.get().create(level);
            case "pixie" -> RLEntityTypes.PIXIE.get().create(level);
            default -> null;
        };
        if (bug == null) {
            return InteractionResultHolder.fail(stack);
        }

        Vec3 eye = player.getEyePosition();
        BlockHitResult hit = getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY);
        double distance = hit.getType() == HitResult.Type.MISS ? 2.0D : eye.distanceTo(hit.getLocation()) * 0.9D;
        Vec3 target = eye.add(player.getLookAngle().scale(distance));
        bug.moveTo(target.x, target.y, target.z, Mth.wrapDegrees(level.random.nextFloat() * 360.0F), 0.0F);
        bug.setVariant(tag.getInt("Type"));
        if (tag.contains("Name")) {
            bug.setCustomName(Component.literal(tag.getString("Name")));
        }
        if (!level.addFreshEntity(bug)) {
            return InteractionResultHolder.fail(stack);
        }
        stack.removeTagKey("Bug");
        stack.removeTagKey("Type");
        stack.removeTagKey("Name");
        return InteractionResultHolder.consume(stack);
    }
}
