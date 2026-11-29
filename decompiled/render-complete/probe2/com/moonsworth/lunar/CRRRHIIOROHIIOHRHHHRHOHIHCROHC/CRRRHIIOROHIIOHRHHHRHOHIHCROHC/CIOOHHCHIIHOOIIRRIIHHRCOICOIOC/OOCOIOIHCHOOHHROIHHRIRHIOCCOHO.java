/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import lombok.Generated;

public enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO implements CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
{
    DYNAMIC_WRITE(false, true, 35048),
    STATIC_WRITE(false, true, 35044),
    STREAM_WRITE(false, true, 35040),
    STATIC_READ(true, false, 35045),
    DYNAMIC_READ(true, false, 35049),
    STREAM_READ(true, false, 35041),
    DYNAMIC_COPY(false, false, 35050),
    STATIC_COPY(false, false, 35046),
    STREAM_COPY(false, false, 35042);

    private final boolean readable;
    private final boolean writable;
    private final int glId;

    @Override
    public boolean isSupported() {
        return true;
    }

    @Generated
    public boolean isReadable() {
        return this.readable;
    }

    @Generated
    public boolean isWritable() {
        return this.writable;
    }

    @Override
    @Generated
    public int getGlId() {
        return this.glId;
    }

    @Generated
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(boolean bl, boolean bl2, int n2) {
        this.readable = bl;
        this.writable = bl2;
        this.glId = n2;
    }

    static {
    }
}

