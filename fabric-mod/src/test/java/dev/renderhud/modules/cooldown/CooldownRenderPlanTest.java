package dev.renderhud.modules.cooldown;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.LinkedHashMap;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CooldownRenderPlanTest {
    private static final CooldownRenderPlan.TextMetrics METRICS =
            new CooldownRenderPlan.TextMetrics(9, String::length);

    private static LinkedHashMap<String, CooldownEntry> entries() {
        var entries = new LinkedHashMap<String, CooldownEntry>();
        entries.put("One", CooldownEntry.start(new CooldownMessage("One", 10_000, "minecraft:ender_pearl", null), 0));
        entries.put("Two", CooldownEntry.start(new CooldownMessage("Two", 10_000, "minecraft:golden_sword", null), 0));
        return entries;
    }

    @Test
    void slotsFollowTheOwnerSizesAndGaps() {
        var vertical = CooldownRenderPlan.build(entries(), CooldownRenderPlan.Mode.VERTICAL,
                CooldownRenderPlan.TextPosition.RIGHT, METRICS, CooldownRenderPlan.Colors.defaults(), 1_000);
        assertEquals(46 + 6, vertical.width());
        assertEquals(42 * 2 + 4, vertical.height());
        assertEquals(46, vertical.items().get(1).y());

        var horizontal = CooldownRenderPlan.build(entries(), CooldownRenderPlan.Mode.HORIZONTAL,
                CooldownRenderPlan.TextPosition.ABOVE, METRICS, CooldownRenderPlan.Colors.defaults(), 1_000);
        assertEquals(42 * 2 + 4, horizontal.width());
        assertEquals(46 + 9, horizontal.height());
    }

    @Test
    void circleAndTextPositionsMatchEachTextPosition() {
        var right = CooldownRenderPlan.build(entries(), CooldownRenderPlan.Mode.VERTICAL,
                CooldownRenderPlan.TextPosition.RIGHT, METRICS, CooldownRenderPlan.Colors.defaults(), 1_000).items().getFirst();
        assertEquals(21, right.circleCenterX());
        assertEquals(21, right.circleCenterY());
        assertEquals(46, right.textX());
        assertEquals(21 - 4.5f, right.textY());
        assertEquals("9.0s", right.text());

        var left = CooldownRenderPlan.build(entries(), CooldownRenderPlan.Mode.VERTICAL,
                CooldownRenderPlan.TextPosition.LEFT, METRICS, CooldownRenderPlan.Colors.defaults(), 1_000).items().getFirst();
        assertEquals(6 + 4 + 1 + 20, left.circleCenterX());
        assertEquals(0, left.textX());

        var above = CooldownRenderPlan.build(entries(), CooldownRenderPlan.Mode.VERTICAL,
                CooldownRenderPlan.TextPosition.ABOVE, METRICS, CooldownRenderPlan.Colors.defaults(), 1_000).items().getFirst();
        assertEquals(9 + 4 + 1 + 20, above.circleCenterY());
        assertEquals(21 - 2, above.textX());
        assertEquals(0, above.textY());
    }

    @Test
    void entriesDrawInHashMapOrder() {
        var plan = CooldownRenderPlan.build(entries(), CooldownRenderPlan.Mode.VERTICAL,
                CooldownRenderPlan.TextPosition.RIGHT, METRICS, CooldownRenderPlan.Colors.defaults(), 1_000);
        assertEquals(new HashMap<>(entries()).keySet().iterator().next(), plan.items().getFirst().name());
    }
}
