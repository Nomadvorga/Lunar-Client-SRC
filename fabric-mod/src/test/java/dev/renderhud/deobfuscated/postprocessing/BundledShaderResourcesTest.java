package dev.renderhud.deobfuscated.postprocessing;

import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class BundledShaderResourcesTest {
    @Test void originalShaderPathsReadExactRelocatedBytes() throws Exception {
        Path root = Path.of("tools/inventory-pack/resources");
        int checked = 0;
        for (String tree : new String[]{"shaders", "post_effect"}) {
            try (var files = Files.walk(root.resolve("assets/minecraft/" + tree))) {
                for (Path original : files.filter(Files::isRegularFile).toList()) {
                    String path = root.relativize(original).toString().replace('\\', '/');
                    assertNull(MinecraftPostBackend.class.getClassLoader().getResource(path), path);
                    assertArrayEquals(Files.readAllBytes(original), MinecraftPostBackend.bundled(path), path);
                    checked++;
                }
            }
        }
        assertEquals(41, checked, "All frozen imported shader assets, including every version profile");
    }
}
