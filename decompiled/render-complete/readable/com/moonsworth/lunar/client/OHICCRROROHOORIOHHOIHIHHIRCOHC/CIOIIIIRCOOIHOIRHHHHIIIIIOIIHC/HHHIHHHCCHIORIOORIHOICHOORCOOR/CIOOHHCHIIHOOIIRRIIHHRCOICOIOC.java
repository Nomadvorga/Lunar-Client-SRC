/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.Int2BooleanMap
 *  it.unimi.dsi.fastutil.objects.Object2ObjectMap
 *  it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HHHIHHHCCHIORIOORIHOICHOORCOOR;

import it.unimi.dsi.fastutil.ints.Int2BooleanMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import lombok.Generated;

class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    final private Object2ObjectMap<String, List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>> OHHIRHIIICRRICIRRCCOICHOOOIRHO = new Object2ObjectOpenHashMap();

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        super();
        this.OHHIRHIIICRRICIRRCCOICHOOOIRHO.putAll(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHHIRHIIICRRICIRRCCOICHOOOIRHO);
    }

    public Set<String> keySet() {
        return this.OHHIRHIIICRRICIRRCCOICHOOOIRHO.keySet();
    }

    public int CROICRIRIOIHIHOORRCIRCIRORORCH(String string) {
        List list = (List)this.OHHIRHIIICRRICIRRCCOICHOOOIRHO.get((Object)string);
        if (list == null) {
            return 0;
        }
        int n = 0;
        for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : list) {
            n += cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCROCOOIHIIIORHRCIOCHRRHORCHOH;
        }
        return n;
    }

    public int CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, Int2BooleanMap int2BooleanMap) {
        List list = (List)this.OHHIRHIIICRRICIRRCCOICHOOOIRHO.get((Object)string);
        if (list == null) {
            return 0;
        }
        int n = 0;
        for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : list) {
            if (int2BooleanMap.get(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OIICRRICOICRIOOHICRCRICOOIHIOC)) continue;
            n += cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCROCOOIHIIIORHRCIOCHRRHORCHOH;
        }
        return n;
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, int n, int n2) {
        ((List)this.OHHIRHIIICRRICIRRCCOICHOOOIRHO.computeIfAbsent((Object)string, object -> new ArrayList())).add(new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(n, n2));
    }

    public void remove(String string) {
        this.OHHIRHIIICRRICIRRCCOICHOOOIRHO.remove((Object)string);
    }

    @Generated
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    private static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends Record {
        final private int OIICRRICOICRIOOHICRCRICOOIHIOC;
        final private int OCROCOOIHIIIORHRCIOCHRRHORCHOH;

        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, int n2) {
            super();
            this.OIICRRICOICRIOOHICRCRICOOIHIOC = n;
            this.OCROCOOIHIIIORHRCIOCHRRHORCHOH = n2;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "slotId;count", "OIICRRICOICRIOOHICRCRICOOIHIOC", "OCROCOOIHIIIORHRCIOCHRRHORCHOH"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "slotId;count", "OIICRRICOICRIOOHICRCRICOOIHIOC", "OCROCOOIHIIIORHRCIOCHRRHORCHOH"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "slotId;count", "OIICRRICOICRIOOHICRCRICOOIHIOC", "OCROCOOIHIIIORHRCIOCHRRHORCHOH"}, this, object);
        }

        public int OIRRCOCCHRRRIRHCIIHCCHRHIIIOCI() {
            return this.OIICRRICOICRIOOHICRCRICOOIHIOC;
        }

        public int count() {
            return this.OCROCOOIHIIIORHRCIOCHRRHORCHOH;
        }
    }
}

