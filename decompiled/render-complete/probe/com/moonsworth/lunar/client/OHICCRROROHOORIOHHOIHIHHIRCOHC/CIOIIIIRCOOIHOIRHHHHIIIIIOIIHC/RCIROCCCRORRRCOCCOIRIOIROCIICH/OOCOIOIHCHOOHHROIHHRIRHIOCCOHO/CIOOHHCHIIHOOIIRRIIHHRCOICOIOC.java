/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCIROCCCRORRRCOCCOIRIOIROCIICH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCIROCCCRORRRCOCCOIRIOIROCIICH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.List;
import java.util.OptionalInt;
import lombok.Generated;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private final List<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> RHHIOHCRCRCHIIIHHHRCRRIIIIOROI;
    private int width = -1;
    private int height = -1;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO ... oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray) {
        super();
        this.RHHIOHCRCRCHIIIHHHRCRRIIIIOROI = List.of(oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray);
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(List<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> list) {
        super();
        this.RHHIOHCRCRCHIIIHHHRCRRIIIIOROI = list;
    }

    public int getWidth() {
        if (this.width == -1) {
            OptionalInt optionalInt = this.RHHIOHCRCRCHIIIHHHRCRRIIIIOROI.stream().mapToInt(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO::getWidth).max();
            this.width = optionalInt.isPresent() ? optionalInt.getAsInt() : -1;
        }
        return this.width;
    }

    public int getHeight() {
        if (this.height == -1) {
            this.height = this.RHHIOHCRCRCHIIIHHHRCRRIIIIOROI.stream().mapToInt(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO::getHeight).sum() + OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().HRHORHCIIHHIOCCROCOHHOCIOOHCHC().RIORIRCRRCHIHCRIHHIHOCRICHCOHC();
        }
        return this.height;
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCIROCCCRORRRCOCCOIRIOIROCIICH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, int n, int n2) {
        int n3 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIORIRCRRCHIHCRIHHIHOCRICHCOHC() / 2;
        for (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO : this.RHHIOHCRCRCHIIIHHHRCRRIIIIOROI) {
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, n, n2 + n3);
            n3 += oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getHeight();
        }
    }

    public List<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> IROOHRCHCRHRCRRCHHRCHOOICORHOC() {
        return this.RHHIOHCRCRCHIIIHHHRCRRIIIIOROI;
    }

    @Generated
    public void setWidth(int n) {
        this.width = n;
    }

    @Generated
    public void setHeight(int n) {
        this.height = n;
    }

    @Generated
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)) {
            return false;
        }
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)object;
        if (!cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.canEqual(this)) {
            return false;
        }
        if (this.getWidth() != cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getWidth()) {
            return false;
        }
        if (this.getHeight() != cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getHeight()) {
            return false;
        }
        List<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> list = this.IROOHRCHCRHRCRRCHHRCHOOICORHOC();
        List<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> list2 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IROOHRCHCRHRCRRCHHRCHOOICORHOC();
        return !(list == null ? list2 != null : !((Object)list).equals(list2));
    }

    @Generated
    protected boolean canEqual(Object object) {
        return object instanceof CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    @Generated
    public int hashCode() {
        int n = 59;
        int n2 = 1;
        n2 = n2 * 59 + this.getWidth();
        n2 = n2 * 59 + this.getHeight();
        List<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> list = this.IROOHRCHCRHRCRRCHHRCHOOICORHOC();
        n2 = n2 * 59 + (list == null ? 43 : ((Object)list).hashCode());
        return n2;
    }

    @Generated
    public String toString() {
        return "WAILALayout(rows=" + String.valueOf(this.IROOHRCHCRHRCRRCHHRCHOOICORHOC()) + ", width=" + this.getWidth() + ", height=" + this.getHeight() + ")";
    }
}

