package dev.renderhud.deobfuscated.settings;

import com.google.gson.JsonElement;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import dev.renderhud.menu.NativeModuleSettings;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Comparator;
import java.util.function.Function;

/**
 * Native UI metadata transcribed from modules-deobf/modules/<id>/{reference,evidence}.
 * Ranges are C_02697 constructor arguments, not bounds inferred from saved values.
 * C_02697.m_12509 rounds integral owners; m_09785 rounds floating owners by the
 * reciprocal of roundTo. A zero step deliberately denotes a continuous slider.
 */
public final class RecoveredSettingsSchema {
    private RecoveredSettingsSchema() { }

    public record Range(double defaults, double min, double max, double step, boolean integral) {
        public String normalize(String encoded) {
            double number = new BigDecimal(encoded).doubleValue();
            if (!Double.isFinite(number)) throw new IllegalArgumentException("Enter a finite number");
            // The source converts to the owner's number type before applying its bounds.
            if (integral) number = Math.round(number);
            number = Math.max(min, Math.min(max, number));
            if (!integral && step > 0) {
                // Keep decimal source steps exact at the text/codec boundary.
                BigDecimal rounded = BigDecimal.valueOf(step).multiply(BigDecimal.valueOf(Math.round(number / step)));
                return rounded.max(BigDecimal.valueOf(min)).min(BigDecimal.valueOf(max)).stripTrailingZeros().toPlainString();
            }
            return integral ? Long.toString((long) number) : BigDecimal.valueOf(number).stripTrailingZeros().toPlainString();
        }
    }

    private static final Map<String, Map<String, Range>> RANGES = new LinkedHashMap<>();
    private static final Map<String, Map<String, List<String>>> CATEGORIES = new LinkedHashMap<>();

