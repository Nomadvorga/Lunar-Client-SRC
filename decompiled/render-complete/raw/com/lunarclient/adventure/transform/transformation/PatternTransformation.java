/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.adventure.transform.transformation;

import com.lunarclient.adventure.pattern.ComponentPattern;
import com.lunarclient.adventure.transform.transformation.Transformation;
import com.lunarclient.adventure.transform.transformation.TransformationAction;
import java.util.regex.MatchResult;
import net.kyori.adventure.text.BuildableComponent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.ComponentBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class PatternTransformation<C extends BuildableComponent<C, B>, B extends ComponentBuilder<C, B>>
implements Transformation<C, B> {
    @NotNull
    private final Transformation<C, B> delegate;
    private final ComponentPattern componentPattern;

    public PatternTransformation(@NotNull Transformation<C, B> transformation, ComponentPattern componentPattern) {
        super();
        this.delegate = transformation;
        this.componentPattern = componentPattern;
    }

    @Override
    public TransformationAction getTransformationAction() {
        return this.delegate.getTransformationAction();
    }

    @Override
    public boolean shouldTransform(Component component, B b) {
        return this.componentPattern.matches(component) && this.delegate.shouldTransform(component, b);
    }

    @Override
    @NotNull
    public B transform(@Nullable MatchResult matchResult, @NotNull B b) {
        return this.delegate.transform(matchResult, b);
    }

    @Override
    @NotNull
    public B applyTransformation(@Nullable MatchResult matchResult, Component component, @NotNull B b) {
        return this.delegate.applyTransformation(matchResult, component, b);
    }
}

