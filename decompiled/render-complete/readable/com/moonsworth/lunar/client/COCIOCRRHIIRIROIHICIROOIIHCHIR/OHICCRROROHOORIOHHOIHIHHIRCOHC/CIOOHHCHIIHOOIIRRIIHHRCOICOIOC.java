/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.OHICCRROROHOORIOHHOIHIHHIRCOHC;

import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import lombok.Generated;

public enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC implements COCIOCRRHIIRIROIHICIROOIIHCHIR
{
    TOP_LEFT("topLeft", (f, f2, f3, f4) -> f4, (f, f2, f3, f4) -> f4 + f3),
    BOTTOM_LEFT("bottomLeft", (f, f2, f3, f4) -> f4, (f, f2, f3, f4) -> f - f4 - f3 - f2),
    TOP_RIGHT("topRight", (f, f2, f3, f4) -> f - f4 - f2, (f, f2, f3, f4) -> f4 + f3),
    BOTTOM_RIGHT("bottomRight", (f, f2, f3, f4) -> f - 5.0f - f2, (f, f2, f3, f4) -> f - f4 - f3 - f2);

    private final String id;
    private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO horizontalPosition;
    private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO verticalPosition;

    @Override
    public String id() {
        return this.id;
    }

    @Override
    public String toString() {
        return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.id(), new Object[0]);
    }

    @Generated
    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string2, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2) {
        this.id = string2;
        this.horizontalPosition = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        this.verticalPosition = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2;
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO getHorizontalPosition() {
        return this.horizontalPosition;
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO getVerticalPosition() {
        return this.verticalPosition;
    }

    static {
    }
}

