/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import lombok.Generated;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    private double prevX;
    private double x;
    private double OOOIRRHRIRHOIOHRHHHOHOIRRCRCII;
    private double y;
    private double prevZ;
    private double z;
    private float IHCHHHIRIRCOOOIORIHOHHOCCOIHOO;
    private float yaw;
    private float IHCHCCCROICRCCHHORCRCRROIIRCRO;
    private float pitch;
    private int IHIHIIROHCHOOHCRCCOOIRRORRROCO;

    public void setPos(double d, double d2, double d3) {
        this.prevX = this.x;
        this.OOOIRRHRIRHOIOHRHHHOHOIRRCRCII = this.y;
        this.prevZ = this.z;
        this.x = d;
        this.y = d2;
        this.z = d3;
    }

    public void CCIHRCIHIIRIRCCRORROORHRRRICCC(float f, float f2) {
        this.IHCHHHIRIRCOOOIORIHOHHOCCOIHOO = this.yaw;
        this.IHCHCCCROICRCCHHORCRCRROIIRCRO = this.pitch;
        this.yaw = f;
        this.pitch = f2;
    }

    public float ICIRHCORRIORIIHIHICIIIHIOROHRC(float f) {
        return this.IHCHHHIRIRCOOOIORIHOHHOCCOIHOO + (this.yaw - this.IHCHHHIRIRCOOOIORIHOHHOCCOIHOO) * f;
    }

    public float CHROIIOOOOICOOOROICIRHHOOORHHR(float f) {
        return this.IHCHCCCROICRCCHHORCRCRROIIRCRO + (this.pitch - this.IHCHCCCROICRCCHHORCRCRROIIRCRO) * f;
    }

    @Generated
    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
    }

    @Generated
    public double OIIHOHHOOOROCROCRHHRHRORHRHIHI() {
        return this.prevX;
    }

    @Generated
    public double getX() {
        return this.x;
    }

    @Generated
    public double ORHHRIROOIIRCICRCRICCOIHHCCICC() {
        return this.OOOIRRHRIRHOIOHRHHHOHOIRRCRCII;
    }

    @Generated
    public double getY() {
        return this.y;
    }

    @Generated
    public double CIIHRIHHRRHHCIRRRRIOIROHRIICRO() {
        return this.prevZ;
    }

    @Generated
    public double getZ() {
        return this.z;
    }

    @Generated
    public float CIOCIOOOHHCRCICCIIRRRRRRHRHIRH() {
        return this.IHCHHHIRIRCOOOIORIHOHHOCCOIHOO;
    }

    @Generated
    public float getYaw() {
        return this.yaw;
    }

    @Generated
    public float HOCICIIRICCCHIHOHCCORCHHOCCOHR() {
        return this.IHCHCCCROICRCCHHORCRCRROIIRCRO;
    }

    @Generated
    public float getPitch() {
        return this.pitch;
    }

    @Generated
    public int RHCOHICOORCHOIRHRICICRORHOHHRC() {
        return this.IHIHIIROHCHOOHCRCCOOIRRORRROCO;
    }

    @Generated
    public void ORROHCOIIRHIHRRRICICIHOOCIOIRO(double d) {
        this.prevX = d;
    }

    @Generated
    public void setX(double d) {
        this.x = d;
    }

    @Generated
    public void CICIOCIOOCROCIORCRHOHHRRIOOHHI(double d) {
        this.OOOIRRHRIRHOIOHRHHHOHOIRRCRCII = d;
    }

    @Generated
    public void setY(double d) {
        this.y = d;
    }

    @Generated
    public void COCICIOHOOIIHHHIRCHORHIIHOHRIR(double d) {
        this.prevZ = d;
    }

    @Generated
    public void IHRRIHORRHOCOIOROOCIHROHHCOIRH(double d) {
        this.z = d;
    }

    @Generated
    public void IIHCHIIHCOIICRRCIOCOIRHHHHHRHR(float f) {
        this.IHCHHHIRIRCOOOIORIHOHHOCCOIHOO = f;
    }

    @Generated
    public void OIHIOOCCCHCCROOIHIRCOIIRRRHRCC(float f) {
        this.yaw = f;
    }

    @Generated
    public void OCHHHHHRIHRHHOORORCIHOOOIOHIRC(float f) {
        this.IHCHCCCROICRCCHHORCRCRROIIRCRO = f;
    }

    @Generated
    public void HHHIHHHCCHIORIOORIHOICHOORCOOR(float f) {
        this.pitch = f;
    }

    @Generated
    public void RHOOHHRCORHRHOOHHCIIHHROHCRCCO(int n) {
        this.IHIHIIROHCHOOHCRCCOOIRRORRROCO = n;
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
        if (Double.compare(this.OIIHOHHOOOROCROCRHHRHRORHRHIHI(), cRRRHIIOROHIIOHRHHHRHOHIHCROHC.OIIHOHHOOOROCROCRHHRHRORHRHIHI()) != 0) {
            return false;
        }
        if (Double.compare(this.getX(), cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getX()) != 0) {
            return false;
        }
        if (Double.compare(this.ORHHRIROOIIRCICRCRICCOIHHCCICC(), cRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORHHRIROOIIRCICRCRICCOIHHCCICC()) != 0) {
            return false;
        }
        if (Double.compare(this.getY(), cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getY()) != 0) {
            return false;
        }
        if (Double.compare(this.CIIHRIHHRRHHCIRRRRIOIROHRIICRO(), cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIIHRIHHRRHHCIRRRRIOIROHRIICRO()) != 0) {
            return false;
        }
        if (Double.compare(this.getZ(), cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getZ()) != 0) {
            return false;
        }
        if (Float.compare(this.CIOCIOOOHHCRCICCIIRRRRRRHRHIRH(), cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOCIOOOHHCRCICCIIRRRRRRHRHIRH()) != 0) {
            return false;
        }
        if (Float.compare(this.getYaw(), cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getYaw()) != 0) {
            return false;
        }
        if (Float.compare(this.HOCICIIRICCCHIHOHCCORCHHOCCOHR(), cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HOCICIIRICCCHIHOHCCORCHHOCCOHR()) != 0) {
            return false;
        }
        if (Float.compare(this.getPitch(), cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getPitch()) != 0) {
            return false;
        }
        return this.RHCOHICOORCHOIRHRICICRORHOHHRC() == cRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHCOHICOORCHOIRHRICICRORHOHHRC();
    }

    @Generated
    protected boolean canEqual(Object object) {
        return object instanceof CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
    }

    @Generated
    public int hashCode() {
        int n = 59;
        int n2 = 1;
        long l = Double.doubleToLongBits(this.OIIHOHHOOOROCROCRHHRHRORHRHIHI());
        n2 = n2 * 59 + (int)(l >>> 32 ^ l);
        long l2 = Double.doubleToLongBits(this.getX());
        n2 = n2 * 59 + (int)(l2 >>> 32 ^ l2);
        long l3 = Double.doubleToLongBits(this.ORHHRIROOIIRCICRCRICCOIHHCCICC());
        n2 = n2 * 59 + (int)(l3 >>> 32 ^ l3);
        long l4 = Double.doubleToLongBits(this.getY());
        n2 = n2 * 59 + (int)(l4 >>> 32 ^ l4);
        long l5 = Double.doubleToLongBits(this.CIIHRIHHRRHHCIRRRRIOIROHRIICRO());
        n2 = n2 * 59 + (int)(l5 >>> 32 ^ l5);
        long l6 = Double.doubleToLongBits(this.getZ());
        n2 = n2 * 59 + (int)(l6 >>> 32 ^ l6);
        n2 = n2 * 59 + Float.floatToIntBits(this.CIOCIOOOHHCRCICCIIRRRRRRHRHIRH());
        n2 = n2 * 59 + Float.floatToIntBits(this.getYaw());
        n2 = n2 * 59 + Float.floatToIntBits(this.HOCICIIRICCCHIHOHCCORCHHOCCOHR());
        n2 = n2 * 59 + Float.floatToIntBits(this.getPitch());
        n2 = n2 * 59 + this.RHCOHICOORCHOIRHRICICRORHOHHRC();
        return n2;
    }

    @Generated
    public String toString() {
        return "LocalPlayerContext(prevX=" + this.OIIHOHHOOOROCROCRHHRHRORHRHIHI() + ", x=" + this.getX() + ", prevY=" + this.ORHHRIROOIIRCICRCRICCOIHHCCICC() + ", y=" + this.getY() + ", prevZ=" + this.CIIHRIHHRRHHCIRRRRIOIROHRIICRO() + ", z=" + this.getZ() + ", prevYaw=" + this.CIOCIOOOHHCRCICCIIRRRRRRHRHIRH() + ", yaw=" + this.getYaw() + ", prevPitch=" + this.HOCICIIRICCCHIHOHCCORCHHOCCOHR() + ", pitch=" + this.getPitch() + ", view=" + this.RHCOHICOORCHOIRHRICICRORHOHHRC() + ")";
    }
}

