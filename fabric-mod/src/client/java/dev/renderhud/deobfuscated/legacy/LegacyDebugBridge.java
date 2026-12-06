package dev.renderhud.deobfuscated.legacy;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.mojang.blaze3d.platform.GlDebugInfo;
import dev.lunarmodules.modules.f3display.DebugProvider;
import dev.lunarmodules.modules.f3display.F3Display;
import dev.renderhud.deobfuscated.PortableSettings;
import dev.renderhud.deobfuscated.legacy.mixin.LegacyPieChartAccess;
import dev.renderhud.deobfuscated.legacy.mixin.LegacyWorldRendererAccess;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.ClientBrandRetriever;
import net.minecraft.state.State;
import net.minecraft.state.property.Property;
import net.minecraft.registry.Registries;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Supplies native debug data to the portable F3 graph and preserves configurable child identities. */
public final class LegacyDebugBridge extends LegacyBridge<LegacyDebugBridge.Options> {
    private static final F3Display DISPLAY = new F3Display(LegacyModules.VERSION);
    public static final class Options {
        public final F3Display.Settings owner = DISPLAY.settings;
        public final Map<String, F3Display.Child> children = new LinkedHashMap<>();
    }
    LegacyDebugBridge() {
        super("f3-display", F3Display.ID, new Options());
        DISPLAY.loadChildren(List.of(), false);
        refreshChildren();
    }
    public static F3Display display() { return DISPLAY; }
    public static boolean replacesVanilla() { return LegacyModules.replaces("f3-display") && DISPLAY.settings.enabled; }
    private void refreshChildren() {
        options.children.clear();
        for (var child : DISPLAY.children()) options.children.put(child.id, child);
    }
    @Override public boolean enabled() { return DISPLAY.settings.enabled; }
    @Override public void enabled(boolean value) { DISPLAY.settings.enabled = value; }
    @Override public JsonObject save() {
        JsonObject result = PortableSettings.save(DISPLAY.settings);
        result.addProperty("addedDefaultModules", true);
        JsonObject children = new JsonObject();
        for (var child : DISPLAY.children()) {
            JsonObject value = PortableSettings.save(child);
            JsonArray elements = new JsonArray();
            child.elements.forEach(element -> elements.add(element.name()));
            value.add("elements", elements);
            children.add(child.id, value);
        }
        result.add("children", children);
        return result;
    }
    @Override public void load(JsonObject value) {
        PortableSettings.load(DISPLAY.settings, value);
        List<F3Display.Child> children = new ArrayList<>();
        if (value.has("children")) for (var entry : value.getAsJsonObject("children").entrySet()) {
            var child = new F3Display.Child(entry.getKey());
            var config = entry.getValue().getAsJsonObject();
            PortableSettings.load(child, config);
            if (config.has("elements")) for (var element : config.getAsJsonArray("elements"))
                child.elements.add(F3Display.Element.valueOf(element.getAsString()));
            children.add(child);
        }
        DISPLAY.loadChildren(children, value.has("addedDefaultModules"));
        refreshChildren();
    }
    @Override public List<Action> actions() {
        var result = new ArrayList<Action>();
        result.add(new Action("Reset F3 children", () -> { DISPLAY.reset(); refreshChildren(); }));
        result.add(new Action("Add F3 child", () -> { DISPLAY.addModule(System.currentTimeMillis()); refreshChildren(); }));
        for (var child : DISPLAY.children()) for (var element : F3Display.Element.values())
            result.add(new Action(child.name + ": toggle " + element.display, () -> {
                if (!child.elements.remove(element)) child.elements.add(element);
            }));
        return List.copyOf(result);
    }
    @Override public void tick(MinecraftClient client) {
        if (!enabled() || !DISPLAY.capturesPing()) return;
        // This is the player's advertised latency at client tick cadence, not a fabricated wire-ping sample.
        var handler = client.getNetworkHandler();
        var entry = handler == null || client.player == null ? null : handler.getPlayerListEntry(client.player.getUuid());
        if (entry != null) DISPLAY.ping(entry.getLatency());
    }
    @Override public void render(MinecraftClient client, DrawContext context, RenderTickCounter counter) {
        if (!enabled() || client.player == null || client.world == null || client.currentScreen != null) return;
        try (var canvas = new LegacyCanvas(context, id())) {
            DISPLAY.render(canvas, new NativeDebug(client), new F3Display.Frame(context.getScaledWindowWidth(),
                    context.getScaledWindowHeight(), LegacyModules.VERSION, client.getDebugHud().shouldShowDebugHud(),
                     false, client.hasReducedDebugInfo(), System.currentTimeMillis(), counter.getTickDelta(false)));
            canvas.painted();
        }
    }
    @Override public String limitations() {
        return "Portable F3 child graph, target properties/tags, two-pass painting, animations and charts. Native profiler capture requires the profiler access mixin and vanilla profiler collection. Ping charts sample player-list latency each tick. Bandwidth byte hooks and proprietary Lunar Resources/Turbo/JIT rows are absent; no bandwidth chart is installed by default.";
    }
    private record NativeDebug(MinecraftClient client) implements DebugProvider {
        @Override public Player player() {
            var p = client.player;
            if (p == null || client.world == null) return null;
            var pos = p.getBlockPos();
            return new Player(p.getX(), p.getY(), p.getZ(), pos.getX(), pos.getY(), pos.getZ(), p.getYaw(), p.getPitch(),
                    LegacyDisplayModules.biome(client), client.world.getRegistryKey().getValue().toString(),
                    WorldRenderer.getLightmapCoordinates(client.world, pos), client.world.getTimeOfDay(), p.getMoodPercentage());
        }
        @Override public String minecraftVersion() { return client.getGameVersion(); }
        @Override public String clientBrand() { return ClientBrandRetriever.getClientModName(); }
        @Override public int fps() { return client.getCurrentFps(); }
        @Override public Counts entities() {
            return new Counts(((LegacyWorldRendererAccess) client.worldRenderer).renderhud$legacyRenderedEntities(), client.world.getRegularEntityCount());
        }
        @Override public int particles() { return Integer.parseInt(client.particleManager.getDebugString()); }
        @Override public String sounds() { return client.getSoundManager().getDebugString(); }
        @Override public Distances distances() {
            return new Distances(client.options.getViewDistance().getValue(), client.world.getSimulationDistance());
        }
        @Override public Server server() {
            var handler = client.getNetworkHandler();
            return new Server(handler != null, client.isInSingleplayer(), handler == null ? null : handler.getBrand());
        }
        @Override public String postEffect() {
            var id = client.gameRenderer.getPostProcessorId(); return id == null ? null : id.toString();
        }
        @Override public float gpu() { return (float) client.getGpuUtilizationPercentage(); }
        @Override public Heap heap() {
            Runtime runtime = Runtime.getRuntime(); return new Heap(runtime.totalMemory(), runtime.freeMemory(), runtime.maxMemory());
        }
        @Override public Hardware hardware() {
            var window = client.getWindow();
            return new Hardware(System.getProperty("java.version"), GlDebugInfo.getCpuInfo(), window.getFramebufferWidth(),
                    window.getFramebufferHeight(), GlDebugInfo.getRenderer(), GlDebugInfo.getRenderer(), GlDebugInfo.getVendor(), GlDebugInfo.getVersion());
        }
        @Override public Target target(boolean fluid, float range, float partialTick) {
            var camera = client.getCameraEntity();
            if (camera == null || client.world == null) return null;
            HitResult hit = camera.raycast(range, partialTick, fluid);
            if (hit.getType() != HitResult.Type.BLOCK || !(hit instanceof BlockHitResult block)) return null;
            var pos = block.getBlockPos();
            if (fluid) {
                var state = client.world.getFluidState(pos);
                return new Target(pos.getX(), pos.getY(), pos.getZ(), Registries.FLUID.getId(state.getFluid()).toString(),
                        true, state.isEmpty(), properties(state), state.streamTags().map(tag -> tag.id().toString()).toList());
            }
            var state = client.world.getBlockState(pos);
            return new Target(pos.getX(), pos.getY(), pos.getZ(), Registries.BLOCK.getId(state.getBlock()).toString(),
                    false, state.isAir(), properties(state), state.streamTags().map(tag -> tag.id().toString()).toList());
        }
        @Override public String targetEntity() { return client.targetedEntity == null ? null : Registries.ENTITY_TYPE.getId(client.targetedEntity.getType()).toString(); }
        @Override public List<Pie> profiler() {
            var access = (LegacyPieChartAccess) client.getDebugHud().getPieChart();
            var result = access.renderhud$legacyProfileResult();
            return result == null ? List.of() : result.getTimings(access.renderhud$legacyProfilePath()).stream()
                    .map(value -> new Pie(value.parentSectionUsagePercentage, value.totalUsagePercentage, value.name)).toList();
        }
        @Override public List<Row> lunar(LunarCategory category) { return List.of(); }
    }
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
