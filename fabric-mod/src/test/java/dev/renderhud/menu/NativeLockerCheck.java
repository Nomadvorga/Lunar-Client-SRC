package dev.renderhud.menu;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.renderhud.client.web.WebOsrBackend;
import dev.renderhud.cosmetics.wardrobe.LocalCosmeticCatalog;
import dev.renderhud.cosmetics.wardrobe.LocalWardrobe;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.BooleanSupplier;

/** Frozen Locker, real WebOSR input and actual local catalog; no Minecraft/GL renderer. */
public final class NativeLockerCheck {
    private final TestHost host = new TestHost();
    private final JsonArray assertions = new JsonArray(), commands = new JsonArray(), screenshots = new JsonArray();
    private final MenuBridge bridge = new MenuBridge(host);
    private WebOsrBackend web;
    private CompletableFuture<String> polling;
    private Path output;
    private long lastRefresh;

    public static void main(String[] args) throws Exception { new NativeLockerCheck().run(Path.of(args[0])); }

    private void run(Path result) throws Exception {
        output = result.toAbsolutePath().getParent(); Files.createDirectories(output);
        Path config = output.resolve("fixture-wardrobe.json");
        require(!Files.exists(config), "Fresh fixture directory required");
        LocalWardrobe wardrobe = new LocalWardrobe(config, LocalCosmeticCatalog::bundled);
        WebCosmetics cosmetics = new WebCosmetics(wardrobe, bridge::showLocker);
        host.localLocker = true;
        host.payloads = cosmetics::payload;
        host.webResult = cosmetics::action;
        // The player renderer belongs to the Minecraft suite. Record its void callbacks here
        // without emitting readiness or a synthetic model image into the original UI.
        host.webCommand = (method, arguments) -> java.util.Set.of("addModel", "updateModel", "removeModel", "setHoveredModel",
                "setHighlightingEnabled", "setToggleButtonHoveredState", "forceHighlightCosmetic", "selectCosmetic").contains(method)
                ? com.google.gson.JsonNull.INSTANCE : null;
        StringBuilder scripts = new StringBuilder();
        for (String name : List.of("bridge.js", "settings-compat.js", "waypoints-compat.js", "cosmetics-compat.js", "presentation.js")) {
            Path source = Path.of("src/main/resources/assets/renderhud/web", name);
            if (Files.exists(source)) scripts.append(Files.readString(source)).append("\n;\n");
        }
        String bootstrap = "window.renderhudBridgeBootstrap=" + bridge.bootstrap() + ";" + scripts;
        JsonObject receipt = new JsonObject();
        receipt.addProperty("scope", "Original WebOSR/React DOM and native pointer input over actual offline catalog; no Minecraft/GL or player-render fidelity claim");
        receipt.addProperty("modelCallbacks", "Recorded void transport only; no readiness event or synthetic model image");
        receipt.addProperty("finished", false); receipt.addProperty("passed", false);
        try {
            Path runtime = Path.of("tools/web-runtime/runtime").toRealPath();
            web = WebOsrBackend.initialize(runtime, runtime.resolve("ui"), bootstrap, 1440, 900,
                    new WebOsrBackend.MessageListener() {
                        public String onMessage(String name, List<String> args) { return bridge.dispatchNative(name, args); }
                        public void onLog(String level, String message) {
                            if (level.equalsIgnoreCase("error")) System.out.println("LOCKER_WEB_ERROR " + message);
                        }
                    });
                await(web::isReady, 15_000); web.setFocus(true);
                receipt.addProperty("transport", javascript("renderhudBridge.transport"));
                awaitJavascript("document.body.innerText.includes('Singleplayer')&&document.querySelector('[data-nav-button-id=\"gui.components.btnLocker\"]')!==null");
                check("original-home-locker-button", true);
                clickSelector("[data-nav-button-id=\"gui.components.btnLocker\"]");
                awaitJavascript("document.body.innerText.includes('Cosmetics')&&document.querySelectorAll('input').length>0");
                check("original-locker-route", bridge.route().equals("/locker"));
                capture("001-locker");
                // Verify the five requested real payloads through the same result-bearing bridge.
                for (int id : List.of(9433, 7249, 5650, 5596, 5594)) {
                    JsonArray arguments = new JsonArray(); arguments.add("requestData"); arguments.add(id);
                    JsonObject data = bridge.dispatch("cosmetics", arguments).getAsJsonObject();
                    check("real-cosmetic-" + id, data.has("cosmetic") && data.getAsJsonObject("cosmetic").get("id").getAsInt() == id);
                }
                for (var example : java.util.Map.of(9433, "Lunar Purple", 7249, "Purple Shoes", 5650, "Earmuffs (Purple)",
                        5596, "Small Particles (Purple)", 5594, "Flame Hands (Purple)").entrySet().stream().sorted(java.util.Map.Entry.comparingByKey()).toList()) {
                    int id = example.getKey(); String name = example.getValue();
                    search(name);
                    awaitJavascript("document.body.innerText.includes(" + new com.google.gson.JsonPrimitive(name) + ")");
                    capture(id + "-search");
                    clickCosmeticCard(name);
                    awaitJavascript("Array.from(document.querySelectorAll('body *')).some(e=>e.innerText==='Equip')");
                    clickText("Equip");
                    await(() -> contains(wardrobe.equipped(), id), 10_000);
                    check("native-pointer-equip-" + id, contains(wardrobe.equipped(), id));
                    LocalWardrobe reopened = new LocalWardrobe(config, LocalCosmeticCatalog::bundled);
                    check("equipped-persists-after-reopen-" + id, contains(reopened.equipped(), id));
                    capture(id + "-equipped");
                    awaitJavascript("Array.from(document.querySelectorAll('body *')).some(e=>e.innerText==='Unequip')");
                    clickText("Unequip");
                    await(() -> !contains(wardrobe.equipped(), id), 10_000);
                    check("native-pointer-unequip-" + id, !contains(wardrobe.equipped(), id));
                    check("unequip-persists-after-reopen-" + id, !contains(new LocalWardrobe(config, LocalCosmeticCatalog::bundled).equipped(), id));
                }
                bridge.showHome(); flush();
                awaitJavascript("document.body.innerText.includes('Singleplayer')");
                check("return-to-original-home", bridge.route().equals("/home"));
                receipt.addProperty("finished", true); receipt.addProperty("passed", true);
        } catch (Exception | Error failure) {
            receipt.addProperty("failure", failure.getClass().getSimpleName() + ": " + failure.getMessage());
            if (web != null && web.isReady()) try {
                Files.writeString(output.resolve("failure-dom.json"), javascript("JSON.stringify({body:document.body.innerText,html:document.body.innerHTML})"));
                capture("failure");
            } catch (Exception ignored) { }
            throw failure;
        } finally {
            receipt.add("assertions", assertions); receipt.add("commands", commands); receipt.add("screenshots", screenshots);
            receipt.addProperty("sourceBundleSha256", digest(Files.readAllBytes(Path.of("tools/web-runtime/runtime/ui/static/index.js"))));
            receipt.addProperty("catalogSha256", digest(Files.readAllBytes(Path.of("src/main/resources/assets/renderhud/cosmetics/catalog.json"))));
            Files.writeString(result, receipt + "\n");
            if (web != null) web.close();
        }
    }

