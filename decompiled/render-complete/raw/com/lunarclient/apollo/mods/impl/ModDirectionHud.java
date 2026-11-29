/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.mods.impl;

import com.lunarclient.apollo.option.NumberOption;
import com.lunarclient.apollo.option.SimpleOption;
import io.leangen.geantyref.TypeToken;
import java.awt.Color;

public final class ModDirectionHud {
    public static final SimpleOption<Boolean> ENABLED = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("direction-hud", "enabled")).type(TypeToken.get(Boolean.class))).defaultValue(true)).notifyClient()).build();
    public static final NumberOption<Float> SCALE = ((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)NumberOption.number().node("direction-hud", "scale")).type(TypeToken.get(Float.class))).min(Float.valueOf(0.25f)).max(Float.valueOf(5.0f)).defaultValue(Float.valueOf(1.0f))).notifyClient()).build();
    public static final NumberOption<Float> WIDTH = ((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)NumberOption.number().node("direction-hud", "width")).type(TypeToken.get(Float.class))).min(Float.valueOf(168.0f)).max(Float.valueOf(448.0f)).defaultValue(Float.valueOf(280.0f))).notifyClient()).build();
    public static final SimpleOption<Boolean> TEXT_SHADOW = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().comment("Adds a shadow to text")).node("direction-hud", "text-shadow")).type(TypeToken.get(Boolean.class))).defaultValue(false)).notifyClient()).build();
    public static final SimpleOption<Boolean> BOLD_DIRECTIONS = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().comment("Show the cardinal directions in BOLD.")).node("direction-hud", "bold-directions")).type(TypeToken.get(Boolean.class))).defaultValue(false)).notifyClient()).build();
    public static final SimpleOption<Boolean> BACKGROUND = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("direction-hud", "background")).type(TypeToken.get(Boolean.class))).defaultValue(false)).notifyClient()).build();
    public static final SimpleOption<Boolean> BORDER = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("direction-hud", "border")).type(TypeToken.get(Boolean.class))).defaultValue(false)).notifyClient()).build();
    public static final NumberOption<Float> BORDER_THICKNESS = ((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)NumberOption.number().node("direction-hud", "border-thickness")).type(TypeToken.get(Float.class))).min(Float.valueOf(0.5f)).max(Float.valueOf(3.0f)).defaultValue(Float.valueOf(0.5f))).notifyClient()).build();
    public static final SimpleOption<Boolean> SHOW_WITH_TAB = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().comment("Choose whether to show the Direction HUD when TAB is open.")).node("direction-hud", "show-with-tab")).type(TypeToken.get(Boolean.class))).defaultValue(false)).notifyClient()).build();
    public static final SimpleOption<Boolean> SHOW_MARKER = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("direction-hud", "show-marker")).type(TypeToken.get(Boolean.class))).defaultValue(true)).notifyClient()).build();
    public static final SimpleOption<Boolean> SHOW_MARKER_VALUE = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("direction-hud", "show-marker-value")).type(TypeToken.get(Boolean.class))).defaultValue(true)).notifyClient()).build();
    public static final SimpleOption<Boolean> SHOW_WAYPOINTS = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("direction-hud", "show-waypoints")).type(TypeToken.get(Boolean.class))).defaultValue(true)).notifyClient()).build();
    public static final SimpleOption<Boolean> SHOW_TEAMMATES = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("direction-hud", "show-teammates")).type(TypeToken.get(Boolean.class))).defaultValue(true)).notifyClient()).build();
    public static final SimpleOption<Boolean> SHOW_EXTERNAL_MARKERS = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().comment("Show markers from the Markers Mod.")).node("direction-hud", "show-external-markers")).type(TypeToken.get(Boolean.class))).defaultValue(true)).notifyClient()).build();
    public static final SimpleOption<Color> BACKGROUND_COLOR = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("direction-hud", "background-color")).type(TypeToken.get(Color.class))).defaultValue(new Color(0, 0, 0, 111))).notifyClient()).build();
    public static final SimpleOption<Color> BORDER_COLOR = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("direction-hud", "border-color")).type(TypeToken.get(Color.class))).defaultValue(new Color(0, 0, 0, 159))).notifyClient()).build();
    public static final SimpleOption<Color> MARKER_COLOR = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("direction-hud", "marker-color")).type(TypeToken.get(Color.class))).defaultValue(new Color(255, 255, 255))).notifyClient()).build();
    public static final SimpleOption<Color> DIRECTION_COLOR = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("direction-hud", "direction-color")).type(TypeToken.get(Color.class))).defaultValue(new Color(255, 255, 255))).notifyClient()).build();
    @Deprecated
    public static final SimpleOption<Boolean> USE_LEGACY_STYLE = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("direction-hud", "use-legacy-style")).type(TypeToken.get(Boolean.class))).defaultValue(false)).notifyClient()).build();

    private ModDirectionHud() {
        super();
    }

    static {
    }
}

