package dev.lunarmodules.modules.stopwatch;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.HudSize;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/** Stopwatch2: ordered child ownership, completion actions, title queue, and persistence. */
public final class StopwatchModule {
    public static final String ID = "STOPWATCH", MODULE_ID = "stopwatch";
    public static final HudSize CHILD_SIZE = new HudSize(10, 18, 22, 44, 56, 120);
    public static final class Settings { public boolean enabled = false; }
    public record Input(long systemTimeMillis, boolean playerPresent, boolean editor, Locale locale) {
        public Input { Objects.requireNonNull(locale); }
    }
    @FunctionalInterface public interface StateProvider { Input snapshot(); }
    @FunctionalInterface public interface TranslationProvider { String translate(String key, Object... arguments); }
    public interface ChildStateProvider {
        boolean overridePresent(String id);
        /** Effective state includes parent, module preference, server permission and host context. */
        boolean effectiveEnabled(String id);
    }
    public record KeyBind(String value, boolean shift, boolean control, boolean alt) {
        public static final KeyBind NONE = new KeyBind("KEY_NONE", false, false, false);
        public KeyBind { Objects.requireNonNull(value); }
        boolean accepts(KeyInput event) {
            return !value.equals("KEY_NONE") && value.equals(event.value()) && event.down()
                && (!shift || event.shift()) && (!control || event.control()) && (!alt || event.alt());
        }
    }
    /** DOWN events include native repeat events; do not infer a synthetic rising edge. */
    public record KeyInput(String value, boolean down, boolean shift, boolean control,
                           boolean alt, boolean screenOpen) {}
    public enum EffectKind { SOUND, DESKTOP_NOTIFICATION, INGAME_NOTIFICATION }
    /** Desktop effects are submitted asynchronously by the adapter, matching runAsync. */
    public record Effect(EffectKind kind, String title, String description) {
        /** Chat.f_09119 selects these IDs using the host Minecraft version predicate. */
        public String soundId(boolean legacyVersion) {
            return kind == EffectKind.SOUND
                ? legacyVersion ? "minecraft:random.orb" : "minecraft:entity.experience_orb.pickup" : null;
        }
    }
    public record NotificationVisibility(boolean desktop, boolean ingame) {}
    public record TitleState(String ampersandText, int remainingTicks, int fadeInTicks,
                             int stayTicks, int fadeOutTicks) {}
    public record RenderedChild(String id, StopwatchHudRenderer.Layout layout) {}
    public record TitleRenderInput(float partialTick, boolean sameAsGameTitle, float gameTitleScale,
                                   Integer titleColorOverride) {}
    @FunctionalInterface public interface TitleTextProvider {
        /** C_00713 ampersand parser + C_00148 text conversion. Return host-formatted canvas text. */
        String fromAmpersand(String text);
        /** Modern font bridges use the component's root RGB when no interceptor changes white. */
        default int rootColor(String convertedText) { return 0xffffff; }
    }

    private final Settings settings = new Settings();
    private final Map<String, Timer> timers = new LinkedHashMap<>();
    private final Map<String, RunningStopwatch> stopwatches = new LinkedHashMap<>();
    private final List<Object> children = new ArrayList<>();
    private final Set<String> queuedTitles = new LinkedHashSet<>();
    private final StopwatchHudRenderer renderer = new StopwatchHudRenderer();
    private final DurationFormatter durationFormatter;
    private int titleTicks = -1;
    private String title = null;
    private boolean migrated = false;
    private Runnable resetListener;
    private int saveRequests = 0;

    public StopwatchModule() { this(DurationFormatter.PORTABLE); }
    public StopwatchModule(DurationFormatter formatter) { durationFormatter = Objects.requireNonNull(formatter); }
    public Settings settings() { return settings; }
    public Map<String, Timer> timers() { return Collections.unmodifiableMap(timers); }
    public Map<String, RunningStopwatch> stopwatches() { return Collections.unmodifiableMap(stopwatches); }
    public boolean migrated() { return migrated; }
    public void setMigrated(boolean value) { migrated = value; }
    public void onReset(Runnable listener) { resetListener = listener; }
    /** Drain this count into the host config-save scheduler (C_02046.m_09642). */
    public int takeSaveRequests() { int count = saveRequests; saveRequests = 0; return count; }

