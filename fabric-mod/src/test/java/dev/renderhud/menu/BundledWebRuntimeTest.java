package dev.renderhud.menu;

import com.google.gson.JsonObject;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import static org.junit.jupiter.api.Assertions.*;

class BundledWebRuntimeTest {
    @TempDir Path temp;

    @Test void embeddedRuntimeIsContentAddressedReusableAndIntegrityChecked() throws Exception {
        byte[] zip = zip(valid());
        Path first = BundledWebRuntime.install(new ByteArrayInputStream(zip), temp);
        assertEquals("original js", Files.readString(first.resolve("ui/static/index.js")));
        assertEquals(first, BundledWebRuntime.install(new ByteArrayInputStream(zip), temp));
        Files.writeString(first.resolve("ui/static/index.js"), "changed");
        assertThrows(IOException.class, () -> BundledWebRuntime.install(new ByteArrayInputStream(zip), temp));
    }

    @Test void unsafeAndIncompletePackagesAreRejectedAndStagingIsRemoved() throws Exception {
        for (String name : new String[]{"../escape", "/absolute", "ui/../../escape", "ui\\escape", "C:/escape", "ui//bad"}) {
            Map<String, String> entries = valid(); entries.put(name, "bad");
            assertThrows(IOException.class, () -> BundledWebRuntime.install(new ByteArrayInputStream(zip(entries)), temp));
        }
        assertThrows(IOException.class, () -> BundledWebRuntime.install(new ByteArrayInputStream(zip(Map.of("index.html", "bad"))), temp));
        try (var paths = Files.list(temp)) { assertEquals(0, paths.count()); }
    }

    @Test void emptyCachedIntegrityRecordCannotHideMissingFiles() throws Exception {
        byte[] zip = zip(valid());
        Path installed = BundledWebRuntime.install(new ByteArrayInputStream(zip), temp);
        Files.writeString(installed.resolve(".installed-sha256"), "");
        assertThrows(IOException.class, () -> BundledWebRuntime.install(new ByteArrayInputStream(zip), temp));
    }

    @Test void uiStatePersistsLocalWindowDataAndDoesNotOverwriteMalformedInput() throws Exception {
        Path path = temp.resolve("config/ui.json");
        UiStateStore store = new UiStateStore(path);
        assertTrue(store.load().isEmpty());
        JsonObject state = new JsonObject(); state.addProperty("advancedMode", true);
        store.save(state);
        assertEquals(state, store.load());
        Files.writeString(path, "broken");
        assertThrows(IOException.class, store::load);
        assertEquals("broken", Files.readString(path));
    }

    private static Map<String, String> valid() {
        Map<String, String> entries = new LinkedHashMap<>();
        entries.put("webosr.jar", "classes"); entries.put("ui/index.html", "html");
        entries.put("ui/static/index.js", "original js"); entries.put("natives/WebOSR-Binding.dll", "native");
        return entries;
    }
    private static byte[] zip(Map<String, String> entries) throws IOException {
        var bytes = new ByteArrayOutputStream();
        try (var zip = new ZipOutputStream(bytes)) {
            for (var entry : entries.entrySet()) {
                zip.putNextEntry(new ZipEntry(entry.getKey()));
                zip.write(entry.getValue().getBytes(java.nio.charset.StandardCharsets.UTF_8)); zip.closeEntry();
            }
        }
        return bytes.toByteArray();
    }
}
