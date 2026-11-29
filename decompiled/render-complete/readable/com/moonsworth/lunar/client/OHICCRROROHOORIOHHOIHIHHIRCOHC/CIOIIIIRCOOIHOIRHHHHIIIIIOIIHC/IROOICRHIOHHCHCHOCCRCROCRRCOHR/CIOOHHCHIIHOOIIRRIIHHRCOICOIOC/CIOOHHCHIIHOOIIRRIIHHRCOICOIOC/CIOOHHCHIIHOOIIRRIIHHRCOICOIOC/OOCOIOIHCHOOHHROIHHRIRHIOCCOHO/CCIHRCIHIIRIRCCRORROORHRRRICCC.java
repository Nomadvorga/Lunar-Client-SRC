/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.BiMap
 *  com.google.common.collect.ImmutableBiMap$Builder
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.google.common.collect.BiMap;
import com.google.common.collect.ImmutableBiMap;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import lombok.Generated;
import org.jetbrains.annotations.NotNull;

public class CCIHRCIHIIRIRCCRORROORHRRRICCC
extends ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    static final public BiMap<String, Integer> CRHICIIHHRIIICCHOOHRCCHIIRRROR = new ImmutableBiMap.Builder().put((Object)"oak", (Object)0).put((Object)"spruce", (Object)1).put((Object)"birch", (Object)2).put((Object)"jungle", (Object)3).put((Object)"acacia", (Object)4).put((Object)"dark_oak", (Object)5).build();
    final private String CHIHICCRIOORRIICOCIIOIHCIRCIOI;

    @Override
    protected String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR) {
        return (String)CRHICIIHHRIIICCHOOHRCCHIIRRROR.inverse().getOrDefault((Object)n, (Object)"oak");
    }

    @Override
    protected int COCHOCCOHCCRHCHRIRICOIRICCCOCI(String string) {
        return (Integer)CRHICIIHHRIIICCHOOHRCCHIIRRROR.getOrDefault((Object)string, (Object)0);
    }

    @Override
    protected String RIOOHIROCHRICIOCICROHIRORRCHCI() {
        return "oak";
    }

    @Override
    @NotNull
    public String IRIIOOCCOIICIHORIOCRCOIIHHCHHI() {
        return this.CHIHICCRIOORRIICOCIIOIHCIRCIOI;
    }

    @Generated
    public CCIHRCIHIIRIRCCRORROORHRRRICCC(String string) {
        super();
        this.CHIHICCRIOORRIICOCIIOIHCIRCIOI = string;
    }

    static {
    }
}

