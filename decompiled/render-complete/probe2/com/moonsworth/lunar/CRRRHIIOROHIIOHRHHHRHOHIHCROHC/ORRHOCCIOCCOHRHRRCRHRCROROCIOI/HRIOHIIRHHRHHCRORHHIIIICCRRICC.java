/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.COCRHOOHOCCIIRORRHHCRCHOHHCHCI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import org.jetbrains.annotations.Contract;
import org.joml.Vector3i;
import org.joml.Vector3ic;

public interface HRIOHIIRHHRHHCRORHHIIIICCRRICC {
    public static final HRIOHIIRHHRHHCRORHHIIIICCRRICC IOOORRIIOHCOIHCCRIRHRCHORRIOCI = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(0, 0, 0);

    public int bridge$getX();

    public int bridge$getY();

    public int bridge$getZ();

    @Contract(value="_,_,_ -> new")
    default public HRIOHIIRHHRHHCRORHHIIIICCRRICC bridge$offset(int n, int n2, int n3) {
        return this.bridge$add((Vector3ic)new Vector3i(n, n2, n3));
    }

    @Contract(value="_ -> new")
    public HRIOHIIRHHRHHCRORHHIIIICCRRICC bridge$add(Vector3ic var1);

    default public Vector3i bridge$toJoml() {
        return new Vector3i(this.bridge$getX(), this.bridge$getY(), this.bridge$getZ());
    }

    default public boolean CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(HRIOHIIRHHRHHCRORHHIIIICCRRICC hRIOHIIRHHRHHCRORHHIIIICCRRICC) {
        if (hRIOHIIRHHRHHCRORHHIIIICCRRICC == null) {
            return false;
        }
        return this.bridge$getX() == hRIOHIIRHHRHHCRORHHIIIICCRRICC.bridge$getX() && this.bridge$getY() == hRIOHIIRHHRHHCRORHHIIIICCRRICC.bridge$getY() && this.bridge$getZ() == hRIOHIIRHHRHHCRORHHIIIICCRRICC.bridge$getZ();
    }

    default public double CRIHCRIRROOHHOHCCHOCIICHHIRRHR(double d, double d2, double d3) {
        double d4 = (double)this.bridge$getX() - d;
        double d5 = (double)this.bridge$getY() - d2;
        double d6 = (double)this.bridge$getZ() - d3;
        return d4 * d4 + d5 * d5 + d6 * d6;
    }

