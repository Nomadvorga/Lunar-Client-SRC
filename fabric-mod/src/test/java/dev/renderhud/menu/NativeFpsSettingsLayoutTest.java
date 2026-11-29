package dev.renderhud.menu;

import dev.renderhud.core.HudSettings;
import dev.renderhud.menu.ModBrowserLayout.Rect;
import dev.renderhud.menu.ModBrowserLayout.Transform;
import dev.renderhud.menu.NativeFpsSettingsLayout.Group;
import dev.renderhud.menu.NativeFpsSettingsLayout.Hit;
import dev.renderhud.menu.NativeFpsSettingsLayout.Row;
import dev.renderhud.menu.NativeFpsSettingsLayout.Section;
import dev.renderhud.menu.NativeFpsSettingsLayout.Target;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.ToDoubleFunction;

import static dev.renderhud.menu.NativeFpsSettingsLayout.*;
import static org.junit.jupiter.api.Assertions.*;

class NativeFpsSettingsLayoutTest {
    private static final double EPSILON = 1e-9;
    private static final Transform IDENTITY = new Transform(0, 0, 1);
    private static final Set<String> BOTH_GROUPS = Set.of("background", "border");
    private static final ToDoubleFunction<String> WIDTH = text -> text.length() * 3.5;

    @Test void fixedHeaderDescriptionAndViewportKeepConfirmedGeometry() {
        var layout = new NativeFpsSettingsLayout(IDENTITY, "", null, 0);
        assertSame(IDENTITY, layout.transform());
        assertSame(ModBrowserLayout.CONTENT, layout.panel());
        assertAll(
                () -> assertEquals(new Rect(110, 42.5, 377, 255), layout.panel()),
                () -> assertEquals(new Rect(114, 45.5, 21, 18), layout.back()),
                () -> assertEquals(new Rect(343, 48.5, 100, 14), layout.search()),
                () -> assertEquals(new Rect(465, 48.5, 14, 14), layout.resetAll()),
                () -> assertEquals(new Rect(447, 48.5, 14, 14), layout.resetPosition()),
                () -> assertEquals(new Rect(110, 85.5, 377, 199), layout.viewport()),
                () -> assertEquals(new Rect(481, 85.5, 4, 199), layout.scrollbar()),
                () -> assertEquals(layout.scrollbar(), layout.thumb()),
                () -> assertEquals(0, layout.scroll()),
                () -> assertEquals(0, layout.maxScroll()));
        assertHit(layout, 200, 70, Target.NONE, null);
        assertEquals(layout.rows(), layout(new HudSettings(), "", null, Set.of(), 0).rows());
    }

    @Test void defaultPageHasSourceOrderCategoriesAndCollapsedBackgroundInsteadOfLocalEditorFields() {
        var layout = layout(new HudSettings(), "", null, Set.of(), 0);
        assertIds(layout, "reverseOrder", "textShadow", "background", "textColor", "backgroundColor");
        assertEquals(List.of(new Section("GENERAL", new Rect(110, 99.5, 347, 12)),
                new Section("COLORS", new Rect(110, 125.5, 347, 12))), layout.sections());
        assertEquals(new Rect(125, 85.5, 173.5, 14), row(layout, "reverseOrder").bounds());
        assertEquals(new Rect(125, 111.5, 173.5, 14), row(layout, "textShadow").bounds());
        assertEquals(new Rect(298.5, 111.5, 173.5, 14), row(layout, "background").bounds());
        assertEquals(new Rect(125, 137.5, 347, 14), row(layout, "textColor").bounds());
        assertEquals(new Rect(125, 151.5, 347, 14), row(layout, "backgroundColor").bounds());
        Group background = group(layout, "background");
        assertFalse(background.expanded());
        assertEquals(row(layout, "background").bounds(), background.bounds());
        assertEquals(background.bounds(), background.header());
        assertNull(background.body());
        assertEquals(1, layout.groups().size());
        assertTrue(layout.row("unknown").isEmpty());
        assertTrue(layout.row(null).isEmpty());
        assertThrows(UnsupportedOperationException.class, () -> layout.rows().clear());
        assertThrows(UnsupportedOperationException.class, () -> layout.groups().clear());
        assertThrows(UnsupportedOperationException.class, () -> layout.sections().clear());
        for (Row row : layout.rows()) {
            assertSame(row, layout.row(row.option().id()).orElseThrow());
            assertSame(NativeFpsSettings.option(row.option().id()), row.option());
        }
        for (String id : List.of("enabled", "x", "y", "scale")) {
            assertTrue(layout(new HudSettings(), NativeFpsSettings.option(id).label(), null, BOTH_GROUPS, 100)
                    .rows().isEmpty(), id);
        }
    }

