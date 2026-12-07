package dev.renderhud.client.web;

import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.regex.Pattern;

/** Portable backend regressions. An optional runtime root enables an isolated, non-game JNI check. */
public final class BackendRegressionChecks {
    public record Payload(ByteBuffer buffer, int length, String mimeType, int statusCode) { }
    private enum Cursor { POINTER, CROSS, HAND, I_BEAM }

    public static void main(String[] args) throws Exception {
        textureChecks();
        filesystemChecks();
        inputChecks();
        String canonical = System.getProperty("webosr.canonicalUi");
        if (canonical != null) canonicalAssetChecks(Path.of(canonical));
        if (args.length > 0) nativeChecks(Path.of(args[0]).toRealPath());
        System.out.println("PASS: requested WebOSR backend regression checks");
    }

    private static void textureChecks() {
        SoftwareTextures textures = new SoftwareTextures();
        int id = textures.create(3, 2);
        ByteBuffer pixels = ByteBuffer.allocateDirect(32);
        pixels.putInt(0, 0x01020304).putInt(20, 0x8090A0B0);
        // JNI supplies the full bitmap, even for a dirty rectangle away from its origin.
        pixels.position(10).limit(12);
        textures.upload(id, pixels, 0, 0, 3, 2, 16);
        var first = textures.copy(id).orElseThrow();
        check(first.argb(0, 0) == 0x04030201 && first.argb(1, 1) == 0xB0A09080,
                "Full-bitmap offsets and padded rows are independent of the JNI buffer's cursor");
        check(pixels.position() == 10 && pixels.limit() == 12, "Native buffer position/limit preserved");
        check(textures.copy(id, first.sequence()).isEmpty(), "Unchanged frames skip framebuffer cloning");
        pixels.clear().putInt(20, 0x10203040);
        textures.upload(id, pixels, 1, 1, 1, 1, 16);
        var second = textures.copy(id, first.sequence()).orElseThrow();
        check(second.argb(0, 0) == first.argb(0, 0) && second.argb(1, 1) == 0x40302010,
                "Dirty uploads preserve pixels outside the dirty rectangle");
        check(first.argb(1, 1) == 0xB0A09080, "Snapshot bytes outlive subsequent native uploads");
        ByteBuffer readback = ByteBuffer.allocateDirect(32);
        for (int i = 0; i < 32; i++) readback.put(i, (byte) 0x7F);
        textures.read(id, readback, 3, 2, 16);
        check(readback.get(12) == 0x7F && readback.get(28) == 0x7F,
                "Readback preserves native row padding");
        check(readback.get(20) == 0x10 && readback.get(23) == 0x40, "Readback uses destination stride");
        textures.resize(id, 2, 3);
        check(textures.copy(id).isEmpty(), "Resize waits for a native upload before exposing new dimensions");
        ByteBuffer resized = ByteBuffer.allocateDirect(24);
        resized.putInt(0, 0x50607080);
        textures.upload(id, resized, 0, 0, 2, 3, 8);
        var third = textures.copy(id, second.sequence()).orElseThrow();
        check(third.width() == 2 && third.height() == 3 && third.sequence() > second.sequence(),
                "Frame sequence remains monotonic across native texture resize");
        expectFailure(() -> textures.upload(id, resized, Integer.MAX_VALUE, 0, 2, 1, 8));
        expectFailure(() -> textures.resize(Integer.MAX_VALUE, 2, 3));
        System.out.println("PASS: native dirty rectangles, stride/readback, snapshots, resize and unchanged frames");
    }

