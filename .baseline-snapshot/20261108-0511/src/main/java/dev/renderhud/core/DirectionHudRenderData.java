package dev.renderhud.core;

import java.util.Objects;

/** Pure Direction render plan with style dimensions and optional markers. */
public record DirectionHudRenderData(boolean visible, HudWidgetPlacement placement,
                                    DirectionHudLayout.Layout layout) {
    public DirectionHudRenderData {
        Objects.requireNonNull(placement, "placement");
        Objects.requireNonNull(layout, "layout");
    }

    public static DirectionHudRenderData build(DirectionHudState state, DirectionHudInput input) {
        Objects.requireNonNull(state, "state");
        Objects.requireNonNull(input, "input");
        DirectionHudSettings settings = state.settings().copy();
        settings.normalize();
        DirectionHudLayout.Layout layout = DirectionHudLayout.measure(input, settings);
        boolean visible = settings.enabled && (settings.showWithTab || !input.tabVisible())
                && layout.heading().isPresent();
        HudWidgetPlacement placement = new HudWidgetPlacement(state.placement().x(), state.placement().y(),
                state.placement().anchor(), (float) (state.placement().scale() * settings.scale));
        return new DirectionHudRenderData(visible, placement, layout);
    }
}
