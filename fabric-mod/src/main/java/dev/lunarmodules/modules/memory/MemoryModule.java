package dev.lunarmodules.modules.memory;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudColor;
import dev.lunarmodules.core.HudSettings;
import dev.lunarmodules.core.HudSize;
import dev.lunarmodules.render.TextHudRenderer;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/** Heap memory string HUD, including its forced dynamic-width and usage-color policies. */
public final class MemoryModule {
    public static final String ID = "MEMORY";
    public static final String MODULE_ID = "memory";
    public static final HudSize SIZE = new HudSize(10, 18, 22, 46, 56, 62);
    public static final List<String> OPTION_KEYS = List.of(
            "displayMode", "colorBasedOnUsage", "lowMemColor", "medMemColor", "highMemColor");

    public enum DisplayMode {
        PERCENTAGE("percentage"), MEGABYTES("megabytes"), GIGABYTES("gigabytes");

        private final String id;

        DisplayMode(String id) {
            this.id = id;
        }

        public String id() {
            return id;
        }
    }

    public static final class Settings {
        public final HudSettings hud = new HudSettings(-10.0f, 50.0f, Anchor.TOP_RIGHT, SIZE);
        public DisplayMode displayMode = DisplayMode.PERCENTAGE;
        public boolean colorBasedOnUsage = false;
        public int lowMemColor = -65536;
        public int medMemColor = -256;
        public int highMemColor = -16711936;
        public HudColor lowMemColorEffect, medMemColorEffect, highMemColorEffect;

        public Settings() {
            // C_03207.m_15370 -> C_04307 builder.m_24285(false): forced FALSE.
            hud.staticBackgroundWidthOverride = text -> false;
        }

        public boolean isTextColorOptionHidden() {
            return colorBasedOnUsage;
        }

        public boolean isStaticBackgroundWidthOptionHidden() {
            return true;
        }

        public boolean isBackgroundWidthOptionHidden() {
            return true;
        }
    }

    /** Bytes use the Runtime API's meanings. Arithmetic intentionally keeps Java long overflow. */
    public record Inputs(long totalMemory, long freeMemory, long maxMemory) {
        public static Inputs currentRuntime() {
            Runtime runtime = Runtime.getRuntime();
            return new Inputs(runtime.totalMemory(), runtime.freeMemory(), runtime.maxMemory());
        }
    }

    @FunctionalInterface
    public interface InputProvider {
        Inputs snapshot();
    }

    /** Only the integer percentage is intercepted; MB/GB strings keep live byte counts. */
    @FunctionalInterface
    public interface ValueProvider {
        ValueProvider LIVE = (moduleId, key, liveValue) -> liveValue;
        int intercept(String moduleId, String key, int liveValue);
    }

    /** The original "memory" template receives exactly one already-formatted string. */
    @FunctionalInterface
    public interface TranslationProvider {
        String translate(String moduleId, String key, String value);
    }

    private final Settings settings;
    private final ValueProvider values;
    private final TranslationProvider translations;
    private final TextHudRenderer renderer = new TextHudRenderer();
    private int lastUsagePercentage;
    private String cachedValue;

    public MemoryModule(TranslationProvider translations) {
        this(new Settings(), ValueProvider.LIVE, translations);
    }

    public MemoryModule(Settings settings, ValueProvider values, TranslationProvider translations) {
        this.settings = Objects.requireNonNull(settings, "settings");
        this.values = Objects.requireNonNull(values, "values");
        this.translations = Objects.requireNonNull(translations, "translations");
    }

    public String getId() {
        return ID;
    }

    public Settings settings() {
        return settings;
    }

    /** String.format in the original reads the current FORMAT locale on every value call. */
    public String value(Inputs inputs) {
        return value(inputs, Locale.getDefault(Locale.Category.FORMAT));
    }

    public String value(InputProvider inputs) {
        return value(Objects.requireNonNull(inputs, "inputs").snapshot());
    }

    public String value(Inputs inputs, Locale locale) {
        Objects.requireNonNull(inputs, "inputs");
        Objects.requireNonNull(locale, "locale");
        long used = inputs.totalMemory() - inputs.freeMemory();
        long max = inputs.maxMemory();
        // Preserve lsub, lmul, ldiv, l2i and interception order, including /0 behavior.
        lastUsagePercentage = values.intercept(ID, "memory", (int) (used * 100L / max));
        String formatted = switch (settings.displayMode) {
            case PERCENTAGE -> lastUsagePercentage + "%";
            case MEGABYTES -> used / 1048576L + "/" + max / 1048576L + " MB";
            case GIGABYTES -> String.format(locale, "%.2f/%.2f GB", used / 1.073741824E9, max / 1.073741824E9);
        };
        cachedValue = translations.translate(ID, "memory", formatted);
        return cachedValue;
    }

    public int lastUsagePercentage() {
        return lastUsagePercentage;
    }

    public String cachedValue() {
        return cachedValue;
    }

    /** Source names refer to remaining memory: high usage selects lowMemColor. */
    public int textColor() {
        if (!settings.colorBasedOnUsage) {
            return settings.hud.textColor;
        }
        if (lastUsagePercentage >= 75) {
            return settings.lowMemColor;
        }
        return lastUsagePercentage >= 50 ? settings.medMemColor : settings.highMemColor;
    }

    /** Select the same complete color setting, including its optional animation provider. */
    public HudColor textColorEffect() {
        if (!settings.colorBasedOnUsage) {
            return settings.hud.textColorEffect;
        }
        if (lastUsagePercentage >= 75) {
            return settings.lowMemColorEffect;
        }
        return lastUsagePercentage >= 50 ? settings.medMemColorEffect : settings.highMemColorEffect;
    }

    public TextHudRenderer.Layout render(HudCanvas canvas, Inputs inputs, int viewportWidth, int viewportHeight) {
        value(inputs);
        return renderCached(canvas, viewportWidth, viewportHeight);
    }

    public TextHudRenderer.Layout render(HudCanvas canvas, Inputs inputs, Locale locale, int viewportWidth, int viewportHeight) {
        value(inputs, locale);
        return renderCached(canvas, viewportWidth, viewportHeight);
    }

    public TextHudRenderer.Layout renderCached(HudCanvas canvas, int viewportWidth, int viewportHeight) {
        if (cachedValue == null || cachedValue.isEmpty()) {
            return null;
        }
        // Placement uses the previous frame's dimensions, keyed by this persistent HUD.
        // Select the full usage color independently of the saved ordinary text color.
        return renderer.render(canvas, settings.hud, cachedValue, viewportWidth, viewportHeight,
                textColor(), textColorEffect());
    }
}
