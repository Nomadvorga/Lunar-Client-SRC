package dev.renderhud.menu;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;

import static dev.renderhud.menu.BridgeJson.*;
import static org.junit.jupiter.api.Assertions.*;

class HomeThemeCatalogTest {
    @TempDir Path temp;
    private static final LocalDate DECEMBER = LocalDate.of(2026, 12, 7);
    private static final LocalDate JULY = LocalDate.of(2026, 7, 1);

    @Test void originalSelectorPathsAndAllBackgroundFacesExistInFrozenRuntime() {
        Path originalUi = Path.of("tools/web-runtime/runtime/ui");
        JsonObject payload = HomeThemeCatalog.payload(object(), DECEMBER);
        JsonArray themes = new JsonArray();
        for (String date : List.of("2025-10-24", "2025-12-31", "2026-04-06", "2026-07-01"))
            for (JsonElement theme : HomeThemeCatalog.payload(object(), LocalDate.parse(date)).getAsJsonArray("themes"))
                if (themes.asList().stream().noneMatch(t -> t.getAsJsonObject().get("id").equals(theme.getAsJsonObject().get("id"))))
                    themes.add(theme);
        HashSet<String> ids = new HashSet<>();
        for (JsonElement element : themes) {
            JsonObject theme = element.getAsJsonObject();
            String id = theme.get("id").getAsString();
            assertTrue(ids.add(id), "Unique selector ID: " + id);
            assertFalse(theme.get("name").getAsString().isBlank());
            // Frozen VD2 appends _0.png to splash; using splash.png breaks every card.
            assertLocalAsset(originalUi, theme.get("splash").getAsString() + "_0.png");
            assertLocalAsset(originalUi, theme.get("background").getAsString());
            JsonArray faces = theme.getAsJsonArray("panorama");
            assertEquals(6, faces.size());
            for (int i = 0; i < faces.size(); i++) {
                assertEquals(theme.get("splash").getAsString() + "_" + i + ".png", faces.get(i).getAsString());
                assertLocalAsset(originalUi, faces.get(i).getAsString());
            }
            assertFalse(theme.getAsJsonArray("additions").asList().contains(new JsonPrimitive("radio")));
            String prefix = HomeThemeCatalog.panoramaResource(id).replace("renderhud:textures/menu/", "/backgrounds/");
            assertEquals(theme.get("splash").getAsString(), prefix);
        }
        assertLocalAsset(originalUi, "/assets/curtains.png");
        assertEquals(11, themes.size());
        assertEquals("christmas", payload.get("themeId").getAsString());
        assertEquals("christmas", payload.get("theme").getAsString());
        assertEquals(2026, payload.get("year").getAsInt());
        assertEquals(array("santaHat", "snow"), payload.getAsJsonArray("additions"));
        assertSelected(payload, "christmas");
    }

    @Test void originalCurtainSelectionPersistsAndResetUsesTheEmptyId() throws Exception {
        JsonObject original = object("windows", object("mods", object("shown", true)), "advancedMode", true);
        JsonObject before = original.deepCopy();
        JsonObject next = HomeThemeCatalog.apply(original, "selectTheme", array("japan"), JULY);
        assertEquals(before, original, "Persistence owner must receive a detached snapshot");
        assertEquals("japan", next.get("homeTheme").getAsString());
        assertEquals(before.get("windows"), next.get("windows"));

        UiStateStore store = new UiStateStore(temp.resolve("config/ui-state.json"));
        store.save(next);
        JsonObject reloaded = store.load();
        JsonObject payload = HomeThemeCatalog.payload(reloaded, JULY);
        assertEquals("japan", payload.get("themeId").getAsString());
        assertEquals("japan", payload.get("theme").getAsString());
        assertEquals("/backgrounds/japan/splash.png", payload.get("background").getAsString());
        assertEquals("/backgrounds/japan/panorama_0.png", payload.getAsJsonArray("panorama").get(0).getAsString());
        assertSelected(payload, "japan");

        JsonObject reset = HomeThemeCatalog.apply(reloaded, "selectTheme", array(""), JULY);
        assertEquals(reset, HomeThemeCatalog.apply(reloaded, "selectDefaultTheme", array(), JULY));
        assertEquals("", reset.get("homeTheme").getAsString());
        assertEquals("japan", reloaded.get("homeTheme").getAsString());
        assertSelected(HomeThemeCatalog.payload(reset, JULY), "japan");
        store.save(reset);
        assertEquals("/backgrounds/japan/splash.png", HomeThemeCatalog.payload(store.load(), JULY).get("background").getAsString());
    }

