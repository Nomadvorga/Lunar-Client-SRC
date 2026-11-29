/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.webosr.wrappers;

import com.moonsworth.webosr.NativeHandle;
import com.moonsworth.webosr.input.Mouse;
import java.util.function.BiConsumer;

public final class PlatformInterface
extends NativeHandle {
    private PlatformInterface(long l) {
        super(l);
    }

    public native void setScrollCallback(BiConsumer<Double, Double> var1);

    public void setCursor(Mouse.Cursor cursor) {
        this.setCursor0(cursor.getValue());
    }

    @Override
    protected native void destroy();

    private native void setCursor0(int var1);
}