    @ParameterizedTest
    @CsvSource({"true,true,true", "true,true,false", "true,false,true", "true,false,false",
            "false,true,true", "false,true,false", "false,false,true", "false,false,false"})
    void backgroundBracketsAndBorderControlVisibilityBeforeSearch(boolean background, boolean brackets, boolean border) {
        HudSettings settings = new HudSettings();
        settings.background = background;
        settings.brackets = brackets;
        settings.border = border;
        var layout = layout(settings, "", null, BOTH_GROUPS, 0);
        assertTrue(layout.row("textShadow").isPresent(), "Text shadow has no background visibility guard");
        assertEquals(!background, layout.row("brackets").isPresent());
        assertEquals(!background && brackets, layout.row("bracketColor").isPresent());
        assertEquals(background, layout.row("backgroundColor").isPresent());
        assertEquals(background && border, layout.row("borderColor").isPresent());
        assertTrue(layout.row("textColor").isPresent());
        assertTrue(layout.row("borderThickness").isPresent(), "Expansion is independent of enabled state");
        for (String id : List.of("brackets", "bracketColor", "backgroundColor", "borderColor")) {
            var searched = layout(settings, id, id, BOTH_GROUPS, 100);
            assertEquals(layout.row(id).isPresent(), searched.row(id).isPresent(), id);
        }
    }

    @ParameterizedTest
    @CsvSource({"true,true,true", "true,true,false", "true,false,true", "true,false,false",
            "false,true,true", "false,true,false", "false,false,true", "false,false,false"})
    void fpsAnyFlagsPreserveTheSourcesAsymmetricStaticConditions(boolean background, boolean staticWidth,
                                                                boolean staticHeight) {
        HudSettings settings = new HudSettings();
        settings.background = background;
        settings.staticBackgroundWidth = staticWidth;
        settings.staticBackgroundHeight = staticHeight;
        var layout = layout(settings, "", null, BOTH_GROUPS, 0);
        assertTrue(group(layout, "background").expanded());
        assertTrue(group(layout, "border").expanded());
        assertTrue(layout.row("staticBackgroundWidth").isPresent());
        assertEquals(background, layout.row("staticBackgroundHeight").isPresent());
        assertEquals(staticWidth, layout.row("backgroundWidth").isPresent());
        assertEquals(staticHeight, layout.row("backgroundHeight").isPresent());
        assertTrue(layout.row("borderThickness").isPresent());
        if (!background) assertTrue(layout(settings, "staticBackgroundHeight", null, Set.of(), 0).rows().isEmpty());
        if (!staticWidth) assertTrue(layout(settings, "Background width", null, Set.of(), 0).row("backgroundWidth").isEmpty());
        if (!staticHeight) assertTrue(layout(settings, "Background height", null, Set.of(), 0).row("backgroundHeight").isEmpty());
    }

    @Test void expandedGroupsFlushOddTogglesAndUseLiteralNestedOffsetsAndComputedHeights() {
        var layout = layout(new HudSettings(), "", null, BOTH_GROUPS, 0);
        assertIds(layout, "reverseOrder", "textShadow", "background", "staticBackgroundWidth", "staticBackgroundHeight",
                "backgroundWidth", "backgroundHeight", "border", "borderThickness", "textColor", "backgroundColor");
        Group background = group(layout, "background"), border = group(layout, "border");
        assertEquals(new Rect(125, 125.5, 347, 98), background.bounds());
        assertEquals(new Rect(125, 125.5, 173.5, 14), background.header());
        assertEquals(new Rect(125, 140.5, 345, 83), background.body());
        assertEquals(background.header(), row(layout, "background").bounds());
        assertEquals(new Rect(129, 142.5, 163.5, 14), row(layout, "staticBackgroundWidth").bounds());
        assertEquals(new Rect(302.5, 142.5, 163.5, 14), row(layout, "staticBackgroundHeight").bounds());
        assertEquals(new Rect(129, 156.5, 345, 14), row(layout, "backgroundWidth").bounds());
        assertEquals(new Rect(129, 170.5, 345, 14), row(layout, "backgroundHeight").bounds());
        assertEquals(new Rect(129, 184.5, 337, 35), border.bounds());
        assertEquals(new Rect(129, 184.5, 168.5, 14), border.header());
        assertEquals(new Rect(129, 199.5, 335, 20), border.body());
        assertEquals(new Rect(133, 201.5, 335, 14), row(layout, "borderThickness").bounds());
        assertEquals(border.header(), row(layout, "border").bounds());
        assertEquals(new Rect(110, 223.5, 347, 12), layout.sections().getLast().bounds());
        assertEquals(178, row(layout, "backgroundColor").bounds().bottom() - layout.viewport().y());

        var one = layout(new HudSettings(), "", null, Set.of("background"), 0);
        assertEquals(77, group(one, "background").bounds().height());
        assertEquals(new Rect(129, 184.5, 163.5, 14), group(one, "border").bounds());
        assertFalse(group(one, "border").expanded());
        assertTrue(one.row("borderThickness").isEmpty());
        var closedAncestor = layout(new HudSettings(), "", null, Set.of("border"), 0);
        assertTrue(closedAncestor.row("border").isEmpty());
        assertFalse(group(closedAncestor, "background").expanded());
    }

