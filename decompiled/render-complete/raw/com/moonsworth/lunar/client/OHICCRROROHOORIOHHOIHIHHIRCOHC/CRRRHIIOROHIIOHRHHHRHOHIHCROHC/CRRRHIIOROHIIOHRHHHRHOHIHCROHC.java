/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH;
import com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Predicate;
import lombok.Generated;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
implements CRIHCRIRROOHHOHCCHOCIICHHIRRHR,
HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
    @Nullable
    private final Predicate<String> CHIHOCOOOCRHRCCIRCROCOCHCROCOR;
    private final List<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC> OIRIIIIOHOIROIRICIHRIRCCHCIRHI = new ArrayList<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC>();
    private JsonObject CHRRRRCHCHHRRHOHOCCICHOCHCCIOC = null;

    @Override
    public Map<com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, List<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC>> ORHOOHOOHHHRRCCCCIOROCROCIHHOO() {
        HashMap<com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, List<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC>> hashMap = new HashMap<com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, List<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC>>();
        for (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC : this.OIRIIIIOHOIROIRICIHRIRCCHCIRHI) {
            if (!cRRRHIIOROHIIOHRHHHRHOHIHCROHC.RCORHCHCCORHIOICHIHCOOHHHOOHHH(CRHICOOOCRHRIIHHOHHCRHICHIHROC.RRROIOIHRHCRIHCIIORIOHIRRHRRCI)) continue;
            Set<com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> set = Objects.requireNonNull(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(CRHICOOOCRHRIIHHOHHCRHICHIHROC.RRROIOIHRHCRIHCIIORIOHIRRHRRCI)).HIIHCIRCRCCIIIOOCICIICRCRCRCCR();
            for (com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : set) {
                if (!hashMap.containsKey((Object)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC)) {
                    hashMap.put(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, new ArrayList());
                }
                ((List)hashMap.get((Object)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC)).add(cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
            }
        }
        return hashMap;
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC2, List<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC> list) {
        IHRRIHORRHOCOIOROOCIHROHHCOIRH iHRRIHORRHOCOIOROOCIHROHHCOIRH = (IHRRIHORRHOCOIOROOCIHROHHCOIRH)cRRRHIIOROHIIOHRHHHRHOHIHCROHC2.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(CRHICOOOCRHRIIHHOHHCRHICHIHROC.HOORORIIHHIHOORRCIICCCOCOOCRRI);
        if (iHRRIHORRHOCOIOROOCIHROHHCOIRH == null || iHRRIHORRHOCOIOROOCIHROHHCOIRH.HROCROHICCOCHIHORIHROHIRCORHCC()) {
            this.OIRIIIIOHOIROIRICIHRIRCCHCIRHI.clear();
            list.forEach(cRRRHIIOROHIIOHRHHHRHOHIHCROHC -> this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC)cRRRHIIOROHIIOHRHHHRHOHIHCROHC, false));
        }
    }

    @Override
    public boolean HRIIORRRCCIIHRRIOHOHHIHROCIOHI(@NotNull com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        return this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(cRRRHIIOROHIIOHRHHHRHOHIHCROHC, true);
    }

    private boolean CRRRHIIOROHIIOHRHHHRHOHIHCROHC(@NotNull com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC, boolean bl) {
        IHRRIHORRHOCOIOROOCIHROHHCOIRH iHRRIHORRHOCOIOROOCIHROHHCOIRH = (IHRRIHORRHOCOIOROOCIHROHHCOIRH)cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(CRHICOOOCRHRIIHHOHHCRHICHIHROC.HOORORIIHHIHOORRCIICCCOCOOCRRI);
        if (iHRRIHORRHOCOIOROOCIHROHHCOIRH == null || iHRRIHORRHOCOIOROOCIHROHHCOIRH.HROCROHICCOCHIHORIHROHIRCORHCC()) {
            this.OIRIIIIOHOIROIRICIHRIRCCHCIRHI.add(cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
            cRRRHIIOROHIIOHRHHHRHOHIHCROHC.IIHCOCOHCHCHRHIROHOOORIROOORRH();
            if (bl) {
                CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIOHIIRHHRHHCRORHHIIIICCRRICC(cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
            }
            return true;
        }
        return false;
    }

    @Override
    public void OOOIOHCCCRHHIIRHHIORRIOIRORICO(@NotNull com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        this.OIRIIIIOHOIROIRICIHRIRCCHCIRHI.remove(cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
    }

    @Override
    public void load(JsonObject jsonObject) {
        int n = jsonObject.has("version") ? jsonObject.get("version").getAsInt() : 0;
        HashSet<String> hashSet = this.CHIHOCOOOCRHRCCIRCROCOCHCROCOR == null ? null : new HashSet<String>();
        this.CHRRRRCHCHHRRHOHOCCICHOCHCCIOC = null;
        for (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC object : this.getChildren()) {
            try {
                String exception = object.getId();
                if (hashSet != null) {
                    hashSet.add(exception);
                }
                JsonObject jsonObject2 = jsonObject.has(exception) && !jsonObject.get(exception).isJsonNull() ? jsonObject.getAsJsonObject(exception) : new JsonObject();
                jsonObject2.addProperty("version", n);
                object.load(jsonObject2);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        if (this.CHIHOCOOOCRHRCCIRCROCOCHCROCOR != null && hashSet != null) {
            JsonObject jsonObject3 = new JsonObject();
            for (String exception : jsonObject.keySet()) {
                if (!this.CHIHOCOOOCRHRCCIRCROCOCHCROCOR.test(exception) || hashSet.contains(exception)) continue;
                jsonObject3.add(exception, jsonObject.get(exception));
            }
            if (!jsonObject3.isEmpty()) {
                this.CHRRRRCHCHHRRHOHOCCICHOCHCCIOC = jsonObject3;
            }
        }
    }

    @Override
    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject jsonObject) {
        for (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC object : this.getChildren()) {
            try {
                JsonObject jsonObject2 = new JsonObject();
                object.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject2);
                if (jsonObject2.entrySet().isEmpty()) continue;
                jsonObject.add(object.getId(), jsonObject2);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        if (this.CHRRRRCHCHHRRHOHOCCICHOCHCCIOC != null) {
            for (Map.Entry entry : this.CHRRRRCHCHHRRHOHOCCICHOCHCCIOC.entrySet()) {
                jsonObject.add((String)entry.getKey(), (JsonElement)entry.getValue());
            }
        }
    }

    @Override
    public int priority() {
        return 1500;
    }

    @Generated
    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(@Nullable Predicate<String> predicate) {
        super();
        this.CHIHOCOOOCRHRCCIRCROCOCHCROCOR = predicate;
    }

    @Override
    @Generated
    public List<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC> getChildren() {
        return this.OIRIIIIOHOIROIRICIHRIRCCHCIRHI;
    }
}

