package dev.renderhud.inventorypack.settings;

import dev.lunarmodules.modules.inventorymod.InventoryConfiguration;
import dev.lunarmodules.modules.inventorymod.InventoryLifecycle;
import dev.lunarmodules.modules.inventorymod.InventoryMod;
import dev.lunarmodules.modules.inventorymod.InventoryTraits;
import dev.lunarmodules.modules.inventorymod.Options;

import java.util.Map;

/** Whole-profile loads replace local color values and nested chroma preferences. */
public final class InventoryProfileColors {
    private static final InventoryTraits.Key<InventoryConfiguration> COLORS =
            InventoryLifecycle.REGISTRY.register("renderhud_profile_colors");

    private InventoryProfileColors() { }

    public static void install(InventoryMod inventory) { install(inventory.lifecycle().root()); }

    private static void install(InventoryLifecycle.Node node) {
        node.traits().put(COLORS, new InventoryConfiguration() {
            public int priority() { return 199; }
            public void load(Map<String, ?> profile) {
                // Source ColorValue.load leaves children intact for absent/primitive
                // values and leaves the base intact for an object without "value".
                // Reset before its priority-200 loader, preserving live identities.
                for (Options.Setting setting : node.settings().all())
                    if (setting instanceof Options.ColorValue color) color.resetAll();
            }
            public void save(Map<String, Object> profile) { }
        });
        node.children().forEach(InventoryProfileColors::install);
    }
}