    static {
        // Fov.<init> and m_14855; all four modifier/min/max families use roundTo=2.
        ints("fov", 70, 30, 110, "defaultFov flyingFov slownessFOV speedFOV speedTwoFOV sprintingFOV");
        for (String family : List.of("aiming", "movement", "sprint", "flying")) {
            floats("fov", 1, 0, 5, .5, family + "Modifier");
            floats("fov", -10, -200, 200, .5, family + "Min");
            floats("fov", 10, -200, 200, .5, family + "Max");
        }
        floats("fog", 1, 0, 1.8, 0, "waterFogDensity");
        floats("fog", 1, 0, 1.95, 0, "renderDistanceFogDensity atmosphericFogDensity dimensionFogDensity");
        floats("weather-changer", 1, 0, 1, 0, "rainStrength");
        floats("weather-changer", 1, 1, 20, 0, "lightningFreq");
        floats("weather-changer", 128, 8, 512, 0, "lightningRadiusXZ");
        floats("weather-changer", 0, -64, 64, 0, "lightningOffsetY");
        floats("item-physics", .5, .1, 4, 0, "rotationSpeed");
        floats("3d-skins", 1.15, 1.001, 1.4, 0, "baseVoxelSize");
        floats("3d-skins", 1.05, 1.001, 1.4, 0, "bodyVoxelWidthSize");
        floats("3d-skins", 1.18, 1.001, 1.25, 0, "headVoxelSize");
        floats("3d-skins", 1.1, 1.001, 1.3, 0, "firstPersonVoxelSize");
        floats("3d-skins", 1.1, 1.001, 1.2, 0, "skullVoxelSize");
        ints("3d-skins", 14, 5, 40, "renderDistanceLod");
        floats("one-seven-visuals", 1, 0, 2, 0, "sneakSpeed");
        floats("overlay-mod", 0, 0, 1, 0, "clearGlassTransparency");
        floats("overlay-mod", 1, 0, 1, 0, "clearGlassOutlineTransparency pumpkinOverlay spyglassOverlay frostOverlay");
        floats("overlay-mod", 1, 0, 2, 0, "fireHeight shieldHeight");
        floats("overlay-mod", 1, .5, 3, 0, "fishingLineThickness");
        ints("overlay-mod", 1, 1, 3, "clearGlassOutlineThickness oreOutlineThickness barrierOutlineThickness");
        floats("block-outline", 2, 1, 10, 0, "blockOutlineWidth");
        floats("block-outline", 1, .15, 5, 0, "blockOutlineTraversalSpeed blockOverlayTraversalSpeed");
        floats("particle-changer", 1, .25, 2, 0, "scale");
        floats("particle-changer", 1, .25, 10, 0, "particleMultiplier");
        floats("item-customizer", .5, 0, 2, 0, "heldItemSwingSpeed");
        floats("item-customizer", 1, 0, 2, 0, "scale");
        floats("item-customizer", 0, -1, 1, 0, "x y z");
        floats("item-customizer", 0, -180, 180, 0, "xRotation yRotation zRotation");
        floats("hurt-cam", 1, 0, 2, 0, "hurtShakingIntensity");
        floats("damage-tint", 1, 0, 1, 0, "vignetteIntensity heartbeatAudioVolume");
        ints("damage-tint", 100, 0, 100, "showVignetteBelow");
        floats("chunk-borders", 1, 1, 5, 1, "gridSize gridLineThickness innerCornerThickness outerCornerThickness");
        ints("hitbox", 64, 1, 128, "maxDistance");
        floats("color-saturation", 5, 0, 10, 0, "colorSaturationSaturation colorSaturationContrast colorSaturationBrightness");
        floats("color-saturation", 0, 0, 10, 0, "colorSaturationHue");
        ints("menu-blur", 4, 0, 20, "blurStrength");
        ints("motion-blur", 5, 1, 10, "value");
        floats("nametag", 1, 0, 1, 0, "nametagBackgroundOpacity");
        ints("chat", 10, 1, 60, "timeBasedStackMessagesTimeframe");
        ints("chat", 3, 1, 10, "smoothChatSpeed");
        floats("chat", 1, 0, 1, 0, "chatBackgroundOpacity");
        floats("chat", 5, 0, 10, 0, "inputFieldOpacity");
        floats("chat", 0, 0, 100, 1, "minImageSize");
        floats("chat", 30, 0, 100, 1, "maxImageSize");
        floats("scrollable-tooltips", 1, .25, 2.5, 0, "tooltipScale");
        ints("time-changer", 63, 0, 63, "horizonYLevel");
        ints("time-changer", 1, 0, 20, "speed");
        floats("zoom", 1, .25, 5, 0, "zoomScrollSpeed");
        floats("zoom", 1, .1, 2, 0, "cameraSensitivity");
        ints("zoom", 4, 2, 10, "zoomDivisor");
        floats("lighting", 1, 1, 10, 0, "brightnessBoost");
        ints("momentum", 8, 1, 50, "averagingPeriod");
        ints("hypixel-tps", 10, 1, 30, "window rollingAverageWindow");
        ints("toggle-sneak", 4, 2, 8, "flyBoostAmount");
        ints("ping", 20, 1, 120, "updateIntervalSec");
        ints("ping", 3, 2, 20, "averageSamples");
        ints("ping", 20, 1, 200, "mediumSpikeThreshold");
        ints("ping", 50, 1, 200, "largeSpikeThreshold");
        ints("potion-effects", 10, 2, 20, "blinkDuration");
        ints("kill-sounds", 100, 0, 100, "volume");
        ints("radio", 50, 0, 100, "volume");
        ints("minimap", 8, 1, 16, "mapWidth mapHeight");
        floats("minimap", 1, 1, 2, 0, "mapZoom");
        floats("minimap", 1, 1, 5, 0, "borderThickness");
        floats("minimap", 5, 1, 10, 0, "playerMarkerSize");
        floats("minimap", 1, 1, 10, 0, "entityMarkerSize");
        floats("minimap", 1, 0, 1, 0, "entityMarkerOpacity");
        floats("markers", .5, 0, 1, 0, "dingVolumeSelf dingVolumeOthers");
        floats("markers", 1, .5, 2, 0, "scale");
        ints("markers", 20, 5, 120, "visibleDuration");
        ints("waila", 3, 1, 10, "verticalSpacing horizontalSpacing");
        ints("tnt-countdown", 0, -80, 80, "adjustFuseTime");
        floats("item-tracker", 5, .1, 30, 0, "popupDurationSec");
        floats("keystrokes", 18, 10, 32, 0, "boxSize");
        floats("keystrokes", 1, .5, 3, 0, "borderThickness");
        ints("keystrokes", 75, 0, 500, "keyFadeDelay");
        floats("keystrokes", .5, .1, 1, 0, "duration");
        floats("keystrokes", 1, 1, 4.25, 0, "spacebarThickness");
        floats("item-counter", 1, .5, 1.5, 0, "childScale");

        category("fov", "GENERAL", "enabled staticFOV defaultFov smoothFov");
        category("fov", "dynamicBow", "dynamicBow aimingModifier aimingMin aimingMax");
        category("fov", "dynamicEffects", "dynamicEffects speedFOV speedTwoFOV slownessFOV movementModifier movementMin movementMax");
        category("fov", "dynamicSprint", "dynamicSprint sprintingFOV sprintModifier sprintMin sprintMax");
        category("fov", "dynamicFlying", "dynamicFlying flyingFov flyingModifier flyingMin flyingMax");
        category("fog", "fogDensity", "waterFogDensity renderDistanceFogDensity atmosphericFogDensity dimensionFogDensity");
        category("fog", "fogColor", "renderDistanceFogColorToggle renderDistanceFogColor atmosphericFogColorToggle atmosphericFogColor dimensionFogColorToggle dimensionFogColor");
        category("3d-skins", "performanceOptions", "renderDistanceLod showOthers");
        category("3d-skins", "playerModelOptions", "enableHat enableJacket enableLeftSleeve enableRightSleeve enableLeftPants enableRightPants baseVoxelSize bodyVoxelWidthSize headVoxelSize firstPersonVoxelSize");
        category("3d-skins", "skullModelOptions", "enableSkulls enableSkullsItems skullVoxelSize");
        category("overlay-mod", "firstPersonOptions", "glint minimalViewBobbing fireHeight shieldHeight pumpkinOverlay spyglassOverlay frostOverlay");
        category("overlay-mod", "worldOptions", "hideFoliage entityShadow groundArrows stuckArrows hideSkulls hideEndportals");
        category("overlay-mod", "textureOptions", "clearGlass clearColoredGlass clearGlassTransparency clearGlassOutline clearGlassOutlineThickness clearGlassOutlineTransparency oreOutlines smartOutlineColors shinyOreOutlines oreOutlineThickness oreColors textures barrierOutlineThickness barrierColor boldString stringColor overrideXpOrbColor xpOrbColor customFishingLine fishingLineThickness fishingLineColor");
        category("overlay-mod", "entityOptions", "headlessHorses disableDeathAnimation disableDamageOverlay disableFireOverlay");
        category("overlay-mod", "armorOptions", "hideHelmet hideChest hideLeggings hideBoots selfOnly");
        category("block-outline", "blockOutline", "blockOutline blockOutlineWidth blockOutlineMode blockOutlineColor blockOutlineColorEnd blockOutlineInterpolateAlpha blockOutlineAccurate blockOutlineTraversal blockOutlineTraversalSpeed");
        category("block-outline", "blockOverlay", "blockOverlay blockOverlayMode blockOverlayColor blockOverlayColorEnd blockOverlayInterpolateAlpha blockOverlayAccurate blockOverlayTraversal blockOverlayTraversalSpeed");
        category("block-outline", "extraRenderOptions", "blockOutlineSide blockOutlineShowHiddenFoliage blockOutlineMultiBlock showInSpectator");
        category("mob-size", "playerOptions", "playerSize otherPlayerSize changeNpcSize");
        category("chat", "nameOptions", "chatNameColor chatNameBold chatNameItalic chatNameUnderline chatNameStrikethrough chatNameObfuscated");
        category("chat", "opacityOptions", "chatBackgroundOpacity inputFieldOpacity");
        category("chat", "filterOptions", "profanity stopProfaneMessages");
        category("chat", "timestampOptions", "chatTimestamps timestampColor timestampItalics timestampBold twelveHourClock showAmPm showSeconds showBrackets bracketsColor");
        category("nick-hider", "nameOptions", "hideName ownName hideRealName hideOthersNames hiddenPrefix customSuffix hiddenSuffix hideLobbyID");
        category("nick-hider", "skinOptions", "hideOwnSkin useRealSkin hideOthersSkin");
        category("minimap", "sizeAndShape", "mapWidth mapHeight mapZoom mapShape rotateWithPlayer fitTextToWidth");
        category("minimap", "borderOptions", "border borderColor borderThickness");
        category("minimap", "compassOptions", "compass compassColor compassShadow");
        category("minimap", "playerMarkerOptions", "playerMarkerType playerMarkerColor playerMarkerSize");
        category("minimap", "entityMarkerOptions", "entityMarkerType entityMarkerOpacity entityMarkerSize entityMarkerShadow");
        category("minimap", "coordinatesOptions", "showCoordinates showBiome presetBiomeColor");
        category("minimap", "clockOptions", "showClock showAmPm militaryTime");
        category("minimap", "fullViewOptions", "fullView");
        category("minimap", "waypointsOptions", "showDistantWaypoints");
        category("markers", "markerSharingOptions", "teamMembers");
        category("waila", "extraOptions", "showBlockCoords blockCoordsColor showCorrectTool correctToolColor showBreakTime breakTimeColor showLightLevel lightLevelColor");
        category("waila", "sizeOptions", "verticalSpacing horizontalSpacing");
        category("potion-effects", "blinkOptions", "potionBlink blinkDuration");
        category("potion-effects", "excludePotionEffects", "excludePerm");
        category("horse-stats", "barsColor", "speedColor jumpColor healthColor");
        category("lighting", "performanceOptions", "fullBright fullBrightToggle");
        category("lighting", "brightnessOptions", "brightnessBoost");
        category("saturation", "appleSkinOptions", "showSaturationOverlay showAppleskinTooltip showHeldItemHunger showHeldItemSaturation");
        category("screenshot", "screenshotOptions", "copyAutomatically");
        category("screenshot", "screenshotChatOptions", "uploadOption tweetOption copyOption");
        category("screenshot", "screenshotUploadOptions", "screenshotPrivacy worldDetails");
        category("hypixel-mod", "levelHeadOptions", "levelHeadSource levelColor levelHeadNumberColor");
        category("hypixel-mod", "chatOptions", "hidePrivateMessages hideTeamChat hidePartyChat hideGuildChat hideShout hideSpectatorChat removeLobbyStatuses hideJoinMessages hideLeaveMessages hideSoulWellAnnouncements hideMysteryBoxAnnouncements");
        category("auto-text-actions", "triggerSetup", "triggerKey regex contains caseSensitive");
        category("auto-text-actions", "actionSetup", "hideMessage showTitleAction titleText desktopNotification ingameNotification playSound");
    }

