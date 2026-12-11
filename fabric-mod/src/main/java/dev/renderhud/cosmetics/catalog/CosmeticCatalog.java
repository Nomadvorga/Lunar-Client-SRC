package dev.renderhud.cosmetics.catalog;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.regex.Pattern;

/**
 * Read-only catalog of recovered local bytes, not account entitlements.
 *
 * <p>All original IDs, names, resource references, categories and slots are kept.
 * "Complete" means that every declared model/texture/animation dependency was
 * found locally; it does not claim that a renderer implements the model format.
 * Missing products remain metadata-only rather than receiving placeholder art.
 * This class depends only on Gson and the JDK and never accesses the network.</p>
 */
public final class CosmeticCatalog {
    public static final String ROOT = "assets/renderhud/cosmetics/";
    public static final String MANIFEST = ROOT + "catalog.json";
    private static final Pattern RESOURCE = Pattern.compile("[a-z0-9_-]+:[a-zA-Z0-9_./-]+");
    private static final Pattern SHA256 = Pattern.compile("[0-9a-f]{64}");

    @FunctionalInterface
    public interface ResourceSource {
        /** Opens a classpath-style path without a leading slash. */
        InputStream open(String resourcePath) throws IOException;
    }

    /** Exact original asset, optionally accompanied by a losslessly decoded PNG. */
    public record Asset(String id, String resourcePath, String kind, long bytes, String sha256,
                        String sourceId, String sourcePath, DecodedPng decodedPng) {
        /** Minecraft identifier for the PNG derivative, or the original non-WebP texture. */
        public String textureResource() {
            String path = decodedPng == null ? resourcePath : decodedPng.resourcePath;
            if (!path.endsWith(".png")) return null;
            return "renderhud:" + path.substring("assets/renderhud/".length());
        }
    }

    public record DecodedPng(String resourcePath, long bytes, String sha256, int width, int height) {}

    public record Availability(String status, String primaryAsset, List<String> assets, List<String> missing) {
        public Availability {
            assets = List.copyOf(assets);
            missing = List.copyOf(missing);
        }

        public boolean complete() { return status.equals("complete"); }
        public boolean partial() { return status.equals("partial"); }
    }

    /** Immutable view; JSON accessors always return detached copies. */
    public static final class Entry {
        private final JsonObject json;
        private final int id;
        private final String name;
        private final String category;
        private final String resource;
        private final List<String> slots;
        private final Availability availability;

        private Entry(JsonObject value) {
            json = value.deepCopy();
            id = integer(value, "id");
            if (id < 0) throw new IllegalArgumentException("Negative cosmetic ID");
            name = requiredString(value, "name");
            category = requiredString(value, "category");
            resource = requiredString(value, "resource");
            requireResource(resource);
            slots = strings(value.getAsJsonArray("slots"));
            JsonObject local = value.getAsJsonObject("availability");
            if (local == null) throw new IllegalArgumentException("Missing cosmetic availability: " + id);
            String status = requiredString(local, "status");
            if (!List.of("complete", "partial", "metadata-only").contains(status)) {
                throw new IllegalArgumentException("Unknown cosmetic availability: " + status);
            }
            String primary = local.has("primaryAsset") && !local.get("primaryAsset").isJsonNull()
                    ? local.get("primaryAsset").getAsString() : null;
            availability = new Availability(status, primary, strings(local.getAsJsonArray("assets")),
                    strings(local.getAsJsonArray("missing")));
        }

        public int id() { return id; }
        public String name() { return name; }
        public String category() { return category; }
        public String resource() { return resource; }
        public List<String> slots() { return slots; }
        public Availability availability() { return availability; }
        public boolean available() { return availability.complete(); }
        public boolean animated() { return json.has("animated") && json.get("animated").getAsBoolean(); }
        public boolean geckolibCosmetic() { return json.has("geckolibCosmetic") && json.get("geckolibCosmetic").getAsBoolean(); }
        public JsonObject toJson() { return json.deepCopy(); }

        /** Original public metadata, with the importer's availability field removed. */
        public JsonObject metadata() {
            JsonObject result = json.deepCopy();
            result.remove("availability");
            return result;
        }
    }

    private final JsonObject manifest;
    private final ResourceSource source;
    private final Map<String, Asset> assets;
    private final Map<Integer, Entry> byId;
    private final List<Entry> entries;
    private final List<Entry> available;

