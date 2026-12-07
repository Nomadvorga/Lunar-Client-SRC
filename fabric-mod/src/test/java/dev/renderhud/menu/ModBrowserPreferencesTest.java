package dev.renderhud.menu;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.renderhud.menu.ModBrowserLayout.Category;
import dev.renderhud.menu.ModBrowserLayout.Sort;
import dev.renderhud.menu.ModBrowserLayout.View;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class ModBrowserPreferencesTest {
    @TempDir Path directory;

    @Test void missingStateUsesRecoveredLargeCardsAndCustomSortDefaults() throws IOException {
        var state = ModBrowserPreferences.load(new UiStateStore(directory.resolve("ui.json")));
        assertEquals(View.CARDS, state.view());
        assertEquals(Sort.CUSTOM, state.sort());
        assertEquals(Category.ALL, state.category());
        assertEquals(0, state.cardsScroll());
        assertTrue(state.customOrder().isEmpty());
        assertTrue(state.lastModified().isEmpty());
        assertEquals("nativeModBrowser", ModBrowserPreferences.NAMESPACE);
        assertEquals(ModBrowserPreferences.NAMESPACE, ModBrowserPreferences.namespace());
    }

    @Test void saveReloadsLatestFileAndPreservesAllUnrelatedSectionsAndUnknownNamespaceKeys() throws IOException {
        var store = new UiStateStore(directory.resolve("ui.json"));
        store.save(json("""
                {"windows":{"mods":{"x":10}},"sorts":{"mods":"name"},
                 "quickNavigation":{"enabled":true},"nativeModBrowser":{"futureField":{"a":1}},
                 "anotherOwner":{"value":12}}
                """));
        var state = ModBrowserPreferences.load(store).withView(View.COMPACT)
                .withSort(Sort.LAST_MODIFIED).withCategory(Category.NEW).withScroll(31)
                .withCustomOrder(List.of("clock", "fps")).touched("fps", 1234);
        JsonObject updatedByOtherOwner = store.load();
        updatedByOtherOwner.getAsJsonObject("windows").getAsJsonObject("mods").addProperty("x", 80);
        updatedByOtherOwner.getAsJsonObject("anotherOwner").addProperty("value", 99);
        updatedByOtherOwner.addProperty("writtenAfterBrowserLoaded", true);
        store.save(updatedByOtherOwner);

        ModBrowserPreferences.save(store, state);

        JsonObject persisted = store.load();
        JsonObject expectedOtherOwners = updatedByOtherOwner.deepCopy();
        JsonObject actualOtherOwners = persisted.deepCopy();
        expectedOtherOwners.remove(ModBrowserPreferences.NAMESPACE);
        actualOtherOwners.remove(ModBrowserPreferences.NAMESPACE);
        assertEquals(expectedOtherOwners, actualOtherOwners);
        assertEquals(updatedByOtherOwner.getAsJsonObject(ModBrowserPreferences.NAMESPACE).get("futureField"),
                persisted.getAsJsonObject(ModBrowserPreferences.NAMESPACE).get("futureField"));
        assertEquals(state, ModBrowserPreferences.load(store));
    }

    @Test void mergeIsDetachedAndRoundTripsOnlyExplicitModificationTimes() throws IOException {
        var input = json("{\"windows\":{},\"custom\":{\"x\":1}}");
        var original = input.deepCopy();
        var state = ModBrowserPreferences.State.defaults().withSort(Sort.ALPHABETICAL)
                .withCustomOrder(List.of("clock", "fps", "clock")).touched("clock", 1234);
        var merged = ModBrowserPreferences.merge(input, state);
        assertEquals(original, input);
        assertEquals(state, ModBrowserPreferences.read(merged));
        assertEquals(List.of("clock", "fps"), state.customOrder());
        assertEquals(Map.of("clock", 1234L), state.lastModified());
        merged.getAsJsonObject("custom").addProperty("x", 2);
        assertEquals(1, input.getAsJsonObject("custom").get("x").getAsInt());
    }

    @Test void malformedFieldsFallBackIndividuallyWithoutInventingTimesOrModuleIds() {
        var state = ModBrowserPreferences.read(json("""
                {"nativeModBrowser":{"compactMenu":"true","sortingOptions":"NORMAL","category":12,
                 "cardsScroll":-100,"customOrder":["fps","fps",null,12,"../clock","clock"],
                 "lastModified":{"fps":100,"clock":1.5,"zoom":-2,"memory":"12","playtime":1e99,"../bad":2}}}
                """));
        assertEquals(View.CARDS, state.view());
        assertEquals(Sort.CUSTOM, state.sort());
        assertEquals(Category.ALL, state.category());
        assertEquals(0, state.cardsScroll());
        assertEquals(List.of("fps", "clock"), state.customOrder());
        assertEquals(Map.of("fps", 100L), state.lastModified());
        assertEquals(0, ModBrowserPreferences.State.defaults().withScroll(Double.POSITIVE_INFINITY).cardsScroll());
        assertEquals(0, ModBrowserPreferences.State.defaults().withScroll(Double.NaN).cardsScroll());
    }

    @Test void viewSortAndCategoryChangesResetScrollAndRetainOrderingAndTimestamps() {
        var state = ModBrowserPreferences.State.defaults().withCustomOrder(List.of("clock"))
                .touched("clock", 1234).withScroll(90);
        for (var changed : List.of(state.withView(View.COMPACT), state.withSort(Sort.LAST_MODIFIED),
                state.withCategory(Category.HUD))) {
            assertEquals(0, changed.cardsScroll());
            assertEquals(state.customOrder(), changed.customOrder());
            assertEquals(state.lastModified(), changed.lastModified());
        }
        assertThrows(IllegalArgumentException.class, () -> state.touched("../clock", 1));
        assertThrows(IllegalArgumentException.class, () -> state.touched("clock", -1));
        assertThrows(UnsupportedOperationException.class, () -> state.lastModified().put("fps", 1L));
    }

    @Test void corruptDocumentOrNamespaceIsNeverOverwritten() throws IOException {
        var path = directory.resolve("ui.json");
        var store = new UiStateStore(path);
        for (String content : List.of("broken json", "{\"windows\":42}", "{\"nativeModBrowser\":42}")) {
            Files.writeString(path, content);
            assertThrows(IOException.class, () -> ModBrowserPreferences.save(store, ModBrowserPreferences.State.defaults()));
            assertEquals(content, Files.readString(path));
        }
    }

    private static JsonObject json(String content) {
        return JsonParser.parseString(content).getAsJsonObject();
    }
}
