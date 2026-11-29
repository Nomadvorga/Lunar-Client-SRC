package dev.renderhud.core;

import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Pure render plan for F3 Display; drawing remains an adapter concern. */
public record F3DisplayRenderData(boolean visible, F3DisplayLayout.Layout layout,
                                  List<Child> children, Animation animation) {
    public F3DisplayRenderData {
        Objects.requireNonNull(layout, "layout");
        children = List.copyOf(children);
        Objects.requireNonNull(animation, "animation");
    }

    public static F3DisplayRenderData build(F3DisplayState state, F3DisplayInput input,
                                            F3DisplayLayout.TextMetrics metrics) {
        Objects.requireNonNull(state, "state");
        Objects.requireNonNull(input, "input");
        Objects.requireNonNull(metrics, "metrics");
        F3DisplaySettings settings = state.settings().copy();
        settings.normalize();
        // In game a child shows only while F3 is open (alwaysShow defaults to false);
        // onlyMoversInF3 only gates the editor preview.
        boolean visible = settings.enabled && input.f3Visible();
        F3DisplayLayout.Layout layout = F3DisplayLayout.measure(input, settings, metrics);
        if (!visible) return new F3DisplayRenderData(false, layout, List.of(), animation(settings));

        List<Child> children = layout.children().stream()
                .map(child -> new Child(child.child(), state.placements().get(child.child()), child))
                .toList();
        return new F3DisplayRenderData(!children.isEmpty(), layout, children, animation(settings));
    }

    private static Animation animation(F3DisplaySettings settings) {
        return new Animation(settings.enterAnimationDuration, settings.exitAnimationDuration);
    }

    public record Child(F3DisplayChild child, HudWidgetPlacement placement, F3DisplayLayout.Child layout) {
        public Child {
            Objects.requireNonNull(child, "child");
            Objects.requireNonNull(placement, "placement");
            Objects.requireNonNull(layout, "layout");
        }
    }

    public record Animation(double enterDuration, double exitDuration) {
        public Animation {
            if (!Double.isFinite(enterDuration) || enterDuration < 0.0
                    || !Double.isFinite(exitDuration) || exitDuration < 0.0) {
                throw new IllegalArgumentException("animation duration must be finite and non-negative");
            }
        }
    }
}
