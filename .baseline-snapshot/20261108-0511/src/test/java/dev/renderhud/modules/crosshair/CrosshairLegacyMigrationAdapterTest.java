package dev.renderhud.modules.crosshair;

import com.google.gson.JsonObject;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CrosshairLegacyMigrationAdapterTest {
    @Test void migratesLegacySizeThicknessColorAndCustomBitmap() {
        JsonObject input = new JsonObject(); JsonObject options = new JsonObject();
        options.addProperty("crosshairSize", 4); options.addProperty("crosshairThickness", 2);
        options.addProperty("crosshairColor", "crosshairColorVanilla"); input.add("options", options);
        input.addProperty("custom_crosshair", "bitmap");
        JsonObject normal = CrosshairLegacyMigrationAdapter.migrate(input).getAsJsonObject("normal");
        assertEquals(4, normal.getAsJsonObject("options").get("crosshairWidth").getAsInt());
        assertEquals(6, normal.getAsJsonObject("options").get("dotSize").getAsInt());
        assertEquals("bitmap", normal.get("customCrosshair").getAsString());
    }
}
