/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;

import lombok.Generated;

public abstract class OCOIRIOIHHHOOIRICRIOCRORIIOROI
extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    final private double OCOHHCIOIRCIORCICIRCHIROHORIII;
    final private double CCCIOOHCIHHOIHOOOHCCROROORRCRC;
    final private double RRCRCIOCIICHCOIOIHIOCHOHRHHCHC;
    final private float CCOIOHCIIHOCOOHOCHHOHHIOHRCCCO;
    final private float ORCCIOIRORICCORCOIHHHHRHORIOHH;

    public String toString() {
        return "{x: " + this.OCOHHCIOIRCIORCICIRCHIROHORIII + ", y: " + this.CCCIOOHCIHHOIHOOOHCCROROORRCRC + ", z: " + this.RRCRCIOCIICHCOIOIHIOCHOHRHHCHC + ", rotX: " + this.CCOIOHCIIHOCOOHOCHHOHHIOHRCCCO + ", rotY: " + this.ORCCIOIRORICCORCOIHHHHRHORIOHH + "}";
    }

    @Generated
    public double getX() {
        return this.OCOHHCIOIRCIORCICIRCHIROHORIII;
    }

    @Generated
    public double getY() {
        return this.CCCIOOHCIHHOIHOOOHCCROROORRCRC;
    }

    @Generated
    public double getZ() {
        return this.RRCRCIOCIICHCOIOIHIOCHOHRHHCHC;
    }

    @Generated
    public float RCORRCROHIOHHRHHIRCIOIIIIRHOHI() {
        return this.CCOIOHCIIHOCOOHOCHHOHHIOHRCCCO;
    }

    @Generated
    public float OOHRIHIOCICICCCCCCHIIOCHROHHRC() {
        return this.ORCCIOIRORICCORCOIHHHHRHORIOHH;
    }

    @Generated
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof OCOIRIOIHHHOOIRICRIOCRORIIOROI)) {
            return false;
        }
        OCOIRIOIHHHOOIRICRIOCRORIIOROI oCOIRIOIHHHOOIRICRIOCRORIIOROI = (OCOIRIOIHHHOOIRICRIOCRORIIOROI)object;
        if (!oCOIRIOIHHHOOIRICRIOCRORIIOROI.canEqual(this)) {
            return false;
        }
        if (Double.compare(this.getX(), oCOIRIOIHHHOOIRICRIOCRORIIOROI.getX()) != 0) {
            return false;
        }
        if (Double.compare(this.getY(), oCOIRIOIHHHOOIRICRIOCRORIIOROI.getY()) != 0) {
            return false;
        }
        if (Double.compare(this.getZ(), oCOIRIOIHHHOOIRICRIOCRORIIOROI.getZ()) != 0) {
            return false;
        }
        if (Float.compare(this.RCORRCROHIOHHRHHIRCIOIIIIRHOHI(), oCOIRIOIHHHOOIRICRIOCRORIIOROI.RCORRCROHIOHHRHHIRCIOIIIIRHOHI()) != 0) {
            return false;
        }
        if (Float.compare(this.OOHRIHIOCICICCCCCCHIIOCHROHHRC(), oCOIRIOIHHHOOIRICRIOCRORIIOROI.OOHRIHIOCICICCCCCCHIIOCHROHHRC()) != 0) {
            return false;
        }
        return true;
    }

    @Generated
    protected boolean canEqual(Object object) {
        return object instanceof OCOIRIOIHHHOOIRICRIOCRORIIOROI;
    }

    @Generated
    public int hashCode() {
        int n = 59;
        int n2 = 1;
        long l = Double.doubleToLongBits(this.getX());
        n2 = n2 * 59 + (int)(l >>> 32 ^ l);
        long l2 = Double.doubleToLongBits(this.getY());
        n2 = n2 * 59 + (int)(l2 >>> 32 ^ l2);
        long l3 = Double.doubleToLongBits(this.getZ());
        n2 = n2 * 59 + (int)(l3 >>> 32 ^ l3);
        n2 = n2 * 59 + Float.floatToIntBits(this.RCORRCROHIOHHRHHIRCIOIIIIRHOHI());
        n2 = n2 * 59 + Float.floatToIntBits(this.OOHRIHIOCICICCCCCCHIIOCHROHHRC());
        return n2;
    }

    @Generated
    public OCOIRIOIHHHOOIRICRIOCRORIIOROI(double d, double d2, double d3, float f, float f2) {
        super();
        this.OCOHHCIOIRCIORCICIRCHIROHORIII = d;
        this.CCCIOOHCIHHOIHOOOHCCROROORRCRC = d2;
        this.RRCRCIOCIICHCOIOIHIOCHOHRHHCHC = d3;
        this.CCOIOHCIIHOCOOHOCHHOHHIOHRCCCO = f;
        this.ORCCIOIRORICCORCOIHHHHRHORIOHH = f2;
    }

    public static class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    extends OCOIRIOIHHHOOIRICRIOCRORIIOROI {
        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(double d, double d2, double d3, float f, float f2) {
            super(d, d2, d3, f, f2);
        }
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends OCOIRIOIHHHOOIRICRIOCRORIIOROI {
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(double d, double d2, double d3, float f, float f2) {
            super(d, d2, d3, f, f2);
        }
    }
}
