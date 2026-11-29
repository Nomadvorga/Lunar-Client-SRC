package dev.renderhud.core;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DirectionHudVerticalSliceTest {
    @Test
    void defaultsUseRecoveredPlacementAndOptions() {
        DirectionHudState state = DirectionHudState.defaults();
        DirectionHudSettings settings = state.settings();

        assertTrue(settings.enabled);
        assertEquals(DirectionHudLayout.Style.NORMAL, settings.style);
        assertEquals(280.0f, settings.width);
        assertEquals(new HudWidgetPlacement(0, 17, HudAnchor.TOP_CENTER, 1), state.placement());
        assertEquals(DirectionHudLayout.MarkerSide.ABOVE, settings.teammates);
        assertEquals(DirectionHudLayout.MarkerSide.BELOW, settings.externalMarkers);
    }

    @ParameterizedTest
    @EnumSource(DirectionHudLayout.Style.class)
    void everyStylePublishesRecoveredDimensions(DirectionHudLayout.Style style) {
        DirectionHudSettings settings = DirectionHudSettings.defaults();
        settings.style = style;
        DirectionHudLayout.Dimensions dimensions = DirectionHudLayout.measure(
                new DirectionHudInput(OptionalDouble.of(0), false, Optional.empty(), List.of()), settings).dimensions();

        switch (style) {
            case NORMAL -> assertEquals(new DirectionHudLayout.Dimensions(280, 29), dimensions);
            case LEGACY -> assertEquals(new DirectionHudLayout.Dimensions(65, 12), dimensions);
            case SIMPLE -> assertEquals(new DirectionHudLayout.Dimensions(24, 24), dimensions);
            case COMPASS -> assertEquals(new DirectionHudLayout.Dimensions(128, 128), dimensions);
        }
    }

    @Test
    void normalMarkersUseExplicitProviderDataAndLegacyKeepsItsSourceOnlyBranch() {
        DirectionHudSettings settings = DirectionHudSettings.defaults();
        DirectionHudInput input = new DirectionHudInput(OptionalDouble.of(0), false, Optional.empty(), List.of(
                new DirectionHudInput.Marker(DirectionHudInput.MarkerType.TEAMMATE, "ally",
                        Optional.of("12m"), OptionalDouble.of(90), Optional.empty()),
                DirectionHudInput.Marker.directional(DirectionHudInput.MarkerType.EXTERNAL, "portal", 180)));

        DirectionHudLayout.Layout normal = DirectionHudLayout.measure(input, settings);
        assertEquals(List.of("ally", "portal"), normal.markers().stream()
                .map(DirectionHudLayout.Marker::label).toList());
        assertEquals(-10.0f, normal.markers().getFirst().y());
        assertEquals(Optional.of("12m"), normal.markers().getFirst().value());

        settings.style = DirectionHudLayout.Style.LEGACY;
        DirectionHudLayout.Layout legacy = DirectionHudLayout.measure(input, settings);
        assertTrue(legacy.markers().isEmpty());

        settings.showTeammates = false;
        settings.style = DirectionHudLayout.Style.NORMAL;
        assertEquals(List.of("portal"), DirectionHudLayout.measure(input, settings).markers().stream()
                .map(DirectionHudLayout.Marker::label).toList());
    }

    @Test
    void compassRequiresExplicitViewAndTargetAndDoesNotInventMarkers() {
        DirectionHudSettings settings = DirectionHudSettings.defaults();
        settings.style = DirectionHudLayout.Style.COMPASS;
        DirectionHudInput.Marker marker = DirectionHudInput.Marker.compass(
                DirectionHudInput.MarkerType.WAYPOINT, "target",
                new DirectionHudInput.TargetPosition(10, 0));
        DirectionHudInput missing = new DirectionHudInput(OptionalDouble.of(0), false, Optional.empty(), List.of(marker));
        assertTrue(DirectionHudLayout.measure(missing, settings).markers().isEmpty());

        DirectionHudInput supplied = new DirectionHudInput(OptionalDouble.of(0), false,
                Optional.of(new DirectionHudInput.ViewPosition(0, 0)), List.of(marker));
        DirectionHudLayout.Marker rendered = DirectionHudLayout.measure(supplied, settings).markers().getFirst();
        assertTrue(rendered.x() >= 0 && rendered.x() <= 128);
        assertTrue(rendered.y() >= 0 && rendered.y() <= 128);
    }

    @Test
    void missingYawMakesRenderPlanInvisibleButKeepsStyleBounds() {
        DirectionHudState state = DirectionHudState.defaults();
        DirectionHudRenderData data = DirectionHudRenderData.build(state, DirectionHudInput.empty());
        assertFalse(data.visible());
        assertEquals(new DirectionHudLayout.Dimensions(280, 29), data.layout().dimensions());
    }

    @Test
    void normalPlanUsesRecoveredAtlasSlicesAndHeadingValue() {
        DirectionHudSettings settings = DirectionHudSettings.defaults();
        DirectionHudLayout.Layout layout = DirectionHudLayout.measure(
                new DirectionHudInput(OptionalDouble.of(0), false, Optional.empty(), List.of()), settings);
        DirectionHudRenderPlan plan = DirectionHudRenderPlan.build(layout, settings,
                new DirectionHudRenderPlan.TextMetrics() {
                    public int width(String value) { return value.length() * 6; }
                    public int height() { return 9; }
                });

        assertEquals(5, plan.commands().size());
        assertEquals(new DirectionHudRenderPlan.MarkerTriangle(140.0f, -6.0f, 6.0f, settings.markerColor),
                plan.commands().get(1));
        List<DirectionHudRenderPlan.GradientTexture> strips = plan.commands().stream()
                .filter(DirectionHudRenderPlan.GradientTexture.class::isInstance)
                .map(DirectionHudRenderPlan.GradientTexture.class::cast).toList();
        assertEquals(List.of(0, 210, 70), strips.stream().map(DirectionHudRenderPlan.GradientTexture::x).toList());
        assertEquals(List.of(70, 70, 140), strips.stream().map(DirectionHudRenderPlan.GradientTexture::width).toList());
        assertEquals(List.of(79, 289, 149), strips.stream().map(DirectionHudRenderPlan.GradientTexture::u).toList());
        assertEquals(0x00FFFFFF, strips.getFirst().topLeft());
        assertEquals(0xFFFFFFFF, strips.getFirst().topRight());
        assertEquals(0xFFFFFFFF, strips.get(1).topLeft());
        assertEquals(0x00FFFFFF, strips.get(1).topRight());
        DirectionHudRenderPlan.Text degrees = (DirectionHudRenderPlan.Text) plan.commands().getFirst();
        assertEquals("0", degrees.value());
        assertEquals(137.0f, degrees.x());
        assertEquals(-16.0f, degrees.y());
    }

    @Test
    void eachStyleProducesItsSourceSpecificDrawCommands() {
        DirectionHudSettings settings = DirectionHudSettings.defaults();
        DirectionHudRenderPlan.TextMetrics metrics = new DirectionHudRenderPlan.TextMetrics() {
            public int width(String value) { return value.length() * 6; }
            public int height() { return 9; }
        };

        settings.style = DirectionHudLayout.Style.LEGACY;
        var legacy = DirectionHudRenderPlan.build(DirectionHudLayout.measure(
                new DirectionHudInput(OptionalDouble.of(180), false, Optional.empty(), List.of()), settings), settings, metrics);
        assertEquals(2, legacy.commands().size());
        assertEquals("compass.png", ((DirectionHudRenderPlan.Texture) legacy.commands().getFirst()).asset());
        assertEquals(0, ((DirectionHudRenderPlan.Texture) legacy.commands().getFirst()).u());

        settings.style = DirectionHudLayout.Style.SIMPLE;
        var simple = DirectionHudRenderPlan.build(DirectionHudLayout.measure(
                new DirectionHudInput(OptionalDouble.of(0), false, Optional.empty(), List.of()), settings), settings, metrics);
        assertEquals(1, simple.commands().size());
        assertEquals("S", ((DirectionHudRenderPlan.Text) simple.commands().getFirst()).value());
        assertEquals(8.5f, ((DirectionHudRenderPlan.Text) simple.commands().getFirst()).y());

        settings.style = DirectionHudLayout.Style.COMPASS;
        var compass = DirectionHudRenderPlan.build(DirectionHudLayout.measure(
                new DirectionHudInput(OptionalDouble.of(270), false,
                        Optional.of(new DirectionHudInput.ViewPosition(0, 0)), List.of()), settings), settings, metrics);
        assertEquals(2, compass.commands().size());
        assertEquals("round-compass.png", ((DirectionHudRenderPlan.Texture) compass.commands().getFirst()).asset());
        assertEquals(270.0f, ((DirectionHudRenderPlan.RotatedTexture) compass.commands().getLast()).rotationDegrees());
    }

    @Test
    void directionTextureAssetsArePackaged() {
        for (String name : List.of("compass-modern.png", "compass.png",
                "round-compass.png", "round-compass-pointer.png")) {
            assertTrue(getClass().getResource("/assets/renderhud/textures/direction/" + name) != null,
                    "missing packaged asset " + name);
        }
    }

    @Test
    void boundsAndMigrationRoundTrip() {
        DirectionHudSettings settings = DirectionHudSettings.defaults();
        settings.width = Float.POSITIVE_INFINITY;
        settings.scale = -2;
        settings.borderThickness = Float.NaN;
        settings.normalize();
        assertEquals(280.0f, settings.width);
        assertEquals(0.25, settings.scale);
        assertEquals(0.5f, settings.borderThickness);

        DirectionHudState migrated = DirectionHudStateConfig.load(
                "{\"useLegacyStyle\":true,\"width\":400,\"position\":{\"x\":4,\"y\":5}}" ).state();
        assertEquals(DirectionHudLayout.Style.LEGACY, migrated.settings().style);
        assertEquals(400.0f, migrated.settings().width);
        assertEquals(4.0f, migrated.placement().x());
        assertEquals(HudLifecycleReducer.Phase.MIGRATED, migrated.lifecycle().phase());

        DirectionHudState loaded = DirectionHudStateConfig.load(
                new DirectionHudStateConfig(1, migrated).save()).state();
        assertEquals(migrated.settings(), loaded.settings());
        assertEquals(migrated.placement(), loaded.placement());
    }
}