    private static void floats(String module, double def, double min, double max, double step, String keys) {
        add(module, new Range(def, min, max, step, false), keys);
    }
    private static void ints(String module, double def, double min, double max, String keys) {
        add(module, new Range(def, min, max, 1, true), keys);
    }
    private static void add(String module, Range range, String keys) {
        for (String key : keys.split(" ")) RANGES.computeIfAbsent(module, ignored -> new LinkedHashMap<>()).put(key, range);
    }
    private static void category(String module, String category, String keys) {
        CATEGORIES.computeIfAbsent(module, ignored -> new LinkedHashMap<>()).put(category, List.of(keys.split(" ")));
    }

    public static String decoded(String path) { return path.replace("%2E", ".").replace("%25", "%"); }
    public static String leaf(String path) {
        path = decoded(path);
        return path.substring(path.lastIndexOf('.') + 1);
    }
    public static Range range(String module, String path) {
        String key = leaf(path), full = decoded(path);
        // C_02748 owns the same speed option in every recovered color family.
        if (key.equals("chromaSpeed")) return new Range(40, 1, 100, 1, true);
        if (module.equals("mob-size") && (key.equals("playerSize") || key.equals("otherPlayerSize") || key.endsWith(" Size")))
            return new Range(1, .5, 1, 0, false);
        if (module.equals("hitbox") && key.startsWith("hitbox") && key.endsWith("LineWidth"))
            return new Range(1, 1, 5, 0, false);
        if (module.equals("item-customizer") && full.startsWith("CUSTOM_DROPPED_ITEMS.options.") && key.endsWith("Scale"))
            return new Range(2, 1, 5, .5, false);
        Range explicit = RANGES.getOrDefault(module, Map.of()).get(key);
        if (explicit != null) return explicit;
        // Every remaining borderThickness owner uses C_04338's continuous .5..3 range.
        // Keep this independent of module registration: Coordinates and Direction HUD
        // have specialized settings classes but enforce the same bounds while painting.
        if (key.equals("borderThickness")) return new Range(.5, .5, 3, 0, false);
        if (key.equals("scale") && List.of("minimap", "item-tracker").contains(module))
            return new Range(1, .25, 4, 0, false);
        // C_04305 HUD scale, inherited by these owners.
        if (HUD_OWNERS.contains(module) || module.startsWith("pvp-info-") || module.startsWith("hypixel-bedwars-")) {
            if (key.equals("scale")) return new Range(1, .25, 5, 0, false);
        }
        return null;
    }

