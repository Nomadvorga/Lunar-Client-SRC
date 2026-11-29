package dev.renderhud.client.web;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentLinkedQueue;

import static dev.renderhud.client.web.WebOsrRuntime.call;
import static dev.renderhud.client.web.WebOsrRuntime.field;

/**
 * Embedded original WebOSR/Ultralight software renderer, with no compile-time Lunar dependency.
 * Initialize, update, input, evaluate, frame access and close all belong to the creating thread.
 * No Minecraft classes, GL state, or game actions are owned by this backend.
 */
public final class WebOsrBackend implements AutoCloseable {
    @FunctionalInterface
    public interface MessageListener {
        /** Native JS arguments are strings. Return a string (including JSON) or null for undefined. */
        String onMessage(String name, List<String> arguments) throws Exception;

        default void onLog(String level, String message) { }
        default void onLoad(boolean ready, String url, String error) { }
        default void onCursor(String cursor) { }
    }

    /** Immutable snapshot: top-down, tightly packed, premultiplied BGRA8 bytes; not a GL texture. */
    public record PixelFrame(int width, int height, int rowBytes, long sequence, ByteBuffer bgra) {
        public PixelFrame { bgra = bgra.asReadOnlyBuffer(); }
        @Override public ByteBuffer bgra() { return bgra.asReadOnlyBuffer(); }

        /** Packed premultiplied ARGB, suitable for converting to the host's texture format. */
        public int argb(int x, int y) {
            if (x < 0 || y < 0 || x >= width || y >= height) throw new IndexOutOfBoundsException();
            int offset = y * rowBytes + x * 4;
            return (bgra.get(offset + 3) & 255) << 24 | (bgra.get(offset + 2) & 255) << 16
                    | (bgra.get(offset + 1) & 255) << 8 | (bgra.get(offset) & 255);
        }
    }

    public enum MouseButton { LEFT, RIGHT, MIDDLE, NONE }
    public enum MouseAction { DOWN, UP, MOVED }
    public enum KeyAction { DOWN, UP, CHAR, RAW_DOWN }

    private static final String BOOTSTRAP = """
            (function() {
                if (window.__renderHudWebOsrBridge) return;
                window.__renderHudWebOsrBridge = true;
                let eventBus = document.createElement('b');
                window.lunarInternalAccept = function(name, data) {
                    eventBus.dispatchEvent(new CustomEvent(name, {detail: data}));
                };
                window.lunarReady = true;
                window.lunar = new Proxy({
                    subscribe(name, cb) { eventBus.addEventListener(name, cb); },
                    unsubscribe(name, cb) { eventBus.removeEventListener(name, cb); }
                }, {
                    get(obj, prop) {
                        if (Object.prototype.hasOwnProperty.call(obj, prop)) return obj[prop];
                        return async (...args) => {
                            let val = window.lunarInternalInvoke(prop, ...args);
                            if (typeof val === 'symbol') return '';
                            return val;
                        };
                    }
                });
            })();
            """;

    private final Thread owner = Thread.currentThread();
    private final WebOsrRuntime runtime;
    private final MessageListener listener;
    private final String bridgeJs;
    private final SoftwareTextures textures = new SoftwareTextures();
    private final ConcurrentLinkedQueue<Runnable> callbacks = new ConcurrentLinkedQueue<>();
    private final Map<String, CompletableFuture<String>> evaluations = new LinkedHashMap<>();
    private long nextEvaluation;
    private final List<Object> nativeCallbacks = new ArrayList<>();
    private Object engine;
    private Object browser;
    private boolean closed;
    private volatile boolean ready;
    private volatile String loadError;
    private int mouseButtons;

    private WebOsrBackend(WebOsrRuntime runtime, String bridgeJs, MessageListener listener) {
        this.runtime = runtime;
        this.bridgeJs = Objects.requireNonNull(bridgeJs, "bridgeJs");
        this.listener = Objects.requireNonNull(listener, "listener");
    }

