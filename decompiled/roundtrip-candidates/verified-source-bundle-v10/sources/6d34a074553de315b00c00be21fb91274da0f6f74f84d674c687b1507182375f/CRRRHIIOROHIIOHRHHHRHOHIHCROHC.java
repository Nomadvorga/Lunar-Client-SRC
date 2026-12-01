/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.Pair
 */
package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import it.unimi.dsi.fastutil.Pair;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public interface CRRRHIIOROHIIOHRHHHRHOHIHCROHC<IN extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<IN>, OUT extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<?>, Child> {
    default public Map<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>, OUT> CCIHRCIHIIRIRCCRORROORHRRRICCC(Map<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>, IN> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>, IN> entry : map.entrySet()) {
            ((Map<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>, OUT>)linkedHashMap).put(entry.getKey(), this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((IN)entry.getValue()));
        }
        return linkedHashMap;
    }

    public OUT OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(IN var1);

    public Child CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(IN var1);

    public Pair<Map<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>, IN>, Collection<IN>> HHIICHROIRHHCIRCIIOCOOHICCRIOC(Map<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>, IN> var1);

    default public List<Child> CRRRHIIOROHIIOHRHHHRHOHIHCROHC(IN IN) {
        LinkedList<Child> linkedList = new LinkedList<Child>();
        for (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO : IN.getChildren()) {
            ((List<Child>)linkedList).add(this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((IN)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO));
        }
        return linkedList;
    }
}

