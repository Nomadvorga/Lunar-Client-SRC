/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRHICOOOCRHRIIHHOHHCRHICHIHROC;

public class OCOCOCCRHCHOHCCHOROCHRHOIIIIRR
implements CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    public OCOCOCCRHCHOHCCHOROCHRHOIIIIRR() {
        super();
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, Object object, JsonObject jsonObject) {
        String string;
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
        if (object instanceof com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
            String string2;
            if (jsonObject.has("options") && (jsonObject = jsonObject.getAsJsonObject("options")).has(string2 = "labelColor") && !jsonObject.get(string2).isJsonNull() && !jsonObject.has("bracketColor")) {
                jsonObject.add("bracketColor", jsonObject.getAsJsonObject(string2));
            }
        } else if (object instanceof CRRRHIIOROHIIOHRHHHRHOHIHCROHC && (cRRRHIIOROHIIOHRHHHRHOHIHCROHC = (CRRRHIIOROHIIOHRHHHRHOHIHCROHC)object).HRHHIHCRCCIORIOOIIHROOIIRHIOHH(CRHICOOOCRHRIIHHOHHCRHICHIHROC.OIRHRHHCOOIOCRHOOCIHOOOROCHOIO) instanceof OHICCRROROHOORIOHHOIHIHHIRCOHC && jsonObject.has("options") && (jsonObject = jsonObject.getAsJsonObject("options")).has(string = "textColor") && !jsonObject.get(string).isJsonNull() && !jsonObject.has("bracketColor")) {
            jsonObject.add("bracketColor", jsonObject.getAsJsonObject(string));
        }
    }
}

