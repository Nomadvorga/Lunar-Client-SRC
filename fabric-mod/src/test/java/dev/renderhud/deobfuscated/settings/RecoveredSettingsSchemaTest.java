package dev.renderhud.deobfuscated.settings;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.renderhud.menu.NativeModuleSettings;

import java.util.List;

/** Minecraft-independent checks for recovered settings metadata and codec path behavior. */
public final class RecoveredSettingsSchemaTest {
    private static int assertions;

    public static void main(String[] args) {
        sourceRanges();
        sparseDefaults();
        sparseCollectionDefaults();
        dynamicVisibility();
        painterOwnersAndSourceOrder();
        escapedItemVisibility();
        escapedCodecPaths();
        scopedReset();
        System.out.println("RecoveredSettingsSchemaTest: " + assertions + " assertions passed");
    }

    private static void sparseCollectionDefaults() {
        JsonObject actions = RecoveredSettingsSchema.materialize("auto-text-actions", new JsonObject(),
                JsonParser.parseString("{\"actions\":[{}, {\"active\":false,\"triggerKey\":\"true\"}]}").getAsJsonObject());
        var rows = actions.getAsJsonArray("actions");
        check(rows.get(0).getAsJsonObject().size() == 11 && rows.get(0).getAsJsonObject().get("active").getAsBoolean(),
                "empty action rows receive every recovered source field");
        check(!rows.get(1).getAsJsonObject().get("active").getAsBoolean()
                        && rows.get(1).getAsJsonObject().get("triggerKey").getAsString().equals("true"),
                "collection materialization preserves explicit booleans and string contents");
        JsonObject hotkeys = RecoveredSettingsSchema.materialize("auto-text-hotkey", new JsonObject(),
                JsonParser.parseString("{\"options\":{\"4hotkey\":{\"4hotkey\":{\"value\":\"KEY_A\",\"shift\":true}}}}").getAsJsonObject());
        check(RecoveredSettingsCodec.get(hotkeys, "options.4hotkey.value").getAsString().equals("/Command")
                        && RecoveredSettingsCodec.get(hotkeys, "options.4hotkey.4hotkey.shift").getAsBoolean()
                        && !RecoveredSettingsCodec.get(hotkeys, "options.4hotkey.4hotkey.alt").getAsBoolean(),
                "sparse additional hotkeys materialize nested binding defaults without losing modifiers");
        check(hotkeys.getAsJsonObject("options").has("1hotkey") && hotkeys.getAsJsonObject("options").has("3hotkey"),
                "minimum hotkey rows remain available even when absent from the save");
        check(RecoveredSettingsSchema.sourceDefault("item-customizer", "CUSTOM_DROPPED_ITEMS.options.diamondScale").getAsInt() == 2,
                "default-valued dynamic dropped scales remain individually resettable");
    }

    private static void escapedItemVisibility() {
        String prefix = "CUSTOM_HELD_ITEMS.individualConfigs.example:literal%2Edot%25key";
        var page = new StubPage(List.of(
                NativeModuleSettings.Option.toggle(prefix + ".enabled", "Enabled"),
                NativeModuleSettings.Option.toggle(prefix + ".splitHands", "Split hands"),
                NativeModuleSettings.Option.toggle(prefix + ".leftHand.leftHand", "Left hand"),
                NativeModuleSettings.Option.number(prefix + ".rightHand.x", "Right position"),
                NativeModuleSettings.Option.number(prefix + ".leftHand.x", "Left position")));
        page.values.put(prefix + ".enabled", true);
        page.values.put(prefix + ".splitHands", false);
        check(RecoveredSettingsSchema.visible("item-customizer", prefix + ".rightHand.x", page)
                        && !RecoveredSettingsSchema.visible("item-customizer", prefix + ".leftHand.x", page),
                "literal dots and percent signs in item IDs retain correct unsplit-hand visibility");
        page.values.put(prefix + ".splitHands", true);
        page.values.put(prefix + ".leftHand.leftHand", false);
        check(RecoveredSettingsSchema.visible("item-customizer", prefix + ".leftHand.leftHand", page)
                        && !RecoveredSettingsSchema.visible("item-customizer", prefix + ".leftHand.x", page),
                "disabled split hands retain their toggle while hiding transform controls");
        page.values.put(prefix + ".leftHand.leftHand", true);
        check(RecoveredSettingsSchema.visible("item-customizer", prefix + ".leftHand.x", page),
                "enabling a split hand reveals its transforms");
        page.values.put(prefix + ".enabled", false);
        check(!RecoveredSettingsSchema.visible("item-customizer", prefix + ".splitHands", page),
                "disabled item configurations hide their dependent settings");
    }

