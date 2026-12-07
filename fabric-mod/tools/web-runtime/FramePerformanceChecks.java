package dev.renderhud.client.web;

import com.sun.management.ThreadMXBean;
import dev.renderhud.menu.WebFrameColors;
import net.minecraft.client.texture.NativeImage;

import java.lang.management.ManagementFactory;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/** Actual Java/Minecraft CPU-path measurements; does not claim to measure native rendering or GL. */
public final class FramePerformanceChecks {
    private static volatile int sink;

    public static void main(String[] args) throws Exception {
        colorChecks();
        surfaceChecks();
        nativeImageChecks();
        System.out.println("PASS: exhaustive channel rounding, padded rows, borrowed ownership/locking, snapshot stability and actual NativeImage parity");
        int width = args.length > 0 ? Integer.parseInt(args[0]) : 1920;
        int height = args.length > 1 ? Integer.parseInt(args[1]) : 1080;
        System.out.printf(Locale.ROOT, "CPU BENCHMARK Java=%s surface=%dx%d warmup=30 samples=80 (no native renderer / GL upload)\n",
                System.getProperty("java.version"), width, height);
        for (String mix : new String[]{"mostly-transparent", "translucent", "opaque"}) benchmark(width, height, mix);
    }

    private static void colorChecks() {
        for (int alpha = 0; alpha < 256; alpha++) for (int channel = 0; channel < 256; channel++) {
            for (int shift : new int[]{0, 8, 16}) {
                int color = alpha << 24 | channel << shift;
                check(WebFrameColors.straightArgb(color) == originalStraightArgb(color), "Rounded channel conversion");
            }
        }
        ByteBuffer padded = ByteBuffer.allocate(32).order(ByteOrder.BIG_ENDIAN);
        int[] colors = {0x80800000, 0x80000080, 0x40808080, 0xFF123456, 0x00123456, 0x01010101};
        for (int index = 0; index < colors.length; index++) {
            int offset = index / 3 * 16 + index % 3 * 4;
            padded.order(ByteOrder.LITTLE_ENDIAN).putInt(offset, colors[index]).order(ByteOrder.BIG_ENDIAN);
        }
        padded.position(9).limit(11);
        var pixels = WebFrameColors.argbPixels(padded, 3, 2, 16);
        for (int color : colors) check(pixels.applyAsInt(0) == originalStraightArgb(color), "BGRA endian and row padding");
        check(padded.position() == 9 && padded.limit() == 11 && padded.order() == ByteOrder.BIG_ENDIAN,
                "Caller buffer cursor and order preserved");
        expectIllegal(() -> WebFrameColors.argbPixels(padded, 3, 2, 11));
        expectIllegal(() -> WebFrameColors.argbPixels(padded, 3, 3, 16));
        expectIllegal(() -> WebFrameColors.argbPixels(padded, Integer.MAX_VALUE, 1, 16));
    }

    private static void surfaceChecks() throws Exception {
        SoftwareTextures textures = new SoftwareTextures();
        int id = textures.create(3, 2);
        check(!textures.visit(id, -1, frame -> { throw new AssertionError("Uninitialized frame"); }), "No frame before upload");
        ByteBuffer input = ByteBuffer.allocateDirect(32).order(ByteOrder.LITTLE_ENDIAN);
        input.putInt(0, 0x80800000).putInt(20, 0x80000080);
        textures.upload(id, input, 0, 0, 3, 2, 16);
        var snapshot = textures.copy(id).orElseThrow();
        check(!textures.visit(id, snapshot.sequence(), frame -> { throw new AssertionError("Unchanged frame"); }), "Sequence skip");
        CountDownLatch attempting = new CountDownLatch(1);
        AtomicReference<CompletableFuture<Void>> upload = new AtomicReference<>();
        textures.visit(id, -1, frame -> {
            check(frame.width() == 3 && frame.height() == 2 && frame.rowBytes() == 12, "Borrowed dimensions");
            check(frame.bgra().order(ByteOrder.LITTLE_ENDIAN).getInt(16) == 0x80000080, "Padded native rows become packed");
            try { frame.bgra().put(0, (byte) 0); throw new AssertionError("Writable borrowed frame"); }
            catch (ReadOnlyBufferException expected) { }
            upload.set(CompletableFuture.runAsync(() -> {
                attempting.countDown();
                input.putInt(20, 0xFF123456);
                textures.upload(id, input, 1, 1, 1, 1, 16);
            }));
            try { check(attempting.await(5, TimeUnit.SECONDS), "Upload worker started"); }
            catch (InterruptedException failure) { throw new AssertionError(failure); }
            check(!upload.get().isDone() && frame.bgra().order(ByteOrder.LITTLE_ENDIAN).getInt(16) == 0x80000080,
                    "Surface is locked throughout synchronous visit");
        });
        upload.get().get(5, TimeUnit.SECONDS);
        check(snapshot.argb(1, 1) == 0x80000080, "Independent snapshot survives later uploads");
        var updated = textures.copy(id, snapshot.sequence()).orElseThrow();
        check(updated.argb(1, 1) == 0xFF123456 && updated.argb(0, 0) == 0x80800000, "Dirty rectangle preserves untouched pixels");
        try { textures.visit(id, -1, frame -> { throw new IllegalStateException("consumer"); }); }
        catch (IllegalStateException expected) { }
        check(textures.visit(id, -1, frame -> { }), "Consumer exception releases lock");
        textures.resize(id, 2, 2);
        check(!textures.visit(id, -1, frame -> { }), "Resize waits for new native pixels");
        ByteBuffer packed = ByteBuffer.allocateDirect(16).order(ByteOrder.LITTLE_ENDIAN);
        packed.putInt(0, 0x11223344).putInt(12, 0x55667788);
        textures.upload(id, packed, 0, 0, 2, 2, 8);
        var resized = textures.copy(id).orElseThrow();
        check(resized.argb(0, 0) == 0x11223344 && resized.argb(1, 1) == 0x55667788
                && resized.sequence() > updated.sequence(), "Contiguous upload and monotonic resize sequence");
    }

