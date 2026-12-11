package dev.renderhud.menu;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.renderhud.client.web.WebOsrBackend;

import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.BooleanSupplier;

/** Real native IMGSRC-V1 decoding/update/orientation checks, without Minecraft or OpenGL. */
public final class NativeImageSourceCheck {
    private WebOsrBackend web;
    private final MenuBridge bridge = new MenuBridge(new TestHost());
    private CompletableFuture<String> polling;
    private int assertions;
    private final com.google.gson.JsonArray samples = new com.google.gson.JsonArray();

    public static void main(String[] args) throws Exception { new NativeImageSourceCheck().run(Path.of(args[0])); }

    private void run(Path output) throws Exception {
        Path runtime = Path.of("tools/web-runtime/runtime").toRealPath();
        String bootstrap = "window.renderhudBridgeBootstrap=" + bridge.bootstrap() + ";"
                + Files.readString(Path.of("src/main/resources/assets/renderhud/web/bridge.js"));
        try (var backend = WebOsrBackend.initialize(runtime, runtime.resolve("ui"), bootstrap, 320, 240,
                new WebOsrBackend.MessageListener() {
                    public String onMessage(String method, List<String> args) { return bridge.dispatchNative(method, args); }
                })) {
            web = backend; await(web::isReady);
            await(() -> "true".equals(completed("document.body.innerText.includes('Singleplayer')")));
            web.updateImageSource("PIPELINE_CHECK", 2, 2, pixels(0xffff0000, 0xff00ff00, 0xff0000ff, 0xffffffff));
            check(web.imageSourceCount() == 1, "one bound source");
            eval("(()=>{const c=document.createElement('div');c.id='native-image-check';c.style.cssText='position:fixed;left:0;top:0;width:100%;height:100%;background:black;z-index:2147483647';"
                    + "const e=document.createElement('img');e.id='native-image';e.src='PIPELINE_CHECK.imgsrc';e.style.cssText='position:absolute;left:20px;top:20px;width:32px;height:32px;image-rendering:pixelated;transform:scaleY(-1)';c.appendChild(e);document.body.appendChild(c);return true;})()");
            await(() -> "true".equals(completed("document.getElementById('native-image').complete&&document.getElementById('native-image').naturalWidth===2")));
            pump(500);
            sample(24, 24, 0xff0000ff, "top-left original CSS flip");
            sample(48, 24, 0xffffffff, "top-right");
            sample(24, 48, 0xffff0000, "bottom-left");
            sample(48, 48, 0xff00ff00, "bottom-right");
            web.updateImageSource("PIPELINE_CHECK", 2, 2, pixels(0xffffff00, 0xffffff00, 0xffffff00, 0xffffff00));
            pump(250); sample(24, 24, 0xffffff00, "bound source updates without image reload");
            web.updateImageSource("PIPELINE_CHECK", 4, 2, pixels(0xff00ffff, 0xff00ffff, 0xff00ffff, 0xff00ffff,
                    0xff00ffff, 0xff00ffff, 0xff00ffff, 0xff00ffff));
            pump(250); sample(24, 24, 0xff00ffff, "bound source resize");
            web.updateImageSource("PIPELINE_CHECK", 2, 2, pixels(0x80800000, 0x80800000, 0x80800000, 0x80800000));
            pump(250); sample(24, 24, 0xff800000, "premultiplied translucent source over black");
            web.updateImageSource("PIPELINE_CHECK", 2, 2, pixels(0, 0, 0, 0));
            pump(250); sample(24, 24, 0xff000000, "transparent source preserves the page background");
            eval("document.getElementById('native-image').remove();true");
            web.removeImageSource("PIPELINE_CHECK"); check(web.imageSourceCount() == 0, "source removal");
            web.updateImageSource("PIPELINE_CHECK", 2, 2, pixels(0xffffffff, 0xffffffff, 0xffffffff, 0xffffffff));
            check(web.imageSourceCount() == 1, "same source name can be recreated");
            web.removeImageSource("PIPELINE_CHECK");
            JsonObject result = new JsonObject(); result.addProperty("passed", true); result.addProperty("assertions", assertions);
            result.add("samples", samples);
            result.addProperty("scope", "Real original native TexturedImageSource + IMGSRC-V1 loading, CSS flip, pixel colors, updates, resize and disposal; no Minecraft geometry claim");
            Files.createDirectories(output.toAbsolutePath().getParent()); Files.writeString(output, result + "\n");
            System.out.println("PASS ORIGINAL IMAGE SOURCE " + assertions + " assertions");
        }
    }

