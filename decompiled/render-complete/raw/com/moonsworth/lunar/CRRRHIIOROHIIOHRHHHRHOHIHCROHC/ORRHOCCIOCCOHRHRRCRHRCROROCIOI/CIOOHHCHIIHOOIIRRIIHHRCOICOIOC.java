/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3f
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.COCRHOOHOCCIIRORRHHCRCHOHHCHCI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HRIOHIIRHHRHHCRORHHIIIICCRRICC;
import org.jetbrains.annotations.Contract;
import org.joml.Vector3d;
import org.joml.Vector3f;

@com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RHOHOHIRCCOIIRIRIHOROIIOCCRHHC={@HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=0, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"net/minecraft/util/AxisAlignedBB"})}), @HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=5, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"net/minecraft/util/math/AxisAlignedBB"})}), @HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=6, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"net/minecraft/world/phys/AABB"})})})
public interface CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOOIIOCORHROCIOIHHHOHCCRHICCO() {
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IOHIRCHCCHIIOROORCCOHIIRRHOHCR;
    }

    @com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(value="<init>(DDDDDD)V")
    @Contract(value="_,_,_,_,_,_ -> new")
    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HRIIORRRCCIIHRRIOHOHHIHROCIOHI(double d, double d2, double d3, double d4, double d5, double d6) {
        throw new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC();
    }

    @Contract(value="_,_,_,_,_,_ -> new")
    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OOOIOHCCCRHHIIRHHIORRIOIRORICO(double d, double d2, double d3, double d4, double d5, double d6) {
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(d, d2, d3, d + d4, d2 + d5, d3 + d6);
    }

    public double bridge$getMinX();

    public double bridge$getMinY();

    public double bridge$getMinZ();

    public double bridge$getMaxX();

    public double bridge$getMaxY();

    public double bridge$getMaxZ();

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$expand(double var1, double var3, double var5);

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$offset(double var1, double var3, double var5);

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$union(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1);

    default public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(COCRHOOHOCCIIRORRHHCRCHOHHCHCI cOCRHOOHOCCIIRORRHHCRCHOHHCHCI) {
        return this.bridge$offset(cOCRHOOHOCCIIRORRHHCRCHOHHCHCI.bridge$xCoord(), cOCRHOOHOCCIIRORRHHCRCHOHHCHCI.bridge$yCoord(), cOCRHOOHOCCIIRORRHHCRCHOHHCHCI.bridge$zCoord());
    }

    default public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(HRIOHIIRHHRHHCRORHHIIIICCRRICC hRIOHIIRHHRHHCRORHHIIIICCRRICC) {
        return this.bridge$offset(hRIOHIIRHHRHHCRORHHIIIICCRRICC.bridge$getX(), hRIOHIIRHHRHHCRORHHIIIICCRRICC.bridge$getY(), hRIOHIIRHHRHHCRORHHIIIICCRRICC.bridge$getZ());
    }

    public boolean bridge$intersectsWith(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1);

    default public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CRRRHIIOROHIIOHRHHHRHOHIHCROHC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        double d = Math.min(this.bridge$getMinX(), cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.bridge$getMinX());
        double d2 = Math.min(this.bridge$getMinY(), cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.bridge$getMinY());
        double d3 = Math.min(this.bridge$getMinZ(), cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.bridge$getMinZ());
        double d4 = Math.max(this.bridge$getMaxX(), cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.bridge$getMaxX());
        double d5 = Math.max(this.bridge$getMaxY(), cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.bridge$getMaxY());
        double d6 = Math.max(this.bridge$getMaxZ(), cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.bridge$getMaxZ());
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(d, d2, d3, d4, d5, d6);
    }

    default public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(Vector3f vector3f) {
        return this.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(vector3f.x, vector3f.y, vector3f.z);
    }

    default public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CRRRHIIOROHIIOHRHHHRHOHIHCROHC(COCRHOOHOCCIIRORRHHCRCHOHHCHCI cOCRHOOHOCCIIRORRHHCRCHOHHCHCI) {
        return this.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(cOCRHOOHOCCIIRORRHHCRCHOHHCHCI.bridge$xCoord(), cOCRHOOHOCCIIRORRHHCRCHOHHCHCI.bridge$yCoord(), cOCRHOOHOCCIIRORRHHCRCHOHHCHCI.bridge$zCoord());
    }

    default public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(double d, double d2, double d3) {
        double d4 = Math.min(this.bridge$getMinX(), d);
        double d5 = Math.min(this.bridge$getMinY(), d2);
        double d6 = Math.min(this.bridge$getMinZ(), d3);
        double d7 = Math.max(this.bridge$getMaxX(), d);
        double d8 = Math.max(this.bridge$getMaxY(), d2);
        double d9 = Math.max(this.bridge$getMaxZ(), d3);
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(d4, d5, d6, d7, d8, d9);
    }

    default public boolean COCIOCRRHIIRIROIHICIROOIIHCHIR(double d, double d2, double d3) {
        return d >= this.bridge$getMinX() && d <= this.bridge$getMaxX() && d2 >= this.bridge$getMinY() && d2 <= this.bridge$getMaxY() && d3 >= this.bridge$getMinZ() && d3 <= this.bridge$getMaxZ();
    }

    @Contract(value="_ -> new")
    default public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ICOIIRIRRICCHHCCHRIHCHIROCOOHO(double d) {
        return this.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(d, d, d);
    }

    @Contract(value="_,_,_ -> new")
    default public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(double d, double d2, double d3) {
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.bridge$getMinX() - d, this.bridge$getMinY() - d2, this.bridge$getMinZ() - d3, this.bridge$getMaxX() + d, this.bridge$getMaxY() + d2, this.bridge$getMaxZ() + d3);
    }

    default public String asString() {
        return String.format("[%.2f, %.2f, %.2f, %.2f, %.2f, %.2f]", this.bridge$getMinX(), this.bridge$getMinY(), this.bridge$getMinZ(), this.bridge$getMaxX(), this.bridge$getMaxY(), this.bridge$getMaxZ());
    }

    public double bridge$calculateXOffset(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1, double var2);

    public double bridge$calculateYOffset(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1, double var2);

    public double bridge$calculateZOffset(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1, double var2);

    default public Vector3d ICCHHHRRRHHCCHOCROICRCIOOHOCHH() {
        return new Vector3d(this.bridge$getMinX() + (this.bridge$getMaxX() - this.bridge$getMinX()) / 2.0, this.bridge$getMinY() + (this.bridge$getMaxY() - this.bridge$getMinY()) / 2.0, this.bridge$getMinZ() + (this.bridge$getMaxZ() - this.bridge$getMinZ()) / 2.0);
    }

    default public double HOROHCOCROOCOHHCICIIORIHHRCCHR() {
        return this.bridge$getMaxX() - this.bridge$getMinX();
    }

    default public double COHCHRRCIRROICROCICHCCCIIIRIRO() {
        return this.bridge$getMaxY() - this.bridge$getMinY();
    }

    default public double ORIIHCHCIOIIRICRRRCCHRHHRIHOIO() {
        return this.bridge$getMaxZ() - this.bridge$getMinZ();
    }

    public boolean bridge$hasNaN();

    public double bridge$getSize();

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        static final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IOHIRCHCCHIIOROORCCOHIIRRHOHCR = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(0.0, 0.0, 0.0, 1.0, 1.0, 1.0);

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        static {
        }
    }
}

