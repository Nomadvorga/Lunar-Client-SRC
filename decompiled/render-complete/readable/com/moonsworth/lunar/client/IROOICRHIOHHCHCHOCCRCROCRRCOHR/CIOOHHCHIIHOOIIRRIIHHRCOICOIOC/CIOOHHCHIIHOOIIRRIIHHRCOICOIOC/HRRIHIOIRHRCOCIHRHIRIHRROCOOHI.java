/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.COCRHOOHOCCIIRORRHHCRCHOHHCHCI;
import com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import java.util.Map;

public class HRRIHIOIRHRCOCIHRHIRIHRROCOOHI
implements CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    public HRRIHIOIRHRCOCIHRHIRIHRROCOOHI() {
        super();
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, Object object, JsonObject jsonObject) {
        if (!(object instanceof COCRHOOHOCCIIRORRHHCRCHOHHCHCI)) {
            return;
        }
        try {
            for (Map.Entry<String, JsonElement> entry : jsonObject.get("waypoints").getAsJsonObject().entrySet()) {
                JsonObject jsonObject2 = entry.getValue().getAsJsonObject();
                for (Map.Entry<String, JsonElement> entry2 : jsonObject2.entrySet()) {
                    JsonObject jsonObject3 = entry2.getValue().getAsJsonObject();
                    for (Map.Entry<String, JsonElement> entry3 : jsonObject3.entrySet()) {
                        JsonObject jsonObject4 = entry3.getValue().getAsJsonObject();
                        this.RRHIROCICOCCHRIIOHHIIIOIHIRRHC(jsonObject4);
                    }
                }
            }
        }
        catch (Exception exception) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((Object)("Error while loading waypoints: " + String.valueOf(exception)), new Object[0]);
            exception.printStackTrace();
        }
    }

    private void RRHIROCICOCCHRIIOHHIIIOIHIRRHC(JsonObject jsonObject) {
        JsonObject jsonObject2 = new JsonObject();
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("showBeam", jsonObject, jsonObject2);
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("showText", jsonObject, jsonObject2);
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("color", jsonObject, jsonObject2);
        jsonObject.add("renderConfig", jsonObject2);
    }

    private void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, JsonObject jsonObject, JsonObject jsonObject2) {
        if (jsonObject.has(string)) {
            jsonObject2.add(string, jsonObject.remove(string));
        }
    }
}

