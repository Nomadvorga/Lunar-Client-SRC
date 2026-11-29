/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.webosr.wrappers;

import com.moonsworth.webosr.BridgeValueCodec;

public final class PromiseJS<T> {
    private volatile long handle;
    private BridgeValueCodec bridgeCodec;
    private Class<?> bridgeValueType;

    private PromiseJS(long l) {
        this.handle = l;
    }

    public void resolve(T t) {
        if (this.handle == 0L) {
            throw new IllegalStateException("Future already completed");
        }
        if (t == null) {
            this._resolve((String)null);
            return;
        }
        if (this.bridgeCodec != null && this.bridgeValueType != null) {
            this._resolve(this.bridgeCodec.objectToString(t, this.bridgeValueType));
            return;
        }
        if (t instanceof String) {
            this._resolve((String)t);
            return;
        }
        throw new IllegalStateException("No type serializer for " + t.getClass().getName());
    }

    public void _resolve(String string) {
        if (this.handle == 0L) {
            throw new IllegalStateException("Future already completed");
        }
        this.resolve0(string);
        this.handle = 0L;
        this.clearBridgeCodec();
    }

    public void resolve() {
        if (this.handle == 0L) {
            throw new IllegalStateException("Future already completed");
        }
        this.resolve1();
        this.handle = 0L;
        this.clearBridgeCodec();
    }

    public void reject(String string) {
        if (this.handle == 0L) {
            throw new IllegalStateException("Future already completed");
        }
        this.reject0(string);
        this.handle = 0L;
        this.clearBridgeCodec();
    }

    public void reject() {
        if (this.handle == 0L) {
            throw new IllegalStateException("Future already completed");
        }
        this.reject1();
        this.handle = 0L;
        this.clearBridgeCodec();
    }

    public void bindBridgeCodec(BridgeValueCodec bridgeValueCodec, Class<?> clazz) {
        this.bridgeCodec = bridgeValueCodec;
        this.bridgeValueType = clazz;
    }

    private void clearBridgeCodec() {
        this.bridgeCodec = null;
        this.bridgeValueType = null;
    }

    private native void resolve0(String var1);

    private native void resolve1();

    private native void reject0(String var1);

    private native void reject1();
}
