package dev.renderhud.client;

import dev.renderhud.core.ArmorStatusSlot;
import dev.renderhud.core.F3DisplayChild;
import dev.renderhud.core.HudAnchor;
import dev.renderhud.core.HudPlacement;
import dev.renderhud.core.HudWidgetPlacement;
import dev.renderhud.core.LocalHudModule;
import dev.renderhud.core.LocalHudState;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import dev.renderhud.deobfuscated.editor.PortableHudEditor;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

/** Movable HUD renderers for the movement editor, each backed by its module's stored placement. */
final class HudEditorElements {
    static final String FPS = "fps";
    static final String COORDINATES = "coordinates";
    static final String DIRECTION = "direction-hud";
    static final String ARMOR = "armor-status";
    static final String F3 = "f3-display";
    static final float MIN_SCALE = 0.25f;
    static final float MAX_SCALE = 5.0f;

    private HudEditorElements() {
    }

    static String armorId(ArmorStatusSlot slot) {
        return ARMOR + ":" + slot.name();
    }

    static String f3Id(F3DisplayChild child) {
        return F3 + ":" + child.name();
    }

    static String localId(LocalHudModule module) {
        return module.id();
    }

    /**
     * One editor feature. {@code scale} is the effective HUD scale used by the placement
     * calculator; {@code moduleId} names the settings page and the module that delete disables.
     */
    record Element(String id, String moduleId, HudAnchor anchor, HudPlacement.Offsets offsets, float scale,
                   HudPlacement drawn, Placer placer, Consumer<Float> scaler, Toggle toggle,
                   Supplier<PortableHudEditor.State> live, Runnable persist) {
        Element(String id, String moduleId, HudAnchor anchor, HudPlacement.Offsets offsets, float scale,
                HudPlacement drawn, Placer placer, Consumer<Float> scaler, Toggle toggle) {
            this(id, moduleId, anchor, offsets, scale, drawn, placer, scaler, new TrackedToggle(toggle), null, null);
        }

        public HudAnchor anchor() { return live == null ? anchor : HudAnchor.valueOf(live.get().anchor().name()); }
        public HudPlacement.Offsets offsets() {
            if (live == null) return offsets;
            var state = live.get();
            return new HudPlacement.Offsets(state.x(), state.y());
        }
        public float scale() { return live == null ? scale : live.get().scale(); }
        boolean enabled() { return live == null ? ((TrackedToggle) toggle).enabled : live.get().enabled(); }

        float width() {
            return drawn.width();
        }

        float height() {
            return drawn.height();
        }

        void place(HudAnchor nextAnchor, HudPlacement.Offsets nextOffsets) {
            placer.place(nextAnchor, nextOffsets);
        }

        void scale(float nextScale) {
            scaler.accept(nextScale);
        }

        void setEnabled(boolean enabled) {
            toggle.set(enabled);
        }
    }

    @FunctionalInterface
    interface Placer {
        void place(HudAnchor anchor, HudPlacement.Offsets offsets);
    }

    @FunctionalInterface
    interface Toggle {
        void set(boolean enabled);
    }

    private static final class TrackedToggle implements Toggle {
        private final Toggle delegate;
        private boolean enabled = true;
        TrackedToggle(Toggle delegate) { this.delegate = delegate; }
        public void set(boolean value) { delegate.set(value); enabled = value; }
    }

