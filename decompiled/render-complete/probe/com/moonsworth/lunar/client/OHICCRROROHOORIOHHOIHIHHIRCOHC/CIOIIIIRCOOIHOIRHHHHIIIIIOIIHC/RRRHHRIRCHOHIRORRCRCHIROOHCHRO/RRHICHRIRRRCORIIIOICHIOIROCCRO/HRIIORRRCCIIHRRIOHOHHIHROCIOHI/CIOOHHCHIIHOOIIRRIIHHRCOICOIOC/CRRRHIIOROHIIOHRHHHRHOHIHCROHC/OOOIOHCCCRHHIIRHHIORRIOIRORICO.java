/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import lombok.Generated;

public enum OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    FOUR_BY_FOUR(new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(22, 22, 22, 22), 4, 4),
    FOUR_BY_FIVE(new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(11, 11, 22, 22), 4, 5),
    FIVE_BY_FIVE(new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(11, 11, 11, 11), 5, 5),
    FIVE_BY_SIX(new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(5, 7, 16, 16), 5, 6),
    SIX_BY_FIVE(new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(16, 16, 5, 7), 6, 5),
    SIX_BY_SIX(new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(5, 7, 5, 7), 6, 6);

    private final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC mapMargins;
    private final int roomWidth;
    private final int roomHeight;
    private final int blockWidth;
    private final int blockHeight;

    private OOOIOHCCCRHHIIRHHIORRIOIRORICO(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, int n2, int n3) {
        this.mapMargins = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        this.roomWidth = n2;
        this.roomHeight = n3;
        this.blockWidth = n2 * 32 - 2;
        this.blockHeight = n3 * 32 - 2;
    }

    public static OOOIOHCCCRHHIIRHHIORRIOIRORICO getByDungeonMap(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCICIOHOOIIHHHIRCHORHIIHOHRIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        int n;
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null) {
            return null;
        }
        byte[] byArray = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.bridge$getColors();
        int n2 = 0;
        int n3 = 0;
        for (n = 0; n < byArray.length; ++n) {
            if (n2 == 0 && byArray[n] == 30) {
                n2 = n;
                continue;
            }
            if (n2 == 0 || byArray[n] != 0) continue;
            n3 = n - n2;
            break;
        }
        n = n2 % 128;
        int n4 = n2 / 128;
        if (n3 == 18) {
            if (n % 2 == 0) {
                if (n4 % 2 == 0) {
                    return FOUR_BY_FOUR;
                }
                return FOUR_BY_FIVE;
            }
            if (n4 % 2 == 0) {
                return null;
            }
            return FIVE_BY_FIVE;
        }
        if (n3 == 16) {
            if (n % 2 == 0) {
                if (n4 % 2 == 0) {
                    return null;
                }
                return FIVE_BY_SIX;
            }
            if (n4 % 2 == 0) {
                return SIX_BY_FIVE;
            }
            return SIX_BY_SIX;
        }
        return null;
    }

    @Generated
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC getMapMargins() {
        return this.mapMargins;
    }

    @Generated
    public int getRoomWidth() {
        return this.roomWidth;
    }

    @Generated
    public int getRoomHeight() {
        return this.roomHeight;
    }

    @Generated
    public int getBlockWidth() {
        return this.blockWidth;
    }

    @Generated
    public int getBlockHeight() {
        return this.blockHeight;
    }

    static {
    }

    public static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends Record {
        private final int top;
        private final int RCRHOOOROHIHCOHIRHCICIROHRIHRI;
        private final int left;
        private final int HOHCCOHORHOHHRHRHRHRCORHCCIIII;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, int n2, int n3, int n4) {
            super();
            this.top = n;
            this.RCRHOOOROHIHCOHIRHCICIROHRIHRI = n2;
            this.left = n3;
            this.HOHCCOHORHOHHRHRHRHRCORHCCIIII = n4;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "top;bottom;left;right", "top", "RCRHOOOROHIHCOHIRHCICIROHRIHRI", "left", "HOHCCOHORHOHHRHRHRHRCORHCCIIII"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "top;bottom;left;right", "top", "RCRHOOOROHIHCOHIRHCICIROHRIHRI", "left", "HOHCCOHORHOHHRHRHRHRCORHCCIIII"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "top;bottom;left;right", "top", "RCRHOOOROHIHCOHIRHCICIROHRIHRI", "left", "HOHCCOHORHOHHRHRHRHRCORHCCIIII"}, this, object);
        }

        public int OIOHCOOIRHROOCOICHCRCRICCOROHR() {
            return this.top;
        }

        public int OORIHHOCOOCHIRCCRCIORCCHOCOHOH() {
            return this.RCRHOOOROHIHCOHIRHCICIROHRIHRI;
        }

        public int HIHRCIHIIHHHCCHRRRIOROOCOORHRO() {
            return this.left;
        }

        public int OOOCOOCROHHOORHRORRRIHORCCIOHO() {
            return this.HOHCCOHORHOHHRHRHRHRCORHCCIIII;
        }
    }
}