    private static void filesystemChecks() throws Exception {
        Path scratch = Files.createTempDirectory("webosr-files-check-");
        Path ui = Files.createDirectory(scratch.resolve("ui"));
        Path resources = Files.createDirectory(scratch.resolve("resources"));
        Path fonts = Files.createDirectory(ui.resolve("fonts"));
        Path index = Files.writeString(ui.resolve("index.html"), "<!doctype html>");
        Path font = Files.write(fonts.resolve("Original Font.ttf"), new byte[]{1, 2, 3, 4});
        Path icu = Files.write(resources.resolve("icudt67l.dat"), new byte[]{5, 6, 7});
        try {
            LocalUiFileSystem fs = new LocalUiFileSystem(ui, resources, Payload.class,
                    message -> { throw new AssertionError(message); });
            check(index.toRealPath().equals(fs.resolve("file:///index.html?cache=1#root")),
                    "Local document query/fragment do not become part of the filesystem path");
            check(font.toRealPath().equals(fs.resolve("file:///fonts/Original%20Font.ttf?v=2")),
                    "Original font paths decode URL escapes");
            check(icu.toRealPath().equals(fs.resolve("file:///__webosr_resources/icudt67l.dat")),
                    "Native resources resolve independently of the UI root");
            check("font/ttf".equals(LocalUiFileSystem.mime(font))
                            && "font/woff2".equals(LocalUiFileSystem.mime(Path.of("Original.WOFF2"))),
                    "Font MIME types");
            check(fs.resolve("file:///../resources/icudt67l.dat") == null
                            && fs.resolve("file:///%2e%2e/resources/icudt67l.dat") == null
                            && fs.resolve("file:///fonts%5cOriginal%20Font.ttf") == null
                            && fs.resolve("file:///missing.ttf") == null,
                    "Existing virtual-root and missing-resource behavior is preserved");
            List<CompletableFuture<ByteBuffer>> reads = new ArrayList<>();
            try (var workers = Executors.newFixedThreadPool(8)) {
                for (int i = 0; i < 32; i++) reads.add(CompletableFuture.supplyAsync(() -> {
                    try { return fs.read(font); }
                    catch (Exception failure) { throw new RuntimeException(failure); }
                }, workers));
                for (var read : reads) {
                    ByteBuffer bytes = read.join();
                    check(bytes.isDirect() && bytes.isReadOnly() && bytes.get(3) == 4,
                            "Concurrent requests return retained immutable direct bytes");
                    bytes.position(bytes.limit());
                }
            }
            Files.write(font, new byte[]{9, 9, 9, 9});
            check(fs.read(font).position() == 0 && fs.read(font).get(0) == 1,
                    "Resource bytes and buffer cursors remain stable for the browser lifetime");
            System.out.println("PASS: local documents, URL-escaped fonts, native resources and retained direct buffers");
        } finally {
            Files.deleteIfExists(font);
            Files.deleteIfExists(index);
            Files.deleteIfExists(icu);
            Files.deleteIfExists(fonts);
            Files.deleteIfExists(ui);
            Files.deleteIfExists(resources);
            Files.deleteIfExists(scratch);
        }
    }

    private static void inputChecks() {
        check("HAND".equals(WebOsrInput.cursorName(2, Cursor.values()))
                        && "I_BEAM".equals(WebOsrInput.cursorName(Cursor.I_BEAM, Cursor.values()))
                        && "POINTER".equals(WebOsrInput.cursorName(-1, Cursor.values())),
                "Both original cursor overloads deliver cursor names");
        check(WebOsrInput.keyModifiers(345, 2, 2) == (2048 | 4096 | 4),
                "Right control and repeat masks use the original API bits");
        check(WebOsrInput.keyModifiers(335, 1, 1) == (512 | 2), "Keypad enter location and shift");
        check(WebOsrInput.virtualKey(336) == 0xBB && WebOsrInput.virtualKey(161) == 0xE2
                        && WebOsrInput.virtualKey(348) == 0x5D,
                "Keypad equals, world key and menu key retain Windows VK mapping");
        System.out.println("PASS: original numeric/enum cursor callback and key location/repeat mapping");
    }

    private static void canonicalAssetChecks(Path ui) throws Exception {
        ui = ui.toRealPath();
        LocalUiFileSystem fs = new LocalUiFileSystem(ui, ui, Payload.class,
                message -> { throw new AssertionError(message); });
        Path curtain = fs.resolve("file:///assets/curtains.png");
        check(curtain != null && curtain.equals(ui.resolve("assets/curtains.png").toRealPath()),
                "The original curtain URL resolves to its exact requested asset, not another same-named image");
        check(Files.size(curtain) == fs.read(curtain).remaining(), "Original curtain bytes remain intact");
        var fontPaths = Pattern.compile("url\\((/assets/[^)]+\\.ttf)\\)")
                .matcher(Files.readString(ui.resolve("assets/index.css")));
        int fonts = 0;
        while (fontPaths.find()) {
            String path = fontPaths.group(1);
            Path font = fs.resolve("file://" + path);
            check(font != null && "font/ttf".equals(LocalUiFileSystem.mime(font)) && fs.read(font).remaining() > 0,
                    "Original CSS font exists at " + path);
            fonts++;
        }
        check(fonts > 0, "Original CSS font URL evidence was found");
        int roboto = 0;
        try (var files = Files.list(ui.resolve("fonts"))) {
            for (Path font : files.filter(file -> file.getFileName().toString().startsWith("roboto")).toList()) {
                check(font.toRealPath().equals(fs.resolve("file:///fonts/" + font.getFileName())),
                        "Local Roboto font URL maps to recovered bytes");
                roboto++;
            }
        }
        check(roboto == 12, "All recovered Roboto weight/style files resolve locally");
        int faces = 0;
        for (String theme : List.of("", "classic/", "bedrock/", "spring/", "japan/", "lunarlion/",
                "new_year/", "christmas/")) {
            for (int face = 0; face < 6; face++) {
                String path = "/backgrounds/" + theme + "panorama_" + face + ".png";
                Path image = fs.resolve("file://" + path);
                check(image != null && "image/png".equals(LocalUiFileSystem.mime(image)),
                        "Original theme preview / panorama URL resolves: " + path);
                faces++;
            }
        }
        System.out.println("PASS: exact original curtain, " + fonts + " CSS fonts, " + roboto
                + " Roboto fonts and " + faces + " theme panorama/preview URLs");
    }

