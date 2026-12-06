package dev.lunarmodules.modules.timechanger;

import java.time.Instant;
import java.time.ZoneId;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.LongSupplier;

/** Portable TimeChanger. Callback names retain the exact source event identities. */
public final class TimeChanger {
    public static final String ID = "TIME_CHANGER";
    public static final int EVENT_PRIORITY = 100;
    public enum Sky {
        DEFAULT("default"), NETHER("nether"), END("end");
        private final String id;
        Sky(String id) { this.id = id; }
        public String id() { return id; }
    }
    public record Key(String name) {
        public Key { Objects.requireNonNull(name); }
    }
    public record Keybind(boolean alt, boolean shift, boolean control, Key value) {
        public Keybind { Objects.requireNonNull(value); }
        public static Keybind plain(String name) { return new Keybind(false, false, false, new Key(name)); }
        boolean held(Keys keys) {
            if (shift && !keys.down(new Key("KEY_LSHIFT"))) return false;
            if (control && !keys.controlDown()) return false;
            return (!alt || keys.down(new Key("KEY_LMENU"))) && keys.down(value);
        }
        Map<String, Object> save() {
            Map<String, Object> m = new LinkedHashMap<>();
            if (alt) m.put("alt", true);
            if (shift) m.put("shift", true);
            if (control) m.put("control", true);
            m.put("value", value.name());
            return m;
        }
    }
    public record Settings(int timeChangerTime, int horizonYLevel, boolean useRealTime,
                           Keybind increaseTime, Keybind decreaseTime, boolean timePassage,
                           int speed, Sky overworldSky) {
        public Settings {
            range(timeChangerTime, 0, 24000, "timeChangerTime");
            range(horizonYLevel, 0, 63, "horizonYLevel");
            range(speed, 0, 20, "speed");
            Objects.requireNonNull(increaseTime); Objects.requireNonNull(decreaseTime);
            Objects.requireNonNull(overworldSky);
        }
        public static Settings defaults() {
            return new Settings(12000, 63, false, Keybind.plain("KEY_RBRACKET"),
                    Keybind.plain("KEY_LBRACKET"), false, 1, Sky.DEFAULT);
        }
        public Settings withTime(int time) {
            return new Settings(time, horizonYLevel, useRealTime, increaseTime, decreaseTime,
                    timePassage, speed, overworldSky);
        }
    }
    /** C_00165; an implementation must preserve the boolean setWorldTime argument. */
    public interface World {
        int dimensionId();
        void setWorldTime(long time, boolean immediate);
        void resetWorldTime();
    }
    public interface Keys {
        boolean down(Key key);
        boolean controlDown();
        boolean screenOpen();
    }
    public interface C04579 { void setCancelled(boolean cancelled); }
    public interface C04592 { void setValue(double value); }
    public interface C04553 { void setColor(float red, float green, float blue); }
    public record UiOption(String id, String parent, boolean hidden) {}

    private final int versionNumber;
    private final LongSupplier millis;
    private final ZoneId zone;
    private Settings saved = Settings.defaults();
    private Settings override;
    private List<String> loadErrors = List.of();
    private boolean enabled;
    private int cachedRealTime;
    private long lastRealTimeUpdate;

    public TimeChanger(int versionNumber) { this(versionNumber, System::currentTimeMillis, ZoneId.systemDefault()); }
    public TimeChanger(int versionNumber, LongSupplier millis, ZoneId zone) {
        this.versionNumber = versionNumber;
        this.millis = Objects.requireNonNull(millis);
        this.zone = Objects.requireNonNull(zone);
    }
    public Settings settings() { return saved; }
    public List<String> loadErrors() { return loadErrors; }
    public Settings effectiveSettings() { return override == null ? saved : override; }
    public boolean enabled() { return enabled; }
    public boolean recordsOptionsForRewind() { return true; } // C_04277.m_16532
    public int cachedRealTime() { return cachedRealTime; }
    public long lastRealTimeUpdate() { return lastRealTimeUpdate; }
    public List<String> eventOwners() {
        return versionNumber > 5 ? List.of("C_04589.C_04591", "C_04592", "C_04579", "C_04508", "C_04551.C_04553")
                : List.of("C_04589.C_04591", "C_04592", "C_04579", "C_04508");
    }

