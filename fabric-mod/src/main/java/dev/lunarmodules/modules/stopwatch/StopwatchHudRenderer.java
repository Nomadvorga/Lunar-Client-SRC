package dev.lunarmodules.modules.stopwatch;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.HudPlacement;
import dev.lunarmodules.core.HudSettings;
import dev.lunarmodules.render.TextHudRenderer;
import java.util.ArrayList;
import java.util.List;

/** The iterable path of C_04338.m_15191; a scalar HUD cannot represent its editor rows. */
public final class StopwatchHudRenderer {
    public record Row(String text, float x, float y) {}
    public record Layout(HudPlacement placement, List<Row> rows) {}
    private final TextHudRenderer renderer = new TextHudRenderer();

    public Layout render(HudCanvas canvas, HudSettings settings, List<String> values,
                         int viewportWidth, int viewportHeight) {
        if (values == null || values.isEmpty()) return null;
        TextHudRenderer.LinesLayout layout = renderer.renderLines(canvas, settings, values, viewportWidth, viewportHeight);
        List<Row> rows = new ArrayList<>();
        for (int i = 0; i < layout.lines().size(); i++)
            rows.add(new Row(layout.lines().get(i), layout.textX().get(i), layout.firstY() + i * layout.step()));
        return new Layout(layout.placement(), List.copyOf(rows));
    }
}