    private static void nativeChecks(Path runtime) throws Exception {
        Path ui = Files.createTempDirectory("webosr-native-regression-");
        Path index = Files.writeString(ui.resolve("index.html"), """
                <!doctype html><meta charset="utf-8"><style>
                html,body{margin:0;overflow:hidden}button{width:80px;height:30px;cursor:pointer}
                </style><button id="button" onclick="clicked++">Button</button><input id="field">
                <script>window.clicked=0;window.events=[];
                document.addEventListener('keyup',e=>events.push('up:'+e.keyCode));
                document.addEventListener('mousemove',e=>{window.buttons=e.buttons;window.mouse=[e.clientX,e.clientY]});
                document.addEventListener('wheel',e=>window.wheel=[e.deltaX,e.deltaY,e.clientX,e.clientY]);
                </script>
                """);
        List<String> cursors = new ArrayList<>();
        List<String> invocations = new ArrayList<>();
        String[] clipboard = {"clipboard-from-host"};
        String bridge = Files.readString(Path.of(System.getProperty("webosr.bridgeJs")));
        try (WebOsrBackend backend = WebOsrBackend.initialize(runtime, ui, bridge, 200, 150,
                new WebOsrBackend.MessageListener() {
                    @Override public String onMessage(String name, List<String> values) {
                        invocations.add(name);
                        return name;
                    }
                    @Override public void onCursor(String cursor) { cursors.add(cursor); }
                    @Override public String readClipboard() { return clipboard[0]; }
                    @Override public void writeClipboard(String text) { clipboard[0] = text; }
                })) {
            awaitReady(backend);
            System.out.println("JNI HOST BRIDGE transport=" + eval(backend, "renderhudBridge.transport"));
            check("binding-routed".equals(eval(backend, """
                    renderhudBridge.installAdapter({invoke(method,args){
                      return method==='binding-regression'?{result:'binding-routed'}:null;
                    }});
                    lunarInternalInvoke('binding-regression')
                    """)), "Original provider global retains the adapter after native document-ready rebinding");
            check(invocations.isEmpty(), "The original provider global cannot bypass the host adapter into JNI");
            backend.mouseMove(20, 15, 0);
            eval(backend, "'tick'");
            check(cursors.contains("HAND"), "JNI numeric cursor adapter restores HAND");
            eval(backend, "field.focus();'focused'");
            backend.key(86, 47, 1, 2);
            backend.key(86, 47, 0, 2);
            String pasted = eval(backend, "field.value");
            check("clipboard-from-host".equals(pasted), "Native paste reads host clipboard: " + pasted);
            eval(backend, "field.value='clipboard-to-host';field.select();'selected'");
            backend.key(67, 46, 1, 2);
            backend.key(67, 46, 0, 2);
            eval(backend, "'copied'");
            check("clipboard-to-host".equals(clipboard[0]), "Native copy writes host clipboard");
            backend.key(65, 30, 1, 0);
            backend.mouseButton(WebOsrBackend.MouseButton.LEFT, true, 20, 15, 0);
            backend.setFocus(false);
            backend.setFocus(true);
            backend.mouseMove(20, 15, 0);
            check("0".equals(eval(backend, "String(clicked)")), "Blur cancels drag without clicking a button");
            check("0".equals(eval(backend, "String(buttons)")), "Mouse buttons released on blur");
            check("true".equals(eval(backend, "String(events.includes('up:65'))")), "Keys released on blur");
            backend.mouseWheel(7, -11, 20, 15, 0);
            check("[-7,11,20,15]".equals(eval(backend, "JSON.stringify(wheel)")),
                    "Original wheel mapping converts GLFW direction to DOM deltas and preserves CSS coordinates");
            backend.setDeviceScaleFactor(2);
            var frame = awaitFrame(backend);
            System.out.println("NATIVE SCALE 2: surface=" + frame.width() + "x" + frame.height()
                    + " viewport=" + eval(backend, "innerWidth+'x'+innerHeight+' dpr='+devicePixelRatio"));
            check(frame.width() == 200 && frame.height() == 150, "Device scale preserves physical surface dimensions");
            check("100x75 dpr=2".equals(eval(backend, "innerWidth+'x'+innerHeight+' dpr='+devicePixelRatio")),
                    "Device scale changes the CSS viewport and DPR");
            backend.mouseMove(60, 20, 0);
            backend.mouseWheel(7, -11, 60, 20, 0);
            check("[60,20]".equals(eval(backend, "JSON.stringify(mouse)")),
                    "Native pointer coordinates remain CSS pixels at scale 2");
            check("[-7,11,60,20]".equals(eval(backend, "JSON.stringify(wheel)")),
                    "Wheel coordinates and deltas remain CSS pixels at scale 2");
            backend.resize(240, 180);
            frame = awaitFrame(backend);
            System.out.println("NATIVE SCALE 2 RESIZE: surface=" + frame.width() + "x" + frame.height()
                    + " viewport=" + eval(backend, "innerWidth+'x'+innerHeight+' dpr='+devicePixelRatio"));
            check(frame.width() == 240 && frame.height() == 180, "Resize uses physical surface dimensions at scale 2");
            check("120x90 dpr=2".equals(eval(backend, "innerWidth+'x'+innerHeight+' dpr='+devicePixelRatio")),
                    "Physical resize preserves the chosen device scale");
            backend.setDeviceScaleFactor(1);
            CompletableFuture<String> abandoned = backend.evaluate("new Promise(()=>{})");
            backend.evaluateNoResult("location.reload()");
            long deadline = System.nanoTime() + 5_000_000_000L;
            while (!abandoned.isDone() && System.nanoTime() < deadline) { backend.update(); Thread.sleep(5); }
            check(abandoned.isCompletedExceptionally(), "Navigation completes abandoned evaluation futures");
            awaitReady(backend);
            check("true".equals(eval(backend,
                    "String(!lunarInternalInvoke.toString().includes('[native code]'))")),
                    "Reload restores the adapter global over the newly rebound native function");
            System.out.println("PASS: JNI bridge rebind/restore/reload, cursor, clipboard, held-input cleanup, scale observations and navigation");
        } finally {
            Files.deleteIfExists(index);
            Files.deleteIfExists(ui);
        }
    }

