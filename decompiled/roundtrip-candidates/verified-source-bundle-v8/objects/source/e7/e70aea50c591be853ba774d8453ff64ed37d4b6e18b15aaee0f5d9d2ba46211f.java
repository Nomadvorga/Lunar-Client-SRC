/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import lombok.Generated;

public enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    SERVER(false),
    CLIENT_INTERNAL(true),
    CLIENT_REMOTE(true),
    CLIENT_CRITERIA(true),
    CLIENT_OVERRIDE(true);

    private final boolean client;

    @Generated
    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(boolean bl) {
        this.client = bl;
    }

    @Generated
    public boolean isClient() {
        return this.client;
    }

    static {
    }
}

