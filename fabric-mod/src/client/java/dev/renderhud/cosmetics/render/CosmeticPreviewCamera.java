package dev.renderhud.cosmetics.render;

import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;

/** Original WebOSR cosmetic-card camera operations. Asset transforms follow these operations. */
public final class CosmeticPreviewCamera {
    private CosmeticPreviewCamera() {}

    public record View(int width, int height, float zoom, double panX, double panY,
                       float horizontal, float vertical, float spin) {}

    public static void indexed(MatrixStack matrices, View view) {
        float size = view.height() * view.zoom();
        matrices.translate(view.width() / 2.0 + view.panX(), view.height() / 2.0 + size / 2.0 + view.panY(), -500);
        matrices.scale(-size, size, 50);
        rotateY(matrices, -35);
        rotateX(matrices, -5);
        input(matrices, view);
    }

    public static void cloak(MatrixStack matrices, View view) {
        float size = view.height() * view.zoom();
        matrices.translate(view.width() / 2.0 + view.panX(), view.height() / 2.0 - size / 2.0 - 2 + view.panY(), -500);
        matrices.scale(-size, size, size);
        matrices.translate(0, .1, 0);
        rotateY(matrices, 215);
        input(matrices, view);
    }

    public static void wings(MatrixStack matrices, View view) {
        float size = view.height() * view.zoom();
        matrices.translate(view.width() / 2.0 + view.panX(), view.height() / 2.0 - size / 2.0 + view.panY(), -500);
        matrices.scale(size, size, size);
        matrices.translate(.2, .5, 0);
        rotateY(matrices, 215);
        input(matrices, view);
    }

    /** Bounds are the resolved animated model's original world-aligned bounds, before card camera. */
    public static void gecko(MatrixStack matrices, View view, double minX, double minY, double minZ,
                             double maxX, double maxY, double maxZ, boolean shield) {
        double x = maxX - minX, y = maxY - minY, z = maxZ - minZ;
        double size = view.height() * view.zoom() * (shield ? .7 : 1);
        double projectedWidth = x * .725 + z * .725;
        double projectedHeight = y + x * .275 + z * .275;
        if (projectedWidth > 0 && projectedHeight > 0)
            size = Math.max(.1, Math.min(size, Math.min(view.width() / projectedWidth, view.height() / projectedHeight)));
        matrices.translate(view.width() / 2.0 + view.panX(), view.height() / 2.0 + view.panY(), -500);
        matrices.scale(-1, -1, -1);
        rotateX(matrices, -15.5f);
        rotateY(matrices, 35);
        if (shield) { rotateY(matrices, 90); rotateX(matrices, 90); }
        input(matrices, view);
        matrices.translate(-(minX + x / 2) * size, -(minY + y / 2) * size, -(minZ + z / 2) * size);
        matrices.scale((float) size, (float) size, (float) size);
    }

    private static void input(MatrixStack matrices, View view) {
        rotateX(matrices, view.vertical()); rotateY(matrices, view.horizontal() + view.spin());
    }
    private static void rotateX(MatrixStack matrices, float degrees) { matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(degrees)); }
    private static void rotateY(MatrixStack matrices, float degrees) { matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(degrees)); }
}
