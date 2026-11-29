package dev.renderhud.modules.hitbox;

import java.util.EnumMap;
import java.util.Map;

/** Runtime settings kept module-local so debug-box ownership remains isolated. */
public final class HitboxSettings {
    public boolean enabled;
    public boolean maxDistanceToggle;
    public int maxDistance = 64;
    public HitboxLinePattern linePattern = HitboxLinePattern.SOLID;

    private final EnumMap<HitboxEntityFamily, Family> families = new EnumMap<>(HitboxEntityFamily.class);

    public HitboxSettings() {
        for (HitboxEntityFamily family : HitboxEntityFamily.values()) families.put(family, new Family());
    }

    public Family family(HitboxEntityFamily family) {
        return families.get(family);
    }

    public Map<HitboxEntityFamily, Family> families() {
        return Map.copyOf(families);
    }

    public HitboxSettings copy() {
        HitboxSettings copy = new HitboxSettings();
        copy.enabled = enabled;
        copy.maxDistanceToggle = maxDistanceToggle;
        copy.maxDistance = maxDistance;
        copy.linePattern = linePattern;
        for (HitboxEntityFamily family : HitboxEntityFamily.values()) {
            Family source = family(family);
            Family target = copy.family(family);
            target.show = source.show;
            target.lineWidth = source.lineWidth;
            target.lineColor = source.lineColor;
            target.lookVector = source.lookVector;
        }
        copy.clamp();
        return copy;
    }

    public void clamp() {
        maxDistance = Math.max(1, Math.min(128, maxDistance));
        if (linePattern == null) linePattern = HitboxLinePattern.SOLID;
        for (Family family : families.values()) family.lineWidth = Math.max(1.0f, Math.min(5.0f, family.lineWidth));
    }

    public void normalize() { clamp(); }

    public static final class Family {
        public boolean show = true;
        public float lineWidth = 1.0f;
        public int lineColor = 0xFFFFFFFF;
        public boolean lookVector;
    }
}
