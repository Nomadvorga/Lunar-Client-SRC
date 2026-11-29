package dev.renderhud.core;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.ToDoubleFunction;

/** Deterministic, font-measured local geometry for F3 child render data. */
public final class F3DisplayLayout {
    public static final float PIE_WIDTH = 150.0f;
    public static final float PIE_HEIGHT = 150.0f;
    public static final float TABLE_WIDTH = 242.0f;
    public static final float TABLE_HEIGHT = 52.0f;

    private F3DisplayLayout() {
    }

    public record TextMetrics(ToDoubleFunction<String> textWidth, float fontHeight) {
        public TextMetrics {
            Objects.requireNonNull(textWidth, "textWidth");
            if (!Float.isFinite(fontHeight) || fontHeight < 0.0f) {
                throw new IllegalArgumentException("fontHeight must be finite and non-negative");
            }
        }

        public float width(String text) {
            double width = textWidth.applyAsDouble(text);
            if (!Double.isFinite(width) || width < 0.0) {
                throw new IllegalArgumentException("textWidth must return finite non-negative values");
            }
            return (float) width;
        }
    }

    public record TextLine(F3DisplayInput.Line line, float y, float width) {
        public String text() {
            return line.text();
        }
    }

    public record Child(F3DisplayChild child, List<TextLine> lines,
                        Optional<F3DisplayInput.Chart.Kind> chartKind,
                        float width, float height) {
        public Child {
            Objects.requireNonNull(child, "child");
            lines = List.copyOf(lines);
            Objects.requireNonNull(chartKind, "chartKind");
            if (!Float.isFinite(width) || width < 0.0f || !Float.isFinite(height) || height < 0.0f) {
                throw new IllegalArgumentException("child dimensions must be finite and non-negative");
            }
        }
    }

    public record Layout(List<Child> children) {
        public Layout {
            children = List.copyOf(children);
        }

        public Child child(F3DisplayChild child) {
            return children.stream().filter(value -> value.child() == child).findFirst().orElse(null);
        }
    }

    public static Layout measure(F3DisplayInput input, F3DisplaySettings settings, TextMetrics metrics) {
        Objects.requireNonNull(input, "input");
        Objects.requireNonNull(settings, "settings");
        Objects.requireNonNull(metrics, "metrics");
        List<Child> children = new ArrayList<>();
        for (F3DisplayChild child : F3DisplayChild.sourceOrder()) {
            F3DisplayInput.Content content = input.content().get(child);
            if (content == null) continue;
            List<TextLine> lines = new ArrayList<>();
            float width = 0.0f;
            float height = 0.0f;
            if (content.text().isPresent()) {
                for (F3DisplayInput.Line line : content.text().get().lines()) {
                    float lineWidth = metrics.width(line.text());
                    lines.add(new TextLine(line, height, lineWidth));
                    width = Math.max(width, lineWidth);
                    height += metrics.fontHeight();
                }
            }
            Optional<F3DisplayInput.Chart.Kind> chartKind = content.chart().map(F3DisplayInput.Chart::kind);
            if (chartKind.isPresent()) {
                float chartWidth = chartKind.get() == F3DisplayInput.Chart.Kind.PIE
                        ? PIE_WIDTH : TABLE_WIDTH;
                float chartHeight = chartKind.get() == F3DisplayInput.Chart.Kind.PIE
                        ? PIE_HEIGHT : TABLE_HEIGHT;
                width = Math.max(width, chartWidth);
                height += chartHeight;
            }
            // The original child renderer reserves a minimum text column and
            // one font line even when a provider currently has no values.
            if (width > 0.0f || height > 0.0f || content.text().isPresent() || content.chart().isPresent()) {
                width = Math.max(width, 40.0f);
                height = height == 0.0f ? metrics.fontHeight() : height;
                children.add(new Child(child, lines, chartKind, width, height));
            }
        }
        return new Layout(children);
    }
}
