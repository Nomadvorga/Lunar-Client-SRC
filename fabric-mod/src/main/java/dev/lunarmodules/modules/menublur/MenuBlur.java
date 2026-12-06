package dev.lunarmodules.modules.menublur;

import java.io.IOException;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.OptionalInt;
import java.util.Properties;
import java.util.Set;
import java.util.function.LongSupplier;
import java.util.function.Supplier;
import dev.lunarmodules.core.ChromaColor;
import static dev.lunarmodules.modules.menublur.GpuPipeline.*;

/** Recovered MENU_BLUR settings, screen consumers, 125ms animation and actual pass graph. */
public final class MenuBlur implements AutoCloseable {
    public static final String ID = "MENU_BLUR";
    public enum Category { LUNAR, INVENTORY, PAUSE }
    public static final class ScreenSettings {
        private boolean enabled = true;
        private int background;
        private float alpha;
        private boolean chroma;
        private int chromaSpeed = 40;
        private ChromaColor.Type chromaType = ChromaColor.Type.WAVE;
        private final Set<Class<?>> classes = new HashSet<>();
        private ScreenSettings(int background) { background(background); }
        public boolean enabled() { return enabled; }
        public boolean backgroundHidden() { return !enabled; }
        public void enabled(boolean enabled) { this.enabled = enabled; }
        public int background() { return background; }
        public void background(int argb) { background = argb; alpha = (argb >>> 24) / 255.0f; }
        public float alpha() { return alpha; }
        public void chroma(boolean enabled, int speed, ChromaColor.Type type) {
            if (speed < 1 || speed > 100) throw new IllegalArgumentException("chromaSpeed: 1..100");
            chroma = enabled; chromaSpeed = speed; chromaType = Objects.requireNonNull(type);
        }
        private void clampAlpha() {
            if (alpha > .75f) {
                alpha = .75f;
                // C_04929.m_26601 rounds here; ChromaColor itself truncates its alpha.
                background = (int) (alpha * 255.0f + .5f) << 24 | background & 0xffffff;
            }
        }
        private int sample(float position, ColorContext colorContext) {
            if (!chroma) return background;
            Objects.requireNonNull(colorContext, "Chroma background requires source resolution/nanosecond clock");
            float[] hsb = java.awt.Color.RGBtoHSB(background >> 16 & 255, background >> 8 & 255, background & 255, null);
            return new ChromaColor(chromaType, chromaSpeed, alpha, hsb[1], hsb[2],
                    colorContext.scaledWidth(), colorContext.scaledHeight(), colorContext.nanos()).at(position);
        }
        public Set<Class<?>> registeredClasses() { return classes; }
    }
    public static final class Settings {
        private boolean enabled = true;
        private int blurStrength = 4;
        private final EnumMap<Category, ScreenSettings> screens = new EnumMap<>(Category.class);
        public Settings() {
            screens.put(Category.LUNAR, new ScreenSettings(0));
            screens.put(Category.INVENTORY, new ScreenSettings(1862270976));
            screens.put(Category.PAUSE, new ScreenSettings(1862270976));
        }
        public boolean enabled() { return enabled; }
        public int blurStrength() { return blurStrength; }
        public ScreenSettings screen(Category category) { return screens.get(Objects.requireNonNull(category)); }
    }
    /** Native renderer's global slot is shared with motion/color effects. */
    public interface ShaderSlot {
        boolean shaderActive();
        boolean shaderGroupPresent();
        /** Arbitrate/publish the shared slot; GpuPipeline compiles and draws its sole graph. */
        void claimPostEffectSlot(String legacyId, String coreId, String modernId) throws IOException;
        void stopUseShader();
        void missingShaderGroup(String module, String message);
    }
    public interface BackgroundCanvas { void fill(float x, float y, float width, float height, int argb); }
    public record ColorContext(float scaledWidth, float scaledHeight, LongSupplier nanos) {
        public ColorContext { Objects.requireNonNull(nanos); }
    }
    public record LegacyLunarConsumer(boolean noBlurFlag, boolean excluded05467, boolean excluded05468,
                                      boolean excluded05471, boolean excludedSub05521, int scaledWidth, int scaledHeight) {}
    public record LunarConsumer(boolean worldPresent, boolean excludedScreenMode,
                                boolean replayPresent, boolean replayAllowsScreenBlur, Object replayScreen,
                                int width, int height) {}
    private final Settings settings = new Settings();
    private final LongSupplier millis;
    private final GpuPipeline pipeline;
    private final ShaderSlot slot;
    private final Supplier<Frame> frameSource;
    private boolean needsLoad = true;
    private long startTime;
    private float progress;
    private boolean animationActive = true;
    private int progressHandles;

