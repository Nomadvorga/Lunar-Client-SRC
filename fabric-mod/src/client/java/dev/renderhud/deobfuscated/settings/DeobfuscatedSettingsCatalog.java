package dev.renderhud.deobfuscated.settings;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import dev.renderhud.inventorypack.InventoryPackRuntime;
import dev.renderhud.inventorypack.pack.FabricPackOrganizerScreen;
import dev.renderhud.inventorypack.settings.InventoryPackSettingsScreen;
import dev.renderhud.inventorypack.settings.NativeInventorySettingsScreen;
import dev.renderhud.inventorypack.settings.InventorySettingsLabels;
import dev.renderhud.menu.LocalModuleRegistry;
import dev.renderhud.menu.ModBrowserLayout.Category;
import net.minecraft.client.gui.screen.Screen;

import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Function;

/** Accepted source status and actual native screen routes are independent facts. */
public final class DeobfuscatedSettingsCatalog {
    public record NativeModule(String id, String name, String description, Set<Category> categories,
                               List<String> keywords, BooleanSupplier enabled, Consumer<Boolean> setEnabled,
                               Function<Screen, Screen> screen) {
        public NativeModule {
            java.util.Objects.requireNonNull(id); java.util.Objects.requireNonNull(name);
            java.util.Objects.requireNonNull(enabled); java.util.Objects.requireNonNull(setEnabled);
            java.util.Objects.requireNonNull(screen);
            categories = Set.copyOf(categories); keywords = List.copyOf(keywords);
        }
    }
    public record SourceStatus(String id, String name, String status, String detail) {}
    private static final Map<String, NativeModule> NATIVE = new LinkedHashMap<>();
    private static final Map<String, SourceStatus> SOURCES = new LinkedHashMap<>();
    private static final Set<String> REGISTERED_BRIDGES = new java.util.HashSet<>();
    private static boolean installed;
    private DeobfuscatedSettingsCatalog() {}

    /** Register only after the native runtime, settings and persistence exist. Metadata cannot create a route. */
    public static synchronized void registerNative(NativeModule module) {
        NATIVE.put(module.id(), module);
        LocalModuleRegistry.registerExtra(new LocalModuleRegistry.Entry(module.id(), module.name(),
                module.categories(), module.keywords(), false));
    }
    public static synchronized NativeModule nativeModule(String id) { return NATIVE.get(id); }
    public static synchronized Set<String> nativeIds() { return Set.copyOf(NATIVE.keySet()); }
    public static synchronized Collection<NativeModule> nativeModules() { return List.copyOf(NATIVE.values()); }
    public static synchronized List<SourceStatus> sourceStatuses() { return List.copyOf(SOURCES.values()); }
    public static synchronized void acceptSourceStatuses(Collection<SourceStatus> statuses) {
        for (SourceStatus status : statuses) SOURCES.put(status.id(), status);
    }

    public static String moduleName(ModuleBridge bridge) {
        String fallback = java.util.Arrays.stream(bridge.id().split("-"))
                .map(word -> Character.toUpperCase(word.charAt(0)) + word.substring(1))
                .collect(java.util.stream.Collectors.joining(" "));
        return InventorySettingsLabels.translate("features." + bridge.sourceId() + ".details.name", fallback);
    }

    /** Late registrations are visible on the next menu frame; source metadata never enters this set. */
    public static synchronized Set<String> bridgeIds() {
        var ids = new java.util.HashSet<String>();
        for (ModuleBridge bridge : PortableModuleRegistry.instance().entries()) {
            ids.add(bridge.id());
            if (REGISTERED_BRIDGES.add(bridge.id()) && LocalModuleRegistry.installed(false, true, Set.of(bridge.id()))
                    .stream().noneMatch(entry -> entry.id().equals(bridge.id())))
                LocalModuleRegistry.registerExtra(new LocalModuleRegistry.Entry(
                        bridge.id(), moduleName(bridge), Set.of(Category.MECHANIC),
                        List.of(bridge.id(), bridge.sourceId(), "portable"), false));
        }
        return Set.copyOf(ids);
    }

