/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.adventure.transform;

import java.util.regex.MatchResult;
import net.kyori.adventure.text.BuildableComponent;
import net.kyori.adventure.text.ComponentBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@FunctionalInterface
public interface TransformFunctor<C extends BuildableComponent<C, B>, B extends ComponentBuilder<C, B>> {
    @NotNull
    public B apply(@Nullable MatchResult var1, @NotNull B var2);
}

