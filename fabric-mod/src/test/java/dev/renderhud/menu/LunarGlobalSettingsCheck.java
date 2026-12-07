package dev.renderhud.menu;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/** Standalone global-settings checks; requires no Minecraft, Gradle, world, or user configuration. */
public final class LunarGlobalSettingsCheck {
    private static int checks;

    public static void main(String[] args) throws Exception {
        if (args.length != 1) throw new IllegalArgumentException("Pass an isolated temporary directory");
        Path directory = Path.of(args[0]);
        Files.createDirectories(directory);
        Set<String> ids = new HashSet<>(), categories = new HashSet<>();
        for (var setting : LunarGlobalSettingsCatalog.settings()) {
            check(ids.add(setting.id()), "duplicate " + setting.id());
            categories.add(setting.category());
            check(setting.decode(setting.encode(setting.defaults())).equals(setting.defaults()), "default round trip " + setting.id());
        }
        check(categories.equals(Set.of("general", "performance", "controls")), "original three categories");
        range("menuFpsLimit", 120, 30, 500);
        range("limitFps", 30, 15, 300);
        range("entities", 48, 16, 256);
        range("tileEntities", 48, 16, 256);
        range("uiScrollSpeed", 32, 1, 100);
        range("backgroundHeight", 18, 10, 24);
        range("backgroundWidth", 56, 40, 72);
        rejects("menuFpsLimit", "NaN");
        rejects("menuFpsLimit", "Infinity");
        rejects("menuFpsLimit", "120.5");
        rejects("menuFpsLimit", "501");
        rejects("rawMouseInput", "yes");
        rejects("useMinecraftScale", "WORLD");
        rejects("backgroundColor", "FFFFFFFF0");
        rejects("modMenu", "not-a-key");
        check(LunarGlobalSettingsCatalog.setting("backgroundColor").decode("#123456").equals(0xff123456), "opaque RGB");
        check(LunarGlobalSettingsCatalog.setting("backgroundColor").decode("00123456").equals(0x00123456), "ARGB alpha");
        Path path = directory.resolve("global.json");
        LunarGlobalSettingsStore store = new LunarGlobalSettingsStore(path);
        check(store.load().size() == 0 && Files.notExists(path), "read must not write defaults");
        Files.writeString(path, "{\"future\":{\"keep\":true},\"limitFps\":30}");
        store.save(Map.of("menuFpsLimit", 200, "backgroundColor", 0x80112233));
        var loaded = store.load();
        check(loaded.getAsJsonObject("future").get("keep").getAsBoolean(), "preserve unknown data");
        check(loaded.get("limitFps").getAsInt() == 30 && loaded.get("menuFpsLimit").getAsInt() == 200, "merge separate controls");
        check(loaded.get("backgroundColor").getAsInt() == 0x80112233, "persist alpha");
        String before = Files.readString(path);
        try { store.save(Map.of("menuFpsLimit", 501)); throw new AssertionError("invalid write accepted"); }
        catch (IllegalArgumentException expected) { check(Files.readString(path).equals(before), "invalid update preserves file"); }
        Files.writeString(path, "{\"menuFpsLimit\":5000}");
        String malformed = Files.readString(path);
        try { store.load(); throw new AssertionError("invalid config accepted"); }
        catch (java.io.IOException expected) { check(Files.readString(path).equals(malformed), "invalid read preserves file"); }
        try { store.save(Map.of("limitFps", 60)); throw new AssertionError("invalid file overwritten"); }
        catch (java.io.IOException expected) { check(Files.readString(path).equals(malformed), "invalid config blocks overwrite"); }
        System.out.println("Lunar global settings: " + checks + " checks passed; " + ids.size() + " recovered controls.");
    }

    private static void range(String id, int defaults, int min, int max) {
        var setting = LunarGlobalSettingsCatalog.setting(id);
        check(setting.defaults().equals(defaults) && setting.option().min() == min && setting.option().max() == max, id + " source range");
    }
    private static void rejects(String id, String value) {
        try { LunarGlobalSettingsCatalog.setting(id).decode(value); throw new AssertionError("accepted " + id + "=" + value); }
        catch (IllegalArgumentException expected) { checks++; }
    }
    private static void check(boolean condition, String label) {
        checks++;
        if (!condition) throw new AssertionError(label);
    }
}
