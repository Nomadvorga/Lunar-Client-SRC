package dev.renderhud.modules.crosshair;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CrosshairPresetsTest {
    @Test void everyPresetDecodesAndSurvivesARoundTrip() {
        for (String preset : CrosshairPresets.PRESETS) {
            boolean[] bitmap = CrosshairPresets.decode(preset);
            assertNotNull(bitmap, preset);
            assertArrayEquals(bitmap, CrosshairPresets.decode(CrosshairPresets.encode(bitmap)), preset);
            assertFalse(CrosshairPresets.banned(bitmap), preset);
        }
    }

    @Test void encodeUsesTheSmallestCenteredOddOrEvenSquare() {
        boolean[] bitmap = new boolean[CrosshairPresets.CELLS];
        bitmap[18 + 18 * 37] = true;
        assertEquals("LCCH-1-AQ", CrosshairPresets.encode(bitmap));
        bitmap[19 + 18 * 37] = true;
        assertTrue(CrosshairPresets.encode(bitmap).startsWith("LCCH-2-"));
    }

    @Test void bannedDesignsMatchWithinThreeCells() {
        boolean[] banned = CrosshairPresets.decode("LCCH-5-vXx6AQ");
        assertTrue(CrosshairPresets.banned(banned));
        for (int i = 0; i < 3; i++) banned[i] = !banned[i];
        assertTrue(CrosshairPresets.banned(banned));
        banned[3] = !banned[3];
        assertFalse(CrosshairPresets.banned(banned));
    }

    @Test void malformedStringsDecodeToNull() {
        assertNull(CrosshairPresets.decode("LCCH-x-AA"));
        assertNull(CrosshairPresets.decode("ABCD-5-AA"));
        assertNull(CrosshairPresets.decode("LCCH-9-A"));
    }

    @Test void childSelectionFollowsLunarTargetRules() {
        CrosshairSettings settings = new CrosshairSettings();
        assertEquals(CrosshairSettings.Type.NORMAL,
                settings.target(CrosshairSettings.Pointed.LIVING, false, false, true));
        settings.enemy.enabled = true;
        assertEquals(CrosshairSettings.Type.ENEMY, settings.target(CrosshairSettings.Pointed.LIVING, false, false, true));
        assertEquals(CrosshairSettings.Type.NORMAL, settings.target(CrosshairSettings.Pointed.LIVING, false, false, false));
        assertEquals(CrosshairSettings.Type.ENEMY, settings.target(CrosshairSettings.Pointed.PLAYER, false, false, false));
        assertEquals(CrosshairSettings.Type.NORMAL, settings.target(CrosshairSettings.Pointed.PLAYER, false, true, false));
        settings.friendly.enabled = true;
        assertEquals(CrosshairSettings.Type.FRIENDLY, settings.target(CrosshairSettings.Pointed.LIVING, false, false, false));
        assertEquals(CrosshairSettings.Type.FRIENDLY, settings.target(CrosshairSettings.Pointed.PLAYER, true, false, false));
        assertEquals(CrosshairSettings.Type.NORMAL, settings.target(CrosshairSettings.Pointed.NONE, false, false, false));
    }
}
