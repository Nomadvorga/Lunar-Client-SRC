package dev.renderhud.deobfuscated.model;

import dev.lunarmodules.modules.onesevenvisuals.Item;
import dev.lunarmodules.modules.onesevenvisuals.ModernItems;
import dev.lunarmodules.modules.onesevenvisuals.SneakAnimation;
import dev.renderhud.deobfuscated.model.mixin.PlayerPoseAccess;
import net.minecraft.block.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.*;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.HitResult;

import java.util.EnumSet;
import java.util.IdentityHashMap;

public final class OldVisualsNative {
    private OldVisualsNative() {}
    public static void tick(MinecraftClient c) {
        ModelModules.VISUALS.sneakTick(true, 1.0f);
        if (c.player == null || c.currentScreen != null || c.isPaused()) return;
        var context = context(c, new IdentityHashMap<>());
        if (ModelModules.VISUALS.modernItems.attackInput(context, c.options.attackKey.isPressed(), c.crosshairTarget != null && c.crosshairTarget.getType() == HitResult.Type.BLOCK) != 0)
            c.player.swingHand(Hand.MAIN_HAND, false);
    }
    public static ModernItems.Context context(MinecraftClient c, IdentityHashMap<net.minecraft.item.Item, Item> values) {
        var p = c.player;
        return new ModernItems.Context(p != null, p == null ? null : item(p.getMainHandStack(), p, values), false,
                c.options.useKey.isPressed(), p == null ? null : item(p.getOffHandStack(), p, values),
                p == null ? null : item(p.getActiveItem(), p, values), p != null && p.isUsingItem());
    }
    public static Item item(ItemStack stack, LivingEntity entity, IdentityHashMap<net.minecraft.item.Item, Item> values) {
        return values.computeIfAbsent(stack.getItem(), key -> {
            EnumSet<Item.Trait> traits = EnumSet.noneOf(Item.Trait.class);
            if (key instanceof FishingRodItem) traits.add(Item.Trait.ROD);
            if (key instanceof OnAStickItem) traits.add(Item.Trait.CARROT_ON_STICK);
            if (stack.isIn(ItemTags.SWORDS)) traits.add(Item.Trait.SWORD);
            if (stack.isIn(ItemTags.PICKAXES) || stack.isIn(ItemTags.AXES) || stack.isIn(ItemTags.SHOVELS) || stack.isIn(ItemTags.HOES)) traits.add(Item.Trait.BASIC_TOOL);
            if (key == Items.BOW) traits.add(Item.Trait.BOW);
            if (key == Items.STICK) traits.add(Item.Trait.STICK);
            if (key == Items.BONE) traits.add(Item.Trait.BONE);
            if (key == Items.BLAZE_ROD) traits.add(Item.Trait.BLAZE_ROD);
            if (key == Items.SHIELD) traits.add(Item.Trait.SHIELD);
            boolean cube = false;
            if (key instanceof BlockItem b) {
                Block block = b.getBlock();
                if (block instanceof CarpetBlock) traits.add(Item.Trait.CARPET);
                if (block instanceof DoorBlock) traits.add(Item.Trait.DOOR);
                if (block instanceof TrapdoorBlock) traits.add(Item.Trait.TRAPDOOR);
                if (block instanceof AnvilBlock) traits.add(Item.Trait.ANVIL);
                if (block instanceof FenceBlock) traits.add(Item.Trait.FENCE);
                if (block instanceof BedBlock) traits.add(Item.Trait.BED);
                cube = entity != null && block.getDefaultState().isFullCube(entity.getWorld(), entity.getBlockPos());
            }
            Item.Action action = switch (stack.getUseAction()) { case EAT -> Item.Action.EAT; case DRINK -> Item.Action.DRINK; case BLOCK -> Item.Action.BLOCK; case BOW -> Item.Action.BOW; case NONE -> Item.Action.NONE; default -> Item.Action.OTHER; };
            return new Item(traits, action, entity == null ? 0 : stack.getMaxUseTime(entity), key instanceof SplashPotionItem, cube, stack.isEmpty(), false);
        });
    }
    public static void transform(ItemStack stack, LivingEntity entity, ModelTransformationMode mode, ModernItems.Phase phase, MatrixStack matrices) {
        if (phase == ModernItems.Phase.AFTER_TRANSFORMS) {
            var t = ModelModules.OVERLAY.shieldTranslation(mode.isFirstPerson(), stack.isOf(Items.SHIELD));
            matrices.translate(t.x(), t.y(), t.z());
            if (t.x() != 0 || t.y() != 0 || t.z() != 0) ModelEvidence.observe("shield-height-transform");
        }
        var view = mode == ModelTransformationMode.FIRST_PERSON_RIGHT_HAND ? ModernItems.View.FIRST_PERSON_RIGHT
                : mode == ModelTransformationMode.THIRD_PERSON_RIGHT_HAND ? ModernItems.View.THIRD_PERSON_RIGHT : ModernItems.View.OTHER;
        if (view == ModernItems.View.OTHER) return;
        var c = MinecraftClient.getInstance(); var values = new IdentityHashMap<net.minecraft.item.Item, Item>();
        var context = context(c, values);
        var before = ModelEvidence.active() ? new org.joml.Matrix4f(matrices.peek().getPositionMatrix()) : null;
        ModelModules.VISUALS.modernItems.render(context, new ModernItems.RenderInput(item(stack, entity, values), view, phase,
                entity == c.player, entity != null && entity.isUsingItem(), entity == null ? null : item(entity.getActiveItem(), entity, values)), new NativeMatrices(matrices));
        if (before != null && !before.equals(matrices.peek().getPositionMatrix())) {
            if (stack.isIn(ItemTags.SWORDS)) ModelEvidence.observe("sword-transform");
            if (stack.isOf(Items.BOW)) ModelEvidence.observe("bow-transform");
        }
    }
    public static SneakAnimation.EyeResult eye(float nativeEye, float partial) {
        var c = MinecraftClient.getInstance(); var p = c.player;
        if (p == null) return new SneakAnimation.EyeResult(false, nativeEye);
        return ModelModules.VISUALS.eyeHeight(true, new SneakAnimation.EyeInput(nativeEye,
                p.getEyeHeight(EntityPose.STANDING) - p.getEyeHeight(EntityPose.CROUCHING), c.options.sneakKey.isPressed(),
                p.isInSneakingPose(), ((PlayerPoseAccess) p).model$canChangeIntoPose(EntityPose.STANDING), partial));
    }
}
