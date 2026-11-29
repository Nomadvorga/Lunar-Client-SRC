/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCOICIHIROCHHIHOICCIIOOIRHOHII.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCOICIHIROCHHIHOICCIIOOIRHOHII.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCOICIHIROCHHIHOICCIIOOIRHOHII.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import javax.annotation.Nullable;
import lombok.Generated;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    static private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC IRCRRCROORICCORRHCIICOCROIIHCO;
    final private List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> RRIIRHOCCHIRHRROCIORRCRICCRCOO = new ArrayList<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
    final private Map<String, String> COHCHCCOIIHRCRCIRIROOCICRHCIHO = new HashMap<String, String>();
    final private Map<String, Integer> HORHRHCRIROCCCOCCCHHOCRHOHRHIH = new HashMap<String, Integer>();
    final private Map<String, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> CICIHHIIHCRIOOCHRCIHCICOIOIIOH = new HashMap<String, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
    private String HCHCICRIRRCRHORRRRRCCHRCIOIOCC;
    private String RHRRHICHRCCHIHHOCIHICCRRIIHIHO;
    private String HHIOHHOROHCHCOOHRCHCOIIOHIHCOR;
    private String RRRCRRROIOIHORIRICHHROOCOIORIR;
    private boolean loaded = false;

    private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
        super();
    }

    @Nullable
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC COCHOIOHROHIRCRHOIIOCRHCIOIRIC(String string) {
        return this.CICIHHIIHCRIOOCHRCIHCICOIOIIOH.get(string.toLowerCase(Locale.ROOT));
    }

    @Nullable
    public String HOIORRRIRICOCOOCOCICCCCOIHCROI(String string) {
        return this.COHCHCCOIIHRCRCIRIROOCICRHCIHO.get(string.toLowerCase(Locale.ROOT));
    }

    public int CIRCIROCRIIRIHCHHCICHCIIIOCROH(String string) {
        return this.HORHRHCRIROCCCOCCCHHOCRHOHRHIH.getOrDefault(string.toLowerCase(Locale.ROOT), 0xFFFFFF);
    }

    @Nullable
    public String OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
        int n = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.tier();
        int n2 = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HHCOOOCHRHRCOIHCCIOCOCHIIOCIHO();
        Optional<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> optional = this.CICIHHIIHCRIOOCHRCIHCICOIOIIOH.values().stream().filter(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHRIOORHIHRIOORRRCRCICCCRRICOR == n && cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HOCCHHOIOIOOOIOIRORICCHOHIHIOR == n2).findFirst();
        return optional.map(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHIOIIORIHHOHRHHORCCCOHCOCIRRI).orElse(null);
    }

    @Override
    protected void CCIHRCIHIIRIRCCRORROORHRRRICCC(JsonObject jsonObject) {
        if (!jsonObject.has("tiertests")) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"No TierTests entry in tier tagger data!", new Object[0]);
            return;
        }
        this.HCHCICRIRRCRHORRRRRCCHRCIOIOCC = this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("apiUrl", jsonObject = jsonObject.getAsJsonObject("tiertests"));
        if (this.HCHCICRIRRCRHORRRRRCCHRCIOIOCC == null || (this.RHRRHICHRCCHIHHOCIHICCRRIIHIHO = this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("gamemodesEndpointLegacy", jsonObject)) == null || (this.HHIOHHOROHCHCOOHRCHCOIIOHIHCOR = this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("gamemodesEndpointModern", jsonObject)) == null || (this.RRRCRRROIOIHORIRICHHROOCOIORIR = this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("tierEndpoint", jsonObject)) == null) {
            return;
        }
        this.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(jsonObject);
        this.ORRHOCCIOCCOHRHRRCRHRCROROCIOI(jsonObject);
        this.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(jsonObject);
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((Object)"[TierTests] Loaded %s fallback modes, %s icons, %s colors, and %s tier format data", this.RRIIRHOCCHIRHRROCIORRCRICCRCOO.size(), this.COHCHCCOIIHRCRCIRIROOCICRHCIHO.size(), this.HORHRHCRIROCCCOCCCHHOCRHOHRHIH.size(), this.CICIHHIIHCRIOOCHRCIHCICOIOIIOH.size());
        this.loaded = true;
    }

    private String CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(String string, JsonObject jsonObject) {
        if (!jsonObject.has(string) || !jsonObject.get(string).isJsonPrimitive()) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((Object)("!! [TierTests] No " + string + " in tier tagger data !!"), new Object[0]);
            return null;
        }
        Object object = jsonObject.get(string).getAsString();
        if (((String)object).startsWith("/")) {
            object = ((String)object).substring(1);
        }
        if (!((String)object).endsWith("/")) {
            object = (String)object + "/";
        }
        return object;
    }

    private void IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(JsonObject jsonObject) {
        if (!jsonObject.has("gameModeData")) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"No game mode data for TierTests", new Object[0]);
            return;
        }
        jsonObject = jsonObject.getAsJsonObject("gameModeData");
        for (String string : jsonObject.keySet()) {
            JsonObject jsonObject2 = jsonObject.getAsJsonObject(string);
            String string2 = this.HHIICHROIRHHCIRCIIOCOOHICCRIOC(jsonObject2);
            Integer n = this.HRCICCIHHCRCROOIHHCIIHRHOIHOOI(jsonObject2);
            if (string2 != null) {
                this.COHCHCCOIIHRCRCIRIROOCICRHCIHO.put(string.toLowerCase(Locale.ROOT), string2);
            } else {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"Missing icon for %s for TierTests", string);
            }
            if (n != null) {
                this.HORHRHCRIROCCCOCCCHHOCRHOHRHIH.put(string.toLowerCase(Locale.ROOT), n);
                continue;
            }
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"Missing color for %s for TierTests", string);
        }
    }

    private void ORRHOCCIOCCOHRHRRCRHRCROROCIOI(JsonObject jsonObject) {
        if (!jsonObject.has("mcTiersFormat")) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"No tier format data for TierTests", new Object[0]);
            return;
        }
        jsonObject = jsonObject.getAsJsonObject("mcTiersFormat");
        for (String string : jsonObject.keySet()) {
            JsonObject jsonObject2 = jsonObject.getAsJsonObject(string);
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, jsonObject2.get("displayName").getAsString(), jsonObject2.get("tier").getAsInt(), jsonObject2.get("pos").getAsInt());
            this.CICIHHIIHCRIOOCHRCIHCICOIOIIOH.put(string.toLowerCase(Locale.ROOT), cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        }
    }

    private void HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(JsonObject jsonObject) {
        String string;
        String string2 = string = OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION > 1 ? "fallbackGameModesModern" : "fallbackGameModes";
        if (!jsonObject.has(string)) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"No fallback game modes for TierTests", new Object[0]);
            return;
        }
        jsonObject = jsonObject.getAsJsonObject(string);
        for (String string3 : jsonObject.keySet()) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string3, jsonObject.get(string3).getAsString(), this.HOIORRRIRICOCOOCOCICCCCOIHCROI(string3), this.CIRCIROCRIIRIHCHHCICHCIIIOCROH(string3));
            this.RRIIRHOCCHIRHRROCIORRCRICCRCOO.add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        }
    }

    public static CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC CICIRRIIRHROCHCIICIHICRCRRICRH() {
        if (IRCRRCROORICCORRHCIICOCROIIHCO == null) {
            IRCRRCROORICCORRHCIICOCROIIHCO = new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC();
        }
        return IRCRRCROORICCORRHCIICOCROIIHCO;
    }

    @Generated
    public List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> COHOIHCROCRHIICROIOHHIOHHCCIOH() {
        return this.RRIIRHOCCHIRHRROCIORRCRICCRCOO;
    }

    @Generated
    public Map<String, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> ORROOOHHOOCIHIOOHIHROICRHOOCRR() {
        return this.CICIHHIIHCRIOOCHRCIHCICOIOIIOH;
    }

    @Generated
    public String OHHROCORICHIIHHCIRHCOOCROHCCCC() {
        return this.HCHCICRIRRCRHORRRRRCCHRCIOIOCC;
    }

    @Generated
    public String OORCCCIIRCOORHICHICOIOIHOIHRCO() {
        return this.RHRRHICHRCCHIHHOCIHICCRRIIHIHO;
    }

    @Generated
    public String OOIIIHOCHHCIICIOOOIOHCIOOHIORO() {
        return this.HHIOHHOROHCHCOOHRCHCOIIOHIHCOR;
    }

    @Generated
    public String IIHRCCHRHIROOCROICCCIORHHHCHOO() {
        return this.RRRCRRROIOIHORIRICHHROOCOIORIR;
    }

    @Generated
    public boolean isLoaded() {
        return this.loaded;
    }

    public static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends Record {
        final private String IRRHRCRROHCOHHOROOICRHHOROHIIR;
        final private String OHIOIIORIHHOHRHHORCCCOHCOCIRRI;
        final private int OHRIOORHIHRIOORRRCRCICCCRRICOR;
        final private int HOCCHHOIOIOOOIOIRORICCHOHIHIOR;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, String string2, int n, int n2) {
            super();
            this.IRRHRCRROHCOHHOROOICRHHOROHIIR = string;
            this.OHIOIIORIHHOHRHHORCCCOHCOCIRRI = string2;
            this.OHRIOORHIHRIOORRRCRCICCCRRICOR = n;
            this.HOCCHHOIOIOOOIOIRORICCHOHIHIOR = n2;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "apiName;displayName;tier;pos", "IRRHRCRROHCOHHOROOICRHHOROHIIR", "OHIOIIORIHHOHRHHORCCCOHCOCIRRI", "OHRIOORHIHRIOORRRCRCICCCRRICOR", "HOCCHHOIOIOOOIOIRORICCHOHIHIOR"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "apiName;displayName;tier;pos", "IRRHRCRROHCOHHOROOICRHHOROHIIR", "OHIOIIORIHHOHRHHORCCCOHCOCIRRI", "OHRIOORHIHRIOORRRCRCICCCRRICOR", "HOCCHHOIOIOOOIOIRORICCHOHIHIOR"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "apiName;displayName;tier;pos", "IRRHRCRROHCOHHOROOICRHHOROHIIR", "OHIOIIORIHHOHRHHORCCCOHCOCIRRI", "OHRIOORHIHRIOORRRCRCICCCRRICOR", "HOCCHHOIOIOOOIOIRORICCHOHIHIOR"}, this, object);
        }

        public String apiName() {
            return this.IRRHRCRROHCOHHOROOICRHHOROHIIR;
        }

        public String displayName() {
            return this.OHIOIIORIHHOHRHHORCCCOHCOCIRRI;
        }

        public int tier() {
            return this.OHRIOORHIHRIOORRRCRCICCCRRICOR;
        }

        public int HHCOOOCHRHRCOIHCCIOCOCHIIOCIHO() {
            return this.HOCCHHOIOIOOOIOIRORICCHOHIHIOR;
        }
    }
}