    private static void sparseDefaults() {
        JsonObject fov = RecoveredSettingsSchema.materialize("fov",
                JsonParser.parseString("{\"enabled\":false}").getAsJsonObject(),
                JsonParser.parseString("{\"aimingMin\":-8}").getAsJsonObject());
        check(fov.get("defaultFov").getAsInt() == 70 && fov.get("aimingMax").getAsInt() == 10,
                "sparse FOV codec receives source defaults for omitted controls");
        check(!fov.get("staticFOV").getAsBoolean() && fov.get("dynamicBow").getAsBoolean(),
                "sparse FOV codec receives source toggle defaults");
        check(fov.get("aimingMin").getAsInt() == -8, "sparse merge preserves the live non-default FOV option");

        JsonObject fog = RecoveredSettingsSchema.materialize("fog",
                JsonParser.parseString("{}").getAsJsonObject(), JsonParser.parseString("{}").getAsJsonObject());
        check(fog.get("waterFogDensity").getAsInt() == 1, "sparse fog codec materializes density defaults");
        check(fog.getAsJsonObject("renderDistanceFogColor").get("value").getAsInt() == 12_638_463,
                "sparse fog codec materializes its source ARGB default");

        JsonObject weather = RecoveredSettingsSchema.materialize("weather-changer",
                JsonParser.parseString("{}").getAsJsonObject(), JsonParser.parseString("{\"weatherMode\":\"snow\"}").getAsJsonObject());
        check(weather.get("weatherMode").getAsString().equals("snow")
                && weather.get("lightningRadiusXZ").getAsInt() == 128,
                "weather materialization fills missing defaults without replacing live values");
        check(weather.getAsJsonObject("rainColor").get("value").getAsInt() == -1,
                "weather color uses its source default");
    }

