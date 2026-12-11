package dev.renderhud.deobfuscated.navigation;

import com.google.gson.JsonObject;
import dev.lunarmodules.core.HudColor;
import dev.lunarmodules.modules.waila.Waila;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableSettings;
import dev.renderhud.menu.NativeModuleSettings;

import java.lang.reflect.Constructor;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/** Real bridge codec, settings page and portable painter; no client, disk or native rendering. */
public final class WailaBridgeSettingsTest {
    private static final List<String> COLORS = List.of("blockCoordsColor", "correctToolColor", "breakTimeColor",
            "lightLevelColor", "backgroundColor", "textColor", "borderColor");
    private static final int[] SAVED = {0xff123456, 0xff456789, 0xff789abc, 0xffabcdef, 0x80112233, 0xff224466, 0xc0778899};
    private static final int[] CONTRAST = {0xffedcba9, 0xffba9876, 0xff876543, 0xff543210, 0xe0eeddcc, 0xffddbb99, 0xa0887766};
    private static int assertions;

    public static void main(String[] args) throws Exception {
        WailaBridge bridge = bridge();
        JsonObject defaults = bridge.save();
        for (int i = 0; i < COLORS.size(); i++) {
            int expected = COLORS.get(i).equals("backgroundColor") ? Integer.MIN_VALUE
                    : COLORS.get(i).equals("borderColor") ? -1627389952 : -1;
            check(defaults.getAsJsonObject("options").get(COLORS.get(i)).getAsInt() == expected,
                    COLORS.get(i) + " is captured with its source default");
        }
        var page = page(bridge, defaults);
        for (String key : COLORS) check(page.options().stream().filter(option -> option.id().equals("options." + key)
                        && option.kind() == NativeModuleSettings.Kind.COLOR).count() == 1,
                key + " has one editable painter-owned color binding");
        check(page.options().stream().filter(option -> option.id().equals("hud.anchor")).findFirst().orElseThrow()
                        .choices().contains("TOP_CENTER"), "adding codec colors preserves reflected placement enum choices");
        for (int i = 0; i < COLORS.size(); i++) page.update("options." + COLORS.get(i), String.format("%08X", SAVED[i]));
        page.update("options.showBreakTime", "true");
        page.update("options.showLightLevel", "true");
        page.update("options.border", "true");
        bridge.enabled(true);
        JsonObject saved = bridge.save();
        for (int i = 0; i < COLORS.size(); i++) page.update("options." + COLORS.get(i), String.format("%08X", CONTRAST[i]));
        verifyPainter(bridge, CONTRAST);
        bridge.load(saved);
        check(bridge.save().equals(saved), "save -> contrasting edits -> load restores the complete bridge document");
        verifyPainter(bridge, SAVED);
        WailaBridge fresh = bridge();
        fresh.load(saved);
        verifyPainter(fresh, SAVED);

        page.tick();
        page.value("options.textColor");
        bridge.owner.settings.textColor = HudColor.constant(0xff113355);
        page.update("options.textColor", "{\"opacity\":0.5}");
        check(bridge.owner.settings.textColor.at(0) == 0x80113355,
                "component color edits sample the current renderer owner before the next settings tick");
        page.reset("options.textColor");
        check(bridge.owner.settings.textColor.at(0) == -1 && bridge.owner.settings.blockCoordsColor.at(0) == SAVED[0],
                "single-color reset restores its source default without resetting adjacent painter colors");
        page.resetAll();
        JsonObject reset = bridge.save();
        for (String key : COLORS) check(reset.getAsJsonObject("options").get(key).equals(defaults.getAsJsonObject("options").get(key)),
                "full reset restores " + key + " through the real bridge codec");
        check(bridge.enabled(), "full settings reset preserves the module's live enablement");

        JsonObject oldFile = defaults.deepCopy();
        COLORS.forEach(key -> oldFile.getAsJsonObject("options").remove(key));
        WailaBridge legacy = bridge();
        legacy.load(oldFile);
        check(legacy.save().equals(defaults), "files written before functional-color persistence keep all seven constructed defaults");
        JsonObject unsigned = saved.deepCopy();
        unsigned.getAsJsonObject("options").addProperty("textColor", 0xff224466L);
        bridge.load(unsigned);
        check(bridge.owner.settings.textColor.at(0) == SAVED[5], "unsigned packed ARGB reload preserves every bit");
        JsonObject invalid = saved.deepCopy();
        invalid.getAsJsonObject("options").addProperty("borderColor", 0x1_0000_0000L);
        JsonObject before = bridge.save();
        boolean rejected = false;
        try { bridge.load(invalid); } catch (IllegalArgumentException expected) { rejected = true; }
        check(rejected && bridge.save().equals(before), "overflowing packed color is rejected before any owner field changes");
        System.out.println("WailaBridgeSettingsTest: " + assertions + " assertions passed");
    }

