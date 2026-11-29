/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import lombok.Generated;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
implements OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    private final boolean hasUV;
    private final boolean hasColor;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(boolean bl, boolean bl2) {
        super();
        this.hasUV = bl;
        this.hasColor = bl2;
    }

    @Generated
    public boolean HHHOICIIIRCHHOIOCRRRIRHOROOCHH() {
        return this.hasUV;
    }

    @Generated
    public boolean COORCROIOIIHIRRCOHOOOHHICRRCII() {
        return this.hasColor;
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
        if (this.HHHOICIIIRCHHOIOCRRRIRHOROOCHH() != cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HHHOICIIIRCHHOIOCRRRIRHOROOCHH()) {
            return false;
        }
        return this.COORCROIOIIHIRRCOHOOOHHICRRCII() == cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COORCROIOIIHIRRCOHOOOHHICRRCII();
    }

    @Generated
    protected boolean canEqual(Object object) {
        return object instanceof CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    @Generated
    public int hashCode() {
        int n = 59;
        int n2 = 1;
        n2 = n2 * 59 + (this.HHHOICIIIRCHHOIOCRRRIRHOROOCHH() ? 79 : 97);
        n2 = n2 * 59 + (this.COORCROIOIIHIRRCOHOOOHHICRRCII() ? 79 : 97);
        return n2;
    }
}

