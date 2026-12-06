package dev.renderhud.deobfuscated.legacy;

import com.mojang.blaze3d.platform.GlDebugInfo;
import dev.lunarmodules.modules.f3display.DebugProvider;
import dev.renderhud.deobfuscated.legacy.mixin.LegacyPieChartAccess;
import dev.renderhud.deobfuscated.legacy.mixin.LegacyWorldRendererAccess;
import net.minecraft.client.ClientBrandRetriever;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.registry.Registries;
import net.minecraft.state.State;
import net.minecraft.state.property.Property;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Editor observations use the same native services as the gameplay debug bridge. */
record LegacyEditorDebug(MinecraftClient client) implements DebugProvider {
    public Player player() {
        var p = client.player;
        if (p == null || client.world == null) return null;
        var pos = p.getBlockPos();
        return new Player(p.getX(), p.getY(), p.getZ(), pos.getX(), pos.getY(), pos.getZ(), p.getYaw(), p.getPitch(),
                LegacyDisplayModules.biome(client), client.world.getRegistryKey().getValue().toString(),
                WorldRenderer.getLightmapCoordinates(client.world, pos), client.world.getTimeOfDay(), p.getMoodPercentage());
    }
    public String minecraftVersion() { return client.getGameVersion(); }
    public String clientBrand() { return ClientBrandRetriever.getClientModName(); }
    public int fps() { return client.getCurrentFps(); }
    public Counts entities() {
        return new Counts(((LegacyWorldRendererAccess) client.worldRenderer).renderhud$legacyRenderedEntities(), client.world.getRegularEntityCount());
    }
    public int particles() { return Integer.parseInt(client.particleManager.getDebugString()); }
    public String sounds() { return client.getSoundManager().getDebugString(); }
    public Distances distances() { return new Distances(client.options.getViewDistance().getValue(), client.world.getSimulationDistance()); }
    public Server server() {
        var handler = client.getNetworkHandler();
        return new Server(handler != null, client.isInSingleplayer(), handler == null ? null : handler.getBrand());
    }
    public String postEffect() { var id = client.gameRenderer.getPostProcessorId(); return id == null ? null : id.toString(); }
    public float gpu() { return (float) client.getGpuUtilizationPercentage(); }
    public Heap heap() {
        var runtime = Runtime.getRuntime();
        return new Heap(runtime.totalMemory(), runtime.freeMemory(), runtime.maxMemory());
    }
    public Hardware hardware() {
        var window = client.getWindow();
        return new Hardware(System.getProperty("java.version"), GlDebugInfo.getCpuInfo(), window.getFramebufferWidth(),
                window.getFramebufferHeight(), GlDebugInfo.getRenderer(), GlDebugInfo.getRenderer(), GlDebugInfo.getVendor(), GlDebugInfo.getVersion());
    }
    public Target target(boolean fluid, float range, float partialTick) {
        var camera = client.getCameraEntity();
        if (camera == null || client.world == null) return null;
        HitResult hit = camera.raycast(range, partialTick, fluid);
        if (hit.getType() != HitResult.Type.BLOCK || !(hit instanceof BlockHitResult block)) return null;
        var pos = block.getBlockPos();
        if (fluid) {
            var state = client.world.getFluidState(pos);
            return new Target(pos.getX(), pos.getY(), pos.getZ(), Registries.FLUID.getId(state.getFluid()).toString(), true,
                    state.isEmpty(), properties(state), state.streamTags().map(tag -> tag.id().toString()).toList());
        }
        var state = client.world.getBlockState(pos);
        return new Target(pos.getX(), pos.getY(), pos.getZ(), Registries.BLOCK.getId(state.getBlock()).toString(), false,
                state.isAir(), properties(state), state.streamTags().map(tag -> tag.id().toString()).toList());
    }
    public String targetEntity() { return client.targetedEntity == null ? null : Registries.ENTITY_TYPE.getId(client.targetedEntity.getType()).toString(); }
    public List<Pie> profiler() {
        var access = (LegacyPieChartAccess) client.getDebugHud().getPieChart();
        var result = access.renderhud$legacyProfileResult();
        return result == null ? List.of() : result.getTimings(access.renderhud$legacyProfilePath()).stream()
                .map(value -> new Pie(value.parentSectionUsagePercentage, value.totalUsagePercentage, value.name)).toList();
    }
    public List<Row> lunar(LunarCategory category) { return List.of(); }
    private static Map<String, String> properties(State<?, ?> state) {
        var values = new LinkedHashMap<String, String>();
        state.getEntries().forEach((property, value) -> values.put(property.getName(), propertyName(property, value)));
        return values;
    }
    private static <T extends Comparable<T>> String propertyName(Property<T> property, Comparable<?> value) {
        @SuppressWarnings("unchecked") T typed = (T) value;
        return property.name(typed);
    }
}
