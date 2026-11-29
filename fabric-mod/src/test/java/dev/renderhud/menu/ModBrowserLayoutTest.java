package dev.renderhud.menu;

import dev.renderhud.menu.ModBrowserLayout.Category;
import dev.renderhud.menu.ModBrowserLayout.Rect;
import dev.renderhud.menu.ModBrowserLayout.Target;
import dev.renderhud.menu.ModBrowserLayout.View;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Locale;
import java.util.Map;
import java.util.Set;

import static dev.renderhud.menu.ModBrowserLayout.*;
import static org.junit.jupiter.api.Assertions.*;

class ModBrowserLayoutTest {
    private static final double EPSILON = 1e-9;

    private ModBrowserLayout layout(double width, double height, double scale, View view) {
        // Deterministic font fixture; production passes recovered half-scale Roboto metrics.
        return new ModBrowserLayout(width, height, scale, view, text -> text.length() * 3.0);
    }

    @Test void recoveredWindowContentCardAndSidebarAreNotASettingsOverlay() {
        var layout = layout(1000, 700, 1, View.CARDS);
        assertAll(
                () -> assertEquals(new Rect(0, 0, 492, 303), WINDOW),
                () -> assertEquals(new Rect(110, 42.5, 377, 255), CONTENT),
                () -> assertEquals(new Rect(468, 8, 16, 16), CLOSE),
                () -> assertEquals(new Rect(0, 42, 105, 16), PROFILE),
                () -> assertEquals(new Rect(8, 287.5, 88, 11), EDIT_HUD),
                () -> assertEquals(new Rect(110, 64.5, 115, 112), layout.card(0)),
                () -> assertEquals(new Rect(233, 64.5, 115, 112), layout.card(1)),
                () -> assertEquals(new Rect(356, 64.5, 115, 112), layout.card(2)),
                 () -> assertEquals(new Rect(110, 184.5, 115, 112), layout.card(3)),
                 () -> assertEquals(new Rect(110, 136.5, 115, 20), layout.cardSettings(0)),
                 () -> assertEquals(new Rect(110, 156.5, 115, 20), layout.cardToggle(0)),
                 () -> assertEquals(new Rect(110, 64.5, 377, 233), layout.cardViewport()));
    }

    @Test void compactViewRetainsThreeColumnsAndSeparatesCogFromToggle() {
        var layout = layout(1000, 700, 1, View.COMPACT);
        assertEquals(new Rect(110, 64.5, 115, 22), layout.card(0));
        assertEquals(new Rect(110, 94.5, 115, 22), layout.card(3));
        assertEquals(new Rect(203, 64.5, 22, 22), layout.cardSettings(0));
        assertEquals(new Rect(110, 64.5, 93, 22), layout.cardToggle(0));
        assertThrows(IllegalArgumentException.class, () -> layout.card(-1));
    }

    @Test void tabAndSearchGeometryUsesOriginalTextWidthPlusPaddingRules() {
        var layout = layout(1000, 700, 1, View.CARDS);
        var tabs = layout.headerTabs();
        assertEquals(16, tabs.getFirst().height());
        assertEquals(8, tabs.getFirst().y());
        assertEquals(246, (tabs.getFirst().x() + tabs.getLast().right()) / 2);
        assertEquals(8, tabs.get(1).x() - tabs.getFirst().right());
        assertEquals(new Rect(110, 43.5, 31, 14), layout.categories().get(Category.ALL));
        assertEquals(4, layout.categories().get(Category.NEW).x() - layout.categories().get(Category.ALL).right());
        assertEquals(2, layout.sortButton().x() - layout.viewButton().right());
        assertEquals(2, layout.search().x() - layout.sortButton().right());
        assertEquals(CONTENT.right() - 2, layout.search().right());
        assertTrue(layout.search().width() > 0);
        assertEquals("M O D S", spaced("MODS"));
    }

    @Test void defaultNativeScaleIsTwoPhysicalPixelsPerLogicalUnitAtGuiScaleThree() {
        var layout = layout(480, 300, 2.0 / 3, View.CARDS);
        Rect window = layout.transform().toViewport(WINDOW);
        assertEquals(984, window.width() * 3, EPSILON);
        assertEquals(606, window.height() * 3, EPSILON);
        assertEquals(76, window.x(), EPSILON);
        assertEquals(49, window.y(), EPSILON);
    }

    @Test void categoryWidthsMeasureLocalizedTitleCaseEvenThoughTheCaptionIsUppercase() {
        var layout = new ModBrowserLayout(1000, 700, 1, View.CARDS,
                text -> text.chars().map(c -> Character.isUpperCase(c) ? 4 : 2).sum());
        assertEquals(28, layout.categories().get(Category.HUD).width()); // "H u d" + 16, not "H U D".
    }