    @Test void everyCatalogEntryCanBeSelectedAndPayloadsAreDetached() {
        JsonObject state = object("windows", object("home", object("shown", true)));
        for (JsonElement element : HomeThemeCatalog.payload(state, JULY).getAsJsonArray("themes")) {
            String id = element.getAsJsonObject().get("id").getAsString();
            JsonObject selected = HomeThemeCatalog.select(state, id, JULY);
            JsonObject payload = HomeThemeCatalog.payload(selected, JULY);
            assertSelected(payload, id);
            JsonObject entry = payload.getAsJsonArray("themes").asList().stream()
                    .map(JsonElement::getAsJsonObject).filter(t -> t.get("id").getAsString().equals(id)).findFirst().orElseThrow();
            assertEquals(entry.get("id"), payload.get("theme"), "Literal frozen theme conditions need original internal IDs");
            assertEquals(entry.get("additions"), payload.get("additions"), "Compatibility slot preserves active additions with localized row names");
            assertEquals(entry.get("background"), payload.get("background"));
            assertEquals(entry.get("panorama"), payload.get("panorama"));
            entry.addProperty("isSelected", false);
            entry.getAsJsonArray("panorama").set(0, new JsonPrimitive("changed"));
            payload.getAsJsonArray("panorama").set(0, JsonNull.INSTANCE);
            selected.getAsJsonObject("windows").getAsJsonObject("home").addProperty("shown", false);
            assertTrue(state.getAsJsonObject("windows").getAsJsonObject("home").get("shown").getAsBoolean());
            assertSelected(HomeThemeCatalog.payload(selected, JULY), id);
            assertLocalAsset(Path.of("tools/web-runtime/runtime/ui"),
                    HomeThemeCatalog.payload(selected, JULY).getAsJsonArray("panorama").get(0).getAsString());
        }
        assertFalse(state.has("homeTheme"));
    }

    @Test void damagedOrObsoleteSavedStateFallsBackWithoutChangingTheStoredDocument() {
        for (JsonElement selection : List.of(JsonNull.INSTANCE, object(), array("japan"),
                new JsonPrimitive(4), new JsonPrimitive(false), new JsonPrimitive("removed"),
                new JsonPrimitive("/backgrounds/japan/splash.png"))) {
            JsonObject state = object("homeTheme", selection, "balloonHighscore", object("invalid", true));
            JsonObject before = state.deepCopy();
            JsonObject payload = HomeThemeCatalog.payload(state, DECEMBER);
            assertEquals("christmas", payload.get("themeId").getAsString());
            assertEquals(0, payload.get("balloonHighscore").getAsInt());
            assertSelected(payload, "christmas");
            assertEquals(before, state);
        }
        assertSelected(HomeThemeCatalog.payload(null, DECEMBER), "christmas");
    }

    @Test void invalidSelectionNeverProducesAnArbitraryAssetPathOrChangesCallerState() {
        JsonObject state = HomeThemeCatalog.select(object("advancedMode", true), "classic");
        JsonObject before = state.deepCopy();
        for (String id : List.of("../japan", "/backgrounds/japan", "https://example.invalid/theme", "JAPAN", "default", "__proto__"))
            assertThrows(IllegalArgumentException.class, () -> HomeThemeCatalog.apply(state, "selectTheme", array(id)));
        for (JsonArray args : List.of(array(), array("japan", "spring"), array(1), array(false), array((Object) null), array(object())))
            assertThrows(IllegalArgumentException.class, () -> HomeThemeCatalog.apply(state, "selectTheme", args));
        assertThrows(IllegalArgumentException.class, () -> HomeThemeCatalog.select(state, null));
        assertThrows(IllegalArgumentException.class, () -> HomeThemeCatalog.apply(state, "selectTheme", null));
        assertThrows(IllegalArgumentException.class, () -> HomeThemeCatalog.apply(state, "selectDefaultTheme", array("japan")));
        assertEquals(before, state);
    }

