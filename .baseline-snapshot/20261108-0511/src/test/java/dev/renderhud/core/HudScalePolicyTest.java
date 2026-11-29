package dev.renderhud.core;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.ValueSource;

import static dev.renderhud.core.HudScalePolicy.*;
import static org.junit.jupiter.api.Assertions.*;

class HudScalePolicyTest {
    @ParameterizedTest
    @CsvSource({
            "true, 1440, 900, 1", "true, 1800, 900, 2", "true, 2700, 900, 3",
            "true, 600, 900, 1", "false, 1800, 900, 1",
            "true, 0, 900, 1", "true, 1800, 0, 1", "true, -1, -1, 1"
    })
    void deviceRatioUsesIntegerDivisionAndExplicitGuards(boolean supported, int display, int logical,
                                                         double expected) {
        assertEquals(expected, deviceScale(supported, display, logical));
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3, 4, 5, 6, 16_777_215, 16_777_216, 16_777_217,
            16_777_219, 2_147_483_583, Integer.MAX_VALUE})
    void portMinecraftUnitsMatchTheExplicitSourceAllBranch(int factor) {
        var original = resolve(new Inputs(Mode.ALL, true, true, true, factor,
                ScreenContext.OTHER, 7, false, 1));
        assertEquals(original, minecraftUnits(factor));
    }

    @ParameterizedTest
    @ValueSource(doubles = {0, -1, 1.5, Double.NaN, Double.POSITIVE_INFINITY, 2147483648.0})
    void unsupportedMinecraftFactorIsNotTruncatedOrGuessed(double factor) {
        assertThrows(IllegalArgumentException.class, () -> minecraftUnits(factor));
    }

    @Test
    void malformedInputsHaveExplicitFailures() {
        assertThrows(NullPointerException.class, () -> resolve(null));
        assertThrows(NullPointerException.class,
                () -> new Inputs(null, true, true, true, 3, ScreenContext.NONE, 7, false, 1));
        assertThrows(IllegalArgumentException.class,
                () -> new Inputs(Mode.ALL, true, true, true, 0, ScreenContext.NONE, 7, false, 1));
        assertThrows(IllegalArgumentException.class,
                () -> new Inputs(Mode.ALL, true, true, true, 3, ScreenContext.NONE, 7, true, Double.NaN));
        assertFalse(new Decision(1, 0).usable());
    }

    @ParameterizedTest
    @CsvSource({
            "AUTO, true, 4, OTHER, 7, false, 1, 0.5, 2",
            "AUTO, true, 5, OTHER, 7, false, 1, 0.8, 4",
            "AUTO, false, 5, OTHER, 7, false, 1, 0.4, 2",
            "OFF, true, 5, OTHER, 7, false, 1, 0.4, 2",
            "ALL, true, 5, OTHER, 7, false, 1, 1, 5",
            "MODS, true, 5, NONE, 7, false, 1, 1, 5",
            "MODS, true, 5, HUD_EDITOR, 6, false, 1, 1, 5",
            "MODS, true, 5, SPECIAL_BRIDGE_SCREEN, 6, false, 1, 0.4, 2",
            "MODS, true, 5, SPECIAL_BRIDGE_SCREEN, 7, false, 1, 1, 5",
            "MODS, true, 5, OTHER, 7, false, 1, 0.4, 2",
            "OFF, true, 5, OTHER, 7, true, 2, 1, 5",
            "AUTO, true, 5, OTHER, 7, true, 2, 2, 10",
            "OFF, true, 3, OTHER, 7, true, 2, 2, 6",
            "ALL, true, 5, OTHER, 7, true, 2, 1, 5"
    })
    void sourceBranchesKeepRawAutoResolvedModeTruncationAndScreenGates(
            Mode mode, boolean started, int factor, ScreenContext screen, int version,
            boolean highDpi, double dpi, float expectedScale, int expectedGrid) {
        var decision = resolve(new Inputs(mode, true, started, true, factor, screen, version, highDpi, dpi));
        assertEquals(expectedScale, decision.globalScale());
        assertEquals(expectedGrid, decision.gridFactor());
        assertTrue(decision.usable());
    }

    @ParameterizedTest
    @EnumSource(Mode.class)
    void missingResolutionHasOriginalOneScaleTwoGridFallback(Mode mode) {
        var decision = resolve(new Inputs(mode, false, false, false, 0, ScreenContext.NONE, 5, false, 1));
        assertEquals(new Decision(1, 2), decision);
    }

    @Test
    void autoResolvesToOffButTheRawAutoFlagIsNotLost() {
        assertEquals(Mode.OFF, Mode.AUTO.resolved());
        assertEquals(Mode.OFF, Mode.OFF.resolved());
        assertEquals(Mode.ALL, Mode.ALL.resolved());
        assertEquals(Mode.MODS, Mode.MODS.resolved());
    }

    @Test
    void unavailableSettingsDoNotInferMinecraftModeOrAdaptiveFour() {
        var decision = resolve(new Inputs(Mode.ALL, false, false, true, 4, ScreenContext.NONE, 7, false, 1));
        assertEquals(new Decision(0.5f, 2), decision);
        assertThrows(IllegalArgumentException.class,
                () -> new Inputs(Mode.AUTO, false, true, true, 5, ScreenContext.NONE, 7, false, 1));
    }

    @Test
    void invalidSourceDenominatorRemainsVisibleInsteadOfSilentlyRepairingIt() {
        var decision = resolve(new Inputs(Mode.OFF, true, true, true, 1, ScreenContext.OTHER, 7, true, 2));
        assertEquals(Float.POSITIVE_INFINITY, decision.globalScale());
        assertEquals(Integer.MAX_VALUE, decision.gridFactor());
        assertFalse(decision.usable());
    }

    @Test
    void rendererCompensationHookChangesEffectiveScaleAndForcesUnitGrid() {
        Decision decision = new Decision(0.5f, 2);
        assertEquals(1.3f, decision.effectiveHudScale(1.3f, false));
        assertEquals(2.6f, decision.effectiveHudScale(1.3f, true));
        assertEquals(2, decision.positionGrid(false));
        assertEquals(1, decision.positionGrid(true));
    }

    @ParameterizedTest
    @CsvSource({
            "false, 6, true, true, true, true",
            "true, 6, true, true, true, false",
            "false, 5, true, true, true, false",
            "false, 7, false, true, true, false",
            "false, 7, true, false, true, false",
            "false, 7, true, true, false, false"
    })
    void highDpiGatePreservesSuppressionVersionAndAvailability(boolean suppressed, int version,
            boolean client, boolean manager, boolean enabled, boolean expected) {
        assertEquals(expected, highDpiActive(suppressed, version, client, manager, enabled));
    }
}
