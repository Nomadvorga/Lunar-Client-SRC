/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.adventure.transform.transformation;

import com.lunarclient.adventure.transform.TransformFunctor;
import com.lunarclient.adventure.transform.transformation.TransformationAction;
import com.lunarclient.adventure.transform.transformation.TransformationImpl;
import java.util.regex.MatchResult;
import net.kyori.adventure.text.BuildableComponent;
import net.kyori.adventure.text.ComponentBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class TransformationFunctor<C extends BuildableComponent<C, B>, B extends ComponentBuilder<C, B>>
extends TransformationImpl<C, B> {
    @NotNull
    private final TransformFunctor<C, B> transformFunctor;

    public TransformationFunctor(TransformationAction transformationAction, @NotNull TransformFunctor<C, B> transformFunctor) {
        super(transformationAction);
        this.transformFunctor = transformFunctor;
    }

    @Override
    @NotNull
    public B transform(@Nullable MatchResult matchResult, @NotNull B b) {
        return this.transformFunctor.apply(matchResult, b);
    }
}

