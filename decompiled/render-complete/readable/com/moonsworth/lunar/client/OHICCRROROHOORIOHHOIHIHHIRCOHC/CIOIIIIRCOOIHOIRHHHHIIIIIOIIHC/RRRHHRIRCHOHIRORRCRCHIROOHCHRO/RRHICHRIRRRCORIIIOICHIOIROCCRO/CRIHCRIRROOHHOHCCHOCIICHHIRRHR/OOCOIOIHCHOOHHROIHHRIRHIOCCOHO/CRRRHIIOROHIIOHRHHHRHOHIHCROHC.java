/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.google.gson.annotations.SerializedName;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Map;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

public final class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
extends Record {
    @SerializedName(value="name")
    final private String OCRCOHRIIOCCIHIHRCCICOCHIHCCRC;
    @SerializedName(value="displayName")
    final private String OOIOCOIRIRROOHRRCCRCHRCOHICIIR;
    @SerializedName(value="maxLevel")
    final private int OCHRRRRRROCHHOCHORRCCHIORCOHIH;
    @SerializedName(value="hypermaxLevel")
    final private int HRIHRHCICCHHCICRIHIHHOOCCIIOHC;
    @SerializedName(value="abbreviation")
    final private String HHIHROROIOIROOHHCRCHCICOCHCIHC;
    static final public Pattern HOCIOCIHHHRORHCOOIRRCHROCICIHO = Pattern.compile("(?<enchantName>[[a-zA-Z-] ]+) ([0-9IVXLCDM]+)(?:,|$)");

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string, String string2, int n, int n2, String string3) {
        super();
        this.OCRCOHRIIOCCIHIHRCCICOCHIHCCRC = string;
        this.OOIOCOIRIRROOHRRCCRCHRCOHICIIR = string2;
        this.OCHRRRRRROCHHOCHORRCCHIORCOHIH = n;
        this.HRIHRHCICCHHCICRIHIHHOOCCIIOHC = n2;
        this.HHIHROROIOIROOHHCRCHCICOCHCIHC = string3;
    }

    @Nullable
    public static CRRRHIIOROHIIOHRHHHRHOHIHCROHC RRRRHIHHRICROIRHCIHOICOIHIHHCO(String string) {
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().ICHCRCHCRHOOCIHOHCHIHCHICCCOOC().CCCCRRICOCOCIIORRCOORCRIRRRCRC();
        Map<String, CRRRHIIOROHIIOHRHHHRHOHIHCROHC> map = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IRHOHIHORROCRCIHOOOROCRROCCOIH();
        if (map == null) {
            return null;
        }
        return map.get(string);
    }

    public boolean ROHROCCCRRHICIORCHRHRCHORRHHIO() {
        return this.OCRCOHRIIOCCIHIHRCCICOCHIHCCRC.startsWith("ULTIMATE_");
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "name;displayName;maxLevel;hypermaxLevel;abbreviation", "OCRCOHRIIOCCIHIHRCCICOCHIHCCRC", "OOIOCOIRIRROOHRRCCRCHRCOHICIIR", "OCHRRRRRROCHHOCHORRCCHIORCOHIH", "HRIHRHCICCHHCICRIHIHHOOCCIIOHC", "HHIHROROIOIROOHHCRCHCICOCHCIHC"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "name;displayName;maxLevel;hypermaxLevel;abbreviation", "OCRCOHRIIOCCIHIHRCCICOCHIHCCRC", "OOIOCOIRIRROOHRRCCRCHRCOHICIIR", "OCHRRRRRROCHHOCHORRCCHIORCOHIH", "HRIHRHCICCHHCICRIHIHHOOCCIIOHC", "HHIHROROIOIROOHHCRCHCICOCHCIHC"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "name;displayName;maxLevel;hypermaxLevel;abbreviation", "OCRCOHRIIOCCIHIHRCCICOCHIHCCRC", "OOIOCOIRIRROOHRRCCRCHRCOHICIIR", "OCHRRRRRROCHHOCHORRCCHIORCOHIH", "HRIHRHCICCHHCICRIHIHHOOCCIIOHC", "HHIHROROIOIROOHHCRCHCICOCHCIHC"}, this, object);
    }

    @SerializedName(value="name")
    public String name() {
        return this.OCRCOHRIIOCCIHIHRCCICOCHIHCCRC;
    }

    @SerializedName(value="displayName")
    public String displayName() {
        return this.OOIOCOIRIRROOHRRCCRCHRCOHICIIR;
    }

    @SerializedName(value="maxLevel")
    public int RRCHIRORIICOOHRIROHOHIIHRCROCR() {
        return this.OCHRRRRRROCHHOCHORRCCHIORCOHIH;
    }

    @SerializedName(value="hypermaxLevel")
    public int COHOROHCROROHRIOCOCRRIIIHOCCOI() {
        return this.HRIHRHCICCHHCICRIHIHHOOCCIIOHC;
    }

    @SerializedName(value="abbreviation")
    public String CHHHHIIIRRICRHICIHRRHOOCIHCRRR() {
        return this.HHIHROROIOIROOHHCRCHCICOCHCIHC;
    }

    static {
    }
}

