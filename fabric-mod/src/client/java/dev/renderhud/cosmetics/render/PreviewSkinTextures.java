package dev.renderhud.cosmetics.render;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.client.util.SkinTextures;
import net.minecraft.util.Identifier;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/** Loads only the original bundled preview skins; never downloads a replacement skin. */
final class PreviewSkinTextures implements AutoCloseable {
    private static final Set<String> ORIGINAL = Set.of("ASTRONAUT", "ASTRONAUT_DARK", "WHITE");
    private final Map<String, SkinTextures> textures = new HashMap<>();
    private Path root;

    void uiRoot(Path uiRoot) {
        Path next = uiRoot == null ? null : uiRoot.toAbsolutePath().normalize();
        if (!java.util.Objects.equals(root, next)) { close(); root = next; }
    }

    SkinTextures resolve(WebModelElement model) {
        var client = MinecraftClient.getInstance();
        String name = model.text("skin", "SELF");
        if (name.equals("SELF")) {
            // The live player already owns an uploaded/cached skin. Do not start a network lookup.
            return client.player != null ? client.player.getSkinTextures()
                    : DefaultSkinHelper.getSkinTextures(client.getGameProfile());
        }
        if (!ORIGINAL.contains(name) || root == null) return null;
        SkinTextures cached = textures.get(name);
        if (cached != null) return cached;
        Path path = root.resolve("skins").resolve(name.toLowerCase(Locale.ROOT) + ".png");
        if (!Files.isRegularFile(path)) return null;
        try (var input = Files.newInputStream(path)) {
            NativeImage image = NativeImage.read(input);
            if (image.getWidth() != 64 || image.getHeight() != 64) { image.close(); return null; }
            Identifier id = Identifier.of("renderhud", "cosmetics/preview_skins/" + name.toLowerCase(Locale.ROOT));
            var texture = new NativeImageBackedTexture(image);
            try { client.getTextureManager().registerTexture(id, texture); }
            catch (RuntimeException | Error failure) { texture.close(); throw failure; }
            SkinTextures result = new SkinTextures(id, null, null, null,
                    name.equals("WHITE") ? SkinTextures.Model.WIDE : SkinTextures.Model.SLIM, true);
            textures.put(name, result);
            return result;
        } catch (IOException unavailable) { return null; }
    }

    @Override public void close() {
        var retained = java.util.List.copyOf(textures.values());
        textures.clear();
        CosmeticCleanup.run(retained.stream().map(texture -> (Runnable) () -> MinecraftClient.getInstance().getTextureManager()
                .destroyTexture(texture.texture())).toArray(Runnable[]::new));
    }
}
