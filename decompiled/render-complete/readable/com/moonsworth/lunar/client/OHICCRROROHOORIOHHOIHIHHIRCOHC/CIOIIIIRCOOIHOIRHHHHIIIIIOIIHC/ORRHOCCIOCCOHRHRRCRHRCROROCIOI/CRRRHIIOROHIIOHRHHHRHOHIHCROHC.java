/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import lombok.Generated;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    @SerializedName(value="formats")
    private List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HRCIRROHIHRCIHIHIOIOIICIHRHIOR;

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
    }

    @Generated
    public List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HIOHRCRRROCHHIORHIHORHRCCOHOHH() {
        return this.HRCIRROHIHRCIHIHIOIOIICIHRHIOR;
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        @SerializedName(value="colors")
        private String colors;
        @SerializedName(value="symbol")
        private String symbol;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        @Generated
        public String ROOCRORIOIRIIOOCOOCHHICCHCOIOR() {
            return this.colors;
        }

        @Generated
        public String getSymbol() {
            return this.symbol;
        }
    }
}