    private static void sourceRanges() {
        var adjustment = RecoveredSettingsSchema.range("fov", "aimingModifier");
        check(adjustment.defaults() == 1 && adjustment.min() == 0 && adjustment.max() == 5
                && adjustment.step() == .5 && !adjustment.integral(), "FOV range comes from source slider metadata");
        check(adjustment.normalize("2.24").equals("2"), "discrete float step follows the recovered half-step rounding");
        check(adjustment.normalize("2.26").equals("2.5"), "discrete float step rounds to the next half step");

        var fog = RecoveredSettingsSchema.range("fog", "waterFogDensity");
        check(fog.step() == 0 && fog.normalize("0.765").equals("0.765"),
                "continuous fog range retains arbitrary in-range precision");
        check(fog.normalize("3").equals("1.8"), "fog values clamp to source bounds");

        var integer = RecoveredSettingsSchema.range("hitbox", "maxDistance");
        check(integer.integral() && integer.normalize("3.7").equals("4"), "integer setting rounds as its source owner does");
        var glass = RecoveredSettingsSchema.range("overlay-mod", "clearGlassTransparency");
        check(glass.defaults() == 0 && glass.min() == 0 && glass.max() == 1,
                "overlay opacity uses the exact source constructor bounds");
        check(RecoveredSettingsSchema.range("item-customizer", "CUSTOM_DROPPED_ITEMS.options.diamondScale").step() == .5,
                "dynamic dropped-item scale uses the recovered half-step range");
        var width = RecoveredSettingsSchema.range("hitbox", "hitboxPlayerLineWidth");
        check(width.min() == 1 && width.max() == 5 && width.step() == 0 && width.normalize("2.375").equals("2.375"),
                "hitbox widths follow the source's continuous range without losing precision");
        check(new RecoveredSettingsSchema.Range(1, 0, 5, .1, false).normalize("2.34").equals("2.3"),
                "decimal steps do not leak binary rounding digits into the owner codec");
        for (String module : List.of("coordinates", "direction-hud", "fps", "memory", "day-counter", "playtime",
                "combo", "reach-display", "armor-status", "audio-subtitles", "clock", "cps", "momentum", "ping",
                "server-address", "potion-effects", "saturation", "totem-counter", "horse-stats", "stopwatch",
                "item-counter", "pack-display", "waila", "radio", "pvp-info-melee", "hypixel-bedwars-stats")) {
            for (String path : List.of("borderThickness", "hud.borderThickness", "children.X.borderThickness")) {
                var border = RecoveredSettingsSchema.range(module, path);
                check(border != null && border.min() == .5 && border.max() == 3
                                && border.normalize("0").equals("0.5") && border.normalize("99").equals("3")
                                && border.normalize("1.375").equals("1.375"),
                        module + ":" + path + " clamps to the common continuous source border range");
            }
        }
        check(RecoveredSettingsSchema.range("minimap", "options.borderThickness").min() == 1
                        && RecoveredSettingsSchema.range("minimap", "options.borderThickness").max() == 5
                        && RecoveredSettingsSchema.range("keystrokes", "owner.borderThickness").defaults() == 1,
                "specialized border owners retain their own bounds and defaults");
        check(RecoveredSettingsSchema.range("coordinates", "placement.scale").normalize("0").equals("0.25")
                        && RecoveredSettingsSchema.range("coordinates", "children.X.placement.scale").normalize("99").equals("5"),
                "Coordinates root and child placement scale use the range enforced by its renderer");
        check(RecoveredSettingsSchema.range("coordinates", "placement.x") == null,
                "signed placement offsets have no fabricated zero-to-zero range");
    }

