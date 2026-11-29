/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCOICIHIROCHHIHOICCIIOOIRHOHII;

import com.lunarclient.dfu.serialization.Codec;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCOICIHIROCHHIHOICCIIOOIRHOHII.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCOICIHIROCHHIHOICCIIOOIRHOHII.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCOICIHIROCHHIHOICCIIOOIRHOHII.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.Arrays;
import java.util.List;
import lombok.Generated;

public enum CRRRHIIOROHIIOHRHHHRHOHIHCROHC implements COCIOCRRHIIRIROIHICIROOIIHCHIR
{
    PVPTIERS_COM("pvptiers", new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("pvptiers.com")),
    MCTIERS_COM("mctiersCom", new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("mctiers.com")),
    SUBTIERS("subtiers", new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("subtiers.net")),
    TIERTESTS("tiertests", new ICOIIRIRRICCHHCCHRIHCHIROCOOHO());

    static final public Codec<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> CODEC;
    static final public List<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> VALUES;
    final private String id;
    final private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC tierProvider;

    @Override
    public String id() {
        return this.id;
    }

    @Override
    public String toString() {
        return this.name();
    }

    public String niceName() {
        return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.id, new Object[0]);
    }

    public boolean isTierTests() {
        return this == TIERTESTS;
    }

    @Generated
    private CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string2, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        this.id = string2;
        this.tierProvider = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    @Generated
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC getTierProvider() {
        return this.tierProvider;
    }

    static {
        CODEC = com.moonsworth.lunar.client.util.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI(CRRRHIIOROHIIOHRHHHRHOHIHCROHC::values);
        VALUES = OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION == 1 ? List.of(TIERTESTS) : Arrays.asList(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.values());
    }
}

