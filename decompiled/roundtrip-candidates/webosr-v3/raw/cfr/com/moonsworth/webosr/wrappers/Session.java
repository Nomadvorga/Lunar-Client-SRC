/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.webosr.wrappers;

import com.moonsworth.webosr.NativeHandle;

public final class Session
extends NativeHandle {
    private Session(long l) {
        super(l);
    }

    public native boolean isPersistent();

    public native String name();

    @Override
    protected native void destroy();
}

