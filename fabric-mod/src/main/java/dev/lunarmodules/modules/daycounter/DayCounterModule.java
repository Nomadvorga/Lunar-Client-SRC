package dev.lunarmodules.modules.daycounter;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudSettings;
import dev.lunarmodules.core.HudSize;
import dev.lunarmodules.core.HudPositionState;
import dev.lunarmodules.render.TextHudRenderer;
import java.util.Objects;
import java.util.Map;
import java.util.LinkedHashMap;

/** Portable DayCounter and its C_03110 HUD. The host supplies world and translation state. */
public final class DayCounterModule {
    public static final String ID = "DAY_COUNTER";
    public static final String MODULE_ID = "day-counter";
    public static final String USE_WORLD_TYPE = "useWorldType";
    public static final HudSize SIZE = new HudSize(10, 18, 22, 46, 56, 62);

    public static final class Settings {
        public boolean useWorldType = false;
        public final HudSettings hud = new HudSettings(0, 0, Anchor.TOP_CENTER, SIZE);
        public Settings() { hud.staticBackgroundWidthOverride = text -> false; }
    }

    /** worldInfoPresent is required even when useWorldType selects dayTime. */
    public record Input(boolean worldPresent, boolean worldInfoPresent,
                        long dayTime, long gameTime, boolean editor) {}

    @FunctionalInterface
    public interface StateProvider { Input snapshot(); }

    @FunctionalInterface
    public interface TranslationProvider {
        /** Original module-local keys are exactly "day" and "days". */
        String translate(String key, long days);
    }

    private final Settings settings;
    private final TextHudRenderer renderer = new TextHudRenderer();
    private final HudPositionState position;

    public DayCounterModule() { this(new Settings()); }
    public DayCounterModule(Settings settings) {
        this.settings = Objects.requireNonNull(settings); position = new HudPositionState(settings.hud);
    }
    public Settings settings() { return settings; }

    /** Current normalized module document. World time is supplied each frame and is never saved. */
    public Map<String, Object> save() {
        Map<String, Object> root = new LinkedHashMap<>(position.save(settings.hud));
        root.put("version", 26);
        if (settings.hud.enabled) root.put("enabled", true);
        Map<String, Object> options = HudPersistence.save(settings.hud, SIZE);
        HudPersistence.delta(options, USE_WORLD_TYPE, settings.useWorldType, false);
        if (!options.isEmpty()) root.put("options", options);
        return root;
    }
    public void load(Map<String, Object> root) {
        HudPersistence.currentSchema(root);
        Map<String, Object> options = HudPersistence.object(root.get("options"));
        HudPersistence.load(settings.hud, SIZE, options);
        settings.hud.enabled = HudPersistence.bool(root, "enabled", false);
        settings.useWorldType = HudPersistence.bool(options, USE_WORLD_TYPE, false);
        position.load(settings.hud, root);
    }
    /** C_04309.m_15827 restores offsets only; it does not reset the selected anchor. */
    public void resetPosition() { position.resetOffsets(settings.hud); }

    /** Null means the original HUD has no value to paint. Division truncates toward zero. */
    public String value(Input input, TranslationProvider translations) {
        Objects.requireNonNull(input);
        Objects.requireNonNull(translations);
        if (!input.worldPresent() || !input.worldInfoPresent()) {
            return input.editor() ? translations.translate("days", 21L) : null;
        }
        long days = (settings.useWorldType ? input.dayTime() : input.gameTime()) / 24000L;
        return translations.translate(days == 1L ? "day" : "days", days);
    }

    public TextHudRenderer.Layout render(HudCanvas canvas, StateProvider state,
                                         TranslationProvider translations, int width, int height) {
        return render(canvas, state.snapshot(), translations, width, height);
    }

    /** Caller supplies the game's global visibility gate; editor previews bypass enabled. */
    public TextHudRenderer.Layout render(HudCanvas canvas, Input input,
                                         TranslationProvider translations, int width, int height) {
        if (!settings.hud.enabled && !input.editor()) return null;
        String text = value(input, translations);
        if (text == null || text.isEmpty()) return null;
        return renderer.render(canvas, settings.hud, text, width, height);
    }
}
