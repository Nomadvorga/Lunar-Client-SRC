/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import java.util.Random;
import java.util.Set;
import java.util.function.BiPredicate;
import lombok.Generated;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private final String ICOCIIRIIHIIHRIROIHROHCIRRIOIR;

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Set<String> set, Random random) {
        set.add(this.ICOCIIRIIHIIHRIROIHROHCIRRIOIR);
    }

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HCIOOIHRICOCIRRCRCHICIHRHCHCHI(String string) {
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string);
    }

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, BiPredicate<Random, Set<String>> biPredicate) {
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, biPredicate);
    }

    @Generated
    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string) {
        super();
        this.ICOCIIRIIHIIHRIROIHROHCIRRIOIR = string;
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        private final BiPredicate<Random, Set<String>> OIHHRORCICHOHICCCCRRCROORRICOH;

        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, BiPredicate<Random, Set<String>> biPredicate) {
            super(string);
            this.OIHHRORCICHOHICCCCRRCROORRICOH = biPredicate;
        }

        @Override
        public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Set<String> set, Random random) {
            if (this.OIHHRORCICHOHICCCCRRCROORRICOH.test(random, set)) {
                super.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(set, random);
            }
        }
    }
}

