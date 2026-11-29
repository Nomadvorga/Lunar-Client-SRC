package dev.renderhud.modules.hitbox;

import java.util.Locale;

/** The exact line-stipple values recovered from Lunar's hitbox owner. */
public enum HitboxLinePattern {
    SOLID(1, 65535),
    DASHED(3, 65280),
    DOTTED(1, 43690);

    private final int factor;
    private final int mask;

    HitboxLinePattern(int factor, int mask) {
        this.factor = factor;
        this.mask = mask;
    }

    public String id() {
        return "hitbox." + name().toLowerCase(Locale.ROOT);
    }

    public int factor() {
        return factor;
    }

    public int getFactor() {
        return factor;
    }

    public int mask() {
        return mask;
    }

    /** Alias matching the decompiled owner's getter name. */
    public int getPattern() {
        return mask;
    }

    /** Returns whether a stipple unit is visible using the owner's factor/mask. */
    public boolean visible(int unit) {
        if (unit < 0) throw new IllegalArgumentException("unit must be non-negative");
        int bit = (unit / factor) & 15;
        return ((mask >>> bit) & 1) != 0;
    }
}
