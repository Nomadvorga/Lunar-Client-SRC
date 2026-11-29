package dev.renderhud.client.web;

import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/** Offline assertions and an optional real native smoke; never launches Minecraft. */
public final class BackendChecks {
    public static void main(String[] args) throws Exception {
        pureChecks();
        if (args.length > 0) nativeChecks(Path.of(args[0]).toRealPath(), args.length > 1 ? Path.of(args[1]) : null);
        System.out.println("ALL REQUESTED CHECKS PASSED");
    }

    private static void pureChecks() {
        SoftwareTextures textures = new SoftwareTextures();
        int id = textures.create(3, 2);
        check(textures.copy(id).isEmpty(), "No frame before native upload");
        ByteBuffer pixels = ByteBuffer.allocateDirect(32);
        pixels.put(20, (byte) 3).put(21, (byte) 2).put(22, (byte) 1).put(23, (byte) 128);
        textures.upload(id, pixels, 1, 1, 1, 1, 16);
        var first = textures.copy(id).orElseThrow();
        check(first.argb(1, 1) == 0x80010203, "BGRA stride / dirty offset / alpha");
        check(first.argb(0, 0) == 0, "Dirty upload preserves other pixels");
        check(first.bgra().isReadOnly(), "Frames read-only");
        pixels.put(22, (byte) 9);
        textures.upload(id, pixels, 1, 1, 1, 1, 16);
        var second = textures.copy(id).orElseThrow();
        check(first.argb(1, 1) == 0x80010203 && second.argb(1, 1) == 0x80090203,
                "Snapshot lifetime independent of subsequent native buffers");
        check(second.sequence() > first.sequence(), "Dirty sequence increases");
        expectFailure(() -> textures.upload(id, pixels, 2, 1, 2, 1, 16));
        expectFailure(() -> WebOsrBackend.checkSize(0, 20));
        check(WebOsrInput.modifiers(1 | 2 | 4 | 8 | 16 | 32) == 287, "GLFW modifiers != native masks");
        check(WebOsrInput.virtualKey(256) == 27 && WebOsrInput.virtualKey(262) == 39
                && WebOsrInput.virtualKey(290) == 112 && WebOsrInput.virtualKey(327) == 103,
                "GLFW escape, arrows, function keys and keypad translate to VK");
        System.out.println("PASS: software pixel contract, snapshots, invalid input, GLFW/VK mapping");
    }