    @Test void balloonHighscoreAcceptsJniIntegerStringsAndSurvivesPersistence() throws Exception {
        JsonObject state = HomeThemeCatalog.select(object("windows", object()), "new_year", LocalDate.of(2026, 1, 1));
        JsonObject next = HomeThemeCatalog.apply(state, "setBalloonHighscore", array(17));
        assertFalse(state.has("balloonHighscore"));
        next = HomeThemeCatalog.apply(next, "setBalloonHighscore", array("42"));
        assertEquals(42, HomeThemeCatalog.payload(next).get("balloonHighscore").getAsInt());
        next = HomeThemeCatalog.apply(next, "setBalloonHighscore", array(9));
        assertEquals(42, next.get("balloonHighscore").getAsInt());
        assertEquals("new_year", next.get("homeTheme").getAsString());
        UiStateStore store = new UiStateStore(temp.resolve("score.json"));
        store.save(next);
        assertEquals(42, HomeThemeCatalog.payload(store.load()).get("balloonHighscore").getAsInt());
        assertEquals(Integer.MAX_VALUE, HomeThemeCatalog.setBalloonHighscore(null, Integer.MAX_VALUE).get("balloonHighscore").getAsInt());
    }

    @Test void highscoreRejectsMalformedFractionalNegativeAndOverflowValues() {
        JsonObject state = object("balloonHighscore", 100);
        JsonObject before = state.deepCopy();
        for (JsonElement score : List.of(JsonNull.INSTANCE, object(), array(), new JsonPrimitive(true),
                new JsonPrimitive(-1), new JsonPrimitive(1.5), new JsonPrimitive(2147483648L),
                new JsonPrimitive("NaN"), new JsonPrimitive("Infinity"), new JsonPrimitive("1.5"),
                new JsonPrimitive("1e5"), new JsonPrimitive("-1"), new JsonPrimitive(" 42 "), new JsonPrimitive(""))) {
            assertThrows(IllegalArgumentException.class, () -> HomeThemeCatalog.apply(state, "setBalloonHighscore", array(score)));
            assertEquals(before, state);
            assertEquals(0, HomeThemeCatalog.payload(object("balloonHighscore", score)).get("balloonHighscore").getAsInt());
        }
        assertThrows(IllegalArgumentException.class, () -> HomeThemeCatalog.apply(state, "setBalloonHighscore", array()));
        assertThrows(IllegalArgumentException.class, () -> HomeThemeCatalog.apply(state, "setBalloonHighscore", array(1, 2)));
        assertThrows(IllegalArgumentException.class, () -> HomeThemeCatalog.setBalloonHighscore(state, -1));
        assertEquals(42, HomeThemeCatalog.apply(null, "setBalloonHighscore", array(JsonParser.parseString("42.0")))
                .get("balloonHighscore").getAsInt());
    }

    @Test void soundsAndRemoteServicesRemainUnhandledForTheBridgeHost() {
        JsonObject state = object();
        for (String operation : List.of("playSound", "playSuccessSound", "playFailSound", "openWrapped", "openAdvent", "openStoreCoins", "missing"))
            assertNull(HomeThemeCatalog.apply(state, operation, array()));
        assertNull(HomeThemeCatalog.apply(state, null, null));
        assertTrue(state.isEmpty());
    }

