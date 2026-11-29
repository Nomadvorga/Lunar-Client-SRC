package dev.renderhud.menu;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Map;
import java.util.Set;

class LocalModuleRegistryTest {
    @Test
    void exposesOnlyModulesWithRealLocalRuntimeAndKeepsLiveFpsState() {
        var disabled = LocalModuleRegistry.installed(false);
        var enabled = LocalModuleRegistry.installed(true);

        assertEquals(1, disabled.size());
        assertEquals("fps", disabled.getFirst().id());
        assertTrue(disabled.getFirst().categories().contains(ModBrowserLayout.Category.HUD));
        assertEquals(false, disabled.getFirst().enabled());
        assertEquals(true, enabled.getFirst().enabled());
    }

    @Test
    void browserProjectionDoesNotInventUnimplementedCards() {
        var mods = LocalModuleRegistry.browserMods(true);

        assertEquals(1, mods.size());
        assertEquals("FPS", mods.getFirst().name());
        assertEquals(ModBrowserLayout.Category.HUD, mods.getFirst().categories().iterator().next());
    }

    @Test
    void recoveredBatchCardsAppearOnlyWhenTheRuntimeSetIsExplicitlyInstalled() {
        var mods = LocalModuleRegistry.installed(true, false,
                Set.of("lighting", "crosshair", "chunk-borders", "cooldowns", "hitbox"),
                Map.of("lighting", true, "crosshair", true, "chunk-borders", true,
                        "cooldowns", true, "hitbox", true));

        assertEquals(6, mods.size());
        assertEquals("fps", mods.getFirst().id());
        assertEquals("lighting", mods.get(1).id());
        assertEquals("crosshair", mods.get(2).id());
        assertEquals("chunk-borders", mods.get(3).id());
        assertEquals("cooldowns", mods.get(4).id());
        assertEquals("hitbox", mods.get(5).id());
    }

    @Test
    void coordinatesCardIsAvailableOnlyWhenItsNativeFlowIsExplicitlyInstalled() {
        var mods = LocalModuleRegistry.installed(false, true);

        assertEquals(2, mods.size());
        assertEquals("fps", mods.get(0).id());
        assertEquals("coordinates", mods.get(1).id());
        assertTrue(mods.get(1).categories().contains(ModBrowserLayout.Category.HUD));
        assertTrue(mods.get(1).enabled());
    }

    @Test
    void localHudBatchUsesLiveEnabledValuesAndKeepsAllSessionLocalCards() {
        var mods = LocalModuleRegistry.installed(true, true,
                Set.of("clock", "memory", "day-counter", "armor-status", "playtime"),
                Map.of("clock", true, "memory", false, "day-counter", true, "armor-status", false, "playtime", false));

        assertEquals(7, mods.size());
        assertEquals("clock", mods.get(2).id());
        assertTrue(mods.get(2).enabled());
        assertEquals("memory", mods.get(3).id());
        assertTrue(!mods.get(3).enabled());
        assertEquals("day-counter", mods.get(4).id());
        assertTrue(mods.get(4).enabled());
        assertEquals("armor-status", mods.get(5).id());
        assertTrue(!mods.get(5).enabled());
        assertEquals("playtime", mods.get(6).id());
        assertTrue(!mods.get(6).enabled());
    }

    @Test
    void sourceDerivedF3AndDirectionCardsRequireExplicitLocalInstallation() {
        var mods = LocalModuleRegistry.installed(true, true,
                Set.of("f3-display", "direction-hud"),
                Map.of("f3-display", true, "direction-hud", false));

        assertEquals(4, mods.size());
        assertEquals("f3-display", mods.get(2).id());
        assertTrue(mods.get(2).enabled());
        assertEquals("direction-hud", mods.get(3).id());
        assertTrue(!mods.get(3).enabled());
    }

    @Test
    void timeChangerCardIsMechanicAndRequiresItsRenderLocalFlow() {
        var mods = LocalModuleRegistry.installed(false, false,
                Set.of("time-changer"), Map.of("time-changer", true));

        assertEquals(2, mods.size());
        assertEquals("time-changer", mods.get(1).id());
        assertEquals(ModBrowserLayout.Category.MECHANIC, mods.get(1).categories().iterator().next());
        assertTrue(mods.get(1).enabled());
    }

}
