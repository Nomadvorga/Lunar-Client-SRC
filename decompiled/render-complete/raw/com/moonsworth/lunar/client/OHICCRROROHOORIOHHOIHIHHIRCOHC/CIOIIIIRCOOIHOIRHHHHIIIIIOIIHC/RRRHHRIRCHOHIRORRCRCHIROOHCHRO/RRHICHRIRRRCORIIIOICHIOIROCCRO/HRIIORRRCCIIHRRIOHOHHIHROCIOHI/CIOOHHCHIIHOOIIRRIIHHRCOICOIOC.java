/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.OHICCRROROHOORIOHHOIHIHHIRCOHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    public static com.moonsworth.lunar.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(Vector3d vector3d) {
        double d;
        double d2 = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(vector3d);
        int n = 0;
        int n2 = 0;
        Vector3d vector3d2 = null;
        Vector3d vector3d3 = null;
        double d3 = 0.0;
        double d4 = Double.MAX_VALUE;
        for (int i = 150; i < 250; ++i) {
            double d5 = Math.PI * (double)i / 200.0;
            com.moonsworth.lunar.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO<Vector3d, Integer> iCOIIRIRRICCHHCCHRIHCHIROCOOHO = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(d2, d5, vector3d.y);
            double d6 = vector3d.distanceSquared((Vector3dc)iCOIIRIRRICCHHCCHRIHCHIROCOOHO.RIHRHOHHOORHCHOOHICRRHRRCICCRI);
            if (!(d6 < d4)) continue;
            d4 = d6;
            d3 = d5;
            n = (Integer)iCOIIRIRRICCHHCCHRIHCHIROCOOHO.ROHICRCORCHCHIIHHOROIORIRRCIIO;
            vector3d2 = (Vector3d)iCOIIRIRRICCHHCCHRIHCHIROCOOHO.RIHRHOHHOORHCHOOHICRRHRRCICCRI;
        }
        double d7 = 0.0;
        double d8 = Double.MAX_VALUE;
        for (int i = 250; i < 300; ++i) {
            double d9 = Math.PI * (double)i / 200.0;
            com.moonsworth.lunar.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO<Vector3d, Integer> iCOIIRIRRICCHHCCHRIHCHIROCOOHO = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(d2, d9, vector3d.y);
            d = vector3d.distanceSquared((Vector3dc)iCOIIRIRRICCHHCCHRIHCHIROCOOHO.RIHRHOHHOORHCHOOHICRRHRRCICCRI);
            if (!(d < d8)) continue;
            d8 = d;
            d7 = d9;
            n2 = (Integer)iCOIIRIRRICCHHCCHRIHCHIROCOOHO.ROHICRCORCHCHIIHHOROIORIRRCIIO;
            vector3d3 = (Vector3d)iCOIIRIRRICCHHCCHRIHCHIROCOOHO.RIHRHOHHOORHCHOOHICRRHRRCICCRI;
        }
        double d10 = -Math.sin(d2) * Math.cos(d3);
        double d11 = -Math.sin(d3);
        d = Math.cos(d2) * Math.cos(d3);
        double d12 = -Math.sin(d2) * Math.cos(d7);
        double d13 = -Math.sin(d7);
        double d14 = Math.cos(d2) * Math.cos(d7);
        return com.moonsworth.lunar.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RHOIROOICIIRHHIHICCHOCCHIOHROO((Object)new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(new Vector3d(d10 * 10.0, d11 * 10.0, d * 10.0), n, vector3d2), (Object)new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(new Vector3d(d12 * 10.0, d13 * 10.0, d14 * 10.0), n2, vector3d3));
    }

    public static com.moonsworth.lunar.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO<Vector3d, Integer> HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(double d, double d2, double d3) {
        double d4 = 1.5;
        double d5 = -Math.sin(d) * Math.cos(d2);
        double d6 = -Math.sin(d2);
        double d7 = Math.cos(d) * Math.cos(d2);
        Vector3d vector3d = new Vector3d(d5, d6, d7).normalize().mul(d4);
        double d8 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().bridge$getPosX();
        double d9 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().bridge$getPosY() + 1.7;
        double d10 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().bridge$getPosZ();
        double d11 = vector3d.x;
        double d12 = vector3d.z;
        int n = 0;
        for (double d13 = vector3d.y; d9 > d3 || d13 > 0.0; d13 -= 0.03) {
            ++n;
            d8 += d11;
            d9 += d13;
            d10 += d12;
            d11 *= 0.99;
            d13 *= 0.99;
            d12 *= 0.99;
        }
        return com.moonsworth.lunar.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RHOIROOICIIRHHIHICCHOCCHIOHROO((Object)new Vector3d(d8, d9, d10), (Object)n);
    }

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Vector3d vector3d, boolean bl) {
        double d;
        double d2;
        double d3;
        double d4 = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(vector3d);
        int n = 0;
        Vector3d vector3d2 = null;
        double d5 = 0.0;
        double d6 = Double.MAX_VALUE;
        for (int i = 100; i < 300; i += 10) {
            double d7 = Math.PI * (double)i / 200.0;
            com.moonsworth.lunar.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO<Vector3d, Integer> iCOIIRIRRICCHHCCHRIHCHIROCOOHO = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(d4, d7, bl);
            double d8 = vector3d.distanceSquared((Vector3dc)iCOIIRIRRICCHHCCHRIHCHIROCOOHO.RIHRHOHHOORHCHOOHICRRHRRCICCRI);
            if (!(d8 < d6)) continue;
            d6 = d8;
            d5 = i;
            vector3d2 = (Vector3d)iCOIIRIRRICCHHCCHRIHCHIROCOOHO.RIHRHOHHOORHCHOOHICRRHRRCICCRI;
            n = (Integer)iCOIIRIRRICCHHCCHRIHCHIROCOOHO.ROHICRCORCHCHIIHHOROIORIRRCIIO;
        }
        for (d3 = d5 - 5.0; d3 <= d5 + 5.0; d3 += 1.0) {
            d2 = Math.PI * d3 / 200.0;
            com.moonsworth.lunar.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO<Vector3d, Integer> iCOIIRIRRICCHHCCHRIHCHIROCOOHO = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(d4, d2, bl);
            d = vector3d.distanceSquared((Vector3dc)iCOIIRIRRICCHHCCHRIHCHIROCOOHO.RIHRHOHHOORHCHOOHICRRHRRCICCRI);
            if (!(d < d6)) continue;
            d6 = d;
            d5 = d3;
            vector3d2 = (Vector3d)iCOIIRIRRICCHHCCHRIHCHIROCOOHO.RIHRHOHHOORHCHOOHICRRHRRCICCRI;
            n = (Integer)iCOIIRIRRICCHHCCHRIHCHIROCOOHO.ROHICRCORCHCHIIHHOROIORIRRCIIO;
        }
        for (d3 = d5 - 0.5; d3 <= d5 + 0.5; d3 += 0.2) {
            d2 = Math.PI * d3 / 200.0;
            com.moonsworth.lunar.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO<Vector3d, Integer> iCOIIRIRRICCHHCCHRIHCHIROCOOHO = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(d4, d2, bl);
            d = vector3d.distanceSquared((Vector3dc)iCOIIRIRRICCHHCCHRIHCHIROCOOHO.RIHRHOHHOORHCHOOHICRRHRRCICCRI);
            if (!(d < d6)) continue;
            d6 = d;
            d5 = d3;
            vector3d2 = (Vector3d)iCOIIRIRRICCHHCCHRIHCHIROCOOHO.RIHRHOHHOORHCHOOHICRRHRRCICCRI;
            n = (Integer)iCOIIRIRRICCHHCCHRIHCHIROCOOHO.ROHICRCORCHCHIIHHOROIORIRRCIIO;
        }
        d3 = Math.PI * d5 / 200.0;
        d2 = -Math.sin(d4) * Math.cos(d3);
        double d9 = -Math.sin(d3);
        double d10 = Math.cos(d4) * Math.cos(d3);
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(new Vector3d(d2 * 10.0, d9 * 10.0, d10 * 10.0), n, vector3d2);
    }

    public static com.moonsworth.lunar.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO<Vector3d, Integer> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(double d, double d2, boolean bl) {
        double d3 = 1.5;
        double d4 = -Math.sin(d) * Math.cos(d2);
        double d5 = -Math.sin(d2);
        double d6 = Math.cos(d) * Math.cos(d2);
        Vector3d vector3d = new Vector3d(d4, d5, d6).normalize().mul(d3);
        double d7 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().bridge$getPosX();
        double d8 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().bridge$getPosY() + 1.7;
        double d9 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().bridge$getPosZ();
        double d10 = vector3d.x;
        double d11 = vector3d.y;
        double d12 = vector3d.z;
        int n = 0;
        Vector3d vector3d2 = new Vector3d(d7, d8, d9);
        while (d8 > 0.0) {
            if (!bl || ++n % 3 == 0) {
                Vector3d vector3d3 = new Vector3d(d7 + d10, d8 + d11, d9 + d12);
                OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.HOIIROHCCRHOCIRRCICIOHHOCCCOCI).CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((Vector3dc)vector3d2, (Vector3dc)vector3d3).OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC::bridge$isSolid).ORIIRIHCRRHIHOCIHCOORHHCCRCICC().RHOOIOOIORIIOOICHOOIICOHORIIHI(OCCCRIOCCCOCOHHROCOICRIIHCICIC.HIRRCRCOOCOCCIIHOOIOCCIICIRROO());
                vector3d2 = vector3d3;
                if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO != null && oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IIOIOCRIRIICCORCHHCHHOHHHCHHCC() == OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.BLOCK) {
                    d7 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RROROHIROIIHRCICHHRHICOOROCCCH().bridge$xCoord();
                    d8 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RROROHIROIIHRCICHHRHICOOROCCCH().bridge$yCoord();
                    d9 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RROROHIROIIHRCICHHRHICOOROCCCH().bridge$zCoord();
                    break;
                }
            }
            d7 += d10;
            d8 += d11;
            d9 += d12;
            d10 *= 0.99;
            d11 *= 0.99;
            d12 *= 0.99;
            d11 -= 0.03;
        }
        return com.moonsworth.lunar.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RHOIROOICIIRHHIHICCHOCCHIOHROO((Object)new Vector3d(d7, d8, d9), (Object)n);
    }

    public static double ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Vector3d vector3d) {
        double d = Math.atan((vector3d.x - OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().bridge$getPosX()) / (vector3d.z - OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().bridge$getPosZ()));
        d = Math.PI - d;
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().bridge$getPosZ() > vector3d.z) {
            d += Math.PI;
        }
        return d;
    }

    public static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends Record {
        private final Vector3d HHORRHCRIRCORCCCORICIRCIRCHHOR;
        private final int OIHIHIIHOIHCOICIOHHCRIIHIOHICO;
        private final Vector3d RRRIRCRRIORIICOHOROCHCHHHOCHCC;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Vector3d vector3d, int n, Vector3d vector3d2) {
            super();
            this.HHORRHCRIRCORCCCORICIRCIRCHHOR = vector3d;
            this.OIHIHIIHOIHCOICIOHHCRIIHIOHICO = n;
            this.RRRIRCRRIORIICOHOROCHCHHHOCHCC = vector3d2;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "aimOffset;ticksToLand;landingPlace", "HHORRHCRIRCORCCCORICIRCIRCHHOR", "OIHIHIIHOIHCOICIOHHCRIIHIOHICO", "RRRIRCRRIORIICOHOROCHCHHHOCHCC"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "aimOffset;ticksToLand;landingPlace", "HHORRHCRIRCORCCCORICIRCIRCHHOR", "OIHIHIIHOIHCOICIOHHCRIIHIOHICO", "RRRIRCRRIORIICOHOROCHCHHHOCHCC"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "aimOffset;ticksToLand;landingPlace", "HHORRHCRIRCORCCCORICIRCIRCHHOR", "OIHIHIIHOIHCOICIOHHCRIIHIOHICO", "RRRIRCRRIORIICOHOROCHCHHHOCHCC"}, this, object);
        }

        public Vector3d ICOIOICRRICOCCHRICRIIIIOIRIHRR() {
            return this.HHORRHCRIRCORCCCORICIRCIRCHHOR;
        }

        public int RCOOCHOCCOCIROIOCIOHORCOROHIOC() {
            return this.OIHIHIIHOIHCOICIOHHCRIIHIOHICO;
        }

        public Vector3d RHIHCHCHHHCHCHROIRIHOIRRHOHHIO() {
            return this.RRRIRCRRIORIICOHOROCHCHHHOCHCC;
        }
    }
}