    @ParameterizedTest
    @CsvSource({"1920,1080,2", "320,180,1", "100,700,1", "1000,120,1", "1,1,1"})
    void viewportFitKeepsAspectRatioBorderAndInverseHitCoordinates(double width, double height, double scale) {
        var layout = layout(width, height, scale, View.CARDS);
        var t = layout.transform();
        Rect frame = t.toViewport(WINDOW);
        assertTrue(t.scale() > 0 && t.scale() <= scale);
        assertTrue(frame.x() - t.scale() >= -EPSILON);
        assertTrue(frame.right() + t.scale() <= width + EPSILON);
        assertTrue(frame.y() >= -EPSILON && frame.bottom() <= height + EPSILON);
        assertEquals(492.0 / 303, frame.width() / frame.height(), EPSILON);
        assertHit(layout, layout.cardSettings(0), Target.FPS_SETTINGS, "", Category.ALL);
        assertHit(layout, layout.cardToggle(0), Target.FPS_TOGGLE, "", Category.ALL);
    }

    @Test void invalidViewportStillProducesFinitePositiveTransform() {
        var t = fit(Double.NaN, Double.NEGATIVE_INFINITY, -1);
        assertTrue(Double.isFinite(t.x()) && Double.isFinite(t.y()));
        assertTrue(Double.isFinite(t.scale()) && t.scale() > 0);
    }

    @Test void everyPublicBrowserActionUsesTheSameTransformedHitboxes() {
        var layout = layout(713, 405, .83, View.CARDS);
        assertHit(layout, CLOSE, Target.CLOSE, "", Category.ALL);
        assertHit(layout, EDIT_HUD, Target.EDIT_HUD, "", Category.ALL);
        assertHit(layout, PROFILE, Target.PROFILE, "", Category.ALL);
        assertHit(layout, layout.headerTabs().get(0), Target.MODS_TAB, "", Category.ALL);
        assertHit(layout, layout.headerTabs().get(1), Target.SETTINGS_TAB, "", Category.ALL);
        assertHit(layout, layout.headerTabs().get(2), Target.WAYPOINTS_TAB, "", Category.ALL);
        assertHit(layout, layout.search(), Target.SEARCH, "", Category.ALL);
        assertHit(layout, layout.viewButton(), Target.VIEW_MODE, "", Category.ALL);
        assertHit(layout, layout.sortButton(), Target.SORT_MODE, "", Category.ALL);
        for (Category category : Category.values()) {
            Rect r = layout.transform().toViewport(layout.categories().get(category));
            var hit = layout.hitTest(r.x() + r.width() / 2, r.y() + r.height() / 2, "", Category.ALL, true);
            assertEquals(Target.CATEGORY, hit.target());
            assertEquals(category, hit.category());
        }
        assertEquals(Target.NONE, layout.hitTest(-1, -1, "", Category.ALL, true).target());
    }

    @Test void halfOpenEdgesDoNotToggleAndOpenSettingsTogether() {
        var layout = layout(1000, 700, 1, View.COMPACT);
        var t = layout.transform();
        double x = t.x() + 203, y = t.y() + 75;
        assertEquals(Target.FPS_TOGGLE, layout.hitTest(x - .001, y, "", Category.HUD, false).target());
        assertEquals(Target.FPS_SETTINGS, layout.hitTest(x, y, "", Category.HUD, false).target());
        assertEquals(Target.NONE, layout.hitTest(t.x() + 225, y, "", Category.HUD, false).target());
        assertFalse(new Rect(1, 2, 3, 4).contains(Double.NaN, 3));
    }

    @Test void onlyInstalledFpsIsAdvertisedAndItsEnabledStateIsLive() {
        var enabled = installedMods(true);
        var disabled = installedMods(false);
        assertEquals(1, enabled.size());
        assertEquals("fps", enabled.getFirst().id());
        assertEquals("FPS", enabled.getFirst().name());
        assertTrue(enabled.getFirst().enabled());
        assertFalse(disabled.getFirst().enabled());
        assertEquals(1, visibleMods("", Category.HUD, false).size());
        assertThrows(UnsupportedOperationException.class, () -> enabled.clear());
    }

    @ParameterizedTest
    @CsvSource({"FPS,true", "fPs,true", "fps counter,true", "frames per second,true", "framerate,true",
            "F-P-S,true", "FṔS,true", "coordinates,false", "waypoints,false", "fps.not-installed,false"})
    void searchFiltersInstalledNamesAndKeywords(String query, boolean present) {
        assertEquals(present, !visibleMods(query, Category.ALL, true).isEmpty());
    }

    @Test void filtersIntersectAndHiddenCardsCannotBeActivated() {
        var layout = layout(1000, 700, 1, View.CARDS);
        for (Category category : new Category[]{Category.NEW, Category.SERVER, Category.MECHANIC}) {
            assertTrue(visibleMods("fps", category, true).isEmpty());
            assertHit(layout, layout.cardToggle(0), Target.NONE, "fps", category);
            assertHit(layout, layout.cardSettings(0), Target.NONE, "fps", category);
        }
        assertHit(layout, layout.cardToggle(0), Target.NONE, "coordinates", Category.ALL);
        assertHit(layout, layout.cardSettings(0), Target.FPS_SETTINGS, "fps", Category.HUD);
        assertEquals(1, visibleMods(null, Category.ALL, true).size());
        assertEquals(1, visibleMods("   ", Category.ALL, true).size());
    }

