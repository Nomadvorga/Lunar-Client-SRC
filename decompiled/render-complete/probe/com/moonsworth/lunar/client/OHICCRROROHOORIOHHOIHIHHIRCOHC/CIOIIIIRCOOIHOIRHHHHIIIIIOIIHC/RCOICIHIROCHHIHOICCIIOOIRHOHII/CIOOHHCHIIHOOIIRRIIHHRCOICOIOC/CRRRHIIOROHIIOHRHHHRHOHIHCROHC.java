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
import com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.annotation.Nullable;
import lombok.Generated;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    private static CRRRHIIOROHIIOHRHHHRHOHIHCROHC OOOIICHRHRCRRCRHRROHHCOIIHCHRC;
    private final List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> OCIRRIOCCOOOICRCOHOHORCOHHOCRR = new ArrayList<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
    private final Map<String, String> HRRHCRROIHOHORICRRHORHCIRICOCC = new HashMap<String, String>();
    private final Map<String, Integer> HCOROHIOOHCHOCRCOCHHCICIOCHIRC = new HashMap<String, Integer>();
    private boolean loaded = false;

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
    }

    @Override
    protected void CCIHRCIHIIRIRCCRORROORHRRRICCC(JsonObject jsonObject) {
        if (!jsonObject.has("subtiers")) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"No SubTiers entry in tier tagger data!", new Object[0]);
            return;
        }
        jsonObject = jsonObject.getAsJsonObject("subtiers");
        this.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(jsonObject);
        this.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(jsonObject);
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((Object)"[SubTiers] Loaded %s fallback modes, %s icons, %s colors", this.OCIRRIOCCOOOICRCOHOHORCOHHOCRR.size(), this.HRRHCRROIHOHORICRRHORHCIRICOCC.size(), this.HCOROHIOOHCHOCRCOCHHCICIOCHIRC.size());
        this.loaded = true;
    }

    @Nullable
    public String HOIORRRIRICOCOOCOCICCCCOIHCROI(String string) {
        return this.HRRHCRROIHOHORICRRHORHCIRICOCC.get(string.toLowerCase(Locale.ROOT));
    }

    public int CIRCIROCRIIRIHCHHCICHCIIIOCROH(String string) {
        return this.HCOROHIOOHCHOCRCOCHHCICIOCHIRC.getOrDefault(string.toLowerCase(Locale.ROOT), 0xFFFFFF);
    }

    private void IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(JsonObject jsonObject) {
        if (!jsonObject.has("gameModeData")) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"No game mode data for SubTiers", new Object[0]);
            return;
        }
        jsonObject = jsonObject.getAsJsonObject("gameModeData");
        for (String string : jsonObject.keySet()) {
            JsonObject jsonObject2 = jsonObject.getAsJsonObject(string);
            String string2 = this.HHIICHROIRHHCIRCIIOCOOHICCRIOC(jsonObject2);
            Integer n = this.HRCICCIHHCRCROOIHHCIIHRHOIHOOI(jsonObject2);
            if (string2 != null) {
                this.HRRHCRROIHOHORICRRHORHCIRICOCC.put(string.toLowerCase(Locale.ROOT), string2);
            } else {
                CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"Missing icon for %s for SubTiers", string);
            }
            if (n != null) {
                this.HCOROHIOOHCHOCRCOCHHCICIOCHIRC.put(string.toLowerCase(Locale.ROOT), n);
                continue;
            }
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"Missing color for %s for SubTiers", string);
        }
    }

    private void HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(JsonObject jsonObject) {
        if (jsonObject.has("fallbackGameModes")) {
            JsonObject jsonObject2 = jsonObject.getAsJsonObject("fallbackGameModes");
            this.OCIRRIOCCOOOICRCOHOHORCOHHOCRR.addAll(this.RCORHCHCCORHIOICHIHCOOHHHOOHHH(jsonObject2));
        } else {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"No fallback game modes for subtiers.net", new Object[0]);
        }
    }

    private List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> RCORHCHCCORHIOICHIHCOOHHHOOHHH(JsonObject jsonObject) {
        ArrayList<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> arrayList = new ArrayList<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
        for (String string : jsonObject.keySet()) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, jsonObject.get(string).getAsString(), this.HOIORRRIRICOCOOCOCICCCCOIHCROI(string), this.CIRCIROCRIIRIHCHHCICHCIIIOCROH(string));
            arrayList.add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        }
        return arrayList;
    }

    public static CRRRHIIOROHIIOHRHHHRHOHIHCROHC IROHRROHCHHICIIOHHHCOOCCHRRORO() {
        if (OOOIICHRHRCRRCRHRROHHCOIIHCHRC == null) {
            OOOIICHRHRCRRCRHRROHHCOIIHCHRC = new CRRRHIIOROHIIOHRHHHRHOHIHCROHC();
        }
        return OOOIICHRHRCRRCRHRROHHCOIIHCHRC;
    }

    @Generated
    public List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> COHOIHCROCRHIICROIOHHIOHHCCIOH() {
        return this.OCIRRIOCCOOOICRCOHOHORCOHHOCRR;
    }

    @Generated
    public boolean isLoaded() {
        return this.loaded;
    }
}