    /** Paint only explicit providers; every selectable rectangle is a real source layout from this frame. */
    static List<Element> renderPortable(DrawContext context, RenderTickCounter counter) {
        var client = MinecraftClient.getInstance();
        if (client.player == null || client.world == null) return List.of();
        var registry = PortableModuleRegistry.instance();
        var elements = new ArrayList<Element>();
        for (var bridge : registry.entries()) {
            if (!bridge.enabled()) continue;
            for (var feature : bridge.hudEditor().render(client, context, counter)) {
                var binding = feature.binding();
                var state = binding.state();
                var p = feature.drawn();
                if (!state.enabled() || !Float.isFinite(p.x()) || !Float.isFinite(p.y()) || !Float.isFinite(p.scale())
                        || !Float.isFinite(p.width()) || !Float.isFinite(p.height()) || p.scale() <= 0 || p.width() <= 0 || p.height() <= 0) continue;
                elements.add(new Element("portable:" + bridge.id() + ":" + feature.id(), bridge.id(), HudAnchor.valueOf(state.anchor().name()),
                        new HudPlacement.Offsets(state.x(), state.y()), state.scale(), new HudPlacement(p.x(), p.y(), p.scale(), p.width(), p.height()),
                        (anchor, offsets) -> binding.place(dev.lunarmodules.core.Anchor.valueOf(anchor.name()), offsets.x(), offsets.y()),
                        binding::scale, binding::enabled, binding::state, () -> registry.save(bridge)));
            }
        }
        return elements;
    }

    /** Enabled features that painted a non-empty placement during the current editor frame. */
    static List<Element> collect(RenderHudClient hud) {
        List<Element> elements = new ArrayList<>();
        fps(hud, elements);
        coordinates(hud, elements);
        direction(hud, elements);
        armor(hud, elements);
        f3(hud, elements);
        for (LocalHudModule module : LocalHudModule.values()) local(hud, module, elements);
        return elements;
    }

    private static void add(List<Element> elements, String id, String moduleId, HudAnchor anchor,
                            HudPlacement.Offsets offsets, float scale, Placer placer,
                            Consumer<Float> scaler, Toggle toggle) {
        HudEditorFrame.drawn(id).ifPresent(drawn -> elements.add(new Element(id, moduleId, anchor, offsets,
                scale, drawn, placer, scaler, toggle)));
    }

    private static void fps(RenderHudClient hud, List<Element> elements) {
        var settings = hud.settings();
        if (!settings.enabled) return;
        add(elements, FPS, FPS, settings.anchor,
                new HudPlacement.Offsets((float) settings.x, (float) settings.y), clamp((float) settings.scale),
                (anchor, offsets) -> {
                    settings.anchor = anchor;
                    settings.x = offsets.x();
                    settings.y = offsets.y();
                },
                scale -> settings.scale = scale,
                enabled -> settings.enabled = enabled);
    }

    private static void coordinates(RenderHudClient hud, List<Element> elements) {
        var settings = hud.coordinatesSettings();
        if (!settings.enabled || settings.moveChildrenIndividually) return;
        var placement = hud.coordinatesPlacement();
        add(elements, COORDINATES, COORDINATES, placement.aggregateAnchor(), placement.aggregateOffset(),
                clamp((float) settings.scale),
                (anchor, offsets) -> hud.editCoordinatesPlacement(
                        hud.coordinatesPlacement().withAggregate(anchor, offsets)),
                scale -> settings.scale = scale,
                enabled -> settings.enabled = enabled);
    }

    private static void direction(RenderHudClient hud, List<Element> elements) {
        var state = hud.directionState();
        if (!state.settings().enabled) return;
        HudWidgetPlacement placement = state.placement();
        add(elements, DIRECTION, DIRECTION, placement.anchor(),
                new HudPlacement.Offsets(placement.x(), placement.y()),
                (float) (placement.scale() * state.settings().scale),
                (anchor, offsets) -> hud.editDirectionState(hud.directionState().withPlacement(
                        new HudWidgetPlacement(offsets.x(), offsets.y(), anchor, placement.scale()))),
                scale -> {
                    var next = hud.directionState().settings().copy();
                    next.scale = scale / placement.scale();
                    hud.editDirectionState(hud.directionState().withSettings(next));
                },
                enabled -> {
                    var next = hud.directionState().settings().copy();
                    next.enabled = enabled;
                    hud.editDirectionState(hud.directionState().withSettings(next));
                });
    }

