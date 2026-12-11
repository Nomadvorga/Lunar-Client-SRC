package dev.renderhud.cosmetics.wardrobe;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import java.util.function.Supplier;

/** Local resource selections only. This store neither grants nor asserts service entitlements. */
public final class LocalWardrobe {
    private static final Map<Path, Object> LOCKS = new ConcurrentHashMap<>();
    private static final int MAX_BYTES = 2 * 1024 * 1024;
    private final Path path;
    private final Object lock;
    private final Supplier<JsonObject> catalog;
    private volatile CatalogSnapshot catalogSnapshot;
    private JsonObject snapshot;

    private record CatalogSnapshot(JsonObject payload, Map<Integer, JsonObject> byId) { }

    /** Catalog contains source-derived items and types; no synthetic production items are added. */
    public LocalWardrobe(Path path, Supplier<JsonObject> catalog) {
        this.path = Objects.requireNonNull(path).toAbsolutePath().normalize();
        this.lock = LOCKS.computeIfAbsent(this.path, ignored -> new Object());
        this.catalog = Objects.requireNonNull(catalog);
    }

    public JsonObject catalog() { return catalogSnapshot().payload.deepCopy(); }

    private CatalogSnapshot catalogSnapshot() {
        CatalogSnapshot value = catalogSnapshot;
        if (value != null) return value;
        synchronized (lock) {
            if (catalogSnapshot == null) {
                JsonObject payload = Objects.requireNonNull(catalog.get(), "Local cosmetic catalog").deepCopy();
                Map<Integer, JsonObject> byId = new LinkedHashMap<>();
                for (JsonElement item : array(payload, "items")) {
                    JsonObject definition = requireObject(item, "catalog item");
                    if (byId.put(integer(definition.get("id")), definition) != null) throw new IllegalArgumentException("Duplicate local cosmetic ID");
                }
                catalogSnapshot = new CatalogSnapshot(payload, Map.copyOf(byId));
            }
            return catalogSnapshot;
        }
    }

    public JsonObject item(int id) {
        JsonObject item = catalogSnapshot().byId.get(id);
        if (item != null) return item.deepCopy();
        throw new IllegalArgumentException("Cosmetic is not in the local resource catalog: " + id);
    }

    public boolean available(int id) { return catalogSnapshot().byId.containsKey(id); }

    public JsonObject state() {
        synchronized (lock) {
            if (snapshot == null) snapshot = read();
            return wardrobe(snapshot).deepCopy();
        }
    }

    public void reload() { synchronized (lock) { snapshot = read(); } }

    public JsonArray equipped() {
        synchronized (lock) {
            if (snapshot == null) snapshot = read();
            return array(active(wardrobe(snapshot)), "cosmetics").deepCopy();
        }
    }

    public JsonObject metadata(int id) {
        return metadataIn(state(), id);
    }

    public boolean favorite(int id) { return contains(array(state(), "favorites"), id); }
    public boolean seen(int id) { return contains(array(state(), "seen"), id); }

    public void toggle(int id) {
        JsonObject item = item(id);
        change(state -> {
            JsonObject active = active(state);
            JsonArray previous = array(active, "cosmetics"), result = new JsonArray();
            boolean equipped = false;
            for (JsonElement value : previous) if (id(value) == id) equipped = true;
            for (JsonElement value : previous) {
                if (id(value) == id) continue;
                // Retain unavailable references in saved outfits. Only known conflicting slots move.
                if (!equipped && conflicts(item, knownItem(id(value)))) continue;
                result.add(value.deepCopy());
            }
            if (!equipped) result.add(reference(id, metadataIn(state, id)));
            active.add("cosmetics", result);
        });
    }

    public void unequipAll() { change(state -> active(state).add("cosmetics", new JsonArray())); }

    /** Uses the same slot replacement as equip, without writing or changing the active outfit. */
    public JsonArray preview(JsonArray selected, JsonObject preview) {
        return preview(selected, preview, false);
    }

    /** Original true flag returns displaced items for the incompatibility tooltip. */
    public JsonArray preview(JsonArray selected, JsonObject preview, boolean conflictsOnly) {
        int id = id(preview);
        JsonObject item = item(id);
        JsonArray result = new JsonArray();
        for (JsonElement value : selected) {
            int otherId = id(value);
            JsonObject other = knownItem(otherId);
            if (otherId == id || other == null) continue;
            if (conflicts(item, other) == conflictsOnly) result.add(value.deepCopy());
        }
        if (!conflictsOnly) result.add(reference(id, preview.has("metadata") ? requireObject(preview.get("metadata"), "metadata") : metadata(id)));
        return result;
    }

    public void favorite(int id, boolean enabled) {
        item(id); change(state -> setMember(state, "favorites", id, enabled));
    }

