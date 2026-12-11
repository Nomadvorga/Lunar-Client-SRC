package dev.renderhud.deobfuscated.communication;

import com.google.gson.JsonObject;
import dev.lunarmodules.modules.radio.Radio;
import dev.lunarmodules.modules.radio.RadioStencil;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableSettings;
import dev.renderhud.menu.NativeModuleSettings;

import java.lang.reflect.Constructor;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Consumer;

/** Real host availability, codec and source painter without a client, network or audio device. */
public final class RadioBridgeSettingsTest {
    private static final String TITLE = "A deliberately long source title that must scroll or be visibly truncated";
    private static final int SONG = 0xff123456, ARTIST = 0xffabcdef, PROGRESS = 0x80123456;
    private static int assertions;

    public static void main(String[] args) throws Exception {
        RadioBridge bridge = new RadioBridge(model());
        try {
            JsonObject defaults = bridge.save();
            var page = page(bridge, defaults);
            var marquee = page.options().stream().filter(option -> option.id().equals("songScrollAnimation")).findFirst().orElseThrow();
            check(marquee.label().contains("unavailable") && !page.enabled(marquee.id()) && !page.canReset(marquee.id()),
                    "the retained source marquee preference is visibly disabled on the host page");
            check(page.description().contains(RadioBridge.MARQUEE_UNAVAILABLE)
                            && bridge.settingUnavailableReason("settings.songScrollAnimation").equals(RadioBridge.MARQUEE_UNAVAILABLE),
                    "both settings routes explain the unavailable host capability and ellipsis fallback");
            boolean rejected = false;
            try { page.update("songScrollAnimation", "false"); } catch (IllegalArgumentException expected) {
                rejected = expected.getMessage().equals(RadioBridge.MARQUEE_UNAVAILABLE);
            }
            check(rejected && bridge.save().equals(defaults), "direct edits of the unavailable option cannot silently persist a dead toggle");
            check(page.enabled("showCoverArt"), "host capability metadata leaves supported source controls editable");
            var anchor = page.options().stream().filter(option -> option.id().equals("hud.anchor")).findFirst().orElseThrow();
            check(anchor.kind() == NativeModuleSettings.Kind.CHOICE
                            && anchor.choices().contains("BOTTOM_CENTER_L"),
                    "the supplemental HUD codec publishes its actual enum domain");

            page.update("showCoverArt", "false");
            page.update("showPlayButton", "false");
            page.update("showDuration", "false");
            page.update("colors.songNameTextColor", String.format("%08X", SONG));
            page.update("colors.artistNameTextColor", String.format("%08X", ARTIST));
            page.update("colors.radioProgressBarColor", String.format("%08X", PROGRESS));
            bridge.stations.add(new LocalRadioConnection.Station("Saved station", "user.wav"));
            bridge.model.onTrack(new Radio.Track(TITLE, List.of("Artist"), "", -1));
            bridge.model.onProgress(new Radio.Progress(200, 40));
            JsonObject saved = bridge.save();
            JsonObject contrasting = saved.deepCopy();
            contrasting.getAsJsonObject("settings").addProperty("songScrollAnimation", false);
            contrasting.getAsJsonObject("colors").addProperty("songNameTextColor", 0xffedcba9);
            contrasting.getAsJsonObject("colors").addProperty("artistNameTextColor", 0xff543210);
            contrasting.getAsJsonObject("colors").addProperty("radioProgressBarColor", 0xffeeddcc);
            contrasting.getAsJsonArray("stations").get(0).getAsJsonObject().addProperty("name", "Contrasting station");
            bridge.load(contrasting);
            RecordingCanvas contrast = new RecordingCanvas();
            bridge.paintHost(contrast.canvas, frame(1000));
            check(contrast.draws.getFirst().color() == 0xffedcba9 && contrast.draws.get(1).color() == 0xff543210
                            && contrast.fills.contains(0xffeeddcc) && !bridge.model.settings.songScrollAnimation,
                    "contrasting reload reaches the actual song, artist and progress painter owners");

            bridge.load(saved);
            check(bridge.save().equals(saved) && bridge.stations.getFirst().name().equals("Saved station"),
                    "save -> contrasting load -> saved load restores preferences, colors and station configuration");
            RecordingCanvas host = new RecordingCanvas();
            bridge.paintHost(host.canvas, frame(1000));
            Radio.Render rendered = bridge.paintHost(host.canvas, frame(4501));
            check(rendered.scroll() == 0 && host.draws.getFirst().value().endsWith("...")
                            && !host.draws.getFirst().value().equals(TITLE) && host.backend.masks == 0,
                    "the native host uses source ellipsis without attempting an unavailable stencil pipeline");
            check(host.draws.getFirst().color() == SONG && host.draws.get(1).color() == ARTIST && host.fills.contains(PROGRESS),
                    "saved colors reach all three real renderer owners after a contrasting state");
            check(bridge.model.settings.songScrollAnimation && bridge.save().getAsJsonObject("settings").get("songScrollAnimation").getAsBoolean(),
                    "host fallback preserves the imported owner's saved marquee preference");
            long streams = bridge.local.startedStreams();
            bridge.model.settings.volume = 17;
            bridge.model.settings.muteRadio = true;
            bridge.load(saved);
            check(bridge.model.settings.volume == saved.getAsJsonObject("settings").get("volume").getAsInt()
                            && bridge.model.settings.muteRadio == saved.getAsJsonObject("settings").get("muteRadio").getAsBoolean()
                            && bridge.local.startedStreams() == streams,
                    "the standalone host restores saved audio preferences without starting playback");

            RecordingCanvas source = new RecordingCanvas();
            bridge.model.render(source.canvas, frame(1000));
            Radio.Render scrolling = bridge.model.render(source.canvas, frame(4501));
            check(scrolling.scroll() > 0 && source.draws.getFirst().value().equals(TITLE)
                            && source.backend.masks == 2 && source.backend.composites == 2,
                    "the imported source still supports its full marquee when a stencil backend is supplied");
            Radio.Canvas failing = (Radio.Canvas) Proxy.newProxyInstance(Radio.Canvas.class.getClassLoader(), new Class<?>[]{Radio.Canvas.class},
                    (proxy, method, values) -> { throw new IllegalStateException("painter failure"); });
            boolean failed = false;
            bridge.model.onProgress(new Radio.Progress(0, 0));
            try { bridge.paintHost(failing, frame(5000)); } catch (IllegalStateException expected) { failed = true; }
            check(failed && bridge.model.settings.songScrollAnimation && bridge.model.settings.showProgress,
                    "failed host painting restores source preferences, including unknown-duration progress");
            bridge.load(defaults);
            check(bridge.model.settings.songNameTextColor.at(0) == -1 && bridge.model.settings.artistNameTextColor.at(0) == -1
                            && bridge.model.settings.radioProgressBarColor.at(0) == 0xff4f94fc && bridge.stations.isEmpty(),
                    "default codec reload restores painter colors and station defaults");
        } finally { bridge.close(); }
        System.out.println("RadioBridgeSettingsTest: " + assertions + " assertions passed");
    }

