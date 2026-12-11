package dev.renderhud.cosmetics.render;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

/** Isolated non-game contract check; explicitly invoked, never a game startup hook. */
public final class WebModelElementCheck {
    private static int assertions;
    private WebModelElementCheck() {}
    public static void main(String[] args) {
        JsonObject original = json("{\"id\":\"player\",\"type\":\"PLAYER\",\"zoom\":1,\"position\":{\"width\":100.1,\"height\":200},\"canDragModel\":true,\"canRotateHorizontal\":true,\"canRotateVertical\":true,\"canManuallyZoom\":true}");
        var element = new WebModelElement(original);
        original.addProperty("id", "mutated");
        check(element.id().equals("player"), "Incoming payload must be detached");
        check(element.width() == 101 && element.height() == 200, "Dimensions");
        element.payload().addProperty("id", "mutated-again");
        check(element.id().equals("player"), "Outgoing payload must be detached");
        element.update(json("{\"id\":\"player\",\"position\":{\"width\":300},\"cosmetics\":[{\"id\":1}]}"));
        check(element.width() == 300 && element.height() == 200, "Partial position update");
        element.press(0, 10, 20); element.move(40, 60);
        check(element.horizontal == 30 && element.vertical == 40, "Native left-button rotation");
        element.press(1, 50, 100); element.move(70, 90);
        check(element.panX == 20 && element.panY == -10, "Native right-button panning");
        element.scroll(10000); check(Float.isFinite(element.zoom()) && element.zoom() <= 8, "Zoom upper bound");
        element.scroll(-10000); check(element.zoom() >= .05f, "Zoom lower bound");
        element.press(2, 0, 0);
        check(element.panX == 0 && element.panY == 0 && element.horizontal == 0 && element.vertical == 0 && element.zoomOffset == 0,
                "Native middle-button reset");
        element.update(json("{\"position\":{\"width\":1e100,\"height\":-10},\"canRotateVertical\":42}"));
        check(element.width() <= 2048 && element.height() == 0 && !element.flag("canRotateVertical"), "Invalid payload bounds");
        check(!new WebModelElement(json("{\"type\":\"PLAYER\"}")).flag("spin"), "Optional flags");
        for (String id : new String[]{"a", "A-Z_09", "preview-player_1", "a".repeat(256)})
            check(CosmeticRenderRuntime.validModelId(id), "Original safe image-source ID is accepted");
        for (String id : new String[]{null, "", "a".repeat(257), "preview.player", "../player", "skin:player", "two words", "player.imgsrc", "\u2603"})
            check(!CosmeticRenderRuntime.validModelId(id), "Invalid image-source ID is rejected");
        System.out.println("WebModelElementCheck: " + assertions + " contract assertions passed");
    }
    private static JsonObject json(String value) { return JsonParser.parseString(value).getAsJsonObject(); }
    private static void check(boolean condition, String message) { assertions++; if (!condition) throw new AssertionError(message); }
}
