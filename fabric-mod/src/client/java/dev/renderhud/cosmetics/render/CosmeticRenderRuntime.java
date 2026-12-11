package dev.renderhud.cosmetics.render;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.renderhud.cosmetics.catalog.CosmeticCatalog;
import dev.renderhud.cosmetics.cloth.CosmeticRenderPolicy;
import dev.renderhud.cosmetics.wardrobe.LocalWardrobe;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

import java.nio.ByteBuffer;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/** Native player wear features and the original WebOSR model/image-source lifecycle. */
public final class CosmeticRenderRuntime implements AutoCloseable {
    /** Host adapter calls the original WebEngine/TexturedImageSource APIs; the buffer is borrowed. */
    public interface TextureSink {
        void update(String id, int width, int height, ByteBuffer bottomUpBgra);
        void remove(String id);
        void event(String name, JsonObject value);
    }

    /** Recovered geometry adapter. No mesh is manufactured when original assets are unavailable. */
    public interface Geometry extends AutoCloseable {
        @Override default void close() {}
        default void globalSettings(CosmeticRenderPolicy.GlobalSettings global) {}
        default void settings(CosmeticRenderPolicy.GlobalSettings global, boolean renderParticles, String visibility) {
            globalSettings(global);
        }
        default Map<Integer, String> supportBoundaries() { return Map.of(); }
        default Identifier elytraTexture(JsonArray cosmetics, PlayerEntityRenderState state, Identifier incoming) { return incoming; }
        default boolean replacesCape(JsonArray cosmetics) { return false; }
        /** Drop controller/cloth state belonging to an image source when its target is discarded. */
        default void releasePreview(String id) {}
        /** Resolve before allocating a framebuffer; false means the original asset is unavailable. */
        default boolean available(JsonObject modelPayload) { return true; }
        /** Select the recovered card camera by the resolved cosmetic's real format/type. */
        default void cardCamera(JsonObject payload, MatrixStack matrices, CosmeticPreviewCamera.View view) {
            CosmeticPreviewCamera.indexed(matrices, view);
        }
        default void cardCamera(JsonObject payload, PlayerEntityRenderState state, MatrixStack matrices, CosmeticPreviewCamera.View view) {
            cardCamera(payload, matrices, view);
        }
        void wear(JsonArray cosmetics, PlayerEntityModel player, PlayerEntityRenderState state,
                  MatrixStack matrices, VertexConsumerProvider buffers, int light);
        boolean preview(JsonObject modelPayload, PlayerEntityModel player, PlayerEntityRenderState state,
                        MatrixStack matrices, VertexConsumerProvider buffers, int light);
    }

    private static CosmeticRenderRuntime current;
    private static boolean installed;
    private static final long MAX_TARGET_PIXELS = 8_388_608;
    private final LocalWardrobe wardrobe;
    private final Geometry geometry;
    private final Map<String, WebModelElement> models = new LinkedHashMap<>();
    private final Map<String, CosmeticPreviewTarget> targets = new LinkedHashMap<>();
    private TextureSink sink;
    private final PreviewSkinTextures skins = new PreviewSkinTextures();
    private String hovered;
    private boolean closed;
    private boolean active = true;

    /** Production factory; catalog/model IO and GPU resources remain lazy until a visible selection. */
    public static CosmeticRenderRuntime create(LocalWardrobe wardrobe) {
        return new CosmeticRenderRuntime(wardrobe, new NativeCosmeticGeometry(CosmeticCatalog.load()));
    }

    public CosmeticRenderRuntime(LocalWardrobe wardrobe, Geometry geometry) {
        this.wardrobe = Objects.requireNonNull(wardrobe);
        this.geometry = Objects.requireNonNull(geometry);
        current = this;
        install();
    }

    /** Register before player renderer construction. Root may also call this during client initialization. */
    public static synchronized void install() {
        if (installed) return;
        installed = true;
        LivingEntityFeatureRendererRegistrationCallback.EVENT.register((type, renderer, helper, context) -> {
            if (renderer instanceof PlayerEntityRenderer player) helper.register(new WearFeature(player));
        });
    }

    public static void renderWear(PlayerEntityModel model, PlayerEntityRenderState state,
                                  MatrixStack matrices, VertexConsumerProvider buffers, int light) {
        var runtime = current;
        if (runtime == null || runtime.closed || !runtime.active || state.invisible || state.spectator) return;
        if (!localOwner(state)) return;
        matrices.push();
        try { runtime.geometry.wear(runtime.wardrobe.equipped(), model, state, matrices, buffers, light); }
        finally { matrices.pop(); }
    }

