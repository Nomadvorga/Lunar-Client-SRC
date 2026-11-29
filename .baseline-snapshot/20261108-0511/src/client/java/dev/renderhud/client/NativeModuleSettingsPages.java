package dev.renderhud.client;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.renderhud.core.ArmorStatusSettings;
import dev.renderhud.core.CoordinatesSettings;
import dev.renderhud.core.DirectionHudSettings;
import dev.renderhud.core.F3DisplaySettings;
import dev.renderhud.core.LocalHudModule;
import dev.renderhud.core.LocalHudSettings;
import dev.renderhud.menu.NativeModuleSettings;
import dev.renderhud.modules.timechanger.TimeChangerSettings;
import dev.renderhud.modules.zoom.ZoomSettings;
import dev.renderhud.modules.crosshair.CrosshairSettings;
import dev.renderhud.modules.chunkborders.ChunkBordersSettings;
import dev.renderhud.modules.cooldown.CooldownSettings;
import dev.renderhud.modules.hitbox.HitboxSettings;
import dev.renderhud.modules.lighting.LightingSettings;

import java.lang.reflect.Field;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

/** Adapters that keep module persistence in the existing RenderHudClient stores. */
final class NativeModuleSettingsPages {
    private NativeModuleSettingsPages() {
    }

    static NativeModuleSettings.Page create(String id, RenderHudClient hud) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(hud, "hud");
        return switch (id) {
            case "coordinates" -> coordinates(hud);
            case "f3-display" -> f3(hud);
            case "direction-hud" -> direction(hud);
            case "armor-status" -> armor(hud);
            case "time-changer" -> timeChanger(hud);
            case "zoom" -> zoom(hud);
            case "lighting" -> lighting(hud);
            case "crosshair" -> crosshair(hud);
            case "chunk-borders" -> chunkBorders(hud);
            case "cooldowns" -> cooldowns(hud);
            case "hitbox" -> hitbox(hud);
            case "clock", "memory", "day-counter", "playtime" -> local(hud, LocalHudModule.fromId(id));
            default -> throw new IllegalArgumentException("Unknown native module page: " + id);
        };
    }

    private static NativeModuleSettings.Page coordinates(RenderHudClient hud) {
        List<NativeModuleSettings.Option> options = List.of(
                        toggle("enabled", "Enabled"), slider("scale", "Scale", .25, 5, .05),
                        toggle("textShadow", "Text Shadow"), toggle("showWhileTyping", "Show While Typing"),
                        toggle("background", "Background"), toggle("border", "Border"),
                        slider("borderThickness", "Border Thickness", .5, 3, .5),
                        toggle("decimalCoordinates", "Decimal Coordinates"),
                        toggle("moveChildrenIndividually", "Move Children Individually"),
                        color("backgroundColor", "Background Color"), color("borderColor", "Border Color"));
        NativeModuleSettings.Group border = new NativeModuleSettings.Group("border", "Border", List.of(
                new NativeModuleSettings.Item(toggle("border", "Border")),
                new NativeModuleSettings.Item(slider("borderThickness", "Border Thickness", .5, 3, .5))), false);
        NativeModuleSettings.Group background = new NativeModuleSettings.Group("background", "Background", List.of(
                new NativeModuleSettings.Item(toggle("background", "Background")), border,
                new NativeModuleSettings.Item(toggle("moveChildrenIndividually", "Move Children Individually")),
                new NativeModuleSettings.Item(toggle("decimalCoordinates", "Decimal Coordinates")),
                new NativeModuleSettings.Action("copyCoords", "Copy Coordinates")), false);
        List<NativeModuleSettings.Node> nodes = List.of(
                new NativeModuleSettings.Group("GENERAL", "GENERAL", List.of(
                        new NativeModuleSettings.Item(toggle("textShadow", "Text Shadow")),
                        new NativeModuleSettings.Item(toggle("showWhileTyping", "Show While Typing")), background), false),
                new NativeModuleSettings.Group("COLORS", "COLORS", List.of(
                        new NativeModuleSettings.Item(color("backgroundColor", "Background Color")),
                        new NativeModuleSettings.Item(color("borderColor", "Border Color"))), false));
        return reflective("coordinates", "Coordinates", "Display coordinates and direction on the HUD.",
                CoordinatesSettings.class, hud::coordinatesSettings, CoordinatesSettings::new,
                value -> ((CoordinatesSettings) value).normalize(), value -> hud.applyCoordinatesAndSave((CoordinatesSettings) value),
                options, nodes, action -> { if (action.equals("copyCoords")) hud.copyCoordinates(); });
    }

    private static NativeModuleSettings.Page f3(RenderHudClient hud) {
        return reflective("f3-display", "F3 Display", "Show selected debug information with the F3 screen.",
                F3DisplaySettings.class, () -> hud.f3State().settings().copy(), F3DisplaySettings::defaults,
                value -> ((F3DisplaySettings) value).normalize(), value -> hud.applyF3AndSave((F3DisplaySettings) value), List.of(
                        toggle("enabled", "Enabled"),
                        slider("enterAnimationDuration", "Enter Animation", 0, 1, .05),
                        slider("exitAnimationDuration", "Exit Animation", 0, 1, .05),
                        toggle("onlyMoversInF3", "Only While F3 Is Visible"), toggle("textShadow", "Text Shadow"),
                        toggle("background", "Background"),
                        color("backgroundColor", "Background Color"), color("labelColor", "Label Color"),
                        color("valueColor", "Value Color")));
    }

    private static NativeModuleSettings.Page direction(RenderHudClient hud) {
        List<NativeModuleSettings.Option> options = List.of(
                toggle("enabled", "Enabled"), slider("scale", "Scale", .25, 5, .25),
                slider("width", "Width", DirectionHudSettings.WIDTH_MIN, DirectionHudSettings.WIDTH_MAX, 20),
                toggle("textShadow", "Text Shadow"), toggle("boldDirections", "Bold Directions"),
                toggle("background", "Background"), toggle("border", "Border"),
                slider("borderThickness", "Border Thickness", .5, 3, .5),
                toggle("showWithTab", "Show With Tab"), toggle("showMarker", "Show Marker"),
                toggle("showMarkerValue", "Show Marker Value"), toggle("showTeammates", "Show Teammates"),
                toggle("showWaypoints", "Show Waypoints"), toggle("showExternalMarkers", "Show External Markers"),
                choice("style", "Style", enumChoices(DirectionHudSettings.class, "style")),
                choice("teammates", "Teammate Side", enumChoices(DirectionHudSettings.class, "teammates")),
                choice("waypoints", "Waypoint Side", enumChoices(DirectionHudSettings.class, "waypoints")),
                choice("externalMarkers", "External Marker Side", enumChoices(DirectionHudSettings.class, "externalMarkers")),
                color("backgroundColor", "Background Color"), color("borderColor", "Border Color"),
                color("directionColor", "Direction Color"), color("markerColor", "Marker Color"));
        Predicate<NativeModuleSettings.Page> notNormal = styleNot("NORMAL");
        Predicate<NativeModuleSettings.Page> legacyOrCompass = page -> styleIs(page, "LEGACY", "COMPASS");
        Predicate<NativeModuleSettings.Page> simpleOrCompass = page -> styleIs(page, "SIMPLE", "COMPASS");
        Predicate<NativeModuleSettings.Page> legacy = styleIs("LEGACY");
        Predicate<NativeModuleSettings.Page> notCompass = styleNot("COMPASS");
        List<NativeModuleSettings.Node> nodes = List.of(
                new NativeModuleSettings.Group("GENERAL", "GENERAL", List.of(
                        new NativeModuleSettings.Item(toggle("enabled", "Enabled")),
                        new NativeModuleSettings.Item(slider("scale", "Scale", .25, 5, .25)),
                        new NativeModuleSettings.Item(slider("width", "Width", DirectionHudSettings.WIDTH_MIN,
                                DirectionHudSettings.WIDTH_MAX, 20), notNormal),
                        new NativeModuleSettings.Item(toggle("textShadow", "Text Shadow"), legacyOrCompass),
                        new NativeModuleSettings.Item(toggle("boldDirections", "Bold Directions"), notNormal),
                        new NativeModuleSettings.Item(toggle("showWithTab", "Show With Tab")),
                        new NativeModuleSettings.Group("background", "BACKGROUND", List.of(
                                new NativeModuleSettings.Item(toggle("background", "Background")),
                                new NativeModuleSettings.Item(toggle("border", "Border")),
                                new NativeModuleSettings.Item(slider("borderThickness", "Border Thickness", .5, 3, .5))), false, legacy)), true),
                new NativeModuleSettings.Group("renderOptions", "RENDER OPTIONS", List.of(
                        new NativeModuleSettings.Item(choice("style", "Style", enumChoices(DirectionHudSettings.class, "style"))),
                        new NativeModuleSettings.Item(toggle("showMarker", "Show Marker"), simpleOrCompass),
                        new NativeModuleSettings.Item(toggle("showMarkerValue", "Show Marker Value"), notNormal),
                        new NativeModuleSettings.Item(choice("teammates", "Teammate Side", enumChoices(DirectionHudSettings.class, "teammates")), notNormal),
                        new NativeModuleSettings.Item(choice("waypoints", "Waypoint Side", enumChoices(DirectionHudSettings.class, "waypoints")), notNormal),
                        new NativeModuleSettings.Item(choice("externalMarkers", "External Marker Side", enumChoices(DirectionHudSettings.class, "externalMarkers")), notNormal),
                        new NativeModuleSettings.Item(toggle("showTeammates", "Show Teammates"), notCompass),
                        new NativeModuleSettings.Item(toggle("showWaypoints", "Show Waypoints"), notCompass),
                        new NativeModuleSettings.Item(toggle("showExternalMarkers", "Show External Markers"), notCompass)), true),
                new NativeModuleSettings.Group("COLOR", "COLOR", List.of(
                        new NativeModuleSettings.Item(color("backgroundColor", "Background Color"), legacy),
                        new NativeModuleSettings.Item(color("borderColor", "Border Color"), legacy),
                        new NativeModuleSettings.Item(color("markerColor", "Marker Color"), styleNot("LEGACY", "NORMAL")),
                        new NativeModuleSettings.Item(color("directionColor", "Direction Color"), styleNot("LEGACY", "SIMPLE"))), false));
        return reflective("direction-hud", "Direction HUD", "Show the current facing direction and local markers.",
                DirectionHudSettings.class, () -> hud.directionState().settings().copy(), DirectionHudSettings::defaults,
                value -> ((DirectionHudSettings) value).normalize(), value -> hud.applyDirectionAndSave((DirectionHudSettings) value), options,
                nodes, null);
    }

    private static NativeModuleSettings.Page armor(RenderHudClient hud) {
        List<NativeModuleSettings.Option> options = List.of(
                        toggle("enabled", "Enabled"), slider("scale", "Scale", .25, 5, .25),
                        toggle("showWhileTyping", "Show While Typing"), toggle("moveArmorIndividually", "Move Armor Individually"),
                        toggle("textShadow", "Text Shadow"), toggle("damageOverlay", "Damage Overlay"),
                        toggle("itemDamage", "Item Damage"), toggle("armorDamage", "Armor Damage"),
                        toggle("maxDamage", "Max Damage"), toggle("hideUnbreakableDurability", "Hide Unbreakable Durability"),
                        toggle("staticDamageColors", "Static Damage Colors"), toggle("itemName", "Item Name"),
                        toggle("itemCount", "Item Count"), choice("durabilityPosition", "Durability Position",
                                enumChoices(ArmorStatusSettings.class, "durabilityPosition")),
                        choice("listMode", "List Mode", enumChoices(ArmorStatusSettings.class, "listMode")),
                        choice("damageDisplay", "Damage Display", enumChoices(ArmorStatusSettings.class, "damageDisplay")),
                        choice("damageThreshold", "Damage Threshold", enumChoices(ArmorStatusSettings.class, "damageThreshold")),
                        color("nameTextColor", "Name Color"), color("lowestColor", "Lowest Color"),
                        color("lowColor", "Low Color"), color("mediumLowColor", "Medium-Low Color"),
                        color("mediumColor", "Medium Color"), color("highColor", "High Color"),
                        color("highestColor", "Highest Color"));
        List<NativeModuleSettings.Node> nodes = List.of(
                new NativeModuleSettings.Group("GENERAL", "GENERAL", List.of(
                        new NativeModuleSettings.Item(toggle("enabled", "Enabled")),
                        new NativeModuleSettings.Item(slider("scale", "Scale", .25, 5, .25)),
                        new NativeModuleSettings.Item(toggle("moveArmorIndividually", "Move Armor Individually")),
                        new NativeModuleSettings.Item(toggle("hideUnbreakableDurability", "Hide Unbreakable Durability")),
                        new NativeModuleSettings.Item(choice("listMode", "List Mode", enumChoices(ArmorStatusSettings.class, "listMode")),
                                whenTrue("moveArmorIndividually")),
                        new NativeModuleSettings.Item(choice("durabilityPosition", "Durability Position",
                                enumChoices(ArmorStatusSettings.class, "durabilityPosition")),
                                page -> Boolean.TRUE.equals(page.value("moveArmorIndividually"))
                                        || "HORIZONTAL".equals(String.valueOf(page.value("listMode")))),
                        new NativeModuleSettings.Item(toggle("itemName", "Item Name")),
                        new NativeModuleSettings.Item(toggle("itemCount", "Item Count")),
                        new NativeModuleSettings.Item(toggle("showWhileTyping", "Show While Typing")),
                        new NativeModuleSettings.Item(toggle("textShadow", "Text Shadow"))), true),
                new NativeModuleSettings.Group("damageOptions", "DAMAGE OPTIONS", List.of(
                        new NativeModuleSettings.Item(toggle("damageOverlay", "Damage Overlay")),
                        new NativeModuleSettings.Item(toggle("itemDamage", "Item Damage")),
                        new NativeModuleSettings.Item(toggle("armorDamage", "Armor Damage")),
                        new NativeModuleSettings.Item(toggle("maxDamage", "Max Damage"))), false),
                new NativeModuleSettings.Group("damageDisplayLbl", "DAMAGE DISPLAY", List.of(
                        new NativeModuleSettings.Item(choice("damageDisplay", "Damage Display",
                                enumChoices(ArmorStatusSettings.class, "damageDisplay"))),
                        new NativeModuleSettings.Item(choice("damageThreshold", "Damage Threshold",
                                enumChoices(ArmorStatusSettings.class, "damageThreshold")))), false),
                new NativeModuleSettings.Group("COLOR", "COLOR", List.of(
                        new NativeModuleSettings.Item(toggle("staticDamageColors", "Static Damage Colors")),
                        new NativeModuleSettings.Item(color("nameTextColor", "Name Color")),
                        new NativeModuleSettings.Item(color("highestColor", "Highest Color")),
                        new NativeModuleSettings.Item(color("highColor", "High Color")),
                        new NativeModuleSettings.Item(color("mediumColor", "Medium Color")),
                        new NativeModuleSettings.Item(color("mediumLowColor", "Medium-Low Color")),
                        new NativeModuleSettings.Item(color("lowColor", "Low Color")),
                        new NativeModuleSettings.Item(color("lowestColor", "Lowest Color"))), false,
                        whenTrue("staticDamageColors")));
        return reflective("armor-status", "Armor Status", "Show armor and item durability on the HUD.",
                ArmorStatusSettings.class, () -> hud.armorState().settings().copy(), ArmorStatusSettings::defaults,
                value -> ((ArmorStatusSettings) value).normalize(), value -> hud.applyArmorAndSave((ArmorStatusSettings) value), options, nodes, null);
    }

    private static NativeModuleSettings.Page timeChanger(RenderHudClient hud) {
        return reflective("time-changer", "Time Changer", "Change the client-side world time for rendering.",
                TimeChangerSettings.class, hud::timeChangerSettings, TimeChangerSettings::new,
                value -> ((TimeChangerSettings) value).normalize(), value -> hud.applyTimeChangerAndSave((TimeChangerSettings) value), List.of(
                        toggle("enabled", "Enabled"), slider("timeChangerTime", "Fixed Time",
                                TimeChangerSettings.TIME_MIN, TimeChangerSettings.TIME_MAX, 1000),
                        slider("horizonYLevel", "Horizon Y Level", TimeChangerSettings.HORIZON_MIN,
                                TimeChangerSettings.HORIZON_MAX, 1), toggle("useRealTime", "Use Real Time"),
                        toggle("timePassage", "Time Passage"), slider("speed", "Passage Speed",
                                TimeChangerSettings.SPEED_MIN, TimeChangerSettings.SPEED_MAX, 1)));
    }

    private static NativeModuleSettings.Page zoom(RenderHudClient hud) {
        return reflective("zoom", "Zoom", "Zoom the camera while the configured key is held.",
                ZoomSettings.class, hud::zoomSettings, ZoomSettings::new, value -> ((ZoomSettings) value).normalize(),
                value -> hud.applyZoomAndSave((ZoomSettings) value), List.of(toggle("enabled", "Enabled"), toggle("toggleKeyZoom", "Toggle-Key Zoom"),
                        toggle("smoothCamera", "Smooth Camera"), toggle("smoothZoom", "Smooth Zoom"),
                        toggle("variableZoom", "Variable Zoom"), slider("zoomScrollSpeed", "Scroll Speed",
                                ZoomSettings.SCROLL_SPEED_MIN, ZoomSettings.SCROLL_SPEED_MAX, .25),
                        slider("zoomDivisor", "Zoom Divisor", ZoomSettings.DIVISOR_MIN, ZoomSettings.DIVISOR_MAX, 1),
                        slider("cameraSensitivity", "Camera Sensitivity",
                                ZoomSettings.SENSITIVITY_MIN, ZoomSettings.SENSITIVITY_MAX, .1)));
    }

    private static NativeModuleSettings.Page lighting(RenderHudClient hud) {
        return reflective("lighting", "Lighting", "Apply the recovered gamma override and Full Bright flow.",
                LightingSettings.class, hud::lightingSettings, LightingSettings::new,
                value -> ((LightingSettings) value).normalize(), value -> hud.applyLightingAndSave((LightingSettings) value),
                List.of(toggle("enabled", "Enabled"), toggle("fullBright", "Full Bright"),
                        slider("brightnessBoost", "Brightness Boost", 1, 10, .1)));
    }

    private static NativeModuleSettings.Page crosshair(RenderHudClient hud) {
        return reflective("crosshair", "Crosshair", "Render the recovered textured Lunar crosshair.",
                CrosshairSettings.class, hud::crosshairSettings, CrosshairSettings::new,
                value -> ((CrosshairSettings) value).normalize(), value -> hud.applyCrosshairAndSave((CrosshairSettings) value),
                List.of(toggle("enabled", "Enabled"), choice("mode", "Mode", enumChoices(CrosshairSettings.class, "mode")),
                        slider("thickness", "Thickness", 1, 5, 1), slider("width", "Width", 0, 16, 1),
                        slider("height", "Height", 0, 16, 1), slider("gap", "Gap", 0, 8, 1),
                        toggle("dot", "Dot"), slider("dotSize", "Dot Size", 1, 15, 1),
                        toggle("outline", "Outline"), slider("outlineThickness", "Outline Thickness", 0, 1, .05),
                        toggle("colorVanilla", "Vanilla Color"), choice("colorMode", "Color Mode", enumChoices(CrosshairSettings.class, "colorMode")),
                        color("color", "Color"), color("friendlyColor", "Friendly Color"), color("enemyColor", "Enemy Color"),
                        toggle("customScale", "Custom Scale"),
                        choice("scale", "Scale", enumChoices(CrosshairSettings.class, "scale")),
                        toggle("healthColorShift", "Health Color Shift"), slider("healthShiftThreshold", "Health Threshold", 1, 20, 1),
                        toggle("dynamicBow", "Dynamic Bow"), toggle("dynamicAttack", "Dynamic Attack"),
                        toggle("visibleInSpectator", "Visible In Spectator")));
    }

    private static NativeModuleSettings.Page chunkBorders(RenderHudClient hud) {
        return reflective("chunk-borders", "Chunk Borders", "Render the recovered grid, inner corners, and outer corners.",
                ChunkBordersSettings.class, hud::chunkBordersSettings, ChunkBordersSettings::new,
                value -> ((ChunkBordersSettings) value).normalize(), value -> hud.applyChunkBordersAndSave((ChunkBordersSettings) value),
                List.of(toggle("enabled", "Enabled"), toggle("grid", "Grid"), slider("gridSize", "Grid Size", 1, 5, 1),
                        slider("gridLineThickness", "Grid Line Thickness", 1, 5, 1), toggle("innerCorners", "Inner Corners"),
                        slider("innerCornerThickness", "Inner Corner Thickness", 1, 5, 1), toggle("outerCorners", "Outer Corners"),
                        slider("outerCornerThickness", "Outer Corner Thickness", 1, 5, 1),
                        color("gridColor", "Grid Color"), color("innerChunkCornerColor", "Inner Corner Color"),
                        color("outerChunkCornerColor", "Outer Corner Color")));
    }

    private static NativeModuleSettings.Page cooldowns(RenderHudClient hud) {
        return reflective("cooldowns", "Cooldowns", "Render Apollo cooldown entries with the native layout and circle colors.",
                CooldownSettings.class, hud::cooldownSettings, CooldownSettings::new,
                value -> ((CooldownSettings) value).normalize(), value -> hud.applyCooldownsAndSave((CooldownSettings) value),
                List.of(toggle("enabled", "Enabled"), slider("scale", "Scale", .25, 5, .05),
                        choice("mode", "Mode", enumChoices(CooldownSettings.class, "mode")),
                        choice("textPosition", "Text Position", enumChoices(CooldownSettings.class, "textPosition")),
                        color("circleStartColor", "Circle Start Color"), color("circleEndColor", "Circle End Color"),
                        color("edgeColor", "Edge Color"), color("textColor", "Text Color")));
    }

    private static NativeModuleSettings.Page hitbox(RenderHudClient hud) {
        return reflective("hitbox", "Hitbox", "Configure the recovered entity debug bounding-box owner.",
                HitboxSettings.class, hud::hitboxSettings, HitboxSettings::new,
                value -> ((HitboxSettings) value).normalize(), value -> hud.applyHitboxAndSave((HitboxSettings) value),
                List.of(toggle("enabled", "Enabled"), toggle("maxDistanceToggle", "Max Distance"),
                        slider("maxDistance", "Max Distance", 1, 128, 1),
                        choice("linePattern", "Line Pattern", enumChoices(HitboxSettings.class, "linePattern"))));
    }

    private static NativeModuleSettings.Page local(RenderHudClient hud, LocalHudModule module) {
        Objects.requireNonNull(module, "module");
        double widthMin = module == LocalHudModule.PLAYTIME ? 60 : 46;
        double widthMax = module == LocalHudModule.PLAYTIME ? 120 : 62;
        NativeModuleSettings.Option scale = slider("scale", "Scale", .25, 5, .05);
        NativeModuleSettings.Option backgroundWidth = slider("backgroundWidth", "Background Width", widthMin, widthMax, 1);
        NativeModuleSettings.Option backgroundHeight = slider("backgroundHeight", "Background Height", 10, 22, 1);
        NativeModuleSettings.Option borderThickness = slider("borderThickness", "Border Thickness", .5, 3, .5);
        List<NativeModuleSettings.Option> options = switch (module) {
            case CLOCK -> List.of(
                    toggle("enabled", "Enabled"), scale,
                    toggle("militaryTime", "Military Time"), toggle("showAmPm", "Show AM/PM"),
                    toggle("textShadow", "Text Shadow"), toggle("brackets", "Brackets"),
                    color("bracketColor", "Bracket Color"), toggle("background", "Background"),
                    toggle("staticBackgroundWidth", "Static Background Width"),
                    toggle("staticBackgroundHeight", "Static Background Height"), backgroundWidth,
                    backgroundHeight, toggle("border", "Border"), borderThickness,
                    color("borderColor", "Border Color"), color("backgroundColor", "Background Color"),
                    color("textColor", "Text Color"));
            case MEMORY -> List.of(
                    toggle("enabled", "Enabled"), scale,
                    choice("memoryDisplayMode", "Display Mode", enumChoices(LocalHudSettings.class, "memoryDisplayMode")),
                    toggle("colorBasedOnUsage", "Color Based On Usage"), color("lowMemoryColor", "Low Memory Color"),
                    color("mediumMemoryColor", "Medium Memory Color"), color("highMemoryColor", "High Memory Color"),
                    color("textColor", "Text Color"), toggle("textShadow", "Text Shadow"),
                    toggle("brackets", "Brackets"), color("bracketColor", "Bracket Color"),
                    toggle("background", "Background"), toggle("staticBackgroundWidth", "Static Background Width"),
                    toggle("staticBackgroundHeight", "Static Background Height"), backgroundWidth,
                    backgroundHeight, toggle("border", "Border"), borderThickness,
                    color("borderColor", "Border Color"), color("backgroundColor", "Background Color"));
            case DAY_COUNTER -> List.of(
                    toggle("enabled", "Enabled"), scale, toggle("useWorldType", "Use World Time"),
                    toggle("textShadow", "Text Shadow"), toggle("brackets", "Brackets"),
                    color("bracketColor", "Bracket Color"), toggle("background", "Background"),
                    toggle("staticBackgroundWidth", "Static Background Width"),
                    toggle("staticBackgroundHeight", "Static Background Height"), backgroundWidth,
                    backgroundHeight, toggle("border", "Border"), borderThickness,
                    color("borderColor", "Border Color"), color("backgroundColor", "Background Color"),
                    color("textColor", "Text Color"));
            case PLAYTIME -> List.of(
                    toggle("enabled", "Enabled"), scale, toggle("textShadow", "Text Shadow"),
                    toggle("brackets", "Brackets"), color("bracketColor", "Bracket Color"),
                    toggle("background", "Background"), toggle("staticBackgroundWidth", "Static Background Width"),
                    toggle("staticBackgroundHeight", "Static Background Height"), backgroundWidth,
                    backgroundHeight, toggle("border", "Border"), borderThickness,
                    color("borderColor", "Border Color"), color("backgroundColor", "Background Color"),
                    color("textColor", "Text Color"), choice("playtimeDisplayOption", "Display Format",
                            enumChoices(LocalHudSettings.class, "playtimeDisplayOption")));
        };
        return reflective(module.id(), module.displayName(), "Configure this local HUD module in the Lunar settings shell.",
                LocalHudSettings.class, () -> hud.localHudState(module).settings().copy(),
                () -> LocalHudSettings.defaults(module), value -> ((LocalHudSettings) value).normalize(module),
                value -> hud.applyLocalHudAndSave(module, (LocalHudSettings) value), options);
    }

    private static NativeModuleSettings.Page reflective(String id, String title, String description,
                                                        Class<?> type, Supplier<?> current, Supplier<?> defaults,
                                                        Consumer<Object> normalize, Consumer<Object> save,
                                                        List<NativeModuleSettings.Option> options) {
        return new PageAdapter(id, title, description, type, current, defaults, normalize, save, options, null, null);
    }

    private static NativeModuleSettings.Page reflective(String id, String title, String description,
                                                        Class<?> type, Supplier<?> current, Supplier<?> defaults,
                                                        Consumer<Object> normalize, Consumer<Object> save,
                                                        List<NativeModuleSettings.Option> options,
                                                        List<NativeModuleSettings.Node> nodes,
                                                        Consumer<String> action) {
        return new PageAdapter(id, title, description, type, current, defaults, normalize, save, options, nodes, action);
    }

    private static NativeModuleSettings.Option toggle(String id, String label) {
        return NativeModuleSettings.Option.toggle(id, label);
    }

    private static NativeModuleSettings.Option slider(String id, String label, double min, double max, double step) {
        return NativeModuleSettings.Option.slider(id, label, min, max, step);
    }

    private static NativeModuleSettings.Option choice(String id, String label, List<String> choices) {
        return NativeModuleSettings.Option.choice(id, label, choices);
    }

    private static NativeModuleSettings.Option color(String id, String label) {
        return NativeModuleSettings.Option.color(id, label);
    }

    private static List<String> enumChoices(Class<?> type, String fieldName) {
        try {
            Class<?> fieldType = type.getField(fieldName).getType();
            Object[] constants = fieldType.getEnumConstants();
            List<String> values = new ArrayList<>();
            for (Object constant : constants) values.add(((Enum<?>) constant).name());
            return List.copyOf(values);
        } catch (ReflectiveOperationException failure) {
            throw new IllegalArgumentException("Missing enum field " + fieldName, failure);
        }
    }

    private static Predicate<NativeModuleSettings.Page> whenTrue(String id) {
        return page -> Boolean.TRUE.equals(page.value(id));
    }

    private static Predicate<NativeModuleSettings.Page> styleIs(String... styles) {
        return page -> styleIs(page, styles);
    }

    private static Predicate<NativeModuleSettings.Page> styleNot(String... styles) {
        return page -> !styleIs(page, styles);
    }

    private static boolean styleIs(NativeModuleSettings.Page page, String... styles) {
        return List.of(styles).contains(String.valueOf(page.value("style")));
    }

    private static final class PageAdapter implements NativeModuleSettings.Page {
        private final String id;
        private final String title;
        private final String description;
        private final Class<?> type;
        private final Supplier<?> current;
        private final Supplier<?> defaults;
        private final Consumer<Object> normalize;
        private final Consumer<Object> save;
        private final List<NativeModuleSettings.Option> options;
        private final List<NativeModuleSettings.Node> nodes;
        private final Consumer<String> action;

        private PageAdapter(String id, String title, String description, Class<?> type,
                            Supplier<?> current, Supplier<?> defaults, Consumer<Object> normalize,
                            Consumer<Object> save, List<NativeModuleSettings.Option> options,
                            List<NativeModuleSettings.Node> nodes, Consumer<String> action) {
            this.id = id;
            this.title = title;
            this.description = description;
            this.type = type;
            this.current = current;
            this.defaults = defaults;
            this.normalize = normalize;
            this.save = save;
            this.options = List.copyOf(options);
            this.nodes = nodes == null ? null : List.copyOf(nodes);
            this.action = action;
        }

        @Override public String id() { return id; }
        @Override public String title() { return title; }
        @Override public String description() { return description; }
        @Override public List<NativeModuleSettings.Option> options() { return options; }
        @Override public List<NativeModuleSettings.Node> nodes() { return nodes == null ? NativeModuleSettings.Page.super.nodes() : nodes; }

        @Override public Object value(String id) { return field(current.get(), id); }
        @Override public Object defaultValue(String id) { return field(defaults.get(), id); }

        @Override public void update(String id, String encoded) {
            Object next = copy(current.get());
            set(next, id, encoded);
            commit(next);
        }

        @Override public void reset(String id) {
            Object next = copy(current.get());
            Object value = field(defaults.get(), id);
            set(next, id, encode(value));
            commit(next);
        }

        @Override public void resetAll() { commit(copy(defaults.get())); }

        @Override public void performAction(String id) {
            if (action == null) throw new UnsupportedOperationException(id);
            action.accept(id);
        }

        private void commit(Object next) {
            normalize.accept(next);
            save.accept(next);
        }

        private Object copy(Object source) {
            try {
                var method = type.getMethod("copy");
                return method.invoke(source);
            } catch (ReflectiveOperationException ignored) {
                try {
                    Object target = type.getConstructor().newInstance();
                    for (Field field : type.getFields()) field.set(target, field.get(source));
                    return target;
                } catch (ReflectiveOperationException failure) {
                    throw new IllegalStateException("Cannot copy settings " + type.getName(), failure);
                }
            }
        }

        private static Object field(Object source, String id) {
            try { return source.getClass().getField(id).get(source); }
            catch (ReflectiveOperationException failure) { throw new IllegalArgumentException("Unknown setting: " + id, failure); }
        }

        private static void set(Object target, String id, String encoded) {
            try {
                Field field = target.getClass().getField(id);
                Class<?> type = field.getType();
                Object value;
                if (type == boolean.class) {
                    if (!encoded.equalsIgnoreCase("true") && !encoded.equalsIgnoreCase("false"))
                        throw new IllegalArgumentException("Invalid boolean");
                    value = Boolean.parseBoolean(encoded);
                }
                else if (type == int.class && encoded.trim().startsWith("{")) value = colorPatch(field.getInt(target), encoded);
                else if (type == int.class) value = parseInt(encoded);
                else if (type == float.class) value = finite(Float.parseFloat(encoded));
                else if (type == double.class) value = finite(Double.parseDouble(encoded));
                else if (type.isEnum()) value = enumValue(type, encoded);
                else throw new IllegalArgumentException("Unsupported setting type: " + type.getName());
                field.set(target, value);
            } catch (ReflectiveOperationException | NumberFormatException failure) {
                throw new IllegalArgumentException("Invalid value for " + id, failure);
            }
        }

        private static int parseInt(String encoded) {
            String value = encoded.trim();
            if (value.matches("#?[0-9a-fA-F]{6}")) return (int) Long.parseLong("FF" + value.replace("#", ""), 16);
            if (value.matches("#?[0-9a-fA-F]{8}")) return (int) Long.parseLong(value.replace("#", ""), 16);
            return Integer.parseInt(value);
        }

        private static float finite(float value) {
            if (!Float.isFinite(value)) throw new IllegalArgumentException("Non-finite float");
            return value;
        }

        private static double finite(double value) {
            if (!Double.isFinite(value)) throw new IllegalArgumentException("Non-finite double");
            return value;
        }

        private static int colorPatch(int current, String encoded) {
            JsonObject patch = JsonParser.parseString(encoded).getAsJsonObject();
            if (patch.has("hex")) return parseInt(patch.get("hex").getAsString());
            float[] hsv = Color.RGBtoHSB(current >> 16 & 255, current >> 8 & 255, current & 255, null);
            float hue = patch.has("hue") ? patch.get("hue").getAsFloat() : hsv[0];
            float saturation = patch.has("saturation") ? patch.get("saturation").getAsFloat() : hsv[1];
            float brightness = patch.has("brightness") ? patch.get("brightness").getAsFloat() : hsv[2];
            int alpha = patch.has("opacity") ? Math.clamp(Math.round(patch.get("opacity").getAsFloat() * 255), 0, 255)
                    : current >>> 24;
            return (alpha << 24) | (Color.HSBtoRGB(hue, saturation, brightness) & 0x00FFFFFF);
        }

        private static Object enumValue(Class<?> type, String encoded) {
            String normalized = encoded.trim();
            for (Object constant : type.getEnumConstants()) {
                Enum<?> value = (Enum<?>) constant;
                if (value.name().equalsIgnoreCase(normalized) || value.toString().equalsIgnoreCase(normalized)) return value;
            }
            throw new IllegalArgumentException("Unknown choice " + encoded);
        }

        private static String encode(Object value) {
            if (value instanceof Enum<?> enumValue) return enumValue.name();
            if (value instanceof Float || value instanceof Double) return String.format(Locale.ROOT, "%.9f", value);
            return String.valueOf(value);
        }
    }
}
