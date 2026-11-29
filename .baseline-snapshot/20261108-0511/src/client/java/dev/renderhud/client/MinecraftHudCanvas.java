package dev.renderhud.client;

import dev.renderhud.core.HudCanvas;
import dev.renderhud.core.HudPlacement;
import dev.renderhud.core.HudScalePolicy;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;

/** DrawContext adapter; each local transform is restored even if a draw fails. */
final class MinecraftHudCanvas implements HudCanvas {
    private final DrawContext context;
    private final TextRenderer font;
    private final HudScalePolicy.Decision scalePolicy;
    private final boolean compensateGlobalScale;

    MinecraftHudCanvas(DrawContext context, TextRenderer font, double minecraftGuiScale) {
        this(context, font, HudScalePolicy.minecraftUnits(minecraftGuiScale), false);
    }

    MinecraftHudCanvas(DrawContext context, TextRenderer font,
                       HudScalePolicy.Decision scalePolicy, boolean compensateGlobalScale) {
        this.context = context;
        this.font = font;
        this.scalePolicy = java.util.Objects.requireNonNull(scalePolicy, "scalePolicy");
        this.compensateGlobalScale = compensateGlobalScale;
    }

    @Override
    public int textWidth(String text) {
        return font.getWidth(text);
    }

    @Override
    public int fontHeight() {
        return font.fontHeight;
    }

    @Override
    public HudPlacement align(HudPlacement placement) {
        return placement.pixelAligned(scalePolicy.positionGrid(compensateGlobalScale));
    }

    @Override
    public HudPlacement transform(HudPlacement placement) {
        // The common transform is represented as one effective local matrix so
        // the returned placement bounds and editor hitboxes use the same scale.
        // With compensation enabled the original global factor is cancelled;
        // otherwise it is part of the final module scale.
        float effectiveScale = scalePolicy.effectiveHudScale(placement.scale(), compensateGlobalScale)
                * (compensateGlobalScale ? scalePolicy.globalScale() : 1.0f);
        return new HudPlacement(placement.x(), placement.y(), effectiveScale,
                placement.width(), placement.height());
    }

    @Override
    public void push(float x, float y, float scale) {
        context.getMatrices().push();
        context.getMatrices().scale(scale, scale, 1);
        context.getMatrices().translate(x, y, 0);
    }

    static void push(MatrixStack matrices, float x, float y, float scale) {
        matrices.push();
        matrices.scale(scale, scale, 1);
        matrices.translate(x, y, 0);
    }

    @Override
    public void pop() {
        context.getMatrices().pop();
    }

    @Override
    public void fill(float x, float y, float width, float height, int argb) {
        if ((argb >>> 24) == 0 || width <= 0 || height <= 0) {
            return;
        }
        context.getMatrices().push();
        try {
            context.getMatrices().translate(x, y, 0);
            context.getMatrices().scale(width, height, 1);
            context.fill(0, 0, 1, 1, argb);
        } finally {
            context.getMatrices().pop();
        }
    }

    @Override
    public void text(String text, float x, float y, int argb, boolean shadow) {
        // Minecraft treats very low text alpha as opaque; skip truly transparent text.
        if ((argb >>> 24) == 0) {
            return;
        }
        context.getMatrices().push();
        try {
            context.getMatrices().translate(x, y, 0);
            context.drawText(font, text, 0, 0, argb, shadow);
        } finally {
            context.getMatrices().pop();
        }
    }
}