    @Test void seasonalBoundariesAndAutomaticPriorityFollowTheRecoveredFixedWindows() {
        String[][] cases = {
                {"2025-10-23", "lunar"}, {"2025-10-24", "halloween"}, {"2025-11-02", "halloween"}, {"2025-11-03", "lunar"},
                {"2025-12-30", "christmas"}, {"2025-12-31", "new_year"}, {"2026-01-06", "new_year"}, {"2026-01-07", "lunar"},
                {"2026-02-28", "lunar"}, {"2026-03-01", "spring"}, {"2026-04-05", "spring"}, {"2026-04-06", "anniversary"},
                {"2026-04-07", "spring"}, {"2026-06-30", "spring"}, {"2026-07-01", "japan"}, {"2026-07-31", "japan"},
                {"2026-08-01", "summer"}, {"2026-09-30", "summer"}, {"2026-10-01", "lunar"}, {"2026-10-24", "lunar"},
                {"2026-11-30", "lunar"}, {"2026-12-01", "christmas"}, {"2026-12-31", "christmas"}, {"2027-01-01", "lunar"}
        };
        for (String[] entry : cases) {
            JsonObject payload = HomeThemeCatalog.payload(null, LocalDate.parse(entry[0]));
            assertEquals(entry[1], payload.get("themeId").getAsString(), entry[0]);
            assertTrue(payload.get("automatic").getAsBoolean());
            assertSelected(payload, entry[1]);
        }
    }

    @Test void visibleCatalogUsesSourceOrderAndOnlyCurrentSeasonWithClearlyLocalExtras() {
        assertEquals(List.of("lunar", "christmas", "classic", "bedrock", "lunarlion"), ids(DECEMBER));
        assertEquals(List.of("lunar", "new_year", "christmas", "classic", "bedrock", "lunarlion"), ids(LocalDate.of(2025, 12, 31)));
        assertEquals(List.of("lunar", "anniversary", "spring", "classic", "bedrock", "lunarlion"), ids(LocalDate.of(2026, 4, 6)));
        assertEquals(List.of("lunar", "japan", "summer", "classic", "bedrock", "lunarlion"), ids(JULY));
        for (JsonElement element : HomeThemeCatalog.payload(null, JULY).getAsJsonArray("themes")) {
            JsonObject row = element.getAsJsonObject();
            boolean local = List.of("bedrock", "lunarlion").contains(row.get("id").getAsString());
            assertEquals(local, row.get("localOnly").getAsBoolean());
            assertEquals(local, row.get("name").getAsString().endsWith("(Local)"));
        }
        assertThrows(IllegalArgumentException.class, () -> HomeThemeCatalog.select(null, "japan", DECEMBER));
        assertThrows(IllegalArgumentException.class, () -> HomeThemeCatalog.select(null, "spring", DECEMBER));
        assertThrows(IllegalArgumentException.class, () -> HomeThemeCatalog.select(null, "new_year", DECEMBER));
        assertThrows(IllegalArgumentException.class, () -> HomeThemeCatalog.select(null, "tournament", DECEMBER));
        assertThrows(IllegalArgumentException.class, () -> HomeThemeCatalog.select(null, "vanilla", DECEMBER));
    }

    @Test void manualOverridePersistsWithinSeasonAndClearsWhenOriginalAutomaticThemeChanges() throws Exception {
        JsonObject manual = HomeThemeCatalog.select(null, "lunar", DECEMBER);
        assertEquals("christmas", manual.get("homeThemeAutomatic").getAsString());
        assertSelected(HomeThemeCatalog.payload(manual, DECEMBER.plusDays(1)), "lunar");
        assertFalse(HomeThemeCatalog.payload(manual, DECEMBER).get("automatic").getAsBoolean());
        JsonObject reset = HomeThemeCatalog.select(manual, "", DECEMBER);
        assertSelected(HomeThemeCatalog.payload(reset, DECEMBER), "christmas");
        assertTrue(HomeThemeCatalog.payload(reset, DECEMBER).get("automatic").getAsBoolean());
        JsonObject nextSeason = HomeThemeCatalog.payload(manual, LocalDate.of(2027, 3, 1));
        assertSelected(nextSeason, "spring");
        assertEquals("", nextSeason.get("selection").getAsString());
        UiStateStore store = new UiStateStore(temp.resolve("manual.json"));
        store.save(manual);
        assertSelected(HomeThemeCatalog.payload(store.load(), DECEMBER), "lunar");
        assertSelected(HomeThemeCatalog.payload(store.load(), LocalDate.of(2027, 3, 1)), "spring");
        assertEquals("lunar", manual.get("homeTheme").getAsString(), "Payload reads do not mutate caller state");
    }

