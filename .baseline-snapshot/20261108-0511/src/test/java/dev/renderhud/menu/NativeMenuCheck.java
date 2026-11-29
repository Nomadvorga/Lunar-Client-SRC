package dev.renderhud.menu;

import dev.renderhud.client.web.WebOsrBackend;
import com.google.gson.JsonArray;
import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;

/** Real engine + real dispatcher, no Minecraft or GL: isolates native home/GUI execution. */
public final class NativeMenuCheck {
    public static void main(String[] args) throws Exception {
        Path runtime = Path.of("tools/web-runtime/runtime").toRealPath();
        MenuBridge bridge = new MenuBridge(new TestHost());
        String adapter = Files.readString(Path.of("src/main/resources/assets/renderhud/web/bridge.js"));
        String bootstrap = "window.renderhudBridgeBootstrap=" + bridge.bootstrap() + ";" + adapter;
        try (var web = WebOsrBackend.initialize(runtime, runtime.resolve("ui"), bootstrap, 1440, 900,
                new WebOsrBackend.MessageListener() {
                    public String onMessage(String name, java.util.List<String> args) { System.out.println("native " + name); return null; }
                    public void onLog(String level, String message) { System.out.println("web " + level + " " + message); }
                })) {
            java.util.concurrent.CompletableFuture<String> queue = null, text = null;
            long start = System.nanoTime();
            boolean settings = false;
            int frames = 0;
            while (System.nanoTime() - start < 20_000_000_000L) {
                web.update();
                if (web.isReady()) {
                    if (queue != null && queue.isDone()) {
                        String result = queue.join(); queue = null;
                        if (result != null) for (var cmd : JsonParser.parseString(result).getAsJsonArray())
                            web.evaluateNoResult("renderhudBridge.respond(" + bridge.dispatchCommand(cmd.getAsJsonObject()) + ");");
                    }
                    if (queue == null) queue = web.evaluate("renderhudBridge.drain()");
                    bridge.refresh(); JsonArray events = bridge.drainEvents();
                    if (!events.isEmpty()) web.evaluateNoResult("renderhudBridge.acceptEvents(" + events + ");");
                    if (text == null) text = web.evaluate("document.body.innerText");
                    if (text.isDone()) {
                        String body = text.join();
                        if (!settings && body.contains("Singleplayer")) {
                            System.out.println("PASS ORIGINAL HOME, frames=" + frames);
                            bridge.showHudSettings(); settings = true; text = null;
                        } else if (settings && body.contains("FPS HUD") && System.nanoTime() - start > 12_000_000_000L) {
                            System.out.println("PASS ORIGINAL SETTINGS, frames=" + frames); return;
                        } else text = null;
                    }
                }
                web.copyFrame(); frames++; Thread.sleep(16);
            }
            throw new IllegalStateException("Native populated UI timeout");
        }
    }
}
