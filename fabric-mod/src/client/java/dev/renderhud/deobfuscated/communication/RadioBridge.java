package dev.renderhud.deobfuscated.communication;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import dev.lunarmodules.core.HudColor;
import dev.lunarmodules.modules.radio.Radio;
import dev.lunarmodules.modules.radio.RadioStencil;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableSettings;
import dev.renderhud.inventorypack.render.PortableDrawContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.function.Supplier;

/** Recovered Radio orchestration, explicit local playback, and optional original typed services. */
final class RadioBridge implements ModuleBridge {
    static final String MARQUEE_UNAVAILABLE = "Host marquee unavailable; titles use ellipsis.";
    public static final class Colors {
        public int songNameTextColor = -1, artistNameTextColor = -1, radioProgressBarColor = 0xff4f94fc;
    }
    private final Colors colors = new Colors();
    final List<LocalRadioConnection.Station> stations = new ArrayList<>();
    final LocalRadioConnection local = new LocalRadioConnection(() -> CommunicationModules.CLIENT.setScreen(screen(CommunicationModules.CLIENT.currentScreen)), this::next);
    private Supplier<Optional<Radio.Connection>> provider = Optional::empty;
    private Radio.Connection attached;
    private final Map<UUID, Radio.PlayerState> playerStates = new HashMap<>();
    private final Radio.Images localImages = new LocalImages();
    private Radio.Images images = localImages;
    private int selected;
    private boolean nextPending;
    Radio.Render lastRender;
    final Radio model;

    RadioBridge() { this(null); attach(); }
    // A supplied portable owner also allows codec/host-painter checks without a client or audio device.
    RadioBridge(Radio owner) {
        model = owner != null ? owner : new Radio(this::connection, new Radio.Hooks() {
            public void submit(Runnable task) { CommunicationModules.CLIENT.execute(task); }
            public UUID localPlayerId() { var player = CommunicationModules.CLIENT.player; return player == null ? null : player.getUuid(); }
            public Map<UUID, Radio.PlayerState> playerStates() { return playerStates; }
            public void notification(boolean error, String key, Object... arguments) { CommunicationModules.message(key + (arguments.length == 0 ? "" : " " + Arrays.toString(arguments))); }
        }, new Radio.Images() {
            public void createCacheDirectory(String path) throws java.io.IOException { images.createCacheDirectory(path); }
            public void reportDirectoryFailure(java.io.IOException error, String context) { images.reportDirectoryFailure(error, context); }
            public Radio.DownloadTexture createDownloadedTexture(Radio.ImageRequest request) throws Exception { return images.createDownloadedTexture(request); }
            public void setMimeType(Radio.DownloadTexture texture, String mime) { images.setMimeType(texture, mime); }
            public void loadTexture(String resource, Radio.DownloadTexture texture) { images.loadTexture(resource, texture); }
            public void delete(String resource) { images.delete(resource); }
        }, UUID::randomUUID, System::nanoTime);
    }

