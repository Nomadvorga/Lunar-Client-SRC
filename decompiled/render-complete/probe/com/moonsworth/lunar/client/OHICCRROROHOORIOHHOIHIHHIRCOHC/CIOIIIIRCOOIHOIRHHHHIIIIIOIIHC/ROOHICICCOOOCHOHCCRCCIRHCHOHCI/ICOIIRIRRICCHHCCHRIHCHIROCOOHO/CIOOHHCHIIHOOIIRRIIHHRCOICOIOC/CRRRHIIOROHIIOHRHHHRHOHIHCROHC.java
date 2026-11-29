/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.annotations.SerializedName;
import lombok.Generated;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    @SerializedName(value="frequency")
    int frequency = 0;
    @SerializedName(value="channels")
    int channels = 0;
    @SerializedName(value="bytesPerSample")
    int bytesPerSample = 0;
    @SerializedName(value="frameSize")
    int frameSize = 0;
    @SerializedName(value="duration")
    long duration = 0L;

    @Generated
    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
    }

    @Generated
    public int getFrequency() {
        return this.frequency;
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
    public int getFrameSize() {
        return this.frameSize;
    }

    @Generated
    public long IRCHIHICCOCIROHHOORRRRIROIICIO() {
        return this.duration;
    }

    @Generated
    public void OCRRHOIHRICOCOOCCCCRCRRORRRIRR(int n) {
        this.frequency = n;
    }

    @Generated
    public void IRRRHCCICRHCRIOOCIRHRIHHORHORI(int n) {
        this.channels = n;
    }

    @Generated
    public void OOIRHICIRHHHCOIRRRHIRCHCIOCOII(int n) {
        this.bytesPerSample = n;
    }

    @Generated
    public void setFrameSize(int n) {
        this.frameSize = n;
    }

    @Generated
    public void IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(long l) {
        this.duration = l;
    }

    @Generated
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof CRRRHIIOROHIIOHRHHHRHOHIHCROHC)) {
            return false;
        }
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = (CRRRHIIOROHIIOHRHHHRHOHIHCROHC)object;
        if (!cRRRHIIOROHIIOHRHHHRHOHIHCROHC.canEqual(this)) {
            return false;
        }
        if (this.getFrequency() != cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getFrequency()) {
            return false;
        }
        if (this.getChannels() != cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getChannels()) {
            return false;
        }
        if (this.getBytesPerSample() != cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getBytesPerSample()) {
            return false;
        }
        if (this.getFrameSize() != cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getFrameSize()) {
            return false;
        }
        return this.IRCHIHICCOCIROHHOORRRRIROIICIO() == cRRRHIIOROHIIOHRHHHRHOHIHCROHC.IRCHIHICCOCIROHHOORRRRIROIICIO();
    }

    @Generated
    protected boolean canEqual(Object object) {
        return object instanceof CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
    }

    @Generated
    public int hashCode() {
        int n = 59;
        int n2 = 1;
        n2 = n2 * 59 + this.getFrequency();
        n2 = n2 * 59 + this.getChannels();
        n2 = n2 * 59 + this.getBytesPerSample();
        n2 = n2 * 59 + this.getFrameSize();
        long l = this.IRCHIHICCOCIROHHOORRRRIROIICIO();
        n2 = n2 * 59 + (int)(l >>> 32 ^ l);
        return n2;
    }

    @Generated
    public String toString() {
        return "RewindAudioMetadata(frequency=" + this.getFrequency() + ", channels=" + this.getChannels() + ", bytesPerSample=" + this.getBytesPerSample() + ", frameSize=" + this.getFrameSize() + ", duration=" + this.IRCHIHICCOCIROHHOORRRRIROIICIO() + ")";
    }
}

