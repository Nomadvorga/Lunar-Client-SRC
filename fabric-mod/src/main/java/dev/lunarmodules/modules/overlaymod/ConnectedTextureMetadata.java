package dev.lunarmodules.modules.overlaymod;

import java.util.*;
import java.util.function.Predicate;

/** C_04767 metadata indexing. Native OptiFine reads supply property arrays, not computed masks. */
public final class ConnectedTextureMetadata implements OverlayMod.ConnectedTextures {
    /** Identity is significant: the same native property may occur in both arrays. */
    public static final class Property {
        public final String[] matchTiles, matchBlocks, tiles;
        public final TextureOutlines.Method method;
        public Property(String[] matchTiles, String[] matchBlocks, String[] tiles, TextureOutlines.Method method) {
            this.matchTiles = matchTiles; this.matchBlocks = matchBlocks; this.tiles = tiles; this.method = Objects.requireNonNull(method);
        }
    }
    private final int version;
    private Map<String,Map<String,OverlayMod.CtmTile>> index;
    public ConnectedTextureMetadata(int version) { this.version = version; }
    public void enable(boolean optifineBridgePresent, boolean connectedTexturesEnabled, Property[][] tileProperties, Property[][] blockProperties) {
        index = optifineBridgePresent ? new HashMap<>() : null;
        update(connectedTexturesEnabled, tileProperties, blockProperties);
    }
    public void disable() { if (index != null) { index.clear(); index = null; } }
    /** Resource completion priority MAX_VALUE, submitted before OverlayMod's MIN_VALUE listener. */
    public void update(boolean connectedTexturesEnabled, Property[][] tileProperties, Property[][] blockProperties) {
        if (index == null) return;
        index.clear();
        if (version >= 1 && !connectedTexturesEnabled) return;
        Map<Property,Set<String>> matches = new IdentityHashMap<>();
        Map<Property,LinkedHashSet<String>> tiles = new IdentityHashMap<>();
        collect(tileProperties, matches, tiles); collect(blockProperties, matches, tiles);
    }
    private void collect(Property[][] groups, Map<Property,Set<String>> matches, Map<Property,LinkedHashSet<String>> cachedTiles) {
        if (groups == null) return;
        for (Property[] group : groups) if (group != null) for (Property property : group) if (property != null) {
            Set<String> names = matches.computeIfAbsent(property, p -> {
                Set<String> result = new HashSet<>(); add(p.matchTiles, result, null); add(p.matchBlocks, result, null); return result;
            });
            for (String name : names) {
                LinkedHashSet<String> tiles = cachedTiles.computeIfAbsent(property, p -> {
                    LinkedHashSet<String> result = new LinkedHashSet<>();
                    add(p.tiles, result, value -> { String lower = value.toLowerCase(Locale.ROOT); return !lower.endsWith("<default>") && !lower.endsWith("<skip>") && lower.contains("ctm/") && (lower.contains("optifine") || lower.contains("mcpatcher")); });
                    return result;
                });
                if (!tiles.isEmpty()) {
                    Map<String,OverlayMod.CtmTile> found = index.computeIfAbsent(name, key -> new HashMap<>());
                    int tileIndex = 0;
                    for (String path : tiles) found.putIfAbsent(path, new OverlayMod.CtmTile(property.method, tileIndex++));
                }
            }
        }
    }
    private void add(String[] inputs, Set<String> result, Predicate<String> predicate) {
        if (inputs == null) return;
        for (String input : inputs) if (input != null && (predicate == null || predicate.test(input))) {
            if (version >= 1) {
                int colon = input.indexOf(':');
                String domain = colon < 0 ? "minecraft" : input.substring(0, colon), path = colon < 0 ? input : input.substring(colon + 1);
                if (path.startsWith("textures/")) path = path.substring(9);
                if (!path.contains("/")) path = (version > 5 ? "block/" : "blocks/") + path;
                if (path.endsWith(".png")) path = path.substring(0, path.length() - 4);
                input = domain + ":" + path;
            }
            result.add(input);
        }
    }
    @Override public Optional<OverlayMod.CtmTile> tile(String imageName, String resourcePath) {
        return index == null ? Optional.empty() : Optional.ofNullable(index.getOrDefault(imageName, Map.of()).get(resourcePath));
    }
    public Set<String> tilePaths(String imageName) { return index == null ? Set.of() : Set.copyOf(index.getOrDefault(imageName, Map.of()).keySet()); }
}