    public String id() { return "radio"; }
    public String sourceId() { return Radio.ID; }
    public Object settings() { return model.settings; }
    public boolean enabled() { return model.hud.enabled; }
    public void enabled(boolean value) { model.hud.enabled = value; if (!value) { nextPending = false; local.stop(); } }
    public String settingUnavailableReason(String path) {
        return path.equals("songScrollAnimation") || path.equals("settings.songScrollAnimation") ? MARQUEE_UNAVAILABLE : "";
    }
    public String limitations() { return "MISMATCH retained. Recovered Radio controls/polling/painter with explicit local JDK audio stations. STYNGR catalog/RPC/auth, player-state publication, remote covers, Roboto font metrics and original offscreen marquee pipeline remain external. PCM/WAV supported by installed JDK codecs; MP3/AAC/OGG/HLS are not guaranteed. Never auto-connects."; }
    private Optional<Radio.Connection> connection() {
        return CommunicationModules.networkSuppressed() ? Optional.of(local) : provider.get().or(() -> Optional.of(local));
    }
    void services(Supplier<Optional<Radio.Connection>> provider, Radio.Images images) {
        local.stop(); model.close(); this.provider = Objects.requireNonNull(provider);
        this.images = Objects.requireNonNull(images); attached = null; attach();
    }
    private void attach() {
        var current = connection().orElse(null);
        if (current != null && current != attached) {
            attached = current;
            current.listen(track -> receive(current, () -> model.onTrack(track)),
                    controls -> receive(current, () -> model.onControls(controls)),
                    progress -> receive(current, () -> model.onProgress(progress)));
            current.fetchState(state -> receive(current, () -> {
                model.onTrack(state.track()); model.onControls(state.controls()); model.onProgress(state.progress());
            }));
        }
    }
    private void receive(Radio.Connection owner, Runnable event) {
        CommunicationModules.CLIENT.execute(() -> { if (attached == owner) event.run(); });
    }
    public void changed() {
        int volume = Math.clamp(model.settings.volume, 0, 100); boolean muted = model.settings.muteRadio;
        model.setVolume(volume); model.setMuted(muted);
        if (!enabled()) { nextPending = false; local.stop(); }
        model.hud.scale = Math.max(.1f, model.hud.scale);
        model.backgroundSizeChanged(model.hud.backgroundWidth, model.hud.backgroundHeight);
        applyColors();
    }
    private void applyColors() {
        model.settings.songNameTextColor = HudColor.constant(colors.songNameTextColor);
        model.settings.artistNameTextColor = HudColor.constant(colors.artistNameTextColor);
        model.settings.radioProgressBarColor = HudColor.constant(colors.radioProgressBarColor);
    }
    public JsonObject save() {
        var data = new JsonObject(); data.add("settings", PortableSettings.save(model.settings));
        data.add("hud", PortableSettings.save(model.hud));
        JsonArray savedStations = new JsonArray();
        for (var station : stations) {
            JsonObject saved = new JsonObject();
            saved.addProperty("name", station.name()); saved.addProperty("source", station.source());
            savedStations.add(saved);
        }
        data.add("stations", savedStations);
        data.add("colors", PortableSettings.save(colors));
        return data;
    }
    public void load(JsonObject data) {
        if (data.has("settings")) {
            PortableSettings.load(model.settings, data.getAsJsonObject("settings"));
            model.settings.volume = Math.clamp(model.settings.volume, 0, 100);
        }
        if (data.has("hud")) PortableSettings.load(model.hud, data.getAsJsonObject("hud"));
        if (data.has("colors")) PortableSettings.load(colors, data.getAsJsonObject("colors"));
        applyColors();
        stations.clear();
        if (data.has("stations")) for (var value : data.getAsJsonArray("stations")) {
            var station = value.getAsJsonObject();
            if (station.has("name") && station.has("source")) stations.add(new LocalRadioConnection.Station(station.get("name").getAsString(), station.get("source").getAsString()));
        }
        model.backgroundSizeChanged(model.hud.backgroundWidth, model.hud.backgroundHeight);
        // The standalone host restores its local preferences without dispatching playback commands.
        // The imported service owner's empty loadAudioSettings implementation remains unchanged.
        if (!enabled()) { nextPending = false; local.stop(); }
    }
    public void tick(MinecraftClient client) {
        if (!enabled()) return; attach(); model.tick(Util::getMeasuringTimeMs); model.cleanUpExpiredCovers();
        if (nextPending) {
            nextPending = false;
            if (!stations.isEmpty()) { selected = (selected + 1) % stations.size(); playSelected(); }
        }
    }
    void key(String key) {
        if (!enabled() || CommunicationModules.CLIENT.currentScreen != null || CommunicationModules.CLIENT.getOverlay() != null) return;
        if (key.equals(model.settings.playPauseKeybind)) model.playPauseKey();
        if (key.equals(model.settings.skipTrackKeybind)) model.skipKey();
        if (key.equals(model.settings.muteSongKeybind)) model.muteKey();
        if (key.equals(model.settings.openStationListKeybind)) model.stationKey();
    }
    boolean click(int button, boolean down) {
        return enabled() && lastRender != null && CommunicationModules.CLIENT.currentScreen == null
                && model.click(button, down, (float)CommunicationModules.CLIENT.mouse.getX(), (float)CommunicationModules.CLIENT.mouse.getY(), (float)CommunicationModules.CLIENT.getWindow().getScaleFactor());
    }
    private void next() { nextPending = true; } // Source skip reads the current track after send returns.
    void playSelected() {
        if (!enabled()) { CommunicationModules.message("Enable Radio before playback"); return; }
        if (stations.isEmpty()) { CommunicationModules.message("Add an explicit station file or URL first"); return; }
        if (!CommunicationModules.networkSuppressed() && provider.get().isPresent()) { CommunicationModules.message("External Radio service owns station selection"); return; }
        local.play(stations.get(Math.floorMod(selected, stations.size())));
    }
    public void disconnected() { nextPending = false; local.stop(); playerStates.clear(); }
    public void render(MinecraftClient client, DrawContext draw, RenderTickCounter counter) {
        lastRender = null;
        if (!enabled() || client.world == null || client.options.hudHidden) return;
        try (var canvas = new Painter(draw)) {
            lastRender = paintHost(canvas, new Radio.Frame(draw.getScaledWindowWidth(), draw.getScaledWindowHeight(), client.textRenderer.fontHeight,
                    Util.getMeasuringTimeMs(), System.currentTimeMillis(), (float)client.getWindow().getScaleFactor(), 1,
                    (float)client.mouse.getX(), (float)client.mouse.getY()));
        }
    }
    Radio.Render paintHost(Radio.Canvas canvas, Radio.Frame frame) {
        // The imported owner retains its full marquee/stencil capability and preference.
        // This host has no compositor, so both settings surfaces disable the option with
        // MARQUEE_UNAVAILABLE. Use source truncation without overwriting the saved preference.
        boolean scrolling = model.settings.songScrollAnimation, progress = model.settings.showProgress;
        model.settings.songScrollAnimation = false;
        if (model.progress() != null && model.progress().duration() <= 0) model.settings.showProgress = false;
        try { return model.render(canvas, frame); }
        finally { model.settings.songScrollAnimation = scrolling; model.settings.showProgress = progress; }
    }
    public List<ModuleBridge.Action> actions() { return List.of(new ModuleBridge.Action("Radio stations / playback", () -> CommunicationModules.CLIENT.setScreen(screen(CommunicationModules.CLIENT.currentScreen)))); }
    Screen screen(Screen parent) {
        return new CommunicationScreen(parent, "Radio stations") {
            String lastStatus = local.status();
            protected void init() {
                begin(); notice = local.status(); lastStatus = notice;
                button("Module: " + enabled(), () -> { enabled(!enabled()); CommunicationModules.persist(RadioBridge.this); clearAndInit(); });
                button("Display and key settings", () -> client.setScreen(new SettingsPage(this, RadioBridge.this, model.settings, RadioBridge.this::changed)));
                button("HUD placement", () -> client.setScreen(new SettingsPage(this, RadioBridge.this, model.hud, RadioBridge.this::changed)));
                button("Text and progress colors (ARGB)", () -> client.setScreen(new SettingsPage(this, RadioBridge.this, colors, RadioBridge.this::applyColors)));
                button("Playback bindings", () -> client.setScreen(bindings(this)));
                if (!stations.isEmpty()) {
                    selected = Math.floorMod(selected, stations.size());
                    button("Station: " + stations.get(selected).name() + " · next", () -> { selected++; clearAndInit(); });
                    button("Play selected (opens file or URL)", RadioBridge.this::playSelected);
                    button("Remove selected station", () -> { local.stop(); stations.remove(selected); CommunicationModules.persist(RadioBridge.this); clearAndInit(); });
                }
                var name = field("Station name", ""); var source = field("Local file path or HTTP(S) stream URL", "");
                button("Save station (no connection)", () -> {
                    if (name.getText().isBlank() || source.getText().isBlank()) { notice = "Supply both name and source"; return; }
                    stations.add(new LocalRadioConnection.Station(name.getText(), source.getText())); CommunicationModules.persist(RadioBridge.this); clearAndInit();
                });
                button("Play / pause current", model::playPauseKey); button("Mute / unmute", model::muteKey);
                button("Skip current / next station", model::skipKey);
                button("Stop local playback", local::stop); button("Original STYNGR service status", () -> client.setScreen(unavailable(this))); done();
            }
            public void render(DrawContext draw, int x, int y, float delta) {
                String status = local.status(); if (!status.equals(lastStatus)) { lastStatus = status; notice = status; }
                super.render(draw, x, y, delta);
            }
        };
    }
    private Screen bindings(Screen parent) {
        return new CommunicationScreen(parent, "Radio bindings") {
            protected void init() {
                begin();
                button("Play / pause: " + model.settings.playPauseKeybind, () -> client.setScreen(new BindingScreen(this, RadioBridge.this, b -> model.settings.playPauseKeybind = b.value())));
                button("Next station: " + model.settings.skipTrackKeybind, () -> client.setScreen(new BindingScreen(this, RadioBridge.this, b -> model.settings.skipTrackKeybind = b.value())));
                button("Mute: " + model.settings.muteSongKeybind, () -> client.setScreen(new BindingScreen(this, RadioBridge.this, b -> model.settings.muteSongKeybind = b.value())));
                button("Station list: " + model.settings.openStationListKeybind, () -> client.setScreen(new BindingScreen(this, RadioBridge.this, b -> model.settings.openStationListKeybind = b.value())));
                done();
            }
        };
    }
    static Screen unavailable(Screen parent) {
        return new CommunicationScreen(parent, "STYNGR unavailable") {
            protected void init() { begin(); notice = "STYNGR RPC/catalog/auth and original native image/stencil services are absent. Local stations use the JDK backend. MISMATCH remains."; done(); }
        };
    }
    void close() { local.close(); model.close(); model.stencil.close(); }