    /** Factory corresponding to C_03216.m_16849; the supplied ID is already complete. */
    public Timer createTimer(String id, boolean enabled, boolean persistent) {
        return new Timer(id, timers.size(), enabled, persistent, true);
    }
    public RunningStopwatch createStopwatch(String id, boolean enabled, boolean persistent) {
        return new RunningStopwatch(id, stopwatches.size(), enabled, persistent);
    }
    public boolean add(Timer timer) {
        if (timers.putIfAbsent(timer.id(), timer) != null) return false;
        children.add(timer); return true;
    }
    public boolean add(RunningStopwatch stopwatch) {
        if (stopwatches.putIfAbsent(stopwatch.id(), stopwatch) != null) return false;
        children.add(stopwatch); return true;
    }
    public Timer addTimer(long systemTimeMillis) {
        Timer timer = createTimer("STOPWATCH_TIMER_" + systemTimeMillis, true, true);
        add(timer); saveRequests++; return timer;
    }
    public RunningStopwatch addStopwatch(long systemTimeMillis) {
        RunningStopwatch stopwatch = createStopwatch("STOPWATCH_" + systemTimeMillis, true, true);
        add(stopwatch); saveRequests++; return stopwatch;
    }
    public void removeTimer(String id) {
        Timer timer = timers.remove(id);
        if (timer != null) { timer.removeBindings(); children.remove(timer); }
        saveRequests++;
    }
    public void removeStopwatch(String id) {
        RunningStopwatch stopwatch = stopwatches.remove(id);
        if (stopwatch != null) { stopwatch.removeBindings(); children.remove(stopwatch); }
        saveRequests++;
    }
    public void setEnabled(boolean enabled) {
        settings.enabled = enabled;
        if (!enabled) {
            // Stopwatch2.m_14963 + child disable propagation in C_04305.m_24238.
            timers.values().forEach(Timer::parentDisabled);
            stopwatches.values().forEach(RunningStopwatch::parentDisabled);
        }
    }
    public void reset() { clearChildren(); saveRequests++; }
    void clearChildren() {
        timers.values().forEach(Timer::removeBindings);
        stopwatches.values().forEach(RunningStopwatch::removeBindings);
        timers.clear(); stopwatches.clear(); children.clear();
        queuedTitles.clear(); title = null; titleTicks = -1;
        if (resetListener != null) resetListener.run();
    }

    public void key(KeyInput event, long now, ChildStateProvider state) {
        if (event.screenOpen()) return; // C_02706 defaults: no key dispatch with a screen open.
        for (Object child : children) {
            if (child instanceof Timer timer) {
                if (timer.settings().startStopTimerKey.accepts(event))
                    timer.startStopKey(now, state.overridePresent(timer.id()), state.effectiveEnabled(timer.id()));
                if (timer.settings().pauseTimerKey.accepts(event))
                    timer.pauseKey(now, state.overridePresent(timer.id()));
            } else if (child instanceof RunningStopwatch stopwatch
                       && stopwatch.settings().stopwatchKeybind.accepts(event)) {
                stopwatch.toggleKey(now, state.overridePresent(stopwatch.id()), state.effectiveEnabled(stopwatch.id()));
            }
        }
    }

