package dev.renderhud.deobfuscated.hud;

import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudPlacement;
import dev.lunarmodules.modules.itemcounter.ItemCounter;
import dev.lunarmodules.modules.potioneffects.PotionEffects;
import dev.lunarmodules.modules.saturation.SaturationModule;
import dev.lunarmodules.modules.stopwatch.RunningStopwatch;
import dev.lunarmodules.modules.stopwatch.StopwatchModule;
import dev.lunarmodules.modules.stopwatch.Timer;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.editor.PortableHudEditor;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffectUtil;
import net.minecraft.text.Text;

import java.util.Collection;
import java.util.List;

/** Typed public owners only. Complex children without a placement result keep their owner settings UI. */
public final class AdditionalHudEditorAdapters {
    private AdditionalHudEditorAdapters() {}

    public static PortableHudEditor forBridge(ModuleBridge bridge) {
        return switch (bridge.id()) {
            case "pack-display" -> pack();
            case "saturation" -> saturation();
            case "potion-effects" -> potions();
            case "item-counter" -> itemCounter();
            case "stopwatch" -> stopwatch();
            default -> PortableHudEditor.NONE;
        };
    }

    private static PortableHudEditor itemCounter() {
        var module = AdditionalHudModules.itemCounter();
        return (client, context, counter) -> {
            if (module == null || !module.settings.enabled) return List.of();
            try (var canvas = new HudModuleCanvas(context)) {
                var result = module.render(canvas, context.getScaledWindowWidth(), context.getScaledWindowHeight(),
                        (float) client.getWindow().getScaleFactor());
                if (module.settings.itemCounterGrouped) {
                    // Group layout is measured on the first source pass and painted on the next one.
                    if (result.visible() && result.capturedBounds())
                        result = module.render(canvas, context.getScaledWindowWidth(), context.getScaledWindowHeight(),
                                (float) client.getWindow().getScaleFactor());
                    var group = module.settings.placement;
                    if (!result.visible() || group.width <= 0 || group.height <= 0) return List.of();
                    var binding = PortableHudEditor.binding(
                            () -> new PortableHudEditor.State(Anchor.valueOf(group.anchor.name()), group.x, group.y,
                                    group.scale, module.settings.enabled),
                            (anchor, x, y) -> { group.anchor = ItemCounter.Anchor.valueOf(anchor.name()); group.x = x; group.y = y; },
                            value -> group.scale = value, value -> module.settings.enabled = value);
                    return PortableHudEditor.painted("group", new HudPlacement(group.absoluteX(), group.absoluteY(),
                            group.scale, group.width, group.height), binding);
                }
                var features = new java.util.ArrayList<PortableHudEditor.Feature>();
                for (var child : module.children().values()) {
                    var settings = child.settings;
                    var placement = settings.placement;
                    if (!settings.enabled || !(settings.background || settings.renderItemIcon || settings.textSide != ItemCounter.TextSide.NONE)
                            || placement.width <= 0 || placement.height <= 0) continue;
                    var binding = PortableHudEditor.binding(
                            () -> new PortableHudEditor.State(Anchor.valueOf(placement.anchor.name()), placement.x, placement.y,
                                    child.scale(), settings.enabled),
                            (anchor, x, y) -> { placement.anchor = ItemCounter.Anchor.valueOf(anchor.name()); placement.x = x; placement.y = y; },
                            value -> placement.scale = value, child::setEnabled);
                    features.add(new PortableHudEditor.Feature(child.getId(), new HudPlacement(placement.absoluteX(),
                            placement.absoluteY(), child.scale(), placement.width, placement.height), binding));
                }
                return List.copyOf(features);
            }
        };
    }

    private static PortableHudEditor stopwatch() {
        var module = AdditionalHudModules.stopwatch();
        return (client, context, counter) -> {
            if (client.player == null || !module.settings().enabled) return List.of();
            try (var canvas = new HudModuleCanvas(context)) {
                var rendered = module.render(canvas, new StopwatchModule.Input(System.currentTimeMillis(), true, true,
                                java.util.Locale.getDefault()), new StopwatchModule.ChildStateProvider() {
                            public boolean overridePresent(String id) { return false; }
                            public boolean effectiveEnabled(String id) { return true; }
                        }, context.getScaledWindowWidth(), context.getScaledWindowHeight());
                var features = new java.util.ArrayList<PortableHudEditor.Feature>();
                for (var item : rendered) {
                    var timer = module.timers().get(item.id());
                    var stopwatch = module.stopwatches().get(item.id());
                    var hud = timer != null ? timer.settings().hud : stopwatch != null ? stopwatch.settings().hud : null;
                    if (hud == null || !hud.enabled || item.layout() == null) continue;
                    var owner = timer != null ? timer : stopwatch;
                    var binding = PortableHudEditor.hud(hud, value -> {
                        if (owner instanceof Timer child) child.setEnabled(value);
                        else ((RunningStopwatch) owner).setEnabled(value);
                    });
                    features.addAll(PortableHudEditor.painted(item.id(), item.layout().placement(), binding));
                }
                return List.copyOf(features);
            }
        };
    }

