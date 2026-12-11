package dev.renderhud.menu;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.lunarmodules.modules.markers.Markers;
import dev.renderhud.client.web.WebOsrBackend;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.CompletableFuture;
import java.util.function.BooleanSupplier;
import java.util.regex.Pattern;

/** Exercises frozen React cleanup and real WebOSR transport without launching Minecraft. */
public final class NativeMarkerWheelCheck {
    private final TestHost host = new TestHost();
    private final MenuBridge bridge = new MenuBridge(host);
    private final JsonArray callbacks = new JsonArray();
    private WebOsrBackend web;
    private CompletableFuture<String> polling;
    private boolean active;
    private int session;

    public static void main(String[] args) throws Exception {
        new NativeMarkerWheelCheck().run(Path.of(args[0]));
    }

    private void run(Path output) throws Exception {
        host.mainMenu = false;
        host.payloads = (name, argument) -> {
            if (!name.equals("markers") || !argument.isEmpty()) return null;
            var flags = new JsonArray();
            for (var flag : Markers.wheelFlags()) {
                var entry = new JsonObject(); flag.forEach(entry::addProperty); flags.add(entry);
            }
            var payload = new JsonObject(); payload.add("flags", flags); return payload;
        };
        host.webAction = (provider, operation, arguments) -> {
            if (!provider.equals("markers") || !operation.equals("mark")) return false;
            var row = new JsonObject(); row.addProperty("session", session);
            row.addProperty("active", active); row.add("arguments", arguments.deepCopy());
            callbacks.add(row);
            System.out.println("OFFSCREEN_WHEEL_CALLBACK " + row);
            return true;
        };
        Path runtime = Path.of("tools/web-runtime/runtime").toRealPath();
        String adapter = Files.readString(Path.of("src/main/resources/assets/renderhud/web/bridge.js"));
        String bootstrap = "window.renderhudBridgeBootstrap=" + bridge.bootstrap() + ";" + adapter;
        String drain = drainFromController();
        try (var backend = WebOsrBackend.initialize(runtime, runtime.resolve("ui"), bootstrap, 1440, 900,
                new WebOsrBackend.MessageListener() {
                    public String onMessage(String name, java.util.List<String> args) { return bridge.dispatchNative(name, args); }
                    public void onLog(String level, String message) {
                        if (level.equalsIgnoreCase("error")) System.out.println("OFFSCREEN_WEB_ERROR " + message);
                    }
                })) {
            web = backend;
            await(web::isReady);
            web.setFocus(true);
            var transport = web.evaluate("renderhudBridge.transport");
            await(transport::isDone); System.out.println("OFFSCREEN_WHEEL_TRANSPORT " + transport.join());
            for (session = 0; session < 48; session++) {
                active = true;
                bridge.showMarkerWheel(); flush();
                awaitJavascript("document.querySelectorAll('.segment-hover').length===4&&"
                        + "Array.from(document.querySelectorAll('img[src^=\"markers/\"]')).filter(e=>e.complete&&e.naturalWidth>0).length===4");
                int segment = session % 4;
                int x = 720 + (segment == 1 ? 120 : segment == 3 ? -120 : 0);
                int y = 450 + (segment == 0 ? -120 : segment == 2 ? 120 : 0);
                web.mouseMove(x, y, 0); pumpFor(150);
                var hover = web.evaluate("JSON.stringify(Array.from(document.querySelectorAll('.segment-hover')).map(e=>e.matches(':hover')))");
                await(hover::isDone);
                require(JsonParser.parseString(hover.join()).getAsJsonArray().get(segment).getAsBoolean(), "Native pointer did not hover requested segment");
                boolean cancelled = session % 2 == 0;
                if (cancelled) active = false;
                int previous = callbacks.size();
                bridge.unmountStandaloneRoute(); flush();
                CompletableFuture<String> barrier = web.evaluate(drain);
                await(barrier::isDone);
                require("true".equals(barrier.join()), "Drain did not confirm component removal");
                int beforePostBarrierPump = callbacks.size();
                pumpFor(350);
                System.out.println("OFFSCREEN_WHEEL_DRAIN before=" + previous + " atBarrier=" + beforePostBarrierPump + " after=" + callbacks.size());
                require(beforePostBarrierPump == previous + 1, "Cleanup callback did not arrive before activation: " + session);
                var callback = callbacks.get(callbacks.size() - 1).getAsJsonObject();
                require(callback.get("active").getAsBoolean() == !cancelled, "Callback ownership differs");
                String expected = new String[]{"NORMAL", "DANGER", "INFO", "INTEREST"}[segment];
                JsonArray values = callback.getAsJsonArray("arguments");
                require(values.get(0).getAsString().equals(expected) && !values.get(1).getAsBoolean(), "Cleanup selection differs: " + values);
                active = false;
                // Pump after completion to catch callbacks which escaped the drain barrier.
                pumpFor(350);
                require(callbacks.size() == previous + 1, "Late duplicate callback after barrier");
                web.mouseMove(-100000, -100000, 0);
                System.out.println("PASS OFFSCREEN WHEEL session=" + session + " cancelled=" + cancelled + " flag=" + expected);
            }
            var result = new JsonObject(); result.addProperty("passed", true);
            result.addProperty("sessions", 48); result.add("callbacks", callbacks);
            result.addProperty("transport", transport.join());
            result.addProperty("drainJavascript", drain);
            result.addProperty("scope", "Real WebOSR/frozen React/recorded bridge transport only; Minecraft, GLFW key input and final artifact runtime acceptance remain separate");
            Files.createDirectories(output.toAbsolutePath().getParent());
            Files.writeString(output, result.toString());
        }
    }