    /** Merge sparse owner serialization with captured defaults before constructing controls. */
    public static JsonObject materialize(String module, JsonObject capturedDefaults, JsonObject current) {
        JsonObject values = merge(capturedDefaults, current);
        switch (module) {
            case "fov" -> {
                putMissing(values, "staticFOV", false);
                putMissing(values, "smoothFov", true);
                putMissing(values, "dynamicFlying", true);
                putMissing(values, "dynamicEffects", true);
                putMissing(values, "dynamicSprint", true);
                putMissing(values, "dynamicBow", true);
                materializeRootRanges(module, values);
            }
            case "fog" -> {
                materializeRootRanges(module, values);
                colorDefaults(values, "renderDistanceFogColor", 12_638_463);
                colorDefaults(values, "atmosphericFogColor", 12_636_415);
                colorDefaults(values, "dimensionFogColor", 12_636_415);
                putMissing(values, "renderDistanceFogColorToggle", false);
                putMissing(values, "atmosphericFogColorToggle", false);
                putMissing(values, "dimensionFogColorToggle", false);
            }
            case "weather-changer" -> {
                putMissing(values, "weatherMode", "clear");
                putMissing(values, "rainStrength", 1);
                putMissing(values, "thunderStorm", false);
                putMissing(values, "playThunderSound", true);
                putMissing(values, "lightningFreq", 1);
                putMissing(values, "lightningRadiusXZ", 128);
                putMissing(values, "lightningOffsetY", 0);
                putMissing(values, "rainColor", new JsonObject());
                colorDefaults(values, "rainColor", -1);
            }
            case "zoom" -> materializeRootRanges(module, values);
            case "auto-text-actions" -> materializeTextActions(values);
            case "auto-text-hotkey" -> materializeTextHotkeys(values);
            default -> { }
        }
        return values;
    }

    private static void materializeTextActions(JsonObject values) {
        putMissing(values, "enabled", false);
        JsonElement rows = values.get("actions");
        if (rows == null || !rows.isJsonArray()) {
            values.add("actions", new JsonArray());
            return;
        }
        JsonArray materialized = new JsonArray();
        for (JsonElement row : rows.getAsJsonArray()) {
            materialized.add(row != null && row.isJsonObject()
                    ? merge(textActionDefaults(), row.getAsJsonObject()) : row.deepCopy());
        }
        values.add("actions", materialized);
    }

    private static void materializeTextHotkeys(JsonObject values) {
        putMissing(values, "enabled", false);
        JsonElement existing = values.get("options");
        JsonObject options = existing != null && existing.isJsonObject() ? existing.getAsJsonObject() : new JsonObject();
        putMissing(options, "notifyOnBlockedInput", true);
        for (int index = 1; index <= 3; index++) {
            String id = index + "hotkey";
            if (!options.has(id)) options.add(id, textHotkeyDefaults(id));
        }
        for (String id : List.copyOf(options.keySet())) {
            if (hotkeyId(id) && options.get(id).isJsonObject())
                options.add(id, merge(textHotkeyDefaults(id), options.getAsJsonObject(id)));
        }
        values.add("options", options);
    }

    /** Complete source defaults for sparse collection members and their nested binding codecs. */
    public static JsonElement sourceDefault(String module, String encodedPath) {
        if (module.equals("item-customizer") && encodedPath.startsWith("CUSTOM_DROPPED_ITEMS.options.")
                && leaf(encodedPath).endsWith("Scale")) return new JsonPrimitive(2);
        String path = RecoveredSettingsCodec.unescape(encodedPath);
        if (module.equals("auto-text-actions")) {
            if (path.equals("enabled")) return new JsonPrimitive(false);
            String[] parts = path.split("\\.");
            if (parts.length >= 2 && parts[0].equals("actions") && integer(parts[1])) {
                JsonObject row = textActionDefaults();
                if (parts.length == 2) return row;
                return parts.length == 3 ? row.get(parts[2]) : null;
            }
        }
        if (module.equals("auto-text-hotkey")) {
            if (path.equals("enabled")) return new JsonPrimitive(false);
            if (path.equals("options.notifyOnBlockedInput")) return new JsonPrimitive(true);
            String[] parts = path.split("\\.");
            if (parts.length >= 2 && parts[0].equals("options") && hotkeyId(parts[1])) {
                JsonObject row = textHotkeyDefaults(parts[1]);
                if (parts.length == 2) return row;
                if (parts.length == 3) return row.get(parts[2]);
                if (parts.length == 4 && parts[2].equals(parts[1]))
                    return row.getAsJsonObject(parts[1]).get(parts[3]);
            }
        }
        return null;
    }

    private static JsonObject textActionDefaults() {
        JsonObject row = new JsonObject();
        row.addProperty("active", true);
        row.addProperty("triggerKey", "");
        row.addProperty("regex", false);
        row.addProperty("contains", false);
        row.addProperty("caseSensitive", false);
        row.addProperty("hideMessage", false);
        row.addProperty("showTitleAction", false);
        row.addProperty("titleText", "");
        row.addProperty("desktopNotification", false);
        row.addProperty("ingameNotification", false);
        row.addProperty("playSound", false);
        return row;
    }

