/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.apache.commons.lang3.text.WordUtils
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import lombok.Generated;
import org.apache.commons.lang3.text.WordUtils;

public enum HRIIORRRCCIIHRRIOHOHHIHROCIOHI implements COCIOCRRHIIRIROIHICIROOIIHCHIR
{
    CUSTOM("custom"),
    OFF("off"),
    NORMAL("normal"),
    HIGH("high");

    final private String id;

    @Override
    public String id() {
        return WordUtils.capitalize((String)this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.id, new Object[0]));
    }

    @Generated
    private HRIIORRRCCIIHRRIOHOHHIHROCIOHI(String string2) {
        this.id = string2;
    }

    static {
    }
}

