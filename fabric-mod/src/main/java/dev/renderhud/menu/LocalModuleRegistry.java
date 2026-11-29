package dev.renderhud.menu;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import static dev.renderhud.menu.ModBrowserLayout.Category;

/**
 * Registry of modules that have a real local runtime implementation.
 *
 * <p>The recovered Lunar registry contains many more source declarations, but
 * a browser card is only created here after its settings, renderer and state
 * persistence exist in this Fabric port. This prevents deobfuscated metadata
 * from being mistaken for an implemented feature.</p>
 */
public final class LocalModuleRegistry {
    private static final List<Entry> EXTRA = new java.util.concurrent.CopyOnWriteArrayList<>();

    private LocalModuleRegistry() { }

    /** Adds a card for a module registered by the client runtime; it shows when its id is installed. */
    public static void registerExtra(Entry entry) {
        Objects.requireNonNull(entry, "entry");
        EXTRA.removeIf(existing -> existing.id().equals(entry.id()));
        EXTRA.add(entry);
    }

    public record Entry(String id, String name, Set<Category> categories,
                        List<String> keywords, boolean enabled) {
        public Entry {
            Objects.requireNonNull(id);
            Objects.requireNonNull(name);
            categories = Set.copyOf(categories);
            keywords = List.copyOf(keywords);
        }

        ModBrowserLayout.Mod browserMod() {
            return new ModBrowserLayout.Mod(id, name, categories, keywords, enabled);
        }
    }

    /** Returns only modules whose local renderer and persistence are real. */
    public static List<Entry> installed(boolean fpsEnabled) {
        return installed(fpsEnabled, false);
    }

    /** Returns the locally complete modules for the native browser. */
    public static List<Entry> installed(boolean fpsEnabled, boolean coordinatesEnabled) {
        return installed(fpsEnabled, coordinatesEnabled, Set.of());
    }

    /** Returns locally complete modules plus explicitly native-only HUD batches. */
    public static List<Entry> installed(boolean fpsEnabled, boolean coordinatesEnabled,
                                        Set<String> localHudModules) {
        Map<String, Boolean> enabled = new java.util.HashMap<>();
        for (String module : localHudModules) enabled.put(module, false);
        return installed(fpsEnabled, coordinatesEnabled, localHudModules, enabled);
    }