    private void search(String text) throws Exception {
        JsonObject rectangle = JsonParser.parseString(javascript("JSON.stringify((()=>{const e=Array.from(document.querySelectorAll('input')).find(e=>e.offsetWidth>0&&e.type!=='checkbox');if(!e)return null;const r=e.getBoundingClientRect();return {x:r.x+r.width/2,y:r.y+r.height/2};})())")).getAsJsonObject();
        pointer(rectangle);
        web.key(65, 0, 1, 2); web.key(65, 0, 0, 2);
        for (char character : text.toCharArray()) web.character(character, 0);
        pump(500);
    }

    private void clickText(String text) throws Exception {
        String encoded = new com.google.gson.JsonPrimitive(text).toString();
        JsonElement rectangle = JsonParser.parseString(javascript("JSON.stringify((()=>{const e=Array.from(document.querySelectorAll('body *')).filter(e=>e.getBoundingClientRect().width>0&&e.innerText&&e.innerText.trim()==="
                + encoded + ").sort((a,b)=>a.querySelectorAll('*').length-b.querySelectorAll('*').length)[0];if(!e)return null;const r=e.getBoundingClientRect();return {x:r.x+r.width/2,y:r.y+r.height/2};})())"));
        require(rectangle.isJsonObject(), "Original control absent: " + text);
        pointer(rectangle.getAsJsonObject());
    }

    private void clickSelector(String selector) throws Exception {
        String encoded = new com.google.gson.JsonPrimitive(selector).toString();
        JsonElement rectangle = JsonParser.parseString(javascript("JSON.stringify((()=>{const e=document.querySelector(" + encoded
                + ");if(!e)return null;const r=e.getBoundingClientRect();return {x:r.x+r.width/2,y:r.y+r.height/2};})())"));
        require(rectangle.isJsonObject(), "Original control absent: " + selector);
        pointer(rectangle.getAsJsonObject());
    }

