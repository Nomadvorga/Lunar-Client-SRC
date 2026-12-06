package dev.lunarmodules.modules.motionblur;

import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.Properties;
import java.util.function.Supplier;
import static dev.lunarmodules.modules.motionblur.GpuPipeline.*;

/** Source MOTION_BLUR: dirty callbacks, replay-screen selection and phosphor history passes. */
public final class MotionBlur implements AutoCloseable {
    public static final String ID = "MOTION_BLUR";
    public enum Type {
        V1("v1", 0), V2("v2", 1), V3("v3", 2);
        private final String configId;
        private final int shaderId;
        Type(String id, int shaderId) { this.configId = id; this.shaderId = shaderId; }
        public String configId() { return configId; }
        public int shaderId() { return shaderId; }
    }
    public static final class Settings {
        private boolean enabled;
        private int value = 5;
        private Type type = Type.V3;
        public boolean enabled() { return enabled; }
        public int value() { return value; }
        public Type type() { return type; }
    }
    public record Context(boolean worldPresent, boolean currentScreenPresent, boolean rewindPresent,
                          boolean rewindScreenPresent, boolean replayModShaderSuppressed) {}
    public interface ShaderSlot {
        boolean shaderActive();
        String shaderGroupName();
        /** Claim the shared post-effect slot; compilation/drawing is done by GpuPipeline. */
        void claimPostEffectSlot(String legacyId, String coreId, String modernId) throws IOException;
        void stopUseShader();
    }
    private final Settings settings = new Settings();
    private final GpuPipeline pipeline;
    private final ShaderSlot slot;
    private final Supplier<Frame> frameSource;
    private boolean dirty;
    private float phosphor;
    private Type appliedType = Type.V3;
    private boolean configured;
    public MotionBlur(Backend backend, Assets assets, ShaderSlot slot, Supplier<Frame> frameSource) {
        pipeline = new GpuPipeline(backend, assets); this.slot = Objects.requireNonNull(slot);
        this.frameSource = Objects.requireNonNull(frameSource);
    }
    public Settings settings() { return settings; }
    public boolean dirty() { return dirty; }
    public void enabled(boolean enabled) {
        settings.enabled = enabled;
        if (!enabled) {
            try { if (slot.shaderActive()) slot.stopUseShader(); }
            finally { configured = false; pipeline.close(); }
        }
    }
    public boolean ownsShader() {
        if (!slot.shaderActive() || slot.shaderGroupName() == null) return false;
        String name = slot.shaderGroupName();
        return name.equalsIgnoreCase("minecraft:shaders/post/lunar_motionblur.json")
                || name.equalsIgnoreCase("minecraft:shaders/post/lunar_motionblur_core.json")
                || name.equalsIgnoreCase("minecraft:lunar_motionblur_core")
                // This is the literal original name, not an inferred version number.
                || name.equalsIgnoreCase("minecraft:lunar_motionblur_core_v1_12_5");
    }
    public void value(int value, Context context) throws IOException {
        if (value < 1 || value > 10) throw new IllegalArgumentException("value: 1..10");
        settings.value = value; optionChanged(context);
    }
    public void type(Type type, Context context) throws IOException {
        settings.type = Objects.requireNonNull(type); optionChanged(context);
    }
    private void optionChanged(Context context) throws IOException {
        dirty = true;
        // Source callback consults the live screen, not rewind's recorded screen, and does not test enabled.
        if (!context.currentScreenPresent()) apply(context);
    }
    public void onRenderEvent(Context context) throws IOException {
        if (!settings.enabled) return; // C_04304 dispatch wrapper gates the registered listener.
        boolean screen = context.rewindPresent() ? context.rewindScreenPresent() : context.currentScreenPresent();
        if (dirty || !screen && !ownsShader()) {
            if (!dirty && context.replayModShaderSuppressed()) return;
            apply(context);
        }
    }
    private void apply(Context context) throws IOException {
        if (!context.worldPresent()) return;
        dirty = false;
        if (!ownsShader()) {
            pipeline.close(); configured = false;
            slot.claimPostEffectSlot("minecraft:shaders/post/lunar_motionblur.json", "minecraft:shaders/post/lunar_motionblur_core.json",
                    "minecraft:lunar_motionblur_core");
        }
        phosphor = phosphor(settings.value, settings.type); appliedType = settings.type;
        configured = slot.shaderGroupName() != null;
        if (configured) {
            Frame f = Objects.requireNonNull(frameSource.get(), "Native framebuffer snapshot required at shader load");
            if (!pipeline.ready()) pipeline.prepare(f, passes(f.profile()), true);
            pipeline.updateUniforms(List.of(Uniform.of("Phosphor", phosphor, appliedType.shaderId, 0)));
        }
    }
    public static float phosphor(int value, Type type) {
        float result = value / 10.0f;
        if (type == Type.V1) result = 0.7f + value / 100.0f * 3.0f - 0.01f;
        else if (type == Type.V2) {
            if (result >= 1.0f) result = 0.99f;
            result = 1.0f - result;
        }
        return result;
    }
    public void render(Frame frame) throws IOException {
        if (!configured || !ownsShader()) return;
        pipeline.render(frame, passes(frame.profile()), List.of(Uniform.of("Phosphor", phosphor, appliedType.shaderId, 0)), true);
    }
    public static List<Pass> passes(Profile p) {
        boolean modern = GpuPipeline.modern(p);
        String previous = modern ? "minecraft:previous" : "previous";
        String blitInput = modern ? "InSampler" : null;
        return List.of(
                new Pass(ShaderResources.program(p, false, 0), "swap",
                        List.of(new Binding("DiffuseSampler", "minecraft:main", p == Profile.LEGACY ? Filter.NATIVE_DEFAULT
                                : p == Profile.CORE ? Filter.NATIVE_USE_LINEAR_FILTER : Filter.LINEAR),
                                new Binding("PrevSampler", previous, Filter.NATIVE_DEFAULT)),
                        GpuPipeline.modern(p) ? List.of(Uniform.of("Phosphor", .3f, .3f, .3f))
                                : List.of(Uniform.of("Phosphor", .95f, .95f, .95f))),
                new Pass(ShaderResources.program(p, true, 1), previous,
                        List.of(new Binding(blitInput, "swap", Filter.NATIVE_DEFAULT)),
                        modern ? List.of(Uniform.of("ColorModulate", 1, 1, 1, 1)) : List.of()),
                new Pass(ShaderResources.program(p, true, 2), "minecraft:main",
                        List.of(new Binding(blitInput, "swap", Filter.NATIVE_DEFAULT)),
                        modern ? List.of(Uniform.of("ColorModulate", 1, 1, 1, 1)) : List.of()));
    }
    /** Original fragment arithmetic, without framebuffer clamping or color-space substitution. */
    public static float[] shade(float[] current, float[] previous, float factor, Type type) {
        float[] out = new float[4];
        if (type == Type.V1) {
            for (int i = 0; i < 3; i++) out[i] = Math.max(previous[i] * factor, current[i]);
        } else if (type == Type.V2) {
            for (int i = 0; i < 3; i++) out[i] = previous[i] * (1.0f - factor) + current[i] * factor;
        } else {
            float alpha = Math.max(0.0f, Math.min(previous[3] - .325f, previous[3] * factor * .95f));
            for (int i = 0; i < 3; i++) out[i] = previous[i] * alpha + current[i] * (1.0f - alpha);
        }
        out[3] = 1.0f; return out;
    }
    public void invalidate() { configured = false; dirty = true; pipeline.close(); }
    public Properties save() {
        Properties p = new Properties(); p.setProperty("enabled", Boolean.toString(settings.enabled));
        p.setProperty("value", Integer.toString(settings.value)); p.setProperty("type", settings.type.configId);
        return p;
    }
    public void load(Properties p, Context context) throws IOException {
        int value = Integer.parseInt(p.getProperty("value", "5"));
        if (value < 1 || value > 10) throw new IllegalArgumentException("value: 1..10");
        String id = p.getProperty("type", "v3"); Type type = null;
        for (Type candidate : Type.values()) if (candidate.configId.equals(id)) type = candidate;
        if (type == null) throw new IllegalArgumentException("Unknown motion blur type: " + id);
        settings.value = value; settings.type = type;
        enabled(Boolean.parseBoolean(p.getProperty("enabled", "false"))); optionChanged(context);
    }
    public void reset(Context context) throws IOException { load(new Properties(), context); }
    @Override public void close() { enabled(false); }
}
