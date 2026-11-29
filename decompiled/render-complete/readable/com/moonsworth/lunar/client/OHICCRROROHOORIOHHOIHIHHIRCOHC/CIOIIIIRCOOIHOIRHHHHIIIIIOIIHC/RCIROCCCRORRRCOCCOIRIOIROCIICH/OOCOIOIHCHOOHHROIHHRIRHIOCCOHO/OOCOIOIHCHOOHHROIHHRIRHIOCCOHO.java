/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCIROCCCRORRRCOCCOIRIOIROCIICH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCIROCCCRORRRCOCCOIRIOIROCIICH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCIROCCCRORRRCOCCOIRIOIROCIICH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import java.util.List;
import java.util.OptionalInt;
import lombok.Generated;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    final private List<OHICCRROROHOORIOHHOIHIHHIRCOHC> IORORIROOHHIOCRCRIHRRCIROHRHHC;
    final private float OHCRIRICCRHCHIROOCIOHHICIRROHC;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OHICCRROROHOORIOHHOIHIHHIRCOHC ... oHICCRROROHOORIOHHOIHIHHIRCOHCArray) {
        this(1.0f, oHICCRROROHOORIOHHOIHIHHIRCOHCArray);
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(float f, OHICCRROROHOORIOHHOIHIHHIRCOHC ... oHICCRROROHOORIOHHOIHIHHIRCOHCArray) {
        super();
        this.IORORIROOHHIOCRCRIHRRCIROHRHHC = List.of(oHICCRROROHOORIOHHOIHIHHIRCOHCArray);
        this.OHCRIRICCRHCHIROOCIOHHICIRROHC = f;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(List<OHICCRROROHOORIOHHOIHIHHIRCOHC> list) {
        this(1.0f, list);
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(float f, List<OHICCRROROHOORIOHHOIHIHHIRCOHC> list) {
        super();
        this.IORORIROOHHIOCRCRIHRRCIROHRHHC = list;
        this.OHCRIRICCRHCHIROOCIOHHICIRROHC = f;
    }

    public int getWidth() {
        return (int)((float)this.IORORIROOHHIOCRCRIHRRCIROHRHHC.stream().mapToInt(OHICCRROROHOORIOHHOIHIHHIRCOHC::getWidth).sum() * this.OHCRIRICCRHCHIROOCIOHHICIRROHC);
    }

    public int getHeight() {
        OptionalInt optionalInt = this.IORORIROOHHIOCRCRIHRRCIROHRHHC.stream().mapToInt(OHICCRROROHOORIOHHOIHIHHIRCOHC::getHeight).max();
        return optionalInt.isPresent() ? (int)((float)optionalInt.getAsInt() * this.OHCRIRICCRHCHIROOCIOHHICIRROHC) : 0;
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, int n, int n2) {
        int n3 = 0;
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.push();
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.scale(this.OHCRIRICCRHCHIROOCIOHHICIRROHC, this.OHCRIRICCRHCHIROOCIOHHICIRROHC, this.OHCRIRICCRHCHIROOCIOHHICIRROHC);
        for (OHICCRROROHOORIOHHOIHIHHIRCOHC oHICCRROROHOORIOHHOIHIHHIRCOHC : this.IORORIROOHHIOCRCRIHRRCIROHRHHC) {
            oHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, (int)((float)n / this.OHCRIRICCRHCHIROOCIOHHICIRROHC) + n3, (int)((float)n2 / this.OHCRIRICCRHCHIROOCIOHHICIRROHC));
            n3 = (int)((float)n3 + (float)oHICCRROROHOORIOHHOIHIHHIRCOHC.getWidth() * this.OHCRIRICCRHCHIROOCIOHHICIRROHC);
        }
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.pop();
    }

    @Generated
    public List<OHICCRROROHOORIOHHOIHIHHIRCOHC> getElements() {
        return this.IORORIROOHHIOCRCRIHRRCIROHRHHC;
    }

    @Generated
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)) {
            return false;
        }
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)object;
        if (!oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.canEqual(this)) {
            return false;
        }
        if (Float.compare(this.getScale(), oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getScale()) != 0) {
            return false;
        }
        List<OHICCRROROHOORIOHHOIHIHHIRCOHC> list = this.getElements();
        List<OHICCRROROHOORIOHHOIHIHHIRCOHC> list2 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getElements();
        return !(list == null ? list2 != null : !((Object)list).equals(list2));
    }

    @Generated
    protected boolean canEqual(Object object) {
        return object instanceof OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
    }

    @Generated
    public int hashCode() {
        int n = 59;
        int n2 = 1;
        n2 = n2 * 59 + Float.floatToIntBits(this.getScale());
        List<OHICCRROROHOORIOHHOIHIHHIRCOHC> list = this.getElements();
        n2 = n2 * 59 + (list == null ? 43 : ((Object)list).hashCode());
        return n2;
    }

    @Generated
    public String toString() {
        return "WAILARow(elements=" + String.valueOf(this.getElements()) + ", scale=" + this.getScale() + ")";
    }

    @Generated
    public float getScale() {
        return this.OHCRIRICCRHCHIROOCIOHHICIRROHC;
    }
}

