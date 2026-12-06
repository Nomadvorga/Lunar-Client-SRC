package dev.lunarmodules.modules.damagetint;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Properties;
import java.util.function.LongSupplier;

/** Tick-driven health cache, heartbeat cadence and source vignette geometry. */
public final class DamageTint implements AutoCloseable {
    public static final String ID = "DAMAGE_TINT";
    public static final String VIGNETTE = "textures/misc/vignette.png";
    public static final String HEARTBEAT = "lunar:sound/heartbeat.ogg";
    public record Player(float health, float maxHealth, boolean creative, boolean spectator) {
        public boolean exempt() { return creative || spectator; }
    }
    /** Source f_10557/f_10558 are static: share this holder across recreated subscribers. */
    public static final class State {
        private float healthFraction = 1.0f;
        private int heartbeatCountdown;
        public float healthFraction() { return healthFraction; }
        public int heartbeatCountdown() { return heartbeatCountdown; }
    }
    public static final class Settings {
        public ColorOption vignetteColor = new ColorOption(-65536);
        public float vignetteIntensity = 1.0f;
        public int showVignetteBelow = 100;
        public boolean heartbeatAudio;
        public float heartbeatAudioVolume = 1.0f;
        public void validate() {
            Objects.requireNonNull(vignetteColor);
            range(vignetteIntensity, "vignetteIntensity"); range(heartbeatAudioVolume, "heartbeatAudioVolume");
            if (showVignetteBelow < 0 || showVignetteBelow > 100) throw new IllegalArgumentException("showVignetteBelow: 0..100");
        }
    }
    public record Vertex(float x, float y, float z, float u, float v, int argb) {}
    /** Explicit recovered C_00372.f_00808 / C_00371.m_01346 specification. */
    public record Pipeline(String sourceField, String vertexShader, String fragmentShader,
                           String sampler, String topology, String vertexFormat,
                           int sourceRgb, int destRgb, int sourceAlpha, int destAlpha,
                           boolean depthWrite, String depthSetter, String submitMode,
                           List<String> uniforms) {}
    public static final Pipeline PIPELINE = new Pipeline("C_00372.f_00808", "core/position_tex_color", "core/position_tex_color",
            "Sampler0", "QUADS", "C_00353.f_00687", 0, 769, 0, 769, false, "m_01322(null)", "BATCHED",
            List.of("ModelViewMat:MATRIX4X4", "ProjMat:MATRIX4X4", "ColorModulator:VEC4"));
    /** m_01283 pipeline,name,bufferSize,b1,b2,b3 plus m_01288 texture-state flags. */
    public record RenderType(String name, int bufferSize, boolean argument1, boolean argument2, boolean argument3,
                             boolean textureM01292, boolean textureM01293, boolean textureM01294) {}
    public static final RenderType VIGNETTE_RENDER_TYPE = new RenderType("vignette", 256, false, false, false, false, false, false);
    public record Blit(Pipeline pipeline, String texture, int x, int y, float u, float v,
                       int width, int height, int textureWidth, int textureHeight, int argb) {}
    public record Dimensions(int width, int height) {}
    public interface RenderBackend {
        void drawQuad(Pipeline pipeline, RenderType renderType, String texture, List<Vertex> vertices);
        void blitV1216(Blit payload);
    }
    @FunctionalInterface public interface SoundBackend {
        void playSound(String resource, boolean repeat, float volume);
    }
    public record Frame(Player player, boolean worldPresent, int sourceMcVersion,
                        int eventWidth, int eventHeight, Dimensions nativeGuiDimensions,
                        float scaledWidth, float scaledHeight, LongSupplier sourceNanos) {}
    private final State state;
    private Settings settings = new Settings();
    private boolean enabled;
    public DamageTint(State state) { this.state = Objects.requireNonNull(state); }
    public State state() { return state; }
    public Settings settings() { return settings; }
    public boolean enabled() { return enabled; }
    public void setEnabled(boolean value) { enabled = value; }

