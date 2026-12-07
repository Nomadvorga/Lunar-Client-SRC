package dev.renderhud.menu;

import com.google.gson.JsonObject;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class UiStateStoreTest {
    @TempDir Path directory;

    @Test void staleWebSnapshotsPreserveSuccessiveNativeUpdates() throws IOException {
        var store = new UiStateStore(directory.resolve("ui.json"));
        var web = new JsonObject();
        web.addProperty("advancedMode", false);
        store.save(web);
        var nativeState = store.load();
        nativeState.addProperty("nativeBrowser", "compact");
        store.save(nativeState);

        var webNext = web.deepCopy();
        webNext.addProperty("advancedMode", true);
        store.saveChanges(web, webNext);
        assertEquals("compact", store.load().get("nativeBrowser").getAsString());

        nativeState = store.load();
        nativeState.addProperty("nativeBrowser", "cards");
        store.save(nativeState);
        var webThird = webNext.deepCopy();
        webThird.add("favoriteColors", new com.google.gson.JsonArray());
        store.saveChanges(webNext, webThird);
        assertEquals("cards", store.load().get("nativeBrowser").getAsString());
        assertTrue(store.load().get("advancedMode").getAsBoolean());
    }

    @Test void explicitRemovalsDoNotRemoveFieldsAddedByAnotherOwner() throws IOException {
        var store = new UiStateStore(directory.resolve("ui.json"));
        var before = new JsonObject();
        before.addProperty("obsolete", true);
        store.save(before);
        var other = store.load();
        other.addProperty("nativeSettings", "retained");
        store.save(other);
        store.saveChanges(before, new JsonObject());
        var actual = store.load();
        assertFalse(actual.has("obsolete"));
        assertEquals("retained", actual.get("nativeSettings").getAsString());
    }

    @Test void invalidExistingFileIsLeftByteExact() throws IOException {
        var file = directory.resolve("ui.json");
        var original = "{ invalid user file\r\n";
        Files.writeString(file, original);
        var changed = new JsonObject();
        changed.addProperty("advancedMode", true);
        assertThrows(IOException.class, () -> new UiStateStore(file).saveChanges(new JsonObject(), changed));
        assertEquals(original, Files.readString(file));
    }
}
