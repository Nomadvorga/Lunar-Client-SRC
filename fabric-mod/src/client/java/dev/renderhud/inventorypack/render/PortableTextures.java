package dev.renderhud.inventorypack.render;

import net.minecraft.util.Identifier;

import java.nio.charset.StandardCharsets;
import java.util.HexFormat;
import java.util.Objects;

/** Static resource paths retain their accepted names; runtime texture keys use valid native identifiers. */
public final class PortableTextures {
    private PortableTextures() {}

    /**
     * assets/lunar/icons/a.png -> lunar:icons/a.png;
     * lunar:icons/a.png stays namespaced; textures/... uses minecraft.
     */
    public static Identifier resolve(String resource) {
        String path = Objects.requireNonNull(resource, "resource").replace('\\', '/');
        while (path.startsWith("/")) path = path.substring(1);
        // Recovered option IDs contain uppercase letters. Hex encoding keeps runtime keys
        // distinct and resolves upload, draw and deletion to the same valid native ID.
        String dynamicPrefix = "lunar:dynamic_hue_image_";
        if (path.startsWith(dynamicPrefix)) {
            String key = HexFormat.of().formatHex(path.substring(dynamicPrefix.length()).getBytes(StandardCharsets.UTF_8));
            return Identifier.of("renderhud", "portable/dynamic_hue/" + key);
        }
        if (path.startsWith("assets/")) {
            int slash = path.indexOf('/', "assets/".length());
            if (slash < 0) throw new IllegalArgumentException("Missing asset path: " + resource);
            return Identifier.of(path.substring("assets/".length(), slash), path.substring(slash + 1));
        }
        return Identifier.of(path);
    }
}
