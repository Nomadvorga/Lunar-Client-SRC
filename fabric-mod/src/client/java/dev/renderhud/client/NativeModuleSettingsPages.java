package dev.renderhud.client;

import dev.renderhud.core.ArmorStatusSettings;
import dev.renderhud.core.CoordinatesSettings;
import dev.renderhud.core.DirectionHudSettings;
import dev.renderhud.core.F3DisplaySettings;
import dev.renderhud.core.LocalHudModule;
import dev.renderhud.core.LocalHudSettings;
import dev.renderhud.core.LunarTranslations;
import dev.renderhud.menu.NativeModuleSettings;
import dev.renderhud.menu.NativeModuleSettingsLayout;
import dev.renderhud.modules.timechanger.TimeChangerSettings;
import dev.renderhud.modules.zoom.ZoomSettings;
import dev.renderhud.modules.crosshair.CrosshairPresets;
import dev.renderhud.modules.crosshair.CrosshairSettings;
import dev.renderhud.modules.chunkborders.ChunkBordersSettings;
import dev.renderhud.modules.cooldown.CooldownSettings;
import dev.renderhud.modules.hitbox.HitboxEntityFamily;
import dev.renderhud.modules.hitbox.HitboxSettings;
import dev.renderhud.modules.lighting.LightingSettings;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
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
            default -> {
                var simple = SimpleModules.find(id);
                if (simple.isPresent()) yield simple(simple.get());
                LocalHudModule module = LocalHudModule.fromId(id);
                if (module == null) throw new IllegalArgumentException("Unknown native module page: " + id);
                yield local(hud, module);
            }
        };
    }

    private static NativeModuleSettings.Page coordinates(RenderHudClient hud) {
        List<NativeModuleSettings.Option> options = List.of(
                        slider("scale", "Scale", .25, 5, .05),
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
                options, nodes, action -> {
                    if (!action.equals("copyCoords")) throw new IllegalArgumentException("Unknown coordinates action: " + action);
                    hud.copyCoordinates();
                });
    }

    private static NativeModuleSettings.Page f3(RenderHudClient hud) {
        return reflective("f3-display", "F3 Display", "Show selected debug information with the F3 screen.",
                F3DisplaySettings.class, () -> hud.f3State().settings().copy(), F3DisplaySettings::defaults,
                value -> ((F3DisplaySettings) value).normalize(), value -> hud.applyF3AndSave((F3DisplaySettings) value), List.of(
                        slider("enterAnimationDuration", "Enter Animation", 0, 1, .05),
                        slider("exitAnimationDuration", "Exit Animation", 0, 1, .05),
                        toggle("onlyMoversInF3", "Only While F3 Is Visible"), toggle("textShadow", "Text Shadow"),
                        toggle("background", "Background"),
                        color("backgroundColor", "Background Color"), color("labelColor", "Label Color"),
                        color("valueColor", "Value Color")));
    }

    private static NativeModuleSettings.Page direction(RenderHudClient hud) {
        List<NativeModuleSettings.Option> options = List.of(
                slider("scale", "Scale", .25, 5, .25),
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
                        slider("scale", "Scale", .25, 5, .25),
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

    /** Lunar: one GENERAL category; the keybinds live in Minecraft's Controls screen here. */
    private static NativeModuleSettings.Page timeChanger(RenderHudClient hud) {
        NativeModuleSettings.Option time = lunarSlider("timeChangerTime", "timeChangerTime",
                TimeChangerSettings.TIME_MIN, TimeChangerSettings.TIME_MAX, 1);
        NativeModuleSettings.Option sky = lunarChoice("overworldSky", "overworldSky",
                enumChoices(TimeChangerSettings.class, "overworldSky"));
        NativeModuleSettings.Option horizon = lunarSlider("horizonYLevel", "horizonYLevel",
                TimeChangerSettings.HORIZON_MIN, TimeChangerSettings.HORIZON_MAX, 1);
        NativeModuleSettings.Option realTime = lunarToggle("useRealTime", "useRealTime");
        NativeModuleSettings.Option passage = lunarToggle("timePassage", "timePassage");
        NativeModuleSettings.Option speed = lunarSlider("speed", "speed",
                TimeChangerSettings.SPEED_MIN, TimeChangerSettings.SPEED_MAX, 1);
        List<NativeModuleSettings.Node> nodes = List.of(category("generalOptions", List.of(
                new NativeModuleSettings.Item(time, whenFalse("useRealTime")),
                new NativeModuleSettings.Item(sky),
                new NativeModuleSettings.Item(horizon),
                new NativeModuleSettings.Item(realTime),
                new NativeModuleSettings.Group("timePassage", passage.label(), List.of(
                        new NativeModuleSettings.Item(passage), new NativeModuleSettings.Item(speed)),
                        false, whenFalse("useRealTime")))));
        return reflective("time-changer", "Time Changer", "Change the client-side world time for rendering.",
                TimeChangerSettings.class, hud::timeChangerSettings, TimeChangerSettings::new,
                value -> ((TimeChangerSettings) value).normalize(), value -> hud.applyTimeChangerAndSave((TimeChangerSettings) value),
                List.of(time, sky, horizon, realTime, passage, speed), nodes, null);
    }

    /** Lunar adds every Zoom setting at the top level, without a category. */
    private static NativeModuleSettings.Page zoom(RenderHudClient hud) {
        List<NativeModuleSettings.Option> options = List.of(
                lunarToggle("toggleKeyZoom", "toggleKeyZoom"), lunarToggle("smoothCamera", "smoothCamera"),
                lunarToggle("smoothZoom", "smoothZoom"), lunarToggle("variableZoom", "variableZoom"),
                lunarSlider("zoomScrollSpeed", "zoomScrollSpeed", ZoomSettings.SCROLL_SPEED_MIN, ZoomSettings.SCROLL_SPEED_MAX, .25),
                lunarSlider("zoomDivisor", "zoomDivisor", ZoomSettings.DIVISOR_MIN, ZoomSettings.DIVISOR_MAX, 1),
                lunarSlider("cameraSensitivity", "cameraSensitivity",
                        ZoomSettings.SENSITIVITY_MIN, ZoomSettings.SENSITIVITY_MAX, .1));
        return reflective("zoom", "Zoom", "Zoom the camera while the configured key is held.",
                ZoomSettings.class, hud::zoomSettings, ZoomSettings::new, value -> ((ZoomSettings) value).normalize(),
                value -> hud.applyZoomAndSave((ZoomSettings) value), options,
                options.stream().map(option -> (NativeModuleSettings.Node) new NativeModuleSettings.Item(option)).toList(),
                null);
    }

    /** Lunar: "performanceOptions" {fullBright, fullBrightToggle}, "brightnessOptions" {brightnessBoost}. */
    private static NativeModuleSettings.Page lighting(RenderHudClient hud) {
        NativeModuleSettings.Option fullBright = lunarToggle("fullBright", "fullBright");
        NativeModuleSettings.Option boost = lunarSlider("brightnessBoost", "brightnessBoost",
                LightingSettings.BRIGHTNESS_MIN, LightingSettings.BRIGHTNESS_MAX, .1);
        List<NativeModuleSettings.Node> nodes = List.of(
                category("performanceOptions", List.of(new NativeModuleSettings.Item(fullBright))),
                category("brightnessOptions", List.of(new NativeModuleSettings.Item(boost))));
        return reflective("lighting", "Lighting", "Apply the recovered gamma override and Full Bright flow.",
                LightingSettings.class, hud::lightingSettings, LightingSettings::new,
                value -> ((LightingSettings) value).normalize(), value -> hud.applyLightingAndSave((LightingSettings) value),
                List.of(fullBright, boost), nodes, null);
    }

    /**
     * Lunar: one sub-page per child (NORMAL, FRIENDLY, ENEMY), each with GENERAL {mode, presets, simple shape,
     * dot, colour, outline} and "extraRenderOptions" {blending, health shift, dynamics, spectator, scale};
     * FRIENDLY/ENEMY add "copyFromNormal". CUSTOM opens the source's complete 37 by 37 bitmap.
     */
    private static NativeModuleSettings.Page crosshair(RenderHudClient hud) {
        NativeModuleSettings.Option showInF5 = lunarToggle("showInF5", "showInF5");
        List<NativeModuleSettings.Option> options = new ArrayList<>(List.of(showInF5));
        List<NativeModuleSettings.Node> nodes = new ArrayList<>(List.of(new NativeModuleSettings.Item(showInF5)));
        Map<CrosshairSettings.Type, List<NativeModuleSettings.Node>> childNodes = new LinkedHashMap<>();
        Map<CrosshairSettings.Type, String> childNames = new LinkedHashMap<>();
        for (CrosshairSettings.Type type : CrosshairSettings.Type.values()) {
            String p = type == CrosshairSettings.Type.NORMAL ? "" : type.name() + ".";
            String childName = LunarTranslations.translate("features." + type.id + ".details", "name");
            NativeModuleSettings.Option childEnabled = toggle(type == CrosshairSettings.Type.NORMAL ? "normalEnabled"
                    : p + "enabled", childName);
            NativeModuleSettings.Option mode = lunarChoice(p + "mode", "crosshairMode",
                    enumChoices(CrosshairSettings.class, "mode"));
            NativeModuleSettings.Option thickness = lunarSlider(p + "thickness", "crosshairThickness", 1, 5, 1);
            NativeModuleSettings.Option width = lunarSlider(p + "width", "crosshairWidth", 0, 16, 1);
            NativeModuleSettings.Option height = lunarSlider(p + "height", "crosshairHeight", 0, 16, 1);
            NativeModuleSettings.Option gap = lunarSlider(p + "gap", "crosshairGap", 0, 8, 1);
            NativeModuleSettings.Option dot = lunarToggle(p + "dot", "crosshairDot");
            NativeModuleSettings.Option dotSize = lunarSlider(p + "dotSize", "dotSize", 1, 15, 1);
            NativeModuleSettings.Option color = lunarColor(p + "color", "color");
            NativeModuleSettings.Option outline = lunarToggle(p + "outline", "crosshairOutline");
            NativeModuleSettings.Option outlineThickness = lunarSlider(p + "outlineThickness", "outlineThickness", 0, 1, .05);
            NativeModuleSettings.Option outlineColor = lunarColor(p + "outlineColor", "outlineColor");
            NativeModuleSettings.Option vanilla = lunarToggle(p + "colorVanilla", "crosshairColorVanilla");
            NativeModuleSettings.Option healthShift = lunarToggle(p + "healthColorShift", "healthColorShift");
            NativeModuleSettings.Option healthThreshold = lunarSlider(p + "healthShiftThreshold", "healthShiftThreshold", 1, 20, 1);
            NativeModuleSettings.Option healthColor = lunarColor(p + "healthShiftColor", "healthShiftColor");
            NativeModuleSettings.Option dynamicBow = lunarToggle(p + "dynamicBow", "crosshairDynamicBow");
            NativeModuleSettings.Option dynamicAttack = lunarToggle(p + "dynamicAttack", "crosshairDynamicAttack");
            NativeModuleSettings.Option spectator = lunarToggle(p + "visibleInSpectator", "visibleInSpectator");
            NativeModuleSettings.Option customScale = lunarToggle(p + "customScale", "customScale");
            NativeModuleSettings.Option scale = lunarChoice(p + "scale", "crosshairScale",
                    enumChoices(CrosshairSettings.class, "scale"));
            options.addAll(List.of(childEnabled, mode, thickness, width, height, gap, dot, dotSize, color, outline,
                    outlineThickness, outlineColor, vanilla, healthShift, healthThreshold, healthColor, dynamicBow,
                    dynamicAttack, spectator, customScale, scale));

            Predicate<NativeModuleSettings.Page> simple = page -> "SIMPLE".equals(String.valueOf(page.value(p + "mode")));
            Predicate<NativeModuleSettings.Page> preset = page -> "PRESET".equals(String.valueOf(page.value(p + "mode")));
            List<NativeModuleSettings.Node> presets = new ArrayList<>();
            for (int i = 0; i < CrosshairPresets.PRESETS.size(); i++) {
                presets.add(new NativeModuleSettings.Action(p + "preset:" + i, "#" + (i + 1)));
            }
            List<NativeModuleSettings.Node> general = List.of(
                    new NativeModuleSettings.Item(mode),
                    new NativeModuleSettings.Group(p + "presets", lunarLabel("crosshairModePreset"), presets, true, preset),
                    new NativeModuleSettings.Action(p + "customBitmap", lunarLabel("crosshairModeCustom"),
                            page -> "CUSTOM".equals(String.valueOf(page.value(p + "mode")))),
                    new NativeModuleSettings.Item(thickness, simple), new NativeModuleSettings.Item(width, simple),
                    new NativeModuleSettings.Item(height, simple), new NativeModuleSettings.Item(gap, simple),
                    new NativeModuleSettings.Group(p + "dot", dot.label(), List.of(new NativeModuleSettings.Item(dot),
                            new NativeModuleSettings.Item(dotSize)), false, simple),
                    new NativeModuleSettings.Item(color, whenFalse(p + "colorVanilla")),
                    new NativeModuleSettings.Group(p + "outline", outline.label(), List.of(
                            new NativeModuleSettings.Item(outline), new NativeModuleSettings.Item(outlineThickness),
                            new NativeModuleSettings.Item(outlineColor)), false));
            List<NativeModuleSettings.Node> extra = new ArrayList<>(List.of(
                    new NativeModuleSettings.Item(vanilla),
                    new NativeModuleSettings.Group(p + "healthColorShift", healthShift.label(), List.of(
                            new NativeModuleSettings.Item(healthShift), new NativeModuleSettings.Item(healthThreshold),
                            new NativeModuleSettings.Item(healthColor)), false),
                    new NativeModuleSettings.Item(dynamicBow), new NativeModuleSettings.Item(dynamicAttack),
                    new NativeModuleSettings.Item(spectator),
                    new NativeModuleSettings.Group(p + "customScale", customScale.label(), List.of(
                            new NativeModuleSettings.Item(customScale), new NativeModuleSettings.Item(scale)), false)));
            if (type != CrosshairSettings.Type.NORMAL) {
                extra.add(new NativeModuleSettings.Action(p + "copyFromNormal",
                        LunarTranslations.translate("settings.buttons", "copyFromNormal")));
            }
            childNames.put(type, childName);
            childNodes.put(type, List.of(new NativeModuleSettings.Item(childEnabled),
                    category("generalOptions", general), category("extraRenderOptions", extra)));
            nodes.add(new NativeModuleSettings.Action("child:" + type.name(), childName));
        }
        PageAdapter page = (PageAdapter) reflective("crosshair", "Crosshair", "Render the recovered textured Lunar crosshair.",
                CrosshairSettings.class, hud::crosshairSettings, CrosshairSettings::new,
                value -> ((CrosshairSettings) value).normalize(), value -> hud.applyCrosshairAndSave((CrosshairSettings) value),
                options, nodes, action -> crosshairAction(hud, action));
        for (CrosshairSettings.Type type : CrosshairSettings.Type.values()) {
            String prefix = type == CrosshairSettings.Type.NORMAL ? "" : type.name() + ".";
            page.children.put("child:" + type.name(), () -> new ScopedPage(page, "crosshair:" + type.name(),
                    childNames.get(type), childNodes.get(type)));
            page.children.put(prefix + "customBitmap", () -> new CrosshairBitmapPage(type, hud::crosshairSettings,
                    hud::applyCrosshairAndSave));
        }
        return page;
    }

    private static void crosshairAction(RenderHudClient hud, String action) {
        int dot = action.indexOf('.');
        CrosshairSettings.Type type = dot < 0 ? CrosshairSettings.Type.NORMAL
                : CrosshairSettings.Type.valueOf(action.substring(0, dot));
        String leaf = action.substring(dot + 1);
        CrosshairSettings next = hud.crosshairSettings().copy();
        CrosshairSettings child = next.child(type);
        if (leaf.equals("copyFromNormal")) {
            CrosshairSettings.copyOptions(next, child);
        } else if (leaf.startsWith("preset:")) {
            boolean[] bitmap = CrosshairPresets.decode(CrosshairPresets.PRESETS.get(Integer.parseInt(leaf.substring(7))));
            if (bitmap == null) throw new IllegalStateException("Invalid recovered crosshair preset: " + action);
            System.arraycopy(bitmap, 0, child.customBitmap, 0, child.customBitmap.length);
        } else {
            throw new IllegalArgumentException("Unknown crosshair action: " + action);
        }
        hud.applyCrosshairAndSave(next);
    }

    /** Lunar: the keybind, then three toggles each holding their size/thickness and colour. */
    private static NativeModuleSettings.Page chunkBorders(RenderHudClient hud) {
        NativeModuleSettings.Option grid = lunarToggle("grid", "grid");
        NativeModuleSettings.Option gridSize = lunarSlider("gridSize", "gridSize", 1, 5, 1);
        NativeModuleSettings.Option gridThickness = lunarSlider("gridLineThickness", "gridLineThickness", 1, 5, 1);
        NativeModuleSettings.Option gridColor = lunarColor("gridColor", "gridColor");
        NativeModuleSettings.Option inner = lunarToggle("innerCorners", "innerCorners");
        NativeModuleSettings.Option innerThickness = lunarSlider("innerCornerThickness", "innerCornerThickness", 1, 5, 1);
        NativeModuleSettings.Option innerColor = lunarColor("innerChunkCornerColor", "innerChunkCornerColor");
        NativeModuleSettings.Option outer = lunarToggle("outerCorners", "outerCorners");
        NativeModuleSettings.Option outerThickness = lunarSlider("outerCornerThickness", "outerCornerThickness", 1, 5, 1);
        NativeModuleSettings.Option outerColor = lunarColor("outerChunkCornerColor", "outerChunkCornerColor");
        List<NativeModuleSettings.Node> nodes = List.of(
                new NativeModuleSettings.Group("grid", grid.label(), List.of(new NativeModuleSettings.Item(grid),
                        new NativeModuleSettings.Item(gridSize), new NativeModuleSettings.Item(gridThickness),
                        new NativeModuleSettings.Item(gridColor)), false),
                new NativeModuleSettings.Group("innerCorners", inner.label(), List.of(new NativeModuleSettings.Item(inner),
                        new NativeModuleSettings.Item(innerThickness), new NativeModuleSettings.Item(innerColor)), false),
                new NativeModuleSettings.Group("outerCorners", outer.label(), List.of(new NativeModuleSettings.Item(outer),
                        new NativeModuleSettings.Item(outerThickness), new NativeModuleSettings.Item(outerColor)), false));
        return reflective("chunk-borders", "Chunk Borders", "Render the recovered grid, inner corners, and outer corners.",
                ChunkBordersSettings.class, hud::chunkBordersSettings, ChunkBordersSettings::new,
                value -> ((ChunkBordersSettings) value).normalize(), value -> hud.applyChunkBordersAndSave((ChunkBordersSettings) value),
                List.of(grid, gridSize, gridThickness, gridColor, inner, innerThickness, innerColor,
                        outer, outerThickness, outerColor), nodes, null);
    }

    /** Lunar: the HUD element's scale, GENERAL {mode, text position}, COLOR {circle and text colours}. */
    private static NativeModuleSettings.Page cooldowns(RenderHudClient hud) {
        NativeModuleSettings.Option scale = lunarSlider("scale", "scale", .25, 5, .05);
        NativeModuleSettings.Option mode = lunarChoice("mode", "mode", enumChoices(CooldownSettings.class, "mode"));
        NativeModuleSettings.Option position = lunarChoice("textPosition", "cooldownTextPosition",
                enumChoices(CooldownSettings.class, "textPosition"));
        NativeModuleSettings.Option start = lunarColor("circleStartColor", "cooldownCircleStartColor");
        NativeModuleSettings.Option end = lunarColor("circleEndColor", "cooldownCircleEndColor");
        NativeModuleSettings.Option edge = lunarColor("edgeColor", "cooldownEdgeColor");
        NativeModuleSettings.Option text = lunarColor("textColor", "textColor");
        List<NativeModuleSettings.Node> nodes = List.of(new NativeModuleSettings.Item(scale),
                category("generalOptions", List.of(
                        new NativeModuleSettings.Item(mode), new NativeModuleSettings.Item(position))),
                category("colorOptions", List.of(new NativeModuleSettings.Item(start), new NativeModuleSettings.Item(end),
                        new NativeModuleSettings.Item(edge), new NativeModuleSettings.Item(text))));
        return reflective("cooldowns", "Cooldowns", "Render Apollo cooldown entries with the native layout and circle colors.",
                CooldownSettings.class, hud::cooldownSettings, CooldownSettings::new,
                value -> ((CooldownSettings) value).normalize(), value -> hud.applyCooldownsAndSave((CooldownSettings) value),
                List.of(scale, mode, position, start, end, edge, text), nodes, null);
    }

    /** Lunar's type names for {@code hitbox<Type>Show}/{@code LineWidth}/{@code LineColor}/{@code LookVector}. */
    private static final Map<HitboxEntityFamily, String> HITBOX_TYPES = Map.ofEntries(
            Map.entry(HitboxEntityFamily.PLAYER, "Player"), Map.entry(HitboxEntityFamily.ITEM, "Item"),
            Map.entry(HitboxEntityFamily.EXP_ORB, "ExpOrb"), Map.entry(HitboxEntityFamily.ITEM_FRAME, "ItemFrame"),
            Map.entry(HitboxEntityFamily.FIREWORK, "Firework"), Map.entry(HitboxEntityFamily.WITHER_SKULL, "WitherSkull"),
            Map.entry(HitboxEntityFamily.SNOWBALL, "Snowball"), Map.entry(HitboxEntityFamily.FIREBALL, "Fireball"),
            Map.entry(HitboxEntityFamily.ARROW, "Arrow"), Map.entry(HitboxEntityFamily.PROJECTILE, "Projectile"),
            Map.entry(HitboxEntityFamily.MONSTER, "Monster"), Map.entry(HitboxEntityFamily.PASSIVE, "Passive"),
            Map.entry(HitboxEntityFamily.OTHER, "Other"));

    /** Lunar: line pattern, the max-distance toggle holding its slider, then one toggle group per entity type. */
    private static NativeModuleSettings.Page hitbox(RenderHudClient hud) {
        NativeModuleSettings.Option pattern = lunarChoice("linePattern", "hitboxLinePattern",
                enumChoices(HitboxSettings.class, "linePattern"));
        NativeModuleSettings.Option maxToggle = lunarToggle("maxDistanceToggle", "maxDistanceToggle");
        NativeModuleSettings.Option maxDistance = lunarSlider("maxDistance", "maxDistance", 1, 128, 1);
        List<NativeModuleSettings.Option> options = new ArrayList<>(List.of(pattern, maxToggle, maxDistance));
        List<NativeModuleSettings.Node> nodes = new ArrayList<>(List.of(
                new NativeModuleSettings.Item(pattern),
                new NativeModuleSettings.Group("maxDistanceToggle", maxToggle.label(), List.of(
                        new NativeModuleSettings.Item(maxToggle), new NativeModuleSettings.Item(maxDistance)), false)));
        for (HitboxEntityFamily family : HitboxEntityFamily.values()) {
            String type = HITBOX_TYPES.get(family);
            String prefix = family.name() + ".";
            NativeModuleSettings.Option show = lunarToggle(prefix + "show", "hitbox" + type + "Show");
            NativeModuleSettings.Option width = lunarSlider(prefix + "lineWidth", "hitbox" + type + "LineWidth", 1, 5, .1);
            NativeModuleSettings.Option color = lunarColor(prefix + "lineColor", "hitbox" + type + "LineColor");
            NativeModuleSettings.Option look = lunarToggle(prefix + "lookVector", "hitbox" + type + "LookVector");
            options.addAll(List.of(show, width, color, look));
            nodes.add(new NativeModuleSettings.Group("hitbox" + type, show.label(), List.of(
                    new NativeModuleSettings.Item(show), new NativeModuleSettings.Item(width),
                    new NativeModuleSettings.Item(color), new NativeModuleSettings.Item(look)), false));
        }
        return reflective("hitbox", "Hitbox", "Configure the recovered entity debug bounding-box owner.",
                HitboxSettings.class, hud::hitboxSettings, HitboxSettings::new,
                value -> ((HitboxSettings) value).normalize(), value -> hud.applyHitboxAndSave((HitboxSettings) value),
                options, nodes, null);
    }

    /**
     * Lunar's page for the text HUD modules: the element's {@code scale} at index 0, then the module's own
     * categories, then the text element's GENERAL/COLOR entries merged into categories by name.
     */
    private static NativeModuleSettings.Page simple(SimpleModules.Definition<?> definition) {
        return reflective(definition.id(), definition.name(), definition.description(), definition.type(),
                () -> SimpleModules.copy(definition), () -> definition.defaults().get(),
                value -> ((dev.renderhud.modules.SimpleModuleSettings) value).normalize(),
                value -> SimpleModules.apply(definition, (dev.renderhud.modules.SimpleModuleSettings) value),
                definition.options(), definition.nodes(), null);
    }

    /**
     * Ping: the module's GENERAL (interval, mode, spike detection) and display options, then the
     * Ping HUD widget's GENERAL (icon mode, shadow, background, brackets, text colour) and COLOR.
     */
    private static NativeModuleSettings.Page ping(RenderHudClient hud) {
        LocalHudModule module = LocalHudModule.PING;
        NativeModuleSettings.Option scale = lunarSlider("scale", "scale", .25, 5, .05);
        NativeModuleSettings.Option interval = lunarSlider("updateIntervalSec", "updateIntervalSec", 1, 120, 1);
        NativeModuleSettings.Option mode = lunarChoice("pingMode", "pingMode", enumChoices(LocalHudSettings.class, "pingMode"));
        NativeModuleSettings.Option samples = lunarSlider("averageSamples", "averageSamples", 2, 20, 1);
        NativeModuleSettings.Option spikes = lunarToggle("pingSpikeDetection", "pingSpikeDetection");
        NativeModuleSettings.Option mediumThreshold = lunarSlider("mediumSpikeThreshold", "mediumSpikeThreshold", 1, 200, 1);
        NativeModuleSettings.Option mediumColor = lunarColor("mediumSpikeColor", "mediumSpikeColor");
        NativeModuleSettings.Option largeThreshold = lunarSlider("largeSpikeThreshold", "largeSpikeThreshold", 1, 200, 1);
        NativeModuleSettings.Option largeColor = lunarColor("largeSpikeColor", "largeSpikeColor");
        NativeModuleSettings.Option showMs = lunarToggle("pingShowMs", "pingShowMs");
        NativeModuleSettings.Option showPrefix = lunarToggle("showPingPrefix", "showPingPrefix");
        NativeModuleSettings.Option prefix = lunarText("pingPrefix", "pingPrefix", 10);
        NativeModuleSettings.Option prefixColor = lunarColor("pingPrefixColor", "pingPrefixColor");
        NativeModuleSettings.Option dynamic = lunarToggle("dynamicPingColor", "dynamicPingColor");
        NativeModuleSettings.Option number = lunarColor("pingNumberColor", "pingNumberColor");
        NativeModuleSettings.Option low = lunarColor("lowPingNumberColor", "lowPingNumberColor");
        NativeModuleSettings.Option medium = lunarColor("mediumPingNumberColor", "mediumPingNumberColor");
        NativeModuleSettings.Option high = lunarColor("highPingNumberColor", "highPingNumberColor");
        NativeModuleSettings.Option extreme = lunarColor("extremePingNumberColor", "extremePingNumberColor");
        NativeModuleSettings.Option iconMode = lunarToggle("iconMode", "iconMode");
        NativeModuleSettings.Option iconShadow = lunarToggle("iconShadow", "iconShadow");
        NativeModuleSettings.Option iconColor = lunarColor("pingIconColor", "pingIconColor");
        NativeModuleSettings.Option iconBackground = lunarColor("pingIconBackgroundColor", "pingIconBackgroundColor");
        NativeModuleSettings.Option dynamicIcon = lunarToggle("dynamicIconColor", "dynamicIconColor");
        NativeModuleSettings.Option textShadow = lunarToggle("textShadow", "textShadow");
        NativeModuleSettings.Option background = lunarToggle("background", "background");
        NativeModuleSettings.Option border = lunarToggle("border", "border");
        NativeModuleSettings.Option borderThickness = lunarSlider("borderThickness", "borderThickness", .5, 3, .5);
        NativeModuleSettings.Option brackets = lunarToggle("brackets", "brackets");
        NativeModuleSettings.Option overrideText = lunarToggle("overridePingTextColor", "overridePingTextColor");
        NativeModuleSettings.Option textColor = lunarColor("pingTextColor", "pingTextColor");
        NativeModuleSettings.Option backgroundColor = lunarColor("backgroundColor", "backgroundColor");
        NativeModuleSettings.Option borderColor = lunarColor("borderColor", "borderColor");
        NativeModuleSettings.Option bracketColor = lunarColor("bracketColor", "bracketColor");

        List<NativeModuleSettings.Node> general = List.of(
                new NativeModuleSettings.Item(interval), new NativeModuleSettings.Item(mode),
                new NativeModuleSettings.Item(samples, page -> "AVERAGE".equals(String.valueOf(page.value("pingMode")))),
                new NativeModuleSettings.Group("pingSpikeDetection", spikes.label(), List.of(
                        new NativeModuleSettings.Item(spikes), new NativeModuleSettings.Item(mediumThreshold),
                        new NativeModuleSettings.Item(mediumColor), new NativeModuleSettings.Item(largeThreshold),
                        new NativeModuleSettings.Item(largeColor)), false),
                new NativeModuleSettings.Group("iconMode", iconMode.label(), List.of(
                        new NativeModuleSettings.Item(iconMode), new NativeModuleSettings.Item(iconShadow),
                        new NativeModuleSettings.Item(iconColor, whenFalse("dynamicIconColor")),
                        new NativeModuleSettings.Item(iconBackground), new NativeModuleSettings.Item(dynamicIcon)), false),
                new NativeModuleSettings.Item(textShadow),
                new NativeModuleSettings.Group("background", background.label(), List.of(
                        new NativeModuleSettings.Item(background),
                        new NativeModuleSettings.Group("border", border.label(), List.of(
                                new NativeModuleSettings.Item(border), new NativeModuleSettings.Item(borderThickness)),
                                false)), false),
                new NativeModuleSettings.Item(brackets, whenFalse("background")),
                new NativeModuleSettings.Group("overridePingTextColor", overrideText.label(), List.of(
                        new NativeModuleSettings.Item(overrideText), new NativeModuleSettings.Item(textColor)), false));
        List<NativeModuleSettings.Node> display = List.of(
                new NativeModuleSettings.Item(showMs),
                new NativeModuleSettings.Group("showPingPrefix", showPrefix.label(), List.of(
                        new NativeModuleSettings.Item(showPrefix), new NativeModuleSettings.Item(prefix),
                        new NativeModuleSettings.Item(prefixColor)), false),
                new NativeModuleSettings.Item(dynamic),
                new NativeModuleSettings.Item(number, whenFalse("dynamicPingColor")),
                new NativeModuleSettings.Item(low, whenTrue("dynamicPingColor")),
                new NativeModuleSettings.Item(medium, whenTrue("dynamicPingColor")),
                new NativeModuleSettings.Item(high, whenTrue("dynamicPingColor")),
                new NativeModuleSettings.Item(extreme, whenTrue("dynamicPingColor")));
        List<NativeModuleSettings.Node> colors = List.of(
                new NativeModuleSettings.Item(backgroundColor, whenTrue("background")),
                new NativeModuleSettings.Item(borderColor, whenTrue("border")),
                new NativeModuleSettings.Item(bracketColor, whenTrue("brackets")));
        List<NativeModuleSettings.Option> options = List.of(scale, interval, mode, samples, spikes, mediumThreshold,
                mediumColor, largeThreshold, largeColor, showMs, showPrefix, prefix, prefixColor, dynamic, number,
                low, medium, high, extreme, iconMode, iconShadow, iconColor, iconBackground, dynamicIcon, textShadow,
                background, border, borderThickness, brackets, overrideText, textColor, backgroundColor, borderColor,
                bracketColor);
        List<NativeModuleSettings.Node> nodes = List.of(new NativeModuleSettings.Item(scale),
                category("generalOptions", general), category("displayOptions", display),
                category("colorOptions", colors));
        return reflective(module.id(), module.displayName(), LunarTranslations.translate("features.PING_HUD.details", "description"),
                LocalHudSettings.class, () -> hud.localHudState(module).settings().copy(),
                () -> LocalHudSettings.defaults(module), value -> ((LocalHudSettings) value).normalize(module),
                value -> hud.applyLocalHudAndSave(module, (LocalHudSettings) value), options, nodes, null);
    }

    private static NativeModuleSettings.Page local(RenderHudClient hud, LocalHudModule module) {
        Objects.requireNonNull(module, "module");
        if (module == LocalHudModule.PING) return ping(hud);
        NativeModuleSettings.Option scale = lunarSlider("scale", "scale", .25, 5, .05);
        NativeModuleSettings.Option textShadow = lunarToggle("textShadow", "textShadow");
        NativeModuleSettings.Option brackets = lunarToggle("brackets", "brackets");
        NativeModuleSettings.Option background = lunarToggle("background", "background");
        NativeModuleSettings.Option staticWidth = lunarToggle("staticBackgroundWidth", "staticBackgroundWidth");
        NativeModuleSettings.Option staticHeight = lunarToggle("staticBackgroundHeight", "staticBackgroundHeight");
        NativeModuleSettings.Option backgroundWidth = lunarSlider("backgroundWidth", "backgroundWidth",
                module.minBackgroundWidth(), module.maxBackgroundWidth(), 1);
        NativeModuleSettings.Option backgroundHeight = lunarSlider("backgroundHeight", "backgroundHeight", 10, 22, 1);
        NativeModuleSettings.Option border = lunarToggle("border", "border");
        NativeModuleSettings.Option borderThickness = lunarSlider("borderThickness", "borderThickness", .5, 3, .5);
        NativeModuleSettings.Option textColor = lunarColor("textColor", "textColor");
        NativeModuleSettings.Option bracketColor = lunarColor("bracketColor", "bracketColor");
        NativeModuleSettings.Option backgroundColor = lunarColor("backgroundColor", "backgroundColor");
        NativeModuleSettings.Option borderColor = lunarColor("borderColor", "borderColor");
        boolean staticWidthAvailable = module.staticBackgroundWidthAvailable();

        List<NativeModuleSettings.Option> options = new ArrayList<>(List.of(scale));
        List<NativeModuleSettings.Node> settings = new ArrayList<>();
        List<NativeModuleSettings.Node> colors = new ArrayList<>();
        List<NativeModuleSettings.Node> moduleGeneral = new ArrayList<>();
        Predicate<NativeModuleSettings.Page> textColorVisible = page -> true;
        switch (module) {
            case CPS -> {
                NativeModuleSettings.Option rightClick = lunarToggle("rightClick", "rightClick");
                NativeModuleSettings.Option lineColor = lunarColor("lineColor", "lineColor");
                NativeModuleSettings.Option showText = lunarToggle("showCpsText", "showCPSText");
                NativeModuleSettings.Option reverseText = lunarToggle("reverseText", "reverseText");
                NativeModuleSettings.Option ignoreCancelled = lunarToggle("ignoreCancelledClicks", "ignoreCancelledClicks");
                options.addAll(List.of(rightClick, lineColor, showText, reverseText, ignoreCancelled));
                settings.add(new NativeModuleSettings.Group("rightClick", rightClick.label(), List.of(
                        new NativeModuleSettings.Item(rightClick), new NativeModuleSettings.Item(lineColor)), false));
                settings.add(new NativeModuleSettings.Item(showText));
                settings.add(new NativeModuleSettings.Item(reverseText));
                settings.add(new NativeModuleSettings.Item(ignoreCancelled));
            }
            case REACH_DISPLAY -> {
                NativeModuleSettings.Option reverseOrder = lunarToggle("reverseOrder", "reverseOrder");
                NativeModuleSettings.Option hideZero = lunarToggle("hideZero", "hideZero");
                options.addAll(List.of(reverseOrder, hideZero));
                moduleGeneral.add(new NativeModuleSettings.Item(reverseOrder));
                moduleGeneral.add(new NativeModuleSettings.Item(hideZero));
            }
            case SERVER_ADDRESS -> {
                NativeModuleSettings.Option serverIcon = lunarToggle("serverIcon", "serverIcon");
                options.add(serverIcon);
                settings.add(new NativeModuleSettings.Item(serverIcon));
            }
            case COMBO -> { }
            case CLOCK -> {
                NativeModuleSettings.Option militaryTime = lunarToggle("militaryTime", "militaryTime");
                NativeModuleSettings.Option showAmPm = lunarToggle("showAmPm", "showAmPm");
                options.addAll(List.of(militaryTime, showAmPm));
                settings.add(new NativeModuleSettings.Item(militaryTime));
                settings.add(new NativeModuleSettings.Item(showAmPm, whenFalse("militaryTime")));
            }
            case MEMORY -> {
                NativeModuleSettings.Option displayMode = lunarChoice("memoryDisplayMode", "displayMode",
                        enumChoices(LocalHudSettings.class, "memoryDisplayMode"));
                NativeModuleSettings.Option colorBasedOnUsage = lunarToggle("colorBasedOnUsage", "colorBasedOnUsage");
                NativeModuleSettings.Option low = lunarColor("lowMemoryColor", "lowMemColor");
                NativeModuleSettings.Option medium = lunarColor("mediumMemoryColor", "medMemColor");
                NativeModuleSettings.Option high = lunarColor("highMemoryColor", "highMemColor");
                options.addAll(List.of(displayMode, colorBasedOnUsage, low, medium, high));
                settings.add(new NativeModuleSettings.Item(displayMode));
                colors.add(new NativeModuleSettings.Group("colorBasedOnUsage", colorBasedOnUsage.label(), List.of(
                        new NativeModuleSettings.Item(colorBasedOnUsage), new NativeModuleSettings.Item(low),
                        new NativeModuleSettings.Item(medium), new NativeModuleSettings.Item(high)), false));
                textColorVisible = whenFalse("colorBasedOnUsage");
            }
            case DAY_COUNTER -> {
                NativeModuleSettings.Option useWorldType = lunarToggle("useWorldType", "useWorldType");
                options.add(useWorldType);
                settings.add(new NativeModuleSettings.Item(useWorldType));
            }
            case PLAYTIME -> {
                NativeModuleSettings.Option displayOption = lunarChoice("playtimeDisplayOption", "timeDisplayOption",
                        enumChoices(LocalHudSettings.class, "playtimeDisplayOption").stream()
                                .filter(id -> !id.equals("EASY_DYNAMIC_1") && !id.equals("COMPACT_DYNAMIC"))
                                .toList());
                options.add(displayOption);
                settings.add(new NativeModuleSettings.Item(displayOption));
            }
        }

        List<NativeModuleSettings.Node> backgroundChildren = new ArrayList<>();
        backgroundChildren.add(new NativeModuleSettings.Item(background));
        if (staticWidthAvailable) backgroundChildren.add(new NativeModuleSettings.Item(staticWidth));
        backgroundChildren.add(new NativeModuleSettings.Item(staticHeight, whenTrue("background")));
        if (staticWidthAvailable) backgroundChildren.add(new NativeModuleSettings.Item(backgroundWidth,
                whenTrue("staticBackgroundWidth")));
        backgroundChildren.add(new NativeModuleSettings.Item(backgroundHeight, whenTrue("staticBackgroundHeight")));
        backgroundChildren.add(new NativeModuleSettings.Group("border", border.label(), List.of(
                new NativeModuleSettings.Item(border), new NativeModuleSettings.Item(borderThickness)), false));
        List<NativeModuleSettings.Node> general = new ArrayList<>(moduleGeneral);
        general.addAll(List.of(
                new NativeModuleSettings.Item(textShadow),
                new NativeModuleSettings.Item(brackets, whenFalse("background")),
                new NativeModuleSettings.Group("background", background.label(), backgroundChildren, false)));
        colors.add(new NativeModuleSettings.Item(textColor, textColorVisible));
        colors.add(new NativeModuleSettings.Item(bracketColor, whenTrue("brackets")));
        colors.add(new NativeModuleSettings.Item(backgroundColor, whenTrue("background")));
        colors.add(new NativeModuleSettings.Item(borderColor, whenTrue("border")));

        options.addAll(List.of(textShadow, brackets, background, staticHeight, backgroundHeight, border,
                borderThickness, textColor, bracketColor, backgroundColor, borderColor));
        if (staticWidthAvailable) options.addAll(List.of(staticWidth, backgroundWidth));

        List<NativeModuleSettings.Node> nodes = new ArrayList<>();
        nodes.add(new NativeModuleSettings.Item(scale));
        if (!settings.isEmpty()) nodes.add(category("settings", settings));
        if (module == LocalHudModule.MEMORY) {
            nodes.add(category("colorOptions", colors));
            nodes.add(category("generalOptions", general));
        } else {
            nodes.add(category("generalOptions", general));
            nodes.add(category("colorOptions", colors));
        }
        return reflective(module.id(), module.displayName(), "Configure this local HUD module in the Lunar settings shell.",
                LocalHudSettings.class, () -> hud.localHudState(module).settings().copy(),
                () -> LocalHudSettings.defaults(module), value -> ((LocalHudSettings) value).normalize(module),
                value -> hud.applyLocalHudAndSave(module, (LocalHudSettings) value), options, nodes, null);
    }

    private static NativeModuleSettings.Group category(String lunarName, List<NativeModuleSettings.Node> children) {
        String label = LunarTranslations.translate("settings.labels", lunarName).toUpperCase(Locale.ROOT);
        return new NativeModuleSettings.Group(NativeModuleSettingsLayout.SECTION_PREFIX + lunarName, label,
                List.copyOf(children), false);
    }

    private static String lunarLabel(String lunarId) {
        return LunarTranslations.translate("settings", lunarId);
    }

    private static NativeModuleSettings.Option lunarToggle(String id, String lunarId) {
        return toggle(id, lunarLabel(lunarId));
    }

    private static NativeModuleSettings.Option lunarSlider(String id, String lunarId, double min, double max, double step) {
        return slider(id, lunarLabel(lunarId), min, max, step);
    }

    private static NativeModuleSettings.Option lunarChoice(String id, String lunarId, List<String> choices) {
        return choice(id, lunarLabel(lunarId), choices);
    }

    private static NativeModuleSettings.Option lunarColor(String id, String lunarId) {
        return color(id, lunarLabel(lunarId));
    }

    private static NativeModuleSettings.Option lunarText(String id, String lunarId, int maxLength) {
        return NativeModuleSettings.Option.text(id, lunarLabel(lunarId), maxLength);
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

    private static Predicate<NativeModuleSettings.Page> whenFalse(String id) {
        return page -> !Boolean.TRUE.equals(page.value(id));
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

    /** A source child page shares its owner's identities and persistence, with an independent shell history entry. */
    private static final class ScopedPage implements NativeModuleSettings.Page {
        private final PageAdapter owner;
        private final String id, title;
        private final List<NativeModuleSettings.Node> nodes;
        private final List<NativeModuleSettings.Option> options;

        ScopedPage(PageAdapter owner, String id, String title, List<NativeModuleSettings.Node> nodes) {
            this.owner = owner; this.id = id; this.title = title; this.nodes = List.copyOf(nodes);
            List<NativeModuleSettings.Option> options = new ArrayList<>();
            collectOptions(nodes, options); this.options = List.copyOf(options);
        }
        private static void collectOptions(List<NativeModuleSettings.Node> nodes, List<NativeModuleSettings.Option> options) {
            for (var node : nodes) {
                if (node instanceof NativeModuleSettings.Item item) options.add(item.option());
                else if (node instanceof NativeModuleSettings.Group group) collectOptions(group.children(), options);
            }
        }
        public String id() { return id; }
        public String title() { return title; }
        public String description() { return owner.description(); }
        public List<NativeModuleSettings.Option> options() { return options; }
        public List<NativeModuleSettings.Node> nodes() { return nodes; }
        public boolean structured() { return true; }
        public Object value(String id) { return owner.value(id); }
        public Object defaultValue(String id) { return owner.defaultValue(id); }
        public boolean enabled(String id) { return owner.enabled(id); }
        public boolean canReset(String id) { return owner.canReset(id); }
        public void update(String id, String encoded) { owner.update(id, encoded); }
        public void reset(String id) { owner.reset(id); }
        public void resetAll() { owner.resetOptions(options); }
        public NativeModuleSettings.Page childPage(String actionId) { return owner.childPage(actionId); }
        public void performAction(String id) { owner.performAction(id); }
    }

    /** All source bitmap cells remain editable even in a shell without a dedicated bitmap drawing surface. */
    private static final class CrosshairBitmapPage implements NativeModuleSettings.Page {
        private static final int SIZE = 37;
        private final CrosshairSettings.Type type;
        private final Supplier<CrosshairSettings> current;
        private final Consumer<CrosshairSettings> save;
        private final List<NativeModuleSettings.Option> options;
        private final List<NativeModuleSettings.Node> nodes;

        CrosshairBitmapPage(CrosshairSettings.Type type, Supplier<CrosshairSettings> current, Consumer<CrosshairSettings> save) {
            this.type = type; this.current = current; this.save = save;
            List<NativeModuleSettings.Option> options = new ArrayList<>();
            List<NativeModuleSettings.Node> nodes = new ArrayList<>();
            for (int y = 0; y < SIZE; y++) {
                List<NativeModuleSettings.Node> row = new ArrayList<>();
                for (int x = 0; x < SIZE; x++) {
                    var option = NativeModuleSettings.Option.toggle("pixel:" + x + ":" + y,
                            "Pixel (" + (x + 1) + ", " + (y + 1) + ")");
                    options.add(option); row.add(new NativeModuleSettings.Item(option));
                }
                nodes.add(new NativeModuleSettings.Group("row:" + y, "Row " + (y + 1), row, false));
            }
            this.options = List.copyOf(options); this.nodes = List.copyOf(nodes);
        }
        public String id() { return "crosshair:" + type.name() + ":bitmap"; }
        public String title() { return "Custom crosshair"; }
        public String description() { return "Edit the 37 × 37 custom crosshair bitmap."; }
        public List<NativeModuleSettings.Option> options() { return options; }
        public List<NativeModuleSettings.Node> nodes() { return nodes; }
        public boolean structured() { return true; }
        public Object value(String id) { return current.get().child(type).customBitmap[index(id)]; }
        public Object defaultValue(String id) { index(id); return false; }
        public void update(String id, String encoded) {
            if (!encoded.equals("true") && !encoded.equals("false")) throw new IllegalArgumentException("A boolean value is required");
            int index = index(id);
            CrosshairSettings next = current.get().copy();
            next.child(type).customBitmap[index] = Boolean.parseBoolean(encoded); save.accept(next);
        }
        public void reset(String id) { update(id, "false"); }
        public void resetAll() {
            CrosshairSettings next = current.get().copy(); Arrays.fill(next.child(type).customBitmap, false); save.accept(next);
        }
        private static int index(String id) {
            String[] parts = id.split(":", -1);
            if (parts.length != 3 || !parts[0].equals("pixel")) throw new IllegalArgumentException("Unknown bitmap cell: " + id);
            int x = Integer.parseInt(parts[1]), y = Integer.parseInt(parts[2]);
            if (x < 0 || y < 0 || x >= SIZE || y >= SIZE) throw new IllegalArgumentException("Unknown bitmap cell: " + id);
            return y * SIZE + x;
        }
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
        private final Map<String, Supplier<NativeModuleSettings.Page>> children = new LinkedHashMap<>();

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
        @Override public boolean structured() { return nodes != null; }

        @Override public Object value(String id) { return field(current.get(), id); }
        @Override public Object defaultValue(String id) { return field(defaults.get(), id); }

        private NativeModuleSettings.Option option(String id) {
            return options.stream().filter(option -> option.id().equals(id)).findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Unknown setting: " + id));
        }

        @Override public void update(String id, String encoded) {
            NativeModuleSettings.Option option = option(id);
            String normalized = NativeSettingsValues.normalize(option, encoded);
            Object next = copy(current.get());
            set(next, id, normalized, option.kind() == NativeModuleSettings.Kind.COLOR);
            commit(next);
        }

        @Override public void reset(String id) {
            option(id);
            Object next = copy(current.get());
            Object value = field(defaults.get(), id);
            set(next, id, encode(value), false);
            commit(next);
        }

        private void resetOptions(List<NativeModuleSettings.Option> options) {
            Object next = copy(current.get()), defaults = this.defaults.get();
            for (var option : options) {
                if (leaf(option.id()).equals("enabled") || option.id().equals("normalEnabled")) continue;
                set(next, option.id(), encode(field(defaults, option.id())), false);
            }
            commit(next);
        }

        /** The module on/off state belongs to the mods GUI, so a settings reset keeps it. */
        @Override public void resetAll() {
            Object next = copy(defaults.get());
            try {
                Field enabled = type.getField("enabled");
                enabled.set(next, enabled.get(current.get()));
            } catch (NoSuchFieldException ignored) {
            } catch (IllegalAccessException failure) {
                throw new IllegalStateException("Cannot keep enabled state of " + type.getName(), failure);
            }
            if (next instanceof CrosshairSettings crosshair && current.get() instanceof CrosshairSettings before) {
                crosshair.normalEnabled = before.normalEnabled;
                crosshair.friendly.enabled = before.friendly.enabled;
                crosshair.enemy.enabled = before.enemy.enabled;
            }
            commit(next);
        }

        @Override public void performAction(String id) {
            if (action == null) throw new UnsupportedOperationException(id);
            action.accept(id);
        }

        @Override public NativeModuleSettings.Page childPage(String actionId) {
            Supplier<NativeModuleSettings.Page> child = children.get(actionId);
            return child == null ? null : child.get();
        }

        private void commit(Object next) {
            normalize.accept(next);
            save.accept(next);
        }

        private Object copy(Object source) {
            try {
                var method = type.getMethod("copy");
                return method.invoke(source);
            } catch (NoSuchMethodException missingCopyMethod) {
                try {
                    Object target = type.getConstructor().newInstance();
                    for (Field field : type.getFields()) {
                        if (Modifier.isStatic(field.getModifiers()) || Modifier.isFinal(field.getModifiers())) continue;
                        Class<?> fieldType = field.getType();
                        if (!fieldType.isPrimitive() && !fieldType.isEnum() && fieldType != String.class)
                            throw new IllegalStateException("Mutable setting needs an explicit copy method: " + field);
                        field.set(target, field.get(source));
                    }
                    return target;
                } catch (ReflectiveOperationException failure) {
                    throw new IllegalStateException("Cannot copy settings " + type.getName(), failure);
                }
            } catch (InvocationTargetException failure) {
                Throwable cause = failure.getCause();
                if (cause instanceof RuntimeException runtime) throw runtime;
                if (cause instanceof Error error) throw error;
                throw new IllegalStateException("Cannot copy settings " + type.getName(), cause);
            } catch (IllegalAccessException failure) {
                throw new IllegalStateException("Cannot copy settings " + type.getName(), failure);
            }
        }

        /** {@code FAMILY.field} ids address one Hitbox entity-family block, {@code TYPE.field} one crosshair child. */
        private static Object owner(Object root, String id) {
            int dot = id.indexOf('.');
            if (dot < 0) return root;
            if (root instanceof HitboxSettings hitbox) {
                return hitbox.family(HitboxEntityFamily.valueOf(id.substring(0, dot)));
            }
            if (root instanceof CrosshairSettings crosshair) {
                return crosshair.child(CrosshairSettings.Type.valueOf(id.substring(0, dot)));
            }
            throw new IllegalArgumentException("Unknown setting: " + id);
        }

        private static String leaf(String id) {
            return id.substring(id.indexOf('.') + 1);
        }

        private static Object field(Object source, String id) {
            try {
                Object owner = owner(source, id);
                return owner.getClass().getField(leaf(id)).get(owner);
            }
            catch (ReflectiveOperationException failure) { throw new IllegalArgumentException("Unknown setting: " + id, failure); }
        }

        private static void set(Object root, String id, String encoded, boolean color) {
            try {
                Object target = owner(root, id);
                Field field = target.getClass().getField(leaf(id));
                Class<?> type = field.getType();
                Object value;
                if (type == boolean.class) {
                    if (!encoded.equalsIgnoreCase("true") && !encoded.equalsIgnoreCase("false"))
                        throw new IllegalArgumentException("Invalid boolean");
                    value = Boolean.parseBoolean(encoded);
                }
                else if (type == int.class && color) value = NativeSettingsValues.color(field.getInt(target), encoded);
                else if (type == int.class) value = NativeSettingsValues.integer(encoded);
                else if (type == float.class) value = finite(Float.parseFloat(encoded));
                else if (type == double.class) value = finite(Double.parseDouble(encoded));
                else if (type.isEnum()) value = enumValue(type, encoded);
                else if (type == String.class) value = encoded;
                else throw new IllegalArgumentException("Unsupported setting type: " + type.getName());
                field.set(target, value);
            } catch (ReflectiveOperationException | NumberFormatException failure) {
                throw new IllegalArgumentException("Invalid value for " + id, failure);
            }
        }

        private static float finite(float value) {
            if (!Float.isFinite(value)) throw new IllegalArgumentException("Non-finite float");
            return value;
        }

        private static double finite(double value) {
            if (!Double.isFinite(value)) throw new IllegalArgumentException("Non-finite double");
            return value;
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