    @Test void searchKeepsAncestorsExpandsRelevantGroupsAndOnlyKeepsNonemptySections() {
        var width = layout(new HudSettings(), "WÍD-TH", null, Set.of(), 0);
        assertIds(width, "background", "staticBackgroundWidth", "backgroundWidth");
        assertEquals(List.of(new Section("GENERAL", new Rect(110, 85.5, 347, 12))), width.sections());
        assertEquals(new Rect(125, 97.5, 347, 49), group(width, "background").bounds());
        assertEquals(new Rect(129, 114.5, 163.5, 14), row(width, "staticBackgroundWidth").bounds());
        assertEquals(new Rect(129, 128.5, 345, 14), row(width, "backgroundWidth").bounds());

        var thickness = layout(new HudSettings(), "borderThickness", null, Set.of(), 0);
        assertIds(thickness, "background", "border", "borderThickness");
        assertEquals(56, group(thickness, "background").bounds().height());
        assertEquals(new Rect(129, 114.5, 337, 35), group(thickness, "border").bounds());
        assertEquals(new Rect(133, 131.5, 335, 14), row(thickness, "borderThickness").bounds());
        assertTrue(thickness.groups().stream().allMatch(Group::expanded));

        var section = layout(new HudSettings(), "colors", null, Set.of(), 0);
        assertIds(section, "textColor", "backgroundColor");
        assertEquals(List.of(new Section("COLORS", new Rect(110, 85.5, 347, 12))), section.sections());
        var general = layout(new HudSettings(), "general", null, Set.of(), 0);
        assertEquals(List.of("GENERAL"), general.sections().stream().map(Section::label).toList());
        assertTrue(general.groups().stream().allMatch(Group::expanded));
        var groupMatch = layout(new HudSettings(), "background", null, Set.of(), 0);
        assertTrue(groupMatch.row("borderThickness").isPresent(), "Matching a group includes its visible subtree");
        assertTrue(groupMatch.row("textShadow").isEmpty());
        var topLevel = layout(new HudSettings(), "Reverse Order", null, Set.of(), 0);
        assertIds(topLevel, "reverseOrder");
        assertTrue(topLevel.sections().isEmpty());
        var empty = layout(new HudSettings(), "no-such-setting", "textColor", BOTH_GROUPS, 100);
        assertTrue(empty.rows().isEmpty());
        assertTrue(empty.groups().isEmpty());
        assertTrue(empty.sections().isEmpty());
        assertEquals(0, empty.scroll());
        assertEquals(empty.scrollbar(), empty.thumb());
        assertEquals(layout(new HudSettings(), "", null, Set.of(), 0).rows(),
                layout(new HudSettings(), null, null, Set.of(), 0).rows());
    }
    @ParameterizedTest
    @CsvSource({"40,250.666666666667,190.666666666667", "150,296.666666666667,134.666666666667"})
    void measuredLabelsPositionSliderCenterTravelWhileNumericParentKeepsItsExtraEightUnits(
            double labelWidth, double trackX, double trackWidth) {
        ToDoubleFunction<String> metrics = text -> text.equals(NativeFpsSettings.option("borderThickness").label()) ? labelWidth : 9;
        var layout = new NativeFpsSettingsLayout(IDENTITY, "borderThickness", null, 0,
                new HudSettings(), Set.of(), metrics);
        Row row = row(layout, "borderThickness");
        assertEquals(new Rect(133, 131.5, 335, 14), row.bounds());
        assertRect(new Rect(trackX, 131.5, trackWidth, 14), row.control());
        assertRect(new Rect(219.666666666667, 132.5, 21, 12), row.value());
        assertEquals(new Rect(451, 134.5, 8, 8), row.reset());
        assertTrue(row.value().right() < row.control().x());
        assertTrue(row.control().right() < row.reset().x());
        assertHit(layout, row.value(), Target.VALUE, "borderThickness");
        assertHit(layout, row.control(), Target.SLIDER, "borderThickness");
        assertHit(layout, row.reset(), Target.RESET_OPTION, "borderThickness");
        assertHit(layout, row.control().x(), 138.5, Target.SLIDER, "borderThickness");
        assertHit(layout, row.control().x() - .001, 138.5, Target.NONE, null);
        assertHit(layout, row.control().right(), 138.5, Target.NONE, null);
        assertHit(layout, row.value().right(), 138.5, Target.NONE, null);
        assertHit(layout, row.reset().right(), 138.5, Target.NONE, null);
        assertHit(layout, row.control().x() + 1, row.bounds().bottom(), Target.NONE, null);
    }

