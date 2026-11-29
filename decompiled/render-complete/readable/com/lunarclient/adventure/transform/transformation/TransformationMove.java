/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.adventure.transform.transformation;

import com.lunarclient.adventure.transform.transformation.Transformation;
import com.lunarclient.adventure.transform.transformation.TransformationAction;
import java.util.regex.MatchResult;
import net.kyori.adventure.text.BuildableComponent;
import net.kyori.adventure.text.ComponentBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class TransformationMove<C extends BuildableComponent<C, B>, B extends ComponentBuilder<C, B>>
implements Transformation<C, B> {
    private final int amount;

    public TransformationMove(int n) {
        super();
        this.amount = n;
    }

    @Override
    public TransformationAction getTransformationAction() {
        return TransformationAction.MOVE;
    }

    @Override
    @NotNull
    public B transform(@Nullable MatchResult matchResult, @NotNull B b) {
        return b;
    }

    @Override
    public Object getData() {
        return this.amount;
    }
}

