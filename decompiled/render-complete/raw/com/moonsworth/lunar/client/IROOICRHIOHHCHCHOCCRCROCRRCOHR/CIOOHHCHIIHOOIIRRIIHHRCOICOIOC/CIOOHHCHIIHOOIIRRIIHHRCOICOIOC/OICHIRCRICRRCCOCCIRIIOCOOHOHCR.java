/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OCCCRIOCCCOCOHHROCOICRIIHCICIC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

public class OICHIRCRICRRCCOCCIRIIOCOOHOHCR
implements CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    public OICHIRCRICRRCCOCCIRIIOCOOHOHCR() {
        super();
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, Object object, JsonObject jsonObject) {
        String string;
        if (object instanceof CIOOHHCHIIHOOIIRRIIHHRCOICOIOC && jsonObject.has("options") && (jsonObject = jsonObject.getAsJsonObject("options")).has(string = "timeChangerTime") && !jsonObject.get(string).isJsonNull()) {
            int n = jsonObject.get(string).getAsInt();
            jsonObject.addProperty(string, n + 24000);
        }
    }
}

