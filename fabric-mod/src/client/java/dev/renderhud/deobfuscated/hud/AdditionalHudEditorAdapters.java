package dev.renderhud.deobfuscated.hud;

import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudPlacement;
import dev.lunarmodules.modules.potioneffects.PotionEffects;
import dev.lunarmodules.modules.saturation.SaturationModule;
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
            default -> PortableHudEditor.NONE;
        };
    }

    private static PortableHudEditor pack() {
        return (client, context, counter) -> {
            var module = AdditionalHudModules.packDisplay();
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
