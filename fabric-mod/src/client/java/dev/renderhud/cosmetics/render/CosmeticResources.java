package dev.renderhud.cosmetics.render;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.renderhud.cosmetics.catalog.CosmeticCatalog;
import dev.renderhud.cosmetics.indexed.IndexedDefinitions;
import dev.renderhud.cosmetics.indexed.IndexedPose;
import dev.renderhud.cosmetics.model.CosmeticModel;
import dev.renderhud.cosmetics.model.GeckoAnimationDecoder;
import dev.renderhud.cosmetics.model.GeckoModelDecoder;
import dev.renderhud.cosmetics.model.LegacyObjDecoder;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;

/** Selected-resource resolution only; portable model decoders remain the sole geometry parsers. */
public final class CosmeticResources {
    public enum Format { GECKO, INDEXED, CLOAK, WINGS }
    public record Resolved(CosmeticCatalog.Entry entry, Format format, JsonObject definition,
                           String texture, String attachment, String indexedMesh) {
        public Resolved { definition = definition.deepCopy(); }
        @Override public JsonObject definition() { return definition.deepCopy(); }
    }
    private final CosmeticCatalog catalog;
    private final Map<Integer, Resolved> entries = cache(128);
    private final Map<String, CosmeticModel> gecko = cache(64);
    private final Map<String, LegacyObjDecoder.Mesh> indexed = cache(64);
    private final Map<String, IndexedPose.Bounds> indexedBounds = cache(64);
    private final Map<String, Map<String, GeckoAnimationDecoder.Animation>> animations = cache(64);
    private final Map<String, JsonObject> indexes = new LinkedHashMap<>();
    private final Map<String, CosmeticTextureFrames> textureFrames = cache(64);
    private IndexedDefinitions.Index retainedIndexes;

    public CosmeticResources(CosmeticCatalog catalog) { this.catalog = java.util.Objects.requireNonNull(catalog); }

    public Resolved resolve(int id) throws IOException {
        Resolved prior = entries.get(id); if (prior != null) return prior;
        var entry = catalog.entry(id).orElseThrow(() -> new IOException("Unknown cosmetic: " + id));
        if (catalog.asset(entry.resource()) == null) throw new IOException("Cosmetic resource is unavailable: " + id);
        Resolved result;
        if (entry.geckolibCosmetic() || entry.resource().endsWith(".gek.json")) {
            JsonObject definition = json(entry.resource());
            String texture = definition.get("texture").getAsString();
            if (catalog.asset(texture) == null) throw new IOException("Cosmetic texture is unavailable: " + texture);
            result = new Resolved(entry, Format.GECKO, definition, texture,
                    text(definition, "attached_bone", "HEAD"), null);
        } else if (entry.category().equals("cloak")) {
            result = new Resolved(entry, Format.CLOAK, new JsonObject(), entry.resource(), "BODY", null);
        } else if (entry.category().equals("wings") || entry.category().equals("dragon_wings")) {
            result = new Resolved(entry, Format.WINGS, new JsonObject(), entry.resource(), "BODY", null);
        } else {
            String mesh = entry.availability().assets().stream().filter(resource -> resource.endsWith(".obj"))
                    .findFirst().orElseThrow(() -> new IOException("No original indexed mesh: " + id));
            String indexType = text(entry.metadata(), "indexType", "");
            var sparse = retainedIndexes().find(indexType)
                    .orElseThrow(() -> new IOException("Missing retained indexed definition: " + indexType));
            JsonObject definition = index(sparse.family() == IndexedDefinitions.Family.HATS ? "hats" : "bodywear")
                    .getAsJsonObject(sparse.name());
            result = new Resolved(entry, Format.INDEXED, definition, entry.resource(),
                    sparse.bodyPart().name(), mesh);
        }
        entries.put(id, result); return result;
    }

