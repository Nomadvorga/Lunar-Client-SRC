/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.adventure.utils;

import lombok.Generated;
import net.kyori.adventure.text.BuildableComponent;
import net.kyori.adventure.text.ComponentBuilder;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.TranslatableComponent;
import org.jetbrains.annotations.Nullable;

public class ComponentType<C extends BuildableComponent<C, B>, B extends ComponentBuilder<C, B>> {
    static public final ComponentType<? extends BuildableComponent<?, ?>, ? extends ComponentBuilder<?, ?>> COMPONENT = new ComponentType(null);
    static public final ComponentType<TextComponent, TextComponent.Builder> TEXT = new ComponentType(TextComponent.Builder.class);
    static public final ComponentType<TranslatableComponent, TranslatableComponent.Builder> TRANSLATABLE = new ComponentType(TranslatableComponent.Builder.class);
    @Nullable
    private final Class<B> clazz;

    @Nullable
    @Generated
    public Class<B> getClazz() {
        return this.clazz;
    }

    @Generated
    public ComponentType(@Nullable Class<B> clazz) {
        super();
        this.clazz = clazz;
    }

    static {
    }
}

