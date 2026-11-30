/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;

import com.google.common.collect.ImmutableList;
import com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import net.kyori.adventure.text.Component;

public final class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
extends Record {
    private final List<Component> CCHHCCIHOIRHRCOCOOIOORROOOCOIO;
    private final List<String> COCCOHCOOCRRHROORHRICHCOROHCCR;
    private static final Pattern RROICHROCIHCHRCHHCCCIHHRIRRHOI = Pattern.compile("^ [^ ].+");

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(List<Component> list, List<String> list2) {
        super();
        this.CCHHCCIHOIRHRCOCOOIOORROOOCOIO = list;
        this.COCCOHCOOCRRHROORHRICHCOROHCCR = list2;
    }

    public static CRRRHIIOROHIIOHRHHHRHOHIHCROHC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR, int n) {
        ImmutableList<Component> immutableList = cRIHCRIRROOHHOHCCHOCIICHHIRRHR.RICHHOIORHIRIHRIHCHRRRCOOORCCH();
        ImmutableList<String> immutableList2 = cRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOIRIHHIIRIORICCCIHIIOCHCHORHR();
        ArrayList<Component> arrayList = new ArrayList<Component>();
        ArrayList<String> arrayList2 = new ArrayList<String>();
        arrayList.add((Component)immutableList.get(n));
        arrayList2.add((String)immutableList2.get(n));
        for (int i = n + 1; i < immutableList2.size() && i < immutableList.size(); ++i) {
            Component component = (Component)immutableList.get(i);
            String string = (String)immutableList2.get(i);
            if (string.equals("               Info")) continue;
            if (!RROICHROCIHCHRCHHCCCIHHRIRRHOI.matcher(string).matches()) break;
            arrayList.add(component);
            arrayList2.add(string);
        }
        return new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(arrayList, arrayList2);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "lines;linesCleaned", "CCHHCCIHOIRHRCOCOOIOORROOOCOIO", "COCCOHCOOCRRHROORHRICHCOROHCCR"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "lines;linesCleaned", "CCHHCCIHOIRHRCOCOOIOORROOOCOIO", "COCCOHCOOCRRHROORHRICHCOROHCCR"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "lines;linesCleaned", "CCHHCCIHOIRHRCOCOOIOORROOOCOIO", "COCCOHCOOCRRHROORHRICHCOROHCCR"}, this, object);
    }

    public List<Component> HOHIHRCHOHIHRICRRIOHOIOIHCHIRO() {
        return this.CCHHCCIHOIRHRCOCOOIOORROOOCOIO;
    }

    public List<String> CROOIRCIRIHCRHCRCORHORCIHIHRIO() {
        return this.COCCOHCOOCRRHROORHRICHCOROHCCR;
    }

    static {
    }
}

