/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.OHICCRROROHOORIOHHOIHIHHIRCOHC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.OHICCRROROHOORIOHHOIHIHHIRCOHC.RRHICHRIRRRCORIIIOICHIOIROCCRO;

public class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
extends CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO(String string) {
        super(string, "hostedWorldHint");
        this.durationMs = (long)((float)this.durationMs * 1.5f);
    }

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO(String string, String string2) {
        super(string, string2, "hostedWorldHint");
        this.durationMs = (long)((float)this.durationMs * 1.5f);
    }

    @Override
    public boolean hasIcon() {
        return true;
    }

    @Override
    public HHHIHHHCCHIORIOORIHOICHOORCOOR getIcon() {
        return RRHICHRIRRRCORIIIOICHIOIROCCRO.SUCCESS.getIcon();
    }
}

