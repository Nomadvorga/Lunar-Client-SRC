/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import java.util.Map;

public class OCOCOCCRHCHOHCCHOROCHRHOIIIIRR {
    public String RHOCOOHORRIHICOCICCCCIROOOOCOR;
    public String description;
    public Map<String, COCIOCRRHIIRIROIHICIROOIIHCHIR> IICRIIOHRCCIRHCCRCOCHCOIRORROO;

    public OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(String string, String string2, Map<String, COCIOCRRHIIRIROIHICIROOIIHCHIR> map) {
        super();
        this.RHOCOOHORRIHICOCICCCCIROOOOCOR = string;
        this.description = string2;
        this.IICRIIOHRCCIRHCCRCOCHCOIRORROO = map;
    }

    public String CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(Map<String, String> map) {
        String string = this.RHOCOOHORRIHICOCICCCCIROOOOCOR;
        for (Map.Entry<String, COCIOCRRHIIRIROIHICIROOIIHCHIR> entry : this.IICRIIOHRCCIRHCCRCOCHCOIRORROO.entrySet()) {
            String string2 = entry.getKey();
            COCIOCRRHIIRIROIHICIROOIIHCHIR cOCIOCRRHIIRIROIHICIROOIIHCHIR = entry.getValue();
            String string3 = cOCIOCRRHIIRIROIHICIROOIIHCHIR.OOHIORROICIOOIIORRHRCHIHCRCIHR;
            if (map != null && map.containsKey(string2)) {
                string3 = map.get(string2);
                if (cOCIOCRRHIIRIROIHICIROOIIHCHIR.HIOOCCRHRHROOOCIIRHHORORHOOIIH.size() > 0 && !cOCIOCRRHIIRIROIHICIROOIIHCHIR.HIOOCCRHRHROOOCIIRHHORORHOOIIH.contains(string3)) {
                    throw new IllegalArgumentException("The variable " + string2 + " in the server URL has invalid value " + string3 + ".");
                }
            }
            string = string.replace("{" + string2 + "}", string3);
        }
        return string;
    }

    public String IHRHHOICCIRIRICIORCICOICIRIORH() {
        return this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(null);
    }
}