    public void markSeen(JsonArray ids) {
        for (JsonElement id : ids) item(integer(id));
        change(state -> {
            var seen = new LinkedHashSet<Integer>();
            for (JsonElement id : array(state, "seen")) seen.add(integer(id));
            for (JsonElement id : ids) seen.add(integer(id));
            JsonArray result = new JsonArray(); seen.forEach(result::add); state.add("seen", result);
        });
    }

    public void markAllSeen() {
        JsonArray ids = new JsonArray();
        for (int id : catalogSnapshot().byId.keySet()) ids.add(id);
        markSeen(ids);
    }

    /** Only source-declared metadata keys may be edited; transport options are validated upstream. */
    public void updateMetadata(int id, String key, JsonElement value) {
        item(id);
        if (key == null || key.isBlank() || key.length() > 128 || value == null || value.toString().length() > 16384)
            throw new IllegalArgumentException("Invalid cosmetic metadata");
        change(state -> {
            JsonObject metadata = metadataIn(state, id); metadata.add(key, value.deepCopy());
            object(state, "metadata").add(Integer.toString(id), metadata);
            for (JsonElement ref : array(active(state), "cosmetics"))
                if (id(ref) == id) ref.getAsJsonObject().add("metadata", metadata.deepCopy());
        });
    }

    public String addOutfit(String name) {
        String clean = name(name), id = "local-" + UUID.randomUUID();
        change(state -> {
            if (array(state, "outfits").size() >= 256) throw new IllegalArgumentException("Local outfit limit reached");
            JsonObject next = active(state).deepCopy();
            next.addProperty("id", id); next.addProperty("name", clean); next.addProperty("favorite", false);
            array(state, "outfits").add(next);
        });
        return id;
    }

    public void deleteOutfit(String id) {
        change(state -> {
            find(state, id);
            if (state.get("defaultOutfitId").getAsString().equals(id)) throw new IllegalArgumentException("Cannot delete the active outfit");
            JsonArray result = new JsonArray();
            for (JsonElement value : array(state, "outfits")) if (!value.getAsJsonObject().get("id").getAsString().equals(id)) result.add(value);
            state.add("outfits", result);
        });
    }

    public void setDefault(String id) { change(state -> { find(state, id); state.addProperty("defaultOutfitId", id); }); }
    public void rename(String id, String name) { String clean = name(name); change(state -> find(state, id).addProperty("name", clean)); }
    public void favoriteOutfit(String id) {
        change(state -> { JsonObject outfit = find(state, id); outfit.addProperty("favorite", !outfit.has("favorite") || !outfit.get("favorite").getAsBoolean()); });
    }

    private void change(Consumer<JsonObject> mutation) {
        synchronized (lock) {
            // Reload before every write so other local owners' unknown fields survive.
            JsonObject next = read();
            mutation.accept(wardrobe(next));
            write(next); snapshot = next;
        }
    }

    private JsonObject read() {
        try {
            JsonObject root = new JsonObject();
            if (Files.exists(path)) {
                if (Files.size(path) > MAX_BYTES) throw new IOException("Oversized local wardrobe config");
                root = requireObject(JsonParser.parseString(Files.readString(path)), "document");
            }
            if (!root.has("schemaVersion")) root.addProperty("schemaVersion", 1);
            JsonObject state = object(root, "wardrobe");
            JsonArray outfits = array(state, "outfits");
            if (outfits.size() > 256) throw new IllegalArgumentException("Too many local outfits");
            Map<String, Boolean> identities = new LinkedHashMap<>();
            for (JsonElement value : outfits) {
                JsonObject outfit = requireObject(value, "outfit");
                String id = outfit.get("id").getAsString();
                if (id.isBlank() || identities.put(id, true) != null) throw new IllegalArgumentException("Invalid outfit identity");
                name(outfit.get("name").getAsString());
                for (JsonElement ref : array(outfit, "cosmetics")) {
                    id(ref);
                    if (ref.getAsJsonObject().has("metadata")) requireObject(ref.getAsJsonObject().get("metadata"), "metadata");
                }
            }
            if (outfits.isEmpty()) {
                JsonObject outfit = new JsonObject();
                outfit.addProperty("id", "local-default"); outfit.addProperty("name", "Local outfit");
                outfit.add("cosmetics", new JsonArray()); outfit.addProperty("favorite", false); outfits.add(outfit);
            }
            if (!state.has("defaultOutfitId")) state.addProperty("defaultOutfitId", outfits.get(0).getAsJsonObject().get("id").getAsString());
            find(state, state.get("defaultOutfitId").getAsString());
            for (String key : List.of("favorites", "seen")) for (JsonElement id : array(state, key)) integer(id);
            for (JsonElement metadata : object(state, "metadata").asMap().values()) requireObject(metadata, "metadata");
            return root;
        } catch (IOException failure) { throw new UncheckedIOException(failure); }
        catch (RuntimeException failure) { throw new UncheckedIOException(new IOException("Invalid local wardrobe; original left unchanged", failure)); }
    }

