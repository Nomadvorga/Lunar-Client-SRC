package dev.lunarmodules.modules.fov;

import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalInt;

/** Recovered FOV event handlers; see the module-local source and javap evidence. */
public final class Fov {
    public static final String ID = "FOV";

    public enum Toggle {
        STATIC_FOV("staticFOV", false), SMOOTH_FOV("smoothFov", true),
        DYNAMIC_FLYING("dynamicFlying", true), DYNAMIC_EFFECTS("dynamicEffects", true),
        DYNAMIC_SPRINT("dynamicSprint", true), DYNAMIC_BOW("dynamicBow", true);
        public final String key;
        public final boolean defaultValue;
        Toggle(String key, boolean value) { this.key = key; this.defaultValue = value; }
    }

    public enum Degrees {
        DEFAULT("defaultFov"), FLYING("flyingFov"), SLOWNESS("slownessFOV"),
        SPEED("speedFOV"), SPEED_TWO("speedTwoFOV"), SPRINTING("sprintingFOV");
        public final String key;
        public final int defaultValue = 70, min = 30, max = 110;
        Degrees(String key) { this.key = key; }
    }

    public enum Adjustment {
        FLYING_MODIFIER("flyingModifier", 1, 0, 5), FLYING_MIN("flyingMin", -10, -200, 200),
        FLYING_MAX("flyingMax", 10, -200, 200), MOVEMENT_MODIFIER("movementModifier", 1, 0, 5),
        MOVEMENT_MIN("movementMin", -10, -200, 200), MOVEMENT_MAX("movementMax", 10, -200, 200),
        SPRINT_MODIFIER("sprintModifier", 1, 0, 5), SPRINT_MIN("sprintMin", -10, -200, 200),
        SPRINT_MAX("sprintMax", 10, -200, 200), AIMING_MODIFIER("aimingModifier", 1, 0, 5),
        AIMING_MIN("aimingMin", -10, -200, 200), AIMING_MAX("aimingMax", 10, -200, 200);
        public final String key;
        public final float defaultValue, min, max;
        public final int roundTo = 2;
        Adjustment(String key, float value, float min, float max) {
            this.key = key; this.defaultValue = value; this.min = min; this.max = max;
        }
    }

    /** Original options subtree, represented by JDK values instead of a JSON-library dependency. */
    public static final class Settings {
        private final EnumMap<Toggle, Boolean> toggles = new EnumMap<>(Toggle.class);
        private final EnumMap<Degrees, Integer> degrees = new EnumMap<>(Degrees.class);
        private final EnumMap<Adjustment, Float> adjustments = new EnumMap<>(Adjustment.class);
        public Settings() { reset(); }
        public boolean get(Toggle key) { return toggles.get(Objects.requireNonNull(key)); }
        public int get(Degrees key) { return degrees.get(Objects.requireNonNull(key)); }
        public float get(Adjustment key) { return adjustments.get(Objects.requireNonNull(key)); }
        public void set(Toggle key, boolean value) { toggles.put(Objects.requireNonNull(key), value); }
        public void set(Degrees key, int value) { degrees.put(key, Math.max(key.min, Math.min(value, key.max))); }
        public void set(Adjustment key, float value) {
            // C_02697 compares boxed Float, clamps, then rounds by 2, not by 10^2.
            if (Float.compare(value, key.min) < 0) value = key.min;
            if (Float.compare(value, key.max) > 0) value = key.max;
            adjustments.put(key, (float) Math.round(value * key.roundTo) / key.roundTo);
        }
        public void reset() {
            for (Toggle key : Toggle.values()) set(key, key.defaultValue);
            for (Degrees key : Degrees.values()) set(key, key.defaultValue);
            for (Adjustment key : Adjustment.values()) set(key, key.defaultValue);
        }
        public Map<String, Object> saveOptions() {
            Map<String, Object> out = new LinkedHashMap<>();
            for (Toggle key : Toggle.values()) if (get(key) != key.defaultValue) out.put(key.key, get(key));
            for (Degrees key : Degrees.values()) if (get(key) != key.defaultValue) out.put(key.key, get(key));
            for (Adjustment key : Adjustment.values()) if (Float.compare(get(key), key.defaultValue) != 0) out.put(key.key, get(key));
            return Map.copyOf(out);
        }
        /** Missing keys reset to defaults. Invalid typed values fail explicitly before mutation. */
        public void loadOptions(Map<String, ?> options) {
            Objects.requireNonNull(options);
            Settings next = new Settings();
            for (Toggle key : Toggle.values()) if (options.get(key.key) != null) next.set(key, (Boolean) options.get(key.key));
            for (Degrees key : Degrees.values()) if (options.get(key.key) != null) {
                Number n = (Number) options.get(key.key);
                double value = n.doubleValue();
                if (value < key.min || value > key.max || value != Math.rint(value)) throw new IllegalArgumentException(key.key);
                next.set(key, n.intValue());
            }
            for (Adjustment key : Adjustment.values()) if (options.get(key.key) != null) {
                float value = ((Number) options.get(key.key)).floatValue();
                if (!Float.isFinite(value) || value < key.min || value > key.max) throw new IllegalArgumentException(key.key);
                next.set(key, value);
            }
            toggles.putAll(next.toggles); degrees.putAll(next.degrees); adjustments.putAll(next.adjustments);
        }
        public boolean dynamicControlsHidden() { return get(Toggle.STATIC_FOV); }
    }

