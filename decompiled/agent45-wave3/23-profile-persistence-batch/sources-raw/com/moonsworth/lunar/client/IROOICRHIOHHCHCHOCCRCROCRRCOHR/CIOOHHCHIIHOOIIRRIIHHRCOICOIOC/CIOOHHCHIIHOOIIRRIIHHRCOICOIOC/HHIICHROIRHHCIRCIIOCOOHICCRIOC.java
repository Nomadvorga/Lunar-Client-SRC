/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCCROCCCIOOCIORICICOICCCCIIIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import java.util.Objects;

public class HHIICHROIRHHCIRCIIOCOOHICCRIOC
implements CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    public HHIICHROIRHHCIRCIIOCOOHICCRIOC() {
        super();
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, Object object, JsonObject jsonObject) {
        String string;
        if (object instanceof CIOOHHCHIIHOOIIRRIIHHRCOICOIOC && jsonObject.has("options") && (jsonObject = jsonObject.getAsJsonObject("options")).has(string = "snaplookKey") && !jsonObject.get(string).isJsonNull()) {
            String string2 = "mode";
            String string3 = jsonObject.has(string2) && !jsonObject.get(string2).isJsonNull() ? jsonObject.get(string2).getAsString() : "ThirdPerson";
            if (Objects.equals(string3, "Forward")) {
                jsonObject.add("forwardPersonKey", jsonObject.get(string));
                jsonObject.addProperty("thirdPersonKey", "KEY_NONE");
            } else {
                jsonObject.add("thirdPersonKey", jsonObject.get(string));
                jsonObject.addProperty("forwardPersonKey", "KEY_NONE");
            }
        }
    }
}

