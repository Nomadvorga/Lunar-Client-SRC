package dev.renderhud.menu;

import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

/** Shared, Minecraft-independent contract for the native Lunar-style module pages. */
public final class NativeModuleSettings {
    private NativeModuleSettings() {
    }

    public enum Kind {
        TOGGLE,
        SLIDER,
        CHOICE,
        COLOR,
        ACTION,
        /** Free text; {@code max} is the maximum length. */
        TEXT,
        /** Typed numeric input when no recovered slider range exists. */
        NUMBER,
        /** Captures a key through the owning page. */
        KEYBIND
    }

    public record Option(String id, String label, Kind kind, double min, double max, double step,
                         List<String> choices) {
        public Option {
            Objects.requireNonNull(id, "id");
            Objects.requireNonNull(label, "label");
            Objects.requireNonNull(kind, "kind");
            choices = List.copyOf(Objects.requireNonNull(choices, "choices"));
            if (!Double.isFinite(min) || !Double.isFinite(max) || !Double.isFinite(step)
                    || max < min || step <= 0) {
                throw new IllegalArgumentException("invalid setting range");
            }
            if (kind == Kind.CHOICE && choices.isEmpty()) {
                throw new IllegalArgumentException("choice setting needs choices");
            }
        }

        public static Option toggle(String id, String label) {
            return new Option(id, label, Kind.TOGGLE, 0, 1, 1, List.of());
        }

        public static Option slider(String id, String label, double min, double max, double step) {
            return new Option(id, label, Kind.SLIDER, min, max, step, List.of());
        }

        public static Option choice(String id, String label, List<String> choices) {
            return new Option(id, label, Kind.CHOICE, 0, Math.max(0, choices.size() - 1), 1, choices);
        }

        public static Option color(String id, String label) {
            return new Option(id, label, Kind.COLOR, 0, 0, 1, List.of());
        }

        public static Option action(String id, String label) {
            return new Option(id, label, Kind.ACTION, 0, 0, 1, List.of());
        }

        public static Option text(String id, String label, int maxLength) {
            return new Option(id, label, Kind.TEXT, 0, maxLength, 1, List.of());
        }

        public static Option number(String id, String label) {
            return new Option(id, label, Kind.NUMBER, 0, 0, 1, List.of());
        }

        public static Option keybind(String id, String label) {
            return new Option(id, label, Kind.KEYBIND, 0, 0, 1, List.of());
        }
    }

    public sealed interface Node permits Item, Group, Action {
        String id();

        String label();

        Predicate<Page> visibleWhen();

        default boolean visible(Page page) {
            return visibleWhen().test(page);
        }
    }

    public record Item(Option option, Predicate<Page> visibleWhen) implements Node {
        public Item {
            Objects.requireNonNull(option, "option");
            Objects.requireNonNull(visibleWhen, "visibleWhen");
        }

        public Item(Option option) {
            this(option, ignored -> true);
        }

        @Override public String id() { return option.id(); }
        @Override public String label() { return option.label(); }
    }

    public record Group(String id, String label, List<Node> children, boolean expandedByDefault,
                        Predicate<Page> visibleWhen) implements Node {
        public Group {
            Objects.requireNonNull(id, "id");
            Objects.requireNonNull(label, "label");
            children = List.copyOf(Objects.requireNonNull(children, "children"));
            Objects.requireNonNull(visibleWhen, "visibleWhen");
        }

        public Group(String id, String label, List<Node> children, boolean expandedByDefault) {
            this(id, label, children, expandedByDefault, ignored -> true);
        }
    }

    public record Action(String id, String label, Predicate<Page> visibleWhen) implements Node {
        public Action {
            Objects.requireNonNull(id, "id");
            Objects.requireNonNull(label, "label");
            Objects.requireNonNull(visibleWhen, "visibleWhen");
        }

        public Action(String id, String label) {
            this(id, label, ignored -> true);
        }
    }

    /** A settings page; implementations own live state, validation and persistence. */
    public interface Page {
        String id();

        String title();

        String description();

        List<Option> options();

        default List<Node> nodes() {
            return options().stream().map(option -> (Node) new Item(option)).toList();
        }

        /** True when {@link #nodes()} is the source hierarchy rather than the flat GENERAL/COLORS fallback. */
        default boolean structured() {
            return false;
        }

        Object value(String id);

        Object defaultValue(String id);

        void update(String id, String encoded);

        void reset(String id);

        void resetAll();

        default boolean enabled(String id) { return true; }

        default boolean canReset(String id) { return true; }

        default boolean keyPressed(int key, int scanCode, int modifiers) { return false; }

        default boolean mousePressed(int button) { return false; }

        default void tick() { }

        /**
         * Resolves an action that opens a native child page backed by this page's live owner.
         * The shell calls this before {@link #performAction(String)}; a non-null result pushes
         * the current page (including search, scroll and expansion state) and opens the child.
         * Returning null leaves the action to {@code performAction}. Resolving a child must
         * not also execute the action or replace the current Minecraft screen.
         */
        default Page childPage(String actionId) { return null; }

        default void performAction(String id) {
            throw new UnsupportedOperationException("Unsupported settings action: " + id);
        }
    }
}
