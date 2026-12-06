package dev.renderhud.deobfuscated.navigation;

import dev.lunarmodules.modules.minimap.MapEngine;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;
import org.lwjgl.opengl.GL11;

/** Map engine's texture mutations remain in native render-thread order. */
final class NativeMapTextures implements MapEngine.Textures {
    private NativeImageBackedTexture texture;
    public void release(String resource) { delete(resource); }
    public void allocate(String resource, boolean blur, boolean mipmap, int width, int height, String format, boolean flag) {
        var image = new NativeImage(width, height, false);
        image.fillRect(0, 0, width, height, 0xff000000);
        texture = new NativeImageBackedTexture(image);
        texture.setFilter(blur, mipmap);
        MinecraftClient.getInstance().getTextureManager().registerTexture(Identifier.of(resource), texture);
        texture.upload();
    }
    public void delete(String resource) {
        if (texture != null) {
            MinecraftClient.getInstance().getTextureManager().destroyTexture(Identifier.of(resource));
            texture = null;
        }
    }
    public void bindMainRenderTarget(boolean flag) { MinecraftClient.getInstance().getFramebuffer().beginWrite(flag); }
    public int maximumTextureSize() { return GL11.glGetInteger(GL11.GL_MAX_TEXTURE_SIZE); }
    public void upload(String resource, int x, int y, int width, int height, int[] colors) {
        if (texture == null) throw new IllegalStateException("Map texture is not allocated");
        NativeImage image = texture.getImage();
        if (image == null) throw new IllegalStateException("Map texture is closed");
        for (int dz = 0; dz < height; dz++) for (int dx = 0; dx < width; dx++)
            image.setColorArgb(x + dx, y + dz, colors[dz * width + dx]);
        texture.bindTexture();
        image.upload(0, x, y, x, y, width, height, false);
        NavigationEvidence.drawn("minimap-upload");
    }
}
