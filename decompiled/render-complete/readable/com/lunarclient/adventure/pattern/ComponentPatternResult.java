/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.adventure.pattern;

import java.util.function.Supplier;
import org.jetbrains.annotations.NotNull;

public enum ComponentPatternResult {
    RUN,
    CONTINUE,
    NEXT_COMPONENT,
    BREAK,
    BREAK_NO_CHILDREN,
    SOFT_STOP,
    STOP;


    private ComponentPatternResult() {
    }

    @NotNull
    public ComponentPatternResult and(@NotNull Supplier<ComponentPatternResult> supplier) {
        if (this == STOP) {
            return this;
        }
        ComponentPatternResult componentPatternResult = supplier.get();
        return this.ordinal() > componentPatternResult.ordinal() ? this : componentPatternResult;
    }

    static {
    }
}