    /**
     * runtimeRoot contains webosr.jar, natives/, resources/. uiRoot is the virtual file:/// root.
     * bridgeJs is host-provided JS executed after the original-compatible bridge in each document.
     * An empty bridgeJs is valid; game actions / payload data are supplied by MessageListener.
     * Keep one backend for the client lifetime: this original native engine cannot be recreated after close.
     */
    public static WebOsrBackend initialize(Path runtimeRoot, Path uiRoot, String bridgeJs,
                                           int width, int height, MessageListener listener) throws IOException {
        checkSize(width, height);
        Objects.requireNonNull(uiRoot, "uiRoot");
        Objects.requireNonNull(bridgeJs, "bridgeJs");
        Objects.requireNonNull(listener, "listener");
        WebOsrRuntime runtime = WebOsrRuntime.acquire(Objects.requireNonNull(runtimeRoot, "runtimeRoot"));
        WebOsrBackend backend = new WebOsrBackend(runtime, bridgeJs, listener);
        try {
            backend.start(uiRoot, width, height);
            return backend;
        } catch (IOException | RuntimeException | Error failure) {
            try { backend.close(); } catch (RuntimeException | Error cleanup) { failure.addSuppressed(cleanup); }
            throw failure;
        }
    }

    private void start(Path uiRoot, int width, int height) throws IOException {
        Object config = runtime.create("config.UltralightConfig");
        field(config, "resourcePath", "__webosr_resources/");
        field(config, "system", runtime.create("config.SystemConfig"));
        LocalUiFileSystem files = new LocalUiFileSystem(runtime, uiRoot,
                message -> callbacks.add(() -> listener.onLog("ERROR", message)));
        Object filesystem = files.proxy(runtime);
        Object textureHandler = textures.proxy(runtime);
        Object clipboard = runtime.proxy("handler.Clipboard", new java.lang.reflect.InvocationHandler() {
            private String value = "";
            @Override public Object invoke(Object proxy, java.lang.reflect.Method method, Object[] args) {
                return switch (method.getName()) {
                    case "read" -> value;
                    case "write" -> { value = (String) args[0]; yield null; }
                    case "clear" -> { value = ""; yield null; }
                    default -> throw new UnsupportedOperationException(method.toString());
                };
            }
        });
        Object logger = runtime.proxy("handler.Logger", (p, method, args) -> {
            boolean browserMessage = method.getName().equals("onBrowserMessage");
            String level = String.valueOf(args[browserMessage ? 1 : 0]);
            String message = String.valueOf(args[browserMessage ? 3 : 1]);
            callbacks.add(() -> listener.onLog(level, message));
            return null;
        });
        nativeCallbacks.addAll(List.of(filesystem, textureHandler, clipboard, logger));
        field(config, "fileSystem", filesystem);
        field(config, "textureHandler", textureHandler);
        field(config, "clipboard", clipboard);
        // Original caller passes null ThreadConfig: explicit synchronous invokeIteration on owner.
        // Null filesystem is NOT valid: it crashes native initialization while loading ICU data.
        engine = call(runtime.type("wrappers.WebOSR"), "createEngine", logger, config, null);
        if (engine == null) throw new IllegalStateException("Original WebOSR returned no engine");
        call(engine, "setFPS", 60);
        Object browserConfig = runtime.create("config.BrowserConfig");
        field(browserConfig, "width", width);
        field(browserConfig, "height", height);
        field(browserConfig, "transparent", true);
        field(browserConfig, "accelerated", false);
        field(browserConfig, "initialScale", 1.0);
        Object events = runtime.proxy("wrappers.Browser$Listener", (p, method, args) -> browserEvent(method.getName(), args));
        field(browserConfig, "eventHandler", events);
        nativeCallbacks.add(events);
        browser = call(engine, "createBrowser", browserConfig);
        if (browser == null) throw new IllegalStateException("Original WebOSR returned no browser");
        bindBridge(browser);
        call(browser, "loadURL", "file:///index.html");
    }

