package dev.renderhud.modules.crosshair;

import java.util.Arrays;

/**
 * Lunar's CROSSHAIR module: the root holds the module toggle plus the NORMAL child's options;
 * {@link #friendly} and {@link #enemy} are the other two children, each with their own options.
 */
public final class CrosshairSettings {
    public enum Mode { SIMPLE, PRESET, CUSTOM }
    public enum Scale { SMALL(1), NORMAL(2), LARGE(3), AUTO(4); final int value; Scale(int value) { this.value = value; } }
    /** Child ids; {@code id} matches Lunar's CROSSHAIR_* texture names. */
    public enum Type {
        NORMAL("CROSSHAIR_NORMAL"), FRIENDLY("CROSSHAIR_FRIENDLY"), ENEMY("CROSSHAIR_ENEMY");
        public final String id;
        Type(String id) { this.id = id; }
    }

    /** Module toggle on the root; child toggle on {@link #friendly}/{@link #enemy} (default off). */
    public boolean enabled;
    /** The NORMAL child's toggle (default on). */
    public boolean normalEnabled = true;
    public Mode mode = Mode.SIMPLE;
    public int thickness = 1;
    public int width = 4;
    public int height = 4;
    public int gap;
    public boolean dot = true;
    public int dotSize = 3;
    public boolean outline;
    public int outlineColor = 0x88000000;
    public float outlineThickness = 0.5f;
    public int color = 0xFFFFFFFF;
    public boolean colorVanilla = true;
    public boolean customScale;
    public Scale scale = Scale.NORMAL;
    public boolean healthColorShift;
    public int healthShiftColor = 0xFFFF0000;
    public int healthShiftThreshold = 5;
    public boolean dynamicBow;
    public boolean dynamicAttack;
    public boolean visibleInSpectator = true;

    /** A 37x37 custom bitmap, row-major, matching the native 1369 element array. */
    public boolean[] customBitmap = new boolean[37 * 37];

    public CrosshairSettings friendly;
    public CrosshairSettings enemy;

    /** Lunar's general "showInF5" option, kept on the root because there is no general settings page here. */
    public boolean showInF5 = true;

    public CrosshairSettings() {
        this(true);
    }

    private CrosshairSettings(boolean root) {
        if (root) {
            friendly = new CrosshairSettings(false);
            enemy = new CrosshairSettings(false);
        }
    }

    /** A FRIENDLY/ENEMY child with Lunar's defaults (disabled). */
    public static CrosshairSettings child() {
        return new CrosshairSettings(false);
    }

    public boolean root() {
        return friendly != null;
    }

    public CrosshairSettings child(Type type) {
        return switch (type) {
            case NORMAL -> this;
            case FRIENDLY -> friendly;
            case ENEMY -> enemy;
        };
    }

    public boolean childEnabled(Type type) {
        return type == Type.NORMAL ? normalEnabled : child(type).enabled;
    }

    /** What the crosshair is pointing at, as far as child selection is concerned. */
    public enum Pointed { NONE, PLAYER, LIVING }

    /**
     * Lunar's child choice: players are FRIENDLY only when on the friend list and ENEMY when not a friend and
     * visible; other living entities are ENEMY when hostile and FRIENDLY otherwise.
     */
    public Type target(Pointed pointed, boolean friend, boolean invisible, boolean hostile) {
        boolean enemyOn = childEnabled(Type.ENEMY), friendlyOn = childEnabled(Type.FRIENDLY);
        if (!enemyOn && !friendlyOn) return Type.NORMAL;
        return switch (pointed) {
            case PLAYER -> friendlyOn && friend ? Type.FRIENDLY
                    : enemyOn && !friend && !invisible ? Type.ENEMY : Type.NORMAL;
            case LIVING -> enemyOn && hostile ? Type.ENEMY : friendlyOn && !hostile ? Type.FRIENDLY : Type.NORMAL;
            case NONE -> Type.NORMAL;
        };
    }

    public CrosshairSettings copy() {
        CrosshairSettings copy = new CrosshairSettings(false);
        copyOptions(this, copy);
        copy.enabled = enabled;
        copy.normalEnabled = normalEnabled;
        copy.showInF5 = showInF5;
        if (friendly != null) copy.friendly = friendly.copy();
        if (enemy != null) copy.enemy = enemy.copy();
        return copy;
    }

    /** Lunar's "copyFromNormal": every option except the child toggle. */
    public static void copyOptions(CrosshairSettings from, CrosshairSettings to) {
        to.mode = from.mode; to.thickness = from.thickness; to.width = from.width; to.height = from.height;
        to.gap = from.gap; to.dot = from.dot; to.dotSize = from.dotSize; to.outline = from.outline;
        to.outlineColor = from.outlineColor; to.outlineThickness = from.outlineThickness; to.color = from.color;
        to.colorVanilla = from.colorVanilla; to.customScale = from.customScale; to.scale = from.scale;
        to.healthColorShift = from.healthColorShift; to.healthShiftColor = from.healthShiftColor;
        to.healthShiftThreshold = from.healthShiftThreshold; to.dynamicBow = from.dynamicBow;
        to.dynamicAttack = from.dynamicAttack; to.visibleInSpectator = from.visibleInSpectator;
        to.customBitmap = Arrays.copyOf(from.customBitmap, from.customBitmap.length);
    }

    public void normalize() {
        thickness = clamp(thickness, 1, 5); width = clamp(width, 0, 16);
        height = clamp(height, 0, 16); gap = clamp(gap, 0, 8); dotSize = clamp(dotSize, 1, 15);
        outlineThickness = Math.clamp(Float.isFinite(outlineThickness) ? outlineThickness : .5f, 0, 1);
        healthShiftThreshold = clamp(healthShiftThreshold, 1, 20);
        if (mode == null) mode = Mode.SIMPLE;
        if (scale == null) scale = Scale.NORMAL;
        if (customBitmap == null || customBitmap.length != 37 * 37) customBitmap = new boolean[37 * 37];
        if (friendly != null) friendly.normalize();
        if (enemy != null) enemy.normalize();
    }

    private static int clamp(int value, int min, int max) { return Math.clamp(value, min, max); }
}
