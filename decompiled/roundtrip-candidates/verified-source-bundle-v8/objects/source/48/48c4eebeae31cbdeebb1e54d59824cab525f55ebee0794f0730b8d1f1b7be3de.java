/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;

import lombok.Generated;

public enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    MONO8(4352, 1, 1),
    MONO16(4353, 1, 2),
    STEREO8(4354, 2, 1),
    STEREO16(4355, 2, 2);

    private final int alFormat;
    private final int channels;
    private final int bytesPerSample;

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC getFormat(int n, int n2) {
        for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.values()) {
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.channels != n || cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.bytesPerSample != n2) continue;
            return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        }
        throw new UnsupportedOperationException("Unsupported audio format with " + n + " channels and " + n2 + " bytes per sample.");
    }

    @Generated
    public int getAlFormat() {
        return this.alFormat;
    }

    @Generated
    public int getChannels() {
        return this.channels;
    }

    @Generated
    public int getBytesPerSample() {
        return this.bytesPerSample;
    }

    @Generated
    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n2, int n3, int n4) {
        this.alFormat = n2;
        this.channels = n3;
        this.bytesPerSample = n4;
    }

    static {
    }
}

