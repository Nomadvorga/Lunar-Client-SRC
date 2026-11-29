/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.adventure.utils;

public class BooleanHolder {
    private boolean bool;

    public BooleanHolder(boolean bl) {
        super();
        this.bool = bl;
    }

    public boolean get() {
        return this.bool;
    }

    public boolean isTrue() {
        return this.bool;
    }

    public boolean isFalse() {
        return !this.bool;
    }

    public void set(boolean bl) {
        this.bool = bl;
    }

    public void setFalse() {
        this.bool = false;
    }

    public void setTrue() {
        this.bool = true;
    }
}

