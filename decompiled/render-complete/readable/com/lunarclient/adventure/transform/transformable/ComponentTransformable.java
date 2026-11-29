/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.adventure.transform.transformable;

import com.lunarclient.adventure.transform.renderer.ComponentTransformRenderer;
import com.lunarclient.adventure.transform.transformation.Transformation;
import java.util.List;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface ComponentTransformable {
    @Nullable
    public <S extends ComponentTransformRenderer.State> ComponentTransformRenderer.TransformableResult renderSelf(@NotNull ComponentTransformRenderer<S> var1, @NotNull Component var2, @Nullable List<Transformation<?, ?>> var3, @NotNull S var4);
}

