/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;

import com.google.gson.annotations.SerializedName;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import lombok.Generated;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
implements ICOIIRIRRICCHHCCHRIHCHIROCOOHO<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> {
    @SerializedName(value="count")
    private int count;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    public void increment() {
        ++this.count;
    }

    @Override
    public float getValue() {
        return this.count;
    }

    @Override
    public String HRIIOOHOHOOCHHCHRHIIORRCOIHORC() {
        return String.valueOf(this.count);
    }

    @Override
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO();
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.count = this.count + oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.count;
        return oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2;
    }

    @Generated
    public int getCount() {
        return this.count;
    }
}

