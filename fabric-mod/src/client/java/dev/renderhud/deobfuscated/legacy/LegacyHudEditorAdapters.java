package dev.renderhud.deobfuscated.legacy;

import dev.lunarmodules.core.HudPlacement;
import dev.lunarmodules.core.HudSettings;
import dev.lunarmodules.modules.cooldowns.Cooldowns;
import dev.lunarmodules.modules.coordinates.Coordinates;
import dev.lunarmodules.modules.directionhud.DirectionHud;
import dev.lunarmodules.modules.f3display.F3Display;
import dev.lunarmodules.modules.fps.FpsModule;
import dev.lunarmodules.modules.memory.MemoryModule;
import dev.lunarmodules.modules.momentum.MomentumModule;
import dev.lunarmodules.modules.ping.PingModule;
import dev.lunarmodules.render.TextHudRenderer;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.editor.PortableHudEditor;
import net.minecraft.client.MinecraftClient;

import java.util.ArrayList;
import java.util.List;

/** Editor-only native observations around the original live painters. No owner fields are reflected. */
public final class LegacyHudEditorAdapters {
    private LegacyHudEditorAdapters() {}

    @FunctionalInterface
    private interface TextPainter {
        TextHudRenderer.Layout paint(MinecraftClient client, LegacyCanvas canvas, int width, int height);
    }

    public static PortableHudEditor forBridge(ModuleBridge bridge) {
        return switch (bridge.id()) {
            case "fps" -> text(bridge, LegacyHudModules.fps().settings().hud,
                    (client, canvas, w, h) -> LegacyHudModules.fps().render(canvas, new FpsModule.Inputs(client.getCurrentFps()), w, h));
            case "clock" -> text(bridge, LegacyHudModules.clock().settings().hud,
                    (client, canvas, w, h) -> LegacyHudModules.clock().render(canvas, w, h));
            case "memory" -> text(bridge, LegacyHudModules.memory().settings().hud,
                    (client, canvas, w, h) -> LegacyHudModules.memory().render(canvas, MemoryModule.Inputs.currentRuntime(), w, h));
            case "day-counter" -> text(bridge, LegacyHudModules.day().settings().hud,
                    (client, canvas, w, h) -> LegacyHudModules.day().render(canvas,
                            new dev.lunarmodules.modules.daycounter.DayCounterModule.Input(true, true,
                                    client.world.getTimeOfDay(), client.world.getTime(), true),
                            (key, days) -> LegacyHudModules.label("day_counter", key, days), w, h));
            case "playtime" -> text(bridge, LegacyHudModules.playtime().settings().hud,
                    (client, canvas, w, h) -> LegacyHudModules.playtime().render(canvas,
                            new dev.lunarmodules.modules.playtime.PlaytimeModule.Input(System.currentTimeMillis(), 0,
                                    java.util.Locale.getDefault(), true), dev.lunarmodules.modules.playtime.PlaytimeModule.LIVE, w, h));
            case "cps" -> text(bridge, LegacyHudModules.cps().settings.hud,
                    (client, canvas, w, h) -> LegacyHudModules.cps().render(canvas, w, h));
            case "server-address" -> text(bridge, LegacyHudModules.serverAddress().settings.hud,
                    (client, canvas, w, h) -> {
                        var layout = LegacyHudModules.serverAddress().render(canvas,
                                LegacyHudModules.server(client), () -> LegacyHudModules.label("shared_info", "players_world"),
                                dev.lunarmodules.modules.serveraddress.ServerAddressModule.ReplayValues.live(), true, w, h);
                        return layout == null ? null : new TextHudRenderer.Layout(layout.placement(), layout.text(), layout.textX(), layout.textY());
                    });
            case "combo" -> text(bridge, LegacyHudModules.combo().settings.hud,
                    (client, canvas, w, h) -> LegacyHudModules.combo().render(canvas, w, h));
            case "reach-display" -> text(bridge, LegacyHudModules.reach().settings.hud,
                    (client, canvas, w, h) -> LegacyHudModules.reach().render(canvas, () -> LegacyHudModules.label("shared_info", "blocks"), w, h));
            case "momentum" -> text(bridge, LegacyHudModules.momentum().settings.hud, (client, canvas, w, h) -> {
                var p = client.player;
                return LegacyHudModules.momentum().render(canvas, new MomentumModule.Input(new MomentumModule.PlayerSnapshot(
                        p.getX(), p.getY(), p.getZ(), p.prevX, p.prevY, p.prevZ)), () -> System.nanoTime() / 1_000_000L, w, h);
            });
            case "ping" -> ping();
            case "coordinates" -> coordinates();
            case "direction-hud" -> direction();
            case "armor-status" -> LegacyArmorEditor::render;
            case "cooldowns" -> cooldowns();
            case "f3-display" -> debug();
            default -> PortableHudEditor.NONE;
        };
    }

