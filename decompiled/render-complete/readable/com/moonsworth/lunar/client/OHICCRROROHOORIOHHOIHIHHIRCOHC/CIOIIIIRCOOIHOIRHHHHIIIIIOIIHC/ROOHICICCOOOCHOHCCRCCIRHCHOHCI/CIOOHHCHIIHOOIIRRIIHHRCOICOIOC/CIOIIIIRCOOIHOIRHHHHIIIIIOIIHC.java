/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.annotations.SerializedName;
import com.moonsworth.lunar.client.util.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI;
import java.util.Map;
import lombok.Generated;

@HRRIHIOIRHRCOCIHRHIRIHRROCOOHI
public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    @SerializedName(value="minecraftVersion")
    String IHIHICCCCHRHHOHICICOIHCCIRRIII;
    @SerializedName(value="minecraftProtocolVersion")
    int CRCHRIIRIIOIHHHCRROHICHRCOIRHI;
    @SerializedName(value="externalMods")
    Map<String, String> OICOIROHOOROOOOCHCOHIICICOHIHO;

    @Generated
    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
        super();
    }

    @Generated
    public String COCCOICCHCIOHCHHOHOCIHOHOICIIH() {
        return this.IHIHICCCCHRHHOHICICOIHCCIRRIII;
    }

    @Generated
    public int IHIIRICIRHRIRIOROCOIOHCRHHRIRR() {
        return this.CRCHRIIRIIOIHHHCRROHICHRCOIRHI;
    }

    @Generated
    public Map<String, String> HOOROHHRROCHOIOCHRHRROHHHOIIRR() {
        return this.OICOIROHOOROOOOCHCOHIICICOHIHO;
    }

    @Generated
    public void COCICIOHOOIIHHHIRCHORHIIHOHRIR(String string) {
        this.IHIHICCCCHRHHOHICICOIHCCIRRIII = string;
    }

    @Generated
    public void RIHOOHIRHCIOROHICIIRRRHOICHOCC(int n) {
        this.CRCHRIIRIIOIHHHCRROHICHRCOIRHI = n;
    }

    @Generated
    public void HRIIORRRCCIIHRRIOHOHHIHROCIOHI(Map<String, String> map) {
        this.OICOIROHOOROOOOCHCOHIICICOHIHO = map;
    }

    @Generated
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)) {
            return false;
        }
        CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)object;
        if (!cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.canEqual(this)) {
            return false;
        }
        if (this.IHIIRICIRHRIRIOROCOIOHCRHHRIRR() != cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IHIIRICIRHRIRIOROCOIOHCRHHRIRR()) {
            return false;
        }
        String string = this.COCCOICCHCIOHCHHOHOCIHOHOICIIH();
        String string2 = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.COCCOICCHCIOHCHHOHOCIHOHOICIIH();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        Map<String, String> map = this.HOOROHHRROCHOIOCHRHRROHHHOIIRR();
        Map<String, String> map2 = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HOOROHHRROCHOIOCHRHRROHHHOIIRR();
        return !(map == null ? map2 != null : !((Object)map).equals(map2));
    }

    @Generated
    protected boolean canEqual(Object object) {
        return object instanceof CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
    }

    @Generated
    public int hashCode() {
        int n = 59;
        int n2 = 1;
        n2 = n2 * 59 + this.IHIIRICIRHRIRIOROCOIOHCRHHRIRR();
        String string = this.COCCOICCHCIOHCHHOHOCIHOHOICIIH();
        n2 = n2 * 59 + (string == null ? 43 : string.hashCode());
        Map<String, String> map = this.HOOROHHRROCHOIOCHRHRROHHHOIIRR();
        n2 = n2 * 59 + (map == null ? 43 : ((Object)map).hashCode());
        return n2;
    }

    @Generated
    public String toString() {
        return "RewindProjectMetadata(minecraftVersion=" + this.COCCOICCHCIOHCHHOHOCIHOHOICIIH() + ", minecraftProtocolVersion=" + this.IHIIRICIRHRIRIOROCOIOHCRHHRIRR() + ", externalMods=" + String.valueOf(this.HOOROHHRROCHOIOCHRHRROHHHOIIRR()) + ")";
    }
}