    private static void nativeChecks(Path runtime, Path canonical) throws Exception {
        if (canonical != null) {
            try (WebOsrBackend backend = WebOsrBackend.initialize(runtime, canonical, "", 800, 600,
                    new WebOsrBackend.MessageListener() {
                        @Override public String onMessage(String name, List<String> arguments) {
                            System.out.println("CANONICAL MESSAGE " + name + " " + arguments);
                            return null;
                        }
                        @Override public void onLog(String level, String message) {
                            System.out.println(level + ": " + message);
                        }
                    })) {
                awaitReady(backend);
                awaitFrame(backend, 800, 600);
                System.out.println("CANONICAL DOCUMENT " + eval(backend, "location.href + ' scripts=' + document.scripts.length"));
                check("function".equals(eval(backend, "typeof window.lunarInternalInvoke")), "Canonical native bridge");
                System.out.println("PASS: canonical document load and native surface (game payloads not supplied)");
            }
            return;
        }
        Path fixture = runtime.getParent().resolve("check-ui");
        Files.createDirectories(fixture);
        Files.writeString(fixture.resolve("index.html"), """
                <!doctype html><html><head><meta charset="utf-8"><style>
                html,body {margin:0;background:transparent;overflow:hidden}
                #red {position:absolute;left:0;top:0;width:20px;height:20px;background:#f00}
                #alpha {position:absolute;left:24px;top:0;width:20px;height:20px;background:rgba(0,0,255,.5)}
                input {position:absolute;left:0;top:40px;width:140px;height:24px}
                button {position:absolute;left:0;top:90px;width:100px;height:25px}
                </style></head><body><div id="red"></div><div id="alpha"></div>
                <input id="field"><button id="button" onclick="window.clicked=true">Click</button>
                <script>window.inputEvents=[];document.addEventListener('keydown', e => inputEvents.push(e.keyCode));</script>
                </body></html>
                """);
        List<String> calls = new ArrayList<>();
        WebOsrBackend.MessageListener listener = new WebOsrBackend.MessageListener() {
            @Override public String onMessage(String name, List<String> values) {
                calls.add(name + ":" + values);
                System.out.println("NATIVE MESSAGE " + name + " " + values);
                return name.equals("echo") ? "native-result" : null;
            }
            @Override public void onLog(String level, String message) { System.out.println(level + ": " + message); }
            @Override public void onLoad(boolean ready, String url, String error) {
                System.out.println("LOAD ready=" + ready + " " + url + " error=" + error);
            }
        };
        try (WebOsrBackend backend = WebOsrBackend.initialize(runtime, fixture,
                "window.bridgeInjected='ready';", 160, 128, listener)) {
            awaitReady(backend);
            check("ready".equals(eval(backend, "window.bridgeInjected")), "Injected bridge JS executes");
            check("literal-result".equals(eval(backend, "'literal-result'")), "JS result channel returns actual results");
            check(eval(backend, "void 0") == null, "Undefined JS result");
            check("async-ok".equals(eval(backend, "Promise.resolve('async-ok')")), "Asynchronous JS result");
            try {
                eval(backend, "throw new Error('expected-smoke-error')");
                throw new AssertionError("JS exceptions must reject evaluation");
            } catch (java.util.concurrent.CompletionException expected) {
                check(expected.getCause().getMessage().contains("expected-smoke-error"), "JS exception detail");
            }
            eval(backend, "window.lunar.echo('hello', 123).then(v=>window.roundtrip=v); 'queued'");
            long deadline = System.nanoTime() + 5_000_000_000L;
            while (!"native-result".equals(eval(backend, "window.roundtrip"))) {
                if (System.nanoTime() > deadline) throw new AssertionError("Native FunctionJS promise did not resolve");
            }
            check(calls.equals(List.of("echo:[hello, 123]")), "Native callback method / argument contract");
            var frame = awaitFrame(backend, 160, 128);
            System.out.printf("NATIVE PIXELS red=%08x alpha=%08x clear=%08x%n",
                    frame.argb(5, 5), frame.argb(29, 5), frame.argb(60, 5));
            check(frame.argb(5, 5) == 0xFFFF0000, "Original native software pixel order is BGRA8");
            check(frame.argb(60, 5) == 0, "Transparent native browser surface");
            check((frame.argb(29, 5) >>> 24) >= 126 && (frame.argb(29, 5) >>> 24) <= 129,
                    "Native alpha channel");
            backend.setFocus(true);
            eval(backend, "document.getElementById('field').focus(); 'focused'");
            backend.key(65, 30, 1, 0);
            backend.character('a', 0);
            backend.key(65, 30, 0, 0);
            check("a".equals(eval(backend, "document.getElementById('field').value")), "Native key / character events");
            backend.character(0x0416, 0);
            check("a\u0416".equals(eval(backend, "document.getElementById('field').value")), "BMP Unicode character input");
            try {
                backend.character(0x1F600, 0);
                throw new AssertionError("Native supplementary-character limitation must be explicit");
            } catch (UnsupportedOperationException expected) { }
            backend.key(256, 1, 1, 0);
            check("true".equals(eval(backend, "String(inputEvents.includes(27))")), "Native Windows VK escape");
            backend.mouseMove(30, 102, 0);
            backend.mouseButton(WebOsrBackend.MouseButton.LEFT, true, 30, 102, 0);
            backend.mouseButton(WebOsrBackend.MouseButton.LEFT, false, 30, 102, 0);
            check("true".equals(eval(backend, "String(window.clicked)")), "Native mouse click");
            backend.mouseWheel(0, -40, 30, 102, 0);
            eval(backend, "window.lunar.subscribe('check', e=>window.eventValue=e.detail.value); 'subscribed'");
            backend.dispatchEvent("check", "{\"value\":\"event-ok\"}");
            check("event-ok".equals(eval(backend, "window.eventValue")), "Java to original JS event bus");
            backend.resize(200, 150);
            awaitFrame(backend, 200, 150);
            check("200".equals(eval(backend, "String(innerWidth)")), "Native resize");
            backend.setDeviceScaleFactor(1.0);
            backend.setFocus(false);
        }
        System.out.println("PASS: native startup, local filesystem, bridge, JS, pixels, input, resize, shutdown");
        try {
            WebOsrBackend.initialize(runtime, fixture, "", 160, 128, listener);
            throw new AssertionError("A second native engine must be rejected before entering unsafe native code");
        } catch (IllegalStateException expected) {
            check(expected.getMessage().contains("cannot recreate"), "Explicit native lifecycle limitation");
        }
    }

    private static String eval(WebOsrBackend backend, String javascript) throws Exception {
        CompletableFuture<String> result = backend.evaluate(javascript);
        long deadline = System.nanoTime() + 5_000_000_000L;
        while (!result.isDone() && System.nanoTime() < deadline) { backend.update(); Thread.sleep(5); }
        check(result.isDone(), "JS evaluation timeout");
        String value = result.join();
        System.out.println("EVAL " + javascript + " => " + value);
        return value;
    }

    private static void awaitReady(WebOsrBackend backend) throws Exception {
        long deadline = System.nanoTime() + 10_000_000_000L;
        while (!backend.isReady() && System.nanoTime() < deadline) { backend.update(); Thread.sleep(5); }
        check(backend.isReady(), "Native document ready timeout: " + backend.loadError());
    }

    private static WebOsrBackend.PixelFrame awaitFrame(WebOsrBackend backend, int width, int height) throws Exception {
        long deadline = System.nanoTime() + 5_000_000_000L;
        do {
            backend.update();
            var frame = backend.copyFrame();
            if (frame.isPresent() && frame.get().width() == width && frame.get().height() == height) return frame.get();
            Thread.sleep(5);
        } while (System.nanoTime() < deadline);
        throw new AssertionError("Native frame timeout " + width + "x" + height);
    }

    private static void check(boolean value, String message) { if (!value) throw new AssertionError(message); }
    private static void expectFailure(Runnable action) {
        try { action.run(); } catch (IllegalArgumentException expected) { return; }
        throw new AssertionError("Expected invalid input to fail");
    }
}
