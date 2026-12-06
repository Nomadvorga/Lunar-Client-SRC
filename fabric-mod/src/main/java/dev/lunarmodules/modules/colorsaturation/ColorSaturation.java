package dev.lunarmodules.modules.colorsaturation;

import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.Properties;
import java.util.function.LongSupplier;
import java.util.function.Supplier;
import static dev.lunarmodules.modules.colorsaturation.GpuPipeline.*;

/** COLOR_SATURATION listener/callback orchestration and original HSBC shader math. */
public final class ColorSaturation implements AutoCloseable {
    public static final String ID = "COLOR_SATURATION";
    public enum Option {
        SATURATION("colorSaturationSaturation", 5), HUE("colorSaturationHue", 0),
        CONTRAST("colorSaturationContrast", 5), BRIGHTNESS("colorSaturationBrightness", 5);
        private final String key;
        private final float defaultValue;
        Option(String key, float value) { this.key = key; defaultValue = value; }
        public String key() { return key; }
        public float defaultValue() { return defaultValue; }
    }
    public static final class Settings {
        private boolean enabled, grayscale;
        private float saturation = 5, hue, contrast = 5, brightness = 5;
        public boolean enabled() { return enabled; }
        public boolean grayscale() { return grayscale; }
        public float value(Option option) {
            return switch (option) { case SATURATION -> saturation; case HUE -> hue; case CONTRAST -> contrast; case BRIGHTNESS -> brightness; };
        }
        private void value(Option option, float value) {
            if (!Float.isFinite(value) || value < 0 || value > 10) throw new IllegalArgumentException(option.key + ": 0..10");
            switch (option) { case SATURATION -> saturation = value; case HUE -> hue = value; case CONTRAST -> contrast = value; case BRIGHTNESS -> brightness = value; }
        }
    }
    public record Context(boolean worldPresent, boolean currentScreenPresent, boolean rewindPresent,
                          boolean replayModShaderSuppressed, int sourceMcVersion,
                          boolean optionalOptimizationBridgePresent, boolean fastRender) {}
    public interface ShaderSlot {
        boolean shaderActive();
        String shaderGroupName();
        /** Arbitrate/publish the shared slot; GpuPipeline compiles and draws its sole graph. */
        void claimPostEffectSlot(String legacyId, String coreId, String modernId) throws IOException;
        void stopUseShader();
    }
    @FunctionalInterface public interface Task { void run() throws IOException; }
    @FunctionalInterface public interface Scheduler { void schedule(Task task); }
    @FunctionalInterface public interface Warnings { void fastRender(String translationKey); }
    private final Settings settings = new Settings();
    private final GpuPipeline pipeline;
    private final ShaderSlot slot;
    private final Supplier<Context> context;
    private final Scheduler scheduler;
    private final Warnings warnings;
    private final LongSupplier wallClock;
    private final Supplier<Frame> frameSource;
    private boolean dirty, configured;
    private long lastWarningMillis;
    private List<Uniform> appliedUniforms = List.of();

