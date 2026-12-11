package dev.renderhud.cosmetics.render;

import com.google.gson.JsonObject;
import dev.renderhud.cosmetics.cloth.ClothCloakSimulation;
import dev.renderhud.cosmetics.cloth.CosmeticRenderSettings;
import dev.renderhud.cosmetics.model.MolangExpression;
import dev.renderhud.cosmetics.render.mixin.CosmeticEquipmentAccessor;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.entity.equipment.EquipmentModel;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.client.util.SkinTextures;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;

import java.util.LinkedHashMap;
import java.util.Map;

/** Explicit source query inputs; unprovided queries remain unsupported instead of silently becoming zero. */
final class NativeCosmeticContext {
    final boolean gui, previewPlayer;
    final PlayerEntityModel player;
    final PlayerEntityRenderState state;
    final AbstractClientPlayerEntity entity;

    NativeCosmeticContext(boolean gui, boolean previewPlayer, PlayerEntityModel player, PlayerEntityRenderState state) {
        this.gui = gui; this.previewPlayer = previewPlayer; this.player = player; this.state = state;
        var world = gui ? null : MinecraftClient.getInstance().world;
        entity = !gui && world != null && world.getEntityById(state.id) instanceof AbstractClientPlayerEntity owner ? owner : null;
    }

    MolangExpression.Queries queries(JsonObject metadata) {
        Map<String, Number> values = new LinkedHashMap<>();
        double flip = CosmeticRenderSettings.fromMetadata(metadata).flipShoulder() ? -1 : 1;
        put(values, "is_in_gui", gui && !previewPlayer);
        put(values, "is_in_preview_model", previewPlayer);
        put(values, "is_slim_model", state.skinTextures != null && state.skinTextures.model() == SkinTextures.Model.SLIM);
        put(values, "tick", state.age); // Per-cosmetic playback supplies partial_ticks in elapsed seconds.
        put(values, "minecraft_version", 1.214);
        put(values, "is_crouching", state.isInSneakingPose); put(values, "is_swimming", state.isSwimming);
        put(values, "is_elytra_flying", state.isGliding);
        put(values, "is_in_water", entity != null && entity.getWorld().getBlockState(
                BlockPos.ofFloored(entity.getX(), entity.getY() + 1, entity.getZ())).isOf(Blocks.WATER));
        put(values, "is_on_ground", entity == null || entity.isOnGround());
        put(values, "is_on_fire", entity != null && entity.isOnFire());
        put(values, "is_flying", entity != null && entity.getAbilities().flying);
        put(values, "is_running", entity != null && entity.isSprinting());
        put(values, "is_sprinting", entity != null && entity.isSprinting());
        put(values, "is_blocking", entity != null && entity.isBlocking());
        put(values, "head_slot_equipped", present(state.equippedHeadStack));
        put(values, "body_slot_equipped", present(state.equippedChestStack));
        put(values, "legs_slot_equipped", present(state.equippedLegsStack));
        put(values, "feet_slot_equipped", present(state.equippedFeetStack));
        double vx = entity == null ? 0 : (entity.getX() - entity.prevX) * 20;
        double vy = entity == null ? 0 : (entity.getY() - entity.prevY) * 20;
        double vz = entity == null ? 0 : (entity.getZ() - entity.prevZ) * 20;
        double yaw = entity == null ? 0 : entity.getYaw(), angle = Math.toRadians(yaw);
        put(values, "x_velocity", vx); put(values, "y_velocity", vy); put(values, "z_velocity", vz);
        put(values, "local_x_velocity", (vx * Math.cos(angle) + vz * Math.sin(angle)) * flip);
        put(values, "local_y_velocity", vy); put(values, "local_z_velocity", vz * Math.cos(angle) - vx * Math.sin(angle));
        put(values, "absolute_speed", Math.sqrt(vx * vx + vy * vy + vz * vz));
        put(values, "ground_speed", Math.sqrt(vx * vx + vz * vz)); put(values, "is_moving", vx * vx + vz * vz > .0625);
        put(values, "entity_y_rotation", yaw); put(values, "owner_distance", 0);
        put(values, "world_x_pos", entity == null ? 0 : entity.getX());
        put(values, "world_y_pos", entity == null ? 0 : entity.getY());
        put(values, "world_z_pos", entity == null ? 0 : entity.getZ());
        put(values, "is_raining", entity != null && entity.getWorld().isRaining());
        if (player != null) {
            put(values, "head_x_rotation", Math.toDegrees(player.head.pitch));
            put(values, "head_y_rotation", MathHelper.wrapDegrees(Math.toDegrees(player.head.yaw)) * flip);
            put(values, "body_y_rotation", Math.toDegrees(player.body.yaw) * flip);
            rotations(values, "left_arm", player.leftArm, flip); rotations(values, "right_arm", player.rightArm, flip);
            rotations(values, "left_leg", player.leftLeg, flip); rotations(values, "right_leg", player.rightLeg, flip);
        } else {
            for (String part : new String[]{"head", "body", "left_arm", "right_arm", "left_leg", "right_leg"})
                for (String axis : new String[]{"x", "y", "z"})
                    if (!axis.equals("z") || !part.equals("head") && !part.equals("body")) put(values, part + "_" + axis + "_rotation", 0);
        }
        put(values, "body_x_rotation", entity != null && state.isSwimming ? entity.getPitch() : 0);
        metadata.entrySet().forEach(entry -> {
            if (entry.getValue().isJsonPrimitive()) {
                var value = entry.getValue().getAsJsonPrimitive();
                if (value.isNumber()) values.put("option." + entry.getKey(), value.getAsDouble());
                else if (value.isBoolean()) values.put("option." + entry.getKey(), value.getAsBoolean() ? 1 : 0);
            }
        });
        return MolangExpression.Queries.of(values);
    }

    ClothCloakSimulation.Motion motion() {
        return entity == null ? new ClothCloakSimulation.Motion(0, 0, 0, state.isInSneakingPose)
                : ClothCloakSimulation.Motion.fromTickDisplacement(entity.getX() - entity.prevX,
                entity.getY() - entity.prevY, entity.getZ() - entity.prevZ, state.bodyYaw, state.isInSneakingPose);
    }
    boolean chestLayer(EquipmentModel.LayerType layer) {
        if (!present(state.equippedChestStack)) return false;
        var equipped = state.equippedChestStack.get(DataComponentTypes.EQUIPPABLE);
        if (equipped == null || equipped.assetId().isEmpty()) return false;
        var models = ((CosmeticEquipmentAccessor) MinecraftClient.getInstance().getEntityRenderDispatcher()).renderhud$equipmentModels();
        return !models.get(equipped.assetId().get()).getLayers(layer).isEmpty();
    }
    static boolean present(ItemStack stack) { return stack != null && !stack.isEmpty(); }
    private static void put(Map<String, Number> values, String key, boolean value) { put(values, key, value ? 1 : 0); }
    private static void put(Map<String, Number> values, String key, double value) { values.put("query." + key, value); }
    private static void rotations(Map<String, Number> values, String part, ModelPart pose, double flip) {
        put(values, part + "_x_rotation", Math.toDegrees(pose.pitch) * flip);
        put(values, part + "_y_rotation", Math.toDegrees(pose.yaw) * flip);
        put(values, part + "_z_rotation", Math.toDegrees(pose.roll) * flip);
    }
}
