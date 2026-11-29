/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.mods.impl;

import com.lunarclient.apollo.option.NumberOption;
import com.lunarclient.apollo.option.SimpleOption;
import io.leangen.geantyref.TypeToken;
import java.awt.Color;

public final class ModArmorstatus {
    public static final SimpleOption<Boolean> ENABLED = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("armorstatus", "enabled")).type(TypeToken.get(Boolean.class))).defaultValue(true)).notifyClient()).build();
    public static final NumberOption<Float> SCALE = ((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)((NumberOption.NumberOptionBuilder)NumberOption.number().node("armorstatus", "scale")).type(TypeToken.get(Float.class))).min(Float.valueOf(0.25f)).max(Float.valueOf(5.0f)).defaultValue(Float.valueOf(1.0f))).notifyClient()).build();
    public static final SimpleOption<Boolean> MOVE_ARMOR_INDIVIDUALLY = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("armorstatus", "move-armor-individually")).type(TypeToken.get(Boolean.class))).defaultValue(false)).notifyClient()).build();
    public static final SimpleOption<Boolean> HIDE_UNBREAKABLE_DURABILITY = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("armorstatus", "hide-unbreakable-durability")).type(TypeToken.get(Boolean.class))).defaultValue(true)).notifyClient()).build();
    public static final SimpleOption<Boolean> ITEM_NAME = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("armorstatus", "item-name")).type(TypeToken.get(Boolean.class))).defaultValue(false)).notifyClient()).build();
    public static final SimpleOption<Boolean> ITEM_COUNT = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("armorstatus", "item-count")).type(TypeToken.get(Boolean.class))).defaultValue(true)).notifyClient()).build();
    public static final SimpleOption<Boolean> SHOW_WHILE_TYPING = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("armorstatus", "show-while-typing")).type(TypeToken.get(Boolean.class))).defaultValue(false)).notifyClient()).build();
    public static final SimpleOption<Boolean> TEXT_SHADOW = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().comment("Adds a shadow to text")).node("armorstatus", "text-shadow")).type(TypeToken.get(Boolean.class))).defaultValue(true)).notifyClient()).build();
    public static final SimpleOption<Boolean> DAMAGE_OVERLAY = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("armorstatus", "damage-overlay")).type(TypeToken.get(Boolean.class))).defaultValue(true)).notifyClient()).build();
    public static final SimpleOption<Boolean> ITEM_DAMAGE = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("armorstatus", "item-damage")).type(TypeToken.get(Boolean.class))).defaultValue(true)).notifyClient()).build();
    public static final SimpleOption<Boolean> ARMOR_DAMAGE = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("armorstatus", "armor-damage")).type(TypeToken.get(Boolean.class))).defaultValue(true)).notifyClient()).build();
    public static final SimpleOption<Boolean> MAX_DAMAGE = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("armorstatus", "max-damage")).type(TypeToken.get(Boolean.class))).defaultValue(false)).notifyClient()).build();
    public static final SimpleOption<Boolean> STATIC_DAMAGE_COLORS = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("armorstatus", "static-damage-colors")).type(TypeToken.get(Boolean.class))).defaultValue(false)).notifyClient()).build();
    public static final SimpleOption<Color> NAME_TEXT_COLOR = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("armorstatus", "name-text-color")).type(TypeToken.get(Color.class))).defaultValue(new Color(255, 255, 255))).notifyClient()).build();
    public static final SimpleOption<Color> HIGHEST_COLOR = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("armorstatus", "highest-color")).type(TypeToken.get(Color.class))).defaultValue(new Color(255, 255, 255))).notifyClient()).build();
    public static final SimpleOption<Color> HIGH_COLOR = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("armorstatus", "high-color")).type(TypeToken.get(Color.class))).defaultValue(new Color(85, 255, 85))).notifyClient()).build();
    public static final SimpleOption<Color> MEDIUM_COLOR = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("armorstatus", "medium-color")).type(TypeToken.get(Color.class))).defaultValue(new Color(255, 255, 85))).notifyClient()).build();
    public static final SimpleOption<Color> MEDIUM_LOW_COLOR = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("armorstatus", "medium-low-color")).type(TypeToken.get(Color.class))).defaultValue(new Color(255, 170, 0))).notifyClient()).build();
    public static final SimpleOption<Color> LOW_COLOR = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("armorstatus", "low-color")).type(TypeToken.get(Color.class))).defaultValue(new Color(255, 85, 85))).notifyClient()).build();
    public static final SimpleOption<Color> LOWEST_COLOR = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("armorstatus", "lowest-color")).type(TypeToken.get(Color.class))).defaultValue(new Color(170, 0, 0))).notifyClient()).build();

    private ModArmorstatus() {
        super();
    }

    static {
    }
}