    private static JsonObject textHotkeyDefaults(String id) {
        JsonObject row = new JsonObject();
        row.addProperty("value", "/Command");
        JsonObject binding = new JsonObject();
        binding.addProperty("value", "KEY_NONE");
        binding.addProperty("alt", false);
        binding.addProperty("shift", false);
        binding.addProperty("control", false);
        row.add(id, binding);
        return row;
    }

    private static boolean hotkeyId(String value) {
        return value.endsWith("hotkey") && integer(value.substring(0, value.length() - "hotkey".length()));
    }
    private static boolean integer(String value) {
        try { return Integer.parseInt(value) >= 0; }
        catch (NumberFormatException ignored) { return false; }
    }

    private static void materializeRootRanges(String module, JsonObject values) {
        RANGES.getOrDefault(module, Map.of()).forEach((key, range) -> {
            if (range.integral()) putMissing(values, key, Long.valueOf((long) range.defaults()));
            else putMissing(values, key, Double.valueOf(range.defaults()));
        });
    }

    private static void colorDefaults(JsonObject values, String key, int argb) {
        JsonElement existing = values.get(key);
        JsonObject color = existing != null && existing.isJsonObject() ? existing.getAsJsonObject() : new JsonObject();
        if (existing != null && existing.isJsonPrimitive() && existing.getAsJsonPrimitive().isNumber())
            color.add("value", existing.deepCopy());
        putMissing(color, "value", argb);
        putMissing(color, "chroma", false);
        putMissing(color, "chromaSpeed", 40);
        putMissing(color, "chromaType", "wave");
        values.add(key, color);
    }

    private static void putMissing(JsonObject object, String key, boolean value) {
        if (!object.has(key)) object.addProperty(key, value);
    }
    private static void putMissing(JsonObject object, String key, String value) {
        if (!object.has(key)) object.addProperty(key, value);
    }
    private static void putMissing(JsonObject object, String key, Number value) {
        if (!object.has(key)) object.addProperty(key, value);
    }
    private static void putMissing(JsonObject object, String key, JsonObject value) {
        if (!object.has(key)) object.add(key, value);
    }

    public static JsonObject merge(JsonObject defaults, JsonObject current) {
        JsonObject result = defaults == null ? new JsonObject() : defaults.deepCopy();
        if (current == null) return result;
        for (var entry : current.entrySet()) {
            JsonElement previous = result.get(entry.getKey()), supplied = entry.getValue();
            if (previous != null && previous.isJsonObject() && supplied.isJsonObject())
                result.add(entry.getKey(), merge(previous.getAsJsonObject(), supplied.getAsJsonObject()));
            else result.add(entry.getKey(), supplied.deepCopy());
        }
        return result;
    }

    private static final List<String> HUD_OWNERS = List.of("coordinates", "direction-hud", "fps", "memory", "day-counter",
            "playtime", "combo", "reach-display", "scoreboard", "armor-status", "audio-subtitles", "clock", "cps", "momentum",
            "ping", "server-address", "potion-effects", "saturation", "totem-counter", "horse-stats", "stopwatch",
            "item-counter", "pack-display", "minimap", "waila", "item-tracker", "toggle-sneak", "pvp-info", "hypixel-tps",
            "radio", "quickplay", "hypixel-bedwars");

    public static boolean symbolicKey(Class<?> type, Object value, List<String> choices) {
        return !choices.isEmpty() && choices.contains("KEY_NONE")
                || type == String.class && value instanceof String key && (key.startsWith("KEY_") || key.startsWith("key."));
    }

    /** These nullable HUD policy overrides are runtime inputs, not user preferences. */
    public static boolean userOption(String path) {
        String key = leaf(path);
        if (key.equals("version") || key.equals("schemaVersion")) return false;
        if (List.of("backgroundOverride", "bracketsOverride", "staticBackgroundHeightOverride", "positionGridFactor").contains(key))
            return false;
        return !(path.startsWith("placement.") || path.contains(".placement.")) || !List.of("width", "height").contains(key);
    }

    /** Composite painters own their style separately from the generic mover's transport fields. */
    public static boolean userOption(String module, String path) {
        if (!userOption(path)) return false;
        path = decoded(path);
        String key = leaf(path);
        if (List.of("waila", "minimap", "item-tracker").contains(module) && path.startsWith("hud."))
            return List.of("x", "y", "anchor", "scale").contains(key)
                    || module.equals("waila") && key.equals("enabled");
        if (module.startsWith("pvp-info-")) {
            if (path.startsWith("position.")) return List.of("enabled", "x", "y", "anchor", "scale").contains(key);
            if (path.startsWith("display.")) {
                if (List.of("hitAccuracy", "hitsTaken", "longestCombo", "wTapAccuracy").contains(key))
                    return module.equals("pvp-info-melee");
                if (List.of("lostHealth", "recoveredHealth", "gapplesUsed", "potionsUsed").contains(key))
                    return module.equals("pvp-info-health");
                if (List.of("bowAccuracy", "eggsAndSnowballsUsed", "pearlsUsed", "dividerColor").contains(key))
                    return module.equals("pvp-info-projectile");
                if (key.equals("rodAccuracy")) return false; // Installed version's source rod predicate is false.
            }
        }
        if (module.startsWith("hypixel-bedwars-") && path.startsWith("position."))
            return List.of("x", "y", "anchor", "scale").contains(key);
        if (module.equals("pack-display") && path.startsWith("hud."))
            return !List.of("textColor", "textAlignment", "staticBackgroundWidth", "staticBackgroundHeight", "backgroundWidth").contains(key);
        if (module.equals("radio") && path.startsWith("hud."))
            return List.of("enabled", "x", "y", "anchor", "scale", "background", "backgroundHeight",
                    "backgroundColor", "border", "borderColor", "borderThickness").contains(key);
        if (List.of("day-counter", "playtime", "memory", "server-address").contains(module) && path.startsWith("hud.")
                && List.of("staticBackgroundWidth", "backgroundWidth").contains(key)) return false;
        if (module.equals("saturation") && path.startsWith("numberHud.")
                && List.of("brackets", "bracketColor").contains(key)) return false;
        if (module.equals("coordinates") && path.startsWith("children.")
                && List.of("staticBackgroundWidth", "staticBackgroundHeight", "backgroundWidth", "backgroundHeight").contains(key))
            return false;
        if (module.equals("hitbox") && (key.startsWith("hitboxMob") || key.equals("hitboxLinePattern")))
            return false; // Legacy config/pattern have no installed-version renderer or source UI.
        if (module.equals("keystrokes")) {
            if (path.equals("owner.showCps")) return false;
            // Built-in labels/bindings come from Minecraft; only custom children read these fields.
            if (path.startsWith("children.") && !path.startsWith("children.CUSTOM_")
                    && List.of("customKey", "customText").contains(key)) return false;
        }
        return true;
    }