    /** Invoked only from vanilla's elytra texture selection after its equipment-presence check. */
    public static Identifier elytraTexture(PlayerEntityRenderState state, Identifier incoming) {
        var runtime = current;
        if (runtime == null || runtime.closed || !runtime.active || state.invisible || state.spectator || !localOwner(state)) return incoming;
        return runtime.geometry.elytraTexture(runtime.wardrobe.equipped(), state, incoming);
    }

    /** Avoid drawing a profile cape underneath the selected original cosmetic cloak. */
    public static boolean replacesCape(PlayerEntityRenderState state) {
        var runtime = current;
        return runtime != null && !runtime.closed && runtime.active && localOwner(state)
                && runtime.geometry.replacesCape(runtime.wardrobe.equipped());
    }

    private static boolean localOwner(PlayerEntityRenderState state) {
        var client = MinecraftClient.getInstance();
        if (client.world == null || !(client.world.getEntityById(state.id) instanceof net.minecraft.client.network.AbstractClientPlayerEntity player)) return false;
        UUID local = client.getSession().getUuidOrNull();
        return player == client.player || player.getUuid().equals(local);
    }

    /** Receives original top-level model callbacks; null means unhandled, JsonNull means handled void. */
    public JsonElement modelAction(String method, JsonArray arguments) {
        if (closed) return null;
        switch (method) {
            case "addModel", "updateModel" -> {
                JsonArray values = decodedArray(arguments);
                for (JsonElement value : values) {
                    if (!value.isJsonObject()) continue;
                    JsonObject payload = value.getAsJsonObject();
                    String id = string(payload.get("id"));
                    if (!validModelId(id)) continue;
                    if (method.equals("updateModel")) {
                        var existing = models.get(id); if (existing != null) existing.update(payload);
                    } else {
                        String type = string(payload.get("type"));
                        if (!("PLAYER".equals(type) || "COSMETIC".equals(type))) continue;
                        if (!models.containsKey(id) && models.size() >= 256) continue;
                        models.putIfAbsent(id, new WebModelElement(payload));
                    }
                }
                return JsonNull.INSTANCE;
            }
            case "removeModel" -> {
                for (JsonElement value : decodedArray(arguments)) { String id = string(value); if (id != null) remove(id); }
                return JsonNull.INSTANCE;
            }
            case "setHoveredModel" -> {
                hovered = arguments.isEmpty() ? null : string(arguments.get(0));
                if (!models.containsKey(hovered)) hovered = null;
                return JsonNull.INSTANCE;
            }
            // Highlight/selection geometry needs recovered hit boxes. Accept original state callbacks,
            // but do not emit invented hover/select results for a different cosmetic.
            case "setHighlightingEnabled", "forceHighlightCosmetic", "selectCosmetic", "setToggleButtonHoveredState" -> { return JsonNull.INSTANCE; }
            default -> { return null; }
        }
    }

    public void mouseButton(int button, boolean pressed, double browserX, double browserY) {
        if (!pressed) { models.values().forEach(model -> model.button = -1); return; }
        if (!Double.isFinite(browserX) || !Double.isFinite(browserY)) return;
        models.values().forEach(model -> model.button = -1);
        var model = models.get(hovered); if (model != null) model.press(button, browserX, browserY);
    }
    public void mouseMove(double browserX, double browserY) {
        if (Double.isFinite(browserX) && Double.isFinite(browserY)) models.values().forEach(model -> model.move(browserX, browserY));
    }
    public void scroll(double delta) { var model = models.get(hovered); if (model != null && Double.isFinite(delta)) model.scroll(delta); }