    @ParameterizedTest
    @CsvSource({"0,16", "9,21", "100,60"})
    void numericValueHitWidthMeasuresTheCurrentValueAndClampsToSourceLimits(double measured, double expected) {
        var layout = new NativeFpsSettingsLayout(IDENTITY, "borderThickness", null, 0,
                new HudSettings(), Set.of(), text -> text.equals("0.5") ? measured : 40);
        Rect value = row(layout, "borderThickness").value();
        assertEquals(expected, value.width());
        assertEquals(240.666666666667, value.right(), EPSILON);
        assertHit(layout, value, Target.VALUE, "borderThickness");
    }

    @Test void anOverwideFontMetricStillLeavesSafePositiveSliderTravel() {
        var layout = new NativeFpsSettingsLayout(IDENTITY, "borderThickness", null, 0,
                new HudSettings(), Set.of(), text -> 10000);
        Row slider = row(layout, "borderThickness");
        assertEquals(1, slider.control().width(), EPSILON);
        assertTrue(slider.control().right() < slider.reset().x());
        assertHit(layout, slider.control(), Target.SLIDER, "borderThickness");
    }

    @Test void plainBooleanUsesItsWholeHalfWidthAndGroupToggleAndExpansionAreSeparateActions() {
        var layout = layout(new HudSettings(), "", null, Set.of(), 0);
        Row shadow = row(layout, "textShadow");
        assertEquals(shadow.bounds(), shadow.control());
        assertNull(shadow.reset());
        assertNull(shadow.value());
        assertHit(layout, shadow.control(), Target.OPTION, "textShadow");
        Group background = group(layout, "background");
        Row toggle = row(layout, "background");
        assertEquals(new Rect(298.5, 111.5, 32, 14), toggle.control());
        assertNull(toggle.reset());
        assertNull(toggle.expanded(), "Row.expanded is exclusively a color-picker area");
        assertHit(layout, toggle.control(), Target.OPTION, "background");
        assertHit(layout, toggle.control().right(), toggle.bounds().y() + 7, Target.EXPAND_GROUP, "background");
        assertHit(layout, background.header().right() - .001, toggle.bounds().y() + 7, Target.EXPAND_GROUP, "background");
        assertHit(layout, background.header().right(), toggle.bounds().y() + 7, Target.NONE, null);

        var nested = layout(new HudSettings(), "borderThickness", null, Set.of(), 0);
        for (Group group : nested.groups()) {
            assertHit(nested, row(nested, group.id()).control(), Target.OPTION, group.id());
            assertHit(nested, group.header().x() + 40, group.header().y() + 7, Target.EXPAND_GROUP, group.id());
            assertHit(nested, group.header().right(), group.header().y() + 7, Target.NONE, null);
            assertHit(nested, group.body().x() + 1, group.body().y() + .5, Target.NONE, null);
        }
        assertHit(nested, row(nested, "borderThickness").control(), Target.SLIDER, "borderThickness");
    }

