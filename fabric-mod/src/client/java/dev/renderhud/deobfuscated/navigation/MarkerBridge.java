package dev.renderhud.deobfuscated.navigation;

import dev.lunarmodules.modules.markers.*;
import dev.renderhud.inventorypack.render.PortableDrawContext;
import dev.renderhud.inventorypack.render.PortableDrawContext.ColorVertex;
import dev.renderhud.inventorypack.render.PortableDrawContext.TextureVertex;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.player.PlayerModelPart;
import net.minecraft.registry.Registries;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import org.joml.Vector4f;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;

final class MarkerBridge extends NavigationBridge implements Markers.LabelEffects, Markers.Labels, MarkerRenderer.Assets {
    final Markers owner = new Markers(NavigationModules.MODERN_CAPABILITIES, new NativeMarkerPorts(),
            () -> net.minecraft.util.Util.getMeasuringTimeMs(), System::currentTimeMillis);
    private Object world;
    private MarkerRenderer.Frame frame;
    MarkerBridge() { super("markers", Markers.ID); }
    public Object settings() { return owner.settings; }
    public boolean enabled() { return owner.settings.enabled; }
    public void enabled(boolean value) { owner.settings.enabled = value; if (!value) { owner.onWorldChange(); cancelHold(); } }
    public void changed() {
        var s = owner.settings;
        s.visibleDuration = Math.clamp(s.visibleDuration, 5, 120); s.scale = Math.clamp(s.scale, .5f, 2);
        s.dingVolumeSelf = Math.clamp(s.dingVolumeSelf, 0, 1); s.dingVolumeOthers = Math.clamp(s.dingVolumeOthers, 0, 1);
    }
    public String limitations() { return "Local raycast markers, quick G placement, held-G flag menu, native registry/item/skin/rich labels, expiration and cooldown. Lunar/Apollo/websocket delivery, friends/party membership and Hypixel NPC classification are unavailable. Native toast replaces Lunar notifications; vanilla chat has no Lunar message-removal ID. Legacy component serialization reduces RGB colors to the nearest section-code color."; }
    public void tick(MinecraftClient client) {
        if (world != client.world) { owner.onWorldChange(); cancelHold(); frame = null; world = client.world; }
        if (enabled()) owner.tick(this);
    }
    Markers.Session session() {
        var client = MinecraftClient.getInstance(); var player = client.player;
        if (player == null || client.world == null) return null;
        // No membership is inferred without the original transport; no remote peers are advertised.
        return new Markers.Session(player.getUuid(), player.getName().getString(), NativeMarkerPorts.vector(player.getPos()),
                player.getBlockX(), player.getBlockY(), player.getBlockZ(), NavigationModules.MODERN_CAPABILITIES,
                NavigationIdentity.dimension(client.world), true, client.getNetworkHandler() != null, false, null,
                List.of(), Set.of(), null, null, null);
    }
    void place(Markers.Flag flag) {
        var client = MinecraftClient.getInstance();
        if (enabled() && client.player != null && client.getCameraEntity() != null)
            owner.place(flag, session(), new NativeMarkerPorts.World(client), this, this::translate);
    }
    void release() {
        boolean quick = owner.heldSince() != -1;
        var client = MinecraftClient.getInstance();
        owner.markerKeyReleased(quick, session(), client.world == null ? null : new NativeMarkerPorts.World(client), this, this::translate);
    }
    void cancelHold() { owner.markerKeyReleased(false, null, null, this, this::translate); }
    void project(WorldRenderContext context) {
        var client = MinecraftClient.getInstance();
        if (!enabled() || client.player == null || client.getCameraEntity() == null) { frame = null; return; }
        var camera = context.camera().getPos();
        frame = new MarkerRenderer.Frame(NativeMarkerPorts.vector(client.player.getPos()), NativeMarkerPorts.vector(client.getCameraEntity().getPos()),
                client.getCameraEntity().getStandingEyeHeight(), client.options.getViewDistance().getValue(), NavigationModules.MODERN_CAPABILITIES,
                client.getWindow().getScaledWidth(), client.getWindow().getScaledHeight(), Math.max(1, (int) client.getWindow().getScaleFactor()),
                new MarkerRenderer.Projection(NativeMarkerPorts.vector(camera), client.getWindow().getScaledWidth(), client.getWindow().getScaledHeight(), v -> {
                    var r = context.positionMatrix().transform(new Vector4f(v.x(), v.y(), v.z(), v.w())); return new MarkerRenderer.V4(r.x, r.y, r.z, r.w);
                }, v -> {
                    var r = context.projectionMatrix().transform(new Vector4f(v.x(), v.y(), v.z(), v.w())); return new MarkerRenderer.V4(r.x, r.y, r.z, r.w);
                }), (x, y, z) -> client.world.getBlockState(new BlockPos(x, y, z)).isSolidBlock(client.world, new BlockPos(x, y, z)));
        owner.updateProjection(frame);
    }
    public void render(MinecraftClient client, DrawContext context, RenderTickCounter counter) {
        if (!enabled() || frame == null || client.world != world) return;
        try (var painter = new Painter(context)) { owner.render(painter, frame, this, this); }
    }
    public void disconnected() { world = null; frame = null; owner.onWorldChange(); cancelHold(); }
    public Markers.Labels labels() { return this; }
    public void sound(String id, double x, double y, double z, float volume, float pitch) {
        var client = MinecraftClient.getInstance();
        if (client.world != null && Double.isFinite(x + y + z)) client.world.playSound(client.player, x, y, z, SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, SoundCategory.PLAYERS, volume, pitch);
    }
    public void removeChat(int id) { /* Vanilla has no Lunar ID; only one cooldown line per burst is emitted below. */ }
    private long cooldownNotice;
    public int cooldownChat(String key) {
        long now = net.minecraft.util.Util.getMeasuringTimeMs();
        if (now - cooldownNotice > 1000) { chat(new Markers.Literal("Markers: wait a moment before placing another marker.")); cooldownNotice = now; }
        return 0;
    }
    public void chat(Markers.Text component) { MinecraftClient.getInstance().inGameHud.getChatHud().addMessage(NativeMarkerPorts.text(component)); }
    public void notification(String title, String content) {
        net.minecraft.client.toast.SystemToast.add(MinecraftClient.getInstance().getToastManager(),
                net.minecraft.client.toast.SystemToast.Type.PERIODIC_NOTIFICATION, Text.literal(title), Text.literal(content));
    }
    public boolean websocketPresent() { return false; }
    public void broadcast(Markers.Broadcast request) { throw new UnsupportedOperationException("Marker transport unavailable"); }
    public void openMarkerMenu() {
        var client = MinecraftClient.getInstance();
        if (!dev.renderhud.client.LunarMarkerScreenOpener.open(client.currentScreen))
            client.setScreen(new NavigationMarkerScreen(client.currentScreen));
    }
    public String itemDisplayName(MarkerMappings.Item item) { return ((NativeMarkerPorts.Item) item).nativeStack().getName().getString(); }
    public Markers.Text entityTranslation(String type) {
        Identifier id = Identifier.tryParse(type.contains(":") ? type : "minecraft:" + type);
        return id == null || !Registries.ENTITY_TYPE.containsId(id) ? Markers.EMPTY : new NativeMarkerPorts.NativeText(Registries.ENTITY_TYPE.get(id).getName());
    }
    public String translate(String key) {
        return switch (key) {
            case "you" -> "You"; case "marked" -> "marked"; case "blocksAway" -> "blocks away";
            case "dangerFlag" -> "Danger"; case "infoFlag" -> "Info"; case "interestFlag" -> "Interest";
            case "unknownItem" -> "Unknown item"; case "unknownEntity" -> "Unknown entity"; case "unknownBlock" -> "Unknown block"; case "unknownPlayer" -> "Unknown player";
            default -> key;
        };
    }
    public Markers.PlayerName playerName(UUID id) {
        var client = MinecraftClient.getInstance(); var player = client.world == null ? null : client.world.getPlayerByUuid(id);
        return player == null ? new Markers.PlayerName(false, false, null) : new Markers.PlayerName(true, !player.isInvisibleTo(client.player), new NativeMarkerPorts.NativeText(player.getDisplayName()));
    }
    public Markers.PacketName packetPlayerName(UUID id) {
        var handler = MinecraftClient.getInstance().getNetworkHandler(); var info = handler == null ? null : handler.getPlayerListEntry(id);
        return info == null ? new Markers.PacketName(false, null) : new Markers.PacketName(true, new NativeMarkerPorts.NativeText(info.getDisplayName() == null ? Text.literal(info.getProfile().getName()) : info.getDisplayName()));
    }
    public String legacyContent(String value) { return NativeMarkerPorts.fromLegacy(value).getString(); }
    public String nativeContent(Markers.NativeText value) { return ((NativeMarkerPorts.NativeText) value).value().getString(); }
    public boolean exists(String resource) { return MinecraftClient.getInstance().getResourceManager().getResource(Identifier.of(resource)).isPresent(); }
    public List<MarkerRenderer.SkinInfo> playerInfos() {
        var handler = MinecraftClient.getInstance().getNetworkHandler(); if (handler == null) return List.of();
        return handler.getPlayerList().stream().map(info -> new MarkerRenderer.SkinInfo(info.getProfile().getId(), true, info.getSkinTextures().texture().toString(), null)).toList();
    }
    public boolean worldPlayerShowsHat(UUID id) {
        var world = MinecraftClient.getInstance().world; var player = world == null ? null : world.getPlayerByUuid(id);
        return player != null && player.isPartVisible(PlayerModelPart.HAT);
    }
    static final class Painter implements MarkerRenderer.Painter, AutoCloseable {
        private final PortableDrawContext raster;
        private final DrawContext context;
        private final net.minecraft.client.font.TextRenderer font;
        Painter(DrawContext context) { this.context = context; raster = new PortableDrawContext(context); font = raster.textRenderer(); }
        public void push() { raster.push(); }
        public void pop() { raster.pop(); }
        public void translate(double x, double y, double z) { raster.translate(x, y, z); }
        public void scale(float x, float y, float z) { raster.scale(x, y, z); }
        public void rotate(float angle, float x, float y, float z) { raster.rotate(angle, x, y, z); }
        public void state(MarkerRenderer.State state) { raster.flush(); }
        public float guiScale() { return 1; }
        public float width(Markers.Text value) { return font.getWidth(NativeMarkerPorts.text(value)); }
        public float text(Markers.Text value, float x, float y, int argb, boolean shadow) {
            var text = NativeMarkerPorts.text(value); raster.flush(); push();
            try { translate(x, y, 0); context.drawText(font, text, 0, 0, argb, shadow); raster.flush(); }
            finally { pop(); } return x + font.getWidth(text);
        }
        public void mesh(MarkerRenderer.Pipeline pipeline, List<MarkerRenderer.Vertex> vertices) {
            List<ColorVertex> quads = new ArrayList<>();
            if (pipeline == MarkerRenderer.Pipeline.GUI_QUADS_00746) for (var v : vertices) quads.add(new ColorVertex(v.x(), v.y(), v.z(), v.argb()));
            else for (int i = 0; i + 2 < vertices.size(); i += 3) { for (int n = 0; n < 4; n++) { var v = vertices.get(i + Math.min(n, 2)); quads.add(new ColorVertex(v.x(), v.y(), v.z(), v.argb())); } }
            raster.colorQuad(quads);
            NavigationEvidence.drawn("markers");
        }
        public double textureZ() { return 0; }
        public void texturedQuad(String path, List<MarkerRenderer.TextureVertex> vertices) {
            raster.texturedQuad(path, vertices.stream().map(v -> new TextureVertex(v.x(), v.y(), v.z(), v.u(), v.v(), v.argb())).toList());
        }
        public boolean modernItemPath() { return true; }
        public void item(MarkerMappings.Item item, int x, int y) { raster.item(((NativeMarkerPorts.Item) item).nativeStack(), x, y, false); }
        public void close() { raster.close(); }
    }
}
