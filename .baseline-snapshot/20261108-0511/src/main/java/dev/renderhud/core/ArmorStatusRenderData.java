package dev.renderhud.core;

import java.util.List;
import java.util.Objects;

/** Pure Armor Status render plan; the item renderer and texture are adapters. */
public record ArmorStatusRenderData(boolean visible, HudWidgetPlacement aggregatePlacement,
                                   ArmorStatusLayout.Layout layout, List<IndividualChild> children) {
    public ArmorStatusRenderData {
        Objects.requireNonNull(aggregatePlacement, "aggregatePlacement");
        Objects.requireNonNull(layout, "layout");
        children = List.copyOf(children);
    }

    public static ArmorStatusRenderData build(ArmorStatusState state, ArmorStatusInput input,
                                              ArmorStatusLayout.TextMetrics metrics) {
        Objects.requireNonNull(state, "state");
        Objects.requireNonNull(input, "input");
        ArmorStatusSettings settings = state.settings().copy();
        settings.normalize();
        ArmorStatusLayout.Layout layout = ArmorStatusLayout.measure(input, settings, metrics);
        List<IndividualChild> children = layout.individual().stream()
                .map(item -> {
                    HudWidgetPlacement configured = state.placements().get(item.slot());
                    HudWidgetPlacement placement = new HudWidgetPlacement(configured.x(), configured.y(),
                            configured.anchor(), (float) (configured.scale() * settings.scale));
                    return new IndividualChild(item.slot(), item, placement);
                })
                .toList();
        boolean visible = settings.enabled && (!input.typing() || settings.showWhileTyping)
                && (layout.aggregate().isPresent() ? !layout.aggregate().get().items().isEmpty() : !children.isEmpty());
        HudWidgetPlacement aggregatePlacement = new HudWidgetPlacement(state.aggregatePlacement().x(),
                state.aggregatePlacement().y(), state.aggregatePlacement().anchor(),
                (float) (state.aggregatePlacement().scale() * settings.scale));
        return new ArmorStatusRenderData(visible, aggregatePlacement, layout,
                visible ? children : List.of());
    }

    public record IndividualChild(ArmorStatusSlot slot, ArmorStatusLayout.Item item,
                                  HudWidgetPlacement placement) {
        public IndividualChild {
            Objects.requireNonNull(slot, "slot");
            Objects.requireNonNull(item, "item");
            Objects.requireNonNull(placement, "placement");
        }
    }
}
