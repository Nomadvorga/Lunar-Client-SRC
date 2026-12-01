/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HHIICHROIRHHCIRCIIOCOOHICCRIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

public class OOOIOHCCCRHHIIRHHIORRIOIRORICO
implements CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    public OOOIOHCCCRHHIIRHHIORRIOIRORICO() {
        super();
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, Object object, JsonObject jsonObject) {
        if (!(object instanceof CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)) {
            return;
        }
        if (!jsonObject.has("options")) {
            return;
        }
        jsonObject = jsonObject.getAsJsonObject("options");
        if (jsonObject.has("fullBright")) {
            try {
                com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.valueOf(jsonObject.get("fullBright").getAsString());
            }
            catch (IllegalArgumentException | NullPointerException runtimeException) {
                return;
            }
            this.RRHICHRIRRRCORIIIOICHIOIROCCRO("", jsonObject);
            this.RRHICHRIRRRCORIIIOICHIOIROCCRO("Shift", jsonObject);
            this.RRHICHRIRRRCORIIIOICHIOIROCCRO("Control", jsonObject);
            this.RRHICHRIRRRCORIIIOICHIOIROCCRO("Alt", jsonObject);
        }
    }

    private void RRHICHRIRRRCORIIIOICHIOIROCCRO(String string, JsonObject jsonObject) {
        String string2 = "fullBright" + string;
        if (jsonObject.has(string2)) {
            String string3 = "fullBrightToggle" + string;
            jsonObject.add(string3, jsonObject.remove(string2));
        }
    }
}

