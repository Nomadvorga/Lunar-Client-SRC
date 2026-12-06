package dev.renderhud.deobfuscated.editor;

import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudPlacement;
import dev.lunarmodules.core.HudSettings;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;

import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Supplier;

/** Explicit editor boundary. A provider paints its source HUD, then returns the placements it painted. */
@FunctionalInterface
public interface PortableHudEditor {
    PortableHudEditor NONE = (client, context, counter) -> List.of();

    /** A native screen that explicitly owns these previews during Screen.render. */
    interface Host {}

    /** Called only by the movement screen, once per frame. Never dispatch gameplay input from here. */
    List<Feature> render(MinecraftClient client, DrawContext context, RenderTickCounter counter);

    /** Offsets retain recovered screen-pixel semantics, including BOTTOM_CENTER_L/R. */
    record State(Anchor anchor, float x, float y, float scale, boolean enabled) {
        public State {
            Objects.requireNonNull(anchor);
            if (!Float.isFinite(x) || !Float.isFinite(y) || !Float.isFinite(scale) || scale <= 0)
                throw new IllegalArgumentException("Invalid editor placement");
        }
    }

    /** Retain the live object identity. History reads state again instead of retaining a settings copy. */
    interface Binding {
        State state();
        void place(Anchor anchor, float x, float y);
        void scale(float scale);
        void enabled(boolean enabled);
    }

    /** id is stable within the owning bridge; drawn is the painter's result, never a guessed box. */
    record Feature(String id, HudPlacement drawn, Binding binding) {
        public Feature {
            Objects.requireNonNull(id);
            Objects.requireNonNull(drawn);
            Objects.requireNonNull(binding);
        }
    }

    @FunctionalInterface
    interface Placer { void place(Anchor anchor, float x, float y); }

    static Binding binding(Supplier<State> read, Placer place, Consumer<Float> scale, Consumer<Boolean> enabled) {
        return new Binding() {
            public State state() { return read.get(); }
            public void place(Anchor anchor, float x, float y) { place.place(anchor, x, y); }
            public void scale(float value) { scale.accept(value); }
            public void enabled(boolean value) { enabled.accept(value); }
        };
    }

    /** For common recovered settings. A child owner may supply its own enable/disable lifecycle. */
    static Binding hud(HudSettings settings, Consumer<Boolean> enabled) {
        return binding(() -> new State(settings.anchor, settings.x, settings.y, settings.scale, settings.enabled),
                (anchor, x, y) -> { settings.anchor = anchor; settings.x = x; settings.y = y; },
                value -> settings.scale = value, enabled);
    }

    static Binding hud(HudSettings settings) { return hud(settings, value -> settings.enabled = value); }

    static List<Feature> painted(String id, HudPlacement placement, Binding binding) {
        return placement == null || placement.width() <= 0 || placement.height() <= 0 ? List.of()
                : List.of(new Feature(id, placement, binding));
    }
}
