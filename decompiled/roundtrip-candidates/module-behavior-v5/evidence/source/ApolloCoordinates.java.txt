/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.mods.impl;

import com.lunarclient.apollo.option.NumberOption;
import com.lunarclient.apollo.option.SimpleOption;
import io.leangen.geantyref.TypeToken;
import java.awt.Color;

public final class ModCoordinates {
    public static final SimpleOption<Boolean> ENABLED = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("coordinates", "enabled")).type(TypeToken.get(Boolean.class))).defaultValue(true)).notifyClient()).build();
    public static final NumberOption<Float> SCALE = ((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)NumberOption.number().node("coordinates", "scale")).type(TypeToken.get(Float.class))).min(Float.valueOf(0.25f)).max(Float.valueOf(5.0f)).defaultValue(Float.valueOf(1.0f))).notifyClient()).build();
    public static final SimpleOption<Boolean> TEXT_SHADOW = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().comment("Adds a shadow to text")).node("coordinates", "text-shadow")).type(TypeToken.get(Boolean.class))).defaultValue(true)).notifyClient()).build();
    public static final SimpleOption<Boolean> SHOW_WHILE_TYPING = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("coordinates", "show-while-typing")).type(TypeToken.get(Boolean.class))).defaultValue(true)).notifyClient()).build();
    public static final SimpleOption<Boolean> BACKGROUND = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("coordinates", "background")).type(TypeToken.get(Boolean.class))).defaultValue(true)).notifyClient()).build();
    public static final SimpleOption<Boolean> BORDER = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("coordinates", "border")).type(TypeToken.get(Boolean.class))).defaultValue(false)).notifyClient()).build();
    public static final NumberOption<Float> BORDER_THICKNESS = ((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)NumberOption.number().node("coordinates", "border-thickness")).type(TypeToken.get(Float.class))).min(Float.valueOf(0.5f)).max(Float.valueOf(3.0f)).defaultValue(Float.valueOf(0.5f))).notifyClient()).build();
    public static final SimpleOption<Boolean> DECIMAL_COORDINATES = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("coordinates", "decimal-coordinates")).type(TypeToken.get(Boolean.class))).defaultValue(false)).notifyClient()).build();
    public static final SimpleOption<Boolean> MOVE_CHILDREN_INDIVIDUALLY = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("coordinates", "move-children-individually")).type(TypeToken.get(Boolean.class))).defaultValue(false)).notifyClient()).build();
    public static final SimpleOption<Color> BACKGROUND_COLOR = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("coordinates", "background-color")).type(TypeToken.get(Color.class))).defaultValue(new Color(0, 0, 0, 111))).notifyClient()).build();
    public static final SimpleOption<Color> BORDER_COLOR = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("coordinates", "border-color")).type(TypeToken.get(Color.class))).defaultValue(new Color(0, 0, 0, 159))).notifyClient()).build();

    private ModCoordinates() {
        super();
    }

    static {
    }
}

