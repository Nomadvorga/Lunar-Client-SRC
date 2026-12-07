package dev.renderhud.menu;

import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/** Focused no-framework check for stale browser snapshots and namespace preservation. */
public final class ModBrowserPreferencesDeltaCheck {
    public static void main(String[] args) throws Exception {
        Path directory = Files.createTempDirectory("mod-browser-delta-");
        UiStateStore store = new UiStateStore(directory.resolve("ui.json"));
        store.save(JsonParser.parseString("""
                {"nativeModBrowser":{"compactMenu":false,"sortingOptions":"CUSTOM","category":"ALL",
                 "cardsScroll":0,"customOrder":["fps"],"lastModified":{},"future":{"keep":true}},
                 "web":{"value":1},"windows":{"mods":{"x":10}}}
                """).getAsJsonObject());
        ModBrowserPreferences.State baseline = ModBrowserPreferences.load(store);
        ModBrowserPreferences.State next = baseline.withView(ModBrowserLayout.View.COMPACT);
        var latest = store.load();
        latest.getAsJsonObject("nativeModBrowser").addProperty("sortingOptions", "ALPHABETICAL");
        latest.getAsJsonObject("web").addProperty("value", 2);
        latest.getAsJsonObject("windows").getAsJsonObject("mods").addProperty("x", 80);
        store.save(latest);
        ModBrowserPreferences.save(store, baseline, next);
        var persisted = store.load();
        check(persisted.getAsJsonObject("nativeModBrowser").get("compactMenu").getAsBoolean(), "changed field applied");
        check(persisted.getAsJsonObject("nativeModBrowser").get("sortingOptions").getAsString().equals("ALPHABETICAL"), "same-namespace concurrent field preserved");
        check(persisted.getAsJsonObject("nativeModBrowser").getAsJsonObject("future").get("keep").getAsBoolean(), "unknown native field preserved");
        check(persisted.getAsJsonObject("web").get("value").getAsInt() == 2, "web owner preserved");
        check(persisted.getAsJsonObject("windows").getAsJsonObject("mods").get("x").getAsInt() == 80, "window owner preserved");
        System.out.println("Mod browser preference delta: 5 checks passed.");
    }

    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}