    /** C_04508 subscription. Ratio updates even for creative/spectator, paused or muted players. */
    public boolean onTick(Player player, boolean paused, SoundBackend sound) {
        if (!enabled || player == null) return false;
        settings.validate();
        float health = player.health();
        state.healthFraction = health / player.maxHealth();
        if (player.exempt() || !settings.heartbeatAudio || paused) return false;
        if (state.heartbeatCountdown <= 0) {
            state.heartbeatCountdown = (int) (17.0f + health * 3.0f);
            if (state.healthFraction == 0.0f || state.healthFraction > .5f) return false;
            if (state.healthFraction >= settings.showVignetteBelow / 100.0f) return false;
            Objects.requireNonNull(sound, "C_00488.bridge$getSoundHandler required")
                    .playSound(HEARTBEAT, false, settings.heartbeatAudioVolume);
            return true;
        }
        state.heartbeatCountdown--;
        return false;
    }
    /** Cached tick ratio is intentional; render does not recompute current player health. */
    public boolean render(Frame frame, RenderBackend backend) {
        if (!enabled || frame.player == null || !frame.worldPresent || frame.player.exempt() || state.healthFraction == 0.0f) return false;
        settings.validate();
        float threshold = settings.showVignetteBelow / 100.0f;
        if (state.healthFraction >= threshold) return false;
        float strength = 1.0f - state.healthFraction / threshold;
        strength *= settings.vignetteIntensity;
        strength = strength < 0.0f ? 0.0f : (strength > 1.0f ? 1.0f : strength);
        int chosen = settings.vignetteColor.at(0, frame.scaledWidth, frame.scaledHeight, frame.sourceNanos) & 0xFFFFFF;
        int tint = ~multiplyRgb(chosen, strength);
        Objects.requireNonNull(backend, "C_00424/C_00516 backend required");
        if (frame.sourceMcVersion >= 30) {
            Dimensions gui = frame.nativeGuiDimensions;
            if (gui == null) throw new NoSuchElementException("C_00516 GUI context absent (source orElseThrow)");
            backend.blitV1216(new Blit(PIPELINE, VIGNETTE, 0, 0, 0.0f, 0.0f,
                    gui.width, gui.height, gui.width, gui.height, tint));
        } else {
            float width = frame.eventWidth, height = frame.eventHeight;
            // m_09556 multiplies by reciprocals: width*(1/width) must not be replaced by literal 1.
            float reciprocalWidth = 1.0f / width, reciprocalHeight = 1.0f / height;
            float u0 = 0.0f * reciprocalWidth, v0 = 0.0f * reciprocalHeight;
            float u1 = (0.0f + width) * reciprocalWidth, v1 = (0.0f + height) * reciprocalHeight;
            backend.drawQuad(PIPELINE, VIGNETTE_RENDER_TYPE, VIGNETTE, List.of(
                    new Vertex(0, 0.0f + height, 0, u0, v1, tint),
                    new Vertex(0.0f + width, 0.0f + height, 0, u1, v1, tint),
                    new Vertex(0.0f + width, 0, 0, u1, v0, tint),
                    new Vertex(0, 0, 0, u0, v0, tint)));
        }
        return true;
    }
    /** C_04929.m_26624: three truncating channel products, including source NaN behavior. */
    public static int multiplyRgb(int color, float value) {
        if (value >= 1.0f) return color;
        if (value <= 0.0f) return color & 0xFF000000;
        int red = (int) ((color >> 16 & 255) * value);
        int green = (int) ((color >> 8 & 255) * value);
        int blue = (int) ((color & 255) * value);
        return color & 0xFF000000 | red << 16 | green << 8 | blue;
    }
    /** Resets settings/enablement, not the two source static counters. */
    public void resetOptions() { settings = new Settings(); enabled = false; }
    public Properties save() {
        settings.validate(); Properties p = new Properties(); put(p, "enabled", enabled);
        settings.vignetteColor.save(p, "vignetteColor"); put(p, "vignetteIntensity", settings.vignetteIntensity);
        put(p, "showVignetteBelow", settings.showVignetteBelow); put(p, "heartbeatAudio", settings.heartbeatAudio);
        put(p, "heartbeatAudioVolume", settings.heartbeatAudioVolume); return p;
    }
    public void load(Properties p) {
        enabled = Boolean.parseBoolean(p.getProperty("enabled", Boolean.toString(enabled)));
        settings.vignetteColor = ColorOption.load(p, "vignetteColor", settings.vignetteColor);
        settings.vignetteIntensity = Float.parseFloat(p.getProperty("vignetteIntensity", Float.toString(settings.vignetteIntensity)));
        settings.showVignetteBelow = Integer.parseInt(p.getProperty("showVignetteBelow", Integer.toString(settings.showVignetteBelow)));
        settings.heartbeatAudio = Boolean.parseBoolean(p.getProperty("heartbeatAudio", Boolean.toString(settings.heartbeatAudio)));
        settings.heartbeatAudioVolume = Float.parseFloat(p.getProperty("heartbeatAudioVolume", Float.toString(settings.heartbeatAudioVolume)));
        settings.validate();
    }
    @Override public void close() { enabled = false; } // native sound handler owns one-shot audio
    private static void put(Properties p, String key, Object value) { p.setProperty(key, value.toString()); }
    private static void range(float value, String key) {
        if (!Float.isFinite(value) || value < 0 || value > 1) throw new IllegalArgumentException(key + ": 0..1");
    }
}