    private static void armor(RenderHudClient hud, List<Element> elements) {
        var state = hud.armorState();
        if (!state.settings().enabled) return;
        double settingsScale = state.settings().scale;
        Toggle disable = enabled -> {
            var next = hud.armorState().settings().copy();
            next.enabled = enabled;
            hud.editArmorState(hud.armorState().withSettings(next));
        };
        if (!state.settings().moveArmorIndividually) {
            HudWidgetPlacement placement = state.aggregatePlacement();
            add(elements, ARMOR, ARMOR, placement.anchor(), new HudPlacement.Offsets(placement.x(), placement.y()),
                    (float) (placement.scale() * settingsScale),
                    (anchor, offsets) -> hud.editArmorState(hud.armorState().withAggregatePlacement(
                            new HudWidgetPlacement(offsets.x(), offsets.y(), anchor, placement.scale()))),
                    armorScaler(hud, placement.scale()), disable);
            return;
        }
        for (ArmorStatusSlot slot : ArmorStatusSlot.values()) {
            HudWidgetPlacement placement = state.placements().get(slot);
            if (placement == null) continue;
            add(elements, armorId(slot), ARMOR, placement.anchor(), new HudPlacement.Offsets(placement.x(), placement.y()),
                    (float) (placement.scale() * settingsScale),
                    (anchor, offsets) -> hud.editArmorState(hud.armorState().withPlacement(slot,
                            new HudWidgetPlacement(offsets.x(), offsets.y(), anchor, placement.scale()))),
                    armorScaler(hud, placement.scale()), disable);
        }
    }

    private static Consumer<Float> armorScaler(RenderHudClient hud, float placementScale) {
        return scale -> {
            var next = hud.armorState().settings().copy();
            next.scale = scale / placementScale;
            hud.editArmorState(hud.armorState().withSettings(next));
        };
    }

    private static void f3(RenderHudClient hud, List<Element> elements) {
        var state = hud.f3State();
        if (!state.settings().enabled) return;
        for (F3DisplayChild child : F3DisplayChild.values()) {
            HudWidgetPlacement placement = state.placements().get(child);
            if (placement == null) continue;
            add(elements, f3Id(child), F3, placement.anchor(), new HudPlacement.Offsets(placement.x(), placement.y()),
                    placement.scale(),
                    (anchor, offsets) -> hud.editF3State(hud.f3State().withPlacement(child,
                            new HudWidgetPlacement(offsets.x(), offsets.y(), anchor, current(hud, child).scale()))),
                    scale -> hud.editF3State(hud.f3State().withPlacement(child, current(hud, child).withScale(scale))),
                    enabled -> {
                        var next = hud.f3State().settings().copy();
                        next.enabled = enabled;
                        hud.editF3State(hud.f3State().withSettings(next));
                    });
        }
    }

    private static HudWidgetPlacement current(RenderHudClient hud, F3DisplayChild child) {
        return hud.f3State().placements().get(child);
    }

    private static void local(RenderHudClient hud, LocalHudModule module, List<Element> elements) {
        Supplier<LocalHudState> state = () -> hud.localHudState(module);
        if (!state.get().settings().enabled) return;
        HudWidgetPlacement placement = state.get().placement();
        add(elements, localId(module), module.id(), placement.anchor(),
                new HudPlacement.Offsets(placement.x(), placement.y()),
                (float) (placement.scale() * state.get().settings().scale),
                (anchor, offsets) -> hud.editLocalHudState(module, state.get().withPlacement(
                        new HudWidgetPlacement(offsets.x(), offsets.y(), anchor, placement.scale()))),
                scale -> {
                    var next = state.get().settings().copy();
                    next.scale = scale / placement.scale();
                    hud.editLocalHudState(module, state.get().withSettings(next));
                },
                enabled -> {
                    var next = state.get().settings().copy();
                    next.enabled = enabled;
                    hud.editLocalHudState(module, state.get().withSettings(next));
                });
    }

    private static float clamp(float scale) {
        return Float.isFinite(scale) ? Math.clamp(scale, MIN_SCALE, MAX_SCALE) : 1.0f;
    }
}
