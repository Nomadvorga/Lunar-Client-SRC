/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.apache.commons.lang3.text.WordUtils
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import java.util.Locale;
import lombok.Generated;
import org.apache.commons.lang3.text.WordUtils;

public enum CRIHCRIRROOHHOHCCHOCIICHHIRRHR implements COCIOCRRHIIRIROIHICIROOIIHCHIR
{
    ALWAYS("always"),
    SKYBLOCK_ONLY("skyBlockOnly"),
    NEVER("never");

    final private String id;

    @Override
    public String id() {
        return WordUtils.capitalize((String)this.name().toLowerCase(Locale.ROOT).replace("_", " "));
    }

    @Override
    public String toString() {
        return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.id, new Object[0]);
    }

    @Generated
    public String getId() {
        return this.id;
    }

    @Generated
    private CRIHCRIRROOHHOHCCHOCIICHHIRRHR(String string2) {
        this.id = string2;
    }

    static {
    }
}

