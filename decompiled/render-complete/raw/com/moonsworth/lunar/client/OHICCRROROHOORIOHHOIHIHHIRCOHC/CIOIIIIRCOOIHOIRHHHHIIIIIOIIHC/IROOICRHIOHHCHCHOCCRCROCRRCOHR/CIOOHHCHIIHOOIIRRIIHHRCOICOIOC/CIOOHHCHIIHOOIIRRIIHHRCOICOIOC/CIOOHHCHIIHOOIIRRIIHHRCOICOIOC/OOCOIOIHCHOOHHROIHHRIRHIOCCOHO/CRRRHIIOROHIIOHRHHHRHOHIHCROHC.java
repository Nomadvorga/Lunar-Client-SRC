/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.BiMap
 *  com.google.common.collect.ImmutableBiMap$Builder
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.google.common.collect.BiMap;
import com.google.common.collect.ImmutableBiMap;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import org.jetbrains.annotations.NotNull;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
extends ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    public static final BiMap<String, Integer> OIOIHCCHIHHOIRHOHIIORRHIOHIHCC = new ImmutableBiMap.Builder().put((Object)"white", (Object)15).put((Object)"orange", (Object)14).put((Object)"magenta", (Object)13).put((Object)"light_blue", (Object)12).put((Object)"yellow", (Object)11).put((Object)"lime", (Object)10).put((Object)"pink", (Object)9).put((Object)"gray", (Object)8).put((Object)"silver", (Object)7).put((Object)"cyan", (Object)6).put((Object)"purple", (Object)5).put((Object)"blue", (Object)4).put((Object)"brown", (Object)3).put((Object)"green", (Object)2).put((Object)"red", (Object)1).put((Object)"black", (Object)0).build();
    private final String RRHICHCOHRHOOOIRHRICIIOIOIORHH;
    private final boolean CCICHOHIRIHOROIHCRIHOOROHCCIHI;

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string, boolean bl) {
        super();
        this.RRHICHCOHRHOOOIRHRICIIOIOIORHH = string;
        this.CCICHOHIRIHOROIHCRIHOOROHCCIHI = bl;
    }

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string) {
        this(string, true);
    }

    @Override
    protected String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR) {
        return (String)OIOIHCCHIHHOIRHOHIIORRHIOHIHCC.inverse().getOrDefault((Object)(this.CCICHOHIRIHOROIHCRIHOOROHCCIHI ? 15 - n : n), (Object)"black");
    }

    @Override
    protected int COCHOCCOHCCRHCHRIRICOIRICCCOCI(String string) {
        int n = (Integer)OIOIHCCHIHHOIRHOHIIORRHIOHIHCC.getOrDefault((Object)string, (Object)15);
        return this.CCICHOHIRIHOROIHCRIHOOROHCCIHI ? 15 - n : n;
    }

    @Override
    protected String RIOOHIROCHRICIOCICROHIRORRCHCI() {
        return "white";
    }

    @Override
    @NotNull
    public String IRIIOOCCOIICIHORIOCRCOIIHHCHHI() {
        return this.RRHICHCOHRHOOOIRHRICIIOIOIORHH;
    }

    static {
    }
}