    private CosmeticCatalog(JsonObject value, ResourceSource source) {
        manifest = value.deepCopy();
        this.source = Objects.requireNonNull(source, "source");
        if (integer(value, "schemaVersion") != 1) throw new IllegalArgumentException("Unsupported cosmetic catalog schema");
        LinkedHashMap<String, Asset> assetMap = new LinkedHashMap<>();
        for (JsonElement element : requiredArray(value, "assets")) {
            JsonObject item = element.getAsJsonObject();
            String id = requiredString(item, "id");
            requireResource(id);
            String resourcePath = requiredPath(item, "resourcePath");
            long length = nonNegativeLong(item, "bytes");
            String digest = requiredHash(item, "sha256");
            DecodedPng decoded = null;
            if (item.has("decodedPng")) {
                JsonObject png = item.getAsJsonObject("decodedPng");
                decoded = new DecodedPng(requiredPath(png, "resourcePath"), nonNegativeLong(png, "bytes"),
                        requiredHash(png, "sha256"), integer(png, "width"), integer(png, "height"));
                if (!decoded.resourcePath.endsWith(".png") || decoded.width <= 0 || decoded.height <= 0) {
                    throw new IllegalArgumentException("Invalid decoded PNG: " + id);
                }
            }
            Asset asset = new Asset(id, resourcePath, requiredString(item, "kind"), length, digest,
                    requiredString(item, "sourceId"), requiredString(item, "sourcePath"), decoded);
            if (assetMap.putIfAbsent(id, asset) != null) throw new IllegalArgumentException("Duplicate asset: " + id);
        }
        assets = Collections.unmodifiableMap(assetMap);
        LinkedHashMap<Integer, Entry> entryMap = new LinkedHashMap<>();
        for (JsonElement element : requiredArray(value, "cosmetics")) {
            Entry entry = new Entry(element.getAsJsonObject());
            Availability local = entry.availability;
            for (String id : local.assets) {
                if (!assets.containsKey(id)) throw new IllegalArgumentException("Unknown cosmetic dependency: " + id);
            }
            Asset primary = asset(entry.resource);
            if (local.complete() && (primary == null || local.assets.isEmpty() || !local.missing.isEmpty())) {
                throw new IllegalArgumentException("Incomplete cosmetic marked complete: " + entry.id);
            }
            if (local.primaryAsset != null && (primary == null || !local.primaryAsset.equals(primary.id))) {
                throw new IllegalArgumentException("Incorrect primary cosmetic asset: " + entry.id);
            }
            if (entryMap.putIfAbsent(entry.id, entry) != null) throw new IllegalArgumentException("Duplicate cosmetic: " + entry.id);
        }
        byId = Collections.unmodifiableMap(entryMap);
        entries = List.copyOf(entryMap.values());
        available = entries.stream().filter(Entry::available).toList();
    }

    private static final class Bundled {
        private static final CosmeticCatalog INSTANCE = bundled();
    }

    /** Loads and caches the bundled, offline catalog. */
    public static CosmeticCatalog load() { return Bundled.INSTANCE; }

    private static CosmeticCatalog bundled() {
        ResourceSource source = name -> {
            InputStream input = CosmeticCatalog.class.getClassLoader().getResourceAsStream(name);
            if (input == null) throw new IOException("Missing bundled cosmetic resource: " + name);
            return input;
        };
        try (InputStream input = source.open(MANIFEST);
             Reader reader = new InputStreamReader(input, StandardCharsets.UTF_8)) {
            return read(reader, source);
        } catch (IOException error) {
            throw new UncheckedIOException("Cannot load the local cosmetic catalog", error);
        }
    }

    /** Parses an alternate manifest; the caller owns the reader. No asset is opened while parsing. */
    public static CosmeticCatalog read(Reader reader, ResourceSource source) {
        Objects.requireNonNull(reader, "reader");
        return new CosmeticCatalog(JsonParser.parseReader(reader).getAsJsonObject(), source);
    }

    /** All real metadata, in the original source order, including uncached products. */
    public List<Entry> entries() { return entries; }

    /** Only complete local asset sets; does not imply account ownership or renderer support. */
    public List<Entry> availableEntries() { return available; }
    public Optional<Entry> entry(int id) { return Optional.ofNullable(byId.get(id)); }
    public List<Asset> assets() { return List.copyOf(assets.values()); }
    public JsonObject summary() { return manifest.getAsJsonObject("summary").deepCopy(); }
    public JsonArray emotes() {
        JsonArray value = manifest.getAsJsonArray("emotes");
        return value == null ? new JsonArray() : value.deepCopy();
    }
    public JsonObject snapshot() { return manifest.deepCopy(); }

    /** Original Lunar resources transparently fall back to their downloaded lunar-jit copies. */
    public Asset asset(String originalResource) {
        if (!validResource(originalResource)) return null;
        Asset result = assets.get(originalResource);
        if (result == null && originalResource.startsWith("lunar:")) result = assets.get("lunar-jit:" + originalResource.substring(6));
        return result;
    }

    public InputStream openAsset(String originalResource) throws IOException {
        Asset asset = requireAsset(originalResource);
        return source.open(asset.resourcePath);
    }

