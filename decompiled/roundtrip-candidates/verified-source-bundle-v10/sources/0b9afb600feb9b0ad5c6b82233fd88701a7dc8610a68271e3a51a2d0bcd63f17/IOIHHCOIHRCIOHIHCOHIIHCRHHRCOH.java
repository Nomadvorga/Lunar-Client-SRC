/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;

import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import lombok.Generated;

public enum IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH implements COCIOCRRHIIRIROIHICIROOIIHCHIR
{
    DISABLED("disabled"),
    FORCE_ON("forceOn"),
    FORCE_OFF("forceOff");

    private final String id;

    @Override
    public String id() {
        return this.id;
    }

    @Generated
    private IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(String string2) {
        this.id = string2;
    }

    static {
    }
}

