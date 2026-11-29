package dev.renderhud.modules.weatherchanger;

/**
 * Source-derived Weather Changer settings from ModWeatherChanger: enabled=false,
 * rainStrength=1.0 in [0, 1], rainColor=white (Apollo declares
 * {@code new Color(255, 255, 255)}, stored here as a packed RGB int),
 * thunderStorm=false, playThunderSound=true, lightningFreq=1.0 in [1, 20],
 * lightningRadiusXz=128.0 in [8, 512], lightningOffsetY=0.0 in [-64, 64].
 * The native owner lives outside the recovered render dependency graph, so only
 * the option contract is source-derived here.
 */
public final class WeatherChangerSettings {
    public static final float RAIN_STRENGTH_MIN = 0.0f;
    public static final float RAIN_STRENGTH_MAX = 1.0f;
    public static final int RAIN_COLOR_DEFAULT = 0xFFFFFF;
    public static final float LIGHTNING_FREQ_MIN = 1.0f;
    public static final float LIGHTNING_FREQ_MAX = 20.0f;
    public static final float LIGHTNING_RADIUS_XZ_MIN = 8.0f;
    public static final float LIGHTNING_RADIUS_XZ_MAX = 512.0f;
    public static final float LIGHTNING_OFFSET_Y_MIN = -64.0f;
    public static final float LIGHTNING_OFFSET_Y_MAX = 64.0f;

    public boolean enabled = false;
    public float rainStrength = 1.0f;
    public int rainColorRgb = RAIN_COLOR_DEFAULT;
    public boolean thunderStorm = false;
    public boolean playThunderSound = true;
    public float lightningFreq = 1.0f;
    public float lightningRadiusXz = 128.0f;
    public float lightningOffsetY = 0.0f;

    public WeatherChangerSettings copy() {
        WeatherChangerSettings copy = new WeatherChangerSettings();
        copy.enabled = enabled;
        copy.rainStrength = rainStrength;
        copy.rainColorRgb = rainColorRgb;
        copy.thunderStorm = thunderStorm;
        copy.playThunderSound = playThunderSound;
        copy.lightningFreq = lightningFreq;
        copy.lightningRadiusXz = lightningRadiusXz;
        copy.lightningOffsetY = lightningOffsetY;
        return copy;
    }

    public void normalize() {
        rainStrength = Math.max(RAIN_STRENGTH_MIN, Math.min(RAIN_STRENGTH_MAX, rainStrength));
        rainColorRgb &= 0xFFFFFF;
        lightningFreq = Math.max(LIGHTNING_FREQ_MIN, Math.min(LIGHTNING_FREQ_MAX, lightningFreq));
        lightningRadiusXz = Math.max(LIGHTNING_RADIUS_XZ_MIN, Math.min(LIGHTNING_RADIUS_XZ_MAX, lightningRadiusXz));
        lightningOffsetY = Math.max(LIGHTNING_OFFSET_Y_MIN, Math.min(LIGHTNING_OFFSET_Y_MAX, lightningOffsetY));
    }
}
