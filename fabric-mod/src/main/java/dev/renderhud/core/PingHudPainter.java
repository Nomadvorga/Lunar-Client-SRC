package dev.renderhud.core;

/** Paints {@link PingHudLayout}: background, border, signal icon, then the text segments. */
public final class PingHudPainter {
    public PingHudLayout.Layout paint(HudCanvas canvas, LocalHudSettings settings, PingHudLayout.Layout layout) {
        HudPlacement aligned = canvas.align(canvas.transform(layout.placement()));
        layout = layout.withPlacement(aligned);
        canvas.push(aligned.x(), aligned.y(), aligned.scale());
        try {
            float width = layout.width(), height = layout.height();
            if (settings.background) {
                canvas.fill(0, 0, width, height, settings.backgroundColor);
                if (settings.border) {
                    float t = Float.isFinite(settings.borderThickness)
                            ? Math.clamp(settings.borderThickness, 0.5f, 3.0f) : 0.5f;
                    canvas.fill(0, 0, width, t, settings.borderColor);
                    canvas.fill(0, height - t, width, t, settings.borderColor);
                    canvas.fill(0, t, t, height - 2 * t, settings.borderColor);
                    canvas.fill(width - t, t, t, height - 2 * t, settings.borderColor);
                }
            }
            for (PingHudLayout.Rect bar : layout.bars()) {
                canvas.fill(bar.x(), bar.y(), bar.width(), bar.height(), bar.color());
            }
            for (PingHudLayout.Segment segment : layout.segments()) {
                canvas.text(segment.text(), segment.x(), segment.y(), segment.color(), settings.textShadow);
            }
        } finally {
            canvas.pop();
        }
        return layout;
    }
}
