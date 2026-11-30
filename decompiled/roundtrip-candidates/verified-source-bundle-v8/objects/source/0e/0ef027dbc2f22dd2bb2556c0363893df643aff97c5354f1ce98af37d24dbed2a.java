/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.apache.commons.lang3.text.WordUtils
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CCIHRCIHIIRIRCCRORROORHRRRICCC;

import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import lombok.Generated;
import org.apache.commons.lang3.text.WordUtils;

public enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC implements COCIOCRRHIIRIROIHICIROOIIHCHIR
{
    THIRD("thirdPerson", 1),
    FORWARD("forward", 2),
    FIRST("firstPerson", 0);

    private String id;
    private int perspective;

    @Override
    public String id() {
        return WordUtils.capitalize((String)this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.id, new Object[0]));
    }

    @Generated
    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string2, int n2) {
        this.id = string2;
        this.perspective = n2;
    }

    @Generated
    public String getId() {
        return this.id;
    }

    @Generated
    public int getPerspective() {
        return this.perspective;
    }

    static {
    }
}

