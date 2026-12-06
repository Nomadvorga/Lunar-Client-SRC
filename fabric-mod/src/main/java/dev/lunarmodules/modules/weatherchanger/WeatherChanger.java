package dev.lunarmodules.modules.weatherchanger;

import dev.lunarmodules.core.ChromaColor;
import dev.lunarmodules.core.HudColor;
import java.awt.Color;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.LongSupplier;

/** The actual source module has no registered callbacks or precipitation compositor. */
public final class WeatherChanger {
    public static final String ID = "WEATHER_CHANGER";
    public enum Mode {
        NATURAL("natural"), CLEAR("clear"), RAIN("rain"), SNOW("snow");
        private final String id;
        Mode(String id) { this.id = id; }
        public String id() { return id; }
        public String displayName(Translations translations) { return translations.translate("settings", id); }
    }
    @FunctionalInterface public interface Translations { String translate(String path, String key); }
    public record RainColor(int argb, boolean chroma, int chromaSpeed, ChromaColor.Type chromaType) {
        public RainColor { range(chromaSpeed, 1, 100, "chromaSpeed"); Objects.requireNonNull(chromaType); }
        public static RainColor defaults() { return new RainColor(-1, false, 40, ChromaColor.Type.WAVE); }
        public HudColor effect(float scaledWidth, float scaledHeight, LongSupplier sourceNanos) {
            if (!chroma) return ignored -> argb;
            // C_02748.m_12777 uses Color.RGBtoHSB and keeps alpha separate.
            float red=(argb>>>16&255)/255.0F,green=(argb>>>8&255)/255.0F,blue=(argb&255)/255.0F;
            float[] hsb = Color.RGBtoHSB((int)(red*255.0F), (int)(green*255.0F), (int)(blue*255.0F), null);
            return new ChromaColor(chromaType, chromaSpeed, (argb >>> 24 & 255) / 255.0F,
                    hsb[1], hsb[2], scaledWidth, scaledHeight, Objects.requireNonNull(sourceNanos));
        }
        Map<String, Object> save() {
            Map<String, Object> m = new LinkedHashMap<>();
            if (argb != -1) m.put("value", argb);
            if (chroma) m.put("chroma", true);
            if (chromaSpeed != 40) m.put("chromaSpeed", chromaSpeed);
            if (chromaType != ChromaColor.Type.WAVE) m.put("chromaType", chromaType.name().toLowerCase(java.util.Locale.ROOT));
            return m;
        }
    }
    public record Settings(Mode weatherMode, float rainStrength, RainColor rainColor, boolean thunderStorm,
                           boolean playThunderSound, float lightningFreq, float lightningRadiusXZ, float lightningOffsetY) {
        public Settings {
            Objects.requireNonNull(weatherMode); Objects.requireNonNull(rainColor);
            range(rainStrength, 0.0F, 1.0F, "rainStrength");
            range(lightningFreq, 1.0F, 20.0F, "lightningFreq");
            range(lightningRadiusXZ, 8.0F, 512.0F, "lightningRadiusXZ");
            range(lightningOffsetY, -64.0F, 64.0F, "lightningOffsetY");
        }
        public static Settings defaults() { return new Settings(Mode.CLEAR, 1.0F, RainColor.defaults(), false, true, 1.0F, 128.0F, 0.0F); }
    }
    public record UiOption(String id, String parent, boolean hidden) {}
    /** Read by real version hooks. This is data, not an invented weather event or timing policy. */
    public record NativeOptions(boolean enabled, Settings settings) {}