    @Test void moduleCardsUseTheirOwnGeometryAndCarryTheirModuleId() {
        var layout = layout(1000, 700, 1, View.CARDS);
        assertEquals(2, installedMods(false, true).size());
        assertEquals("coordinates", visibleMods("coordinates", Category.ALL, false, true).getFirst().id());

        Rect settings = layout.transform().toViewport(layout.cardSettings(1));
        var settingsHit = layout.hitTest(settings.x() + settings.width() / 2,
                settings.y() + settings.height() / 2, "", Category.ALL, false, true);
        assertEquals(Target.CARD_SETTINGS, settingsHit.target());
        assertEquals("coordinates", settingsHit.modId());

        Rect toggle = layout.transform().toViewport(layout.cardToggle(1));
        var toggleHit = layout.hitTest(toggle.x() + toggle.width() / 2,
                toggle.y() + toggle.height() / 2, "", Category.ALL, false, true);
        assertEquals(Target.CARD_TOGGLE, toggleHit.target());
        assertEquals("coordinates", toggleHit.modId());
    }

    @Test void scalarHudCardsParticipateInSearchAndLiveCardHits() {
        var layout = layout(1000, 700, 1, View.CARDS);
        Set<String> modules = Set.of("clock", "memory", "day-counter", "armor-status", "playtime");
        Map<String, Boolean> enabled = Map.of("clock", true, "memory", false, "day-counter", true, "armor-status", false, "playtime", false);
        assertEquals(7, installedMods(true, true, modules, enabled).size());
        assertEquals("day-counter", visibleMods("days", Category.HUD, true, true, modules, enabled)
                .getFirst().id());

        Rect settings = layout.transform().toViewport(layout.cardSettings(4));
        var hit = layout.hitTest(settings.x() + settings.width() / 2,
                settings.y() + settings.height() / 2, "", Category.ALL, true, true, modules, enabled);
        assertEquals(Target.CARD_SETTINGS, hit.target());
        assertEquals("day-counter", hit.modId());

        Rect armorSettings = layout.transform().toViewport(layout.cardSettings(5));
        var armorHit = layout.hitTest(armorSettings.x() + armorSettings.width() / 2,
                armorSettings.y() - 120 + armorSettings.height() / 2, "", Category.ALL, true, true,
                modules, enabled, 120);
        assertEquals(Target.CARD_SETTINGS, armorHit.target());
        assertEquals("armor-status", armorHit.modId());

        Rect playtimeSettings = layout.transform().toViewport(layout.cardSettings(6));
        var playtimeHit = layout.hitTest(playtimeSettings.x() + playtimeSettings.width() / 2,
                playtimeSettings.y() - 120 + playtimeSettings.height() / 2, "", Category.ALL, true, true,
                modules, enabled, 120);
        assertEquals(Target.CARD_SETTINGS, playtimeHit.target());
        assertEquals("playtime", playtimeHit.modId());
    }

    @Test void cardsOutsideTheViewportAreNotClickableUntilScrolledIntoIt() {
        var layout = layout(1000, 700, 1, View.CARDS);
        Set<String> modules = Set.of("clock", "memory", "day-counter", "armor-status", "playtime", "f3-display", "direction-hud");
        Map<String, Boolean> enabled = Map.of("clock", true, "memory", false, "day-counter", true,
                "armor-status", false, "playtime", false, "f3-display", true, "direction-hud", true);
        Rect toggle = layout.transform().toViewport(layout.cardToggle(6));
        assertEquals(Target.NONE, layout.hitTest(toggle.x() + toggle.width() / 2,
                toggle.y() + toggle.height() / 2, "", Category.ALL, true, true, modules, enabled).target());

        double scroll = 120;
        assertEquals(Target.CARD_TOGGLE, layout.hitTest(toggle.x() + toggle.width() / 2,
                toggle.y() + toggle.height() / 2 - scroll, "", Category.ALL, true, true,
                modules, enabled, scroll).target());
    }

    @Test void searchNormalizationDoesNotDependOnTheMachinesLocale() {
        Locale old = Locale.getDefault();
        try {
            Locale.setDefault(Locale.forLanguageTag("tr-TR"));
            assertEquals("framerate", normalizeQuery("FRÁME-RATE"));
            assertEquals("i.fps", normalizeQuery("I.FPS"));
        } finally { Locale.setDefault(old); }
    }

    private void assertHit(ModBrowserLayout layout, Rect logical, Target target, String query, Category category) {
        Rect r = layout.transform().toViewport(logical);
        assertEquals(target, layout.hitTest(r.x() + r.width() / 2, r.y() + r.height() / 2,
                query, category, true).target());
    }
}
