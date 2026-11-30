/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI;
import lombok.Generated;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private String IIIORHCRHOOHHCOOICIORIIOOCCCRI;
    private Boolean CIRRICCRRCIRCIICIHCIOHOHHRIHCH;
    private Long CIRIRHIHIIIHIRROHCICCICHRCOICR;

    @Generated
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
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
        Boolean bl = this.HOIHROIRHRIRRCCOIHOHRCIROOHCHC();
        Boolean bl2 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HOIHROIRHRIRRCCOIHOHRCIROOHCHC();
        if (bl == null ? bl2 != null : !((Object)bl).equals(bl2)) {
            return false;
        }
        Long l = this.CHRIHROCCHCRRIHRIIIIIOICRRHRHO();
        Long l2 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHRIHROCCHCRRIHRIIIIIOICRRHRHO();
        if (l == null ? l2 != null : !((Object)l).equals(l2)) {
            return false;
        }
        String string = this.IRCIHCOIRICHIRIROORRRORHCIOCOI();
        String string2 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IRCIHCOIRICHIRIROORRRORHCIOCOI();
        return !(string == null ? string2 != null : !string.equals(string2));
    }

    @Generated
    protected boolean canEqual(Object object) {
        return object instanceof CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    @Generated
    public int hashCode() {
        int n = 59;
        int n2 = 1;
        Boolean bl = this.HOIHROIRHRIRRCCOIHOHRCIROOHCHC();
        n2 = n2 * 59 + (bl == null ? 43 : ((Object)bl).hashCode());
        Long l = this.CHRIHROCCHCRRIHRIIIIIOICRRHRHO();
        n2 = n2 * 59 + (l == null ? 43 : ((Object)l).hashCode());
        String string = this.IRCIHCOIRICHIRIROORRRORHCIOCOI();
        n2 = n2 * 59 + (string == null ? 43 : string.hashCode());
        return n2;
    }

    @Generated
    public String toString() {
        return "AnimationState(animation=" + this.IRCIHCOIRICHIRIROORRRORHCIOCOI() + ", isDefault=" + this.HOIHROIRHRIRRCCOIHOHRCIROOHCHC() + ", timer=" + this.CHRIHROCCHCRRIHRIIIIIOICRRHRHO() + ")";
    }

    @HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(value="animation")
    @Generated
    public String IRCIHCOIRICHIRIROORRRORHCIOCOI() {
        return this.IIIORHCRHOOHHCOOICIORIIOOCCCRI;
    }

    @HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(value="animation")
    @Generated
    public void CROHHRIOOOCOHICIORIRIHHRIRHRHC(String string) {
        this.IIIORHCRHOOHHCOOICIORIIOOCCCRI = string;
    }

    @HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(value="is_default")
    @Generated
    public Boolean HOIHROIRHRIRRCCOIHOHRCIROOHCHC() {
        return this.CIRRICCRRCIRCIICIHCIOHOHHRIHCH;
    }

    @HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(value="is_default")
    @Generated
    public void HRIOHIIRHHRHHCRORHHIIIICCRRICC(Boolean bl) {
        this.CIRRICCRRCIRCIICIHCIOHOHHRIHCH = bl;
    }

    @HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(value="timer")
    @Generated
    public Long CHRIHROCCHCRRIHRIIIIIOICRRHRHO() {
        return this.CIRIRHIHIIIHIRROHCICCICHRCOICR;
    }

    @HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(value="timer")
    @Generated
    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Long l) {
        this.CIRIRHIHIIIHIRROHCICCICHRCOICR = l;
    }
}

