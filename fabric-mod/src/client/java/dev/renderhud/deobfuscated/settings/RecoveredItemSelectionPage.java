package dev.renderhud.deobfuscated.settings;

import com.google.gson.JsonObject;
import dev.lunarmodules.modules.itemcustomizer.ItemCustomizer;
import dev.lunarmodules.modules.itemcustomizer.ItemRegistry;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.inventorypack.settings.InventorySettingsLabels;
import dev.renderhud.menu.NativeModuleSettings;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;

/** Native projection of C_02071's selectedItems list using the installed owner's registry. */
final class RecoveredItemSelectionPage implements NativeModuleSettings.Page {
    private final ModuleBridge bridge;
    private final ItemCustomizer owner;
    private final Consumer<ModuleBridge> persist;
    private final boolean dropped;
    private final List<NativeModuleSettings.Option> options;

    RecoveredItemSelectionPage(ModuleBridge bridge, ItemCustomizer owner, Consumer<ModuleBridge> persist, boolean dropped) {
        this.bridge = bridge;
        this.owner = owner;
        this.persist = persist;
        this.dropped = dropped;
        ItemRegistry registry = registry(owner);
        options = registry.ordered.stream().map(entry -> NativeModuleSettings.Option.toggle(
                RecoveredSettingsCodec.escape(entry.id), label(entry))).toList();
    }

    static String label(ItemRegistry.Entry entry) {
        return entry.label(InventorySettingsLabels.translate("settings.labels.suffix_strong", "Strong"),
                InventorySettingsLabels.translate("settings.labels.suffix_long", "Long"));
    }

    static ItemCustomizer owner(ModuleBridge bridge) {
        if (bridge.settings() instanceof ItemCustomizer owner) return owner;
        return dev.renderhud.deobfuscated.PortableModuleRegistry.instance().find("item-customizer") == bridge
                ? dev.renderhud.deobfuscated.visual.VisualItems.customizer() : null;
    }

    /** ItemCustomizer owns this exact snapshot privately; do not build a second item/potion catalog. */
    private static ItemRegistry registry(ItemCustomizer owner) {
        try {
            var field = ItemCustomizer.class.getDeclaredField("registry");
            field.setAccessible(true);
            return (ItemRegistry) field.get(owner);
        } catch (ReflectiveOperationException failure) {
            throw new IllegalStateException("Installed ItemCustomizer registry is unavailable", failure);
        }
    }

    public String id() { return "item-customizer:" + (dropped ? "CUSTOM_DROPPED_ITEMS" : "CUSTOM_HELD_ITEMS") + ":selectedItems"; }
    public String title() { return dropped ? "Dropped item selection" : "Held item selection"; }
    public String description() { return "Choose items to customize."; }
    public boolean structured() { return true; }
    public List<NativeModuleSettings.Option> options() { return options; }
    public List<NativeModuleSettings.Node> nodes() {
        List<NativeModuleSettings.Node> nodes = new ArrayList<>(NativeModuleSettings.Page.super.nodes());
        nodes.add(new NativeModuleSettings.Action("save", "Save settings"));
        return List.copyOf(nodes);
    }
    public void performAction(String id) {
        if (!id.equals("save")) throw new IllegalArgumentException("Unknown action " + id);
        persist.accept(bridge);
    }
    private Set<String> selected() { return dropped ? owner.dropped.selectedItems : owner.held.selectedItems; }
    private String item(String id) {
        if (options.stream().noneMatch(option -> option.id().equals(id)))
            throw new IllegalArgumentException("Item is no longer available: " + id);
        return RecoveredSettingsCodec.unescape(id);
    }
    public Object value(String id) { return selected().contains(item(id)); }
    public Object defaultValue(String id) { item(id); return false; }
    public void update(String id, String encoded) {
        if (!encoded.equals("true") && !encoded.equals("false")) throw new IllegalArgumentException("Boolean required");
        String item = item(id);
        boolean enabled = Boolean.parseBoolean(encoded);
        if (selected().contains(item) == enabled) return;
        JsonObject before = bridge.save().deepCopy();
        try {
            // Invalidate the bridge's scalar editor before source callbacks persist the owner.
            bridge.enabled(bridge.enabled());
            if (dropped) owner.dropped.selection(item, enabled);
            else owner.held.selection(item, enabled);
            persist.accept(bridge);
        } catch (java.io.UncheckedIOException failure) {
            throw failure;
        } catch (RuntimeException failure) {
            try { bridge.load(before); }
            catch (RuntimeException rollback) { failure.addSuppressed(rollback); }
            throw failure;
        }
    }
    public void reset(String id) { update(id, "false"); }
    public void resetAll() {
        for (String id : List.copyOf(selected())) reset(RecoveredSettingsCodec.escape(id));
    }
}
