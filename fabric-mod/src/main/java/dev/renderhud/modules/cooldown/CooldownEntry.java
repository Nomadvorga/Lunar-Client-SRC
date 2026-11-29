package dev.renderhud.modules.cooldown;

import java.util.Objects;

/** A running cooldown, retaining the source duration and start timestamp. */
public record CooldownEntry(String name, long durationMillis, String iconId,
                            ApolloCooldownStyle style, long startedAtMillis) {
    public CooldownEntry {
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(iconId, "iconId");
        if (durationMillis <= 0) throw new IllegalArgumentException("durationMillis must be positive");
    }

    public static CooldownEntry start(CooldownMessage message, long nowMillis) {
        return new CooldownEntry(message.name(), message.durationMillis(), message.iconId(),
                message.style(), nowMillis);
    }

    public long remainingMillis(long nowMillis) {
        return Math.max(0L, durationMillis - Math.max(0L, nowMillis - startedAtMillis));
    }

    public boolean expired(long nowMillis) {
        return nowMillis - startedAtMillis >= durationMillis;
    }

    public CooldownEntry restart(long nowMillis) {
        return new CooldownEntry(name, durationMillis, iconId, style, nowMillis);
    }
}
