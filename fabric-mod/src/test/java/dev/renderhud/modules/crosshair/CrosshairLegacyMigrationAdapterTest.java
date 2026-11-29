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
        JsonObject normal = CrosshairLegacyMigrationAdapter.migrate(input).getAsJsonObject("CROSSHAIR_NORMAL");
        JsonObject migrated = normal.getAsJsonObject("options");
        assertEquals(4, migrated.get("crosshairWidth").getAsInt());
        assertEquals(6, migrated.get("dotSize").getAsInt());
        assertFalse(migrated.has("crosshairThickness"));
        assertTrue(migrated.get("crosshairColorVanilla").getAsBoolean());
        assertEquals("bitmap", normal.get("customCrosshair").getAsString());
    }

    @Test void dynamicColorSplitsFriendlyAndEnemyChildrenAndDropsTheirColorsFromNormal() {
        JsonObject input = new JsonObject(); JsonObject options = new JsonObject();
        JsonObject friendly = new JsonObject(); friendly.addProperty("value", 1);
        JsonObject enemy = new JsonObject(); enemy.addProperty("value", 2);
        options.addProperty("crosshairColor", "crosshairColorDynamic");
        options.add("friendlyColor", friendly); options.add("enemyColor", enemy);
        input.add("options", options);
        JsonObject output = CrosshairLegacyMigrationAdapter.migrate(input);
        assertEquals(friendly, output.getAsJsonObject("CROSSHAIR_FRIENDLY").getAsJsonObject("options").get("color"));
        assertEquals(enemy, output.getAsJsonObject("CROSSHAIR_ENEMY").getAsJsonObject("options").get("color"));
        JsonObject normal = output.getAsJsonObject("CROSSHAIR_NORMAL").getAsJsonObject("options");
        assertFalse(normal.has("friendlyColor"));
        assertFalse(normal.get("crosshairColorVanilla").getAsBoolean());
    }
}
