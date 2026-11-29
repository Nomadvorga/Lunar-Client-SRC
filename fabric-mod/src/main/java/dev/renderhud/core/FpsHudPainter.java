package dev.renderhud.core;

/** One test HUD. No shaders, custom font, animation or invented decoration is added. */
public final class FpsHudPainter {
    public FpsHudLayout.Layout paint(HudCanvas canvas, HudSettings settings, int fps,
                                     int screenWidth, int screenHeight, boolean preview) {
        String value = FpsHudLayout.text(fps, settings);
        var layout = FpsHudLayout.measure(settings, canvas.textWidth(value),
                canvas.fontHeight(), screenWidth, screenHeight);
        var aligned = canvas.align(canvas.transform(layout.placement()));
        layout = layout.at(aligned.x(), aligned.y(), aligned.scale());
        if (!settings.enabled && !preview) {
            return layout;
        }
        canvas.push(layout.x(), layout.y(), layout.scale());
        try {
            if (settings.background) {
                canvas.fill(0, 0, layout.width(), layout.height(), settings.backgroundColor);
                if (settings.border) {
                    float thickness = Float.isFinite(settings.borderThickness)
                            ? Math.clamp(settings.borderThickness, 0.5f, 3.0f) : 0.5f;
                    // Four non-overlapping strips avoid alpha being applied twice at corners.
                    canvas.fill(0, 0, layout.width(), thickness, settings.borderColor);
                    canvas.fill(0, layout.height() - thickness, layout.width(), thickness, settings.borderColor);
                    canvas.fill(0, thickness, thickness, layout.height() - 2 * thickness, settings.borderColor);
                    canvas.fill(layout.width() - thickness, thickness, thickness,
                            layout.height() - 2 * thickness, settings.borderColor);
                }
            }
            if (settings.brackets && !settings.background) {
                String content = value.substring(1, value.length() - 1);
                float x = layout.textX();
                canvas.text("[", x, layout.textY(), settings.bracketColor, settings.textShadow);
                x += canvas.textWidth("[");
                canvas.text(content, x, layout.textY(), settings.textColor, settings.textShadow);
                x += canvas.textWidth(content);
                canvas.text("]", x, layout.textY(), settings.bracketColor, settings.textShadow);
            } else {
                canvas.text(value, layout.textX(), layout.textY(), settings.textColor, settings.textShadow);
            }
        } finally {
            canvas.pop();
        }
        return layout;
    }
}
