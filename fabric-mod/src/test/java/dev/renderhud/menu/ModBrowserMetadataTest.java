package dev.renderhud.menu;

import dev.renderhud.menu.ModBrowserLayout.Category;
import dev.renderhud.menu.ModBrowserLayout.Mod;
import dev.renderhud.menu.ModBrowserLayout.View;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ModBrowserMetadataTest {
    @Test void eachInstalledSourceModuleGetsItsOwnResourceAndArmorKeepsItsSourceSpelling() {
        assertEquals(new ModBrowserMetadata.Icon("icons/features/clock-52x52.png", 52, 52),
                ModBrowserMetadata.icon("clock", View.CARDS).orElseThrow());
        assertEquals(new ModBrowserMetadata.Icon("icons/features/day_counter-20x20.png", 20, 20),
                ModBrowserMetadata.icon("day-counter", View.COMPACT).orElseThrow());
        assertEquals("icons/features/armorstatus-52x52.png",
                ModBrowserMetadata.icon("armor-status", View.CARDS).orElseThrow().path());
        assertEquals("ARMORSTATUS", ModBrowserMetadata.find("armor-status").orElseThrow().sourceId());
        assertEquals("icons/features/hurt_cam-52x52.png",
                ModBrowserMetadata.icon("hurt-cam", View.CARDS).orElseThrow().path());
    }

    @Test void absentOriginalResourcesHaveNoSubstituteIcon() {
        for (String id : List.of("playtime", "momentum", "waila", "slot-locking", "inventory-search",
                "unknown-module", "../coordinates", "coordinates/../clock")) {
            assertTrue(ModBrowserMetadata.icon(id, View.CARDS).isEmpty(), id);
            assertTrue(ModBrowserMetadata.icon(id, View.COMPACT).isEmpty(), id);
        }
        assertTrue(ModBrowserMetadata.icon(null, View.CARDS).isEmpty());
    }

    @Test void dimensionsReportActualPngSizeAndHalfScaleDrawSize() {
        var normal = ModBrowserMetadata.icon("clock", View.CARDS).orElseThrow();
        assertEquals(52, normal.sourceWidth());
        assertEquals(26, normal.drawWidth());
        var exceptional = ModBrowserMetadata.icon("hypixel-mod", View.CARDS).orElseThrow();
        assertEquals("icons/features/hypixel_mod-52x52.png", exceptional.path());
        assertEquals(50, exceptional.sourceWidth());
        assertEquals(25, exceptional.drawWidth());
        assertEquals(exceptional.sourceWidth(), exceptional.sourceHeight());
    }

    @Test void sourceCategoriesReplaceConvenienceLabelsAndCanBeEmpty() {
        assertEquals(Set.of(Category.NEW, Category.HUD), categories("playtime"));
        assertEquals(Set.of(Category.NEW, Category.HUD), categories("direction-hud"));
        assertEquals(Set.of(Category.NEW, Category.HUD), categories("f3-display"));
        assertEquals(Set.of(Category.NEW), categories("time-changer"));
        assertEquals(Set.of(Category.HUD, Category.SERVER), categories("cooldowns"));
        assertEquals(Set.of(Category.HUD), categories("ping"));
        assertEquals(Set.of(Category.HUD), categories("server-address"));
        assertEquals(Set.of(Category.HUD), categories("reach-display"));
        assertEquals(Set.of(Category.MECHANIC), categories("chunk-borders"));
        assertEquals(Set.of(), categories("crosshair"));
        assertEquals(Set.of(), categories("zoom"));
        assertEquals(Set.of(), categories("inventory-mod"));
    }

    @Test void filteringEnrichesOnlySuppliedInstalledCardsAndKeepsLiveState() {
        List<Mod> installed = List.of(
                new Mod("playtime", "Playtime", Set.of(Category.HUD), List.of("session"), false),
                new Mod("zoom", "Zoom", Set.of(Category.MECHANIC), List.of("camera"), true),
                new Mod("local-extension", "Extension", Set.of(Category.MECHANIC), List.of("local"), true));
        var all = ModBrowserLayout.filterMods(installed, "", Category.ALL);
        assertEquals(List.of("playtime", "zoom", "local-extension"), all.stream().map(Mod::id).toList());
        assertFalse(all.getFirst().enabled());
        assertTrue(all.get(1).enabled());
        assertEquals(List.of("playtime"), ModBrowserLayout.filterMods(installed, "session", Category.NEW)
                .stream().map(Mod::id).toList());
        assertEquals(List.of("local-extension"), ModBrowserLayout.filterMods(installed, "", Category.MECHANIC)
                .stream().map(Mod::id).toList());
        assertTrue(ModBrowserLayout.filterMods(List.of(), "", Category.NEW).isEmpty());
    }

    private static Set<Category> categories(String id) {
        return ModBrowserMetadata.categories(id, Set.of(Category.MECHANIC));
    }
}
