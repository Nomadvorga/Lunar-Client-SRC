package dev.lunarmodules.modules.clock;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudSettings;
import dev.lunarmodules.core.HudSize;
import dev.lunarmodules.render.TextHudRenderer;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.OptionalLong;
import java.util.TimeZone;
import java.util.function.LongSupplier;

/** Event-updated clock; rendering never advances time or reformats its cached text. */
public final class ClockModule {
    public static final String ID = "CLOCK";
    public static final String MODULE_ID = "clock";
    public static final HudSize SIZE = new HudSize(10, 18, 22, 46, 56, 62);
    public static final List<String> OPTION_KEYS = List.of("militaryTime", "showAmPm");

    public static final class Settings {
        public final HudSettings hud = new HudSettings(-10.0f, 10.0f, Anchor.TOP_RIGHT, SIZE);
        private boolean militaryTime = false;
        private boolean showAmPm = true;
        private Runnable amPmChanged;

        public boolean militaryTime() {
            return militaryTime;
        }

        /** The original has no immediate refresh listener on this option. */
        public void setMilitaryTime(boolean militaryTime) {
            this.militaryTime = militaryTime;
        }

        public boolean showAmPm() {
            return showAmPm;
        }

        /** A changed value refreshes immediately, even when militaryTime hides this option. */
        public void setShowAmPm(boolean showAmPm) {
            if (this.showAmPm != showAmPm) {
                this.showAmPm = showAmPm;
                if (amPmChanged != null) {
                    amPmChanged.run();
                }
            }
        }

        public boolean isShowAmPmOptionHidden() {
            return militaryTime;
        }
    }

    public record Inputs(long currentTimeMillis) {}

    @FunctionalInterface
    public interface ValueProvider {
        ValueProvider LIVE = (moduleId, key, liveValue) -> liveValue;
        long intercept(String moduleId, String key, long liveValue);
    }

    private final Settings settings;
    private final ValueProvider values;
    private final LongSupplier time;
    private final SimpleDateFormat hoursMinutes;
    private final SimpleDateFormat hoursMinutesAmPm;
    private final SimpleDateFormat militaryHoursMinutes;
    private final TextHudRenderer renderer = new TextHudRenderer();
    private String cachedValue;
    private Date date;

    /** SimpleDateFormat captures FORMAT locale and default timezone at construction. */
    public ClockModule() {
        this(new Settings(), ValueProvider.LIVE, System::currentTimeMillis,
                Locale.getDefault(Locale.Category.FORMAT), TimeZone.getDefault());
    }

    /** Deterministic locale/timezone/time providers for adapters and tests. */
    public ClockModule(Settings settings, ValueProvider values, LongSupplier time, Locale locale, TimeZone zone) {
        this.settings = Objects.requireNonNull(settings, "settings");
        this.values = Objects.requireNonNull(values, "values");
        this.time = Objects.requireNonNull(time, "time");
        Objects.requireNonNull(locale, "locale");
        Objects.requireNonNull(zone, "zone");
        hoursMinutes = formatter("h:mm", locale, zone);
        hoursMinutesAmPm = formatter("h:mm a", locale, zone);
        militaryHoursMinutes = formatter("HH:mm", locale, zone);
        if (settings.amPmChanged != null) {
            throw new IllegalArgumentException("Clock Settings already belong to a module");
        }
        // m_14855 installs a non-eager listener; constructing the module leaves its cache empty.
        settings.amPmChanged = this::update;
    }

    private static SimpleDateFormat formatter(String pattern, Locale locale, TimeZone zone) {
        SimpleDateFormat formatter = new SimpleDateFormat(pattern, locale);
        formatter.setTimeZone((TimeZone) zone.clone());
        return formatter;
    }

    public String getId() {
        return ID;
    }

    public Settings settings() {
        return settings;
    }

    /** Adapter entry point for the original C_04595 event. */
    public void tick() {
        update();
    }

    public void tick(Inputs inputs) {
        update(inputs);
    }

    public void update() {
        update(new Inputs(time.getAsLong()));
    }

    public void update(Inputs inputs) {
        Objects.requireNonNull(inputs, "inputs");
        if (date == null) {
            date = new Date();
        }
        date.setTime(values.intercept(ID, "time", inputs.currentTimeMillis()));
        if (settings.militaryTime()) {
            cachedValue = militaryHoursMinutes.format(date);
        } else if (settings.showAmPm()) {
            cachedValue = hoursMinutesAmPm.format(date);
        } else {
            cachedValue = hoursMinutes.format(date);
        }
    }

    /** Returns an empty string until the first event or changed-AM/PM-option callback. */
    public String value() {
        return cachedValue == null ? "" : cachedValue;
    }

    public OptionalLong lastTimeMillis() {
        return date == null ? OptionalLong.empty() : OptionalLong.of(date.getTime());
    }

    /** Original module-card preview, independent of the HUD cache and format settings. */
    public String preview() {
        return "[09:45 AM]";
    }

    /** Does not call update(), read the clock, or invoke replay interception. */
    public TextHudRenderer.Layout render(HudCanvas canvas, int viewportWidth, int viewportHeight) {
        String value = value();
        if (value.isEmpty()) {
            return null;
        }
        return renderer.render(canvas, settings.hud, value, viewportWidth, viewportHeight);
    }
}
