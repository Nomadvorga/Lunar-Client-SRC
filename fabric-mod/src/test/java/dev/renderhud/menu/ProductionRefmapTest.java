package dev.renderhud.menu;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.junit.jupiter.api.Test;
import java.nio.charset.StandardCharsets;
import static org.junit.jupiter.api.Assertions.*;

/** Dev compilation is not enough: the injected selector also needs its intermediary refmap. */
class ProductionRefmapTest {
    @Test void clientMixinConfigurationReferencesGeneratedProductionMapping() throws Exception {
        JsonObject config = json("/renderhud.client.mixins.json");
        String refmapName = config.get("refmap").getAsString();
        assertEquals("renderhud.refmap.json", refmapName);
        JsonObject refmap = json("/" + refmapName);
        String mixin = "dev/renderhud/client/mixin/TitleScreenMixin";
        String selector = "setScreen(Lnet/minecraft/client/gui/screen/Screen;)V";
        String target = "Lnet/minecraft/class_310;method_1507(Lnet/minecraft/class_437;)V";
        assertEquals(target, refmap.getAsJsonObject("mappings").getAsJsonObject(mixin).get(selector).getAsString());
        assertEquals(target, refmap.getAsJsonObject("data").getAsJsonObject("named:intermediary")
                .getAsJsonObject(mixin).get(selector).getAsString());
    }

    private JsonObject json(String resource) throws Exception {
        try (var in = getClass().getResourceAsStream(resource)) {
            assertNotNull(in, "Missing build resource: " + resource);
            return JsonParser.parseString(new String(in.readAllBytes(), StandardCharsets.UTF_8)).getAsJsonObject();
        }
    }
}
