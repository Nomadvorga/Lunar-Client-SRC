package dev.lunarmodules.modules.overlaymod;

import java.io.IOException;
import java.util.*;
import java.util.function.BiConsumer;

/** Portable C_02835.m_13121..m_13124 closure, including its literal path splitting. */
public final class TextureResourceResolver {
    /** Resource-manager stack order; documents are decoded JSON maps/lists/scalars. */
    @FunctionalInterface public interface Resources { List<?> documents(String resourceId) throws IOException; }
    /** Only the version-specific texture replacement/upload is external. */
    @FunctionalInterface public interface VersionUpdater { boolean update(String normalizedName) throws Throwable; }
    private final int version;
    private final Resources resources;
    private final ConnectedTextureMetadata connectedTextures;
    public TextureResourceResolver(int version, Resources resources, ConnectedTextureMetadata connectedTextures) {
        this.version = version; this.resources = Objects.requireNonNull(resources); this.connectedTextures = Objects.requireNonNull(connectedTextures);
    }
    public static boolean updateAll(Collection<String> names, VersionUpdater updater, BiConsumer<Throwable,String> errors) {
        boolean result = false;
        for (String name : names) try { result |= updater.update(name); } catch (Throwable error) { errors.accept(error, name); }
        return result;
    }
    public Set<String> resolve(String spriteName, String sourceTextureName) {
        Set<String> result = new HashSet<>(); result.add(sourceTextureName); result.addAll(connectedTextures.tilePaths(spriteName));
        if (version < 1) return result;
        String block = version >= 6 && sourceTextureName.contains("ancient_debris_side") ? "ancient_debris" : sourceTextureName;
        Set<String> models = new HashSet<>();
        try { for (Object document : read("blockstates", block)) collectModels(null, document, models); }
        catch (IOException error) { return result; }
        for (String model : models) try {
            for (Object document : read("models/block", model)) if (document instanceof Map<?,?> object && object.get("textures") instanceof Map<?,?> textures) {
                for (var entry : textures.entrySet()) if (!"particle".equals(entry.getKey())) {
                    Object value = entry.getValue();
                    if (value instanceof Map<?,?> textureObject) value = textureObject.get("sprite");
                    result.add(OverlayMod.normalize(Objects.requireNonNull(value).toString(), version));
                }
            }
        } catch (IOException ignored) { /* Original skips only this missing model. */ }
        return result;
    }
    private static void collectModels(String key, Object value, Set<String> result) {
        if (value instanceof Map<?,?> object) object.forEach((childKey, child) -> collectModels(childKey.toString(), child, result));
        else if (value instanceof List<?> array) for (Object child : array) collectModels(null, child, result);
        else if (value != null && "model".equals(key)) result.add(value.toString());
    }
    private List<?> read(String folder, String name) throws IOException { return resources.documents(resourceId(folder, name)); }
    public static String resourceId(String folder, String name) {
        String domain = "minecraft";
        if (name.contains(":")) { String[] parts = name.split(":"); domain = parts[0]; name = parts[1]; }
        if (name.contains("/")) name = name.split("/")[1];
        if (!folder.endsWith("/")) folder += "/";
        return domain + ":" + folder + name + ".json";
    }
}