    private CompletableFuture<String> predicate;
    private String completed(String expression) {
        if (predicate == null) predicate = web.evaluate(expression);
        if (!predicate.isDone()) return null;
        String result = predicate.join(); predicate = null; return result;
    }
    private void sample(int x, int y, int expected, String label) throws Exception {
        int actual = web.copyFrame().orElseThrow().argb(x, y);
        JsonObject sample = new JsonObject(); sample.addProperty("label", label); sample.addProperty("x", x); sample.addProperty("y", y);
        sample.addProperty("expectedArgb", Integer.toHexString(expected)); sample.addProperty("actualArgb", Integer.toHexString(actual)); samples.add(sample);
        if (actual != expected) {
            System.out.println("IMAGE_SOURCE_DIAGNOSTIC " + eval("JSON.stringify({w:innerWidth,h:innerHeight,rect:document.getElementById('native-image').getBoundingClientRect().toJSON(),body:document.body.innerText.slice(0,500),html:document.getElementById('native-image-check').outerHTML})"));
            var frame = web.copyFrame().orElseThrow();
            java.awt.image.BufferedImage image = new java.awt.image.BufferedImage(frame.width(), frame.height(), java.awt.image.BufferedImage.TYPE_INT_ARGB);
            for (int py = 0; py < frame.height(); py++) for (int px = 0; px < frame.width(); px++) image.setRGB(px, py, frame.argb(px, py));
            javax.imageio.ImageIO.write(image, "PNG", Path.of("build/native-image-source-failure.png").toFile());
        }
        check(actual == expected, label + " expected=" + Integer.toHexString(expected) + " actual=" + Integer.toHexString(actual));
    }
    private void check(boolean condition, String label) { if (!condition) throw new IllegalStateException(label); assertions++; }
    private static ByteBuffer pixels(int... argb) {
        ByteBuffer result = ByteBuffer.allocateDirect(argb.length * 4);
        for (int color : argb) result.put((byte) color).put((byte) (color >> 8)).put((byte) (color >> 16)).put((byte) (color >>> 24));
        return result.flip();
    }
    private String eval(String expression) throws Exception {
        var future = web.evaluate(expression); await(future::isDone); return future.join();
    }
    private void await(BooleanSupplier predicate) throws Exception {
        long deadline = System.nanoTime() + 15_000_000_000L;
        while (!predicate.getAsBoolean()) { if (System.nanoTime() > deadline) throw new IllegalStateException("Native image source timeout"); tick(); }
    }
    private void pump(long millis) throws Exception {
        long end = System.nanoTime() + millis * 1_000_000L; while (System.nanoTime() < end) tick();
    }
    private void tick() throws Exception {
        web.update();
        if (web.isReady()) {
            if (polling != null && polling.isDone()) {
                String result = polling.join(); polling = null;
                if (result != null) for (var command : JsonParser.parseString(result).getAsJsonArray())
                    web.evaluateNoResult("renderhudBridge.respond(" + bridge.dispatchCommand(command.getAsJsonObject()) + ");");
            }
            if (polling == null) polling = web.evaluate("renderhudBridge.drain()");
            var events = bridge.drainEvents(); if (!events.isEmpty()) web.evaluateNoResult("renderhudBridge.acceptEvents(" + events + ");");
        }
        web.copyFrame(); Thread.sleep(16);
    }
}
