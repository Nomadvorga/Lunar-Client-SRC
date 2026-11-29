/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.webosr;

public abstract class NativeHandle
implements AutoCloseable {
    private long handle;

    protected NativeHandle(long l) {
        this.handle = l;
    }

    @Override
    public void close() {
        if (this.handle != 0L) {
            this.destroy();
            this.handle = 0L;
        }
    }

    protected abstract void destroy();
}

