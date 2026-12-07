package dev.renderhud.deobfuscated.communication;

import com.google.gson.JsonObject;
import dev.lunarmodules.modules.audiosubtitles.AudioSubtitles;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableSettings;
import dev.renderhud.deobfuscated.editor.PortableHudEditor;
import dev.renderhud.inventorypack.render.PortableDrawContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;
import java.util.List;

final class AudioSubtitlesBridge implements ModuleBridge {
    final AudioSubtitles model = new AudioSubtitles();
    private boolean pendingNativeWarning;
    record NativeSubtitleText(Text value) implements AudioSubtitles.Text {}
    public String id() { return "audio-subtitles"; }
    public String sourceId() { return AudioSubtitles.ID; }
    public Object settings() { return model.settings; }
    public boolean enabled() { return model.enabled(); }
    public void changed() {
        model.settings.scale = Math.max(.1f, model.settings.scale);
        model.settings.borderThickness = Math.clamp(model.settings.borderThickness, AudioSubtitles.Settings.MIN_BORDER_THICKNESS, AudioSubtitles.Settings.MAX_BORDER_THICKNESS);
    }
    public void enabled(boolean value) {
        var options = CommunicationModules.CLIENT.options;
        pendingNativeWarning = value && options == null;
        model.setEnabled(value, options == null || options.getShowSubtitles().getValue(),
                key -> CommunicationModules.message("Enable vanilla subtitles in Accessibility Settings"));
    }
    public void tick(MinecraftClient client) {
        if (!pendingNativeWarning || client.options == null || client.player == null) return;
        pendingNativeWarning = false;
        if (enabled() && !client.options.getShowSubtitles().getValue())
            CommunicationModules.message("Enable vanilla subtitles in Accessibility Settings");
    }
    public JsonObject save() { var data = PortableSettings.save(settings()); data.addProperty("enabled", enabled()); return data; }
    public void load(JsonObject data) { PortableSettings.load(settings(), data); enabled(data.has("enabled") && data.get("enabled").getAsBoolean()); }
    public String limitations() { return "Uses native audible entries, expiry, nearest sound and listener vectors. Vanilla subtitles must be enabled. Lunar version support gate is mapped to this native version."; }
    static AudioSubtitles.Vec3 vector(Vec3d v) { return new AudioSubtitles.Vec3(v.x, v.y, v.z); }
    static Vec3d vector(AudioSubtitles.Vec3 v) { return new Vec3d(v.x(), v.y(), v.z()); }
    void capture(List<AudioSubtitles.Subtitle> list, int width) {
        var listener = CommunicationModules.CLIENT.getSoundManager().getListenerTransform();
        model.capture(list, width, vector(listener.position()), vector(listener.forward()), vector(listener.right()));
        CommunicationEvidence.subtitleCapture(list);
    }
    public void render(MinecraftClient c, DrawContext draw, RenderTickCounter counter) {
        if (c.world == null || c.options.hudHidden) return;
        paint(c, draw, false);
    }
    @Override public PortableHudEditor hudEditor() {
        var settings = model.settings;
        var binding = PortableHudEditor.binding(
                () -> new PortableHudEditor.State(settings.anchor, settings.x, settings.y, settings.scale, enabled()),
                (anchor, x, y) -> { settings.anchor = anchor; settings.x = x; settings.y = y; },
                value -> settings.scale = value, this::enabled);
        return (client, draw, counter) -> {
            if (client.world == null || client.player == null || client.options.hudHidden) return List.of();
            var layout = paint(client, draw, true);
            return layout == null || !layout.visible() ? List.of()
                    : PortableHudEditor.painted("hud", new dev.lunarmodules.core.HudPlacement(
                            layout.placement().x(), layout.placement().y(), settings.scale, layout.width(), layout.height()), binding);
        };
    }
    private AudioSubtitles.Layout paint(MinecraftClient c, DrawContext draw, boolean preview) {
        try (Painter painter = new Painter(draw)) {
            var layout = model.render(painter, new AudioSubtitles.Frame(true, c.options.getShowSubtitles().getValue(), preview,
                    c.options.getNotificationDisplayTime().getValue(), 21, draw.getScaledWindowWidth(), draw.getScaledWindowHeight(), true,
                    new AudioSubtitles.NativeVectors() {
                        public AudioSubtitles.Vec3 normalize(AudioSubtitles.Vec3 v) { return vector(vector(v).normalize()); }
                        public double dot(AudioSubtitles.Vec3 a, AudioSubtitles.Vec3 b) { return vector(a).dotProduct(vector(b)); }
                    }));
            if (!preview) CommunicationEvidence.subtitleRender(layout);
            return layout;
        }
    }
    public void disconnected() { enabled(enabled()); }
    static final class Painter extends PortableDrawContext implements AudioSubtitles.Painter {
        Painter(DrawContext draw) { super(draw); }
        public void triangles(List<AudioSubtitles.Vertex> vertices) {
            // The GUI layer consumes quads; a repeated final vertex emits each source triangle exactly.
            var quads = new java.util.ArrayList<ColorVertex>();
            for (int i = 0; i < vertices.size(); i += 3) {
                for (int j : new int[]{0, 1, 2, 2}) { var v = vertices.get(i+j); quads.add(new ColorVertex(v.x(), v.y(), v.z(), v.argb())); }
            }
            colorQuad(quads);
        }
        private Text nativeText(AudioSubtitles.Text text) { return text instanceof NativeSubtitleText t ? t.value() : Text.literal(((AudioSubtitles.Literal)text).value()); }
        public float width(AudioSubtitles.Text text) { return font.getWidth(nativeText(text)); }
        public float text(AudioSubtitles.Text text, float x, float y, int color, boolean shadow) {
            flush(); push(); try { translate(x,y,0); context.drawText(font, nativeText(text), 0, 0, color, shadow); flush(); return x + width(text); } finally { pop(); }
        }
    }
}
