/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CCHRCIIOCOOCHICHORRHRRORCHOIOH;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CCHRCIIOCOOCHICHORRHRRORCHOIOH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CCHRCIIOCOOCHICHORRHRRORCHOIOH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    final private CRRRHIIOROHIIOHRHHHRHOHIHCROHC CIOHROHCCRCOCHROHIIIIOHROCCCRC;
    private int volume = 100;
    private String fileName;
    @Nullable
    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HRICRHCCICHRRRHRHIIHHRIOHOORII;

    void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        this.HRICRHCCICHRRRHRHIIHHRIOHOORII = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    public boolean OHCIHCCCHCHOOIICROCHHCRRHRIHOI() {
        return this.fileName != null && !this.fileName.isEmpty();
    }

    public boolean isEnabled() {
        return this.HRICRHCCICHRRRHRHIIHHRIOHOORII != null && this.HRICRHCCICHRRRHRHIIHHRIOHOORII.isEnabled();
    }

    @Generated
    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC HOHOIRCCCCIHOHIOHICRIHCHRHRIRC() {
        return this.CIOHROHCCRCOCHROHIIIIOHROCCCRC;
    }

    @Generated
    public int getVolume() {
        return this.volume;
    }

    @Generated
    public String getFileName() {
        return this.fileName;
    }

    @Nullable
    @Generated
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HCCIROCCOIROOIOHRCCOOOOHRCRROC() {
        return this.HRICRHCCICHRRRHRHIIHHRIOHOORII;
    }

    @Generated
    public void setVolume(int n) {
        this.volume = n;
    }

    @Generated
    public void OCIRCIICHCCHIORIIRIHIOROROCOOI(String string) {
        this.fileName = string;
    }

    @Generated
    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(@Nullable CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        this.HRICRHCCICHRRRHRHIIHHRIOHOORII = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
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
        if (this.getVolume() != oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getVolume()) {
            return false;
        }
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = this.HOHOIRCCCCIHOHIOHICRIHCHRHRIRC();
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC2 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HOHOIRCCCCIHOHIOHICRIHCHRHRIRC();
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC == null ? cRRRHIIOROHIIOHRHHHRHOHIHCROHC2 != null : !((Object)((Object)cRRRHIIOROHIIOHRHHHRHOHIHCROHC)).equals((Object)cRRRHIIOROHIIOHRHHHRHOHIHCROHC2)) {
            return false;
        }
        String string = this.getFileName();
        String string2 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getFileName();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = this.HCCIROCCOIROOIOHRCCOOOOHRCRROC();
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HCCIROCCOIROOIOHRCCOOOOHRCRROC();
        return !(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null ? cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 != null : !cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.equals(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2));
    }

    @Generated
    protected boolean canEqual(Object object) {
        return object instanceof OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
    }

    @Generated
    public int hashCode() {
        int n = 59;
        int n2 = 1;
        n2 = n2 * 59 + this.getVolume();
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = this.HOHOIRCCCCIHOHIOHICRIHCHRHRIRC();
        n2 = n2 * 59 + (cRRRHIIOROHIIOHRHHHRHOHIHCROHC == null ? 43 : ((Object)((Object)cRRRHIIOROHIIOHRHHHRHOHIHCROHC)).hashCode());
        String string = this.getFileName();
        n2 = n2 * 59 + (string == null ? 43 : string.hashCode());
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = this.HCCIROCCOIROOIOHRCCOOOOHRCRROC();
        n2 = n2 * 59 + (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null ? 43 : cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.hashCode());
        return n2;
    }

    @Generated
    public String toString() {
        return "KillSoundSettings(type=" + String.valueOf((Object)this.HOHOIRCCCCIHOHIOHICRIHCHRHRIRC()) + ", volume=" + this.getVolume() + ", fileName=" + this.getFileName() + ", linked=" + String.valueOf(this.HCCIROCCOIROOIOHRCCOOOOHRCRROC()) + ")";
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        super();
        this.CIOHROHCCRCOCHROHIIIIOHROCCCRC = cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
    }
}