    /** Call on render thread before WebOSR iteration, after native screen drawing has been flushed. */
    public void renderPreviews(TextureSink sink) {
        RenderSystem.assertOnRenderThread();
        if (closed) return;
        this.sink = Objects.requireNonNull(sink);
        long now = System.nanoTime();
        long usedPixels = targets.values().stream().mapToLong(target -> (long) target.width() * target.height()).sum();
        for (var model : models.values()) {
            if (now - model.lastFrame < 33_333_333L) continue;
            model.lastFrame = now;
            var oldTarget = targets.get(model.id());
            long oldPixels = oldTarget == null ? 0 : (long) oldTarget.width() * oldTarget.height();
            long nextPixels = (long) model.width() * model.height();
            if (nextPixels == 0 || !geometry.available(model.payload())
                    || usedPixels - oldPixels + nextPixels > MAX_TARGET_PIXELS) {
                discardTarget(model);
                usedPixels -= oldPixels;
                continue;
            }
            var target = targets.computeIfAbsent(model.id(), ignored -> new CosmeticPreviewTarget());
            boolean rendered;
            try {
                rendered = target.render(model, geometry, skins);
                if (rendered) {
                    sink.update(model.id(), target.width(), target.height(), target.pixels());
                    if (!model.ready) { model.ready = true; sink.event("gameTexture", ready(model.id(), true)); }
                }
            } catch (RuntimeException | Error failure) {
                // A failed first upload may already own an image source even before its ready event.
                try { discardTarget(model); } catch (RuntimeException | Error cleanup) { if (cleanup != failure) failure.addSuppressed(cleanup); }
                throw failure;
            }
            if (!rendered) { discardTarget(model); usedPixels -= oldPixels; }
            else usedPixels = usedPixels - oldPixels + nextPixels;
        }
    }

    public int modelCount() { return models.size(); }
    /** Allows the host to suspend local wear without losing persisted selections. */
    public void active(boolean enabled) { active = enabled; }
    /** All visibility modes retain local wardrobe ownership; remote players never receive these selections. */
    public void settings(CosmeticRenderPolicy.GlobalSettings global, boolean renderParticles, String visibility) {
        Objects.requireNonNull(global);
        if (!"EVERYONE".equals(visibility) && !"SELF_ONLY".equals(visibility) && !"FRIENDS".equals(visibility))
            throw new IllegalArgumentException("Unknown cosmetic visibility: " + visibility);
        geometry.settings(global, renderParticles, visibility);
    }
    public Map<Integer, String> supportBoundaries() { return Map.copyOf(geometry.supportBoundaries()); }
    /** The already installed original WebOSR UI directory, containing its original skins/. */
    public void uiRoot(Path uiRoot) { skins.uiRoot(uiRoot); }
    public JsonArray modelPayloads() { var result = new JsonArray(); models.values().forEach(model -> result.add(model.payload())); return result; }

    private void remove(String id) {
        var model = models.remove(id);
        if (Objects.equals(hovered, id)) hovered = null;
        if (model != null) discardTarget(model);
    }
    private void discardTarget(WebModelElement model) {
        var target = targets.remove(model.id());
        boolean wasReady = model.ready;
        model.ready = false;
        CosmeticCleanup.run(
                () -> { if (target != null) target.close(); },
                () -> geometry.releasePreview(model.id()),
                () -> { if (sink != null && (wasReady || target != null)) sink.remove(model.id()); },
                () -> { if (sink != null && wasReady) sink.event("gameTexture", ready(model.id(), false)); });
    }
    public void clearModels() {
        CosmeticCleanup.run(java.util.List.copyOf(models.keySet()).stream().map(id -> (Runnable) () -> remove(id)).toArray(Runnable[]::new));
    }
    @Override public void close() {
        RenderSystem.assertOnRenderThread();
        if (closed) return;
        closed = true;
        if (current == this) current = null;
        try { CosmeticCleanup.run(this::clearModels, skins::close, geometry::close); }
        finally { sink = null; }
    }
    private static JsonObject ready(String id, boolean ready) { var result = new JsonObject(); result.addProperty("id", id); result.addProperty("ready", ready); return result; }
    static boolean validModelId(String id) { return id != null && id.matches("[A-Za-z0-9_-]{1,256}"); }
    private static String string(JsonElement value) { return value == null || value.isJsonNull() || !value.isJsonPrimitive() ? null : value.getAsString(); }
    private static JsonArray decodedArray(JsonArray arguments) {
        if (arguments.isEmpty()) return new JsonArray();
        JsonElement value = arguments.get(0);
        if (value.isJsonPrimitive() && value.getAsJsonPrimitive().isString()) value = JsonParser.parseString(value.getAsString());
        if (!value.isJsonArray()) throw new IllegalArgumentException("Original model callback expects an encoded JSON array");
        if (value.getAsJsonArray().size() > 256) throw new IllegalArgumentException("Too many model elements");
        return value.getAsJsonArray();
    }
    private static final class WearFeature extends FeatureRenderer<PlayerEntityRenderState, PlayerEntityModel> {
        WearFeature(FeatureRendererContext<PlayerEntityRenderState, PlayerEntityModel> context) { super(context); }
        @Override public void render(MatrixStack matrices, VertexConsumerProvider buffers, int light, PlayerEntityRenderState state, float yaw, float pitch) {
            renderWear(getContextModel(), state, matrices, buffers, light);
        }
    }
}