    public ColorSaturation(Backend backend, Assets assets, ShaderSlot slot, Supplier<Context> context,
                           Scheduler scheduler, Warnings warnings, LongSupplier wallClockMillis, Supplier<Frame> frameSource) {
        pipeline = new GpuPipeline(backend, assets); this.slot = Objects.requireNonNull(slot);
        this.context = Objects.requireNonNull(context); this.scheduler = Objects.requireNonNull(scheduler);
        this.warnings = Objects.requireNonNull(warnings); wallClock = Objects.requireNonNull(wallClockMillis);
        this.frameSource = Objects.requireNonNull(frameSource);
    }
    public Settings settings() { return settings; }
    public boolean dirty() { return dirty; }
    public long lastWarningMillis() { return lastWarningMillis; }
    public void enabled(boolean enabled) {
        settings.enabled = enabled;
        if (!enabled && slot.shaderActive()) scheduler.schedule(() -> {
            try { slot.stopUseShader(); } finally { configured = false; pipeline.close(); }
        });
        optionChanged();
    }
    public void value(Option option, float value) { settings.value(Objects.requireNonNull(option), value); optionChanged(); }
    public void grayscale(boolean grayscale) { settings.grayscale = grayscale; optionChanged(); }
    private void optionChanged() {
        dirty = true;
        Context c = context.get();
        if (settings.enabled && (!c.currentScreenPresent() || c.rewindPresent())) scheduler.schedule(this::apply);
    }
    public boolean ownsShader() {
        if (!slot.shaderActive() || slot.shaderGroupName() == null) return false;
        String name = slot.shaderGroupName();
        return name.equalsIgnoreCase("minecraft:shaders/post/lunar_colorsaturation.json")
                || name.equalsIgnoreCase("minecraft:shaders/post/lunar_colorsaturation_core.json")
                || name.equalsIgnoreCase("minecraft:lunar_colorsaturation_core");
    }
    /** Both C_04595 and C_04420 call this same handler; neither event payload is consumed. */
    public void onRenderOrScreenEvent() throws IOException {
        if (!settings.enabled) return;
        Context c = context.get();
        if (dirty || (!c.currentScreenPresent() || c.rewindPresent()) && !ownsShader()) {
            if (!dirty && c.replayModShaderSuppressed()) return;
            apply();
        }
    }
    private void apply() throws IOException {
        Context c = context.get();
        if (!c.worldPresent() || !settings.enabled) return;
        if (c.sourceMcVersion() <= 5 && c.optionalOptimizationBridgePresent() && c.fastRender()
                && wallClock.getAsLong() - lastWarningMillis > 20000L) {
            warnings.fastRender("colorSaturationModFastRender"); lastWarningMillis = wallClock.getAsLong();
        }
        dirty = false;
        configured = false;
        pipeline.close();
        slot.claimPostEffectSlot("minecraft:shaders/post/lunar_colorsaturation.json", "minecraft:shaders/post/lunar_colorsaturation_core.json",
                "minecraft:lunar_colorsaturation_core");
        appliedUniforms = uniforms();
        configured = slot.shaderGroupName() != null;
        if (configured) {
            Frame f = Objects.requireNonNull(frameSource.get(), "Native framebuffer snapshot required at shader load");
            pipeline.prepare(f, passes(f.profile()), false); pipeline.updateUniforms(appliedUniforms);
        }
    }
    public float uniform(Option option) {
        float value = option == Option.SATURATION && settings.grayscale ? 0.0f : settings.value(option);
        if (value <= 0.0f) return 0.0f;
        float normalized = value / 10.0f;
        if (normalized >= 1.0f) normalized = .99f;
        return normalized;
    }
    public List<Uniform> uniforms() {
        return List.of(Uniform.of("hue", uniform(Option.HUE)), Uniform.of("Saturation", uniform(Option.SATURATION)),
                Uniform.of("Brightness", uniform(Option.BRIGHTNESS)), Uniform.of("Contrast", uniform(Option.CONTRAST)));
    }
    public void render(Frame frame) throws IOException {
        if (!settings.enabled || !configured || !ownsShader()) return;
        pipeline.render(frame, passes(frame.profile()), appliedUniforms, false);
    }
    public static List<Pass> passes(Profile p) {
        return List.of(new Pass(ShaderResources.program(p, false, 0), "swap",
                        List.of(new Binding("DiffuseSampler", "minecraft:main", Filter.NATIVE_DEFAULT)), List.of()),
                new Pass(ShaderResources.program(p, true, 1), "minecraft:main",
                        List.of(new Binding(GpuPipeline.modern(p) ? "InSampler" : null, "swap", Filter.NATIVE_DEFAULT)),
                        GpuPipeline.modern(p) ? List.of(Uniform.of("ColorModulate", 1, 1, 1, 1)) : List.of()));
    }
    public Properties save() {
        Properties result = new Properties(); result.setProperty("enabled", Boolean.toString(settings.enabled));
        result.setProperty("grayscale", Boolean.toString(settings.grayscale));
        for (Option option : Option.values()) result.setProperty(option.key, Float.toString(settings.value(option)));
        return result;
    }
    public void load(Properties values) {
        // Parse completely before publishing; the native option layer owns JSON serialization.
        Settings parsed = new Settings();
        for (Option option : Option.values()) parsed.value(option, Float.parseFloat(values.getProperty(option.key, Float.toString(option.defaultValue))));
        parsed.grayscale = Boolean.parseBoolean(values.getProperty("grayscale", "false"));
        parsed.enabled = Boolean.parseBoolean(values.getProperty("enabled", "false"));
        for (Option option : Option.values()) settings.value(option, parsed.value(option));
        settings.grayscale = parsed.grayscale; enabled(parsed.enabled);
    }
    public void reset() { load(new Properties()); }
    public static float[] shade(float[] rgba, float hue, float saturation, float brightness, float contrast) {
        float angle = (float) Math.toRadians(360.0f * hue), k = .57735f;
        float cos = (float) Math.cos(angle), sin = (float) Math.sin(angle);
        float dot = k * rgba[0] + k * rgba[1] + k * rgba[2];
        float[] cross = {k * rgba[2] - k * rgba[1], k * rgba[0] - k * rgba[2], k * rgba[1] - k * rgba[0]};
        float[] out = new float[4];
        for (int i = 0; i < 3; i++) {
            out[i] = rgba[i] * cos + cross[i] * sin + k * dot * (1.0f - cos);
            out[i] = (out[i] - .5f) * (contrast * 2.0f) + .5f;
            out[i] = out[i] + (brightness * 2.0f - 1.0f);
        }
        float luma = (float) Math.sqrt(out[0] * out[0] * .299f + out[1] * out[1] * .587f + out[2] * out[2] * .114f);
        for (int i = 0; i < 3; i++) out[i] = luma + (out[i] - luma) * (saturation * 2.0f);
        out[3] = 1; return out;
    }
    public void invalidate() { configured = false; dirty = true; pipeline.close(); }
    @Override public void close() { enabled(false); configured = false; pipeline.close(); }
}
