package dev.renderhud.inventorypack.settings;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import dev.lunarmodules.modules.inventorymod.InventoryControls;
import dev.lunarmodules.modules.inventorymod.Options;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/** Native persistence for the portable saved-color palette, separate from module options. */
final class InventorySettingsPalette {
    private static final Gson GSON = new Gson();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("renderhud-inventory-palette.json");
    private InventorySettingsPalette() {}

    static void load(InventoryControls.State state) throws IOException {
        if (!Files.exists(FILE)) return;
        try {
            List<Map<String, Object>> entries = GSON.fromJson(Files.readString(FILE),
                    new TypeToken<List<Map<String, Object>>>() {}.getType());
            if (entries == null) return;
            for (Map<String, Object> entry : entries.stream().limit(12).toList()) {
                Options options = new Options();
                var color = options.color("saved", 0xFFFFFFFF);
                options.load(entry);
                state.palette.add(color);
            }
        } catch (RuntimeException failure) {
            throw new IOException("Invalid inventory color palette", failure);
        }
    }

    static void save(InventoryControls.State state) throws IOException {
        List<Map<String, Object>> entries = new ArrayList<>();
        for (var value : state.palette) {
            Options options = new Options();
            options.color("saved", 0xFFFFFFFF).copyFrom(value);
            entries.add(options.save());
        }
        Files.createDirectories(FILE.getParent());
        Path temporary = Files.createTempFile(FILE.getParent(), ".inventory-palette-", ".tmp");
        try {
            Files.writeString(temporary, GSON.toJson(entries));
            try { Files.move(temporary, FILE, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING); }
            catch (java.nio.file.AtomicMoveNotSupportedException unsupported) {
                Files.move(temporary, FILE, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally { Files.deleteIfExists(temporary); }
    }
}