    private Object browserEvent(String name, Object[] args) {
        switch (name) {
            case "onBeginLoad" -> {
                if ((boolean) args[2]) { ready = false; loadError = null; }
            }
            case "onWindowObjectReady" -> {
                if ((boolean) args[2] && isLocalDocument((String) args[3])) {
                    installBridge(args[0]);
                }
            }
            case "onDocumentReady" -> {
                if ((boolean) args[2] && isLocalDocument((String) args[3])) {
                    installBridge(args[0]);
                    ready = true;
                    String url = (String) args[3];
                    callbacks.add(() -> listener.onLoad(true, url, null));
                }
            }
            case "onFailLoading" -> {
                if ((boolean) args[2]) {
                    ready = false;
                    loadError = args[4] + " [" + args[5] + ":" + args[6] + "]";
                    String error = loadError;
                    String url = (String) args[3];
                    callbacks.add(() -> listener.onLoad(false, url, error));
                }
            }
            case "onNetworkRequest" -> { return isLocalDocument((String) args[1]); }
            case "onCursorChange" -> {
                String cursor = String.valueOf(args[1]);
                callbacks.add(() -> listener.onCursor(cursor));
            }
            case "onCreateChild", "onEnforcePublicKey" -> { return null; }
            default -> { }
        }
        return null;
    }

    private static boolean isLocalDocument(String url) { return url != null && url.startsWith("file:///"); }

    private void installBridge(Object target) {
        call(target, "evalNoResult", BOOTSTRAP + "\nif (!window.__renderHudHostBridge) {"
                + "window.__renderHudHostBridge=true;\n" + bridgeJs + "\n}");
    }

    private void bindBridge(Object target) {
        Object resultFunction = runtime.proxy("handler.FunctionJS", (p, method, args) -> {
            Object promise = args[0];
            String[] values = ((String[]) args[3]).clone();
            callbacks.add(() -> {
                call(promise, "resolve");
                if (values.length < 3) return;
                CompletableFuture<String> result = evaluations.remove(values[0]);
                if (result == null) return;
                switch (values[1]) {
                    case "ok" -> result.complete(values[2]);
                    case "undefined" -> result.complete(null);
                    default -> result.completeExceptionally(new IllegalStateException("JavaScript: " + values[2]));
                }
            });
            return null;
        });
        nativeCallbacks.add(resultFunction);
        call(target, "bindFunction", "__renderHudEval", resultFunction);
        Object function = runtime.proxy("handler.FunctionJS", (p, method, args) -> {
            Object promise = args[0];
            String[] values = ((String[]) args[3]).clone();
            // FunctionJS receives the bound function name separately; the first JS argument is the action.
            String action = values.length == 0 ? "" : values[0];
            List<String> parameters = java.util.Collections.unmodifiableList(new ArrayList<>(
                    Arrays.asList(values).subList(Math.min(1, values.length), values.length)));
            callbacks.add(() -> {
                try {
                    String result = listener.onMessage(action, parameters);
                    if (closed) return;
                    if (result == null) call(promise, "resolve");
                    else call(promise, "_resolve", result);
                } catch (Exception failure) {
                    if (!closed) call(promise, "reject", String.valueOf(failure.getMessage()));
                }
            });
            return null;
        });
        nativeCallbacks.add(function);
        call(target, "bindFunction", "lunarInternalInvoke", function);
    }

    /** Advances native Update + Render and delivers callbacks. Call once per rendered game frame. */
    public void update() {
        checkOpen();
        call(engine, "invokeIteration");
        int remaining = 4096;
        for (Runnable callback; !closed && remaining-- > 0 && (callback = callbacks.poll()) != null;) callback.run();
    }

    /** Copies the current browser surface; empty until the first native texture upload. */
    public Optional<PixelFrame> copyFrame() {
        checkOpen();
        return textures.copy((int) call(browser, "getTexture"));
    }

    public boolean isReady() { return ready && !closed; }
    public Optional<String> loadError() { return Optional.ofNullable(loadError); }

