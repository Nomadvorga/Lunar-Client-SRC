package dev.renderhud.cosmetics.render;

import dev.renderhud.cosmetics.model.CosmeticModel;
import dev.renderhud.cosmetics.model.ModelTransform;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;

/** Recovered ROHRORIO... attachment enum and armor-bone pose copying. */
public final class NativePlayerCosmeticPose {
    private NativePlayerCosmeticPose() {}

    public static void attach(MatrixStack matrices, PlayerEntityModel player, String attachment) {
        ModelPart part = attachment.equals("NONE") ? null : part(player, attachment);
        if (part != null) part.rotate(matrices);
        matrices.translate(0, 1.51, 0);
        matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(180));
    }

    public static ModelPart part(PlayerEntityModel player, String attachment) {
        return switch (attachment) {
            case "HEAD" -> player.head;
            case "SHOULDER", "BODY" -> player.body;
            case "LEFT_ARM" -> player.leftArm;
            case "RIGHT_ARM" -> player.rightArm;
            case "LEFT_LEG" -> player.leftLeg;
            case "RIGHT_LEG" -> player.rightLeg;
            default -> throw new IllegalArgumentException("Unsupported original attachment: " + attachment);
        };
    }

    /** Absolute animation pose is overridden only for the original player armor bones. */
    public static NativeCosmeticMesh.Pose armor(CosmeticModel.Bone bone, PlayerEntityModel player) {
        ModelPart part;
        double offsetX = 0, offsetY = 0;
        switch (bone.name()) {
            case "armorHead" -> part = player.head;
            case "armorBody" -> part = player.body;
            case "armorRightArm" -> { part = player.rightArm; offsetX = 5; offsetY = 2; }
            case "armorLeftArm" -> { part = player.leftArm; offsetX = -5; offsetY = 2; }
            case "armorRightLeg", "armorRightBoot" -> { part = player.rightLeg; offsetX = 2; offsetY = 12; }
            case "armorLeftLeg", "armorLeftBoot" -> { part = player.leftLeg; offsetX = -2; offsetY = 12; }
            default -> { return null; }
        }
        var rotation = new CosmeticModel.Vec3(-part.pitch, -part.yaw, part.roll);
        var position = new CosmeticModel.Vec3(part.pivotX + offsetX, offsetY - part.pivotY, part.pivotZ);
        return new NativeCosmeticMesh.Pose(ModelTransform.bone(bone, position, rotation, CosmeticModel.Vec3.ONE),
                ModelTransform.boneNormal(rotation, CosmeticModel.Vec3.ONE), false);
    }
}