    private static void nativeImageChecks() {
        int width = 256, height = 256, rowBytes = width * 4 + 16;
        ByteBuffer input = ByteBuffer.allocate(rowBytes * height).order(ByteOrder.LITTLE_ENDIAN);
        for (int y = 0; y < height; y++) for (int x = 0; x < width; x++)
            input.putInt(y * rowBytes + x * 4, y << 24 | x << 16 | (255 - x) << 8 | x);
        try (NativeImage before = new NativeImage(width, height, true); NativeImage after = new NativeImage(width, height, true)) {
            originalFill(before, input, width, height, rowBytes);
            after.apply(WebFrameColors.argbPixels(input, width, height, rowBytes));
            check(Arrays.equals(before.copyPixelsAbgr(), after.copyPixelsAbgr()), "Actual NativeImage RGBA/ARGB memory parity");
        }
    }

    private static void benchmark(int width, int height, String mix) {
        SoftwareTextures textures = new SoftwareTextures();
        int id = textures.create(width, height);
        ByteBuffer input = ByteBuffer.allocateDirect(width * height * 4).order(ByteOrder.LITTLE_ENDIAN);
        int state = 0x12345678;
        for (int i = 0; i < width * height; i++) {
            state = state * 1664525 + 1013904223;
            int alpha = switch (mix) {
                case "mostly-transparent" -> i % 20 < 15 ? 0 : i % 20 == 19 ? 255 : 1 + ((state >>> 24) % 254);
                case "opaque" -> 255;
                default -> 1 + ((state >>> 24) % 254);
            };
            int r = (state & 255) * alpha / 255, g = ((state >>> 8) & 255) * alpha / 255, b = ((state >>> 16) & 255) * alpha / 255;
            input.putInt(i * 4, alpha << 24 | r << 16 | g << 8 | b);
        }
        textures.upload(id, input, 0, 0, width, height, width * 4);
        try (NativeImage before = new NativeImage(width, height, true); NativeImage after = new NativeImage(width, height, true)) {
            Runnable oldPath = () -> {
                var snapshot = textures.copy(id).orElseThrow();
                originalFill(before, snapshot.bgra().order(ByteOrder.LITTLE_ENDIAN), width, height, snapshot.rowBytes());
                sink = before.getColorArgb(width - 1, height - 1);
            };
            Runnable newPath = () -> textures.visit(id, -1, frame -> {
                after.apply(WebFrameColors.argbPixels(frame.bgra(), width, height, frame.rowBytes()));
                sink = after.getColorArgb(width - 1, height - 1);
            });
            for (int i = 0; i < 30; i++) { oldPath.run(); newPath.run(); }
            Measurement old = new Measurement(), improved = new Measurement();
            // Alternate order to avoid measuring a warm CPU/cache for just one implementation.
            for (int i = 0; i < 80; i++) {
                if ((i & 1) == 0) { old.sample(i, oldPath); improved.sample(i, newPath); }
                else { improved.sample(i, newPath); old.sample(i, oldPath); }
            }
            check(Arrays.equals(before.copyPixelsAbgr(), after.copyPixelsAbgr()), "Benchmark final bytes agree");
            old.print(mix, "clone+setColorArgb");
            improved.print(mix, "borrow+NativeImage.apply+lookup");
        }
    }

    private static final class Measurement {
        final long[] nanos = new long[80];
        final ThreadMXBean allocation = (ThreadMXBean) ManagementFactory.getThreadMXBean();
        long bytes;

        void sample(int index, Runnable action) {
            long allocated = allocation.getThreadAllocatedBytes(Thread.currentThread().threadId());
            long start = System.nanoTime();
            action.run();
            nanos[index] = System.nanoTime() - start;
            bytes += allocation.getThreadAllocatedBytes(Thread.currentThread().threadId()) - allocated;
        }

        void print(String mix, String path) {
            Arrays.sort(nanos);
            System.out.printf(Locale.ROOT, "%s %s: median=%.3fms p95=%.3fms mean=%.3fms allocated=%d bytes/frame\n",
                    mix, path, nanos[40] / 1e6, nanos[75] / 1e6, Arrays.stream(nanos).average().orElseThrow() / 1e6, bytes / 80);
        }
    }

    private static void originalFill(NativeImage image, ByteBuffer input, int width, int height, int rowBytes) {
        for (int y = 0; y < height; y++) for (int x = 0; x < width; x++)
            image.setColorArgb(x, y, originalStraightArgb(input.getInt(y * rowBytes + x * 4)));
    }

    private static int originalStraightArgb(int color) {
        int a = color >>> 24;
        if (a == 0) return 0;
        if (a == 255) return color;
        int r = Math.min(255, (((color >>> 16) & 255) * 255 + a / 2) / a);
        int g = Math.min(255, (((color >>> 8) & 255) * 255 + a / 2) / a);
        int b = Math.min(255, ((color & 255) * 255 + a / 2) / a);
        return a << 24 | r << 16 | g << 8 | b;
    }

    private static void check(boolean value, String message) { if (!value) throw new AssertionError(message); }
    private static void expectIllegal(Runnable action) {
        try { action.run(); }
        catch (IllegalArgumentException expected) { return; }
        throw new AssertionError("Invalid dimensions accepted");
    }
}
