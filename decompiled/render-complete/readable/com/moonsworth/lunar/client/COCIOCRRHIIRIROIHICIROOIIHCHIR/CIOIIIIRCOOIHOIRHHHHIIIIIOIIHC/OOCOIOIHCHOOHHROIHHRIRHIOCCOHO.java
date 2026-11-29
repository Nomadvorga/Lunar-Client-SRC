/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap
 */
package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
extends Object2ObjectOpenHashMap<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> {
    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ICCCHOOIIHOIICCIICCRCCICCRCHRR = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(null, 0, false);

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    public com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, int n, boolean bl) {
        this.ICCCHOOIIHOIICCIICCRCCICCRCHRR.string = string;
        this.ICCCHOOIIHOIICCIICCRCCICCRCHRR.color = n;
        this.ICCCHOOIIHOIICCIICCRCCICCRCHRR.shadow = bl;
        return (com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)this.get(this.ICCCHOOIIHOIICCIICCRCCICCRCHRR);
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        private String string;
        private int color;
        private boolean shadow;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, int n, boolean bl) {
            super();
            this.string = string;
            this.color = n;
            this.shadow = bl;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object == null || this.getClass() != object.getClass()) {
                return false;
            }
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)object;
            return this.color == cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.color && this.shadow == cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.shadow && this.string.equals(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.string);
        }

        public int hashCode() {
            int n = this.string.hashCode();
            n = 31 * n + this.color;
            n = 31 * n + (this.shadow ? 1 : 0);
            return n;
        }
    }
}