    @ParameterizedTest
    @ValueSource(strings = {"textColor", "bracketColor", "backgroundColor", "borderColor"})
    void nativeColorHeadersAndEightyUnitPickersUseOriginalOffsetsAndTwelvePresetHits(String id) {
        HudSettings settings = new HudSettings();
        settings.background = !id.equals("bracketColor");
        settings.border = true;
        var layout = layout(settings, id, id, Set.of(), 0);
        Row color = row(layout, id);
        Rect bounds = new Rect(125, 97.5, 347, 14);
        assertEquals(bounds, color.bounds());
        assertEquals(new Rect(388, 99.5, 10, 10), color.control());
        assertEquals(new Rect(404, 100, 45, 10), color.value());
        assertEquals(new Rect(462, 97.5, 10, 14), color.reset());
        assertEquals(new Rect(125, 111.5, 347, 66), color.expanded());
        assertEquals(new Rect(244, 112.5, 112, 58), saturation(color));
        assertEquals(new Rect(364, 112.5, 7, 58), hue(color));
        assertEquals(new Rect(378, 112.5, 7, 58), alpha(color));
        assertEquals(80, color.expanded().bottom() - bounds.y());
        assertHit(layout, color.control(), Target.OPTION, id);
        assertHit(layout, color.value(), Target.VALUE, id);
        assertHit(layout, color.reset(), Target.RESET_OPTION, id);
        assertHit(layout, bounds.x() + 1, bounds.y() + 7, Target.OPTION, id);
        assertHit(layout, saturation(color), Target.COLOR_SV, id);
        assertHit(layout, hue(color), Target.COLOR_HUE, id);
        assertHit(layout, alpha(color), Target.COLOR_ALPHA, id);

        List<Rect> presets = presets(color);
        assertEquals(12, presets.size());
        assertEquals(new Rect(396.5, 112.5, 8, 8), presets.getFirst());
        assertEquals(new Rect(406.5, 162.5, 8, 8), presets.getLast());
        assertThrows(UnsupportedOperationException.class, presets::clear);
        for (int index = 0; index < presets.size(); index++) {
            assertEquals(new Rect(396.5 + 10 * (index % 2), 112.5 + 10 * (index / 2), 8, 8), presets.get(index));
            assertHit(layout, presets.get(index), new Hit(Target.COLOR_PRESET, id, index));
        }
        assertHit(layout, 405.5, 116, Target.NONE, null); // Two-unit preset gap.
        assertHit(layout, 130, 130, Target.NONE, null); // Unsupported source chroma area.
        assertHit(layout, 427, 130, Target.NONE, null); // Empty source recent/favorite slots.
        assertHit(layout, saturation(color).right(), 130, Target.NONE, null);
        assertHit(layout, hue(color).right(), 130, Target.NONE, null);
        assertHit(layout, alpha(color).right(), 130, Target.NONE, null);
    }

    @Test void colorExpansionAddsOnlySixtySixAndClosedOrUnavailablePickersHaveNoHitRegions() {
        var closed = layout(new HudSettings(), "", null, Set.of(), 0);
        var open = layout(new HudSettings(), "", "textColor", Set.of(), 0);
        assertEquals(row(closed, "textColor").bounds(), row(open, "textColor").bounds());
        assertEquals(row(closed, "backgroundColor").bounds().y() + 66, row(open, "backgroundColor").bounds().y());
        assertNull(saturation(row(closed, "textColor")));
        assertNull(hue(row(closed, "textColor")));
        assertNull(alpha(row(closed, "textColor")));
        assertTrue(presets(row(closed, "textColor")).isEmpty());
        var isolatedClosed = layout(new HudSettings(), "textColor", null, Set.of(), 0);
        Row expanded = row(layout(new HudSettings(), "textColor", "textColor", Set.of(), 0), "textColor");
        for (Rect rect : List.of(saturation(expanded), hue(expanded), alpha(expanded), presets(expanded).getFirst())) {
            assertHit(isolatedClosed, rect, Target.NONE, null);
        }
        for (String unavailable : new String[]{null, "unknown", "background", "bracketColor", "borderColor"}) {
            assertTrue(layout(new HudSettings(), "", unavailable, Set.of(), 0).rows().stream()
                    .allMatch(row -> row.expanded() == null));
        }
        assertEquals(new Hit(Target.NONE, null, -1), new Hit(Target.NONE));
        assertEquals(new Hit(Target.OPTION, "background", -1), new Hit(Target.OPTION, "background"));
    }
    @Test void scrollingMovesRowsGroupsSectionsAndPickerPartsTogetherButLeavesHeaderAndClipFixed() {
        var top = rich(IDENTITY, 0);
        var moved = rich(IDENTITY, 37.25);
        assertEquals(12, moved.rows().size(), "Off-clip rows remain available to the renderer");
        assertEquals(top.panel(), moved.panel());
        assertEquals(top.back(), moved.back());
        assertEquals(top.search(), moved.search());
        assertEquals(top.resetAll(), moved.resetAll());
        assertEquals(top.resetPosition(), moved.resetPosition());
        assertEquals(top.viewport(), moved.viewport());
        assertEquals(top.scrollbar(), moved.scrollbar());
        for (Row before : top.rows()) {
            Row after = row(moved, before.option().id());
            assertShifted(before.bounds(), after.bounds(), 37.25);
            assertShifted(before.control(), after.control(), 37.25);
            assertShifted(before.value(), after.value(), 37.25);
            assertShifted(before.reset(), after.reset(), 37.25);
            assertShifted(before.expanded(), after.expanded(), 37.25);
        }
        for (Group before : top.groups()) {
            Group after = group(moved, before.id());
            assertShifted(before.bounds(), after.bounds(), 37.25);
            assertShifted(before.header(), after.header(), 37.25);
            assertShifted(before.body(), after.body(), 37.25);
            assertEquals(before.expanded(), after.expanded());
        }
        for (int index = 0; index < top.sections().size(); index++) {
            assertShifted(top.sections().get(index).bounds(), moved.sections().get(index).bounds(), 37.25);
        }
        Row before = row(top, "textColor"), after = row(moved, "textColor");
        assertShifted(saturation(before), saturation(after), 37.25);
        assertShifted(hue(before), hue(after), 37.25);
        assertShifted(alpha(before), alpha(after), 37.25);
        for (int index = 0; index < 12; index++) assertShifted(presets(before).get(index), presets(after).get(index), 37.25);
    }