    public static List<NativeModuleSettings.Node> nodes(String module, List<NativeModuleSettings.Option> options,
                                                        Function<String, String> label) {
        if (module.equals("item-customizer") && options.stream().anyMatch(option ->
                option.id().startsWith("CUSTOM_HELD_ITEMS.individualConfigs.") && option.id().contains(".rightHand.")))
            return heldConfigNodes(options, label);
        Map<String, List<NativeModuleSettings.Node>> groups = new LinkedHashMap<>();
        // Linked maps preserve both native category order and owner order within categories.
        groups.put("GENERAL", new ArrayList<>());
        var categories = CATEGORIES.getOrDefault(module, Map.of());
        categories.keySet().forEach(key -> groups.put(key, new ArrayList<>()));
        for (var option : options) {
            String path = decoded(option.id());
            String category = "GENERAL";
            for (var entry : categories.entrySet()) {
                if (entry.getValue().stream().anyMatch(key -> matches(path, key))) { category = entry.getKey(); break; }
            }
            if (module.equals("mob-size") && leaf(path).endsWith(" Size")) category = "mobOptions";
            groups.computeIfAbsent(category, ignored -> new ArrayList<>()).add(new NativeModuleSettings.Item(option,
                    page -> visible(module, option.id(), page)));
        }
        List<NativeModuleSettings.Node> nodes = new ArrayList<>();
        groups.forEach((key, children) -> {
            List<String> order = categories.getOrDefault(key, List.of());
            if (!order.isEmpty()) children.sort(Comparator.comparingInt(node -> {
                String path = decoded(node.id());
                for (int index = 0; index < order.size(); index++) if (matches(path, order.get(index))) return index;
                return order.size();
            }));
            if (!children.isEmpty()) nodes.add(new NativeModuleSettings.Group("section:" + key, label.apply(key), children, true));
        });
        return List.copyOf(nodes);
    }

    private static List<NativeModuleSettings.Node> heldConfigNodes(List<NativeModuleSettings.Option> options,
                                                                  Function<String, String> label) {
        List<NativeModuleSettings.Node> nodes = new ArrayList<>();
        for (var option : options) {
            String path = option.id();
            if (!path.contains(".rightHand.") && !path.contains(".leftHand.") && !path.endsWith(".splitHands"))
                nodes.add(new NativeModuleSettings.Item(option, page -> visible("item-customizer", path, page)));
        }
        for (String hand : List.of("rightHand", "leftHand")) {
            List<NativeModuleSettings.Option> controls = options.stream().filter(option -> option.id().contains("." + hand + ".")).toList();
            if (controls.isEmpty()) continue;
            String prefix = controls.getFirst().id().substring(0, controls.getFirst().id().indexOf("." + hand + "."));
            List<NativeModuleSettings.Node> children = new ArrayList<>();
            List<NativeModuleSettings.Node> position = new ArrayList<>(), rotation = new ArrayList<>();
            for (var option : controls) {
                var item = new NativeModuleSettings.Item(option, page -> visible("item-customizer", option.id(), page));
                String key = leaf(option.id());
                if (List.of("x", "y", "z").contains(key)) position.add(item);
                else if (List.of("xRotation", "yRotation", "zRotation").contains(key)) rotation.add(item);
                else children.add(item);
            }
            children.add(new NativeModuleSettings.Group("section:" + prefix + "." + hand + ".position", label.apply("position"), position, true));
            children.add(new NativeModuleSettings.Group("section:" + prefix + "." + hand + ".rotation", label.apply("rotation"), rotation, true));
            children.add(new NativeModuleSettings.Action("native:copyHand:" + prefix + "." + hand,
                    label.apply("copyFromOtherHand"), page -> on(page, prefix + ".splitHands")
                            && on(page, prefix + "." + hand + "." + hand)));
            nodes.add(new NativeModuleSettings.Group("section:" + prefix + "." + hand, label.apply(hand), children, true,
                    page -> on(page, prefix + ".enabled") && (hand.equals("rightHand") || on(page, prefix + ".splitHands"))));
        }
        options.stream().filter(option -> option.id().endsWith(".splitHands")).forEach(option ->
                nodes.add(new NativeModuleSettings.Item(option, page -> visible("item-customizer", option.id(), page))));
        return List.copyOf(nodes);
    }