    private static void painterOwnersAndSourceOrder() {
        for (String module : List.of("waila", "minimap", "item-tracker")) {
            check(!RecoveredSettingsSchema.userOption(module, "hud.backgroundColor")
                            && !RecoveredSettingsSchema.userOption(module, "hud.borderThickness")
                            && !RecoveredSettingsSchema.userOption(module, "hud.textShadow"),
                    module + " omits mover style fields that its painter never reads");
            check(RecoveredSettingsSchema.userOption(module, "hud.scale")
                            && RecoveredSettingsSchema.userOption(module, "options.textShadow"),
                    module + " retains placement and source painter controls");
        }
        check(!RecoveredSettingsSchema.userOption("pvp-info-melee", "position.textColor")
                        && RecoveredSettingsSchema.userOption("pvp-info-melee", "display.headingColor")
                        && RecoveredSettingsSchema.userOption("pvp-info-melee", "position.enabled"),
                "PvP children expose their display owner and active placement toggle");
        check(!RecoveredSettingsSchema.userOption("pvp-info-health", "display.hitAccuracy")
                        && RecoveredSettingsSchema.userOption("pvp-info-health", "display.lostHealth")
                        && !RecoveredSettingsSchema.userOption("hypixel-bedwars-stats", "position.width"),
                "composite children omit unrelated metrics and computed dimensions");
        check(!RecoveredSettingsSchema.userOption("pack-display", "hud.textColor")
                        && RecoveredSettingsSchema.userOption("pack-display", "textColor")
                        && RecoveredSettingsSchema.userOption("pack-display", "hud.borderColor"),
                "pack title color has one source-facing control while active decoration stays editable");
        for (String key : List.of("textColor", "textAlignment", "staticBackgroundWidth", "staticBackgroundHeight", "backgroundWidth"))
            check(!RecoveredSettingsSchema.userOption("pack-display", "hud." + key),
                    "Pack Display omits the proven unused HUD field " + key);
        for (String key : List.of("enabled", "x", "y", "anchor", "scale", "brackets", "bracketColor", "textShadow",
                "background", "backgroundHeight", "backgroundColor", "border", "borderColor", "borderThickness"))
            check(RecoveredSettingsSchema.userOption("pack-display", "hud." + key),
                    "Pack Display retains the source painter's active HUD control " + key);
        for (String key : List.of("packIcon", "packDescription", "packExtension", "packOrder", "titleReplacement", "textColor",
                "descriptionReplacement", "descriptionReplacementColor", "moveTitleDown", "keepBold", "keepItalic",
                "keepUnderline", "keepStrikethrough", "keepObfuscated"))
            check(RecoveredSettingsSchema.userOption("pack-display", key),
                    "Pack Display retains the source module's own control " + key);
        check(!RecoveredSettingsSchema.userOption("clock", "hud.backgroundOverride")
                        && !RecoveredSettingsSchema.userOption("clock", "hud.positionGridFactor"),
                "runtime HUD policies are not published as user preferences");
        check(!RecoveredSettingsSchema.userOption("radio", "hud.textShadow")
                        && RecoveredSettingsSchema.userOption("radio", "hud.borderThickness")
                        && RecoveredSettingsSchema.userOption("radio", "colors.songNameTextColor"),
                "radio exposes the actual decoration and source text colors without its unused generic text controls");
        for (String module : List.of("day-counter", "playtime", "memory", "server-address")) {
            check(!RecoveredSettingsSchema.userOption(module, "hud.staticBackgroundWidth")
                            && !RecoveredSettingsSchema.userOption(module, "hud.backgroundWidth")
                            && RecoveredSettingsSchema.userOption(module, "hud.staticBackgroundHeight"),
                    module + " omits the fixed width policy's inactive controls and keeps active height controls");
        }
        check(!RecoveredSettingsSchema.userOption("saturation", "numberHud.brackets")
                        && !RecoveredSettingsSchema.userOption("saturation", "numberHud.bracketColor")
                        && RecoveredSettingsSchema.userOption("saturation", "numberHud.textColor"),
                "Saturation's forced-off brackets do not publish dead style controls");
        check(!RecoveredSettingsSchema.userOption("coordinates", "children.X.staticBackgroundWidth")
                        && !RecoveredSettingsSchema.userOption("coordinates", "children.X.backgroundHeight")
                        && RecoveredSettingsSchema.userOption("coordinates", "children.X.borderThickness"),
                "Coordinates children omit static dimensions ignored by their painters while keeping active decoration");
        for (String child : List.of("W", "A", "S", "D", "SPACE", "MOUSE1", "MOUSE2"))
            for (String key : List.of("customKey", "customText"))
                check(!RecoveredSettingsSchema.userOption("keystrokes", "children." + child + "." + key),
                        "Built-in key " + child + " does not publish its unused " + key);
        check(RecoveredSettingsSchema.userOption("keystrokes", "children.CUSTOM_1.customKey")
                        && RecoveredSettingsSchema.userOption("keystrokes", "children.CUSTOM_1.customText"),
                "Custom children retain their actual binding and label controls");
        var nodes = RecoveredSettingsSchema.nodes("block-outline", List.of(
                NativeModuleSettings.Option.color("blockOutlineColor%2Echroma", "Chroma"),
                NativeModuleSettings.Option.number("blockOutlineWidth", "Width"),
                NativeModuleSettings.Option.toggle("blockOutline", "Outline"),
                NativeModuleSettings.Option.color("blockOutlineColor", "Color")), key -> key);
        var section = (NativeModuleSettings.Group) nodes.getFirst();
        check(section.children().stream().map(NativeModuleSettings.Node::id).toList().equals(List.of(
                        "blockOutline", "blockOutlineWidth", "blockOutlineColor%2Echroma", "blockOutlineColor")),
                "source category order wins over alphabetically serialized property order and keeps color-family order stable");
        var hitbox = new StubPage(List.of(NativeModuleSettings.Option.toggle("hitboxPlayerShow", "Show")));
        check(!RecoveredSettingsSchema.visible("hitbox", "hitboxPlayerLineColor%2Echroma", hitbox),
                "flat color-family controls follow the source family visibility gate");
        hitbox.values.put("hitboxPlayerShow", true);
        check(RecoveredSettingsSchema.visible("hitbox", "hitboxPlayerLineWidth", hitbox),
                "enabling a hitbox family reveals its actual width control");
    }

