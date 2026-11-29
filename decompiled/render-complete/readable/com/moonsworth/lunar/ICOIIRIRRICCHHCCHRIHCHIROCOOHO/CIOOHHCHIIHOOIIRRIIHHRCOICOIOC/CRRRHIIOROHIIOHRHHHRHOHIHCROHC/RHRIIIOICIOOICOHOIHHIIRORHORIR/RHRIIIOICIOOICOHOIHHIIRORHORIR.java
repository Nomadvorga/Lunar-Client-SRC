/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR;

import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class RHRIIIOICIOOICOHOIHHIIRORHORIR {
    public RHRIIIOICIOOICOHOIHHIIRORHORIR() {
        super();
    }

    public static boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Object object, Collection<String> collection, Collection<String> collection2) {
        if (collection == null && collection2 == null) {
            return false;
        }
        if (collection2 == null) {
            return collection.contains(object);
        }
        if (collection == null) {
            return !collection2.contains(object);
        }
        return !collection2.contains(object) || collection.contains(object);
    }

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC COCIOCRRHIIRIROIHICIROOIIHCHIR(Set<String> set, Set<String> set2) {
        if (set2 == null && (set == null || set.isEmpty())) {
            return null;
        }
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ROHRORIOICHORHHHCRCIIRRHCCCOIR(set, set2);
    }

    public static Set<String> HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(Set<String> set, Set<String> set2) {
        if (set == null) {
            return set2;
        }
        if (set2 == null) {
            return set;
        }
        HashSet<String> hashSet = new HashSet<String>();
        for (String string : set2) {
            if (!set.contains(string)) continue;
            hashSet.add(string);
        }
        return hashSet;
    }

    public static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements Serializable {
        private final static long RIOICRROROCCOHOHCHCCOHCRHOCOCO = 1L;
        private final Set<String> IOICCRIRIIIRHHCCCICHOICHHHORHH;
        private final Set<String> OHRHIRCCHHOIOIHOHIROHCCCHHHORI;

        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Set<String> set, Set<String> set2) {
            super();
            if (set == null) {
                set = Collections.emptySet();
            }
            this.IOICCRIRIIIRHHCCCICHOICHHHORHH = set;
            this.OHRHIRCCHHOIOIHOHIROHCCCHHHORI = set2;
        }

        public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ROHRORIOICHORHHHCRCIIRRHCCCOIR(Set<String> set, Set<String> set2) {
            return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(set, set2);
        }

        public boolean OOIRCCIIOCCHHRIICOOIIIOHIHCRIH(Object object) {
            return this.OHRHIRCCHHOIOIHOHIROHCCCHHHORI != null && !this.OHRHIRCCHHOIOIHOHIROHCCCHHHORI.contains(object) || this.IOICCRIRIIIRHHCCCICHOICHHHORHH.contains(object);
        }
    }
}