    private static boolean matches(String path, String key) {
        return path.equals(key) || path.startsWith(key + ".") || path.endsWith("." + key) || path.contains("." + key + ".");
    }
    private static Object value(NativeModuleSettings.Page page, String key) {
        for (var option : page.options()) if (option.id().equals(key)) return page.value(option.id());
        for (var option : page.options()) if (decoded(option.id()).equals(key)) return page.value(option.id());
        for (var option : page.options()) if (decoded(option.id()).endsWith("." + key)) return page.value(option.id());
        return null;
    }
    private static boolean on(NativeModuleSettings.Page page, String key) { return Boolean.TRUE.equals(value(page, key)); }
    private static boolean is(NativeModuleSettings.Page page, String key, String choice) {
        return String.valueOf(value(page, key)).equalsIgnoreCase(choice);
    }

    /** Source m_12681 is a hidden predicate. Version checks here use installed source version 28. */
    public static boolean visible(String module, String path, NativeModuleSettings.Page page) {
        String key = leaf(path);
        // Item registry IDs can contain literal dots; keep their encoded segment intact.
        if (!module.equals("item-customizer")) path = decoded(path);
        if (key.equals("version") || key.equals("schemaVersion")) return false;
        if (!userOption(module, path)) return false;
        if (module.equals("fog")) {
            if (path.startsWith("atmospheric") || path.startsWith("dimension")) return false;
            if (path.startsWith("renderDistanceFogColor.")) return on(page, "renderDistanceFogColorToggle");
        }
        if (module.equals("auto-text-actions") && path.startsWith("actions.")) {
            String row = path.substring(0, path.lastIndexOf('.'));
            if (key.equals("active")) return true;
            if (!on(page, row + ".active")) return false;
            if (key.equals("titleText")) return on(page, row + ".showTitleAction");
            if (key.equals("contains") || key.equals("caseSensitive")) return !on(page, row + ".regex");
        }
        if (module.equals("overlay-mod")) {
            if (key.equals("clearGlassTransparency") || key.equals("clearColoredGlass")) return on(page, "clearGlass");
            if (key.equals("clearGlassOutlineThickness") || key.equals("clearGlassOutlineTransparency"))
                return on(page, "clearGlass") && on(page, "clearGlassOutline");
            if (key.equals("smartOutlineColors") || key.equals("shinyOreOutlines")
                    || key.equals("oreOutlineThickness") || key.endsWith("OreOutline")) return on(page, "oreOutlines");
            if (key.equals("powderedSnowOutline")) return on(page, "oreOutlines");
            if (key.equals("barrierOutlineThickness") || key.equals("barrierOutlineColor")) return on(page, "barrierOutlines");
            if (key.equals("boldString") || key.equals("stringColor")) return on(page, "coloredString");
            if (key.equals("xpOrbColor")) return on(page, "overrideXpOrbColor");
            if (key.equals("fishingLineThickness") || key.equals("fishingLineColor")) return on(page, "customFishingLine");
        }
        if (module.equals("fov") && !List.of("enabled", "staticFOV", "defaultFov").contains(key)) {
            if (on(page, "staticFOV")) return false;
            if (key.startsWith("aiming")) return on(page, "dynamicBow");
            if (key.startsWith("movement") || List.of("speedFOV", "speedTwoFOV", "slownessFOV").contains(key)) return on(page, "dynamicEffects");
            if (key.startsWith("sprint")) return on(page, "dynamicSprint");
            if (key.startsWith("flying")) return on(page, "dynamicFlying");
        }
        if (module.equals("weather-changer")) {
            if ((path.startsWith("rainColor") || key.equals("rainStrength")) && is(page, "weatherMode", "clear")) return false;
            if (key.startsWith("lightning") || key.equals("playThunderSound")) return on(page, "thunderStorm");
        }
        if (module.equals("hurt-cam") && key.equals("hurtShakingIntensity")) return !on(page, "disableHurtCam");
        if (module.equals("clock") && key.equals("showAmPm")) return !on(page, "militaryTime");
        if (module.equals("shulker-preview") && key.equals("previewKey")) return !on(page, "alwaysPreview");
        if (module.equals("hypixel-mod")) {
            if (key.equals("autoGGMessage")) return on(page, "autoGG");
            if (matches(path, "levelHeadSource") || matches(path, "levelColor") || matches(path, "levelHeadNumberColor")) return on(page, "levelHead");
        }
        if (module.equals("one-seven-visuals")) {
            if (path.startsWith("legacyItems") || path.startsWith("legacyAnimations")) return false;
            // Item snapshots also contain a sneakSpeed transport field; it is not an item setting.
            if (path.startsWith("modernItems") && key.equals("sneakSpeed")) return false;
            if (key.equals("sneakSpeed") || key.equals("sneakEyeHeight")) return on(page, "modernAnimations.flags.sneakAnimation");
        }
        if (module.equals("shields") && (path.startsWith("activeColor") || path.startsWith("inactiveColor") || key.equals("animateColorTransition")))
            return on(page, "enableShieldColors");
        if (module.equals("glint-colorizer")) {
            // Version 28 uses the modern glintColor panel, not legacy equation/layer panels.
            if (key.equals("useLunarEquation") || key.startsWith("override") || path.startsWith("itemGlint") || path.startsWith("armorGlint")) return false;
            if (path.startsWith("glintColor")) return on(page, "showGlint");
        }
        if (module.equals("block-outline")) {
            String stem = path.startsWith("blockOverlay") ? "blockOverlay" : "blockOutline";
            if (path.startsWith(stem) && !path.equals(stem) && !List.of("blockOutlineSide", "blockOutlineShowHiddenFoliage", "blockOutlineMultiBlock").contains(key)) {
                if (!on(page, stem)) return false;
                if (path.startsWith(stem + "ColorEnd") || stem.equals("blockOverlay") && key.equals("blockOverlayInterpolateAlpha"))
                    return is(page, stem + "Mode", "BLEND");
                if (path.startsWith("blockOverlayColor") && !path.startsWith("blockOverlayColorEnd")
                        && (is(page, stem + "Mode", "INVERTED") || is(page, stem + "Mode", "DARKEN"))) return false;
                if (path.startsWith(stem + "Traversal")) return (is(page, stem + "Mode", "RAINBOW") || is(page, stem + "Mode", "BLEND"))
                        && (!key.endsWith("Speed") || on(page, stem + "Traversal"));
            }
            if (List.of("blockOutlineSide", "blockOutlineShowHiddenFoliage", "blockOutlineMultiBlock", "showInSpectator").contains(key))
                return on(page, "blockOutline") || on(page, "blockOverlay");
        }
        if (module.equals("chunk-borders")) {
            if (path.startsWith("grid") && !key.equals("grid")) return on(page, "grid");
            if (path.startsWith("inner") && !key.equals("innerCorners")) return on(page, "innerCorners");
            if (path.startsWith("outer") && !key.equals("outerCorners")) return on(page, "outerCorners");
        }
        if (module.equals("hitbox")) {
            if (key.equals("hitboxLinePattern")) return false; // source <=5 gate
            if (key.equals("maxDistance")) return on(page, "maxDistanceToggle");
            String family = key.replaceFirst("(?:LineWidth|LineColor|LookVector)$", "");
            if (!family.equals(key)) return on(page, family + "Show");
            if (path.contains("LineColor.")) {
                family = path.substring(0, path.indexOf("LineColor."));
                return on(page, family + "Show");
            }
        }
        if (module.equals("keystrokes")) {
            boolean grouped = is(page, "owner.keystrokesMode", "GROUPED");
            if (path.startsWith("children."))
                return !grouped || path.matches("children\\.(?:W|A|S|D|SPACE)\\.options\\.showCps");
            if (path.startsWith("owner.") && !List.of("enabled", "keystrokesMode", "useArrows", "spacebarThickness").contains(key) && !grouped)
                return false;
        }
        if (module.equals("particle-changer") && path.contains(".")) {
            String child = path.substring(0, path.indexOf('.'));
            if (key.equals("colorMode") || path.startsWith(child + ".color.")) return on(page, child + ".overlayColor");
        }
        if (module.equals("item-customizer")) {
            if (key.equals("heldItemSwingSpeed")) return on(page, "customHeldItemSwingSpeed");
            String prefix = "CUSTOM_HELD_ITEMS.individualConfigs.";
            if (path.startsWith(prefix)) {
                int separator = path.indexOf('.', prefix.length());
                if (separator > 0) {
                    String config = path.substring(0, separator), relative = path.substring(separator + 1);
                    if (relative.equals("enabled")) return true;
                    if (!on(page, config + ".enabled")) return false;
                    if (relative.equals("splitHands")) return true;
                    boolean split = on(page, config + ".splitHands");
                    if (relative.startsWith("leftHand.") && !split) return false;
                    String hand = relative.startsWith("leftHand.") ? "leftHand" : "rightHand";
                    if (relative.equals(hand + "." + hand)) return split;
                    if (relative.startsWith(hand + ".") && split) return on(page, config + "." + hand + "." + hand);
                }
            }
        }
        if (module.equals("chat")) {
            if (List.of("stackMessagesTimeBased", "timeBasedStackMessagesTimeframe", "chatStackIgnoreBlank", "chatStackIgnoreBreak").contains(key)) return on(page, "stackMessages");
            if (key.equals("chatPingExactMatch")) return on(page, "chatPingSound");
            if (key.equals("copyChatBind") || key.equals("copyChatRightClick")) return on(page, "copyChat");
            if (List.of("customWhitelistedDomains", "minImageSize", "maxImageSize", "fullscreenImage").contains(key))
                return on(page, "hoverImagePreview") && (!key.equals("fullscreenImage") || !is(page, "maxImageSize", "100.0"));
            if (key.equals("smoothChatSpeed")) return on(page, "smoothChat");
            if (List.of("timestampColor", "timestampItalics", "timestampBold", "twelveHourClock", "showAmPm", "showSeconds", "showBrackets", "bracketsColor").contains(key))
                return on(page, "chatTimestamps") && (!key.equals("bracketsColor") || on(page, "showBrackets"));
        }
        if (module.equals("minimap")) {
            if (key.equals("mapHeight")) return !is(page, "mapShape", "CIRCLE");
            if (key.equals("playerMarkerColor") || key.equals("playerMarkerSize")) return !is(page, "playerMarkerType", "NONE") && !is(page, "playerMarkerType", "HEAD");
            if (key.startsWith("entityMarker") && !key.equals("entityMarkerType")) return !is(page, "entityMarkerType", "NONE")
                    && (key.equals("entityMarkerSize") || !is(page, "entityMarkerType", "HEAD"));
            if (key.equals("presetBiomeColor")) return on(page, "showBiome");
            if (key.equals("showAmPm") || key.equals("militaryTime")) return on(page, "showClock");
        }
        if (module.equals("nick-hider")) {
            if (key.equals("ownName")) return on(page, "hideName");
            if (key.equals("hiddenPrefix") || key.equals("customSuffix") || key.equals("hiddenSuffix"))
                return on(page, "hideOthersNames") && (!key.equals("hiddenSuffix") || on(page, "customSuffix"));
        }
        return true;
    }
}
