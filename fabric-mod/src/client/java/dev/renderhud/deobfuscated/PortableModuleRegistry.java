package dev.renderhud.deobfuscated;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class PortableModuleRegistry {
    private static final PortableModuleRegistry INSTANCE = new PortableModuleRegistry();
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private final Map<String, ModuleBridge> modules = new LinkedHashMap<>();
    private final Map<String, JsonObject> defaults = new LinkedHashMap<>();
    private final Map<String, List<PortableSettings.Option>> defaultOptions = new LinkedHashMap<>();
    public static PortableModuleRegistry instance() { return INSTANCE; }
    public List<ModuleBridge> entries() { return List.copyOf(modules.values()); }
    public ModuleBridge find(String id) { return modules.get(id); }
    public JsonObject defaults(String id) {
        JsonObject value = defaults.get(id);
        if (value == null) throw new IllegalArgumentException("Unregistered module " + id);
        return value.deepCopy();
    }
    public List<PortableSettings.Option> defaultOptions(String id) {
        return defaultOptions.getOrDefault(id, List.of());
    }

    public void register(ModuleBridge bridge) {
        if (!bridge.id().matches("[a-z0-9]+(?:-[a-z0-9]+)*")) throw new IllegalArgumentException("Invalid module id");
        if (modules.putIfAbsent(bridge.id(), bridge) != null) throw new IllegalStateException("Duplicate module " + bridge.id());
        // Capture constructed source defaults before loading the user's configuration.
        defaults.put(bridge.id(), bridge.save().deepCopy());
        defaultOptions.put(bridge.id(), PortableSettings.options(bridge.settings()));
        Path file = file(bridge);
        if (Files.isRegularFile(file)) try {
            JsonObject document = JsonParser.parseString(Files.readString(file, StandardCharsets.UTF_8)).getAsJsonObject();
            if (!document.has("schemaVersion") || document.get("schemaVersion").getAsInt() != 1)
                throw new IllegalArgumentException("Unknown adapter configuration schema");
            bridge.load(document.getAsJsonObject("settings"));
        } catch (IOException | RuntimeException failure) {
            LoggerFactory.getLogger("renderhud-portable").error("Cannot load {}", file, failure);
            // Preserve the exact invalid input for repair; do not overwrite it with partial defaults.
            modules.remove(bridge.id());
            defaults.remove(bridge.id());
            defaultOptions.remove(bridge.id());
            throw new IllegalStateException("Invalid portable module configuration: " + file, failure);
        }
    }

    public void save(ModuleBridge bridge) {
        if (modules.get(bridge.id()) != bridge) throw new IllegalArgumentException("Unregistered bridge");
        bridge.changed();
        Path file = file(bridge), staging = file.resolveSibling(file.getFileName() + ".tmp");
        JsonObject document = new JsonObject();
        document.addProperty("schemaVersion", 1);
        document.addProperty("sourceId", bridge.sourceId());
        document.add("settings", bridge.save());
        try {
            Files.createDirectories(file.getParent());
            Files.writeString(staging, GSON.toJson(document), StandardCharsets.UTF_8);
            try { Files.move(staging, file, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE); }
            catch (AtomicMoveNotSupportedException unsupported) { Files.move(staging, file, StandardCopyOption.REPLACE_EXISTING); }
        } catch (IOException failure) { throw new java.io.UncheckedIOException("Cannot save " + file, failure); }
    }

    private static Path file(ModuleBridge bridge) {
        return FabricLoader.getInstance().getConfigDir().resolve("renderhud-portable").resolve(bridge.id() + ".json");
    }
}
