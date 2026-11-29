/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.google.gson.annotations.SerializedName;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Map;

public final class HRIIORRRCCIIHRRIOHOHHIHROCIOHI
extends Record {
    @SerializedName(value="coins")
    final private int OIOCHORIOOOHIIIIRHOHHRRRIROIRH;
    @SerializedName(value="barbarian")
    final private Map<String, Integer> HCHHCCIHIOCRRHOHHCICCOCRIIIRHI;
    @SerializedName(value="mage")
    final private Map<String, Integer> OROIRHRCIIHROIIIIOIOIRHCOOHHHR;
    @SerializedName(value="common")
    final private Map<String, Integer> HOCICIRHROHIRHCHRRCROCHRHIHROO;

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI(int n, Map<String, Integer> map, Map<String, Integer> map2, Map<String, Integer> map3) {
        super();
        this.OIOCHORIOOOHIIIIRHOHHRRRIROIRH = n;
        this.HCHHCCIHIOCRRHOHHCICCOCRIIIRHI = map;
        this.OROIRHRCIIHROIIIIOIOIRHCOOHHHR = map2;
        this.HOCICIRHROHIRHCHRRCROCHRHIHROO = map3;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{HRIIORRRCCIIHRRIOHOHHIHROCIOHI.class, "coins;barbarian;mage;common", "OIOCHORIOOOHIIIIRHOHHRRRIROIRH", "HCHHCCIHIOCRRHOHHCICCOCRIIIRHI", "OROIRHRCIIHROIIIIOIOIRHCOOHHHR", "HOCICIRHROHIRHCHRRCROCHRHIHROO"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{HRIIORRRCCIIHRRIOHOHHIHROCIOHI.class, "coins;barbarian;mage;common", "OIOCHORIOOOHIIIIRHOHHRRRIROIRH", "HCHHCCIHIOCRRHOHHCICCOCRIIIRHI", "OROIRHRCIIHROIIIIOIOIRHCOOHHHR", "HOCICIRHROHIRHCHRRCROCHRHIHROO"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{HRIIORRRCCIIHRRIOHOHHIHROCIOHI.class, "coins;barbarian;mage;common", "OIOCHORIOOOHIIIIRHOHHRRRIROIRH", "HCHHCCIHIOCRRHOHHCICCOCRIIIRHI", "OROIRHRCIIHROIIIIOIOIRHCOOHHHR", "HOCICIRHROHIRHCHRRCROCHRHIHROO"}, this, object);
    }

    @SerializedName(value="coins")
    public int CHHOCRCCICRIOOCHOOHROROCRICIOI() {
        return this.OIOCHORIOOOHIIIIRHOHHRRRIROIRH;
    }

    @SerializedName(value="barbarian")
    public Map<String, Integer> RIICCHOHHIORIRIICROCIIIIIICRII() {
        return this.HCHHCCIHIOCRRHOHHCICCOCRIIIRHI;
    }

    @SerializedName(value="mage")
    public Map<String, Integer> HHROHOHRRCOOHRHHICROCCCOICOOIR() {
        return this.OROIRHRCIIHROIIIIOIOIRHCOOHHHR;
    }

    @SerializedName(value="common")
    public Map<String, Integer> HIIHRCRCIICOCHCCOCHCCCHRIHCCII() {
        return this.HOCICIRHROHIRHCHRRCROCHRHIHROO;
    }
}