    private void clickCosmeticCard(String name) throws Exception {
        String encoded = new com.google.gson.JsonPrimitive(name).toString();
        JsonElement rectangle = JsonParser.parseString(javascript("JSON.stringify((()=>{let e=Array.from(document.querySelectorAll('span')).find(e=>e.innerText===" + encoded
                + ");for(;e&&e!==document.body;e=e.parentElement){const r=e.getBoundingClientRect();if(r.width>=150&&r.width<=300&&r.height>=150&&r.height<=300)return {x:r.x+r.width/2,y:r.y+r.height/2};}return null;})())"));
        require(rectangle.isJsonObject(), "Original cosmetic card absent: " + name);
        pointer(rectangle.getAsJsonObject());
    }

    private void pointer(JsonObject rectangle) throws Exception {
        int x = (int) Math.floor(rectangle.get("x").getAsDouble()), y = (int) Math.floor(rectangle.get("y").getAsDouble());
        require(x >= 0 && x < 1440 && y >= 0 && y < 900, "Control outside browser viewport");
        web.mouseMove(x, y, 0); pump(80);
        web.mouseButton(WebOsrBackend.MouseButton.LEFT, true, x, y, 0); pump(30);
        web.mouseButton(WebOsrBackend.MouseButton.LEFT, false, x, y, 0); pump(150);
    }

    private void capture(String name) throws Exception {
        pump(250);
        var frame = web.copyFrame().orElseThrow();
        BufferedImage image = new BufferedImage(frame.width(), frame.height(), BufferedImage.TYPE_INT_ARGB);
        int[] pixels = new int[frame.width() * frame.height()];
        for (int y = 0; y < frame.height(); y++) for (int x = 0; x < frame.width(); x++) pixels[y * frame.width() + x] = frame.argb(x, y);
        image.setRGB(0, 0, frame.width(), frame.height(), pixels, 0, frame.width());
        Path path = output.resolve(name + ".png"); ImageIO.write(image, "PNG", path.toFile());
        JsonObject item = new JsonObject(); item.addProperty("file", path.getFileName().toString());
        item.addProperty("width", frame.width()); item.addProperty("height", frame.height());
        item.addProperty("sha256", digest(Files.readAllBytes(path))); screenshots.add(item);
    }

    private String javascript(String expression) throws Exception {
        var value = web.evaluate(expression); await(value::isDone, 10_000); return value.join();
    }
    private void awaitJavascript(String expression) throws Exception {
        long deadline = System.nanoTime() + 15_000_000_000L;
        while (System.nanoTime() < deadline) { if ("true".equals(javascript(expression))) return; tick(); }
        throw new IllegalStateException("Locker readiness timed out: " + expression);
    }
    private void await(BooleanSupplier condition, long millis) throws Exception {
        long deadline = System.nanoTime() + millis * 1_000_000L;
        while (!condition.getAsBoolean()) { require(System.nanoTime() < deadline, "Locker operation timed out"); tick(); }
    }
    private void pump(long millis) throws Exception {
        long deadline = System.nanoTime() + millis * 1_000_000L;
        while (System.nanoTime() < deadline) tick();
    }
    private void tick() throws Exception {
        web.update();
        if (web.isReady()) {
            if (polling != null && polling.isDone()) {
                String json = polling.join(); polling = null;
                if (json != null) for (var command : JsonParser.parseString(json).getAsJsonArray()) {
                    JsonObject value = command.getAsJsonObject(), reply = bridge.dispatchCommand(value);
                    String method = value.get("method").getAsString();
                    if (!List.of("requestPayload", "unregisterPayload").contains(method)) {
                        JsonObject trace = new JsonObject(); trace.add("command", value.deepCopy()); trace.add("result", reply.get("result").deepCopy()); commands.add(trace);
                    }
                    web.evaluateNoResult("renderhudBridge.respond(" + reply + ");");
                }
            }
            if (polling == null) polling = web.evaluate("renderhudBridge.drain()");
        }
        long now = System.nanoTime();
        if (now - lastRefresh > 100_000_000L) { bridge.refreshActive(); lastRefresh = now; }
        flush(); web.copyFrame(); Thread.sleep(16);
    }
    private void flush() {
        var events = bridge.drainEvents();
        if (!events.isEmpty()) web.evaluateNoResult("renderhudBridge.acceptEvents(" + events + ");");
    }
    private void check(String id, boolean passed) {
        JsonObject value = new JsonObject(); value.addProperty("id", id); value.addProperty("passed", passed); assertions.add(value);
        require(passed, id); System.out.println("PASS LOCKER " + id);
    }
    private static boolean contains(JsonArray equipped, int id) {
        for (JsonElement value : equipped) if (value.getAsJsonObject().get("id").getAsInt() == id) return true;
        return false;
    }
    private static String digest(byte[] bytes) throws Exception { return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes)); }
    private static void require(boolean condition, String message) { if (!condition) throw new IllegalStateException(message); }
}
