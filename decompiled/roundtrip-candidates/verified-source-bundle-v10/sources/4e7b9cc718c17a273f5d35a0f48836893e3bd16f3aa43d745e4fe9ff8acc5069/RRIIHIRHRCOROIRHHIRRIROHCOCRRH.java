/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import lombok.Generated;

public class RRIIHIRHRCOROIRHHIRRIROHCOCRRH {
    private String HIROIRHHIHOHRRHOIRHIHICRHRICII;
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RIHIHHCCRHCIICHCIOCIRCICRRCCCO;
    private int IOIICHIOOIRRICIHOHCIHHHHRRHORO;

    @Generated
    public RRIIHIRHRCOROIRHHIRRIROHCOCRRH(String string, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, int n) {
        super();
        this.HIROIRHHIHOHRRHOIRHIHICRHRICII = string;
        this.RIHIHHCCRHCIICHCIOCIRCICRRCCCO = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        this.IOIICHIOOIRRICIHOHCIHHHHRRHORO = n;
    }

    @Generated
    public String ROROOOCRIHHHCHCRCHHOICHCRCHICR() {
        return this.HIROIRHHIHOHRRHOIRHIHICRHRICII;
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RHOIOCIROICIOCIROOOOIHRROOHRCO() {
        return this.RIHIHHCCRHCIICHCIOCIRCICRRCCCO;
    }

    @Generated
    public int HORIOHOICROHOOHCIOCRHHRCRRORII() {
        return this.IOIICHIOOIRRICIHOHCIHHHHRRHORO;
    }

    @Generated
    public void OOORCRRIRCOHHCIHCOHHOOOCHOHHCH(String string) {
        this.HIROIRHHIHOHRRHOIRHIHICRHRICII = string;
    }

    @Generated
    public void RHRIIIOICIOOICOHOIHHIIRORHORIR(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        this.RIHIHHCCRHCIICHCIOCIRCICRRCCCO = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
    }

    @Generated
    public void ORRIROCCOHHIIRHHRIOROOHICIRIOC(int n) {
        this.IOIICHIOOIRRICIHOHCIHHHHRRHORO = n;
    }

    @Generated
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof RRIIHIRHRCOROIRHHIRRIROHCOCRRH)) {
            return false;
        }
        RRIIHIRHRCOROIRHHIRRIROHCOCRRH rRIIHIRHRCOROIRHHIRRIROHCOCRRH = (RRIIHIRHRCOROIRHHIRRIROHCOCRRH)object;
        if (!rRIIHIRHRCOROIRHHIRRIROHCOCRRH.canEqual(this)) {
            return false;
        }
        if (this.HORIOHOICROHOOHCIOCRHHRCRRORII() != rRIIHIRHRCOROIRHHIRRIROHCOCRRH.HORIOHOICROHOOHCIOCRHHRCRRORII()) {
            return false;
        }
        String string = this.ROROOOCRIHHHCHCRCHHOICHCRCHICR();
        String string2 = rRIIHIRHRCOROIRHHIRRIROHCOCRRH.ROROOOCRIHHHCHCRCHHOICHCRCHICR();
        if (string == null ? string2 != null : !((Object)string).equals(string2)) {
            return false;
        }
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = this.RHOIOCIROICIOCIROOOOIHRROOHRCO();
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 = rRIIHIRHRCOROIRHHIRRIROHCOCRRH.RHOIOCIROICIOCIROOOOIHRROOHRCO();
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO == null ? oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 != null : !((Object)((Object)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO)).equals((Object)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2)) {
            return false;
        }
        return true;
    }

    @Generated
    protected boolean canEqual(Object object) {
        return object instanceof RRIIHIRHRCOROIRHHIRRIROHCOCRRH;
    }

    @Generated
    public int hashCode() {
        int n = 59;
        int n2 = 1;
        n2 = n2 * 59 + this.HORIOHOICROHOOHCIOCRHHRCRRORII();
        String string = this.ROROOOCRIHHHCHCRCHHOICHCRCHICR();
        n2 = n2 * 59 + (string == null ? 43 : ((Object)string).hashCode());
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = this.RHOIOCIROICIOCIROOOOIHRROOHRCO();
        n2 = n2 * 59 + (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO == null ? 43 : ((Object)((Object)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO)).hashCode());
        return n2;
    }

    @Generated
    public String toString() {
        return "KeyVersionPair(keyCode=" + this.ROROOOCRIHHHCHCRCHHOICHCRCHICR() + ", key=" + String.valueOf((Object)this.RHOIOCIROICIOCIROOOOIHRROOHRCO()) + ", legacyKeyCode=" + this.HORIOHOICROHOOHCIOCRHHRCRRORII() + ")";
    }
}
