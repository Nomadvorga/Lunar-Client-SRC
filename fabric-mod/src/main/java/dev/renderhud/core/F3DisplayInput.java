package dev.renderhud.core;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * Explicit provider boundary for F3 data. A future adapter supplies text and
 * chart availability; this model never queries a Minecraft debug object.
 */
public record F3DisplayInput(boolean f3Visible, Map<F3DisplayChild, Content> content) {
    public F3DisplayInput {
        Objects.requireNonNull(content, "content");
        EnumMap<F3DisplayChild, Content> copy = new EnumMap<>(F3DisplayChild.class);
        content.forEach((child, value) -> copy.put(Objects.requireNonNull(child, "content child"),
                Objects.requireNonNull(value, "content value")));
        content = Map.copyOf(copy);
    }

    public static F3DisplayInput empty(boolean f3Visible) {
        return new F3DisplayInput(f3Visible, Map.of());
    }

    public record Content(Optional<TextBlock> text, Optional<Chart> chart) {
        public Content {
            Objects.requireNonNull(text, "text");
            Objects.requireNonNull(chart, "chart");
        }

        /** Value-only lines (Lunar's single-string line). */
        public static Content text(String... lines) {
            return lines(java.util.Arrays.stream(lines).map(Line::value).toList());
        }

        public static Content lines(List<Line> lines) {
            return new Content(Optional.of(new TextBlock(lines)), Optional.empty());
        }

        public static Content chart(Chart.Kind kind) {
            return new Content(Optional.empty(), Optional.of(new Chart(kind)));
        }

        public static Content empty() {
            return new Content(Optional.empty(), Optional.empty());
        }
    }

    public record TextBlock(List<Line> lines) {
        public TextBlock {
            Objects.requireNonNull(lines, "lines");
            lines = List.copyOf(lines);
        }
    }

    /**
     * One rendered row. Segments alternate label/value colours starting with the
     * label colour when {@code labelled}, otherwise every segment uses the value colour.
     */
    public record Line(boolean labelled, List<String> segments) {
        public Line {
            Objects.requireNonNull(segments, "segments");
            segments = List.copyOf(segments);
        }

        public static Line labelled(String label, String value) {
            return new Line(true, List.of(label, value));
        }

        public static Line value(String value) {
            return new Line(false, List.of(value));
        }

        public String text() {
            return String.join("", segments);
        }
    }

    public record Chart(Kind kind) {
        public Chart {
            Objects.requireNonNull(kind, "kind");
        }

        public enum Kind {
            PIE,
            TABLE
        }
    }

    /** Adapter-owned supplier wrapper; it contains no Minecraft dependency. */
    public record Provider(Supplier<F3DisplayInput> source) {
        public Provider {
            Objects.requireNonNull(source, "source");
        }

        public F3DisplayInput snapshot() {
            return Objects.requireNonNull(source.get(), "provider snapshot");
        }
    }
}
