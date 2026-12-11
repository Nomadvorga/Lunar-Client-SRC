package dev.renderhud.client.web;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.ByteBuffer;
import java.nio.ReadOnlyBufferException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class LocalUiImageSourceTest {
    @TempDir Path directory;

    @Test void virtualImageUrlsAcceptOriginalIdsAndExcludePathsAndRemoteHosts() {
        assertEquals("COSMETIC_MANNEQUIN_5650", LocalUiFileSystem.imageSourceId("file:///COSMETIC_MANNEQUIN_5650.imgsrc"));
        assertEquals("local-default", LocalUiFileSystem.imageSourceId("file:///local-default.imgsrc"));
        for (String url : new String[]{"https://host/model.imgsrc", "file://host/model.imgsrc", "file:///../model.imgsrc",
                "file:///dir/model.imgsrc", "file:///%2fmodel.imgsrc", "file:///model.png", "file:///a%0ab.imgsrc"})
            assertNull(LocalUiFileSystem.imageSourceId(url), url);
    }

    @Test void originalHeaderStaysDirectImmutableAndEachRequestHasIndependentPosition() throws Exception {
        Files.writeString(directory.resolve("index.html"), "<html></html>");
        var filesystem = new LocalUiFileSystem(directory, directory, Payload.class, message -> fail(message));
        ByteBuffer first = filesystem.imageHeader("COSMETIC_MANNEQUIN_5650");
        assertTrue(first.isDirect()); assertTrue(first.isReadOnly());
        byte[] bytes = new byte[first.remaining()]; first.get(bytes);
        assertEquals("IMGSRC-V1\nCOSMETIC_MANNEQUIN_5650", new String(bytes, StandardCharsets.UTF_8));
        ByteBuffer next = filesystem.imageHeader("COSMETIC_MANNEQUIN_5650");
        assertEquals(0, next.position()); assertEquals(bytes.length, next.remaining());
        assertThrows(ReadOnlyBufferException.class, () -> next.put(0, (byte) 0));
        assertThrows(IllegalArgumentException.class, () -> filesystem.imageHeader("../outside"));
        assertThrows(IllegalArgumentException.class, () -> filesystem.imageHeader("a".repeat(257)));
    }

    public static final class Payload {
        public Payload(ByteBuffer bytes, int length, String mime, int status) { }
    }
}