    private boolean enabled;
    private Settings saved = Settings.defaults();
    private Settings override;
    private List<String> loadErrors = List.of();
    public boolean enabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }
    public boolean recordsOptionsForRewind() { return true; }
    public List<String> eventOwners() { return List.of(); }
    public Settings settings() { return saved; }
    public List<String> loadErrors() { return loadErrors; }
    public Settings effectiveSettings() { return override == null ? saved : override; }
    public void updateSettings(Settings settings) { saved = Objects.requireNonNull(settings); }
    public void overrideSettings(Settings settings) { override = settings; }
    public NativeOptions nativeOptions() { return new NativeOptions(enabled, effectiveSettings()); }

    /** m_16797 deliberately does not check isEnabled and does not special-case NATURAL. */
    public float rainStrength() { return effectiveSettings().weatherMode() == Mode.CLEAR ? 0.0F : effectiveSettings().rainStrength(); }
    /** m_16798. Strict > 0 retains negative-zero and NaN behavior of the original fcmpl path. */
    public boolean precipitationActive(float naturalStrength) {
        if (!enabled) return false;
        return switch (effectiveSettings().weatherMode()) {
            case RAIN, SNOW -> true;
            case NATURAL -> naturalStrength > 0.0F;
            case CLEAR -> false;
        };
    }
    /** There is no fallback: none of the original JAR's classes supplies these version hooks. */
    public void renderNativeWeather() {
        throw new UnsupportedOperationException("Original JAR lacks the version-specific precipitation/lightning consumer of WeatherChanger; provide actual Minecraft hooks using nativeOptions(), rainStrength(), and precipitationActive().");
    }
    public List<UiOption> uiOptions() {
        Settings s = effectiveSettings();
        return List.of(new UiOption("weatherMode", null, false),
                new UiOption("rainStrength", null, s.weatherMode() == Mode.CLEAR),
                new UiOption("rainColor", null, s.weatherMode() == Mode.CLEAR),
                new UiOption("thunderStorm", null, false),
                new UiOption("playThunderSound", "thunderStorm", !s.thunderStorm()),
                new UiOption("lightningFreq", "thunderStorm", !s.thunderStorm()),
                new UiOption("lightningRadiusXZ", "thunderStorm", !s.thunderStorm()),
                new UiOption("lightningOffsetY", "thunderStorm", !s.thunderStorm()));
    }
    /** Original option object; sparse default elision, including nested color children. */
    public Map<String, Object> saveOptions() {
        Settings s = saved, d = Settings.defaults();
        Map<String, Object> m = new LinkedHashMap<>();
        put(m, "weatherMode", s.weatherMode().id(), d.weatherMode().id());
        put(m, "rainStrength", s.rainStrength(), d.rainStrength());
        Map<String, Object> color = s.rainColor().save();
        if (!color.isEmpty()) m.put("rainColor", color);
        put(m, "thunderStorm", s.thunderStorm(), d.thunderStorm());
        put(m, "playThunderSound", s.playThunderSound(), d.playThunderSound());
        put(m, "lightningFreq", s.lightningFreq(), d.lightningFreq());
        put(m, "lightningRadiusXZ", s.lightningRadiusXZ(), d.lightningRadiusXZ());
        put(m, "lightningOffsetY", s.lightningOffsetY(), d.lightningOffsetY());
        return m;
    }
    public void loadOptions(Map<String, ?> m) {
        OptionLoad load = new OptionLoad(); Settings old = saved;
        saved = new Settings(load.read(m,"weatherMode",Mode.CLEAR,old.weatherMode(),WeatherChanger::mode),
                load.read(m,"rainStrength",1.0F,old.rainStrength(),v -> OptionLoad.decimal(v,0.0F,1.0F)),
                color(m.get("rainColor"),old.rainColor(),load),
                load.read(m,"thunderStorm",false,old.thunderStorm(),OptionLoad::bool),
                load.read(m,"playThunderSound",true,old.playThunderSound(),OptionLoad::bool),
                load.read(m,"lightningFreq",1.0F,old.lightningFreq(),v -> OptionLoad.decimal(v,1.0F,20.0F)),
                load.read(m,"lightningRadiusXZ",128.0F,old.lightningRadiusXZ(),v -> OptionLoad.decimal(v,8.0F,512.0F)),
                load.read(m,"lightningOffsetY",0.0F,old.lightningOffsetY(),v -> OptionLoad.decimal(v,-64.0F,64.0F)));
        loadErrors = load.errors();
    }
    public void resetOptions() { saved = new Settings(saved.weatherMode(),saved.rainStrength(),RainColor.defaults(),saved.thunderStorm(),
            saved.playThunderSound(),saved.lightningFreq(),saved.lightningRadiusXZ(),saved.lightningOffsetY()); loadOptions(Map.of()); }
    private RainColor color(Object o,RainColor old,OptionLoad load) {
        if (o == null) return new RainColor(-1,old.chroma(),old.chromaSpeed(),old.chromaType());
        if (!(o instanceof Map<?,?> m)) {
            int value=load.read(Map.of("rainColor",o),"rainColor",-1,old.argb(),OptionLoad::color);
            return new RainColor(value,old.chroma(),old.chromaSpeed(),old.chromaType());
        }
        return new RainColor(m.get("value")==null ? old.argb() : load.read(m,"value",-1,old.argb(),OptionLoad::color),
                load.read(m,"chroma",false,old.chroma(),OptionLoad::bool),
                load.read(m,"chromaSpeed",40,old.chromaSpeed(),v -> OptionLoad.integer(v,1,100)),
                load.read(m,"chromaType",ChromaColor.Type.WAVE,old.chromaType(),v -> {
                    if(v instanceof Number) return ChromaColor.Type.values()[OptionLoad.integer(v,0,1)];
                    if("wave".equals(v)) return ChromaColor.Type.WAVE;
                    if("shift".equals(v)) return ChromaColor.Type.SHIFT;
                    throw new IllegalArgumentException("Unknown chromaType " + v);
                }));
    }
    private static Mode mode(Object v) {
        if (v == null) return Mode.CLEAR;
        for (Mode m : Mode.values()) if (m.id().equals(v) || v instanceof Number n && n.intValue() == m.ordinal()) return m;
        throw new IllegalArgumentException("Invalid weatherMode: " + v);
    }
    private static void put(Map<String, Object> m, String k, Object v, Object d) { if (!v.equals(d)) m.put(k, v); }
    private static void range(float v, float lo, float hi, String id) {
        if (Float.compare(v, lo) < 0 || Float.compare(v, hi) > 0) throw new IllegalArgumentException(id + " outside " + lo + ".." + hi);
    }
}