    private static PortableHudEditor text(ModuleBridge owner, HudSettings settings, TextPainter painter) {
        var binding = PortableHudEditor.hud(settings, owner::enabled);
        return (client, context, counter) -> {
            if (!settings.enabled) return List.of();
            try (var canvas = new LegacyCanvas(context, owner.id())) {
                var layout = painter.paint(client, canvas, context.getScaledWindowWidth(), context.getScaledWindowHeight());
                return PortableHudEditor.painted("hud", layout == null ? null : layout.placement(), binding);
            }
        };
    }

    private static PortableHudEditor ping() {
        var module = LegacyHudModules.ping();
        var settings = module.hud.settings.hud;
        return (client, context, counter) -> {
            if (!settings.enabled) return List.of();
            try (var canvas = new LegacyCanvas(context, "ping")) {
                var layout = module.hud.render(canvas, () -> LegacyHudModules.label("shared_info", "ms"), PingModule.ReplayValues.live(),
                        context.getScaledWindowWidth(), context.getScaledWindowHeight());
                return PortableHudEditor.painted("hud", layout.placement(), PortableHudEditor.hud(settings));
            }
        };
    }

    private static PortableHudEditor.Binding coordinatesBinding(Coordinates.Placement placement, java.util.function.BooleanSupplier enabled,
                                                                 java.util.function.Consumer<Boolean> toggle) {
        return PortableHudEditor.binding(() -> new PortableHudEditor.State(placement.anchor, placement.x, placement.y, placement.scale, enabled.getAsBoolean()),
                (anchor, x, y) -> { placement.anchor = anchor; placement.x = x; placement.y = y; },
                value -> placement.scale = value, toggle);
    }

    private static PortableHudEditor coordinates() {
        var module = LegacyDisplayModules.coordinates();
        return (client, context, counter) -> {
            try (var canvas = new LegacyCanvas(context, "coordinates")) {
                var layouts = module.render(canvas, new Coordinates.GameProvider() {
                    public Coordinates.Player player() {
                        var p = client.player;
                        return new Coordinates.Player(p.getX(), p.getBoundingBox().minY, p.getY(), p.getZ(), p.getYaw());
                    }
                    public Coordinates.Biome biome() {
                        return new Coordinates.Biome(LegacyDisplayModules.biome(client), module.settings.children.get(Coordinates.Child.BIOME).textColor);
                    }
                    public String translateBiomeLabel() { return LegacyHudModules.label("coordinates", "biome"); }
                }, new Coordinates.Frame(context.getScaledWindowWidth(), context.getScaledWindowHeight(), true, false));
                var features = new ArrayList<PortableHudEditor.Feature>();
                for (var layout : layouts) {
                    var child = layout.child() == null ? null : module.settings.children.get(layout.child());
                    var binding = child == null ? coordinatesBinding(module.settings.placement, () -> module.settings.enabled, value -> module.settings.enabled = value)
                            : coordinatesBinding(child.placement, () -> child.enabled, value -> child.enabled = value);
                    features.addAll(PortableHudEditor.painted(child == null ? "group" : layout.child().name(),
                            new HudPlacement(layout.x(), layout.y(), layout.scale(), layout.size().width(), layout.size().height()), binding));
                }
                return List.copyOf(features);
            }
        };
    }

