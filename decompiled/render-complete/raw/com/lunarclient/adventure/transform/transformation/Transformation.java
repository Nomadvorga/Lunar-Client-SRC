/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.adventure.transform.transformation;

import com.lunarclient.adventure.transform.transformation.TransformationAction;
import java.util.regex.MatchResult;
import net.kyori.adventure.text.BuildableComponent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.ComponentBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@FunctionalInterface
public interface Transformation<C extends BuildableComponent<C, B>, B extends ComponentBuilder<C, B>> {
    default public TransformationAction getTransformationAction() {
        return TransformationAction.MODIFY;
    }

    default public boolean shouldTransform(Component component, B b) {
        return true;
    }

    @NotNull
    public B transform(@Nullable MatchResult var1, @NotNull B var2);

    @NotNull
    default public B applyTransformation(@Nullable MatchResult matchResult, Component component, @NotNull B b) {
        if (!this.shouldTransform(component, b)) {
            return b;
        }
        return this.transform(matchResult, b);
    }

    @Nullable
    default public Object getData() {
        return null;
    }
}

