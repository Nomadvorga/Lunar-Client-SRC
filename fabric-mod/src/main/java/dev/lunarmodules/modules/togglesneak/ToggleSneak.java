package dev.lunarmodules.modules.togglesneak;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.LongSupplier;

/** ToggleSneak input and flight state machine, recovered from m_15318 through m_15329. */
public final class ToggleSneak {
    public static final String ID = "TOGGLE_SNEAK";
    public static final int EVENT_PRIORITY = 100;
    public record Key(String name) {
        public static final Key NONE = new Key("KEY_NONE");
        public Key { Objects.requireNonNull(name); }
    }
    public enum Action { UP, DOWN }
    public enum Screen { NONE, SOURCE_C00517, OTHER }
    /** Exact enum equality from the original; adapters must resolve it, not infer a version label. */
    public record Version(boolean equalsSourceHIIOHORROIOIHRIIHRHIOORHICRCCO) {}
    public record Settings(boolean toggleSprint, boolean sprintKeybindOverride, Key keybindSprint,
                           boolean toggleSneak, boolean sneakKeybindOverride, Key keybindSneak,
                           boolean toggleSneakContainer, boolean flyBoost, int flyBoostAmount, boolean doubleTap) {
        public Settings {
            Objects.requireNonNull(keybindSprint); Objects.requireNonNull(keybindSneak);
            if (flyBoostAmount < 2 || flyBoostAmount > 8) throw new IllegalArgumentException("flyBoostAmount outside 2..8");
        }
        public static Settings defaults() { return new Settings(true, false, Key.NONE, false, false, Key.NONE, false, true, 4, true); }
    }
    public interface Binding {
        Key key();
        boolean down();
        void setDown(boolean down);
    }
    /** C_00556/capabilities/movement bridges; no fabricated player when none is available. */
    public interface Player {
        boolean flying();
        boolean creativeMode();
        float flySpeed();
        void setFlySpeed(float speed);
        boolean movementSneaking();
        boolean movementJumping();
        double motionY();
        void setMotionY(double motionY);
        boolean riding();
        boolean sneaking();
        boolean sprinting();
    }
    public interface Game {
        boolean worldPresent();
        boolean replayModActive();
        Screen screen();
        boolean hypixel();
        boolean spectatorController();
        Binding sprint();
        Binding sneak();
        boolean physicalDown(Key key);
        Player player();
    }
    public record State(boolean sprintStateApplied, boolean sneakStateApplied, Float originalFlySpeed,
                        boolean sprintToggled, boolean sneakToggled, boolean wasFlying,
                        long sneakPressedAt, long sprintPressedAt, boolean sprintHeld) {}
    public record UiOption(String id, String parent, String category, boolean hidden) {}

    private final Version version;
    private final LongSupplier millis;
    private Settings saved = Settings.defaults();
    private Settings override;
    private List<String> loadErrors = List.of();
    private boolean enabled = true;
    private boolean sprintStateApplied, sneakStateApplied;
    private Float originalFlySpeed;
    private boolean sprintToggled, sneakToggled, wasFlying;
    private long sneakPressedAt, sprintPressedAt;
    private boolean sprintHeld;
    private final ToggleSneakHud hud;

    public ToggleSneak(Version version) { this(version, System::currentTimeMillis); }
    public ToggleSneak(Version version, LongSupplier millis) {
        this.version = Objects.requireNonNull(version);
        this.millis = Objects.requireNonNull(millis);
        this.hud = new ToggleSneakHud(this);
    }
    public boolean enabled() { return enabled; }
    /** The source has no enable/disable override: retain latches, timestamps and cached fly speed. */
    public void setEnabled(boolean enabled) { this.enabled = enabled; }
    public boolean recordsOptionsForRewind() { return true; }
    public Settings settings() { return saved; }
    public List<String> loadErrors() { return loadErrors; }
    public Settings effectiveSettings() { return override == null ? saved : override; }
    public void updateSettings(Settings settings) { saved = Objects.requireNonNull(settings); }
    /** Effective option snapshot supplied by the real server/replay override system; not saved. */
    public void overrideSettings(Settings settings) { override = settings; }
    public ToggleSneakHud hud() { return hud; }
    public State state() { return new State(sprintStateApplied, sneakStateApplied, originalFlySpeed,
            sprintToggled, sneakToggled, wasFlying, sneakPressedAt, sprintPressedAt, sprintHeld); }
    public List<String> eventOwners() {
        return version.equalsSourceHIIOHORROIOIHRIIHRHIOORHICRCCO()
                ? List.of("C_04452", "C_04420", "C_04564", "C_04449", "C_04508")
                : List.of("C_04452", "C_04420", "C_04564", "C_04449");
    }
    /** m_15329 is an exposed helper, not called by the recovered constructor or lifecycle. */
    public void initializeSprintToggleFromOption() { sprintToggled = effectiveSettings().toggleSprint(); }
    public boolean sneakStateDiffers(Game game) { return sneakToggled != game.sneak().down(); }
    public boolean sprintStateDiffers(Game game) { return sprintToggled != game.sprint().down(); }
    public boolean containerSneakAllowed(Game game) { return effectiveSettings().toggleSneakContainer() && !game.hypixel(); }
    public Key sprintKey(Game game) { return effectiveSettings().sprintKeybindOverride() ? effectiveSettings().keybindSprint() : game.sprint().key(); }
    public Key sneakKey(Game game) { return effectiveSettings().sneakKeybindOverride() ? effectiveSettings().keybindSneak() : game.sneak().key(); }

