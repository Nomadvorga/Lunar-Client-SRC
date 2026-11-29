package dev.renderhud.modules.cooldown;

import org.junit.jupiter.api.Test;

import java.util.LinkedHashMap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CooldownRenderPlanTest {
    private static final CooldownRenderPlan.TextMetrics METRICS =
            new CooldownRenderPlan.TextMetrics(9, String::length);

    @Test
    void dimensionsAndPositionsFollowOwnerVerticalAndHorizontalModes() {
        var entries = new LinkedHashMap<String, CooldownEntry>();
        entries.put("One", CooldownEntry.start(
                new CooldownMessage("One", 10_000, "minecraft:ender_pearl", null), 0));
        entries.put("Two", CooldownEntry.start(
                new CooldownMessage("Two", 10_000, "minecraft:golden_sword", null), 0));
        var vertical = CooldownRenderPlan.build(entries, CooldownRenderPlan.Mode.VERTICAL,
                CooldownRenderPlan.TextPosition.RIGHT, METRICS, CooldownRenderPlan.Colors.defaults(), 1_000);
        // Owner uses 46px for the icon/circle area plus the measured
        // "23h59m" width. String::length reports six glyphs here.
        assertEquals(46 + 6, vertical.width());
        assertEquals(42 * 2 + 4, vertical.height());
        assertEquals(46, vertical.items().get(1).y());

        var horizontal = CooldownRenderPlan.build(entries, CooldownRenderPlan.Mode.HORIZONTAL,
                CooldownRenderPlan.TextPosition.ABOVE, METRICS, CooldownRenderPlan.Colors.defaults(), 1_000);
        assertEquals(42 * 2 + 4, horizontal.width());
        assertTrue(horizontal.items().get(0).circleCenterY() > horizontal.items().get(0).y());
    }

    @Test
    void compactDynamicUsesTheSourceUnits() {
        assertEquals("0m0s", CooldownRenderPlan.compactDynamic(0));
        assertEquals("1m5s", CooldownRenderPlan.compactDynamic(65_000));
        assertEquals("2h3m", CooldownRenderPlan.compactDynamic(7_380_000));
        assertEquals("1d2h", CooldownRenderPlan.compactDynamic(93_600_000));
    }
}