    private static DirectionHud.Entity directionEntity(net.minecraft.entity.Entity entity) {
        return entity == null ? null : new DirectionHud.Entity(entity.getX(), entity.getZ(), entity.getYaw());
    }

    private static PortableHudEditor direction() {
        var module = LegacyDisplayModules.direction();
        var s = module.settings;
        var binding = PortableHudEditor.binding(() -> new PortableHudEditor.State(s.anchor, s.x, s.y, s.scale, s.enabled),
                (anchor, x, y) -> { s.anchor = anchor; s.x = x; s.y = y; }, value -> s.scale = value, value -> s.enabled = value);
        return (client, context, counter) -> {
            try (var canvas = new LegacyCanvas(context, "direction-hud")) {
                var layout = module.render(canvas, new DirectionHud.Frame(context.getScaledWindowWidth(), context.getScaledWindowHeight(),
                        true, false, directionEntity(client.player), directionEntity(client.getCameraEntity())),
                        () -> new DirectionHud.MarkerSnapshot(false, List.of(), null, List.of(), false, List.of(), false, List.of()));
                return layout.rendered() ? PortableHudEditor.painted("hud", new HudPlacement(layout.x(), layout.y(), layout.scale(),
                        layout.size().width(), layout.size().height()), binding) : List.of();
            }
        };
    }

    private static PortableHudEditor cooldowns() {
        var module = LegacyDisplayModules.cooldowns();
        var settings = module.settings;
        var binding = PortableHudEditor.binding(
                () -> new PortableHudEditor.State(settings.position, settings.x, settings.y, settings.scale, settings.enabled),
                (anchor, x, y) -> { settings.position = anchor; settings.x = x; settings.y = y; },
                value -> settings.scale = value, value -> settings.enabled = value);
        return (client, context, counter) -> {
            if (!settings.enabled) return List.of();
            try (var canvas = new LegacyCanvas(context, "cooldowns")) {
                Cooldowns.Layout layout = module.renderAtViewportLayout(canvas, canvas, LegacyDisplayModules.cooldownItems(),
                        System.currentTimeMillis(), true, context.getScaledWindowWidth(), context.getScaledWindowHeight(),
                        client.getWindow().getScaleFactor());
                canvas.painted();
                return PortableHudEditor.painted("hud", layout.placement(), binding);
            }
        };
    }

    private static PortableHudEditor debug() {
        var module = LegacyDebugBridge.display();
        return (client, context, counter) -> {
            try (var canvas = new LegacyCanvas(context, "f3-display")) {
                var layouts = module.render(canvas, new LegacyEditorDebug(client), new F3Display.Frame(context.getScaledWindowWidth(),
                        context.getScaledWindowHeight(), LegacyModules.VERSION, client.getDebugHud().shouldShowDebugHud(), true,
                        client.hasReducedDebugInfo(), System.currentTimeMillis(), counter.getTickDelta(false)));
                var features = new ArrayList<PortableHudEditor.Feature>();
                for (var layout : layouts) {
                    var child = module.children().stream().filter(value -> value.id.equals(layout.id())).findFirst().orElse(null);
                    if (child == null) continue;
                    var binding = PortableHudEditor.binding(() -> new PortableHudEditor.State(child.anchor, child.x, child.y, child.scale, child.enabled),
                            (anchor, x, y) -> { child.anchor = anchor; child.x = x; child.y = y; }, value -> child.scale = value, value -> child.enabled = value);
                    features.addAll(PortableHudEditor.painted(child.id, new HudPlacement(layout.x(), layout.y(), layout.scale(), layout.width(), layout.height()), binding));
                }
                return List.copyOf(features);
            }
        };
    }
}