    /** Return concrete effects for the adapter to deliver. No desktop or game APIs run here. */
    public List<Effect> tick(Input input, TranslationProvider translations, boolean notificationsVisible) {
        return tick(input, translations, new NotificationVisibility(notificationsVisible, notificationsVisible));
    }
    public List<Effect> tick(Input input, TranslationProvider translations, NotificationVisibility visibility) {
        if (!settings.enabled) return List.of();
        List<Effect> effects = new ArrayList<>();
        for (Timer timer : timers.values()) {
            if (!timer.finished(input.systemTimeMillis())) continue;
            Timer.Settings s = timer.settings();
            String description = translations.translate("notificationDescription", s.timerName);
            if (s.playSound) effects.add(new Effect(EffectKind.SOUND, null, null));
            if (visibility.desktop() && s.desktopNotification)
                effects.add(new Effect(EffectKind.DESKTOP_NOTIFICATION,
                                       translations.translate("notificationTitle"), description));
            if (visibility.ingame() && s.ingameNotification)
                effects.add(new Effect(EffectKind.INGAME_NOTIFICATION,
                                       translations.translate("notificationTitle"), description));
            if (s.showTitleAction && s.titleText != null && !s.titleText.trim().isEmpty())
                queuedTitles.add(s.titleText.trim());
            timer.stop();
            if (s.loopOnEnd) timer.start(input.systemTimeMillis());
        }
        if (titleTicks >= 0) titleTicks--;
        if (!queuedTitles.isEmpty()) {
            if (!input.playerPresent()) { queuedTitles.clear(); title = null; titleTicks = -1; }
            else if (titleTicks < 0) {
                title = queuedTitles.iterator().next(); queuedTitles.remove(title); titleTicks = 60;
            }
        }
        return List.copyOf(effects);
    }
    public TitleState titleState() {
        return title == null ? null : new TitleState(title, titleTicks, 10, 40, 10);
    }
    public List<String> queuedTitles() { return List.copyOf(queuedTitles); }

    public List<RenderedChild> render(HudCanvas canvas, Input input, ChildStateProvider state,
                                     int viewportWidth, int viewportHeight) {
        if (!settings.enabled && !input.editor()) return List.of();
        List<RenderedChild> layouts = new ArrayList<>();
        for (Object child : children) {
            if (child instanceof Timer timer) {
                if (!input.editor() && !state.effectiveEnabled(timer.id())) continue;
                var layout = renderer.render(canvas, timer.settings().hud,
                    timer.lines(input.systemTimeMillis(), input.editor(), input.locale(), durationFormatter),
                    viewportWidth, viewportHeight);
                if (layout != null) layouts.add(new RenderedChild(timer.id(), layout));
            } else if (child instanceof RunningStopwatch stopwatch) {
                if (!input.editor() && !state.effectiveEnabled(stopwatch.id())) continue;
                var layout = renderer.render(canvas, stopwatch.settings().hud,
                    stopwatch.lines(input.systemTimeMillis(), input.editor(), input.locale(), durationFormatter),
                    viewportWidth, viewportHeight);
                if (layout != null) layouts.add(new RenderedChild(stopwatch.id(), layout));
            }
        }
        return List.copyOf(layouts);
    }

    /** C_03194.m_16476's centered 4x title, alpha threshold and 10/40/10 fade. */
    public boolean renderTitle(HudCanvas canvas, TitleTextProvider textProvider, TitleRenderInput input,
                               int viewportWidth, int viewportHeight) {
        if (!settings.enabled || title == null || titleTicks < 0) return false;
        float remaining = titleTicks - input.partialTick();
        int alpha = 255;
        if (titleTicks > 50) alpha = (int)((60f - remaining) * 255f / 10f);
        if (titleTicks <= 10) alpha = (int)(remaining * 255f / 10f);
        alpha = Math.max(0, Math.min(255, alpha));
        if (alpha <= 8) return false;
        String text = textProvider.fromAmpersand(title);
        float halfWidth = canvas.textWidth(text) / 2f; // measured before an interceptor strips formatting
        if (input.titleColorOverride() != null && (input.titleColorOverride() & 0xffffff) != 0xffffff)
            text = text.replaceAll("\u00a7[0-9A-FK-ORa-fk-or]", "");
        int rgb = input.titleColorOverride() == null ? 0xffffff : input.titleColorOverride() & 0xffffff;
        if (rgb == 0xffffff) rgb = textProvider.rootColor(text) & 0xffffff;
        float scale = 4f * (input.sameAsGameTitle() ? input.gameTitleScale() : 1f);
        canvas.push(viewportWidth / (2f * scale), viewportHeight / (2f * scale), scale);
        try { canvas.text(text, -halfWidth, -8.75f, alpha << 24 | rgb, true); }
        finally { canvas.pop(); }
        return true;
    }

    public Map<String, Object> save() { return StopwatchPersistence.save(this); }
    public void load(Map<String, Object> document) { StopwatchPersistence.load(this, document); }
}
