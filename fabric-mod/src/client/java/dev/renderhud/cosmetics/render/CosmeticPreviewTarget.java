package dev.renderhud.cosmetics.render;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.SkinTextures;
import net.minecraft.client.util.math.MatrixStack;
import org.lwjgl.system.MemoryUtil;

import java.nio.ByteBuffer;

/** A true depth-tested 3D target for one original PLAYER or COSMETIC image source. */
final class CosmeticPreviewTarget implements AutoCloseable {
    private SimpleFramebuffer framebuffer;
    private ByteBuffer pixels;
    private PlayerEntityModel wide, slim;
    private final long created = System.nanoTime();
    private final BufferAllocator allocator = new BufferAllocator(256 * 1024);
    private final CosmeticPreviewBuffers buffers = new CosmeticPreviewBuffers(allocator, () -> framebuffer.beginWrite(false));
    private boolean closed;

    boolean render(WebModelElement element, CosmeticRenderRuntime.Geometry geometry, PreviewSkinTextures skins) {
        RenderSystem.assertOnRenderThread();
        try (var incoming = new PreviewRenderState()) {
            incoming.prepare(element.width(), element.height());
            SkinTextures skin = element.type().equals("PLAYER") ? skins.resolve(element) : null;
            if (element.type().equals("PLAYER") && skin == null) return false;
            resize(element.width(), element.height());
            framebuffer.setClearColor(0, 0, 0, 0);
            framebuffer.clear();
            framebuffer.beginWrite(true);
            var state = new PlayerEntityRenderState();
            state.age = (System.nanoTime() - created) / 50_000_000f;
            state.id = -1;
            state.skinTextures = skin;
            state.baseScale = state.ageScale = 1;
            state.hatVisible = state.jacketVisible = state.leftPantsLegVisible = state.rightPantsLegVisible = true;
            state.leftSleeveVisible = state.rightSleeveVisible = state.capeVisible = true;
            state.limbAmplitudeInverse = 1;
            var matrices = new MatrixStack();
            boolean rendered;
            try {
                if (element.type().equals("PLAYER")) {
                    PlayerEntityModel player = player(skin.model() == SkinTextures.Model.SLIM);
                    player.setVisible(true);
                    player.setAngles(state);
                    PreviewDisplay.of(element.text("display", "DEFAULT")).transform(matrices, element);
                    player.render(matrices, buffers.skin(skin.texture()),
                            LightmapTextureManager.MAX_LIGHT_COORDINATE, OverlayTexture.DEFAULT_UV);
                    geometry.preview(element.payload(), player, state, matrices, buffers, LightmapTextureManager.MAX_LIGHT_COORDINATE);
                    rendered = true;
                } else {
                    float spin = element.flag("spin") ? state.age * 2 : 0;
                    geometry.cardCamera(element.payload(), state, matrices, new CosmeticPreviewCamera.View(width(), height(), element.zoom(),
                            element.panX, element.panY, element.horizontal, element.vertical, spin));
                    rendered = geometry.preview(element.payload(), null, state, matrices, buffers, LightmapTextureManager.MAX_LIGHT_COORDINATE);
                }
                buffers.draw();
            } catch (RuntimeException | Error failure) {
                // Finish pending batches while the preview framebuffer and render state are still bound.
                try { buffers.draw(); } catch (RuntimeException | Error flushFailure) { if (flushFailure != failure) failure.addSuppressed(flushFailure); }
                throw failure;
            }
            if (!rendered) return false;
            framebuffer.beginWrite(false);
            incoming.readPixels(width(), height(), pixels);
            return true;
        }
    }

    int width() { return framebuffer == null ? 0 : framebuffer.textureWidth; }
    int height() { return framebuffer == null ? 0 : framebuffer.textureHeight; }
    ByteBuffer pixels() { return pixels.asReadOnlyBuffer(); }

    private PlayerEntityModel player(boolean thin) {
        var models = MinecraftClient.getInstance().getLoadedEntityModels();
        if (thin) {
            if (slim == null) slim = new PlayerEntityModel(models.getModelPart(EntityModelLayers.PLAYER_SLIM), true);
            return slim;
        }
        if (wide == null) wide = new PlayerEntityModel(models.getModelPart(EntityModelLayers.PLAYER), false);
        return wide;
    }

    private void resize(int width, int height) {
        if (width() == width && height() == height) return;
        var oldFramebuffer = framebuffer; framebuffer = null;
        var oldPixels = pixels; pixels = null;
        CosmeticCleanup.run(
                () -> { if (oldFramebuffer != null) oldFramebuffer.delete(); },
                () -> { if (oldPixels != null) MemoryUtil.memFree(oldPixels); });
        framebuffer = new SimpleFramebuffer(width, height, true);
        pixels = MemoryUtil.memAlloc(Math.multiplyExact(Math.multiplyExact(width, height), 4));
    }

    @Override public void close() {
        RenderSystem.assertOnRenderThread();
        if (closed) return;
        closed = true;
        var oldFramebuffer = framebuffer; framebuffer = null;
        var oldPixels = pixels; pixels = null;
        wide = slim = null;
        CosmeticCleanup.run(
                () -> { if (oldFramebuffer != null) try (var incoming = new PreviewRenderState()) { oldFramebuffer.delete(); } },
                () -> { if (oldPixels != null) MemoryUtil.memFree(oldPixels); },
                allocator::close);
    }
}
