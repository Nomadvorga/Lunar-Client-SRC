package dev.renderhud.modules.crosshair;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;

import java.awt.image.BufferedImage;
import java.util.Locale;

/** Fabric 1.21.4 adapter for Lunar's lazy custom_crosshair_<id> textures. */
public final class CrosshairTextureLifecycle implements AutoCloseable {
    private final MinecraftClient client;
    private final Identifier id;
    private NativeImageBackedTexture texture;
    private boolean dirty = true;

    public CrosshairTextureLifecycle(MinecraftClient client, String id) {
        this.client = client;
        this.id = Identifier.of("lunar", "custom_crosshair_" + id.toLowerCase(Locale.ROOT));
    }
    public Identifier id() { return id; }
    public void reload() { dirty = true; }
    public void ensure(BufferedImage image) {
        if (!dirty && texture != null) return;
        closeTexture();
        NativeImage nativeImage = new NativeImage(image.getWidth(), image.getHeight(), true);
        for (int y = 0; y < image.getHeight(); y++) for (int x = 0; x < image.getWidth(); x++)
            nativeImage.setColorArgb(x, y, image.getRGB(x, y));
        texture = new NativeImageBackedTexture(nativeImage);
        texture.setFilter(true, false); texture.setClamp(true);
        client.getTextureManager().registerTexture(id, texture);
        texture.upload(); dirty = false;
    }
    private void closeTexture() {
        if (texture != null) { client.getTextureManager().destroyTexture(id); texture = null; }
    }
    @Override public void close() { closeTexture(); dirty = true; }
}