    @Test void internalThemeIdsAndCompatibilityAdditionsEnableTheFrozenSeasonalEffects() {
        assertEquals(array("santaHat", "snow"), HomeThemeCatalog.payload(null, DECEMBER).get("additions"));
        assertEquals(array("cherry-blossom"), HomeThemeCatalog.payload(null, JULY).get("additions"));
        assertEquals(array("fireworks", "countdown"), HomeThemeCatalog.payload(null, LocalDate.of(2026, 1, 1)).get("additions"));
        assertEquals("anniversary", HomeThemeCatalog.payload(null, LocalDate.of(2026, 4, 6)).get("theme").getAsString());
        assertEquals("halloween", HomeThemeCatalog.payload(null, LocalDate.of(2025, 10, 24)).get("theme").getAsString());
        assertEquals("renderhud:textures/menu/panorama", HomeThemeCatalog.panoramaResource("lunar"));
        assertEquals("renderhud:textures/menu/panorama", HomeThemeCatalog.panoramaResource(""));
        assertEquals("renderhud:textures/menu/new_year/panorama", HomeThemeCatalog.panoramaResource("halloween"));
        assertEquals("renderhud:textures/menu/spring/panorama", HomeThemeCatalog.panoramaResource("anniversary"));
        assertEquals("renderhud:textures/menu/spring/panorama", HomeThemeCatalog.panoramaResource("summer"));
        assertThrows(IllegalArgumentException.class, () -> HomeThemeCatalog.panoramaResource("../evil"));
    }

    @Test void wrappedYearFollowsOriginalJanuaryAndFebruaryRollover() {
        assertEquals(2025, HomeThemeCatalog.payload(null, LocalDate.of(2026, 1, 1)).get("year").getAsInt());
        assertEquals(2025, HomeThemeCatalog.payload(null, LocalDate.of(2026, 2, 28)).get("year").getAsInt());
        assertEquals(2026, HomeThemeCatalog.payload(null, LocalDate.of(2026, 3, 1)).get("year").getAsInt());
    }

    @Test void normalizedAutomaticTransitionsPersistAndCannotReviveAnOldManualOverride() throws Exception {
        JsonObject manual = HomeThemeCatalog.select(object("windows", object()), "classic", DECEMBER);
        JsonObject normalized = HomeThemeCatalog.normalize(manual, LocalDate.of(2027, 3, 1));
        assertEquals("", normalized.get("homeTheme").getAsString());
        assertEquals("spring", normalized.get("homeThemeAutomatic").getAsString());
        assertEquals("classic", manual.get("homeTheme").getAsString());
        assertEquals(normalized, HomeThemeCatalog.normalize(normalized, LocalDate.of(2027, 3, 2)));
        UiStateStore store = new UiStateStore(temp.resolve("normalized.json"));
        store.save(normalized);
        assertSelected(HomeThemeCatalog.payload(store.load(), LocalDate.of(2027, 12, 7)), "christmas");
        assertEquals("", HomeThemeCatalog.payload(store.load(), LocalDate.of(2027, 12, 7)).get("selection").getAsString());
        assertTrue(normalized.getAsJsonObject("windows").isEmpty());
    }

    private static List<String> ids(LocalDate date) {
        return HomeThemeCatalog.payload(null, date).getAsJsonArray("themes").asList().stream()
                .map(e -> e.getAsJsonObject().get("id").getAsString()).toList();
    }

    private static void assertSelected(JsonObject payload, String id) {
        long count = 0;
        for (JsonElement element : payload.getAsJsonArray("themes")) {
            JsonObject theme = element.getAsJsonObject();
            boolean selected = theme.get("isSelected").getAsBoolean();
            assertEquals(id.equals(theme.get("id").getAsString()), selected);
            if (selected) count++;
        }
        assertEquals(1, count);
    }

    private static void assertLocalAsset(Path ui, String uri) {
        assertTrue(uri.startsWith("/"), uri);
        assertFalse(uri.contains("..") || uri.contains(":") || uri.contains("\\"), uri);
        Path asset = ui.resolve(uri.substring(1));
        assertTrue(Files.isRegularFile(asset), "Missing local asset: " + asset);
    }
}
