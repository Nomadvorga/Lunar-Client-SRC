package dev.renderhud.modules.crosshair;

import java.util.Arrays;

/** The option contract recovered from Lunar's HCOOHOOCIIIHOICIOCHCOCCOIIIIIH owner. */
public final class CrosshairSettings {
    public enum Mode { SIMPLE, PRESET, CUSTOM }
    public enum Scale { SMALL(1), NORMAL(2), LARGE(3), AUTO(4); final int value; Scale(int value) { this.value = value; } }
    public enum ColorMode { NORMAL, FRIENDLY, ENEMY, DYNAMIC }

    public boolean enabled;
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
    public int friendlyColor = 0xFF33FF33;
    public int enemyColor = 0xFFFF3333;
    public boolean colorVanilla = true;
    public boolean customScale;
    public Scale scale = Scale.NORMAL;
    public boolean healthColorShift;
    public int healthShiftColor = 0xFFFF0000;
    public int healthShiftThreshold = 5;
    public boolean dynamicBow;
    public boolean dynamicAttack;
    public boolean visibleInSpectator = true;
    public ColorMode colorMode = ColorMode.NORMAL;

    /** A 37x37 custom bitmap, row-major, matching the native 1369 element array. */
    public boolean[] customBitmap = new boolean[37 * 37];

    public CrosshairSettings copy() {
        CrosshairSettings copy = new CrosshairSettings();
        copy.enabled = enabled; copy.mode = mode; copy.thickness = thickness;
        copy.width = width; copy.height = height; copy.gap = gap; copy.dot = dot;
        copy.dotSize = dotSize; copy.outline = outline; copy.outlineColor = outlineColor;
        copy.outlineThickness = outlineThickness; copy.color = color; copy.colorVanilla = colorVanilla;
         copy.customScale = customScale; copy.scale = scale; copy.friendlyColor = friendlyColor; copy.enemyColor = enemyColor;
         copy.healthColorShift = healthColorShift;
        copy.healthShiftColor = healthShiftColor; copy.healthShiftThreshold = healthShiftThreshold;
        copy.dynamicBow = dynamicBow; copy.dynamicAttack = dynamicAttack;
        copy.visibleInSpectator = visibleInSpectator; copy.colorMode = colorMode;
        copy.customBitmap = Arrays.copyOf(customBitmap, customBitmap.length);
        return copy;
    }

    public void normalize() {
        thickness = clamp(thickness, 1, 5); width = clamp(width, 0, 16);
        height = clamp(height, 0, 16); gap = clamp(gap, 0, 8); dotSize = clamp(dotSize, 1, 15);
        outlineThickness = Math.clamp(Float.isFinite(outlineThickness) ? outlineThickness : .5f, 0, 1);
        healthShiftThreshold = clamp(healthShiftThreshold, 1, 20);
        if (customBitmap == null || customBitmap.length != 37 * 37) customBitmap = new boolean[37 * 37];
    }

    private static int clamp(int value, int min, int max) { return Math.clamp(value, min, max); }
}
