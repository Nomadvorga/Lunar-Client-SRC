/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.adventure.transform.transformation;

import com.lunarclient.adventure.transform.AddPosition;
import com.lunarclient.adventure.transform.transformation.Transformation;
import com.lunarclient.adventure.transform.transformation.TransformationAction;
import com.lunarclient.adventure.utils.Duo;
import java.util.regex.MatchResult;
import net.kyori.adventure.text.BuildableComponent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.ComponentBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class TransformationAdd<C extends BuildableComponent<C, B>, B extends ComponentBuilder<C, B>>
implements Transformation<C, B> {
    private final Duo<AddPosition, Component> data;

    public TransformationAdd(AddPosition addPosition, Component component) {
        super();
        this.data = Duo.of(addPosition, component);
    }

    @Override
    public TransformationAction getTransformationAction() {
        return TransformationAction.ADD;
    }

    @Override
    @NotNull
    public B transform(@Nullable MatchResult matchResult, @NotNull B b) {
        return b;
    }

    @Override
    public Object getData() {
        return this.data;
    }
}

