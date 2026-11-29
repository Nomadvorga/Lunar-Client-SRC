package dev.renderhud.menu;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

import static dev.renderhud.menu.BridgeJson.*;

/** Line-oriented Java host probe for exercising the unmodified recovered UI in a browser. */
public final class MenuBridgeHarness {
    public static void main(String[] args) throws Exception {
        TestHost host = new TestHost();
        MenuBridge bridge = new MenuBridge(host);
        try (var input = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8))) {
            for (String line; (line = input.readLine()) != null;) {
                JsonObject request = JsonParser.parseString(line).getAsJsonObject();
                JsonObject output;
                if (request.has("bootstrap")) output = bridge.bootstrap();
                else if (request.has("inspect")) output = object("settings", GSON.toJsonTree(host.hud), "actions", host.actions, "writes", host.hudWrites);
                else {
                    JsonObject response = bridge.dispatchCommand(request);
                    bridge.refresh();
                    output = object("response", response, "events", bridge.drainEvents());
                }
                System.out.println(output);
                System.out.flush();
            }
        }
    }
}
