/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 *  it.unimi.dsi.fastutil.ints.IntList
 *  lombok.Generated
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import it.unimi.dsi.fastutil.ints.IntList;
import lombok.Generated;

public interface OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    default public void bridge$setupBufferState() {
        throw new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC();
    }

    default public IntList bridge$getTexture0Elements() {
        throw new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC();
    }

    default public int bridge$getVertexSize() {
        throw new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC();
    }

    default public int RRCORHCRIHIHRIHCHOROHRCIIRHCOR() {
        return this.bridge$getVertexSize() / 4;
    }

    public static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        BYTE(1),
        SHORT(2),
        INT(4);

        final private int bytes;

        public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC least(int n) {
            if ((n & 0xFFFF0000) != 0) {
                return INT;
            }
            return com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getMinecraftVersion().CCIHRCIHIIRIRCCRORROORHRRRICCC(com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICIIRCRHICHIOCIRHCRIOOHRCRHHRR) ? SHORT : ((n & 0xFF00) != 0 ? SHORT : BYTE);
        }

        @Generated
        public int getBytes() {
            return this.bytes;
        }

        @Generated
        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n2) {
            this.bytes = n2;
        }

        static {
        }
    }
}

