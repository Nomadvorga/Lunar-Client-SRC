package dev.renderhud.deobfuscated.legacy;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.modules.crosshair.Crosshair;
import dev.lunarmodules.modules.serveraddress.ServerAddressModule;
import dev.renderhud.inventorypack.render.PortableTextures;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;

import java.awt.image.BufferedImage;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ForkJoinPool;

/** Images stay in native texture storage; portable owners decide when to generate/release them. */
final class LegacyTextures implements Crosshair.TextureServices, ServerAddressModule.TextureService, AutoCloseable {
    private final Set<String> uploaded = new HashSet<>();
    @Override public void upload(String resource, BufferedImage pixels) {
        var client = MinecraftClient.getInstance();
        NativeImage nativeImage = new NativeImage(pixels.getWidth(), pixels.getHeight(), false);
        try {
            for (int y = 0; y < pixels.getHeight(); y++) for (int x = 0; x < pixels.getWidth(); x++)
                nativeImage.setColorArgb(x, y, pixels.getRGB(x, y));
            var texture = new NativeImageBackedTexture(nativeImage);
            client.getTextureManager().registerTexture(PortableTextures.resolve(resource), texture);
            texture.upload();
            uploaded.add(resource);
        } catch (RuntimeException | Error failure) { nativeImage.close(); throw failure; }
    }
    @Override public void delete(String resource) {
        MinecraftClient.getInstance().getTextureManager().destroyTexture(PortableTextures.resolve(resource));
        uploaded.remove(resource);
    }
    @Override public void draw(HudCanvas canvas, String resource, float x, float y, float width, float height,
                               int argb, Crosshair.Blend blend) {
        if (!(canvas instanceof LegacyCanvas nativeCanvas)) throw new IllegalArgumentException("Native crosshair canvas required");
        nativeCanvas.crosshairTexture(resource, x, y, width, height, argb, blend == Crosshair.Blend.VANILLA_INVERT);
    }
    @Override public void worker(Runnable work) { ForkJoinPool.commonPool().execute(work); }
    @Override public void renderThread(Runnable work) { MinecraftClient.getInstance().execute(work); }
    @Override public ServerAddressModule.TextureId uploadDynamic(String name, BufferedImage image) {
        var value = new ServerAddressModule.TextureId("renderhud", "portable/" + name);
        upload(value.namespace() + ":" + value.path(), image);
        return value;
    }
    @Override public void delete(ServerAddressModule.TextureId texture) { delete(texture.namespace() + ":" + texture.path()); }
    @Override public void close() { for (String resource : Set.copyOf(uploaded)) delete(resource); }
}