    private static void verifyPainter(WailaBridge bridge, int[] expected) {
        Waila.World world = new Waila.World() {
            public Waila.Block block(Waila.BlockPos position) {
                return new Waila.Block("Stone", new Waila.Item("stone", true, false, "Stone"), 1.5f,
                        false, false, false, false, true);
            }
            public int light(Waila.BlockPos position, boolean sky, boolean block) { return 12; }
            public Waila.Component playerName(java.util.UUID id) { return null; }
        };
        bridge.owner.tick(new Waila.Input(false, world, new Waila.Hit(Waila.HitType.BLOCK, new Waila.BlockPos(1, 64, 2), null),
                false, 33, false, false, false, false, null, List.of(), List.of(), null, null));
        Map<String, Integer> text = new LinkedHashMap<>();
        List<Integer> gradients = new ArrayList<>();
        Waila.Canvas canvas = (Waila.Canvas) Proxy.newProxyInstance(Waila.Canvas.class.getClassLoader(), new Class<?>[]{Waila.Canvas.class},
                (proxy, method, args) -> {
                    if (method.getName().equals("vanilla")) text.put((String) args[0], (Integer) args[3]);
                    if (method.getName().equals("component")) text.put(((Waila.Component) args[0]).plainText(), (Integer) args[4]);
                    if (method.getName().equals("gradient")) {
                        for (int i = 4; i < 8; i++) check(args[i].equals(args[4]), "constant decoration reaches every gradient corner");
                        gradients.add((Integer) args[4]);
                    }
                    if (method.getReturnType() == float.class) return 0f;
                    if (method.getReturnType() == boolean.class) return false;
                    return null;
                });
        bridge.owner.paint(canvas, 0, 0, 33, null);
        check(text.get("(1, 64, 2)") == expected[0], "coordinate row uses its restored functional color");
        check(text.get("tool") == expected[1], "tool row uses its restored functional color");
        check(text.get("breakTime") == expected[2], "break-time row uses its restored functional color");
        check(text.get("light") == expected[3], "light-level row uses its restored functional color");
        check(text.get("Stone") == expected[5], "native component row uses the actual default text-color owner");
        check(gradients.size() == 5 && gradients.getFirst() == expected[4]
                        && gradients.subList(1, 5).stream().allMatch(color -> color == expected[6]),
                "the real backdrop and four border strips use restored background/border colors");
    }

    private static WailaBridge bridge() {
        return new WailaBridge(new Waila(new Waila.Metrics() {
            public float width(String text) { return text.length() * 6; }
            public float width(Waila.Component text) { return width(text.plainText()); }
            public int height() { return 9; }
        }, new Waila.Translations() {
            public String text(String group, String key, Object... args) { return key; }
            public Waila.Component baby(Waila.Component name, String key, String fallback) { return name; }
        }));
    }

    private static NativeModuleSettings.Page page(WailaBridge bridge, JsonObject defaults) throws Exception {
        Class<?> type = Class.forName("dev.renderhud.deobfuscated.settings.RecoveredModuleSettingsPages$PortablePage");
        Constructor<?> constructor = type.getDeclaredConstructor(ModuleBridge.class, JsonObject.class, List.class, Consumer.class);
        constructor.setAccessible(true);
        return (NativeModuleSettings.Page) constructor.newInstance(bridge, defaults, PortableSettings.options(bridge.settings()),
                (Consumer<ModuleBridge>) ModuleBridge::changed);
    }

    private static void check(boolean condition, String message) {
        assertions++;
        if (!condition) throw new AssertionError(message);
    }
}
