package dev.renderhud.inventorypack;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/** Disk envelope only. Portable owners retain responsibility for their sparse profile codecs. */
final class InventoryPackConfig {
    static final int SCHEMA_VERSION = 1;
    static final int PROFILE_VERSION = 26;
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().serializeNulls().disableHtmlEscaping().create();
    private final Path path;
    private JsonObject envelope = new JsonObject();
    private boolean writable = true;

    InventoryPackConfig(Path path) { this.path = path; }
    Path path() { return path; }
    boolean writable() { return writable; }
    JsonObject savedSnapshot() { return envelope.deepCopy(); }

    void load() throws IOException {
        if (!Files.exists(path)) return;
        try (Reader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            JsonElement parsed = JsonParser.parseReader(reader);
            if (!parsed.isJsonObject()) throw new IOException("Configuration root must be an object");
            JsonObject candidate = parsed.getAsJsonObject();
            if (!candidate.has("schemaVersion") || integer(candidate.get("schemaVersion")) != SCHEMA_VERSION) {
                throw new IOException("Unsupported Inventory/Pack configuration schema");
            }
            if (!candidate.has("modules") || !candidate.get("modules").isJsonObject()) {
                throw new IOException("Configuration modules must be an object");
            }
            if (candidate.has("profileVersion") && integer(candidate.get("profileVersion")) > PROFILE_VERSION) {
                throw new IOException("Configuration uses a newer portable profile version");
            }
            envelope = candidate;
        } catch (RuntimeException | IOException failure) {
            // Preserve the original file for repair; defaults must not overwrite unreadable input.
            writable = false;
            if (failure instanceof IOException io) throw io;
            throw new IOException("Invalid Inventory/Pack JSON", failure);
        }
    }

    Map<String, Object> profile(String id) {
        JsonObject modules = envelope.has("modules") ? envelope.getAsJsonObject("modules") : new JsonObject();
        JsonElement value = modules.get(id);
        if (value != null && !value.isJsonObject()) throw new IllegalArgumentException(id + " profile must be an object");
        Map<String, Object> profile = value == null ? new LinkedHashMap<>() : object(value.getAsJsonObject());
        // Versions belong to the enclosing profile in the source. Supply it to each owner on load.
        int version = value != null && value.getAsJsonObject().has("version")
                ? integer(value.getAsJsonObject().get("version"))
                : envelope.has("profileVersion") ? integer(envelope.get("profileVersion")) : PROFILE_VERSION;
        if (version > PROFILE_VERSION) throw new IllegalArgumentException(id + " uses a newer portable profile version");
        profile.put("version", version);
        return profile;
    }

    JsonObject snapshot(Map<String, Map<String, Object>> profiles, InventoryPackEnvironment environment) {
        JsonObject next = envelope.deepCopy();
        next.addProperty("schemaVersion", SCHEMA_VERSION);
        next.addProperty("profileVersion", PROFILE_VERSION);
        next.addProperty("minecraft", environment.minecraftVersion());
        JsonObject modules = next.has("modules") ? next.getAsJsonObject("modules") : new JsonObject();
        profiles.forEach((id, value) -> {
            try { modules.add(id, GSON.toJsonTree(value)); }
            catch (RuntimeException failure) {
                writable = false;
                throw new IllegalStateException("Cannot serialize portable profile " + id + "; configuration writes disabled", failure);
            }
        });
        next.add("modules", modules);
        return next;
    }

    void save(JsonObject snapshot) throws IOException {
        if (!writable) throw new IOException("Saving disabled after a configuration read or serialization failure");
        String contents;
        try { contents = GSON.toJson(snapshot); }
        catch (RuntimeException failure) {
            writable = false;
            throw new IllegalStateException("Cannot serialize Inventory/Pack configuration; writes disabled", failure);
        }
        Files.createDirectories(path.getParent());
        Path temporary = Files.createTempFile(path.getParent(), path.getFileName().toString(), ".tmp");
        try {
            try (Writer writer = Files.newBufferedWriter(temporary, StandardCharsets.UTF_8)) { writer.write(contents); }
            try { Files.move(temporary, path, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING); }
            catch (AtomicMoveNotSupportedException unsupported) { Files.move(temporary, path, StandardCopyOption.REPLACE_EXISTING); }
            envelope = snapshot.deepCopy();
        } finally { Files.deleteIfExists(temporary); }
    }

    private static Map<String, Object> object(JsonObject input) {
        Map<String, Object> output = new LinkedHashMap<>();
        input.entrySet().forEach(entry -> output.put(entry.getKey(), value(entry.getValue())));
        return output;
    }

    private static int integer(JsonElement value) {
        if (!value.isJsonPrimitive() || !value.getAsJsonPrimitive().isNumber()) {
            throw new IllegalArgumentException("Configuration version must be an integer");
        }
        int version = value.getAsBigDecimal().intValueExact();
        if (version < 0) throw new IllegalArgumentException("Configuration version must be nonnegative");
        return version;
    }

    private static Object value(JsonElement input) {
        if (input.isJsonNull()) return null;
        if (input.isJsonObject()) return object(input.getAsJsonObject());
        if (input.isJsonArray()) {
            ArrayList<Object> output = new ArrayList<>();
            input.getAsJsonArray().forEach(element -> output.add(value(element)));
            return output;
        }
        JsonPrimitive primitive = input.getAsJsonPrimitive();
        if (primitive.isBoolean()) return primitive.getAsBoolean();
        if (primitive.isNumber()) return primitive.getAsBigDecimal();
        return primitive.getAsString();
    }
}
