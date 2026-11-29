package dev.renderhud.core;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CombatHudModulesTest {
    private static final LocalHudLayout.TextMetrics METRICS =
            new LocalHudLayout.TextMetrics(text -> text.length() * 6.0, 9.0f);

    @Test
    void recoveredDefaultsAndWidthRanges() {
        assertEquals(new HudWidgetPlacement(10, 103, HudAnchor.TOP_LEFT, 1), LocalHudModule.CPS.defaultPlacement());
        assertEquals(new HudWidgetPlacement(-10, 90, HudAnchor.TOP_RIGHT, 1), LocalHudModule.COMBO.defaultPlacement());
        assertEquals(new HudWidgetPlacement(70, 106, HudAnchor.TOP_LEFT, 1),
                LocalHudModule.REACH_DISPLAY.defaultPlacement());
        assertEquals(new HudWidgetPlacement(70, 66, HudAnchor.TOP_LEFT, 1),
                LocalHudModule.SERVER_ADDRESS.defaultPlacement());
        assertEquals(65, LocalHudSettings.defaults(LocalHudModule.REACH_DISPLAY).backgroundWidth);
        LocalHudSettings cps = LocalHudSettings.defaults(LocalHudModule.CPS);
        cps.backgroundWidth = 10;
        cps.normalize(LocalHudModule.CPS);
        assertEquals(40, cps.backgroundWidth);
        assertEquals(0xFF202020, cps.lineColor);
        assertTrue(cps.showCpsText);
        assertTrue(LocalHudSettings.defaults(LocalHudModule.SERVER_ADDRESS).serverIcon);
    }

    @Test
    void cpsTextOrderFollowsReverseAndRightClickOptions() {
        LocalHudSettings settings = LocalHudSettings.defaults(LocalHudModule.CPS);
        assertEquals("7 CPS", LocalHudRenderData.cpsText(settings, 7, 3, "CPS"));
        settings.rightClick = true;
        assertEquals("7  3 CPS", LocalHudRenderData.cpsText(settings, 7, 3, "CPS"));
        settings.reverseText = true;
        assertEquals("CPS 7  3", LocalHudRenderData.cpsText(settings, 7, 3, "CPS"));
        settings.showCpsText = false;
        assertEquals("7  3", LocalHudRenderData.cpsText(settings, 7, 3, "CPS"));
    }

    @Test
    void cpsDividerUsesTheSourceOffsets() {
        LocalHudSettings settings = LocalHudSettings.defaults(LocalHudModule.CPS);
        settings.enabled = true;
        settings.rightClick = true;
        LocalHudState state = LocalHudState.defaults(LocalHudModule.CPS).withSettings(settings);
        LocalHudRenderData data = LocalHudRenderData.cps(state, 7, 3, METRICS, 320, 180);
        // "7  3 CPS" is 48 wide in a 56x18 static box; "7 " adds 12.
        float lineX = 56 / 2.04f - 24 + 12;
        assertEquals(List.of(new LocalHudRenderData.Overlay(lineX + 0.25f, 5.0f, 1, 9, 0x6F000000),
                new LocalHudRenderData.Overlay(lineX - 0.5f, 4.5f, 1, 9, 0xFF202020)), data.overlays());
        settings.rightClick = false;
        assertTrue(LocalHudRenderData.cps(state.withSettings(settings), 7, 3, METRICS, 320, 180).overlays().isEmpty());
    }

    @Test
    void reachFormatsTwoDecimalsAndHidesZero() {
        LocalHudSettings settings = LocalHudSettings.defaults(LocalHudModule.REACH_DISPLAY);
        settings.enabled = true;
        LocalHudState state = LocalHudState.defaults(LocalHudModule.REACH_DISPLAY).withSettings(settings);
        assertEquals("3.14 blocks", LocalHudRenderData.reach(state, 3.14159, METRICS, 320, 180).layout().text());
        settings.reverseOrder = true;
        assertEquals("Blocks: 3", LocalHudRenderData.reach(state.withSettings(settings), 3.0, METRICS, 320, 180)
                .layout().text());
        settings.hideZero = true;
        assertFalse(LocalHudRenderData.reach(state.withSettings(settings), 0.0, METRICS, 320, 180).visible());
    }

    @Test
    void serverAddressReservesAHeightSizedIconAndAlwaysPads() {
        LocalHudSettings settings = LocalHudSettings.defaults(LocalHudModule.SERVER_ADDRESS);
        settings.enabled = true;
        settings.background = false;
        settings.brackets = false;
        LocalHudState state = LocalHudState.defaults(LocalHudModule.SERVER_ADDRESS).withSettings(settings);
        LocalHudRenderData data = LocalHudRenderData.serverAddress(state, "mc.example", METRICS, 320, 180);
        assertEquals(60 + 8 + 18, data.layout().width());
        assertEquals(18, data.layout().height());
        assertEquals(18, data.layout().iconSize());
        assertEquals(18 + 4, data.layout().textX());
        assertFalse(LocalHudRenderData.serverAddress(state, null, METRICS, 320, 180).visible());
    }

    @Test
    void comboCountsTimelyHitsOncePerAttackAndResetsWhenIdle() {
        ComboTracker combo = new ComboTracker();
        combo.attacked(5, 100);
        combo.entityDamaged(5, 102);
        combo.entityDamaged(5, 103);
        assertEquals(1, combo.combo());
        combo.attacked(5, 110);
        combo.entityDamaged(6, 110);
        combo.entityDamaged(5, 120);
        assertEquals(1, combo.combo());
        combo.attacked(5, 130);
        combo.entityDamaged(5, 131);
        assertEquals(2, combo.combo());
        combo.second(150);
        assertEquals(2, combo.combo());
        combo.second(250);
        combo.second(270);
        assertEquals(0, combo.combo());
        combo.attacked(5, 300);
        combo.entityDamaged(5, 300);
        combo.playerHurt();
        assertEquals(0, combo.combo());
    }

    @Test
    void reachIsRecordedOnTimelyDamageAndCappedByInteractionRange() {
        ReachTracker reach = new ReachTracker();
        reach.attacked(9, 3.4, 100);
        reach.entityDamaged(9, 105, 3.0);
        assertEquals(0.0, reach.reach());
        reach.attacked(9, 3.4, 110);
        reach.entityDamaged(9, 112, 3.0);
        assertEquals(3.0, reach.reach());
        reach.second(150);
        reach.second(200);
        reach.second(201);
        assertEquals(0.0, reach.reach());
    }

    @Test
    void cpsCountsTheLastSecondPerButton() {
        CpsTracker cps = new CpsTracker();
        cps.press(0, false, 0);
        cps.press(0, true, 500);
        cps.press(1, false, 600);
        assertEquals(2, cps.left(false));
        assertEquals(1, cps.left(true));
        assertEquals(1, cps.right());
        cps.prune(1200);
        assertEquals(1, cps.left(false));
        cps.clearRight();
        assertEquals(0, cps.right());
    }

    @Test
    void newModulesRoundTripTheirOptions() {
        LocalHudSettings settings = LocalHudSettings.defaults(LocalHudModule.CPS);
        settings.rightClick = true;
        settings.reverseText = true;
        settings.lineColor = 0xFF123456;
        LocalHudState state = LocalHudState.defaults(LocalHudModule.CPS).withSettings(settings);
        assertEquals(settings, LocalHudStateConfig.load(new LocalHudStateConfig(
                LocalHudStateConfig.CURRENT_VERSION, state).save(), LocalHudModule.CPS).state().settings());
    }
}
