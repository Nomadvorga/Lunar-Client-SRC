package dev.renderhud.core;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class F3DisplayVerticalSliceTest {
    private static final F3DisplayLayout.TextMetrics METRICS =
            new F3DisplayLayout.TextMetrics(String::length, 10.0f);

    @Test
    void defaultsContainRecoveredChildrenAnchorsOffsetsAndAnimations() {
        F3DisplayState state = F3DisplayState.defaults();

        assertFalse(state.settings().enabled);
        assertEquals(List.of(F3DisplayChild.GAME_INFO, F3DisplayChild.PLAYER_INFO,
                F3DisplayChild.WORLD_INFO, F3DisplayChild.SYSTEM_SPECS,
                F3DisplayChild.TARGET_INFO, F3DisplayChild.PIE_CHART), F3DisplayChild.sourceOrder());
        assertEquals(new HudWidgetPlacement(0, 36, HudAnchor.TOP_LEFT, 1),
                state.placements().get(F3DisplayChild.PLAYER_INFO));
        assertEquals(new HudWidgetPlacement(0, -67.5f, HudAnchor.BOTTOM_RIGHT, 0.5f),
                state.placements().get(F3DisplayChild.PIE_CHART));
        assertEquals(0.25, state.settings().enterAnimationDuration);
        assertEquals(0.05, state.settings().exitAnimationDuration);
    }

    @Test
    void missingProviderDataIsOmittedAndAvailableChildrenKeepSourceOrder() {
        F3DisplayState state = F3DisplayState.defaults()
                .reduce(new HudLifecycleReducer.Enable());
        F3DisplayInput input = new F3DisplayInput(true, Map.of(
                F3DisplayChild.WORLD_INFO, F3DisplayInput.Content.text("world", "line two"),
                F3DisplayChild.GAME_INFO, F3DisplayInput.Content.text("game"),
                F3DisplayChild.TARGET_INFO, F3DisplayInput.Content.empty()));

        F3DisplayRenderData data = F3DisplayRenderData.build(state, input, METRICS);

        assertTrue(data.visible());
        assertEquals(List.of(F3DisplayChild.GAME_INFO, F3DisplayChild.WORLD_INFO),
                data.children().stream().map(F3DisplayRenderData.Child::child).toList());
        assertEquals(2, data.layout().child(F3DisplayChild.WORLD_INFO).lines().size());
        assertEquals(0.25, data.animation().enterDuration());
    }

    @Test
    void onlyMoversGateIsExplicitAndChartBoundsUseRecoveredReservations() {
        F3DisplayState state = F3DisplayState.defaults().reduce(new HudLifecycleReducer.Enable());
        F3DisplayInput hidden = new F3DisplayInput(false, Map.of(
                F3DisplayChild.PIE_CHART, F3DisplayInput.Content.chart(F3DisplayInput.Chart.Kind.PIE)));
        assertFalse(F3DisplayRenderData.build(state, hidden, METRICS).visible());

        F3DisplayInput visible = new F3DisplayInput(true, Map.of(
                F3DisplayChild.PIE_CHART, F3DisplayInput.Content.chart(F3DisplayInput.Chart.Kind.PIE)));
        F3DisplayRenderData data = F3DisplayRenderData.build(state, visible, METRICS);
        assertEquals(150.0f, data.layout().child(F3DisplayChild.PIE_CHART).width());
        assertEquals(150.0f, data.layout().child(F3DisplayChild.PIE_CHART).height());
    }

    @Test
    void settingsBoundsAndVersionedConfigRoundTripAndMigrate() {
        F3DisplaySettings settings = F3DisplaySettings.defaults();
        settings.enterAnimationDuration = Double.POSITIVE_INFINITY;
        settings.exitAnimationDuration = -4;
        settings.normalize();
        assertEquals(0.0, settings.enterAnimationDuration);
        assertEquals(0.0, settings.exitAnimationDuration);

        F3DisplayState configured = F3DisplayState.defaults()
                .withSettings(settings)
                .withPlacement(F3DisplayChild.TARGET_INFO,
                        new HudWidgetPlacement(7, 8, HudAnchor.TOP_RIGHT, 1.25f));
        F3DisplayState loaded = F3DisplayStateConfig.load(
                new F3DisplayStateConfig(1, configured).save()).state();
        assertEquals(configured.settings(), loaded.settings());
        assertEquals(configured.placements().get(F3DisplayChild.TARGET_INFO),
                loaded.placements().get(F3DisplayChild.TARGET_INFO));
        assertEquals(HudLifecycleReducer.Phase.LOADED, loaded.lifecycle().phase());

        F3DisplayState migrated = F3DisplayStateConfig.load(
                "{\"enabled\":true,\"enterAnimationDuration\":0.75,\"unknown\":true}").state();
        assertTrue(migrated.settings().enabled);
        assertEquals(0.75, migrated.settings().enterAnimationDuration);
        assertEquals(HudLifecycleReducer.Phase.MIGRATED, migrated.lifecycle().phase());
        assertThrows(IllegalArgumentException.class,
                () -> F3DisplayStateConfig.load("{\"version\":99}"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"{\"settings\":{\"enterAnimationDuration\":\"bad\"}}",
            "[]", ""})
    void invalidF3StateIsRejected(String json) {
        assertThrows(IllegalArgumentException.class, () -> F3DisplayStateConfig.load(json));
    }
}