    public CosmeticModel gecko(String resource) throws IOException {
        CosmeticModel prior = gecko.get(resource); if (prior != null) return prior;
        var result = GeckoModelDecoder.decode(text(resource)); gecko.put(resource, result); return result;
    }
    public LegacyObjDecoder.Mesh indexed(String resource) throws IOException {
        var prior = indexed.get(resource); if (prior != null) return prior;
        var result = LegacyObjDecoder.decodeOriginal(text(resource)); indexed.put(resource, result); return result;
    }
    IndexedDefinitions.Definition indexedDefinition(Resolved selected) throws IOException {
        if (selected.format() != Format.INDEXED) throw new IllegalArgumentException("Not an indexed cosmetic");
        String key = text(selected.entry().metadata(), "indexType", "");
        return retainedIndexes().find(key).orElseThrow(() -> new IOException("Missing retained indexed definition: " + key));
    }
    /** Bounds include every original v record, including unused positions, parsed as float then widened.
     * The compiled face mesh alone cannot recover those bounds. Coordinates remain model units. */
    IndexedPose.Bounds indexedBounds(String resource) throws IOException {
        var prior = indexedBounds.get(resource); if (prior != null) return prior;
        double[] min = {Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY};
        double[] max = {Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY};
        for (String line : text(resource).split("\\R")) {
            String[] fields = line.strip().split("\\s+");
            if (!fields[0].equals("v")) continue;
            if (fields.length < 4) throw new IOException("Invalid indexed OBJ position: " + resource);
            for (int axis = 0; axis < 3; axis++) {
                double value = Float.parseFloat(fields[axis + 1]);
                if (!Double.isFinite(value)) throw new IOException("Non-finite indexed OBJ bounds: " + resource);
                min[axis] = Math.min(min[axis], value); max[axis] = Math.max(max[axis], value);
            }
        }
        if (!Double.isFinite(min[0])) throw new IOException("Indexed OBJ has no positions: " + resource);
        var result = new IndexedPose.Bounds(min[0], min[1], min[2], max[0], max[1], max[2]);
        indexedBounds.put(resource, result); return result;
    }
    private IndexedDefinitions.Index retainedIndexes() throws IOException {
        if (retainedIndexes == null) retainedIndexes = IndexedDefinitions.readRetained(index("hats"), index("bodywear"));
        return retainedIndexes;
    }
    private JsonObject index(String family) throws IOException {
        var prior = indexes.get(family); if (prior != null) return prior;
        var result = json("lunar:cosmetics/indexes/" + family + ".json"); indexes.put(family, result); return result;
    }
    public Map<String, GeckoAnimationDecoder.Animation> animations(String resource) throws IOException {
        var prior = animations.get(resource); if (prior != null) return prior;
        var result = GeckoAnimationDecoder.decode(text(resource)); animations.put(resource, result); return result;
    }
    /** Header/metadata only; availability checks never decode a native image or allocate a GPU resource. */
    CosmeticTextureFrames textureFrames(String resource) throws IOException {
        var prior = textureFrames.get(resource); if (prior != null) return prior;
        var asset = catalog.asset(resource);
        if (asset == null) throw new IOException("Missing texture: " + resource);
        int width, height;
        if (asset.decodedPng() != null) { width = asset.decodedPng().width(); height = asset.decodedPng().height(); }
        else {
            byte[] image = catalog.readTexture(resource);
            var header = java.nio.ByteBuffer.wrap(image).order(java.nio.ByteOrder.BIG_ENDIAN);
            if (image.length < 24 || header.getLong() != 0x89504e470d0a1a0aL || header.getInt() != 13 || header.getInt() != 0x49484452)
                throw new IOException("Missing PNG dimensions: " + resource);
            width = header.getInt(); height = header.getInt();
        }
        var result = CosmeticTextureFrames.read(catalog.asset(resource + ".mcmeta") == null ? null : json(resource + ".mcmeta"), width, height);
        textureFrames.put(resource, result); return result;
    }
    private String text(String resource) throws IOException { return new String(catalog.readAsset(resource), StandardCharsets.UTF_8); }
    private JsonObject json(String resource) throws IOException { return JsonParser.parseString(text(resource)).getAsJsonObject(); }
    private static String text(JsonObject object, String key, String fallback) {
        return object.has(key) && !object.get(key).isJsonNull() ? object.get(key).getAsString() : fallback;
    }
    private static <K, V> Map<K, V> cache(int capacity) {
        return new LinkedHashMap<>(capacity, .75f, true) {
            @Override protected boolean removeEldestEntry(Map.Entry<K, V> eldest) { return size() > capacity; }
        };
    }
    public void clear() {
        entries.clear(); gecko.clear(); indexed.clear(); indexedBounds.clear(); animations.clear();
        indexes.clear(); retainedIndexes = null; textureFrames.clear();
    }
}
