/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 *  lombok.Generated
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCICIOHOOIIHHHIRCHORHIIHOHRIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import lombok.Generated;

public interface OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    public byte bridge$getX();

    public byte bridge$getY();

    public byte bridge$getRot();

    public void bridge$setX(byte var1);

    public void bridge$setY(byte var1);

    public void bridge$setRot(byte var1);

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=1)
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$getDecorationType();

    public static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        GREEN(1),
        BLUE(3);

        final private int legacyId;

        public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC fromLegacyId(int n) {
            for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.values()) {
                if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.legacyId != n) continue;
                return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
            }
            return null;
        }

        @Generated
        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n2) {
            this.legacyId = n2;
        }

        static {
        }
    }
}

