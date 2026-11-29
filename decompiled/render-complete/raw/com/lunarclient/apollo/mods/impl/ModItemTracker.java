/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.mods.impl;

import com.lunarclient.apollo.option.NumberOption;
import com.lunarclient.apollo.option.SimpleOption;
import io.leangen.geantyref.TypeToken;

public final class ModItemTracker {
    public static final SimpleOption<Boolean> ENABLED = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("item-tracker", "enabled")).type(TypeToken.get(Boolean.class))).defaultValue(false)).notifyClient()).build();
    public static final NumberOption<Float> SCALE = ((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)NumberOption.number().node("item-tracker", "scale")).type(TypeToken.get(Float.class))).min(Float.valueOf(0.25f)).max(Float.valueOf(5.0f)).defaultValue(Float.valueOf(1.0f))).notifyClient()).build();
    public static final SimpleOption<Boolean> TEXT_SHADOW = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().comment("Adds a shadow to text")).node("item-tracker", "text-shadow")).type(TypeToken.get(Boolean.class))).defaultValue(false)).notifyClient()).build();
    public static final SimpleOption<Boolean> SKYBLOCK_ONLY = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("item-tracker", "skyblock-only")).type(TypeToken.get(Boolean.class))).defaultValue(false)).notifyClient()).build();
    public static final NumberOption<Float> POPUP_DURATION_SEC = ((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)NumberOption.number().comment("How long the text should stay on screen (seconds)")).node("item-tracker", "popup-duration-sec")).type(TypeToken.get(Float.class))).min(Float.valueOf(0.1f)).max(Float.valueOf(30.0f)).defaultValue(Float.valueOf(5.0f))).notifyClient()).build();

    private ModItemTracker() {
        super();
    }

    static {
    }
}