    /** Returns exact original bytes after checking the recorded length and SHA-256. */
    public byte[] readAsset(String originalResource) throws IOException {
        Asset asset = requireAsset(originalResource);
        return readVerified(asset.resourcePath, asset.bytes, asset.sha256);
    }

    /** Opens a decoded PNG when present; otherwise opens the unchanged original texture. */
    public InputStream openTexture(String originalResource) throws IOException {
        Asset asset = requireAsset(originalResource);
        if (!asset.kind.equals("texture") && !asset.kind.equals("icon")) throw new IOException("Not a texture: " + originalResource);
        return source.open(asset.decodedPng == null ? asset.resourcePath : asset.decodedPng.resourcePath);
    }

    /** PNG derivative when available, verified against its recorded length and SHA-256. */
    public byte[] readTexture(String originalResource) throws IOException {
        Asset asset = requireAsset(originalResource);
        if (!asset.kind.equals("texture") && !asset.kind.equals("icon")) throw new IOException("Not a texture: " + originalResource);
        DecodedPng png = asset.decodedPng;
        return png == null ? readVerified(asset.resourcePath, asset.bytes, asset.sha256)
                : readVerified(png.resourcePath, png.bytes, png.sha256);
    }

    private Asset requireAsset(String resource) throws IOException {
        Asset asset = asset(resource);
        if (asset == null) throw new IOException("Cosmetic asset is not available offline: " + resource);
        return asset;
    }

    private byte[] readVerified(String resourcePath, long length, String hash) throws IOException {
        byte[] bytes;
        try (InputStream input = source.open(resourcePath)) {
            if (input == null) throw new IOException("Missing cosmetic resource: " + resourcePath);
            bytes = input.readAllBytes();
        }
        if (bytes.length != length || !digest(bytes).equals(hash)) throw new IOException("Cosmetic asset integrity mismatch: " + resourcePath);
        return bytes;
    }

    private static String digest(byte[] bytes) {
        try {
            return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes));
        } catch (NoSuchAlgorithmException impossible) {
            throw new IllegalStateException("SHA-256 is required by the JDK", impossible);
        }
    }

    private static boolean validResource(String id) {
        if (id == null || !RESOURCE.matcher(id).matches()) return false;
        String relative = id.substring(id.indexOf(':') + 1);
        for (String part : relative.split("/", -1)) if (part.isEmpty() || part.equals(".") || part.equals("..")) return false;
        return true;
    }

    private static void requireResource(String id) {
        if (!validResource(id)) throw new IllegalArgumentException("Invalid cosmetic resource: " + id);
    }

    private static String requiredPath(JsonObject object, String name) {
        String path = requiredString(object, name);
        if (!path.startsWith(ROOT) || path.indexOf('\\') >= 0 || path.indexOf('\0') >= 0) {
            throw new IllegalArgumentException("Unsafe cosmetic resource path: " + path);
        }
        for (String part : path.split("/", -1)) {
            if (part.isEmpty() || part.equals(".") || part.equals("..")) throw new IllegalArgumentException("Unsafe cosmetic resource path: " + path);
        }
        return path;
    }

    private static String requiredHash(JsonObject object, String name) {
        String value = requiredString(object, name);
        if (!SHA256.matcher(value).matches()) throw new IllegalArgumentException("Invalid SHA-256");
        return value;
    }

    private static JsonArray requiredArray(JsonObject object, String name) {
        JsonArray value = object.getAsJsonArray(name);
        if (value == null) throw new IllegalArgumentException("Missing catalog array: " + name);
        return value;
    }

    private static String requiredString(JsonObject object, String name) {
        JsonElement value = object.get(name);
        if (value == null || !value.isJsonPrimitive() || !value.getAsJsonPrimitive().isString()) {
            throw new IllegalArgumentException("Missing catalog string: " + name);
        }
        return value.getAsString();
    }

    private static long nonNegativeLong(JsonObject object, String name) {
        JsonElement value = object.get(name);
        try {
            long number = value.getAsBigDecimal().longValueExact();
            if (number < 0) throw new ArithmeticException("negative");
            return number;
        } catch (RuntimeException error) {
            throw new IllegalArgumentException("Invalid nonnegative catalog integer: " + name, error);
        }
    }

    private static int integer(JsonObject object, String name) {
        return Math.toIntExact(nonNegativeLong(object, name));
    }

    private static List<String> strings(JsonArray value) {
        if (value == null) return List.of();
        ArrayList<String> result = new ArrayList<>();
        for (JsonElement item : value) {
            if (!item.isJsonPrimitive() || !item.getAsJsonPrimitive().isString()) throw new IllegalArgumentException("Expected catalog string list");
            result.add(item.getAsString());
        }
        return List.copyOf(result);
    }
}
