package dev.renderhud.deobfuscated.navigation;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.EntityType;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.registry.Registries;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.ResourceType;
import net.minecraft.util.Identifier;

import java.util.concurrent.ConcurrentHashMap;

/** 1.21.4 moved spawn-egg colors into native item model resources. */
final class NativeMapAssets {
    private static final ConcurrentHashMap<EntityType<?>, int[]> COLORS = new ConcurrentHashMap<>();
    private static final int[] ABSENT = {-1, -1};
    private NativeMapAssets() {}
    static void install() {
        ResourceManagerHelper.get(ResourceType.CLIENT_RESOURCES).registerReloadListener(new SimpleSynchronousResourceReloadListener() {
            public Identifier getFabricId() { return Identifier.of("renderhud:navigation_map_assets"); }
            public void reload(ResourceManager manager) { COLORS.clear(); }
        });
    }
    static int[] colors(EntityType<?> type) {
        return COLORS.computeIfAbsent(type, key -> {
            var egg = SpawnEggItem.forEntity(key); if (egg == null) return ABSENT;
            var id = Registries.ITEM.getId(egg);
            var resource = MinecraftClient.getInstance().getResourceManager().getResource(Identifier.of(id.getNamespace(), "items/" + id.getPath() + ".json"));
            if (resource.isEmpty()) return ABSENT;
            try (var reader = resource.get().getReader()) { return colors(JsonParser.parseReader(reader).getAsJsonObject()); }
            catch (java.io.IOException | RuntimeException invalid) { return ABSENT; }
        });
    }
    static int[] colors(JsonObject root) {
        var model = root.getAsJsonObject("model");
        if (model == null || !model.has("tints")) return ABSENT;
        var tints = model.getAsJsonArray("tints");
        if (tints.size() < 2) return ABSENT;
        int[] result = {-1, -1};
        for (int i = 0; i < 2; i++) {
            var tint = tints.get(i).getAsJsonObject();
            if ("minecraft:constant".equals(tint.get("type").getAsString()) && tint.has("value")) result[i] = tint.get("value").getAsInt();
        }
        return result;
    }
}