    private void write(JsonObject root) {
        Path temporary = null;
        try {
            byte[] encoded = (root + "\n").getBytes(StandardCharsets.UTF_8);
            if (encoded.length > MAX_BYTES) throw new IOException("Oversized local wardrobe config");
            Files.createDirectories(path.getParent());
            temporary = Files.createTempFile(path.getParent(), ".wardrobe-", ".json");
            Files.write(temporary, encoded);
            try (FileChannel channel = FileChannel.open(temporary, StandardOpenOption.WRITE)) { channel.force(true); }
            Files.move(temporary, path, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
        } catch (IOException failure) { throw new UncheckedIOException("Could not save local wardrobe", failure); }
        finally { if (temporary != null) try { Files.deleteIfExists(temporary); } catch (IOException ignored) { } }
    }

    private JsonObject knownItem(int id) { try { return item(id); } catch (IllegalArgumentException absent) { return null; } }
    private static boolean conflicts(JsonObject left, JsonObject right) {
        if (right == null) return false;
        if (left.has("slots") && right.has("slots")) {
            for (JsonElement a : left.getAsJsonArray("slots")) for (JsonElement b : right.getAsJsonArray("slots"))
                if (a.equals(b)) return true;
            return false;
        }
        String a = slot(left), b = slot(right);
        return !a.isEmpty() && a.equals(b);
    }
    private static String slot(JsonObject item) {
        for (String key : List.of("slot", "type")) if (item.has(key) && item.get(key).isJsonPrimitive()) return item.get(key).getAsString();
        return "";
    }
    private static JsonObject wardrobe(JsonObject root) { return object(root, "wardrobe"); }
    private static JsonObject active(JsonObject state) { return find(state, state.get("defaultOutfitId").getAsString()); }
    private static JsonObject find(JsonObject state, String id) {
        for (JsonElement value : array(state, "outfits")) if (value.getAsJsonObject().get("id").getAsString().equals(id)) return value.getAsJsonObject();
        throw new IllegalArgumentException("Local outfit was removed: " + id);
    }
    private static JsonObject metadataIn(JsonObject state, int id) {
        for (JsonElement reference : array(active(state), "cosmetics")) {
            if (id(reference) != id) continue;
            JsonElement value = reference.getAsJsonObject().get("metadata");
            return value == null ? new JsonObject() : requireObject(value, "metadata").deepCopy();
        }
        JsonElement metadata = object(state, "metadata").get(Integer.toString(id));
        return metadata == null ? new JsonObject() : requireObject(metadata, "metadata").deepCopy();
    }
    private static JsonObject reference(int id, JsonObject metadata) {
        JsonObject result = new JsonObject(); result.addProperty("id", id); result.add("metadata", metadata.deepCopy()); return result;
    }
    private static boolean contains(JsonArray values, int id) { for (JsonElement value : values) if (integer(value) == id) return true; return false; }
    private static void setMember(JsonObject state, String key, int id, boolean enabled) {
        JsonArray result = new JsonArray();
        for (JsonElement value : array(state, key)) if (integer(value) != id) result.add(value);
        if (enabled) result.add(id); state.add(key, result);
    }
    private static String name(String value) {
        if (value == null || value.isBlank() || value.length() > 64 || value.chars().anyMatch(Character::isISOControl))
            throw new IllegalArgumentException("Outfit name must contain 1–64 printable characters");
        return value.trim();
    }
    private static int id(JsonElement value) { return integer(requireObject(value, "cosmetic reference").get("id")); }
    private static int integer(JsonElement value) {
        if (value == null || !value.isJsonPrimitive() || !value.getAsJsonPrimitive().isNumber()) throw new IllegalArgumentException("Expected cosmetic ID");
        try { int id = value.getAsBigDecimal().intValueExact(); if (id <= 0) throw new ArithmeticException(); return id; }
        catch (ArithmeticException invalid) { throw new IllegalArgumentException("Invalid cosmetic ID"); }
    }
    private static JsonObject requireObject(JsonElement value, String name) {
        if (value == null || !value.isJsonObject()) throw new IllegalArgumentException("Expected " + name + " object");
        return value.getAsJsonObject();
    }
    private static JsonObject object(JsonObject parent, String key) {
        if (!parent.has(key)) parent.add(key, new JsonObject());
        return requireObject(parent.get(key), key);
    }
    private static JsonArray array(JsonObject parent, String key) {
        if (!parent.has(key)) parent.add(key, new JsonArray());
        if (!parent.get(key).isJsonArray()) throw new IllegalArgumentException("Expected " + key + " array");
        return parent.getAsJsonArray(key);
    }
}
