/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.CCHRCIIOCOOCHICHORRHRRORCHOIOH;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
extends Record {
    private final String HORICCRORICIIORIHRIICCORIRHRHO;
    private final String CHORCRCRHHRIRRRRRIIROROICOHCIO;
    private final Long OCIRIRICCCORHRHCHOHCHIIOIHCHRC;
    private final boolean HHCIIRHROCICOOHICIHROCCHOCCIII;
    private final boolean OHCORCOIORCCCCHOOHHHRHCHHCRHOO;

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string, String string2, Long l, boolean bl, boolean bl2) {
        super();
        this.HORICCRORICIIORIHRIICCORIRHRHO = string;
        this.CHORCRCRHHRIRRRRRIIROROICOHCIO = string2;
        this.OCIRIRICCCORHRHCHOHCHIIOIHCHRC = l;
        this.HHCIIRHROCICOOHICIHROCCHOCCIII = bl;
        this.OHCORCOIORCCCCHOOHHHRHCHHCRHOO = bl2;
    }

    public boolean CCRIRORCIOOIHOOOOCORCIORIIIROH() {
        return this.IHHRHIHHCCCCRRCRORHHOOHCRHCIHI() == -1L || System.currentTimeMillis() <= this.IHHRHIHHCCCCRRCRORHHOOHCRHCIHI();
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "name;ip;expiredDate;currentVersion;removable", "HORICCRORICIIORIHRIICCORIRHRHO", "CHORCRCRHHRIRRRRRIIROROICOHCIO", "OCIRIRICCCORHRHCHOHCHIIOIHCHRC", "HHCIIRHROCICOOHICIHROCCHOCCIII", "OHCORCOIORCCCCHOOHHHRHCHHCRHOO"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "name;ip;expiredDate;currentVersion;removable", "HORICCRORICIIORIHRIICCORIRHRHO", "CHORCRCRHHRIRRRRRIIROROICOHCIO", "OCIRIRICCCORHRHCHOHCHIIOIHCHRC", "HHCIIRHROCICOOHICIHROCCHOCCIII", "OHCORCOIORCCCCHOOHHHRHCHHCRHOO"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "name;ip;expiredDate;currentVersion;removable", "HORICCRORICIIORIHRIICCORIRHRHO", "CHORCRCRHHRIRRRRRIIROROICOHCIO", "OCIRIRICCCORHRHCHOHCHIIOIHCHRC", "HHCIIRHROCICOOHICIHROCCHOCCIII", "OHCORCOIORCCCCHOOHHHRHCHHCRHOO"}, this, object);
    }

    public String name() {
        return this.HORICCRORICIIORIHRIICCORIRHRHO;
    }

    public String IHIOHCHHRIORORHICRRIOCROHRIRIO() {
        return this.CHORCRCRHHRIRRRRRIIROROICOHCIO;
    }

    public Long IHHRHIHHCCCCRRCRORHHOOHCRHCIHI() {
        return this.OCIRIRICCCORHRHCHOHCHIIOIHCHRC;
    }

    public boolean HHHHCCOIOOHHIIOIROOOIRIRIIHHOC() {
        return this.HHCIIRHROCICOOHICIHROCCHOCCIII;
    }

    public boolean CHHHRCRHORRHRHHOHIRIRCCOCCHIRR() {
        return this.OHCORCOIORCCCCHOOHHHRHCHHCRHOO;
    }
}

