/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2IntMap
 *  it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap
 */
package com.moonsworth.lunar.client.HHIICHROIRHHCIRCIIOCOOHICCRIOC;

import com.eliotlash.molang.ast.Assignable;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;

public class HCOOHOOCIIIHOICIOCHCOCCOIIIIIH {
    private final Object2IntMap<Assignable> RCHCCCCHRCRIHHRRIRCIIRCCROCROI = new Object2IntOpenHashMap();
    private int COHCRHHOOOOHHRRRROIHIHCHCCHOCI = 2;

    public HCOOHOOCIIIHOICIOCHCOCCOIIIIIH() {
        super();
    }

    public int CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Assignable assignable, boolean bl) {
        if (this.RCHCCCCHRCRIHHRRIRCIIRCCROCROI.containsKey((Object)assignable)) {
            return this.RCHCCCCHRCRIHHRRIRCIIRCCROCROI.getInt((Object)assignable);
        }
        this.RCHCCCCHRCRIHHRRIRCIIRCCROCROI.put((Object)assignable, this.COHCRHHOOOOHHRRRROIHIHCHCCHOCI);
        int n = this.COHCRHHOOOOHHRRRROIHIHCHCCHOCI;
        this.COHCRHHOOOOHHRRRROIHIHCHCCHOCI += bl ? 2 : 1;
        return n;
    }

    public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Assignable assignable) {
        return this.RCHCCCCHRCRIHHRRIRCIIRCCROCROI.containsKey((Object)assignable);
    }

    public int CICIRHROROIOOORRHHRCHCIRHIOIRR() {
        return this.COHCRHHOOOOHHRRRROIHIHCHCCHOCI++;
    }

    public String toString() {
        return "VariablesMap{assignableMap=" + String.valueOf(this.RCHCCCCHRCRIHHRRIRCIIRCCROCROI) + ", nextVarId=" + this.COHCRHHOOOOHHRRRROIHIHCHCCHOCI + "}";
    }
}

