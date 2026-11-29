/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.mods.impl;

import com.lunarclient.apollo.option.NumberOption;
import com.lunarclient.apollo.option.SimpleOption;
import io.leangen.geantyref.TypeToken;
import java.awt.Color;

public final class ModItemCounter {
    public static final SimpleOption<Boolean> ENABLED = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("item-counter", "enabled")).type(TypeToken.get(Boolean.class))).defaultValue(false)).notifyClient()).build();
    public static final NumberOption<Float> SCALE = ((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)NumberOption.number().node("item-counter", "scale")).type(TypeToken.get(Float.class))).min(Float.valueOf(0.25f)).max(Float.valueOf(5.0f)).defaultValue(Float.valueOf(1.0f))).notifyClient()).build();
    public static final NumberOption<Float> CHILD_SCALE = ((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)NumberOption.number().node("item-counter", "child-scale")).type(TypeToken.get(Float.class))).min(Float.valueOf(0.5f)).max(Float.valueOf(1.5f)).defaultValue(Float.valueOf(1.0f))).notifyClient()).build();
    public static final SimpleOption<Boolean> ITEM_COUNTER_GROUPED = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().comment("Grouped mode takes the existing item counters and groups them together into a single box")).node("item-counter", "item-counter-grouped")).type(TypeToken.get(Boolean.class))).defaultValue(false)).notifyClient()).build();
    public static final SimpleOption<Boolean> BACKGROUND = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("item-counter", "background")).type(TypeToken.get(Boolean.class))).defaultValue(true)).notifyClient()).build();
    public static final SimpleOption<Boolean> BORDER = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("item-counter", "border")).type(TypeToken.get(Boolean.class))).defaultValue(false)).notifyClient()).build();
    public static final SimpleOption<Color> BACKGROUND_COLOR = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("item-counter", "background-color")).type(TypeToken.get(Color.class))).defaultValue(new Color(0, 0, 0, 111))).notifyClient()).build();
    public static final SimpleOption<Color> BORDER_COLOR = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("item-counter", "border-color")).type(TypeToken.get(Color.class))).defaultValue(new Color(0, 0, 0, 111))).notifyClient()).build();
    public static final NumberOption<Float> BORDER_THICKNESS = ((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)NumberOption.number().node("item-counter", "border-thickness")).type(TypeToken.get(Float.class))).min(Float.valueOf(0.5f)).max(Float.valueOf(3.0f)).defaultValue(Float.valueOf(0.5f))).notifyClient()).build();

    private ModItemCounter() {
        super();
    }

    static {
    }
}

