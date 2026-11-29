/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.util.ROHRORIOICHORHHHCRCIIRRHCCCOIR;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
implements CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, Object object, JsonObject jsonObject) {
        JsonObject jsonObject2;
        String string;
        if (object instanceof CIOOHHCHIIHOOIIRRIIHHRCOICOIOC && jsonObject.has("options") && (jsonObject = jsonObject.getAsJsonObject("options")).has(string = "blockOverlayColor") && !jsonObject.get(string).isJsonNull() && (jsonObject2 = jsonObject.get(string).getAsJsonObject()).has("value")) {
            int n = jsonObject2.get("value").getAsInt();
            n = ROHRORIOICHORHHHCRCIIRRHCCCOIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(n, 0.25f);
            jsonObject2.addProperty("value", n);
        }
    }
}

