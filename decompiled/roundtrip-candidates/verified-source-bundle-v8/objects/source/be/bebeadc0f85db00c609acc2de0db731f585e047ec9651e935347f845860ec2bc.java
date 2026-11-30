/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.util.Map;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
implements com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    private static final Map<String, Integer> ORRRROORRHHIRIOHCCHCOHICCHHOII = Map.of("offVanilla", 256, "high", 100, "medium", 48, "low", 28, "lowest", 16);

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
        super();
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, Object object, JsonObject jsonObject) {
        if (!(object instanceof com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)) {
            return;
        }
        this.COCIOCRRHIIRIROIHICIROOIIHCHIR(jsonObject, "entities");
        this.COCIOCRRHIIRIROIHICIROOIIHCHIR(jsonObject, "tileEntities");
    }

    private void COCIOCRRHIIRIROIHICIROOIIHCHIR(JsonObject jsonObject, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        if (jsonElement == null || jsonElement.isJsonNull() || !(jsonElement instanceof JsonPrimitive) || (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber()) {
            return;
        }
        String string2 = jsonPrimitive.getAsString();
        Integer n = ORRRROORRHHIRIOHCCHCOHICCHHOII.get(string2);
        if (n != null) {
            jsonObject.addProperty(string, n);
        }
    }

    static {
    }
}