    @Contract(value="_ -> new")
    default public HRIOHIIRHHRHHCRORHHIIIICCRRICC ICOIIRIRRICCHHCCHRIHCHIROCOOHO(HRIOHIIRHHRHHCRORHHIIIICCRRICC hRIOHIIRHHRHHCRORHHIIIICCRRICC) {
        return com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.bridge$getY() * hRIOHIIRHHRHHCRORHHIIIICCRRICC.bridge$getZ() - this.bridge$getZ() * hRIOHIIRHHRHHCRORHHIIIICCRRICC.bridge$getY(), this.bridge$getZ() * hRIOHIIRHHRHHCRORHHIIIICCRRICC.bridge$getX() - this.bridge$getX() * hRIOHIIRHHRHHCRORHHIIIICCRRICC.bridge$getZ(), this.bridge$getX() * hRIOHIIRHHRHHCRORHHIIIICCRRICC.bridge$getY() - this.bridge$getY() * hRIOHIIRHHRHHCRORHHIIIICCRRICC.bridge$getX());
    }

    default public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HRIOHIIRHHRHHCRORHHIIIICCRRICC hRIOHIIRHHRHHCRORHHIIIICCRRICC, double d) {
        return this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(hRIOHIIRHHRHHCRORHHIIIICCRRICC) < d * d;
    }

    default public boolean OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(HRIOHIIRHHRHHCRORHHIIIICCRRICC hRIOHIIRHHRHHCRORHHIIIICCRRICC, double d) {
        return this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(hRIOHIIRHHRHHCRORHHIIIICCRRICC) < d * d;
    }

    default public boolean OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(COCRHOOHOCCIIRORRHHCRCHOHHCHCI cOCRHOOHOCCIIRORRHHCRCHOHHCHCI, double d) {
        return this.OHICCRROROHOORIOHHOIHIHHIRCOHC(cOCRHOOHOCCIIRORRHHCRCHOHHCHCI) < d * d;
    }

    default public double HRIIORRRCCIIHRRIOHOHHIHROCIOHI(HRIOHIIRHHRHHCRORHHIIIICCRRICC hRIOHIIRHHRHHCRORHHIIIICCRRICC) {
        return this.OICHIRCRICRRCCOCCIRIIOCOOHOHCR(hRIOHIIRHHRHHCRORHHIIIICCRRICC.bridge$getX(), hRIOHIIRHHRHHCRORHHIIIICCRRICC.bridge$getY(), hRIOHIIRHHRHHCRORHHIIIICCRRICC.bridge$getZ());
    }

    default public double OOOIOHCCCRHHIIRHHIORRIOIRORICO(HRIOHIIRHHRHHCRORHHIIIICCRRICC hRIOHIIRHHRHHCRORHHIIIICCRRICC) {
        return this.IHRRIHORRHOCOIOROOCIHROHHCOIRH(hRIOHIIRHHRHHCRORHHIIIICCRRICC.bridge$getX(), hRIOHIIRHHRHHCRORHHIIIICCRRICC.bridge$getY(), hRIOHIIRHHRHHCRORHHIIIICCRRICC.bridge$getZ());
    }

    default public double OHICCRROROHOORIOHHOIHIHHIRCOHC(COCRHOOHOCCIIRORRHHCRCHOHHCHCI cOCRHOOHOCCIIRORRHHCRCHOHHCHCI) {
        return this.IHRRIHORRHOCOIOROOCIHROHHCOIRH(cOCRHOOHOCCIIRORRHHCRCHOHHCHCI.bridge$xCoord(), cOCRHOOHOCCIIRORRHHCRCHOHHCHCI.bridge$yCoord(), cOCRHOOHOCCIIRORRHHCRCHOHHCHCI.bridge$zCoord());
    }

    default public double IHRRIHORRHOCOIOROOCIHROHHCOIRH(double d, double d2, double d3) {
        double d4 = (double)this.bridge$getX() + 0.5 - d;
        double d5 = (double)this.bridge$getY() + 0.5 - d2;
        double d6 = (double)this.bridge$getZ() + 0.5 - d3;
        return d4 * d4 + d5 * d5 + d6 * d6;
    }

    default public double OICHIRCRICRRCCOCCIRIIOCOOHOHCR(double d, double d2, double d3) {
        double d4 = (double)this.bridge$getX() - d;
        double d5 = (double)this.bridge$getY() - d2;
        double d6 = (double)this.bridge$getZ() - d3;
        return d4 * d4 + d5 * d5 + d6 * d6;
    }

    default public int CRIHCRIRROOHHOHCCHOCIICHHIRRHR(HRIOHIIRHHRHHCRORHHIIIICCRRICC hRIOHIIRHHRHHCRORHHIIIICCRRICC) {
        float f = Math.abs(hRIOHIIRHHRHHCRORHHIIIICCRRICC.bridge$getX() - this.bridge$getX());
        float f2 = Math.abs(hRIOHIIRHHRHHCRORHHIIIICCRRICC.bridge$getY() - this.bridge$getY());
        float f3 = Math.abs(hRIOHIIRHHRHHCRORHHIIIICCRRICC.bridge$getZ() - this.bridge$getZ());
        return (int)(f + f2 + f3);
    }

    default public HRIOHIIRHHRHHCRORHHIIIICCRRICC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, 1);
    }

    default public HRIOHIIRHHRHHCRORHHIIIICCRRICC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, int n) {
        return n == 0 ? this : com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.bridge$getX() + oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getOffsetX() * n, this.bridge$getY() + oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getOffsetY() * n, this.bridge$getZ() + oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getOffsetZ() * n);
    }

    default public HRIOHIIRHHRHHCRORHHIIIICCRRICC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, int n) {
        if (n == 0) {
            return this;
        }
        return com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.bridge$getX() + (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.X ? n : 0), this.bridge$getY() + (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.Y ? n : 0), this.bridge$getZ() + (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.Z ? n : 0));
    }

    @Contract(value="-> new")
    default public HRIOHIIRHHRHHCRORHHIIIICCRRICC bridge$above() {
        return com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.bridge$getX(), this.bridge$getY() + 1, this.bridge$getZ());
    }

    @Contract(value="_ -> new")
    default public HRIOHIIRHHRHHCRORHHIIIICCRRICC CCHRCIIOCOOCHICHORRHRRORCHOIOH(int n) {
        return com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.bridge$getX(), this.bridge$getY() + n, this.bridge$getZ());
    }

    @Contract(value="-> new")
    default public HRIOHIIRHHRHHCRORHHIIIICCRRICC bridge$below() {
        return com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.bridge$getX(), this.bridge$getY() - 1, this.bridge$getZ());
    }

    @Contract(value="_ -> new")
    default public HRIOHIIRHHRHHCRORHHIIIICCRRICC IROOICRHIOHHCHCHOCCRCROCRRCOHR(int n) {
        return com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.bridge$getX(), this.bridge$getY() - n, this.bridge$getZ());
    }

    @Contract(value="-> new")
    default public HRIOHIIRHHRHHCRORHHIIIICCRRICC ORHRIIIIIIOOCICCHRRROCHIRHIROH() {
        return com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.bridge$getX(), this.bridge$getY(), this.bridge$getZ() - 1);
    }

    @Contract(value="_ -> new")
    default public HRIOHIIRHHRHHCRORHHIIIICCRRICC IHIHROICRRHCROCIIIOOHIIHICORIH(int n) {
        return com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.bridge$getX(), this.bridge$getY(), this.bridge$getZ() - n);
    }

    @Contract(value="-> new")
    default public HRIOHIIRHHRHHCRORHHIIIICCRRICC CHOCOHIIORCCHRHHHIRRCRHCIHIHOR() {
        return com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.bridge$getX(), this.bridge$getY(), this.bridge$getZ() + 1);
    }

    @Contract(value="_ -> new")
    default public HRIOHIIRHHRHHCRORHHIIIICCRRICC ORHHHIOORROROCCHCIRHHCIHHHIHRC(int n) {
        return com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.bridge$getX(), this.bridge$getY(), this.bridge$getZ() + n);
    }

    @Contract(value="-> new")
    default public HRIOHIIRHHRHHCRORHHIIIICCRRICC ROOCOCCHHIOOIHOCIIRROCIRHIOCIR() {
        return com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.bridge$getX() - 1, this.bridge$getY(), this.bridge$getZ());
    }

    @Contract(value="_ -> new")
    default public HRIOHIIRHHRHHCRORHHIIIICCRRICC COCRHOOHOCCIIRORRHHCRCHOHHCHCI(int n) {
        return com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.bridge$getX() - n, this.bridge$getY(), this.bridge$getZ());
    }

    @Contract(value="-> new")
    default public HRIOHIIRHHRHHCRORHHIIIICCRRICC CIORHHRCOIROCRRHCRHOHCCCRCCIOR() {
        return com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.bridge$getX() + 1, this.bridge$getY(), this.bridge$getZ());
    }

    @Contract(value="_ -> new")
    default public HRIOHIIRHHRHHCRORHHIIIICCRRICC HRIOHIIRHHRHHCRORHHIIIICCRRICC(int n) {
        return com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.bridge$getX() + n, this.bridge$getY(), this.bridge$getZ());
    }

    static {
    }

    public static interface CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends HRIOHIIRHHRHHCRORHHIIIICCRRICC {
        public void bridge$setPos(int var1, int var2, int var3);

        default public void OCOIRIOIHHHOOIRICRIOCRORIIOROI(double d, double d2, double d3) {
            this.bridge$setPos((int)Math.floor(d), (int)Math.floor(d2), (int)Math.floor(d3));
        }

        default public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HRIOHIIRHHRHHCRORHHIIIICCRRICC hRIOHIIRHHRHHCRORHHIIIICCRRICC, int n, int n2, int n3) {
            this.bridge$setPos(hRIOHIIRHHRHHCRORHHIIIICCRRICC.bridge$getX() + n, hRIOHIIRHHRHHCRORHHIIIICCRRICC.bridge$getY() + n2, hRIOHIIRHHRHHCRORHHIIIICCRRICC.bridge$getZ() + n3);
        }

        default public CRRRHIIOROHIIOHRHHHRHOHIHCROHC RIRROIHRIIHRCHRRIHICROHHOCHIOH() {
            return com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.bridge$getX(), this.bridge$getY(), this.bridge$getZ());
        }

        @Override
        @Contract(value="-> this")
        default public HRIOHIIRHHRHHCRORHHIIIICCRRICC bridge$above() {
            this.bridge$setPos(this.bridge$getX(), this.bridge$getY() + 1, this.bridge$getZ());
            return this;
        }

        @Override
        @Contract(value="-> this")
        default public HRIOHIIRHHRHHCRORHHIIIICCRRICC bridge$below() {
            this.bridge$setPos(this.bridge$getX(), this.bridge$getY() - 1, this.bridge$getZ());
            return this;
        }
    }
}