    @ParameterizedTest
    @CsvSource({"-100,0", "0,0", "17.25,17.25", "59,59", "60,59", "1.7976931348623157E308,59"})
    void scrollClampsAgainstSourcePackedContentHeight(double requested, double expected) {
        var layout = rich(IDENTITY, requested);
        assertEquals(59, layout.maxScroll());
        assertEquals(expected, layout.scroll());
        assertEquals(85.5 - expected, row(layout, "reverseOrder").bounds().y());
        assertEquals(343.5 - expected, row(layout, "borderColor").bounds().bottom());
    }

    @ParameterizedTest
    @ValueSource(doubles = {Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY})
    void nonfiniteScrollAndPointerCoordinatesCannotCreateInvalidGeometryOrActions(double value) {
        var layout = rich(IDENTITY, value);
        assertEquals(0, layout.scroll());
        assertEquals(59, layout.maxScroll());
        assertEquals(rich(IDENTITY, 0).rows(), layout.rows());
        assertTrue(Double.isFinite(layout.thumb().height()));
        assertEquals(new Hit(Target.NONE), layout.hitTest(value, 100));
        assertEquals(new Hit(Target.NONE), layout.hitTest(200, value));
    }

    @Test void collapsingFilteringAndChangingVisibilityReclampOldScrollAndThumb() {
        var bottom = rich(IDENTITY, 1000);
        assertEquals(bottom.viewport().bottom(), row(bottom, "borderColor").bounds().bottom());
        HudSettings settings = new HudSettings();
        settings.border = true;
        var colorClosed = layout(settings, "", null, BOTH_GROUPS, bottom.scroll());
        var groupsClosed = layout(settings, "", "textColor", Set.of(), bottom.scroll());
        var filtered = layout(settings, "Text color", "textColor", BOTH_GROUPS, bottom.scroll());
        for (var layout : List.of(colorClosed, groupsClosed, filtered)) {
            assertEquals(0, layout.maxScroll());
            assertEquals(0, layout.scroll());
            assertEquals(layout.scrollbar(), layout.thumb());
        }
        settings.background = false;
        var hidden = layout(settings, "backgroundColor", "backgroundColor", BOTH_GROUPS, bottom.scroll());
        assertTrue(hidden.rows().isEmpty());
        assertTrue(hidden.sections().isEmpty());
        assertEquals(0, hidden.scroll());
    }

    @Test void scrollbarThumbIsProportionalAndReachesBothTrackEnds() {
        var top = rich(IDENTITY, 0);
        var middle = rich(IDENTITY, 29.5);
        var bottom = rich(IDENTITY, 59);
        double height = 39601.0 / 258;
        for (var layout : List.of(top, middle, bottom)) {
            assertEquals(481, layout.thumb().x());
            assertEquals(4, layout.thumb().width());
            assertEquals(height, layout.thumb().height(), EPSILON);
        }
        assertEquals(85.5, top.thumb().y());
        assertEquals(85.5 + (199 - height) / 2, middle.thumb().y(), EPSILON);
        assertEquals(284.5, bottom.thumb().bottom(), EPSILON);
    }

