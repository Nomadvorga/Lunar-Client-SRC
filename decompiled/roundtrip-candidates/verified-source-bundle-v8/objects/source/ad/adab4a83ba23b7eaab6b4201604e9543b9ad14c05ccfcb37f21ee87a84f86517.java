/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.joml.Vector3i
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import java.util.HashMap;
import lombok.Generated;
import org.joml.Vector3i;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    private HashMap<String, HashMap<String, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>> CCICRCIIOORCIRCCRIRROCRRCOIRRR;

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(HashMap<String, HashMap<String, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>> hashMap) {
        super();
        this.CCICRCIIOORCIRCCRIRROCRRCOIRRR = hashMap;
    }

    @Generated
    public HashMap<String, HashMap<String, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>> RRIIRIRRROCHOOOICRIRRHHHIHORHC() {
        return this.CCICRCIIOORCIRCCRIRROCRRCOIRRR;
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        private Vector3i HCOHHHCIHCORHCORCOCOHCCORORCRR;
        private String message;

        public String getMessage() {
            return " Egg " + this.message + "!";
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Vector3i vector3i, String string) {
            super();
            this.HCOHHHCIHCORHCORCOCOHCCORORCRR = vector3i;
            this.message = string;
        }

        @Generated
        public Vector3i IICICRICHHOHORHIOCRIHOOCIHOOOH() {
            return this.HCOHHHCIHCORHCORCOCOHCCORORCRR;
        }
    }
}

