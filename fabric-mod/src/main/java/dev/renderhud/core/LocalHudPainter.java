package dev.renderhud.core;

/** Shared HudCanvas painter for the local text HUD modules. */
public final class LocalHudPainter {
    public LocalHudLayout.Layout paint(HudCanvas canvas, LocalHudRenderData data) {
        LocalHudLayout.Layout layout = data.layout();
        HudPlacement aligned = canvas.align(canvas.transform(layout.placement()));
        layout = layout.withPlacement(aligned);
        if (!data.visible()) return layout;

        LocalHudSettings settings = data.settings();
        canvas.push(aligned.x(), aligned.y(), aligned.scale());
        try {
            if (settings.background) {
                canvas.fill(0, 0, layout.width(), layout.height(), settings.backgroundColor);
                if (settings.border) drawBorder(canvas, layout.width(), layout.height(),
                        settings.borderThickness, settings.borderColor);
            }
            if (settings.brackets && !settings.background) {
                canvas.text("[", layout.textX(), layout.textY(), settings.bracketColor, settings.textShadow);
                float valueX = layout.textX() + canvas.textWidth("[");
                canvas.text(layout.text(), valueX, layout.textY(), data.textColor(), settings.textShadow);
                canvas.text("]", valueX + canvas.textWidth(layout.text()), layout.textY(),
                        settings.bracketColor, settings.textShadow);
            } else {
                canvas.text(layout.text(), layout.textX(), layout.textY(), data.textColor(), settings.textShadow);
            }
            for (LocalHudRenderData.Overlay overlay : data.overlays()) {
                canvas.fill(overlay.x(), overlay.y(), overlay.width(), overlay.height(), overlay.color());
            }
        } finally {
            canvas.pop();
        }
        return layout;
    }

    private static void drawBorder(HudCanvas canvas, float width, float height,
                                   float configuredThickness, int color) {
        float thickness = Float.isFinite(configuredThickness)
                ? Math.clamp(configuredThickness, 0.5f, 3.0f) : 0.5f;
        canvas.fill(0, 0, width, thickness, color);
        canvas.fill(0, height - thickness, width, thickness, color);
        canvas.fill(0, thickness, thickness, height - 2 * thickness, color);
        canvas.fill(width - thickness, thickness, thickness, height - 2 * thickness, color);
    }
}
