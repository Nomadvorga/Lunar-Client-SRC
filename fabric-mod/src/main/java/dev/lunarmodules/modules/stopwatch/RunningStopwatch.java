package dev.lunarmodules.modules.stopwatch;

import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudSettings;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/** Elapsed-time child C_03217. The original has no lap operation or lap collection. */
public final class RunningStopwatch {
    public static final class Settings {
        public String stopwatchName = "New Stopwatch";
        public boolean useCustomFormat = false;
        public TimeDisplay timeDisplayOption = TimeDisplay.DEFAULT;
        public String customFormat = "HH:mm:ss";
        public StopwatchModule.KeyBind stopwatchKeybind = StopwatchModule.KeyBind.NONE;
        public boolean resetEveryStart = true;
        public final HudSettings hud;
        Settings(int index, boolean enabled) {
            index %= 100;
            hud = new HudSettings(10f + index / 10 * 56, 30f + index % 10 * 18,
                                  Anchor.TOP_RIGHT, StopwatchModule.CHILD_SIZE);
            hud.enabled = enabled; hud.staticBackgroundWidth = false;
        }
    }

    private final String id;
    private final boolean persistent;
    private final boolean defaultEnabled;
    private final Settings settings;
    private boolean running = false, hideWhenStopped = false, serverOverride = false, removed = false;
    private long startTime = -1L, accumulated = 0L;

    RunningStopwatch(String id, int index, boolean enabled, boolean persistent) {
        this.id = Objects.requireNonNull(id); this.persistent = persistent;
        defaultEnabled = enabled;
        settings = new Settings(index, enabled);
    }
    public String id() { return id; }
    public Settings settings() { return settings; }
    public boolean persistent() { return persistent; }
    boolean defaultEnabled() { return defaultEnabled; }
    public boolean running() { return running; }
    public boolean hideWhenStopped() { return hideWhenStopped; }
    public boolean serverOverride() { return serverOverride; }
    public boolean removed() { return removed; }
    public long elapsed(long now) { return running ? accumulated + now - startTime : accumulated; }

    /** No guard: repeated direct start/stop calls preserve the original helper's arithmetic. */
    public void start(long now) { running = true; startTime = now; if (settings.resetEveryStart) accumulated = 0; }
    public void stop(long now) { running = false; accumulated += now - startTime; }
    public void reset() { running = false; startTime = -1L; accumulated = 0; }
    public void setEnabled(boolean enabled) { settings.hud.enabled = enabled; if (!enabled) reset(); }
    void parentDisabled() { reset(); }
    void removeBindings() { removed = true; }
    public void toggleKey(long now, boolean overridePresent, boolean effectiveEnabled) {
        if (!removed && !overridePresent && !serverOverride && effectiveEnabled) {
            if (running) stop(now); else start(now);
        }
    }
    public void configure(String name, boolean resetEveryStart, String customFormat,
                          boolean serverOwned, boolean hideWhenStopped) {
        settings.stopwatchName = Objects.requireNonNull(name); settings.resetEveryStart = resetEveryStart;
        if (customFormat != null && !customFormat.isEmpty()) {
            settings.useCustomFormat = true;
            // 256 is the original text widget's limit, not a programmatic setter clamp.
            settings.customFormat = customFormat;
        }
        this.hideWhenStopped = hideWhenStopped;
        if (serverOwned) serverOverride = true;
    }
    public String format(long time, Locale locale, DurationFormatter custom) {
        time = Math.max(time, 0L);
        if (!settings.useCustomFormat) return settings.timeDisplayOption.format(time, locale);
        try { return custom.format(time, settings.customFormat); }
        catch (DurationFormatter.UnresolvedFormatException e) { throw e; }
        catch (Exception e) { return "Format Error"; }
    }
    public List<String> lines(long now, boolean editor, Locale locale, DurationFormatter custom) {
        if (!running && hideWhenStopped && !editor) return null;
        String time = format(elapsed(now), locale, custom);
        return editor ? List.of(time, settings.stopwatchName) : List.of(time);
    }
}