    @Test void fixedHeaderWinsAndTopClipRejectsHiddenGroupHeadersAndPartialBooleanControls() {
        var layout = rich(new Transform(23, -9, .73), 59);
        assertTrue(row(layout, "textShadow").control().contains(130, 55.5));
        assertHit(layout, 130, 55.5, Target.BACK, null);
        assertHit(layout, layout.search(), Target.SEARCH, null);
        assertHit(layout, layout.resetPosition(), Target.RESET_POSITION, null);
        assertHit(layout, layout.resetAll(), Target.RESET_ALL, null);
        assertHit(layout, row(layout, "reverseOrder").control(), Target.NONE, null);
        assertHit(layout, row(layout, "background").control(), Target.NONE, null);
        assertHit(layout, group(layout, "background").header().x() + 40, 73, Target.NONE, null);
        Row partial = row(layout, "staticBackgroundWidth");
        assertEquals(83.5, partial.bounds().y());
        assertHit(layout, partial.control().x() + 1, 85.499, Target.NONE, null);
        assertHit(layout, partial.control().x() + 1, 85.5, Target.OPTION, "staticBackgroundWidth");
        assertHit(layout, 109.999, 90, Target.NONE, null);
        assertHit(layout, layout.viewport().right(), 90, Target.NONE, null);
        assertHit(layout, layout.scrollbar(), Target.NONE, null);
        assertHit(layout, 126, 86, Target.NONE, null); // Painted background body is not an action.
    }

    @Test void bottomClipAppliesToAllPickerPartsPresetsAndOffscreenRows() {
        var layout = rich(IDENTITY, 0);
        Row color = row(layout, "textColor");
        for (Rect component : List.of(saturation(color), hue(color), alpha(color))) {
            Target target = component.equals(saturation(color)) ? Target.COLOR_SV
                    : component.equals(hue(color)) ? Target.COLOR_HUE : Target.COLOR_ALPHA;
            assertTrue(component.bottom() > layout.viewport().bottom());
            assertHit(layout, component.x() + 1, 284.499, target, "textColor");
            assertHit(layout, component.x() + 1, 284.5, Target.NONE, null);
        }
        Rect partialPreset = presets(color).get(6);
        assertHit(layout, partialPreset.x() + 1, 284.499, new Hit(Target.COLOR_PRESET, "textColor", 6));
        assertHit(layout, partialPreset.x() + 1, 284.5, Target.NONE, null);
        assertHit(layout, presets(color).get(8), Target.NONE, null);
        for (String id : List.of("backgroundColor", "borderColor")) {
            Row hidden = row(layout, id);
            assertHit(layout, hidden.bounds(), Target.NONE, null);
            assertHit(layout, hidden.control(), Target.NONE, null);
            assertHit(layout, hidden.value(), Target.NONE, null);
            assertHit(layout, hidden.reset(), Target.NONE, null);
        }
        var bottom = rich(IDENTITY, 59);
        Row last = row(bottom, "borderColor");
        assertHit(bottom, last.bounds().x() + 1, last.bounds().bottom() - .001, Target.OPTION, "borderColor");
        assertHit(bottom, last.bounds().x() + 1, last.bounds().bottom(), Target.NONE, null);
    }

    @Test void filteredAndCollapsedDescendantsCannotReceiveOldRowOrPickerHits() {
        var expanded = rich(IDENTITY, 0);
        var empty = layout(new HudSettings(), "no-such-setting", "textColor", BOTH_GROUPS, 0);
        for (Row row : expanded.rows()) {
            assertHit(empty, row.control(), Target.NONE, null);
            if (row.reset() != null) assertHit(empty, row.reset(), Target.NONE, null);
            if (row.value() != null) assertHit(empty, row.value(), Target.NONE, null);
        }
        var closed = layout(new HudSettings(), "", null, Set.of(), 0);
        assertTrue(closed.row("borderThickness").isEmpty());
        assertHit(closed, row(expanded, "borderThickness").control(), Target.NONE, null);
        Row color = row(expanded, "textColor");
        assertHit(empty, saturation(color), Target.NONE, null);
        assertHit(empty, presets(color).getFirst(), Target.NONE, null);
        assertHit(empty, empty.search(), Target.SEARCH, null);
    }

