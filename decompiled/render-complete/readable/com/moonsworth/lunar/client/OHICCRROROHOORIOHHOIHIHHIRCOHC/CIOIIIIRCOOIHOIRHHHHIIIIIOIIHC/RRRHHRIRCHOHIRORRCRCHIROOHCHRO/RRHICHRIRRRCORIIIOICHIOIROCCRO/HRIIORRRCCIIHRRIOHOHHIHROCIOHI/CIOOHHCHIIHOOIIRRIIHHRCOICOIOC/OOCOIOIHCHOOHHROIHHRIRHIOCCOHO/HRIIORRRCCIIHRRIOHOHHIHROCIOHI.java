/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.util.RRHICHRIRRRCORIIIOICHIOIROCCRO
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.ichor.util.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import java.util.Objects;
import lombok.Generated;

@RRHICHRIRRRCORIIIOICHIOIROCCRO
public class HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
    static final public HRIIORRRCCIIHRRIOHOHHIHROCIOHI NONE = new HRIIORRRCCIIHRRIOHOHHIHROCIOHI(false, false, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.NONE, false);
    final private boolean aote;
    final private boolean etherwarp;
    final private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC pickaxeTier;
    final private boolean pearls;

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI(boolean bl, boolean bl2, boolean bl3) {
        this(bl, bl2, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.NONE, bl3);
    }

    public static HRIIORRRCCIIHRRIOHOHHIHROCIOHI max(HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI, HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI2) {
        if (hRIIORRRCCIIHRRIOHOHHIHROCIOHI.pearls != hRIIORRRCCIIHRRIOHOHHIHROCIOHI2.pearls) {
            return hRIIORRRCCIIHRRIOHOHHIHROCIOHI.pearls ? hRIIORRRCCIIHRRIOHOHHIHROCIOHI : hRIIORRRCCIIHRRIOHOHHIHROCIOHI2;
        }
        if (hRIIORRRCCIIHRRIOHOHHIHROCIOHI.etherwarp != hRIIORRRCCIIHRRIOHOHHIHROCIOHI2.etherwarp) {
            return hRIIORRRCCIIHRRIOHOHHIHROCIOHI.etherwarp ? hRIIORRRCCIIHRRIOHOHHIHROCIOHI : hRIIORRRCCIIHRRIOHOHHIHROCIOHI2;
        }
        if (hRIIORRRCCIIHRRIOHOHHIHROCIOHI.aote != hRIIORRRCCIIHRRIOHOHHIHROCIOHI2.aote) {
            return hRIIORRRCCIIHRRIOHOHHIHROCIOHI.aote ? hRIIORRRCCIIHRRIOHOHHIHROCIOHI : hRIIORRRCCIIHRRIOHOHHIHROCIOHI2;
        }
        if (hRIIORRRCCIIHRRIOHOHHIHROCIOHI.getPickaxeTier().ordinal() != hRIIORRRCCIIHRRIOHOHHIHROCIOHI2.getPickaxeTier().ordinal()) {
            return hRIIORRRCCIIHRRIOHOHHIHROCIOHI.getPickaxeTier().ordinal() > hRIIORRRCCIIHRRIOHOHHIHROCIOHI2.getPickaxeTier().ordinal() ? hRIIORRRCCIIHRRIOHOHHIHROCIOHI : hRIIORRRCCIIHRRIOHOHHIHROCIOHI2;
        }
        return hRIIORRRCCIIHRRIOHOHHIHROCIOHI;
    }

    public boolean isSubsetOf(HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI) {
        if (this.pearls && !hRIIORRRCCIIHRRIOHOHHIHROCIOHI.pearls) {
            return false;
        }
        if (this.aote && !hRIIORRRCCIIHRRIOHOHHIHROCIOHI.aote) {
            return false;
        }
        return !this.etherwarp || hRIIORRRCCIIHRRIOHOHHIHROCIOHI.etherwarp;
    }

    public boolean equals(Object object) {
        if (!(object instanceof HRIIORRRCCIIHRRIOHOHHIHROCIOHI)) {
            return false;
        }
        HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI = (HRIIORRRCCIIHRRIOHOHHIHROCIOHI)object;
        return hRIIORRRCCIIHRRIOHOHHIHROCIOHI.etherwarp == this.etherwarp && hRIIORRRCCIIHRRIOHOHHIHROCIOHI.aote == this.aote && hRIIORRRCCIIHRRIOHOHHIHROCIOHI.getPickaxeTier() == this.getPickaxeTier();
    }

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI setPickaxeTier(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        return new HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.aote, this.etherwarp, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, this.pearls);
    }

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI setEtherwarpNeeded(boolean bl) {
        return new HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.aote, bl, this.getPickaxeTier(), this.pearls);
    }

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI setAoteNeeded(boolean bl) {
        return new HRIIORRRCCIIHRRIOHOHHIHROCIOHI(bl, this.etherwarp, this.getPickaxeTier(), this.pearls);
    }

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI setPearls(boolean bl) {
        return new HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.aote, this.etherwarp, this.getPickaxeTier(), bl);
    }

    public boolean needsEtherwarp() {
        return this.etherwarp;
    }

    public boolean needsAote() {
        return this.aote;
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC getPickaxeTier() {
        return Objects.requireNonNullElse(this.pickaxeTier, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.DUNGEONBREAKER);
    }

    @Generated
    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI(boolean bl, boolean bl2, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, boolean bl3) {
        super();
        this.aote = bl;
        this.etherwarp = bl2;
        this.pickaxeTier = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        this.pearls = bl3;
    }

    @Generated
    public boolean isPearls() {
        return this.pearls;
    }

    static {
    }
}

