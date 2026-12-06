package dev.lunarmodules.modules.fog;

import dev.lunarmodules.core.ChromaColor;
import java.awt.Color;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Versioned fog event mutations. Native fog classification and final compositor remain external. */
public final class Fog {
    public static final String ID = "FOG";
    public enum Type { LAVA, WATER, POWDER_SNOW, RENDER_DISTANCE, BLINDNESS, DARKNESS, DIMENSION, BOSS, ATMOSPHERIC }
    public enum Parameter { DENSITY, START, END }
    /** Numeric MC_VERSION ordinal is intentional; no guessed release labels. */
    public record Version(int ordinal) {
        public boolean legacyEvent() { return ordinal <= 25; }
        public boolean legacyDensitySetter() { return ordinal <= 7; }
        public boolean legacyStartCurve() { return ordinal <= 29; }
    }
    public enum DensityOption {
        WATER("waterFogDensity", Type.WATER, 1.8f), RENDER_DISTANCE("renderDistanceFogDensity", Type.RENDER_DISTANCE, 1.95f),
        ATMOSPHERIC("atmosphericFogDensity", Type.ATMOSPHERIC, 1.95f), DIMENSION("dimensionFogDensity", Type.DIMENSION, 1.95f);
        public final String key;
        public final Type type;
        public final float min = 0.0f, max, defaultValue = 1.0f;
        public final int roundTo = 0;
        DensityOption(String key, Type type, float max) { this.key = key; this.type = type; this.max = max; }
        public boolean visible(Version version) {
            return this == WATER || (this == RENDER_DISTANCE ? version.ordinal <= 29 : version.ordinal >= 30);
        }
    }
    public enum ColorOption {
        RENDER_DISTANCE("renderDistanceFogColor", "renderDistanceFogColorToggle", Type.RENDER_DISTANCE, 12638463),
        ATMOSPHERIC("atmosphericFogColor", "atmosphericFogColorToggle", Type.ATMOSPHERIC, 12636415),
        DIMENSION("dimensionFogColor", "dimensionFogColorToggle", Type.DIMENSION, 12636415);
        public final String key, toggleKey;
        public final Type type;
        public final int defaultArgb;
        ColorOption(String key, String toggleKey, Type type, int value) {
            this.key = key; this.toggleKey = toggleKey; this.type = type; defaultArgb = value;
        }
        public boolean visible(Version version) { return this == RENDER_DISTANCE ? version.ordinal <= 29 : version.ordinal >= 30; }
    }
    public interface ColorClock {
        boolean replayPlayback();
        long gameSystemTimeMillis();
        long monotonicNanoseconds();
    }
    public record ColorContext(int scaledWidth, int scaledHeight, ColorClock clock) {
        public ColorContext { Objects.requireNonNull(clock); }
        public long sourceNanoseconds() {
            return clock.replayPlayback() ? clock.gameSystemTimeMillis() * 1000000L : clock.monotonicNanoseconds();
        }
    }
    public static final class ColorSettings {
        private final int defaultArgb;
        private int argb;
        private boolean enabled, chroma;
        private int chromaSpeed = 40;
        private ChromaColor.Type chromaType = ChromaColor.Type.WAVE;
        private float alpha, saturation, brightness;
        private ColorSettings(int defaultArgb) { this.defaultArgb = defaultArgb; setArgb(defaultArgb); }
        public int argb() { return argb; }
        public boolean enabled() { return enabled; }
        public boolean chroma() { return chroma; }
        public int chromaSpeed() { return chromaSpeed; }
        public ChromaColor.Type chromaType() { return chromaType; }
        public void setEnabled(boolean value) { enabled = value; }
        public void setArgb(int value) {
            argb = value;
            float r = (value >> 16 & 255) / 255.0f, g = (value >> 8 & 255) / 255.0f, b = (value & 255) / 255.0f;
            alpha = (value >> 24 & 255) / 255.0f;
            float[] hsb = Color.RGBtoHSB((int) (r * 255.0f), (int) (g * 255.0f), (int) (b * 255.0f), new float[3]);
            saturation = hsb[1]; brightness = hsb[2];
        }
        public void setChroma(boolean value) { chroma = value; }
        public void setChromaSpeed(int value) { chromaSpeed = Math.max(1, Math.min(value, 100)); }
        public void setChromaType(ChromaColor.Type value) { chromaType = Objects.requireNonNull(value); }
        private int sample(float position, ColorContext context) {
            if (!chroma) return argb;
            Objects.requireNonNull(context, "Animated fog color requires native dimensions and a clock");
            // C_02748.m_12771 does iadd then i2f; converting each dimension first changes large sums.
            return new ChromaColor(chromaType, chromaSpeed, alpha, saturation, brightness,
                    (float) (context.scaledWidth + context.scaledHeight), 0.0f, context::sourceNanoseconds).at(position);
        }
        private void reset() { enabled = false; chroma = false; chromaSpeed = 40; chromaType = ChromaColor.Type.WAVE; setArgb(defaultArgb); }
        private Map<String, Object> save() {
            Map<String, Object> out = new LinkedHashMap<>();
            if (argb != defaultArgb) out.put("value", argb);
            if (chroma) out.put("chroma", true);
            if (chromaSpeed != 40) out.put("chromaSpeed", chromaSpeed);
            if (chromaType != ChromaColor.Type.WAVE) out.put("chromaType", chromaType.name().toLowerCase(Locale.ROOT));
            return Map.copyOf(out);
        }
    }
    public static final class Settings {
        private final EnumMap<DensityOption, Float> densities = new EnumMap<>(DensityOption.class);
        private final EnumMap<ColorOption, ColorSettings> colors = new EnumMap<>(ColorOption.class);
        public Settings() {
            for (ColorOption option : ColorOption.values()) colors.put(option, new ColorSettings(option.defaultArgb));
            reset();
        }
        public float density(DensityOption option) { return densities.get(Objects.requireNonNull(option)); }
        public void setDensity(DensityOption option, float value) {
            if (Float.compare(value, option.min) < 0) value = option.min;
            if (Float.compare(value, option.max) > 0) value = option.max;
            densities.put(option, value);
        }
        public ColorSettings color(ColorOption option) { return colors.get(Objects.requireNonNull(option)); }
        public void reset() {
            for (DensityOption option : DensityOption.values()) setDensity(option, option.defaultValue);
            for (ColorSettings color : colors.values()) color.reset();
        }
        public Map<String, Object> saveOptions() {
            Map<String, Object> out = new LinkedHashMap<>();
            for (DensityOption option : DensityOption.values()) if (density(option) != 1.0f) out.put(option.key, density(option));
            for (ColorOption option : ColorOption.values()) {
                ColorSettings color = color(option);
                if (color.enabled) out.put(option.toggleKey, true);
                if (!color.save().isEmpty()) out.put(option.key, color.save());
            }
            return Map.copyOf(out);
        }
        /** C_02712.load: absent parent resets its base only; present objects load each chroma child. */
        public void loadOptions(Map<String, ?> options) {
            Objects.requireNonNull(options);
            Settings next = new Settings();
            for (DensityOption option : DensityOption.values()) if (options.get(option.key) != null) {
                float value = ((Number) options.get(option.key)).floatValue();
                if (!Float.isFinite(value) || value < option.min || value > option.max) throw new IllegalArgumentException(option.key);
                next.setDensity(option, value);
            }
            for (ColorOption option : ColorOption.values()) {
                ColorSettings color = next.color(option);
                ColorSettings previous = color(option);
                color.setArgb(previous.argb);
                color.chroma = previous.chroma; color.chromaSpeed = previous.chromaSpeed; color.chromaType = previous.chromaType;
                if (options.get(option.toggleKey) != null) color.setEnabled((Boolean) options.get(option.toggleKey));
                Object raw = options.get(option.key);
                if (raw == null) color.setArgb(option.defaultArgb);
                else if (raw instanceof Number n) color.setArgb(n.intValue());
                else if (raw != null) {
                    Map<?, ?> map = (Map<?, ?>) raw;
                    color.chroma = false; color.chromaSpeed = 40; color.chromaType = ChromaColor.Type.WAVE;
                    if (map.get("value") != null) color.setArgb(((Number) map.get("value")).intValue());
                    if (map.get("chroma") != null) color.setChroma((Boolean) map.get("chroma"));
                    if (map.get("chromaSpeed") != null) {
                        int speed = ((Number) map.get("chromaSpeed")).intValue();
                        if (speed < 1 || speed > 100) throw new IllegalArgumentException("chromaSpeed");
                        color.setChromaSpeed(speed);
                    }
                    if (map.get("chromaType") != null) color.setChromaType(switch ((String) map.get("chromaType")) {
                        case "wave" -> ChromaColor.Type.WAVE;
                        case "shift" -> ChromaColor.Type.SHIFT;
                        default -> throw new IllegalArgumentException("chromaType");
                    });
                }
            }
            densities.putAll(next.densities);
            // Keep persistent color option identities when loading/resetting configuration.
            for (ColorOption option : ColorOption.values()) {
                ColorSettings target = color(option), source = next.color(option);
                target.setArgb(source.argb); target.enabled = source.enabled; target.chroma = source.chroma;
                target.chromaSpeed = source.chromaSpeed; target.chromaType = source.chromaType;
            }
        }
    }
    public static final class ColorEvent {
        public final Type type;
        public final double sourcePosition;
        private float red, green, blue;
        public ColorEvent(Type type, double sourcePosition, float red, float green, float blue) {
            this.type = Objects.requireNonNull(type); this.sourcePosition = sourcePosition;
            this.red = red; this.green = green; this.blue = blue;
        }
        public float red() { return red; }
        public float green() { return green; }
        public float blue() { return blue; }
        public void setColor(float red, float green, float blue) { this.red = red; this.green = green; this.blue = blue; }
    }
    public static final class DistanceEvent {
        public final Type type;
        public final float sourceDistance;
        public final boolean sourceFlag;
        private float start, end;
        public DistanceEvent(Type type, float sourceDistance, boolean sourceFlag, float start, float end) {
            this.type = Objects.requireNonNull(type); this.sourceDistance = sourceDistance; this.sourceFlag = sourceFlag;
            this.start = start; this.end = end;
        }
        public float start() { return start; }
        public float end() { return end; }
        public void setDistances(float start, float end) { this.start = start; this.end = end; }
    }
    public static final class LegacyEvent {
        public final Type type;
        public final float sourceDistance;
        public final boolean sourceFlag;
        public final Parameter parameter;
        public final float value;
        private boolean cancelled;
        public LegacyEvent(Type type, float sourceDistance, boolean sourceFlag, Parameter parameter, float value, boolean cancelled) {
            this.type = Objects.requireNonNull(type); this.sourceDistance = sourceDistance; this.sourceFlag = sourceFlag;
            this.parameter = Objects.requireNonNull(parameter); this.value = value; this.cancelled = cancelled;
        }
        public boolean cancelled() { return cancelled; }
    }
    /** Exact absent C_00471 native setters, used only by the legacy event's override path. */
    public interface LegacyFogState {
        void setFogDensity(float value);
        void setFogStart(float value);
        void setFogEnd(float value);
    }
    private final Version version;
    private final Settings settings = new Settings();
    private boolean enabled, eventDeliveryAllowed = true;
    public Fog(Version version) { this.version = Objects.requireNonNull(version); }
    public Version version() { return version; }
    public Settings settings() { return settings; }
    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean value) { enabled = value; }
    public void setEventDeliveryAllowed(boolean value) { eventDeliveryAllowed = value; }
    private boolean active() { return enabled && eventDeliveryAllowed; }
    public float density(Type type) {
        Objects.requireNonNull(type);
        for (DensityOption option : DensityOption.values()) if (option.type == type) return settings.density(option);
        return 1.0f;
    }
    /** Colors are independent of external isFogOff and of UI version visibility. */
    public void onColor(ColorEvent event, ColorContext context) {
        Objects.requireNonNull(event);
        if (!active()) return;
        for (ColorOption option : ColorOption.values()) if (option.type == event.type && settings.color(option).enabled) {
            ColorSettings color = settings.color(option);
            float position = (float) event.sourcePosition;
            float red = (color.sample(position, context) >> 16 & 255) / 255.0f;
            float green = (color.sample(position, context) >> 8 & 255) / 255.0f;
            float blue = (color.sample(position, context) & 255) / 255.0f;
            event.setColor(red, green, blue);
            return;
        }
    }
    public void onDistances(DistanceEvent event, Optional<Boolean> externalIsFogOff) {
        Objects.requireNonNull(event); Objects.requireNonNull(externalIsFogOff);
        if (!active() || version.legacyEvent()) return;
        float density = density(event.type);
        if (density != 1.0f && !externalIsFogOff.orElse(false)) {
            event.setDistances(startDistance(density, event.start), endDistance(density, event.end));
        }
    }
    public void onLegacyParameter(LegacyEvent event, Optional<Boolean> externalIsFogOff, LegacyFogState nativeState) {
        Objects.requireNonNull(event); Objects.requireNonNull(externalIsFogOff);
        if (!active() || !version.legacyEvent()) return;
        float density = density(event.type);
        if (density == 1.0f || externalIsFogOff.orElse(false)) return;
        if (event.parameter == Parameter.DENSITY && !version.legacyDensitySetter()) return;
        Objects.requireNonNull(nativeState, "Legacy fog override requires native C_00471 setters");
        switch (event.parameter) {
            case DENSITY -> nativeState.setFogDensity(event.value * (density * 2.0f));
            case START -> nativeState.setFogStart(startDistance(density, event.value));
            case END -> nativeState.setFogEnd(endDistance(density, event.value));
        }
        // C_04556.m_25071 cancels only after the native setter succeeds; its value remains final.
        event.cancelled = true;
    }
    public float startDistance(float density, float distance) {
        if (version.legacyStartCurve()) {
            return density == 0.0f ? (distance == 0.0f ? 50.0f : distance * 5.0f)
                    : (distance == 0.0f ? 0.1f : distance) * Math.max(2.0f - density, 0.01f);
        }
        float eased = density < 0.5 ? 4.0f * density * density * density
                : (float) (1.0 - Math.pow(-2.0f * density + 2.0f, 3.0) / 2.0);
        float factor = 0.001f + (1.0f - 0.001f) * eased;
        return distance == 0.0f ? 0.1f : distance * factor;
    }
    public float endDistance(float density, float distance) {
        return density == 0.0f ? distance * 5.0f : distance * Math.max(2.0f - density, 0.01f);
    }
}