    private static PortableHudEditor pack() {
        return (client, context, counter) -> {
            var module = AdditionalHudModules.preparePackDisplay(client);
            if (module == null) return List.of();
            try (var canvas = new HudModuleCanvas(context)) {
                return PortableHudEditor.painted("hud", module.render(canvas, context.getScaledWindowWidth(), context.getScaledWindowHeight()),
                        PortableHudEditor.hud(module.settings().hud));
            }
        };
    }

    private static PortableHudEditor saturation() {
        var module = AdditionalHudModules.saturation();
        return (client, context, counter) -> {
            if (!module.settings().numberHud.enabled) return List.of();
            var food = client.player.getHungerManager();
            var player = new SaturationModule.Player(food.getFoodLevel(), food.getSaturationLevel(), client.player.hasVehicle(),
                    client.player.canConsume(false), client.player.canConsume(true));
            try (var canvas = new HudModuleCanvas(context)) {
                var layout = module.renderNumber(canvas, true, player, context.getScaledWindowWidth(), context.getScaledWindowHeight());
                return PortableHudEditor.painted("number", layout == null ? null : layout.placement(), PortableHudEditor.hud(module.settings().numberHud));
            }
        };
    }

    private static PotionEffects.Effect effect(StatusEffectInstance value) {
        // Use the existing explicit recovered-ID mapping rather than modern registry raw IDs.
        int id = 0;
        for (int candidate = 1; candidate <= 39; candidate++) {
            var entry = AdditionalHudModules.statusEffect(candidate);
            if (entry != null && entry.equals(value.getEffectType())) { id = candidate; break; }
        }
        var type = value.getEffectType().value();
        return new PotionEffects.Effect(id, type.getTranslationKey(), value.getDuration(), value.getAmplifier(), type.getColor(),
                value.isInfinite(), true, !type.isBeneficial(), -1);
    }

    private static PortableHudEditor potions() {
        var module = AdditionalHudModules.potions();
        var s = module.settings;
        var binding = PortableHudEditor.binding(() -> new PortableHudEditor.State(Anchor.valueOf(s.anchor.name()), s.x, s.y, s.scale, s.enabled),
                (anchor, x, y) -> { s.anchor = PotionEffects.Anchor.valueOf(anchor.name()); s.x = x; s.y = y; }, value -> s.scale = value, value -> s.enabled = value);
        return (client, context, counter) -> {
            var provider = new PotionEffects.EffectProvider() {
                public Collection<PotionEffects.Effect> activeEffects() { return client.player.getStatusEffects().stream().map(AdditionalHudEditorAdapters::effect).toList(); }
                public String translate(String key) { return Text.translatable(key).getString(); }
                public String vanillaDuration(PotionEffects.Effect value) {
                    var entry = AdditionalHudModules.statusEffect(value.id());
                    return entry == null ? "" : StatusEffectUtil.getDurationText(new StatusEffectInstance(entry, (int) value.durationTicks(), value.amplifier()), 1, 20).getString();
                }
                public boolean usesModernIcons() { return true; }
                public PotionEffects.Effect createPreview(int id, String name, int ticks, int amplifier) {
                    var entry = AdditionalHudModules.statusEffect(id);
                    if (entry == null) throw new IllegalArgumentException("Missing preview effect " + id);
                    return effect(new StatusEffectInstance(entry, ticks, amplifier));
                }
            };
            try (var canvas = new HudModuleCanvas(context)) {
                var result = module.render(canvas, provider, new PotionEffects.Frame(false, true), context.getScaledWindowWidth(),
                        context.getScaledWindowHeight(), (float) client.getWindow().getScaleFactor());
                return result.visible() ? PortableHudEditor.painted("hud", new HudPlacement(result.x(), result.y(), s.scale,
                        result.size().width(), result.size().height()), binding) : List.of();
            }
        };
    }

}