    public MenuBlur(Backend backend, Assets assets, ShaderSlot slot, LongSupplier wallClockMillis, Supplier<Frame> frameSource) {
        pipeline = new GpuPipeline(backend, assets); this.slot = Objects.requireNonNull(slot);
        millis = Objects.requireNonNull(wallClockMillis);
        this.frameSource = Objects.requireNonNull(frameSource);
    }
    public Settings settings() { return settings; }
    public boolean needsLoad() { return needsLoad; }
    public float progress() { return progress; }
    public long startTime() { return startTime; }
    public void enabled(boolean enabled) {
        settings.enabled = enabled;
        if (!enabled) stop();
    }
    public void blurStrength(int value) {
        if (value < 0 || value > 20) throw new IllegalArgumentException("blurStrength: 0..20");
        settings.blurStrength = value;
        // Original callback updates all existing Radius handles; no reload when handles exist.
        if (pipeline.updateUniforms(List.of(Uniform.of("Radius", value))) == 0) needsLoad = true;
    }
    public void screenChanged(Object screen) { if (screen == null) stop(); }
    public boolean matches(Category category, Object screen) {
        if (!settings.enabled || !settings.screen(category).enabled) return false;
        Objects.requireNonNull(screen, "screen");
        for (Class<?> type = screen.getClass(); type != Object.class; type = type.getSuperclass())
            if (settings.screen(category).classes.contains(type)) return true;
        return false;
    }
    public boolean matchesAny(Object screen) {
        return matches(Category.LUNAR, screen) || matches(Category.INVENTORY, screen) || matches(Category.PAUSE, screen);
    }
    public OptionalInt background(Object screen) {
        return background(screen, null);
    }
    public OptionalInt background(Object screen, ColorContext colors) {
        for (Category category : Category.values()) if (matches(category, screen)) {
            ScreenSettings s = settings.screen(category);
            // Original color-option alpha is clamped persistently before channel modulation.
            s.clampAlpha();
            return OptionalInt.of(modulateBackground(s.sample(0, colors)));
        }
        return OptionalInt.empty();
    }
    public int modulateBackground(int color) {
        float factor = running() ? Math.max(Math.min(rawAnimation(), 0.75f), 0.0f) : 0.75f;
        int a = (int) ((color >>> 24) * factor), r = (int) ((color >> 16 & 255) * factor);
        int b = (int) ((color & 255) * factor), g = (int) ((color >> 8 & 255) * factor);
        return a << 24 | r << 16 | g << 8 | b;
    }
    private boolean running() { return startTime != 0L && startTime + 125L - millis.getAsLong() > 0L; }
    private float rawAnimation() {
        float elapsed = (float) (125L - (startTime + 125L - millis.getAsLong())) / 125.0f;
        return (float) Math.pow(elapsed, 2.0f);
    }
    /** Source m_17482 starts its timer after loading, even if loading throws. */
    private void load() throws IOException {
        try {
            pipeline.close();
            slot.claimPostEffectSlot("minecraft:shaders/post/menu_blur.json", "minecraft:shaders/post/menu_blur_core.json", "minecraft:menu_blur_core");
            if (slot.shaderActive() && slot.shaderGroupPresent()) {
                Frame f = Objects.requireNonNull(frameSource.get(), "Native framebuffer snapshot required at shader load");
                pipeline.prepare(f, passes(f.profile()), false);
                pipeline.updateUniforms(List.of(Uniform.of("Progress", 0), Uniform.of("Radius", settings.blurStrength)));
                progressHandles = pipeline.uniformHandleCount("Progress");
            } else if (slot.shaderActive()) slot.missingShaderGroup("MenuBlur", "Missing shaderGroup!");
            progress = 0.0f;
            needsLoad = false;
        } finally { startTime = millis.getAsLong(); animationActive = true; }
    }
    public void update() throws IOException {
        if (!settings.enabled) return;
        if (needsLoad) load();
        // Deliberately no final snap: source only publishes while remainingMillis > 0.
        if (running() && animationActive && progressHandles > 0) {
            progress = rawAnimation(); pipeline.updateUniforms(List.of(Uniform.of("Progress", progress)));
        }
    }
    public void render(Frame frame) throws IOException {
        if (!settings.enabled || needsLoad || !slot.shaderActive() || !slot.shaderGroupPresent()) return;
        pipeline.render(frame, passes(frame.profile()), List.of(Uniform.of("Progress", progress),
                Uniform.of("Radius", settings.blurStrength)), false);
    }
    /** C_02163: browser screen background; replay suppresses only its background fill. */
    public void consumeLunar(LunarConsumer context, BackgroundCanvas canvas) throws IOException {
        consumeLunar(context, canvas, null);
    }
    public void consumeLunar(LunarConsumer context, BackgroundCanvas canvas, ColorContext colors) throws IOException {
        if (!context.worldPresent()) return;
        boolean excluded = context.excludedScreenMode();
        if (excluded && context.replayPresent())
            excluded = !context.replayAllowsScreenBlur() || !matchesAny(context.replayScreen());
        if (settings.enabled && settings.screen(Category.LUNAR).enabled && !excluded) {
            update();
            if (!context.replayPresent()) {
                ScreenSettings s = settings.screen(Category.LUNAR);
                s.clampAlpha();
                // C_02163 draws the option color directly, unlike m_17486's animated modulation.
                // m_12801 samples x+width+y and x+y+width (the original uses width twice).
                canvas.fill(0, 0, context.width(), context.height(), s.sample(context.width(), colors));
            }
        }
        if (excluded) stop();
    }
    public void consumeLegacyLunar(LegacyLunarConsumer c, BackgroundCanvas canvas, ColorContext colors) throws IOException {
        if (!c.noBlurFlag() && settings.enabled && settings.screen(Category.LUNAR).enabled
                && !c.excluded05467() && !c.excluded05468() && !c.excluded05471() && !c.excludedSub05521()) {
            update(); ScreenSettings s = settings.screen(Category.LUNAR); s.clampAlpha();
            canvas.fill(0, 0, c.scaledWidth(), c.scaledHeight(), s.sample(c.scaledWidth(), colors));
        }
    }
    public void browserTransition(boolean nextIs05472, boolean previous10244, boolean next10244) {
        if (!nextIs05472 && previous10244 && !next10244 && settings.enabled && settings.screen(Category.LUNAR).enabled) stop();
    }
    public void stop() {
        if (!needsLoad) {
            if (running() && progressHandles > 0) { startTime = 0L; animationActive = false; progress = 0.0f; pipeline.updateUniforms(List.of(Uniform.of("Progress", 0))); }
            needsLoad = true;
            try { if (slot.shaderActive()) slot.stopUseShader(); } finally { pipeline.close(); }
        }
    }
    public static List<Pass> passes(Profile profile) {
        List<Pass> result = new ArrayList<>();
        boolean legacy = profile == Profile.LEGACY;
        String sampler = GpuPipeline.modern(profile) ? "InSampler" : "DiffuseSampler";
        for (int i = 0; i < 4; i++) {
            boolean blit = !legacy && i == 3;
            result.add(new Pass(ShaderResources.program(profile, blit, i), i % 2 == 0 ? "swap" : "minecraft:main",
                    List.of(new Binding(blit ? GpuPipeline.modern(profile) ? "InSampler" : null : sampler,
                            i % 2 == 0 ? "minecraft:main" : "swap", !legacy && !blit
                            ? profile == Profile.CORE ? Filter.NATIVE_USE_LINEAR_FILTER : Filter.LINEAR : Filter.NATIVE_DEFAULT)),
                    blit ? List.of(Uniform.of("ColorModulate", 1, 1, 1, 1))
                            : List.of(Uniform.of("BlurDir", i % 2 == 0 ? 1 : 0, i % 2 == 0 ? 0 : 1), Uniform.of("Radius", 12))));
        }
        return List.copyOf(result);
    }
    /** Exact fragment box average and profile-dependent alpha, with source sample order. */
    public static float[] shade(List<float[]> samples, int radius, float progress, Profile profile) {
        int r = (int) Math.floor(radius * progress);
        if (samples.size() != r * 2 + 1) throw new IllegalArgumentException("Expected 2*floor(Radius*Progress)+1 samples");
        float[] result = new float[4];
        for (float[] texel : samples) for (int channel = 0; channel < 4; channel++) result[channel] += texel[channel];
        float count = r * 2.0f + 1.0f;
        for (int channel = 0; channel < 3; channel++) result[channel] /= count;
        if (profile == Profile.CORE) result[3] = 1;
        else if (GpuPipeline.modern(profile)) result[3] /= count;
        return result;
    }
    /** Resource packs, context loss and global-slot replacement must invalidate cached GPU objects. */
    public void invalidate() { needsLoad = true; pipeline.close(); }
    public Properties save() {
        Properties p = new Properties(); p.setProperty("enabled", Boolean.toString(settings.enabled));
        p.setProperty("blurStrength", Integer.toString(settings.blurStrength));
        for (Category c : Category.values()) {
            String name = c == Category.LUNAR ? "Lunar" : c == Category.INVENTORY ? "Inventory" : "Pause";
            ScreenSettings s = settings.screen(c);
            p.setProperty("blur" + name + "Toggle", Boolean.toString(s.enabled));
            p.setProperty("blur" + name + "Background", Integer.toString(s.background));
            p.setProperty("blur" + name + "Background.chroma", Boolean.toString(s.chroma));
            p.setProperty("blur" + name + "Background.chromaSpeed", Integer.toString(s.chromaSpeed));
            p.setProperty("blur" + name + "Background.chromaType", s.chromaType.name().toLowerCase(Locale.ROOT));
        }
        return p;
    }
    public void load(Properties p) {
        int strength = Integer.parseInt(p.getProperty("blurStrength", "4"));
        if (strength < 0 || strength > 20) throw new IllegalArgumentException("blurStrength: 0..20");
        Settings parsed = new Settings();
        for (Category c : Category.values()) {
            String name = c == Category.LUNAR ? "Lunar" : c == Category.INVENTORY ? "Inventory" : "Pause";
            ScreenSettings s = parsed.screen(c);
            s.enabled = Boolean.parseBoolean(p.getProperty("blur" + name + "Toggle", "true"));
            s.background(Integer.parseInt(p.getProperty("blur" + name + "Background", c == Category.LUNAR ? "0" : "1862270976")));
            s.chroma(Boolean.parseBoolean(p.getProperty("blur" + name + "Background.chroma", "false")),
                    Integer.parseInt(p.getProperty("blur" + name + "Background.chromaSpeed", "40")),
                    ChromaColor.Type.valueOf(p.getProperty("blur" + name + "Background.chromaType", "wave").toUpperCase(Locale.ROOT)));
        }
        for (Category c : Category.values()) {
            ScreenSettings from = parsed.screen(c), to = settings.screen(c);
            to.enabled = from.enabled; to.background(from.background); to.chroma(from.chroma, from.chromaSpeed, from.chromaType);
        }
        blurStrength(strength); enabled(Boolean.parseBoolean(p.getProperty("enabled", "true")));
    }
    public void reset() { load(new Properties()); }
    @Override public void close() { try { stop(); } finally { pipeline.close(); } }
}
