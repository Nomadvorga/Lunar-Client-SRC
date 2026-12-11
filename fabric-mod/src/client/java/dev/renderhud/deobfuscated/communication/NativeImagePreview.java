package dev.renderhud.deobfuscated.communication;

import dev.lunarmodules.modules.chat.HoverImagePreview;
import dev.renderhud.inventorypack.render.PortableDrawContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import javax.imageio.ImageIO;

/** Native services for recovered C_03202. Network and GPU ownership stay outside the portable policy. */
final class NativeImagePreview implements HoverImagePreview.Services, AutoCloseable {
    private final ExecutorService worker = Executors.newSingleThreadExecutor(task -> {
        Thread thread = new Thread(task, "renderhud-chat-image");
        thread.setDaemon(true);
        return thread;
    });
    private boolean textureLoaded;
    boolean textureLoaded() { return textureLoaded; }

    public String topPrivateDomain(String host) {
        return com.google.common.net.InternetDomainName.from(host).topPrivateDomain().toString();
    }
    public Future<BufferedImage> submit(Callable<BufferedImage> task) { return worker.submit(task); }
    public long cacheNanos() { return System.nanoTime(); }
    public HoverImagePreview.Connection open(HoverImagePreview.Request request) throws Exception {
        var fixture = ImagePreviewRuntimeEvidence.connection(request);
        if (fixture != null) return fixture;
        if (CommunicationModules.networkSuppressed()) throw new IOException("Image transport disabled in evidence mode");
        URI uri = URI.create(request.url());
        if (!"https".equalsIgnoreCase(uri.getScheme())) throw new IOException("Image URL requires HTTPS");
        HttpURLConnection connection = (HttpURLConnection) uri.toURL().openConnection();
        connection.setConnectTimeout(5000);
        connection.setReadTimeout(5000);
        // Redirects are rejected; a second host cannot bypass the recovered domain allowlist.
        connection.setInstanceFollowRedirects(false);
        connection.setRequestMethod(request.method());
        request.headers().forEach(connection::setRequestProperty);
        return new HoverImagePreview.Connection() {
            public InputStream input() throws Exception {
                int status = connection.getResponseCode();
                if (status != HttpURLConnection.HTTP_OK) throw new IOException("Image HTTP status " + status);
                byte[] bytes;
                try (InputStream stream = connection.getInputStream()) { bytes = stream.readNBytes(8 * 1024 * 1024 + 1); }
                if (bytes.length > 8 * 1024 * 1024) throw new IOException("Image exceeds 8 MiB");
                try (var input = ImageIO.createImageInputStream(new ByteArrayInputStream(bytes))) {
                    var readers = ImageIO.getImageReaders(input);
                    if (!readers.hasNext()) throw new IOException("Unsupported image");
                    var reader = readers.next();
                    try {
                        reader.setInput(input);
                        long pixels = (long) reader.getWidth(0) * reader.getHeight(0);
                        if (pixels <= 0 || pixels > 16_777_216) throw new IOException("Image exceeds 16 megapixels");
                    } finally { reader.dispose(); }
                }
                return new ByteArrayInputStream(bytes);
            }
            public void disconnect() { connection.disconnect(); }
        };
    }
    public Object createNativeTexture(BufferedImage convertedPixels) {
        NativeImage nativeImage = new NativeImage(convertedPixels.getWidth(), convertedPixels.getHeight(), false);
        try {
            for (int y = 0; y < nativeImage.getHeight(); y++) for (int x = 0; x < nativeImage.getWidth(); x++) {
                // C_03202 already exchanged R/B for the original ABGR upload. Yarn's setter accepts ARGB.
                int abgr = convertedPixels.getRGB(x, y);
                int argb = abgr & 0xff00ff00 | (abgr & 255) << 16 | (abgr >>> 16 & 255);
                nativeImage.setColorArgb(x, y, argb);
            }
            return new NativeImageBackedTexture(nativeImage);
        } catch (RuntimeException | Error failure) { nativeImage.close(); throw failure; }
    }
    public void deleteTexture(String resource) {
        if (textureLoaded) MinecraftClient.getInstance().getTextureManager().destroyTexture(Identifier.of(resource));
        textureLoaded = false;
    }
    public void loadTexture(String resource, Object texture) {
        MinecraftClient.getInstance().getTextureManager().registerTexture(Identifier.of(resource), (NativeImageBackedTexture) texture);
        textureLoaded = true;
    }
    public void error(Exception error) { CommunicationModules.LOG.debug("Chat image preview failed", error); }
    void releaseTexture() { deleteTexture(HoverImagePreview.TEXTURE); }
    static HoverImagePreview.Canvas canvas(PortableDrawContext draw) {
        return new HoverImagePreview.Canvas() {
            public void stateM01243() { draw.flush(); }
            public void color(float r, float g, float b, float a) { /* Quad carries explicit white vertex colors. */ }
            public void translate(double x, double y, double z) { draw.translate(x, y, z); }
            public void texturedQuad(String resource, List<HoverImagePreview.Vertex> vertices, boolean batched) {
                draw.texturedQuad(resource, vertices.stream().map(vertex -> new PortableDrawContext.TextureVertex(
                        vertex.x(), vertex.y(), vertex.z(), vertex.u(), vertex.v(), 0xffffffff)).toList());
            }
        };
    }
    public void close() { releaseTexture(); worker.shutdownNow(); }
}