    private static final class LocalImages implements Radio.Images {
        private record Texture(NativeImage image) implements Radio.DownloadTexture {}
        public void createCacheDirectory(String relative) throws java.io.IOException { Files.createDirectories(CommunicationModules.directory().resolve(relative)); }
        public void reportDirectoryFailure(java.io.IOException error, String context) { CommunicationModules.LOG.warn(context, error); }
        public Radio.DownloadTexture createDownloadedTexture(Radio.ImageRequest request) throws Exception {
            if (request.url().isEmpty()) {
                try (var input = CommunicationModules.CLIENT.getResourceManager().getResourceOrThrow(Identifier.of(Radio.MISSING)).getInputStream()) { return new Texture(NativeImage.read(input)); }
            }
            if (!request.url().startsWith("file:")) throw new UnsupportedOperationException("Remote Radio cover service is not installed");
            try (var input = Files.newInputStream(Path.of(java.net.URI.create(request.url())))) { return new Texture(NativeImage.read(input)); }
        }
        public void setMimeType(Radio.DownloadTexture texture, String mime) { if (!mime.equals("image/png")) throw new IllegalArgumentException("PNG covers only"); }
        public void loadTexture(String resource, Radio.DownloadTexture texture) {
            var nativeTexture = new NativeImageBackedTexture(((Texture)texture).image());
            CommunicationModules.CLIENT.getTextureManager().registerTexture(Identifier.of(resource), nativeTexture); nativeTexture.upload();
        }
        public void delete(String resource) { CommunicationModules.CLIENT.getTextureManager().destroyTexture(Identifier.of(resource)); }
    }
    private static final class Painter extends PortableDrawContext implements Radio.Canvas {
        Painter(DrawContext draw) { super(draw); }
        private float scale(Radio.Font face) { return switch (face) { case ROBOTO_MEDIUM_10 -> .55f; case ROBOTO_LIGHT_16, ROBOTO_BOLD_16 -> .89f; default -> 1; }; }
        private Text text(Radio.Font face, String value) { return Text.literal(value).styled(s -> s.withBold(face == Radio.Font.ROBOTO_BOLD_16 || face == Radio.Font.ROBOTO_BOLD_18)); }
        public float width(Radio.Font face, String value) { return value == null ? 0 : font.getWidth(text(face, value)) * scale(face); }
        public String trim(Radio.Font face, String value, float available) {
            int end = value.length(); while (end > 0 && width(face, value.substring(0, end)) > available) end--; return value.substring(0, end);
        }
        public float draw(Radio.Font face, String value, float x, float y, int color, boolean shadow) {
            if (value == null) return x;
            push(); try { translate(x, y, 0); scale(scale(face), scale(face), 1); context.drawText(font, text(face, value), 0, 0, color, shadow); flush(); }
            finally { pop(); } return x + width(face, value);
        }
        public RadioStencil.Backend stencilBackend() { throw new UnsupportedOperationException("Original offscreen Radio marquee compositor is unavailable; adapter uses source truncation"); }
    }
}