    private static Radio model() {
        Radio.Images images = (Radio.Images) Proxy.newProxyInstance(Radio.Images.class.getClassLoader(), new Class<?>[]{Radio.Images.class},
                (proxy, method, args) -> { throw new AssertionError("No image service should be used: " + method.getName()); });
        return new Radio(Optional::empty, new Radio.Hooks() {
            public void submit(Runnable task) { task.run(); }
            public UUID localPlayerId() { return null; }
            public Map<UUID, Radio.PlayerState> playerStates() { return Map.of(); }
            public void notification(boolean error, String key, Object... arguments) { }
        }, images, UUID::randomUUID, () -> 0);
    }

    private static Radio.Frame frame(long time) { return new Radio.Frame(800, 600, 9, time, time, 1, 1, -1, -1); }

    private record Draw(String value, int color) { }
    private static final class RecordingCanvas {
        final List<Draw> draws = new ArrayList<>();
        final List<Integer> fills = new ArrayList<>();
        final StencilBackend backend = new StencilBackend();
        final Radio.Canvas canvas = (Radio.Canvas) Proxy.newProxyInstance(Radio.Canvas.class.getClassLoader(), new Class<?>[]{Radio.Canvas.class},
                (proxy, method, args) -> {
                    if (method.getName().equals("width")) return args[1] == null ? 0f : ((String) args[1]).length() * 6f;
                    if (method.getName().equals("trim")) {
                        String value = (String) args[1];
                        return value.substring(0, Math.max(0, Math.min(value.length(), (int) ((Float) args[2] / 6f))));
                    }
                    if (method.getName().equals("draw")) {
                        draws.add(new Draw((String) args[1], (Integer) args[4]));
                        return (Float) args[2] + ((String) args[1]).length() * 6f;
                    }
                    if (method.getName().equals("fill")) fills.add((Integer) args[4]);
                    if (method.getName().equals("stencilBackend")) return backend;
                    if (method.getReturnType() == float.class) return 0f;
                    return null;
                });
    }

    private static final class StencilBackend implements RadioStencil.Backend {
        int masks, composites;
        public boolean flushRequired() { return false; }
        public void flush() { }
        public int mainTargetWidth() { return 800; }
        public int mainTargetHeight() { return 600; }
        public RadioStencil.Target createTarget(int width, int height, boolean depth) { return new RadioStencil.Target() { }; }
        public void deleteTarget(RadioStencil.Target target) { }
        public RadioStencil.Texture registerTexture(String resource) { return new RadioStencil.Texture() { }; }
        public void bindColorTexture(RadioStencil.Texture texture, RadioStencil.Target target, boolean value) { }
        public void overrideTarget(RadioStencil.Target target, boolean first, boolean second) { }
        public boolean maskUsesPositionColorShader() { return false; }
        public boolean compositeUsesViewOffsetLayering() { return false; }
        public void maskTriangles(RadioStencil.Pipeline pipeline, List<RadioStencil.Vertex> vertices) { masks++; }
        public void compositeQuad(RadioStencil.Pipeline pipeline, String texture, List<RadioStencil.Vertex> vertices) { composites++; }
    }

    private static NativeModuleSettings.Page page(RadioBridge bridge, JsonObject defaults) throws Exception {
        Class<?> type = Class.forName("dev.renderhud.deobfuscated.settings.RecoveredModuleSettingsPages$PortablePage");
        Constructor<?> constructor = type.getDeclaredConstructor(ModuleBridge.class, JsonObject.class, List.class, Consumer.class);
        constructor.setAccessible(true);
        return (NativeModuleSettings.Page) constructor.newInstance(bridge, defaults, PortableSettings.options(bridge.settings()),
                (Consumer<ModuleBridge>) ModuleBridge::changed);
    }

    private static void check(boolean condition, String message) {
        assertions++;
        if (!condition) throw new AssertionError(message);
    }
}