    /** m_15318: only registered for the exact source enum equality, and independent of option flags. */
    public void onC04508(Game game) {
        if (!enabled || !version.equalsSourceHIIOHORROIOIHRIIHRHIOORHICRCCO()) return;
        if (!sprintStateApplied) { game.sprint().setDown(sprintToggled); sprintStateApplied = true; }
        if (!sneakStateApplied) { game.sneak().setDown(sneakToggled); sneakStateApplied = true; }
    }
    /** m_15319: one call per actual C_04564 delivery; this class assigns no frame/tick frequency. */
    public void onC04564(Game game) {
        if (!enabled) return;
        Player p = Objects.requireNonNull(game.player(), "C_04564 requires the source player");
        if (p.flying()) wasFlying = true;
        else if (wasFlying) {
            if (sprintToggled) game.sprint().setDown(sprintToggled);
            wasFlying = false;
        }
        boolean creativeOrSpectator = p.creativeMode() || game.spectatorController();
        // Physical vanilla sprint key, deliberately not the override binding.
        boolean physicalSprint = game.physicalDown(game.sprint().key());
        boolean flying = p.flying();
        Settings s = effectiveSettings();
        if (s.flyBoost() && creativeOrSpectator && flying && physicalSprint) {
            if (originalFlySpeed == null) originalFlySpeed = p.flySpeed();
            p.setFlySpeed(0.05F * s.flyBoostAmount());
            if (p.movementSneaking()) p.setMotionY(p.motionY() - 0.15 * s.flyBoostAmount());
            if (p.movementJumping()) p.setMotionY(p.motionY() + 0.15 * s.flyBoostAmount());
        }
        if (originalFlySpeed != null && (!physicalSprint || !flying)) {
            p.setFlySpeed(originalFlySpeed);
            originalFlySpeed = null;
        }
    }
    /** m_15320 uses the event's screen argument; input filtering uses the current screen separately. */
    public void onC04420(Game game, Screen eventScreen) {
        if (!enabled) return;
        Settings s = effectiveSettings();
        if (s.toggleSprint()) game.sprint().setDown(sprintToggled);
        if (s.toggleSneak() && sneakStateDiffers(game)) game.sneak().setDown(sneakToggled);
        if (eventScreen != Screen.NONE && eventScreen != Screen.SOURCE_C00517
                && game.sneak().down() && !containerSneakAllowed(game)) game.sneak().setDown(false);
    }
    /** m_15324, returns the cancellation to apply to the real mouse event. */
    public boolean onMouse(Game game, Action action, int button) {
        if (!enabled || button == -1) return false;
        if (button < 0 || button >= 16) throw new IllegalArgumentException("No source KEY_MOUSE" + (button + 1));
        return onKeyboard(game, action, new Key("KEY_MOUSE" + (button + 1)));
    }
    /** m_15325/m_15326. UP is not debounced and a missing DOWN retains timestamp zero. */
    public boolean onKeyboard(Game game, Action action, Key key) {
        if (!enabled) return false;
        Objects.requireNonNull(game); Objects.requireNonNull(action); Objects.requireNonNull(key);
        if (!game.worldPresent() || game.replayModActive()) return false;
        if (game.screen() != Screen.NONE) {
            sneakPressedAt = 0L; sprintPressedAt = 0L; sprintHeld = false;
            return sneakToggled && containerSneakAllowed(game) && key.equals(sneakKey(game));
        }
        Settings s = effectiveSettings();
        if (action == Action.DOWN) {
            if (key.equals(sneakKey(game)) && s.toggleSneak()) sneakPressedAt = millis.getAsLong();
            if (key.equals(sprintKey(game)) && s.toggleSprint()) { sprintPressedAt = millis.getAsLong(); sprintHeld = true; }
            return false;
        }
        if (key.equals(sprintKey(game)) && s.toggleSprint()) sprintHeld = false;
        Player p = Objects.requireNonNull(game.player(), "UP requires the source player");
        if (!p.flying() && key.equals(sneakKey(game)) && s.toggleSneak() && millis.getAsLong() - sneakPressedAt <= 200L) {
            sneakToggled = !sneakToggled;
            if (version.equalsSourceHIIOHORROIOIHRIIHRHIOORHICRCCO()) sneakStateApplied = false;
            else game.sneak().setDown(sneakToggled);
            return true;
        } else if (!p.flying() && key.equals(sprintKey(game)) && s.toggleSprint() && millis.getAsLong() - sprintPressedAt <= 400L) {
            sprintToggled = !sprintToggled;
            if (version.equalsSourceHIIOHORROIOIHRIIHRHIOORHICRCCO()) sprintStateApplied = false;
            else game.sprint().setDown(sprintToggled);
            return true;
        }
        return false;
    }
    public List<UiOption> uiOptions() {
        Settings s = effectiveSettings();
        return List.of(new UiOption("toggleSprint", null, "general", false),
                new UiOption("sprintKeybindOverride", "toggleSprint", "general", !s.toggleSprint()),
                new UiOption("keybindSprint", "sprintKeybindOverride", "general", !s.toggleSprint() || !s.sprintKeybindOverride()),
                new UiOption("toggleSneak", null, "general", false),
                new UiOption("sneakKeybindOverride", "toggleSneak", "general", !s.toggleSneak()),
                new UiOption("keybindSneak", "sneakKeybindOverride", "general", !s.toggleSneak() || !s.sneakKeybindOverride()),
                new UiOption("toggleSneakContainer", "toggleSneak", "general", !s.toggleSneak()),
                new UiOption("doubleTap", null, "general", false),
                new UiOption("flyBoost", null, "flyBoostOptions", false),
                new UiOption("flyBoostAmount", null, "flyBoostOptions", false));
    }
    public Map<String, Object> saveOptions() {
        Settings s = saved, d = Settings.defaults();
        Map<String, Object> m = new LinkedHashMap<>();
        put(m,"toggleSprint",s.toggleSprint(),d.toggleSprint());
        put(m,"sprintKeybindOverride",s.sprintKeybindOverride(),d.sprintKeybindOverride());
        put(m,"keybindSprint",s.keybindSprint().name(),d.keybindSprint().name());
        put(m,"toggleSneak",s.toggleSneak(),d.toggleSneak());
        put(m,"sneakKeybindOverride",s.sneakKeybindOverride(),d.sneakKeybindOverride());
        put(m,"keybindSneak",s.keybindSneak().name(),d.keybindSneak().name());
        put(m,"toggleSneakContainer",s.toggleSneakContainer(),d.toggleSneakContainer());
        put(m,"flyBoost",s.flyBoost(),d.flyBoost());
        put(m,"flyBoostAmount",s.flyBoostAmount(),d.flyBoostAmount());
        put(m,"doubleTap",s.doubleTap(),d.doubleTap());
        return m;
    }
    public void loadOptions(Map<String, ?> m) {
        OptionLoad load = new OptionLoad(); Settings old = saved, d = Settings.defaults();
        saved = new Settings(load.read(m,"toggleSprint",d.toggleSprint(),old.toggleSprint(),OptionLoad::bool),
                load.read(m,"sprintKeybindOverride",false,old.sprintKeybindOverride(),OptionLoad::bool),
                load.read(m,"keybindSprint",Key.NONE,old.keybindSprint(),v -> new Key(OptionLoad.string(v).toUpperCase(java.util.Locale.ROOT))),
                load.read(m,"toggleSneak",false,old.toggleSneak(),OptionLoad::bool),
                load.read(m,"sneakKeybindOverride",false,old.sneakKeybindOverride(),OptionLoad::bool),
                load.read(m,"keybindSneak",Key.NONE,old.keybindSneak(),v -> new Key(OptionLoad.string(v).toUpperCase(java.util.Locale.ROOT))),
                load.read(m,"toggleSneakContainer",false,old.toggleSneakContainer(),OptionLoad::bool),
                load.read(m,"flyBoost",true,old.flyBoost(),OptionLoad::bool),
                load.read(m,"flyBoostAmount",4,old.flyBoostAmount(),v -> OptionLoad.integer(v,2,8)),
                load.read(m,"doubleTap",true,old.doubleTap(),OptionLoad::bool));
        loadErrors = load.errors();
    }
    /** Option reset does not clear runtime latches in the source. */
    public void resetOptions() { loadOptions(Map.of()); }
    private static void put(Map<String,Object> m,String k,Object v,Object d) { if(!v.equals(d)) m.put(k,v); }
}
