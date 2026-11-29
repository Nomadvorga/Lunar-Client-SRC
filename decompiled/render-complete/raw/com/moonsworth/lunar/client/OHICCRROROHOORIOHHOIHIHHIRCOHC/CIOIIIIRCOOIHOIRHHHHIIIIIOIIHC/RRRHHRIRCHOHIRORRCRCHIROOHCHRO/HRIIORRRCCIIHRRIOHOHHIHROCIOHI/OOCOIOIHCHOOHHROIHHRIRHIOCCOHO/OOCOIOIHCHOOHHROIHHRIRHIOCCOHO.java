/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.joml.Vector3dc
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import org.joml.Vector3dc;
import org.joml.Vector3i;
import org.joml.Vector3ic;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    private final CRRRHIIOROHIIOHRHHHRHOHIHCROHC CCIOCIHRHIORRCCCOOHRRRORIIROII;
    private final CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC COHHOIRRROHCCIHHORHCIIOHICCOCR;
    private final Vector3dc RCIIOIIOOOHIHIOORHHIROOORRRHHH;
    private final List<Vector3dc> points = new ArrayList<Vector3dc>();
    private final long RHRORIIIIHCHOOCROCIHCCOHHOIOOH;
    public Vector3i HIHHCOCRIOCOHHOHHORIHIOOCOIRHI;
    public long RRRORIIORHORICORRRCHCRHCOOHCCO;
    private Vector3dc ROICOIHCRCOIOHCRIRRHCIOHRRIOOR;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC, Vector3dc vector3dc, Vector3dc vector3dc2) {
        super();
        this.COHHOIRRROHCCIHHORHCIIOHICCOCR = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
        this.CCIOCIHRHIORRCCCOOHRRRORIIROII = cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
        this.ROICOIHCRCOIOHCRIRRHCIOHRRIOOR = vector3dc;
        this.RCIIOIIOOOHIHIOORHHIROOORRRHHH = vector3dc2;
        this.RHRORIIIIHCHOOCROCIHCCOHHOIOOH = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getSystemTime();
    }

    public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Vector3dc vector3dc) {
        return vector3dc.distanceSquared(this.ROICOIHCRCOIOHCRIRRHCIOHRRIOOR) < 9.0;
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Vector3dc vector3dc) {
        if (this.points.size() > 7) {
            return;
        }
        if (!this.points.isEmpty() && vector3dc.equals(this.points.get(this.points.size() - 1))) {
            return;
        }
        if (!this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(vector3dc)) {
            return;
        }
        this.points.add(vector3dc);
        if (this.points.size() > 3) {
            this.HHIOHHHOHOHCHHICIHOOIHHHRHICHI();
        }
    }

    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Vector3dc vector3dc) {
        this.RRRORIIORHORICORRRCHCRHCOOHCCO = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getSystemTime();
        this.ROICOIHCRCOIOHCRIRRHCIOHRRIOOR = vector3dc;
    }

    private void HHIOHHHOHOHCHHICIHOOIHHHRHICHI() {
        this.HIHHCOCRIOCOHHOHHORIHIOOCOIRHI = null;
        Vector3i vector3i = this.CHRICHHCIIHOROORIIRHHROCRIRRIR();
        if (!this.CCIOCIHRHIORRCCCOOHRRRORIIROII.HORHIOHHHHCIIOIIRHIRICRIRIHCCC().contains(vector3i) && this.COHHOIRRROHCCIHHORHCIIOHICCOCR.OOOIOHCCCRHHIIRHHIORRIOIRORICO((Vector3ic)vector3i)) {
            this.HIHHCOCRIOCOHHOHHORIHIOOCOIRHI = vector3i;
        }
    }

    private static double bezier(double d, double d2, double d3, double d4, double d5) {
        double d6 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(d, d2, d3, d4);
        double d7 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(d, d3, d4, d5);
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.lerp(d, d6, d7);
    }

    private static double OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(double d, double d2, double d3, double d4) {
        return (d2 * (1.0 - d) + d3 * d) * (1.0 - d) + (d3 * (1.0 - d) + d4 * d) * d;
    }

    private static double lerp(double d, double d2, double d3) {
        return d2 * (1.0 - d) + d3 * d;
    }

    private Vector3i CHRICHHCIIHOROORIIRHHROCRIRRIR() {
        double d = this.points.get(0).y();
        double d2 = d + this.RCIIOIIOOOHIHIOORHHIROOORRRHHH.y() * 4.0 + 3.0;
        double d3 = Double.MAX_VALUE;
        int n = 80;
        double d4 = 0.0;
        for (int i = 70; i <= 100; ++i) {
            double d5 = i + 4;
            double d6 = i + 1;
            double d7 = 0.0;
            double d8 = 0.2;
            double d9 = Double.MAX_VALUE;
            double d10 = 0.0;
            block1: for (int j = 0; j < 10; ++j) {
                double d11 = (d8 - d7) / 1000.0;
                for (int k = 0; k <= 1000; ++k) {
                    double d12 = d7 + d11 * (double)k;
                    double d13 = 0.0;
                    for (int i2 = 1; i2 < this.points.size(); ++i2) {
                        double d14 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bezier(d12 * (double)i2, d, d2, d5, d6);
                        double d15 = Math.pow(this.points.get(i2).y() - d14, 2.0);
                        d13 += d15;
                    }
                    if (!(d13 < d9)) continue;
                    d9 = d13;
                    d10 = d12;
                    if (d9 == 0.0) break block1;
                }
                d7 = Math.max(0.0, d10 - d11);
                d8 = Math.min(0.2, d10 + d11);
            }
            if (!(d9 < d3)) continue;
            d3 = d9;
            n = i;
            d4 = d10;
        }
        return new Vector3i(this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(d4, -283, 200, this.points.get(0).x(), this.points.get(0).x() + this.RCIIOIIOOOHIHIOORHHIROOORRRHHH.x() * 4.0, this.points.stream().map(Vector3dc::x).toList()), n, this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(d4, -230, 200, this.points.get(0).z(), this.points.get(0).z() + this.RCIIOIIOOOHIHIOORHHIROOORRRHHH.z() * 4.0, this.points.stream().map(Vector3dc::z).toList()));
    }

    private int CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(double d, int n, int n2, double d2, double d3, List<Double> list) {
        double d4 = Double.MAX_VALUE;
        int n3 = 0;
        for (int i = n; i < n2; ++i) {
            double d5 = (double)i + 0.5;
            double d6 = 0.0;
            for (int j = 1; j < list.size(); ++j) {
                double d7 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bezier(d * (double)j, d2, d3, d5, d5);
                double d8 = Math.pow(list.get(j) - d7, 2.0);
                d6 += d8;
            }
            if (!(d6 < d4)) continue;
            d4 = d6;
            n3 = i;
        }
        return n3;
    }

    public boolean IRCHRRROOOORRCCHRROROCHHCCIRII() {
        return OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getSystemTime() - this.RHRORIIIIHCHOOCROCIHCCOHHOIOOH < 2000L;
    }

    public boolean IOOCHROIORCIIIROHICCRIHCOHRHCC() {
        return OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getSystemTime() - this.RHRORIIIIHCHOOCROCIHCCOHHOIOOH < 10L;
    }

    @Generated
    public void ROHRORIOICHORHHHCRCIIRRHCCCOIR(Vector3i vector3i) {
        this.HIHHCOCRIOCOHHOHHORIHIOOCOIRHI = vector3i;
    }

    @Generated
    public void HRIOHIIRHHRHHCRORHHIIIICCRRICC(long l) {
        this.RRRORIIORHORICORRRCHCRHCOOHCCO = l;
    }
}