    /** Framework calls this on its actual enabled transition; no inferred tick cadence. */
    public void setEnabled(boolean next, World world) {
        if (enabled == next) return;
        enabled = next;
        if (world != null) {
            if (next) apply(world, true);
            else if (versionNumber >= 36) world.resetWorldTime();
        }
    }
    public void updateSettings(Settings next, World world) {
        int oldTime = effectiveSettings().timeChangerTime();
        saved = Objects.requireNonNull(next);
        if (override == null && oldTime != next.timeChangerTime()) timeOptionCallback(world);
    }
    /** Complete effective snapshot supplied by the source option/replay override system; never persisted. */
    public void overrideSettings(Settings next, World world) {
        int before = effectiveSettings().timeChangerTime();
        override = next;
        if (before != effectiveSettings().timeChangerTime()) timeOptionCallback(world);
    }
    public void setTime(int value, World world) {
        updateSettings(saved.withTime(Math.max(0, Math.min(24000, value))), world);
    }
    private void timeOptionCallback(World world) { if (enabled && world != null) apply(world, true); }
    public void initializeUi(World world) { timeOptionCallback(world); } // m_12599 invokes its new listener immediately

    /** m_17113: poll held bindings every delivered C_04508; increase, decrease, passage, apply. */
    public void onC04508(World world, Keys keys) {
        if (!enabled) return;
        Objects.requireNonNull(keys);
        if (!keys.screenOpen() && effectiveSettings().increaseTime().held(keys))
            setTime(effectiveSettings().timeChangerTime() + 100, world);
        if (!keys.screenOpen() && effectiveSettings().decreaseTime().held(keys))
            setTime(effectiveSettings().timeChangerTime() - 100, world);
        Settings s = effectiveSettings();
        if (s.timePassage() && !s.useRealTime()) {
            setTime(s.timeChangerTime() + s.speed(), world);
            if (effectiveSettings().timeChangerTime() >= 24000) setTime(0, world);
        }
        apply(world, false);
    }
    public void onC04591(World eventWorld) { if (enabled && eventWorld != null) apply(eventWorld, false); }
    public void onC04579(C04579 event) { if (enabled) Objects.requireNonNull(event).setCancelled(true); }
    public void onC04592(C04592 event) { if (enabled) Objects.requireNonNull(event).setValue(effectiveSettings().horizonYLevel()); }
    public void onC04553(World world, C04553 event) {
        if (!enabled || versionNumber <= 5 || world == null) return;
        Sky sky = effectiveSettings().overworldSky();
        if (sky != Sky.DEFAULT && world.dimensionId() == 0) {
            Objects.requireNonNull(event);
            if (sky == Sky.NETHER) event.setColor(0.2F, 0.03137255F, 0.03137255F);
            else if (sky == Sky.END) event.setColor(0.627451F, 0.5019608F, 0.627451F);
        }
    }
    public int configuredWorldTime() {
        int time = effectiveSettings().timeChangerTime() + 18000;
        if (time >= 24000) time -= 24000; // deliberately one subtraction, not floorMod
        return time;
    }
    private void apply(World world, boolean immediate) {
        if (world != null) world.setWorldTime(effectiveSettings().useRealTime() ? realTime() : configuredWorldTime(), immediate);
    }
    /** m_17120: wall clock (not replay time), local-zone Date arithmetic, including hour <= 0. */
    public int realTime() {
        if (millis.getAsLong() - lastRealTimeUpdate < 3600L) return cachedRealTime;
        var date = Instant.ofEpochMilli(millis.getAsLong()).atZone(zone);
        int hour = date.getHour() - 6;
        if (hour <= 0) hour += 24;
        hour *= 1000;
        hour = (int) (hour + (date.getSecond() + date.getMinute() * 60) / 3.6);
        cachedRealTime = hour;
        lastRealTimeUpdate = millis.getAsLong();
        return cachedRealTime;
    }
    public List<UiOption> uiOptions() {
        boolean real = effectiveSettings().useRealTime();
        return List.of(new UiOption("timeChangerTime", "general", real), new UiOption("overworldSky", "general", false),
                new UiOption("horizonYLevel", "general", false), new UiOption("useRealTime", "general", false),
                new UiOption("increaseTime", "general", false), new UiOption("decreaseTime", "general", false),
                new UiOption("timePassage", "general", real), new UiOption("speed", "timePassage", real || !effectiveSettings().timePassage()));
    }
    public Map<String, Object> saveOptions() {
        Settings d = Settings.defaults(), s = saved;
        Map<String, Object> m = new LinkedHashMap<>();
        put(m, "timeChangerTime", s.timeChangerTime(), d.timeChangerTime());
        put(m, "horizonYLevel", s.horizonYLevel(), d.horizonYLevel());
        put(m, "useRealTime", s.useRealTime(), d.useRealTime());
        if (!s.increaseTime().equals(d.increaseTime())) m.put("increaseTime", s.increaseTime().save());
        if (!s.decreaseTime().equals(d.decreaseTime())) m.put("decreaseTime", s.decreaseTime().save());
        put(m, "timePassage", s.timePassage(), d.timePassage());
        put(m, "speed", s.speed(), d.speed());
        put(m, "overworldSky", s.overworldSky().id(), d.overworldSky().id());
        return m;
    }
    /** Takes the original `options` object; absent keys reset that option to its source default. */
    public void loadOptions(Map<String, ?> m, World world) {
        Settings d = Settings.defaults(), old = saved;
        OptionLoad load = new OptionLoad();
        // Original option traversal updates time before useRealTime; its notification observes old options.
        setTime(load.read(m,"timeChangerTime",d.timeChangerTime(),old.timeChangerTime(),v -> OptionLoad.integer(v,0,24000)), world);
        saved = new Settings(saved.timeChangerTime(),
                load.read(m,"horizonYLevel",63,old.horizonYLevel(),v -> OptionLoad.integer(v,0,63)),
                load.read(m,"useRealTime",false,old.useRealTime(),OptionLoad::bool),
                load.read(m,"increaseTime",d.increaseTime(),old.increaseTime(),TimeChanger::binding),
                load.read(m,"decreaseTime",d.decreaseTime(),old.decreaseTime(),TimeChanger::binding),
                load.read(m,"timePassage",false,old.timePassage(),OptionLoad::bool),
                load.read(m,"speed",1,old.speed(),v -> OptionLoad.integer(v,0,20)),
                load.read(m,"overworldSky",Sky.DEFAULT,old.overworldSky(),TimeChanger::sky));
        loadErrors = load.errors();
    }
    public void resetOptions(World world) { loadOptions(Map.of(), world); }
    public static Map<String, Object> migrateLegacyOptions(Map<String, ?> options) {
        Map<String, Object> result = new LinkedHashMap<>(options);
        if (options.get("timeChangerTime") instanceof Number n) result.put("timeChangerTime", n.intValue() + 24000);
        return result; // C_02778 migration is explicit; caller selects the historical profile version.
    }
    private static Keybind binding(Object value) {
        if (!(value instanceof Map<?, ?> m)) throw new IllegalArgumentException("Keybind object required");
        Object key = m.get("value");
        if (!(key instanceof String name)) throw new IllegalArgumentException("Keybind needs value");
        return new Keybind(m.get("alt") != null && OptionLoad.bool(m.get("alt")),
                m.get("shift") != null && OptionLoad.bool(m.get("shift")),
                m.get("control") != null && OptionLoad.bool(m.get("control")), new Key(name));
    }
    private static Sky sky(Object v) {
        if (v == null) return Sky.DEFAULT;
        for (Sky s : Sky.values()) if (s.id().equals(v) || v instanceof Number n && n.intValue() == s.ordinal()) return s;
        throw new IllegalArgumentException("Invalid overworldSky: " + v);
    }
    private static void put(Map<String, Object> m, String id, Object v, Object d) { if (!v.equals(d)) m.put(id, v); }
    private static void range(int v, int lo, int hi, String id) { if (v < lo || v > hi) throw new IllegalArgumentException(id + " outside " + lo + ".." + hi); }
}
