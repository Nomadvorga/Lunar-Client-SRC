package dev.renderhud.deobfuscated.navigation;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import dev.lunarmodules.modules.markers.MarkerWheel;
import dev.lunarmodules.modules.markers.Markers;
import net.minecraft.client.MinecraftClient;

/** Original C_02282 callback, with stable identity tokens for the native key bridge. */
public final class MarkerWheelHost {
    private final MarkerWheel wheel = new MarkerWheel();
    private final Object keyToken = new Object();
    private boolean active;
    public void opened() { wheel.input(null, keyToken, false, -1, () -> {}); active = true; }
    public void cancelled() { active = false; }
    public JsonElement payload(String name, String argument) {
        if (!name.equals("markers") || !argument.isEmpty()) return null;
        var flags = new JsonArray();
        for (var flag : Markers.wheelFlags()) {
            var entry = new JsonObject(); flag.forEach(entry::addProperty); flags.add(entry);
        }
        var result = new JsonObject(); result.add("flags", flags); return result;
    }
    public void released(Runnable unmount) {
        if (active) wheel.input(keyToken, keyToken, true, 0, unmount::run);
    }
    public JsonElement action(String provider, String operation, JsonArray arguments, Runnable close) {
        if (!provider.equals("markers") || !operation.equals("mark")) return null;
        if (Boolean.getBoolean("renderhud.evidence.wheelTrace")) System.out.println("WHEEL_CALLBACK active=" + active + " args=" + arguments);
        if (arguments.size() != 2) throw new IllegalArgumentException("Expected flag and force");
        var flag = Markers.Flag.valueOf(arguments.get(0).getAsString());
        var scalar = arguments.get(1);
        if (!scalar.isJsonPrimitive() || !(scalar.getAsJsonPrimitive().isBoolean()
                || scalar.getAsString().equals("true") || scalar.getAsString().equals("false")))
            throw new IllegalArgumentException("Expected boolean force");
        boolean force = scalar.getAsBoolean();
        if (!active) return JsonNull.INSTANCE;
        var client = MinecraftClient.getInstance(); var bridge = NavigationModules.markers;
        try {
            if (bridge.enabled() && client.world != null) wheel.mark(flag, force, keyToken, bridge.owner,
                    bridge.session(), new NativeMarkerPorts.World(client), bridge, bridge::translate, close::run);
        } finally { active = false; }
        return JsonNull.INSTANCE;
    }
}