    /** Called by RenderHudClient; all runtime reads are deferred until the screen is actually used. */
    public static synchronized void install() {
        if (installed) return;
        installed = true;
        registerNative(new NativeModule("inventory-mod", "Inventory Mod", "Inventory options and four child modules.",
                Set.of(Category.MECHANIC), List.of("inventory", "slots", "locking", "binding", "search"),
                () -> InventoryPackRuntime.instance().inventory().rawEnabled(),
                value -> { InventoryPackRuntime.instance().inventory().setEnabled(value); InventoryPackRuntime.instance().requestSave(); },
                InventoryPackSettingsScreen::new));
        registerNative(new NativeModule("pack-organizer", "Pack Organizer", "Pack settings and vanilla resource packs.",
                Set.of(Category.MECHANIC), List.of("packs", "resource packs", "incompatible"),
                () -> InventoryPackRuntime.instance().packs().rawEnabled(),
                value -> { InventoryPackRuntime.instance().packs().setEnabled(value); InventoryPackRuntime.instance().requestSave(); },
                FabricPackOrganizerScreen::new));
        String[] ids = {"slot-locking", "slot-binding", "inventory-hud", "inventory-search"};
        String[] names = {"Slot Locking", "Slot Binding", "Inventory HUD", "Inventory Search"};
        String[] children = {"SLOT_LOCKING", "SLOT_BINDING", "INVENTORY_HUD", "INVENTORY_SEARCH"};
        for (int n = 0; n < ids.length; n++) {
            String child = children[n];
            registerNative(new NativeModule(ids[n], names[n], "Child of Inventory Mod; requires the parent to be enabled.",
                    Set.of(n == 2 ? Category.HUD : Category.MECHANIC), List.of("inventory", names[n]),
                    () -> InventoryPackRuntime.instance().inventory().lifecycle().child(child).rawSwitch(),
                    value -> { InventoryPackRuntime.instance().inventory().lifecycle().child(child).setSwitch(value); InventoryPackRuntime.instance().requestSave(); },
                    parent -> new NativeInventorySettingsScreen(parent, child)));
        }
        acceptSourceStatuses(SourceStatusSnapshot.entries());
        loadSourceStatuses();
    }

    /** Optional current audit resource. Also accepts the full authority SOURCE-CATALOG.json schema.
     * Metadata can update disabled-row status, but cannot create a functional card. */
    private static void loadSourceStatuses() {
        try (var input = DeobfuscatedSettingsCatalog.class.getResourceAsStream(
                "/assets/renderhud/deobfuscated/accepted-modules.json")) {
            if (input == null) return;
            var root = JsonParser.parseReader(new InputStreamReader(input, StandardCharsets.UTF_8));
            var entries = root.isJsonArray() ? root.getAsJsonArray() : root.getAsJsonObject().getAsJsonArray("modules");
            if (entries == null) return;
            for (JsonElement element : entries) {
                var row = element.getAsJsonObject();
                String id = row.has("id") ? row.get("id").getAsString()
                        : row.has("fabricBrowserId") ? row.get("fabricBrowserId").getAsString() : row.get("moduleId").getAsString();
                String status = row.has("status") ? row.get("status").getAsString()
                        : row.has("portable") ? row.getAsJsonObject("portable").get("status").getAsString() : "Source status supplied";
                SOURCES.put(id, new SourceStatus(id, row.has("name") ? row.get("name").getAsString() : id,
                        status,
                        row.has("detail") ? row.get("detail").getAsString() : "Fabric settings are not installed."));
            }
        } catch (java.io.IOException | RuntimeException failure) {
            org.slf4j.LoggerFactory.getLogger("renderhud-settings-catalog").warn("Cannot read module source-status data", failure);
        }
    }
}