    private static void dynamicVisibility() {
        var page = new StubPage(List.of(
                NativeModuleSettings.Option.toggle("staticFOV", "Static FOV"),
                NativeModuleSettings.Option.toggle("dynamicBow", "Bow adjustment"),
                NativeModuleSettings.Option.number("aimingMin", "Minimum")));
        page.values.put("staticFOV", true);
        page.values.put("dynamicBow", true);
        check(!RecoveredSettingsSchema.visible("fov", "aimingMin", page), "static FOV hides dynamic controls");
        page.values.put("staticFOV", false);
        check(RecoveredSettingsSchema.visible("fov", "aimingMin", page), "enabled bow option reveals its controls");
        page.values.put("dynamicBow", false);
        check(!RecoveredSettingsSchema.visible("fov", "aimingMin", page), "disabled bow option hides its controls");

        var overlay = new StubPage(List.of(
                NativeModuleSettings.Option.toggle("clearGlass", "Clear glass"),
                NativeModuleSettings.Option.toggle("clearGlassOutline", "Outline"),
                NativeModuleSettings.Option.toggle("oreOutlines", "Ore outlines")));
        check(!RecoveredSettingsSchema.visible("overlay-mod", "clearGlassTransparency", overlay),
                "clear-glass controls follow their parent toggle");
        check(RecoveredSettingsSchema.visible("overlay-mod", "oreOutlines", overlay),
                "an inactive parent toggle remains visible so it can be enabled");
        overlay.values.put("clearGlass", true);
        overlay.values.put("clearGlassOutline", true);
        check(RecoveredSettingsSchema.visible("overlay-mod", "clearGlassTransparency", overlay)
                        && RecoveredSettingsSchema.visible("overlay-mod", "clearGlassOutlineThickness", overlay),
                "enabled overlay parent options reveal their nested settings");

        var keys = new StubPage(List.of(NativeModuleSettings.Option.choice(
                "owner.keystrokesMode", "Mode", List.of("GROUPED", "INDIVIDUAL"))));
        keys.values.put("owner.keystrokesMode", "GROUPED");
        check(RecoveredSettingsSchema.visible("keystrokes", "owner.borderThickness", keys)
                        && !RecoveredSettingsSchema.visible("keystrokes", "children.W.options.borderThickness", keys)
                        && RecoveredSettingsSchema.visible("keystrokes", "children.W.options.showCps", keys),
                "grouped Keystrokes uses parent decoration while retaining each active movement CPS option");
        check(!RecoveredSettingsSchema.visible("keystrokes", "children.MOUSE1.options.showCps", keys)
                        && !RecoveredSettingsSchema.visible("keystrokes", "children.CUSTOM_1.options.showCps", keys),
                "grouped Keystrokes omits mouse CPS overridden by the parent and custom children it does not draw");
        keys.values.put("owner.keystrokesMode", "INDIVIDUAL");
        check(!RecoveredSettingsSchema.visible("keystrokes", "owner.borderThickness", keys)
                        && RecoveredSettingsSchema.visible("keystrokes", "children.W.options.borderThickness", keys)
                        && RecoveredSettingsSchema.visible("keystrokes", "owner.spacebarThickness", keys),
                "individual Keystrokes uses child decoration and its shared active spacebar thickness");

        var particle = new StubPage(List.of(NativeModuleSettings.Option.toggle(
                "PARTICLE_CHANGER_FIRE_CHILD%2EoverlayColor", "Overlay")));
        check(!RecoveredSettingsSchema.visible("particle-changer", "PARTICLE_CHANGER_FIRE_CHILD%2EcolorMode", particle),
                "flattened property keys use the source overlay visibility gate");
        particle.values.put("PARTICLE_CHANGER_FIRE_CHILD%2EoverlayColor", true);
        check(RecoveredSettingsSchema.visible("particle-changer", "PARTICLE_CHANGER_FIRE_CHILD%2EcolorMode", particle),
                "decoded flattened visibility references resolve the same live option");
    }

