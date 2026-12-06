package dev.lunarmodules.modules.stopwatch;

import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudSettings;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/** Countdown child C_03216, including the separate server suspend/resume operations. */
public final class Timer {
    public static final class Settings {
        public String timerName = "New Timer";
        public StopwatchModule.KeyBind startStopTimerKey = StopwatchModule.KeyBind.NONE;
        public StopwatchModule.KeyBind pauseTimerKey = StopwatchModule.KeyBind.NONE;
        private int hours = 0, minutes = 0, seconds = 0;
        public boolean loopOnEnd = false, useCustomFormat = false;
        public TimeDisplay timeDisplayOption = TimeDisplay.DEFAULT;
        public String customFormat = "HH:mm:ss";
        public boolean showTitleAction = false;
        public String titleText = "";
        public boolean desktopNotification = false, ingameNotification = false, playSound = false;
        public final HudSettings hud;
        Settings(int index, boolean enabled) {
            index %= 100;
            hud = new HudSettings(-10f - index / 10 * 56, 30f + index % 10 * 18,
                                  Anchor.TOP_RIGHT, StopwatchModule.CHILD_SIZE);
            hud.enabled = enabled;
            hud.staticBackgroundWidth = false;
        }
        public int hours() { return hours; }
        public int minutes() { return minutes; }
        public int seconds() { return seconds; }
        public void hours(int value) { hours = Math.max(0, Math.min(23, value)); }
        public void minutes(int value) { minutes = Math.max(0, Math.min(59, value)); }
        public void seconds(int value) { seconds = Math.max(0, Math.min(59, value)); }
    }

    private final String id;
    private final boolean persistent;
    private final boolean defaultEnabled;
    private final Settings settings;
    private long endTime = 0, pausedAt = 0, savedRemaining = 0;
    private boolean paused = false, hideWhenStopped = true, serverOverride = false, removed = false;

    Timer(String id, int index, boolean enabled, boolean persistent, boolean factoryMinute) {
        this.id = Objects.requireNonNull(id); this.persistent = persistent;
        defaultEnabled = enabled;
        settings = new Settings(index, enabled);
        if (factoryMinute) settings.minutes(1);
    }
    public String id() { return id; }
    public Settings settings() { return settings; }
    public boolean persistent() { return persistent; }
    boolean defaultEnabled() { return defaultEnabled; }
    public boolean running() { return endTime != 0L; }
    public boolean paused() { return paused; }
    public boolean hideWhenStopped() { return hideWhenStopped; }
    public boolean serverOverride() { return serverOverride; }
    public boolean removed() { return removed; }
    public long savedRemaining() { return savedRemaining; }
    public long configuredDuration() {
        long seconds = settings.hours * 3600L + settings.minutes * 60L + settings.seconds;
        return Math.max(seconds, 1L) * 1000L;
    }

    /** m_16835: restarts the entire configured duration. */
    public void start(long now) { endTime = now + configuredDuration(); savedRemaining = 0; paused = false; }
    /** m_16836: deliberately leaves paused and pausedAt unchanged. */
    public void stop() { endTime = 0; savedRemaining = 0; }
    /** m_16837: restores a positive saved remainder, otherwise restarts the configured duration. */
    public void resumeSaved(long now) {
        endTime = now + (savedRemaining > 0 ? savedRemaining : configuredDuration());
        savedRemaining = 0; paused = false;
    }
    /** m_16838: server suspension is different from pause and from stop. */
    public void suspend(long now) {
        if (running()) savedRemaining = remaining(now);
        endTime = 0; paused = false; pausedAt = 0;
    }
    /** m_16839. */
    public void clear() { endTime = 0; savedRemaining = 0; paused = false; pausedAt = 0; }
    public void togglePause(long now) { if (paused) unpause(now); else pause(now); }
    public void pause(long now) { paused = true; pausedAt = now; }
    public void unpause(long now) { endTime += now - pausedAt; paused = false; pausedAt = 0; }
    public long remaining(long now) {
        if (!running()) return 0;
        return Math.max(endTime - (paused ? pausedAt : now), 0L);
    }
    public boolean finished(long now) { return running() && !paused && endTime <= now; }
    public void setEnabled(boolean enabled) { settings.hud.enabled = enabled; if (!enabled) stop(); }
    void parentDisabled() { stop(); }
    void removeBindings() { removed = true; }

    /** Original callback gates: present override blocks controls regardless of its boolean value. */
    public void startStopKey(long now, boolean overridePresent, boolean effectiveEnabled) {
        if (!removed && !overridePresent && !serverOverride && effectiveEnabled) {
            if (running()) stop(); else start(now);
        }
    }
    public void pauseKey(long now, boolean overridePresent) {
        if (!removed && !overridePresent && !serverOverride && running()) togglePause(now);
    }

    public void configure(String name, int hours, int minutes, int seconds, boolean loop,
                          String customFormat, String title, boolean ingameNotification,
                          boolean serverOwned, boolean hideWhenStopped) {
        settings.timerName = Objects.requireNonNull(name);
        settings.hours(hours); settings.minutes(minutes); settings.seconds(seconds); settings.loopOnEnd = loop;
        if (customFormat != null && !customFormat.isEmpty()) {
            settings.useCustomFormat = true; settings.customFormat = customFormat;
        }
        if (title != null && !title.isEmpty()) { settings.showTitleAction = true; settings.titleText = title; }
        settings.ingameNotification = ingameNotification;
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

    /** C_03216.m_16833: only a stopped editor timer includes its name. */
    public List<String> lines(long now, boolean editor, Locale locale, DurationFormatter custom) {
        if (running()) return List.of(format(remaining(now), locale, custom));
        if (!editor && hideWhenStopped) return null;
        String time = format(savedRemaining > 0 ? savedRemaining : configuredDuration(), locale, custom);
        return editor ? List.of(time, settings.timerName) : List.of(time);
    }
}
