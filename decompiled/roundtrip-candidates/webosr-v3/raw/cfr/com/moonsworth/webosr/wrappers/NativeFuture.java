/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.webosr.wrappers;

import com.moonsworth.webosr.NativeHandle;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public final class NativeFuture
extends NativeHandle
implements Future<String> {
    private NativeFuture(long l) {
        super(l);
    }

    public native boolean isUndefined();

    @Override
    public String get(long l, TimeUnit timeUnit) {
        return this.get0(timeUnit.toNanos(l));
    }

    @Override
    public String get() {
        return this.get0(0L);
    }

    @Override
    public native boolean isDone();

    @Override
    public boolean isCancelled() {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean cancel(boolean bl) {
        throw new UnsupportedOperationException();
    }

    @Override
    protected native void destroy();

    private native String get0(long var1);
}