    private static String eval(WebOsrBackend backend, String script) throws Exception {
        var future = backend.evaluate(script);
        long deadline = System.nanoTime() + 5_000_000_000L;
        while (!future.isDone() && System.nanoTime() < deadline) { backend.update(); Thread.sleep(5); }
        check(future.isDone(), "Native evaluation timeout");
        return future.join();
    }

    private static void awaitReady(WebOsrBackend backend) throws Exception {
        long deadline = System.nanoTime() + 10_000_000_000L;
        while (!backend.isReady() && System.nanoTime() < deadline) { backend.update(); Thread.sleep(5); }
        check(backend.isReady(), "Native document readiness timeout: " + backend.loadError());
    }

    private static WebOsrBackend.PixelFrame awaitFrame(WebOsrBackend backend) throws Exception {
        long deadline = System.nanoTime() + 5_000_000_000L;
        long sequence = backend.copyFrame().map(WebOsrBackend.PixelFrame::sequence).orElse(-1L);
        while (System.nanoTime() < deadline) {
            backend.update();
            var frame = backend.copyFrame(sequence);
            if (frame.isPresent()) return frame.get();
            Thread.sleep(5);
        }
        throw new AssertionError("Native frame timeout");
    }

    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    private static void expectFailure(Runnable action) {
        try { action.run(); }
        catch (IllegalArgumentException expected) { return; }
        throw new AssertionError("Invalid texture operation was accepted");
    }
}
