/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import lombok.Generated;

public enum CRRRHIIOROHIIOHRHHHRHOHIHCROHC implements COCIOCRRHIIRIROIHICIROOIIHCHIR
{
    hz22050(22050),
    hz32000(32000),
    hz44100(44100),
    hz48000(48000),
    hz88200(88200),
    hz96000(96000);

    final private int frequency;

    @Override
    public String id() {
        return String.valueOf(this.frequency);
    }

    public static CRRRHIIOROHIIOHRHHHRHOHIHCROHC valueOf(int n) {
        for (CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC : CRRRHIIOROHIIOHRHHHRHOHIHCROHC.values()) {
            if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC.frequency != n) continue;
            return cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
        }
        return null;
    }

    @Override
    public String toString() {
        return this.frequency + " Hz";
    }

    @Generated
    private CRRRHIIOROHIIOHRHHHRHOHIHCROHC(int n2) {
        this.frequency = n2;
    }

    @Generated
    public int getFrequency() {
        return this.frequency;
    }

    static {
    }
}

