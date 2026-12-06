package dev.lunarmodules.modules.playtime;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudSettings;
import dev.lunarmodules.core.HudSize;
import dev.lunarmodules.core.HudPositionState;
import dev.lunarmodules.render.TextHudRenderer;
import java.util.Locale;
import java.util.Objects;
import java.util.Map;
import java.util.LinkedHashMap;

/** Process-session playtime, measured from the host's C_04728 initialization timestamp. */
public final class PlaytimeModule {
    public static final String ID = "PLAYTIME";
    public static final String MODULE_ID = "playtime";
    public static final String TIME_DISPLAY_OPTION = "timeDisplayOption";
    public static final String METADATA_PREVIEW = "12:34:56";
    public static final HudSize SIZE = new HudSize(10, 18, 22, 60, 80, 120);

    public enum TimeDisplay {
        DEFAULT("12:34:56", "%d:%02d:%02d", true, true, false),
        COMPACT_1("12:34", "%d:%02d", true, false, false),
        COMPACT_2("12:34:56.789", "%d:%02d:%02d.%03d", true, true, true),
        COMPACT_3("12:34:56:789", "%d:%02d:%02d:%03d", true, true, true),
        SPREAD_1("12 : 34 : 56", "%d : %02d : %02d", true, true, false),
        SPREAD_2("12 : 34", "%d : %02d", true, false, false),
        SPREAD_3("12 : 34 : 56 . 789", "%d : %02d : %02d . %03d", true, true, true),
        SPREAD_4("12 : 34 : 56 : 789", "%d : %02d : %02d : %03d", true, true, true),
        EASY_1("12h 34m", "%2dh %2dm", true, false, false),
        EASY_2("12h 34m 56s", "%2dh %2dm %02ds", true, true, false),
        EASY_3("12h 34m 56s 789ms", "%2dh %2dm %2ds %03dms", true, true, true),
        STOPWATCH("123.456s", "%d.%03ds", false, true, true),
        MILLISECONDS("12345ms", "%dms", false, false, true);

        private final String display;
        private final String pattern;
        private final boolean hours, seconds, milliseconds;

        TimeDisplay(String display, String pattern, boolean hours, boolean seconds, boolean milliseconds) {
            this.display = display; this.pattern = pattern;
            this.hours = hours; this.seconds = seconds; this.milliseconds = milliseconds;
        }

        public String id() { return name(); }
        @Override public String toString() { return display; }
        public String format(long time) { return format(time, Locale.getDefault()); }

        /** Preserves signed Java / and %, including the original 24-hour wrap. */
        public String format(long time, Locale locale) {
            if (hours) {
                long h = time / 3600000L % 24L, m = time / 60000L % 60L;
                if (!seconds) return String.format(locale, pattern, h, m);
                long s = time / 1000L % 60L;
                return milliseconds ? String.format(locale, pattern, h, m, s, time % 1000L)
                                    : String.format(locale, pattern, h, m, s);
            }
            if (!seconds) return String.format(locale, pattern, time);
            return milliseconds ? String.format(locale, pattern, time / 1000L, time % 1000L)
                                : String.format(locale, pattern, time / 1000L);
        }
    }

    public static final class Settings {
        public TimeDisplay timeDisplayOption = TimeDisplay.DEFAULT;
        public final HudSettings hud = new HudSettings(90, 46, Anchor.TOP_LEFT, SIZE);
        public Settings() { hud.staticBackgroundWidthOverride = text -> false; }
    }

    public record Input(long currentTimeMillis, long sessionStartMillis, Locale locale, boolean editor) {
        public Input { Objects.requireNonNull(locale); }
    }
    @FunctionalInterface public interface StateProvider { Input snapshot(); }
    @FunctionalInterface public interface ReplayValueProvider {
        /** Called with the exact original interception key "time" before formatting. */
        long intercept(String key, long liveValue);
    }
    public static final ReplayValueProvider LIVE = (key, value) -> value;

    private final Settings settings;
    private final TextHudRenderer renderer = new TextHudRenderer();
    private final HudPositionState position;

    public PlaytimeModule() { this(new Settings()); }
    public PlaytimeModule(Settings settings) {
        this.settings = Objects.requireNonNull(settings); position = new HudPositionState(settings.hud);
    }
    public Settings settings() { return settings; }

    /** Saves preferences and placement; the process initialization timestamp remains host state. */
    public Map<String, Object> save() {
        Map<String, Object> root = new LinkedHashMap<>(position.save(settings.hud));
        root.put("version", 26);
        if (settings.hud.enabled) root.put("enabled", true);
        Map<String, Object> options = HudPersistence.save(settings.hud, SIZE);
        HudPersistence.delta(options, TIME_DISPLAY_OPTION, settings.timeDisplayOption.id(), "DEFAULT");
        if (!options.isEmpty()) root.put("options", options);
        return root;
    }
    public void load(Map<String, Object> root) {
        HudPersistence.currentSchema(root);
        Map<String, Object> options = HudPersistence.object(root.get("options"));
        HudPersistence.load(settings.hud, SIZE, options);
        settings.hud.enabled = HudPersistence.bool(root, "enabled", false);
        Object mode = options.get(TIME_DISPLAY_OPTION);
        settings.timeDisplayOption = mode instanceof String s ? TimeDisplay.valueOf(s) : TimeDisplay.DEFAULT;
        position.load(settings.hud, root);
    }
    public void resetPosition() { position.resetOffsets(settings.hud); }

    public String value(Input input, ReplayValueProvider replay) {
        long time = replay.intercept("time", input.currentTimeMillis() - input.sessionStartMillis());
        return settings.timeDisplayOption.format(time, input.locale());
    }
    public String value(Input input) { return value(input, LIVE); }

    public TextHudRenderer.Layout render(HudCanvas canvas, StateProvider state,
                                         ReplayValueProvider replay, int width, int height) {
        return render(canvas, state.snapshot(), replay, width, height);
    }

    public TextHudRenderer.Layout render(HudCanvas canvas, Input input,
                                         ReplayValueProvider replay, int width, int height) {
        if (!settings.hud.enabled && !input.editor()) return null;
        return renderer.render(canvas, settings.hud, value(input, replay), width, height);
    }
}