    public enum ItemInUse { ABSENT, BOW, OTHER }

    /** Item identity is resolved against the native bow singleton before constructing this snapshot. */
    public record PlayerState(boolean flying, boolean sprinting, double movementSpeedAttribute,
                              float walkSpeed, boolean slowness, OptionalInt speedAmplifier,
                              boolean usingItem, ItemInUse itemInUse, int itemUseDurationTicks) {
        public PlayerState { Objects.requireNonNull(speedAmplifier); Objects.requireNonNull(itemInUse); }
    }

    public record Inputs(Optional<PlayerState> player, Optional<Boolean> externalHasDynamicFov,
                         long gameSystemTimeMillis, boolean replayPlayback, boolean replayPaused) {
        public Inputs { Objects.requireNonNull(player); Objects.requireNonNull(externalHasDynamicFov); }
    }

    public static final class BaseFovEvent {
        private float fov;
        public final float sourceSecondaryValue, handPrevious, handCurrent;
        private int writes;
        public BaseFovEvent(float fov, float secondary, float handPrevious, float handCurrent) {
            this.fov = fov; sourceSecondaryValue = secondary;
            this.handPrevious = handPrevious; this.handCurrent = handCurrent;
        }
        public float fov() { return fov; }
        public int writes() { return writes; }
        public void setFov(float value) { fov = value; writes++; }
    }

    public static final class MultiplierEvent {
        private float multiplier;
        private boolean cancelled;
        public MultiplierEvent(float value, boolean cancelled) { multiplier = value; this.cancelled = cancelled; }
        public float multiplier() { return multiplier; }
        public boolean cancelled() { return cancelled; }
        public void setMultiplier(float value) { multiplier = value; }
        public void setCancelled(boolean value) { cancelled = value; }
    }

    public record SmoothingState(long lastUpdate, float current, float target) { }
    private final Settings settings = new Settings();
    private boolean enabled;
    private boolean eventDeliveryAllowed = true;
    private long lastUpdate = -1L;
    private float current = 70.0f, target;

