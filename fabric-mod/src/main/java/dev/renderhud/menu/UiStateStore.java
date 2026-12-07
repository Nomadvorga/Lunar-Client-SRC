package dev.renderhud.menu;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.LinkedHashSet;
import java.util.Objects;

/** Local window layout only; contains no accounts or authentication state. */
public final class UiStateStore {
    private final Path path;
    public UiStateStore(Path path) { this.path = path; }

    public JsonObject load() throws IOException {
        if (!Files.exists(path)) return new JsonObject();
        if (Files.size(path) > 65536) throw new IOException("Oversized UI state");
        try {
            JsonObject state = JsonParser.parseString(Files.readString(path)).getAsJsonObject();
            for (String key : new String[]{"windows", "sorts", "quickNavigation"})
                if (state.has(key) && !state.get(key).isJsonObject()) throw new IllegalArgumentException("Invalid state section");
            return state;
        }
        catch (RuntimeException invalid) { throw new IOException("Invalid UI state; original left unchanged", invalid); }
    }

    public void save(JsonObject state) throws IOException {
        Files.createDirectories(path.getParent());
        Path temporary = Files.createTempFile(path.getParent(), ".ui-", ".json");
        try {
            Files.writeString(temporary, state + "\n");
            Files.move(temporary, path, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
        } finally { Files.deleteIfExists(temporary); }
    }

    /** Applies only fields changed by a caller, preserving updates from other live UI owners. */
    public void saveChanges(JsonObject previous, JsonObject next) throws IOException {
        JsonObject merged = load();
        var keys = new LinkedHashSet<>(previous.keySet());
        keys.addAll(next.keySet());
        for (String key : keys) {
            if (Objects.equals(previous.get(key), next.get(key))) continue;
            if (next.has(key)) merged.add(key, next.get(key).deepCopy());
            else merged.remove(key);
        }
        save(merged);
    }
}