    private static void escapedCodecPaths() {
        String key = "literal.dot%key";
        String encoded = RecoveredSettingsCodec.escape(key);
        check(RecoveredSettingsCodec.unescape(encoded).equals(key), "escaping round-trips literal dots and percent signs");

        JsonObject root = JsonParser.parseString("{\"literal.dot%key\":1,\"nested\":{\"values\":[4,5]}}").getAsJsonObject();
        check(RecoveredSettingsCodec.get(root, encoded).getAsInt() == 1, "escaped path selects a dotted object key");
        RecoveredSettingsCodec.put(root, encoded, new com.google.gson.JsonPrimitive(2));
        check(root.get("literal.dot%key").getAsInt() == 2 && root.size() == 2,
                "escaped update preserves sibling keys");
        RecoveredSettingsCodec.put(root, "nested.values.1", new com.google.gson.JsonPrimitive(9));
        check(RecoveredSettingsCodec.get(root, "nested.values.1").getAsInt() == 9,
                "codec paths can update array elements");
    }

    private static void scopedReset() {
        JsonObject currentFlat = JsonParser.parseString("{\"color.hex\":\"aa\",\"color.chroma\":true,\"other.hex\":\"bb\"}").getAsJsonObject();
        JsonObject defaultFlat = JsonParser.parseString("{\"color.hex\":\"11\",\"color.chroma\":false,\"other.hex\":\"22\"}").getAsJsonObject();
        JsonObject flat = RecoveredSettingsCodec.resetScope(currentFlat, defaultFlat, "color");
        check(flat.get("color.hex").getAsString().equals("11") && !flat.get("color.chroma").getAsBoolean(),
                "reset restores every flattened property in the selected child");
        check(flat.get("other.hex").getAsString().equals("bb"), "flattened child reset leaves siblings unchanged");

        JsonObject currentNested = JsonParser.parseString("{\"root\":{\"left\":{\"value\":8},\"right\":{\"value\":9}}}").getAsJsonObject();
        JsonObject defaultNested = JsonParser.parseString("{\"root\":{\"left\":{\"value\":1},\"right\":{\"value\":2}}}").getAsJsonObject();
        JsonObject nested = RecoveredSettingsCodec.resetScope(currentNested, defaultNested, "root.left");
        check(RecoveredSettingsCodec.get(nested, "root.left.value").getAsInt() == 1,
                "nested reset restores the selected object");
        check(RecoveredSettingsCodec.get(nested, "root.right.value").getAsInt() == 9,
                "nested reset preserves adjacent object state");

        JsonObject mixedCurrent = JsonParser.parseString("{\"root\":{\"left\":{\"value\":8}},\"root.left.literal\":9}").getAsJsonObject();
        JsonObject mixedDefaults = JsonParser.parseString("{\"root\":{\"left\":{\"value\":1}},\"root.left.literal\":2}").getAsJsonObject();
        JsonObject mixed = RecoveredSettingsCodec.resetScope(mixedCurrent, mixedDefaults, "root.left");
        check(RecoveredSettingsCodec.get(mixed, "root.left.value").getAsInt() == 1
                        && mixed.get("root.left.literal").getAsInt() == 9,
                "a real nested child takes precedence over an unrelated flattened prefix");
    }

    private static final class StubPage implements NativeModuleSettings.Page {
        private final List<NativeModuleSettings.Option> options;
        private final java.util.Map<String, Object> values = new java.util.HashMap<>();
        StubPage(List<NativeModuleSettings.Option> options) { this.options = options; }
        public String id() { return "test"; }
        public String title() { return "Test"; }
        public String description() { return ""; }
        public List<NativeModuleSettings.Option> options() { return options; }
        public Object value(String id) { return values.get(id); }
        public Object defaultValue(String id) { return null; }
        public void update(String id, String encoded) { }
        public void reset(String id) { }
        public void resetAll() { }
    }

    private static void check(boolean condition, String message) {
        assertions++;
        if (!condition) throw new AssertionError(message);
    }
}
