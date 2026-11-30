/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;

import lombok.Generated;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private boolean success;
    private int value;
    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ORRIHICICIIHROCIIOORHCHOHROCHR;

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OCRIIHHHOOIROIOIOIHIRHHOROHHHH() {
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HHICIIOCRCCICCIIRCIHCCCIOOOCIH().CRHOIHOICCCHCRHCCCOOCCRRIICCRC(false).OIROHRRICCCRCIIIIRHHIORCOHCIHH(-1).CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OBTAINER_FAILED).HIIICRIHIROIRHHRHIHRHICICRHOHI();
    }

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IIRIIIHHORRHCCIOCRHIRHHCOCCCCH(int n) {
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HHICIIOCRCCICCIIRCIHCCCIOOOCIH().CRHOIHOICCCHCRHCCCOOCCRRIICCRC(true).OIROHRRICCCRCIIIIRHHIORCOHCIHH(n).HIIICRIHIROIRHHRHIHRHICICRHOHI();
    }

    @Generated
    CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(boolean bl, int n, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        super();
        this.success = bl;
        this.value = n;
        this.ORRIHICICIIHROCIIOORHCHOHROCHR = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    @Generated
    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HHICIIOCRCCICCIIRCIHCCCIOOOCIH() {
        return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO();
    }

    @Generated
    public boolean isSuccess() {
        return this.success;
    }

    @Generated
    public int getValue() {
        return this.value;
    }

    @Generated
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IRRRIOIRCIOOROORCCRCHHIROCIHHH() {
        return this.ORRIHICICIIHROCIIOORHCHOHROCHR;
    }

    @Generated
    public void setValue(int n) {
        this.value = n;
    }

    @Generated
    public static class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
        @Generated
        private boolean success;
        @Generated
        private int value;
        @Generated
        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ORRIHICICIIHROCIIOORHCHOHROCHR;

        @Generated
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
            super();
        }

        @Generated
        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CRHOIHOICCCHCRHCCCOOCCRRIICCRC(boolean bl) {
            this.success = bl;
            return this;
        }

        @Generated
        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OIROHRRICCCRCIIIIRHHIORCOHCIHH(int n) {
            this.value = n;
            return this;
        }

        @Generated
        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
            this.ORRIHICICIIHROCIIOORHCHOHROCHR = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HIIICRIHIROIRHHRHIHRHICICRHOHI() {
            return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.success, this.value, this.ORRIHICICIIHROCIIOORHCHOHROCHR);
        }

        @Generated
        public String toString() {
            return "ItemValueResponse.ItemValueResponseBuilder(success=" + this.success + ", value=" + this.value + ", failureReason=" + String.valueOf((Object)this.ORRIHICICIIHROCIIOORHCHOHROCHR) + ")";
        }
    }

    public static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        NO_OBTAINER,
        OBTAINER_FAILED;


        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        }

        public String getDebugString() {
            return switch (this) {
                default -> throw new IncompatibleClassChangeError();
                case NO_OBTAINER -> "(can't recognize item)";
                case OBTAINER_FAILED -> "(item parsing failed)";
            };
        }

        static {
        }
    }
}

