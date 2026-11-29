/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.mods.impl;

import com.lunarclient.apollo.option.NumberOption;
import com.lunarclient.apollo.option.SimpleOption;
import io.leangen.geantyref.TypeToken;
import java.awt.Color;

public final class ModWeatherChanger {
    public static final SimpleOption<Boolean> ENABLED = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("weather-changer", "enabled")).type(TypeToken.get(Boolean.class))).defaultValue(false)).notifyClient()).build();
    public static final NumberOption<Float> RAIN_STRENGTH = ((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)NumberOption.number().node("weather-changer", "rain-strength")).type(TypeToken.get(Float.class))).min(Float.valueOf(0.0f)).max(Float.valueOf(1.0f)).defaultValue(Float.valueOf(1.0f))).notifyClient()).build();
    public static final SimpleOption<Color> RAIN_COLOR = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().comment("Augment the rain/snow color")).node("weather-changer", "rain-color")).type(TypeToken.get(Color.class))).defaultValue(new Color(255, 255, 255))).notifyClient()).build();
    public static final SimpleOption<Boolean> THUNDER_STORM = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("weather-changer", "thunder-storm")).type(TypeToken.get(Boolean.class))).defaultValue(false)).notifyClient()).build();
    public static final SimpleOption<Boolean> PLAY_THUNDER_SOUND = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("weather-changer", "play-thunder-sound")).type(TypeToken.get(Boolean.class))).defaultValue(true)).notifyClient()).build();
    public static final NumberOption<Float> LIGHTNING_FREQ = ((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)NumberOption.number().node("weather-changer", "lightning-freq")).type(TypeToken.get(Float.class))).min(Float.valueOf(1.0f)).max(Float.valueOf(20.0f)).defaultValue(Float.valueOf(1.0f))).notifyClient()).build();
    public static final NumberOption<Float> LIGHTNING_RADIUS_XZ = ((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)NumberOption.number().node("weather-changer", "lightning-radius-x-z")).type(TypeToken.get(Float.class))).min(Float.valueOf(8.0f)).max(Float.valueOf(512.0f)).defaultValue(Float.valueOf(128.0f))).notifyClient()).build();
    public static final NumberOption<Float> LIGHTNING_OFFSET_Y = ((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)NumberOption.number().node("weather-changer", "lightning-offset-y")).type(TypeToken.get(Float.class))).min(Float.valueOf(-64.0f)).max(Float.valueOf(64.0f)).defaultValue(Float.valueOf(0.0f))).notifyClient()).build();

    private ModWeatherChanger() {
        super();
    }

    static {
    }
}

