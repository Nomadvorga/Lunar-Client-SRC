package dev.lunarmodules.modules.fps;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudSettings;
import dev.lunarmodules.core.HudSize;
import dev.lunarmodules.render.TextHudRenderer;
import java.util.List;
import java.util.Objects;

/** Portable implementation of the original FPS module and its string HUD. */
public final class FpsModule {
    public static final String ID = "FPS";
    public static final String MODULE_ID = "fps";
    public static final HudSize SIZE = new HudSize(10, 18, 22, 50, 56, 62);
    public static final List<String> OPTION_KEYS = List.of("reverseOrder");

    public static final class Settings {
        public final HudSettings hud = new HudSettings(70.0f, 46.0f, Anchor.TOP_LEFT, SIZE);
        public boolean reverseOrder = false;
    }

    /** No clamping: the original forwards the signed debug FPS integer unchanged. */
    public record Inputs(int debugFps) {}

    @FunctionalInterface
    public interface InputProvider {
        Inputs snapshot();
    }

    /** Adapter for C_04270.m_24080 / C_03143.m_15998, including replay recording. */
    @FunctionalInterface
    public interface ValueProvider {
        ValueProvider LIVE = (moduleId, key, liveValue) -> liveValue;
        int intercept(String moduleId, String key, int liveValue);
    }

    /** Resolve the original module template; keys are exactly "fps" and "reverse". */
    @FunctionalInterface
    public interface TranslationProvider {
        String translate(String moduleId, String key, int value);
    }

    private final Settings settings;
    private final ValueProvider values;
    private final TranslationProvider translations;
    private final TextHudRenderer renderer = new TextHudRenderer();
    private String cachedValue;
    private int lastFps;

    public FpsModule(TranslationProvider translations) {
        this(new Settings(), ValueProvider.LIVE, translations);
    }

    public FpsModule(Settings settings, ValueProvider values, TranslationProvider translations) {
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

    /** Matches the original value supplier; the editor/preview flag does not affect FPS. */
    public String value(Inputs inputs) {
        Objects.requireNonNull(inputs, "inputs");
        // The template is selected before the live/replay value call in the bytecode.
        String template = settings.reverseOrder ? "reverse" : "fps";
        lastFps = values.intercept(ID, "fps", inputs.debugFps());
        cachedValue = translations.translate(ID, template, lastFps);
        return cachedValue;
    }

    public String value(InputProvider inputs) {
        return value(Objects.requireNonNull(inputs, "inputs").snapshot());
    }

    public int lastFps() {
        return lastFps;
    }

    public String cachedValue() {
        return cachedValue;
    }

    /** Fetch and paint one frame. The caller supplies the module/game visibility gate. */
    public TextHudRenderer.Layout render(HudCanvas canvas, Inputs inputs, int viewportWidth, int viewportHeight) {
        value(inputs);
        return renderCached(canvas, viewportWidth, viewportHeight);
    }

    /** Paint the last value-validation result, matching the original two-phase renderer. */
    public TextHudRenderer.Layout renderCached(HudCanvas canvas, int viewportWidth, int viewportHeight) {
        if (cachedValue == null || cachedValue.isEmpty()) {
            return null;
        }
        return renderer.render(canvas, settings.hud, cachedValue, viewportWidth, viewportHeight);
    }
}