    @ParameterizedTest
    @CsvSource({"1920,1080,2", "320,180,1", "100,700,1", "1000,120,1", "1,1,1",
            "0.01,0.01,1", "480,300,0.666666666666667"})
    void transformedAndTinyViewportsUseTheBrowserInverseForGroupsSlidersColorsAndPresets(
            double width, double height, double preferredScale) {
        Transform transform = ModBrowserLayout.fit(width, height, preferredScale);
        var layout = rich(transform, 59);
        assertSame(transform, layout.transform());
        assertTrue(transform.scale() > 0 && transform.scale() <= preferredScale);
        assertHit(layout, layout.back(), Target.BACK, null);
        assertHit(layout, layout.search(), Target.SEARCH, null);
        assertHit(layout, layout.resetAll(), Target.RESET_ALL, null);
        assertHit(layout, layout.resetPosition(), Target.RESET_POSITION, null);
        Row slider = row(layout, "backgroundWidth");
        assertHit(layout, slider.control(), Target.SLIDER, "backgroundWidth");
        assertHit(layout, slider.value(), Target.VALUE, "backgroundWidth");
        assertHit(layout, slider.reset(), Target.RESET_OPTION, "backgroundWidth");
        Group border = group(layout, "border");
        assertHit(layout, border.header().x() + 40, border.header().y() + 7, Target.EXPAND_GROUP, "border");
        Row color = row(layout, "textColor");
        assertHit(layout, saturation(color), Target.COLOR_SV, "textColor");
        assertHit(layout, hue(color), Target.COLOR_HUE, "textColor");
        assertHit(layout, alpha(color), Target.COLOR_ALPHA, "textColor");
        assertHit(layout, presets(color).getLast(), new Hit(Target.COLOR_PRESET, "textColor", 11));
        assertHit(layout, row(layout, "borderColor").control(), Target.OPTION, "borderColor");
        assertHit(layout, 200, 85.4, Target.NONE, null);
        assertHit(layout, 200, 284.6, Target.NONE, null);
    }

    @Test void layoutIsASnapshotOfMutableSettingsAndExpansionInput() {
        HudSettings settings = new HudSettings();
        Set<String> expanded = new HashSet<>(BOTH_GROUPS);
        var layout = layout(settings, "", null, expanded, 0);
        List<Row> rows = List.copyOf(layout.rows());
        List<Group> groups = List.copyOf(layout.groups());
        settings.background = false;
        settings.staticBackgroundWidth = false;
        expanded.clear();
        assertEquals(rows, layout.rows());
        assertEquals(groups, layout.groups());
        assertTrue(layout.row("backgroundWidth").isPresent());
        assertTrue(group(layout, "background").expanded());
    }

    private static NativeFpsSettingsLayout layout(HudSettings settings, String query, String expandedColor,
                                                 Set<String> groups, double scroll) {
        return new NativeFpsSettingsLayout(IDENTITY, query, expandedColor, scroll, settings, groups, WIDTH);
    }

    private static NativeFpsSettingsLayout rich(Transform transform, double scroll) {
        HudSettings settings = new HudSettings();
        settings.border = true;
        return new NativeFpsSettingsLayout(transform, "", "textColor", scroll, settings, BOTH_GROUPS, WIDTH);
    }

    private static Row row(NativeFpsSettingsLayout layout, String id) {
        return layout.row(id).orElseThrow();
    }

    private static Group group(NativeFpsSettingsLayout layout, String id) {
        return layout.groups().stream().filter(group -> group.id().equals(id)).findFirst().orElseThrow();
    }

    private static void assertIds(NativeFpsSettingsLayout layout, String... ids) {
        assertEquals(List.of(ids), layout.rows().stream().map(row -> row.option().id()).toList());
        assertEquals(ids.length, layout.rows().stream().map(row -> row.option().id()).distinct().count());
    }

    private static void assertRect(Rect expected, Rect actual) {
        assertNotNull(actual);
        assertEquals(expected.x(), actual.x(), EPSILON);
        assertEquals(expected.y(), actual.y(), EPSILON);
        assertEquals(expected.width(), actual.width(), EPSILON);
        assertEquals(expected.height(), actual.height(), EPSILON);
    }

    private static void assertShifted(Rect original, Rect moved, double scroll) {
        if (original == null) assertNull(moved);
        else assertRect(new Rect(original.x(), original.y() - scroll, original.width(), original.height()), moved);
    }

    private static void assertHit(NativeFpsSettingsLayout layout, Rect rect, Target target, String id) {
        assertHit(layout, rect, new Hit(target, id));
    }

    private static void assertHit(NativeFpsSettingsLayout layout, Rect rect, Hit hit) {
        assertHit(layout, rect.x() + rect.width() / 2, rect.y() + rect.height() / 2, hit);
    }

    private static void assertHit(NativeFpsSettingsLayout layout, double x, double y, Target target, String id) {
        assertHit(layout, x, y, new Hit(target, id));
    }

    private static void assertHit(NativeFpsSettingsLayout layout, double x, double y, Hit hit) {
        Transform transform = layout.transform();
        assertEquals(hit, layout.hitTest(transform.x() + x * transform.scale(), transform.y() + y * transform.scale()),
                "Logical hit at (" + x + ", " + y + ")");
    }
}
