package dev.lunarmodules.modules.stopwatch;

import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudColor;
import dev.lunarmodules.core.HudSettings;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** JSON-compatible maps; deliberately excludes live clocks, running state, queues and server overrides. */
final class StopwatchPersistence {
    static final int VERSION = 26;
    private StopwatchPersistence() {}

    static Map<String, Object> save(StopwatchModule module) {
        Map<String, Object> root = new LinkedHashMap<>();
        // The original config manager stamps this outside Stopwatch2.m_09395.
        root.put("version", VERSION);
        if (module.settings().enabled) root.put("enabled", true);
        List<String> timerIds = new ArrayList<>(), stopwatchIds = new ArrayList<>();
        for (Timer timer : module.timers().values()) {
            if (!timer.persistent()) continue;
            timerIds.add(timer.id());
            Map<String, Object> child = saveHud(timer.settings().hud, timer.defaultEnabled());
            Map<String, Object> options = saveHudOptions(timer.settings().hud);
            Timer.Settings s = timer.settings();
            delta(options, "timerName", s.timerName, "New Timer");
            key(options, "startStopTimerKey", s.startStopTimerKey);
            key(options, "pauseTimerKey", s.pauseTimerKey);
            delta(options, "hours", s.hours(), 0); delta(options, "minutes", s.minutes(), 0);
            delta(options, "seconds", s.seconds(), 0); delta(options, "loopOnEnd", s.loopOnEnd, false);
            delta(options, "useCustomFormat", s.useCustomFormat, false);
            delta(options, "timeDisplayOption", s.timeDisplayOption.id(), "DEFAULT");
            delta(options, "customFormat", s.customFormat, "HH:mm:ss");
            delta(options, "showTitleAction", s.showTitleAction, false);
            delta(options, "titleText", s.titleText, "");
            delta(options, "desktopNotification", s.desktopNotification, false);
            delta(options, "ingameNotification", s.ingameNotification, false);
            delta(options, "playSound", s.playSound, false);
            if (!options.isEmpty()) child.put("options", options);
            if (!child.isEmpty()) root.put(timer.id(), child);
        }
        for (RunningStopwatch stopwatch : module.stopwatches().values()) {
            if (!stopwatch.persistent()) continue;
            stopwatchIds.add(stopwatch.id());
            Map<String, Object> child = saveHud(stopwatch.settings().hud, stopwatch.defaultEnabled());
            Map<String, Object> options = saveHudOptions(stopwatch.settings().hud);
            RunningStopwatch.Settings s = stopwatch.settings();
            delta(options, "stopwatchName", s.stopwatchName, "New Stopwatch");
            delta(options, "useCustomFormat", s.useCustomFormat, false);
            delta(options, "timeDisplayOption", s.timeDisplayOption.id(), "DEFAULT");
            delta(options, "customFormat", s.customFormat, "HH:mm:ss");
            key(options, "stopwatchKeybind", s.stopwatchKeybind);
            delta(options, "resetEveryStart", s.resetEveryStart, true);
            if (!options.isEmpty()) child.put("options", options);
            if (!child.isEmpty()) root.put(stopwatch.id(), child);
        }
        if (!timerIds.isEmpty()) root.put("timers", timerIds);
        if (!stopwatchIds.isEmpty()) root.put("stopwatches", stopwatchIds);
        return root;
    }

    static void load(StopwatchModule module, Map<String, Object> supplied) {
        Map<String, Object> root = copy(supplied);
        int version = integer(root, "version", 0);
        if (version > VERSION) throw new UnsupportedOperationException("Unknown future config schema: " + version);
        if (version < 15)
            throw new UnsupportedOperationException("Config versions before 15 require the shared C_02788 migration chain");
        if (version < 16 && !module.migrated()) migrateLegacy(module, root);
        if (!module.timers().isEmpty() || !module.stopwatches().isEmpty()) module.clearChildren();
        for (String id : ids(root.get("timers"))) module.add(module.createTimer(id, true, true));
        for (String id : ids(root.get("stopwatches"))) module.add(module.createStopwatch(id, true, true));
        for (Timer timer : module.timers().values()) {
            Map<String, Object> child = object(root.get(timer.id()));
            Map<String, Object> o = object(child.get("options"));
            loadHud(timer.settings().hud, child, o);
            Timer.Settings s = timer.settings();
            s.timerName = string(o, "timerName", "New Timer");
            s.startStopTimerKey = key(o, "startStopTimerKey", version);
            s.pauseTimerKey = key(o, "pauseTimerKey", version);
            s.hours(optionInteger(o, "hours", 0, s.hours(), 0, 23));
            s.minutes(optionInteger(o, "minutes", 0, s.minutes(), 0, 59));
            s.seconds(optionInteger(o, "seconds", 0, s.seconds(), 0, 59));
            s.loopOnEnd = bool(o, "loopOnEnd", false); s.useCustomFormat = bool(o, "useCustomFormat", false);
            s.timeDisplayOption = display(o); s.customFormat = string(o, "customFormat", "HH:mm:ss");
            s.showTitleAction = bool(o, "showTitleAction", false); s.titleText = string(o, "titleText", "");
            s.desktopNotification = bool(o, "desktopNotification", false);
            s.ingameNotification = bool(o, "ingameNotification", false); s.playSound = bool(o, "playSound", false);
            timer.setEnabled(bool(child, "enabled", true));
        }
        for (RunningStopwatch stopwatch : module.stopwatches().values()) {
            Map<String, Object> child = object(root.get(stopwatch.id()));
            Map<String, Object> o = object(child.get("options"));
            loadHud(stopwatch.settings().hud, child, o);
            RunningStopwatch.Settings s = stopwatch.settings();
            s.stopwatchName = string(o, "stopwatchName", "New Stopwatch");
            s.useCustomFormat = bool(o, "useCustomFormat", false); s.timeDisplayOption = display(o);
            s.customFormat = string(o, "customFormat", "HH:mm:ss");
            s.stopwatchKeybind = key(o, "stopwatchKeybind", version); s.resetEveryStart = bool(o, "resetEveryStart", true);
            stopwatch.setEnabled(bool(child, "enabled", true));
        }
        module.setEnabled(bool(root, "enabled", false));
    }

