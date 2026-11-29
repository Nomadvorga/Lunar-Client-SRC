package dev.renderhud.modules.cooldown;

import java.util.Objects;

/** Local representation of Apollo DisplayCooldownMessage. Duration is milliseconds. */
public record CooldownMessage(String name, long durationMillis, String iconId,
                              ApolloCooldownStyle style) {
    public CooldownMessage {
        Objects.requireNonNull(name, "name");
        if (name.isBlank()) throw new IllegalArgumentException("name must not be blank");
        if (durationMillis <= 0) throw new IllegalArgumentException("durationMillis must be positive");
        Objects.requireNonNull(iconId, "iconId");
    }
}