    public void resize(int width, int height) {
        checkOpen();
        checkSize(width, height);
        call(browser, "triggerResize", width, height);
    }

    public void setDeviceScaleFactor(double scale) {
        checkOpen();
        if (!Double.isFinite(scale) || scale <= 0) throw new IllegalArgumentException("Invalid scale");
        call(browser, "setDeviceScaleFactor", scale);
    }

    public void setFocus(boolean focused) { checkOpen(); call(browser, "setFocus", focused); }

    /** Coordinates are browser-local CSS pixels at scale 1; GLFW modifier bits are translated. */
    public void mouseMove(int x, int y, int glfwModifiers) {
        mouseEvent(MouseButton.NONE, MouseAction.MOVED, x, y, WebOsrInput.modifiers(glfwModifiers) | mouseButtons);
    }

    public void mouseButton(MouseButton button, boolean pressed, int x, int y, int glfwModifiers) {
        checkOpen();
        int bit = switch (Objects.requireNonNull(button)) {
            case LEFT -> 32;
            case RIGHT -> 64;
            case MIDDLE -> 128;
            case NONE -> throw new IllegalArgumentException("A mouse button is required");
        };
        mouseButtons = pressed ? mouseButtons | bit : mouseButtons & ~bit;
        mouseEvent(button, pressed ? MouseAction.DOWN : MouseAction.UP, x, y,
                WebOsrInput.modifiers(glfwModifiers) | mouseButtons);
    }

    /** Wheel deltas are pixel deltas, not GLFW wheel notches; host applies its desired scroll speed. */
    public void mouseWheel(int deltaX, int deltaY, int x, int y, int glfwModifiers) {
        checkOpen();
        call(browser, "triggerScrollEvent", deltaX, deltaY, x, y, WebOsrInput.modifiers(glfwModifiers) | mouseButtons);
    }

    /** Low-level original API; modifiers use WebOSR masks, not GLFW masks. */
    public void mouseEvent(MouseButton button, MouseAction action, int x, int y, int webOsrModifiers) {
        checkOpen();
        call(browser, "triggerMouseEvent", runtime.enumValue("input.Mouse$Button", Objects.requireNonNull(button).name()),
                runtime.enumValue("input.Mouse$Action", Objects.requireNonNull(action).name()), x, y, webOsrModifiers);
    }

    /** GLFW key/action/modifier values; key presses use Windows VK codes, NOT raw GLFW key numbers. */
    public void key(int glfwKey, int scanCode, int glfwAction, int glfwModifiers) {
        checkOpen();
        if (glfwAction < 0 || glfwAction > 2) throw new IllegalArgumentException("Invalid GLFW key action");
        int vk = WebOsrInput.virtualKey(glfwKey);
        if (vk == 0) return;
        int modifiers = WebOsrInput.modifiers(glfwModifiers);
        if (glfwAction == 2) modifiers |= 4096;
        if (glfwKey >= 320 && glfwKey <= 336) modifiers |= 512;
        if (glfwKey >= 340 && glfwKey <= 343) modifiers |= 1024;
        if (glfwKey >= 344 && glfwKey <= 347) modifiers |= 2048;
        keyEvent(null, scanCode, null, vk, glfwAction == 0 ? KeyAction.UP : KeyAction.RAW_DOWN, modifiers);
        if (glfwAction != 0 && (glfwKey == 257 || glfwKey == 335 || glfwKey == 258)) {
            character(glfwKey == 258 ? '\t' : '\r', glfwModifiers);
        }
    }

    /** Original JNI character input supports BMP scalars; supplementary input is explicitly rejected. */
    public void character(int codePoint, int glfwModifiers) {
        checkOpen();
        if (!Character.isValidCodePoint(codePoint) || codePoint >= 0xD800 && codePoint <= 0xDFFF) {
            throw new IllegalArgumentException("Invalid Unicode code point");
        }
        if (codePoint > 0xFFFF) throw new UnsupportedOperationException(
                "The original WebOSR JNI character event drops supplementary Unicode characters");
        String text = new String(Character.toChars(codePoint));
        keyEvent(text, 0, text, 0, KeyAction.CHAR, WebOsrInput.modifiers(glfwModifiers));
    }