    /** Exact module-specific v16 migration C_02774.m_12850; surrounding shared migrations stay external. */
    private static void migrateLegacy(StopwatchModule module, Map<String, Object> root) {
        Map<String, Object> child = new LinkedHashMap<>();
        if (root.containsKey("options")) {
            Map<String, Object> o = copy(object(root.get("options")));
            if (!o.containsKey("stopwatchKeybind")) {
                o.put("stopwatchKeybind", "KEY_U"); o.put("stopwatchKeybindShift", false);
                o.put("stopwatchKeybindControl", false); o.put("stopwatchKeybindAlt", false);
            }
            o.putIfAbsent("timeDisplayOption", "STOPWATCH"); o.put("stopwatchName", "Stopwatch");
            child.put("options", o);
        }
        for (String property : List.of("x", "y", "position"))
            if (root.get(property) != null) child.put(property, root.get(property));
        List<String> ids = new ArrayList<>(ids(root.get("stopwatches")));
        ids.add("MIGRATED_STOPWATCH"); root.put("stopwatches", ids);
        root.put("MIGRATED_STOPWATCH", child); module.setMigrated(true);
    }

    private static Map<String, Object> saveHud(HudSettings h, boolean defaultEnabled) {
        Map<String, Object> child = new LinkedHashMap<>();
        if (h.enabled != defaultEnabled) child.put("enabled", h.enabled);
        if (h.x != 0) child.put("x", h.x);
        if (h.y != 0) child.put("y", h.y);
        if (h.x != 0 || h.y != 0 || h.anchor != Anchor.TOP_RIGHT) child.put("position", h.anchor.id());
        return child;
    }
    private static Map<String, Object> saveHudOptions(HudSettings h) {
        Map<String, Object> o = new LinkedHashMap<>();
        delta(o, "scale", h.scale, 1f); delta(o, "background", h.background, true);
        delta(o, "brackets", h.brackets, true); delta(o, "staticBackgroundWidth", h.staticBackgroundWidth, false);
        delta(o, "staticBackgroundHeight", h.staticBackgroundHeight, true);
        delta(o, "backgroundWidth", h.backgroundWidth, 56); delta(o, "backgroundHeight", h.backgroundHeight, 18);
        delta(o, "border", h.border, false); delta(o, "textShadow", h.textShadow, true);
        color(o, "textColor", h.textColor, -1, h.textColorEffect);
        color(o, "bracketColor", h.bracketColor, -1, h.bracketColorEffect);
        color(o, "backgroundColor", h.backgroundColor, 1862270976, h.backgroundColorEffect);
        color(o, "borderColor", h.borderColor, -1627389952, h.borderColorEffect);
        delta(o, "borderThickness", h.borderThickness, 0.5f);
        return o;
    }
    private static void loadHud(HudSettings h, Map<String, Object> child, Map<String, Object> o) {
        Anchor position = Anchor.fromId(string(child, "position", "topRight"));
        h.anchor = position == null ? Anchor.TOP_RIGHT : position;
        // C_04309.load uses zero when absent, not the constructor's offsets.
        h.x = decimal(child, "x", 0); h.y = decimal(child, "y", 0);
        h.scale = optionFloat(o, "scale", 1, h.scale, 0.25f, 5f);
        h.background = bool(o, "background", true); h.brackets = bool(o, "brackets", true);
        h.staticBackgroundWidth = bool(o, "staticBackgroundWidth", false);
        h.staticBackgroundHeight = bool(o, "staticBackgroundHeight", true);
        int width = optionInteger(o, "backgroundWidth", 56, h.backgroundWidth, 44, 120);
        int height = optionInteger(o, "backgroundHeight", 18, h.backgroundHeight, 10, 22);
        // C_04338's option listeners seed the next placement immediately, even with dynamic width.
        if (width != h.backgroundWidth || height != h.backgroundHeight) h.setBackgroundSize(width, height);
        h.border = bool(o, "border", false); h.textShadow = bool(o, "textShadow", true);
        h.textColor = color(o, "textColor", -1); h.bracketColor = color(o, "bracketColor", -1);
        h.backgroundColor = color(o, "backgroundColor", 1862270976);
        h.borderColor = color(o, "borderColor", -1627389952);
        h.textColorEffect = null; h.bracketColorEffect = null;
        h.backgroundColorEffect = null; h.borderColorEffect = null;
        h.borderThickness = optionFloat(o, "borderThickness", 0.5f, h.borderThickness, 0.5f, 3f);
    }
    private static void delta(Map<String, Object> map, String key, Object value, Object defaultValue) {
        if (!Objects.equals(value, defaultValue)) map.put(key, value);
    }
    private static void key(Map<String, Object> o, String name, StopwatchModule.KeyBind key) {
        if (key.equals(StopwatchModule.KeyBind.NONE)) return;
        Map<String, Object> value = new LinkedHashMap<>(); value.put("value", key.value());
        if (key.shift()) value.put("shift", true);
        if (key.control()) value.put("control", true);
        if (key.alt()) value.put("alt", true);
        o.put(name, value);
    }
    private static StopwatchModule.KeyBind key(Map<String, Object> o, String name, int version) {
        Object value = o.get(name);
        if (value instanceof String s && version < 24)
            return new StopwatchModule.KeyBind(s, bool(o, name + "Shift", false),
                bool(o, name + "Control", false), bool(o, name + "Alt", false));
        if (!(value instanceof Map<?, ?>)) return StopwatchModule.KeyBind.NONE;
        Map<String, Object> map = object(value);
        return new StopwatchModule.KeyBind(string(map, "value", "KEY_NONE"), bool(map, "shift", false),
            bool(map, "control", false), bool(map, "alt", false));
    }
    private static void color(Map<String, Object> o, String name, int color, int defaultColor, HudColor effect) {
        if (effect != null)
            throw new UnsupportedOperationException("Chroma config serialization requires the shared color codec: " + name);
        if (color != defaultColor) o.put(name, Map.of("value", color));
    }
    private static int color(Map<String, Object> o, String name, int defaultColor) {
        Object value = o.get(name);
        if (value == null) return defaultColor;
        if (value instanceof Map<?, ?>) {
            Map<String, Object> color = object(value);
            if (color.containsKey("chroma") || color.containsKey("chromaSpeed") || color.containsKey("chromaType"))
                throw new UnsupportedOperationException("Chroma config loading requires the shared color codec: " + name);
            return integer(color, "value", defaultColor);
        }
        return integer(o, name, defaultColor);
    }
    private static TimeDisplay display(Map<String, Object> o) {
        try { return TimeDisplay.valueOf(string(o, "timeDisplayOption", "DEFAULT")); }
        catch (IllegalArgumentException e) { return TimeDisplay.DEFAULT; }
    }
    // C_02697.m_12510 creates range codecs. C_02712.load invokes the setter only on success:
    // absent/null options restore declared defaults; rejected values preserve the current value.
    private static int optionInteger(Map<String, Object> o, String key, int fallback, int current, int min, int max) {
        Object value = o.get(key);
        if (value == null) return fallback;
        if (value instanceof Number n && n.intValue() >= min && n.intValue() <= max) return n.intValue();
        return current;
    }
    private static float optionFloat(Map<String, Object> o, String key, float fallback, float current, float min, float max) {
        Object value = o.get(key);
        if (value == null) return fallback;
        if (value instanceof Number n && n.floatValue() >= min && n.floatValue() <= max) return n.floatValue();
        return current;
    }
    private static boolean bool(Map<String, Object> o, String key, boolean fallback) {
        return o.get(key) instanceof Boolean b ? b : fallback;
    }
    private static String string(Map<String, Object> o, String key, String fallback) {
        return o.get(key) instanceof String s ? s : fallback;
    }
    private static int integer(Map<String, Object> o, String key, int fallback) {
        Object value = o.get(key);
        if (value instanceof Number n) return n.intValue();
        if (value instanceof String s) { try { return (int)Double.parseDouble(s); } catch (NumberFormatException ignored) {} }
        return fallback;
    }
    private static float decimal(Map<String, Object> o, String key, float fallback) {
        Object value = o.get(key);
        if (value instanceof Number n) return n.floatValue();
        if (value instanceof String s) { try { return Float.parseFloat(s); } catch (NumberFormatException ignored) {} }
        return fallback;
    }
    private static List<String> ids(Object array) {
        if (!(array instanceof List<?> list)) return List.of();
        return list.stream().map(v -> Objects.requireNonNull(v).toString()).toList();
    }
    @SuppressWarnings("unchecked")
    private static Map<String, Object> object(Object value) {
        return value instanceof Map<?, ?> ? (Map<String, Object>)value : Map.of();
    }
    private static Map<String, Object> copy(Map<String, Object> source) {
        Map<String, Object> copy = new LinkedHashMap<>();
        source.forEach((key, value) -> copy.put(key, value instanceof Map<?, ?> ? copy(object(value))
            : value instanceof List<?> list ? new ArrayList<>(list) : value));
        return copy;
    }
}