    private static String drainFromController() throws Exception {
        String source = Files.readString(Path.of("src/client/java/dev/renderhud/client/MenuController.java"));
        int begin = source.indexOf("markerWheelUnmounted = web == null");
        int end = source.indexOf(";\n", begin);
        require(begin >= 0 && end > begin, "Controller drain expression absent");
        var strings = Pattern.compile("\"(?:[^\"\\\\]|\\\\.)*\"").matcher(source.substring(begin, end));
        StringBuilder expression = new StringBuilder();
        while (strings.find()) {
            String literal = JsonParser.parseString(strings.group()).getAsString();
            if (!literal.equals("true")) expression.append(literal);
        }
        require(expression.toString().startsWith("new Promise"), "Controller drain extraction failed");
        return expression.toString();
    }

    private void awaitJavascript(String expression) throws Exception {
        long deadline = System.nanoTime() + 10_000_000_000L;
        while (System.nanoTime() < deadline) {
            var value = web.evaluate(expression); await(value::isDone);
            if ("true".equals(value.join())) return;
            tick();
        }
        throw new IllegalStateException("Frozen wheel readiness timed out");
    }
    private void await(BooleanSupplier ready) throws Exception {
        long deadline = System.nanoTime() + 10_000_000_000L;
        while (!ready.getAsBoolean()) {
            require(System.nanoTime() < deadline, "WebOSR operation timed out"); tick();
        }
    }
    private void pumpFor(long millis) throws Exception {
        long deadline = System.nanoTime() + millis * 1_000_000L;
        while (System.nanoTime() < deadline) tick();
    }
    private void tick() throws Exception {
        web.update();
        if (web.isReady()) {
            if (polling != null && polling.isDone()) {
                String json = polling.join(); polling = null;
                if (json != null) for (var command : JsonParser.parseString(json).getAsJsonArray())
                    web.evaluateNoResult("renderhudBridge.respond(" + bridge.dispatchCommand(command.getAsJsonObject()) + ");");
            }
            if (polling == null) polling = web.evaluate("renderhudBridge.drain()");
        }
        flush(); web.copyFrame(); Thread.sleep(16);
    }
    private void flush() {
        var events = bridge.drainEvents();
        if (!events.isEmpty()) web.evaluateNoResult("renderhudBridge.acceptEvents(" + events + ");");
    }
    private static void require(boolean condition, String message) {
        if (!condition) throw new IllegalStateException(message);
    }
}