    /** Returns the local module set with live enabled values for each local HUD. */
    public static List<Entry> installed(boolean fpsEnabled, boolean coordinatesEnabled,
                                        Set<String> localHudModules,
                                        Map<String, Boolean> localHudEnabled) {
        Objects.requireNonNull(localHudModules, "localHudModules");
        Objects.requireNonNull(localHudEnabled, "localHudEnabled");
        var entries = new java.util.ArrayList<Entry>();
        entries.add(new Entry("fps", "FPS", Set.of(Category.HUD),
                List.of("frames per second", "framerate", "fps counter", "hud"), fpsEnabled));
        if (coordinatesEnabled) {
            entries.add(new Entry("coordinates", "Coordinates", Set.of(Category.HUD),
                    List.of("position", "location", "x y z", "hud"), true));
        }
        if (localHudModules.contains("clock")) {
            entries.add(new Entry("clock", "Clock", Set.of(Category.HUD),
                    List.of("time", "clock", "hud"), localHudEnabled.getOrDefault("clock", false)));
        }
        if (localHudModules.contains("memory")) {
            entries.add(new Entry("memory", "Memory", Set.of(Category.HUD),
                    List.of("ram", "jvm", "memory", "hud"), localHudEnabled.getOrDefault("memory", false)));
        }
        if (localHudModules.contains("day-counter")) {
            entries.add(new Entry("day-counter", "Day Counter", Set.of(Category.HUD),
                    List.of("days", "world time", "day counter", "hud"), localHudEnabled.getOrDefault("day-counter", false)));
        }
        if (localHudModules.contains("armor-status")) {
            entries.add(new Entry("armor-status", "Armor Status", Set.of(Category.HUD),
                    List.of("armor", "durability", "items", "hud"), localHudEnabled.getOrDefault("armor-status", false)));
        }
        if (localHudModules.contains("playtime")) {
            entries.add(new Entry("playtime", "Playtime", Set.of(Category.HUD),
                    List.of("session", "time", "playtime", "hud"), localHudEnabled.getOrDefault("playtime", false)));
        }
        if (localHudModules.contains("f3-display")) {
            entries.add(new Entry("f3-display", "F3 Display", Set.of(Category.HUD),
                    List.of("debug", "f3", "display", "hud"), localHudEnabled.getOrDefault("f3-display", false)));
        }
        if (localHudModules.contains("direction-hud")) {
            entries.add(new Entry("direction-hud", "Direction HUD", Set.of(Category.HUD),
                    List.of("compass", "direction", "heading", "hud"), localHudEnabled.getOrDefault("direction-hud", false)));
        }
        if (localHudModules.contains("time-changer")) {
            entries.add(new Entry("time-changer", "Time Changer", Set.of(Category.MECHANIC),
                    List.of("time", "world", "day", "night"), localHudEnabled.getOrDefault("time-changer", false)));
        }
        if (localHudModules.contains("zoom")) {
            entries.add(new Entry("zoom", "Zoom", Set.of(Category.MECHANIC),
                    List.of("camera", "fov", "zoom", "c"), localHudEnabled.getOrDefault("zoom", false)));
        }
        if (localHudModules.contains("lighting")) {
            entries.add(new Entry("lighting", "Lighting", Set.of(Category.MECHANIC),
                    List.of("full bright", "gamma", "lighting", "brightness"), localHudEnabled.getOrDefault("lighting", false)));
        }
        if (localHudModules.contains("crosshair")) {
            entries.add(new Entry("crosshair", "Crosshair", Set.of(Category.HUD),
                    List.of("aim", "reticle", "crosshair", "hud"), localHudEnabled.getOrDefault("crosshair", false)));
        }
        if (localHudModules.contains("chunk-borders")) {
            entries.add(new Entry("chunk-borders", "Chunk Borders", Set.of(Category.MECHANIC),
                    List.of("chunks", "borders", "grid", "debug"), localHudEnabled.getOrDefault("chunk-borders", false)));
        }
        if (localHudModules.contains("cooldowns")) {
            entries.add(new Entry("cooldowns", "Cooldowns", Set.of(Category.HUD),
                    List.of("cooldown", "timer", "items", "hud"), localHudEnabled.getOrDefault("cooldowns", false)));
        }
        if (localHudModules.contains("hitbox")) {
            entries.add(new Entry("hitbox", "Hitbox", Set.of(Category.MECHANIC),
                    List.of("entity", "bounding box", "debug", "hitbox"), localHudEnabled.getOrDefault("hitbox", false)));
        }
        if (localHudModules.contains("freelook")) {
            entries.add(new Entry("freelook", "Freelook", Set.of(Category.MECHANIC),
                    List.of("camera", "perspective", "freelook", "look"), localHudEnabled.getOrDefault("freelook", false)));
        }
        if (localHudModules.contains("nick-hider")) {
            entries.add(new Entry("nick-hider", "Nick Hider", Set.of(Category.MECHANIC),
                    List.of("name", "skin", "privacy", "nick"), localHudEnabled.getOrDefault("nick-hider", false)));
        }
        if (localHudModules.contains("toggle-sneak")) {
            entries.add(new Entry("toggle-sneak", "Toggle Sneak", Set.of(Category.MECHANIC),
                    List.of("sneak", "sprint", "fly boost", "toggle"), localHudEnabled.getOrDefault("toggle-sneak", false)));
        }
        if (localHudModules.contains("weather-changer")) {
            entries.add(new Entry("weather-changer", "Weather Changer", Set.of(Category.MECHANIC),
                    List.of("rain", "thunder", "weather", "sky"), localHudEnabled.getOrDefault("weather-changer", false)));
        }
        if (localHudModules.contains("cps")) {
            entries.add(new Entry("cps", "CPS", Set.of(Category.HUD),
                    List.of("clicks", "click speed", "cps", "hud"), localHudEnabled.getOrDefault("cps", false)));
        }
        if (localHudModules.contains("combo")) {
            entries.add(new Entry("combo", "Combo Counter", Set.of(Category.HUD),
                    List.of("combo", "hits", "pvp", "hud"), localHudEnabled.getOrDefault("combo", false)));
        }
        if (localHudModules.contains("reach-display")) {
            entries.add(new Entry("reach-display", "Reach Display", Set.of(Category.HUD),
                    List.of("reach", "distance", "pvp", "hud"), localHudEnabled.getOrDefault("reach-display", false)));
        }
        if (localHudModules.contains("ping")) {
            entries.add(new Entry("ping", "Ping", Set.of(Category.HUD, Category.SERVER),
                    List.of("latency", "ms", "ping", "hud"), localHudEnabled.getOrDefault("ping", false)));
        }
        if (localHudModules.contains("server-address")) {
            entries.add(new Entry("server-address", "Server Address", Set.of(Category.HUD, Category.SERVER),
                    List.of("ip", "server", "address", "hud"), localHudEnabled.getOrDefault("server-address", false)));
        }
        for (Entry extra : EXTRA) {
            if (localHudModules.contains(extra.id())) {
                entries.add(new Entry(extra.id(), extra.name(), extra.categories(), extra.keywords(),
                        localHudEnabled.getOrDefault(extra.id(), false)));
            }
        }
        return List.copyOf(entries);
    }

    static List<ModBrowserLayout.Mod> browserMods(boolean fpsEnabled) {
        return installed(fpsEnabled).stream().map(Entry::browserMod).toList();
    }

    static List<ModBrowserLayout.Mod> browserMods(boolean fpsEnabled, boolean coordinatesEnabled) {
        return installed(fpsEnabled, coordinatesEnabled).stream().map(Entry::browserMod).toList();
    }

    static List<ModBrowserLayout.Mod> browserMods(boolean fpsEnabled, boolean coordinatesEnabled,
                                                  Set<String> localHudModules) {
        return installed(fpsEnabled, coordinatesEnabled, localHudModules)
                .stream().map(Entry::browserMod).toList();
    }

    static List<ModBrowserLayout.Mod> browserMods(boolean fpsEnabled, boolean coordinatesEnabled,
                                                  Set<String> localHudModules,
                                                  Map<String, Boolean> localHudEnabled) {
        return installed(fpsEnabled, coordinatesEnabled, localHudModules, localHudEnabled)
                .stream().map(Entry::browserMod).toList();
    }
}
