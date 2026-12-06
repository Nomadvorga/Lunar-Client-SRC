package dev.renderhud.deobfuscated.settings;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

/** Disabled-row fallback from docs/deobfuscated-modules/SOURCE-CATALOG.json, 2026-12-06.
 * This data cannot register a module, toggle or settings route. Live bridges always take precedence. */
final class SourceStatusSnapshot {
    private SourceStatusSnapshot() {}
    static List<DeobfuscatedSettingsCatalog.SourceStatus> entries() {
        Map<String, String> exceptions = Map.of(
                "inventory-mod", "QUALIFIED_CONCRETE_SOURCE_POLICY_ACCEPTED",
                "pack-organizer", "BOUNDED_FIXED_GRAPH_SOURCE_POLICY_ACCEPTED",
                "mumble-link", "SCOPED_READABLE_JAVA_POLICY_JNI_REQUIRED",
                "replaymod", "SCOPED_READABLE_WRAPPER_EXTERNAL_ENGINE_REQUIRED",
                "rewind", "PARTIAL_READABLE_IMPLEMENTATION_LOCAL_WORK_REMAINS",
                "skyblock", "PARTIAL_READABLE_IMPLEMENTATION_LOCAL_WORK_REMAINS",
                "neu", "UNRESOLVED_OWNER_EVIDENCE_ONLY", "sba", "UNRESOLVED_OWNER_EVIDENCE_ONLY",
                "uhc-overlay", "UNRESOLVED_OWNER_EVIDENCE_ONLY");
        return Arrays.stream("""
                2d-items 3d-skins armor-status audio-subtitles auto-text-actions auto-text-hotkey block-outline
                bossbar chat chunk-borders clock color-saturation combo cooldowns coordinates cps crosshair
                damage-tint day-counter direction-hud f3-display fog fov fps freelook glint-colorizer hit-color
                hitbox horse-stats hurt-cam hypixel-bedwars hypixel-mod inventory-mod item-counter item-customizer
                item-physics item-tracker keystrokes kill-sounds lighting markers memory menu-blur minimap mob-size
                momentum motion-blur mumble-link nametag neu nick-hider one-seven-visuals overlay-mod pack-display
                pack-organizer particle-changer ping playtime potion-effects pvp-info quickplay radio reach-display
                replaymod rewind saturation sba scoreboard screenshot scrollable-tooltips server-address shields
                shiny-pots shulker-preview skyblock snaplook sound-changer stopwatch tab team-view tier-tagger
                time-changer titles tnt-countdown toggle-sneak totem-counter uhc-overlay waila waypoints
                weather-changer worldedit-cui zoom
                """.strip().split("\\s+"))
                .map(id -> new DeobfuscatedSettingsCatalog.SourceStatus(id,
                        Arrays.stream(id.split("-")).map(word -> Character.toUpperCase(word.charAt(0)) + word.substring(1))
                                .collect(java.util.stream.Collectors.joining(" ")),
                        exceptions.getOrDefault(id, "READABLE_IMPLEMENTATION_HISTORICALLY_AUDITED"),
                        "No registered Fabric adapter or native settings page. Source status is a 2026-12-06 audit snapshot; runtime and pixel equivalence are unverified."))
                .toList();
    }
}
