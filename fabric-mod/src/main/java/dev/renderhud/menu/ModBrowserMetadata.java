package dev.renderhud.menu;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

import static dev.renderhud.menu.ModBrowserLayout.Category;
import static dev.renderhud.menu.ModBrowserLayout.Mod;
import static dev.renderhud.menu.ModBrowserLayout.View;

/**
 * Static native metadata, not a module registry. Source getId() and metadata declarations are
 * identified by modules-deobf/inventory/modules.csv. The base module builds feature icons from
 * lower-case source ids at 20x20 / 52x52 and returns null when the resource is absent
 * (OHIC.../CIOO...java:99-102,362-367). No other module's icon is substituted.
 *
 * <p>Categories are the supplied source defaults. The original optional remote metadata override
 * is not simulated. HUD is added only for a source HUD owner, as in OOOIO...java:125-137.</p>
 */
public final class ModBrowserMetadata {
    public record Icon(String path, int sourceWidth, int sourceHeight) {
        public int drawWidth() { return sourceWidth / 2; }
        public int drawHeight() { return sourceHeight / 2; }
    }

    /** Only metadata is exposed here: looking up a declaration cannot install a runtime module. */
    public record Metadata(String sourceId, Set<Category> categories) {
        public Metadata {
            Objects.requireNonNull(sourceId);
            categories = Set.copyOf(categories);
        }
    }

    private static final Map<String, Metadata> MODULES = declarations();

    /** Exact supplied pairs in tools/web-runtime/runtime/ui/icons/features/. */
    private static final Set<String> ICON_STEMS = Set.of(
            "2d_items", "3d_skins", "armorstatus", "audio_subtitles", "auto_text_actions", "auto_text_hotkey",
            "block_outline", "bossbar", "camera", "camerafov", "camerashake", "chat", "chromakeying",
            "chunk_borders", "clock", "color_saturation", "combo", "cooldowns", "coordinates", "cps",
            "crosshair", "damage_tint", "day_counter", "direction_hud", "entityoverrides", "f3_display",
            "fog", "fov", "fps", "freelook", "glint_colorizer", "hide", "hit_color", "hitbox", "horse_stats",
            "hurt_cam", "hypixel_bedwars", "hypixel_mod", "image", "inventory_mod", "item_counter",
            "item_physics", "item_tracker", "keystrokes", "kill_sounds", "lighting", "markers", "memory",
            "menu_blur", "minimap", "mob_size", "motion_blur", "mumble_link", "name", "nametag", "neu",
            "nick_hider", "one_seven_visuals", "overlay_mod", "pack_display", "pack_organizer", "packs",
            "panorama_maker", "particle_changer", "ping", "potion_effects", "pvp_info", "quickplay", "radio",
            "reach_display", "replaymod", "rewind", "saturation", "sba", "scoreboard", "screenshot",
            "scrollable_tooltips", "server_address", "server_voice", "shader", "shields", "shiny_pots",
            "shulker_preview", "skin", "skyblock", "snaplook", "sound_changer", "sounds", "speed", "stopwatch",
            "tab", "team_view", "text", "tier_tagger", "time_changer", "titles", "tnt_countdown",
            "toggle_sneak", "totem_counter", "uhc_overlay", "uirendering", "waypoints", "weather_changer",
            "worldedit_cui", "worldrendering", "zoom");

    private ModBrowserMetadata() { }

    public static Optional<Metadata> find(String browserId) {
        return Optional.ofNullable(MODULES.get(browserId));
    }

    /** Empty for missing original resources (including PLAYTIME), never a generic XYZ fallback. */
    public static Optional<Icon> icon(String browserId, View view) {
        Objects.requireNonNull(view);
        if (browserId == null || !browserId.matches("[a-z0-9]+(?:[-_][a-z0-9]+)*")) return Optional.empty();
        Metadata metadata = MODULES.get(browserId);
        String stem = metadata == null ? browserId.replace('-', '_') : metadata.sourceId().toLowerCase(Locale.ROOT);
        if (!ICON_STEMS.contains(stem)) return Optional.empty();
        int size = view == View.COMPACT ? 20 : 52;
        int actualSize = stem.equals("hypixel_mod") && size == 52 ? 50 : size;
        return Optional.of(new Icon("icons/features/" + stem + "-" + size + "x" + size + ".png",
                actualSize, actualSize));
    }

    /** Preserve supplied metadata for ids whose source declaration is not established here. */
    public static Set<Category> categories(String browserId, Set<Category> fallback) {
        Metadata metadata = MODULES.get(browserId);
        return metadata == null ? Set.copyOf(fallback) : metadata.categories();
    }

    public static Mod apply(Mod mod) {
        Set<Category> categories = categories(mod.id(), mod.categories());
        return categories.equals(mod.categories()) ? mod
                : new Mod(mod.id(), mod.name(), categories, mod.keywords(), mod.enabled());
    }

    private static Map<String, Metadata> declarations() {
        Map<String, Metadata> result = new HashMap<>();
        declare(result, Set.of(Category.HUD), "armorstatus", "audio-subtitles", "bossbar", "clock", "combo",
                "coordinates", "cps", "day-counter", "fps", "item-tracker", "keystrokes", "memory",
                "pack-display", "ping", "potion-effects", "scoreboard", "server-address", "stopwatch",
                "tab", "titles", "toggle-sneak", "waila");
        // Local port spelling differs from the exact ARMORSTATUS source id.
        result.put("armor-status", result.get("armorstatus"));
        declare(result, Set.of(Category.NEW, Category.HUD), "direction-hud", "f3-display", "item-counter",
                "minimap", "momentum", "playtime", "radio", "rewind", "saturation", "tier-tagger");
        declare(result, Set.of(Category.HUD, Category.SERVER), "cooldowns");
        declare(result, Set.of(Category.HUD), "chat", "nametag", "shulker-preview");
        declare(result, Set.of(Category.MECHANIC), "2d-items", "auto-text-actions", "auto-text-hotkey",
                "chunk-borders", "freelook", "mumble-link", "replaymod", "screenshot", "scrollable-tooltips",
                "shiny-pots", "snaplook");
        declare(result, Set.of(Category.NEW, Category.MECHANIC), "sound-changer");
        declare(result, Set.of(Category.SERVER), "hypixel-bedwars", "hypixel-mod", "team-view", "worldedit-cui");
        declare(result, Set.of(Category.NEW), "damage-tint", "fog", "hit-color", "horse-stats", "hurt-cam",
                "item-customizer", "lighting", "one-seven-visuals", "overlay-mod", "particle-changer",
                "shields", "skyblock", "time-changer", "totem-counter");
        declare(result, Set.of(), "3d-skins", "block-outline", "color-saturation", "crosshair", "fov",
                "glint-colorizer", "hitbox", "inventory-mod", "item-physics", "kill-sounds", "markers",
                "menu-blur", "mob-size", "motion-blur", "nick-hider", "pack-organizer", "pvp-info",
                "quickplay", "reach-display", "tnt-countdown", "waypoints", "weather-changer", "zoom");
        // REACH_DISPLAY owns its HUD component in the constructor (not an explicit category).
        result.put("reach-display", new Metadata("REACH_DISPLAY", Set.of(Category.HUD)));
        return Map.copyOf(result);
    }

    private static void declare(Map<String, Metadata> result, Set<Category> categories, String... ids) {
        for (String id : ids) {
            if (result.put(id, new Metadata(id.replace('-', '_').toUpperCase(Locale.ROOT), categories)) != null)
                throw new IllegalStateException("Duplicate native browser metadata: " + id);
        }
    }
}
