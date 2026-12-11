package dev.renderhud.cosmetics.render;

import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;

/** Original WebOSR player display values, not a card-coordinate approximation. */
record PreviewDisplay(float x, float y, float zoom, float pitch, float yaw) {
    static PreviewDisplay of(String display) {
        return switch (display) {
            case "FRONT", "NECK" -> new PreviewDisplay(.5f, 0, 1, 0, 0);
            case "BACK" -> new PreviewDisplay(.5f, 0, 1, 0, 180);
            case "SUITS" -> new PreviewDisplay(.5f, 0, .75f, 20, 45);
            case "HAT" -> new PreviewDisplay(.5f, .4f, 1.35f, 20, 45);
            case "CLOAK" -> new PreviewDisplay(.55f, -.15f, 1.35f, 20, 135);
            case "WING" -> new PreviewDisplay(.6f, 0, .8f, 20, 135);
            case "SHOES" -> new PreviewDisplay(.5f, -.75f, 1.6f, 20, 25);
            case "BELT" -> new PreviewDisplay(.5f, -.275f, 1.75f, 20, 25);
            case "BUST" -> new PreviewDisplay(.5f, .2f, 1.65f, 20, 25);
            case "DUMMY" -> new PreviewDisplay(.5f, 0, .9f, 20, -35);
            case "WRIST" -> new PreviewDisplay(.65f, -.25f, 2, 0, 70.5f);
            case "ITEM" -> new PreviewDisplay(.35f, 0, .9f, 0, 70.5f);
            default -> new PreviewDisplay(.5f, 0, .9f, 20, 45);
        };
    }

    void transform(MatrixStack matrices, WebModelElement element) {
        float scale = element.height() / 1.9f * element.zoom() * zoom;
        float offsetX = element.flag("ignoreDisplayZoomOffsets") ? .5f : x;
        float offsetY = element.flag("ignoreDisplayZoomOffsets") ? 0 : y;
        matrices.translate(element.width() * offsetX + element.panX,
                element.height() * (.5f + offsetY) + element.panY, -500);
        // Native model y points down. Its center is y=.5, unlike the original entity origin.
        matrices.scale(scale, scale, scale);
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(pitch + element.vertical));
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180 + yaw + element.horizontal));
        matrices.translate(0, -.551, 0);
    }
}