    public Settings settings() { return settings; }
    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean value) { enabled = value; }
    /** The inherited subscription gate; disabling delivery does not clear smoothing state. */
    public void setEventDeliveryAllowed(boolean value) { eventDeliveryAllowed = value; }
    public SmoothingState smoothingState() { return new SmoothingState(lastUpdate, current, target); }
    public boolean usesStaticFov(Inputs inputs) {
        return settings.get(Toggle.STATIC_FOV) || !inputs.externalHasDynamicFov.orElse(true);
    }

    /** C_04466.C_04468 only; the sibling C_04467 is deliberately not subscribed. */
    public void onBaseFov(BaseFovEvent event, Inputs inputs) {
        Objects.requireNonNull(event); Objects.requireNonNull(inputs);
        if (!enabled || !eventDeliveryAllowed) return;
        float next = event.fov();
        if (usesStaticFov(inputs)) {
            next = settings.get(Degrees.DEFAULT);
            event.setFov(next); // Source performs this early write as well as the final smoothed write.
        } else {
            boolean selected = false;
            if (inputs.player.isPresent()) {
                PlayerState p = inputs.player.get();
                if (p.sprinting && settings.get(Toggle.DYNAMIC_SPRINT)) { next = settings.get(Degrees.SPRINTING); selected = true; }
                if (p.flying && settings.get(Toggle.DYNAMIC_FLYING)) { next = settings.get(Degrees.FLYING); selected = true; }
                if (p.slowness && settings.get(Toggle.DYNAMIC_EFFECTS)) { next = settings.get(Degrees.SLOWNESS); selected = true; }
                if (p.speedAmplifier.isPresent() && settings.get(Toggle.DYNAMIC_EFFECTS)) {
                    next = settings.get(p.speedAmplifier.getAsInt() == 0 ? Degrees.SPEED : Degrees.SPEED_TWO);
                    selected = true;
                }
            }
            if (!selected) next = settings.get(Degrees.DEFAULT);
        }
        if (target != next) { target = next; lastUpdate = -1L; }
        if (settings.get(Toggle.SMOOTH_FOV) && current != target) {
            long now = inputs.gameSystemTimeMillis;
            long elapsed = lastUpdate == -1L ? 1L : Math.max(1L, now - lastUpdate);
            if (inputs.replayPlayback && inputs.replayPaused) elapsed = 0L;
            lastUpdate = now;
            current = current + (target - current) * clampStep(0.005f * (float) elapsed);
            if (Math.abs(target - current) < 1.0E-4f) current = target;
        } else current = target;
        event.setFov(current);
    }

    public void onMultiplier(MultiplierEvent event, Inputs inputs) {
        Objects.requireNonNull(event); Objects.requireNonNull(inputs);
        if (!enabled || !eventDeliveryAllowed) return;
        if (usesStaticFov(inputs)) event.setCancelled(true);
        else event.setMultiplier(calculateMultiplier(inputs.player));
    }

    /** Full source arithmetic, including float/double promotion and the pre-bow invalid-value reset. */
    public float calculateMultiplier(Optional<PlayerState> player) {
        Objects.requireNonNull(player);
        if (player.isEmpty()) return 1.0f;
        PlayerState p = player.get();
        double speed = p.movementSpeedAttribute;
        float walk = p.walkSpeed;
        float multiplier = 1.0f;
        if (p.flying && settings.get(Toggle.DYNAMIC_FLYING)) {
            multiplier *= 1.0f + clamp(0.1f * settings.get(Adjustment.FLYING_MODIFIER), Adjustment.FLYING_MIN, Adjustment.FLYING_MAX);
        }
        float movement = (float) ((speed / walk + 1.0) / 2.0);
        float speedFloat = (float) speed;
        float effectShare = Math.abs((speedFloat / (p.sprinting ? 1.3f : 1.0f) - walk) / (speedFloat - walk));
        double delta = !settings.get(Toggle.DYNAMIC_EFFECTS) ? 0.0
                : clamp(effectShare * (movement - 1.0f) * settings.get(Adjustment.MOVEMENT_MODIFIER), Adjustment.MOVEMENT_MIN, Adjustment.MOVEMENT_MAX);
        if (p.sprinting && settings.get(Toggle.DYNAMIC_SPRINT)) {
            delta += clamp((1.0f - effectShare) * (movement - 1.0f) * settings.get(Adjustment.SPRINT_MODIFIER), Adjustment.SPRINT_MIN, Adjustment.SPRINT_MAX);
        }
        multiplier = (float) (multiplier * (1.0 + delta));
        if (walk == 0.0f || Float.isNaN(multiplier) || Float.isInfinite(multiplier)) multiplier = 1.0f;
        if (settings.get(Toggle.DYNAMIC_BOW) && p.usingItem && p.itemInUse == ItemInUse.BOW) {
            float charge = p.itemUseDurationTicks / 20.0f;
            if (charge > 1.0f) charge = 1.0f;
            else charge *= charge;
            multiplier *= 1.0f - clamp(charge * 0.15f * settings.get(Adjustment.AIMING_MODIFIER), Adjustment.AIMING_MIN, Adjustment.AIMING_MAX);
        }
        return multiplier;
    }
    private float clamp(float value, Adjustment min, Adjustment max) {
        return Math.max(settings.get(min), Math.min(value, settings.get(max)));
    }
    private static float clampStep(float value) { return value < 0.0f ? 0.0f : (value > 1.0f ? 1.0f : value); }
}
