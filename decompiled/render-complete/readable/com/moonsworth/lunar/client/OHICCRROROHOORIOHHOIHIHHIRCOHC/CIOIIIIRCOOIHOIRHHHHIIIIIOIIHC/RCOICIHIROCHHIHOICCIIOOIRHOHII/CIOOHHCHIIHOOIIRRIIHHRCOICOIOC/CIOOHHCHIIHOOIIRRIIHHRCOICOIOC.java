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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.annotation.Nullable;
import lombok.Generated;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    static private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RHRHIIHHICCRIIRCOIHRHCIOROHORO;
    final private List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HICIHRCHCHHCHRCIRHRROHRHHHROHC = new ArrayList<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
    final private List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HROIOOCOCIOCCHOHOOIRRRCIHIORCR = new ArrayList<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
    final private Map<String, String> RCIOORCIIHIHHCIHHHIOHRRRHHOCHC = new HashMap<String, String>();
    final private Map<String, Integer> IOIRIHIRHOIOICRHHHCRRHIHOHHHRI = new HashMap<String, Integer>();
    private boolean loaded = false;

    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    @Override
    protected void CCIHRCIHIIRIRCCRORROORHRRRICCC(JsonObject jsonObject) {
        if (!jsonObject.has("mctiers")) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"No MCTiers entry in tier tagger data!", new Object[0]);
            return;
        }
        jsonObject = jsonObject.getAsJsonObject("mctiers");
        this.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(jsonObject);
        this.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(jsonObject);
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((Object)"[MCTiers] Loaded %s (.com), %s (.io) fallback modes, %s icons, %s colors", this.HICIHRCHCHHCHRCIRHRROHRHHHROHC.size(), this.HROIOOCOCIOCCHOHOOIRRRCIHIORCR.size(), this.RCIOORCIIHIHHCIHHHIOHRRRHHOCHC.size(), this.IOIRIHIRHOIOICRHHHCRRHIHOHHHRI.size());
        this.loaded = true;
    }

    @Nullable
    public String HOIORRRIRICOCOOCOCICCCCOIHCROI(String string) {
        return this.RCIOORCIIHIHHCIHHHIOHRRRHHOCHC.get(string.toLowerCase(Locale.ROOT));
    }

    public int CIRCIROCRIIRIHCHHCICHCIIIOCROH(String string) {
        return this.IOIRIHIRHOIOICRHHHCRRHIHOHHHRI.getOrDefault(string.toLowerCase(Locale.ROOT), 0xFFFFFF);
    }

    private void IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(JsonObject jsonObject) {
        if (!jsonObject.has("gameModeData")) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"No game mode data for MCTiers", new Object[0]);
            return;
        }
        jsonObject = jsonObject.getAsJsonObject("gameModeData");
        for (String string : jsonObject.keySet()) {
            JsonObject jsonObject2 = jsonObject.getAsJsonObject(string);
            String string2 = this.HHIICHROIRHHCIRCIIOCOOHICCRIOC(jsonObject2);
            Integer n = this.HRCICCIHHCRCROOIHHCIIHRHOIHOOI(jsonObject2);
            if (string2 != null) {
                this.RCIOORCIIHIHHCIHHHIOHRRRHHOCHC.put(string.toLowerCase(Locale.ROOT), string2);
            } else {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"Missing icon for %s for MCTiers", string);
            }
            if (n != null) {
                this.IOIRIHIRHOIOICRHHHCRRHIHOHHHRI.put(string.toLowerCase(Locale.ROOT), n);
                continue;
            }
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"Missing color for %s for MCTiers", string);
        }
    }

    private void HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(JsonObject jsonObject) {
        JsonObject jsonObject2;
        if (jsonObject.has("fallbackGameModes_com")) {
            jsonObject2 = jsonObject.getAsJsonObject("fallbackGameModes_com");
            this.HICIHRCHCHHCHRCIRHRROHRHHHROHC.addAll(this.RCORHCHCCORHIOICHIHCOOHHHOOHHH(jsonObject2));
        } else {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"No fallback game modes for mctiers.com", new Object[0]);
        }
        if (jsonObject.has("fallbackGameModes_io")) {
            jsonObject2 = jsonObject.getAsJsonObject("fallbackGameModes_io");
            this.HROIOOCOCIOCCHOHOOIRRRCIHIORCR.addAll(this.RCORHCHCCORHIOICHIHCOOHHHOOHHH(jsonObject2));
        } else {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"No fallback game modes for mctiers.io", new Object[0]);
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

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RHCOOCIOHOCCHHIIIRIOCRICIOOHCR() {
        if (RHRHIIHHICCRIIRCOIHRHCIOROHORO == null) {
            RHRHIIHHICCRIIRCOIHRHCIOROHORO = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC();
        }
        return RHRHIIHHICCRIIRCOIHRHCIOROHORO;
    }

    @Generated
    public List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HICRIROCROIHOOOHCORHICOOIHOHOO() {
        return this.HICIHRCHCHHCHRCIRHRROHRHHHROHC;
    }

    @Generated
    public List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HHIROHCOCIRCOCOOORRRHHHCOICHOH() {
        return this.HROIOOCOCIOCCHOHOOIRRRCIHIORCR;
    }

    @Generated
    public boolean isLoaded() {
        return this.loaded;
    }
}

