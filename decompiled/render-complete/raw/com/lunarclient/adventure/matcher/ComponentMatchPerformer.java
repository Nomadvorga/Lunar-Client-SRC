/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.adventure.matcher;

import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

public interface ComponentMatchPerformer<C> {
    public boolean matches(@NotNull Component var1, @NotNull C var2);
}