    /** Original triggerKeyEvent(text, nativeKeyCode, unmodifiedText, Windows VK, action, mask). */
    public void keyEvent(String text, int nativeKeyCode, String unmodifiedText,
                         int virtualKeyCode, KeyAction action, int webOsrModifiers) {
        checkOpen();
        call(browser, "triggerKeyEvent", text, nativeKeyCode, unmodifiedText, virtualKeyCode,
                runtime.enumValue("input.Keyboard$Action", Objects.requireNonNull(action).name()), webOsrModifiers);
    }

    /**
     * Nonblocking global JS evaluation. Results use String(value), undefined becomes null;
     * returned promises are awaited. update() must keep running; never join on the owner thread.
     * Uses a real native FunctionJS result channel because this runtime's NativeFuture.get is broken.
     */
    public CompletableFuture<String> evaluate(String javascript) {
        checkOpen();
        Objects.requireNonNull(javascript, "javascript");
        String id = Long.toString(++nextEvaluation);
        CompletableFuture<String> future = new CompletableFuture<>();
        evaluations.put(id, future);
        try {
            evaluateNoResult("(function(){let id=" + quote(id) + ";"
                    + "try { Promise.resolve((0,eval)(" + quote(javascript) + ")).then("
                    + "v=>window.__renderHudEval(id,typeof v==='undefined'?'undefined':'ok',String(v)),"
                    + "e=>window.__renderHudEval(id,'error',String(e))); }"
                    + "catch(e){window.__renderHudEval(id,'error',String(e));}})();");
        } catch (RuntimeException | Error failure) {
            evaluations.remove(id);
            future.completeExceptionally(failure);
        }
        return future;
    }

    public void evaluateNoResult(String javascript) {
        checkOpen();
        call(browser, "evalNoResult", Objects.requireNonNull(javascript, "javascript"));
    }

    /** Delivers an original lunarInternalAccept event. json must be a valid JSON value. */
    public void dispatchEvent(String name, String json) {
        evaluateNoResult("window.lunarInternalAccept(" + quote(Objects.requireNonNull(name))
                + ",JSON.parse(" + quote(Objects.requireNonNull(json)) + ")); ");
    }

    static void checkSize(int width, int height) {
        if (width < 1 || height < 1 || (long) width * height > 16_777_216L) {
            throw new IllegalArgumentException("WebOSR size must be positive and at most 16777216 pixels");
        }
    }

    private void checkOpen() {
        if (Thread.currentThread() != owner) throw new IllegalStateException("WebOSR must be used on its owner thread");
        if (closed) throw new IllegalStateException("WebOSR backend is closed");
    }

    private static String quote(String text) {
        StringBuilder out = new StringBuilder("\"");
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '"' || c == '\\') out.append('\\').append(c);
            else if (c < 32 || c == '\u2028' || c == '\u2029' || Character.isSurrogate(c))
                out.append(String.format("\\u%04x", (int) c));
            else out.append(c);
        }
        return out.append('"').toString();
    }

    @Override public void close() {
        if (Thread.currentThread() != owner) throw new IllegalStateException("Close WebOSR on its owner thread");
        if (closed) return;
        closed = true;
        ready = false;
        RuntimeException failure = null;
        try {
            for (CompletableFuture<String> evaluation : List.copyOf(evaluations.values()))
                evaluation.completeExceptionally(new IllegalStateException("WebOSR closed"));
            evaluations.clear();
            if (browser != null) {
                try { call(browser, "close"); } catch (RuntimeException e) { failure = e; }
            }
            if (engine != null) {
                try { call(engine, "close"); } catch (RuntimeException e) { failure = e; }
            }
        } finally {
            callbacks.clear();
            textures.clear();
            nativeCallbacks.clear();
            runtime.release(engine != null);
        }
        if (failure != null) throw failure;
    }
}
