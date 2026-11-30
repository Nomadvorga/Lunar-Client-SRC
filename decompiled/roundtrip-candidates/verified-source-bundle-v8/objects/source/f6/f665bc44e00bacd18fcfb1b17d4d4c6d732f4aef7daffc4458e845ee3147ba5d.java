/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IIHCHIIHCOIICRRCIOCOIRHHHHHRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.util.IIOHIHHOIRROOCCRCRIRCRCRCCCRRI;

public class IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH
implements CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    public IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH() {
        super();
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, Object object, JsonObject jsonObject) {
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        if (object instanceof CIOOHHCHIIHOOIIRRIIHHRCOICOIOC && !(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)object).OHRROOOOOROOIROCROIHRHIRCIOIOO()) {
            Object object2;
            String[] stringArray;
            JsonObject jsonObject2 = new JsonObject();
            if (jsonObject.has("options")) {
                stringArray = jsonObject.getAsJsonObject("options").deepCopy();
                if (!stringArray.has("stopwatchKeybind")) {
                    stringArray.addProperty("stopwatchKeybind", com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_U.name());
                    stringArray.addProperty("stopwatchKeybindShift", false);
                    stringArray.addProperty("stopwatchKeybindControl", false);
                    stringArray.addProperty("stopwatchKeybindAlt", false);
                }
                if (!stringArray.has("timeDisplayOption")) {
                    stringArray.addProperty("timeDisplayOption", IIOHIHHOIRROOCCRCRIRCRCRCCCRRI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.STOPWATCH.id());
                }
                stringArray.addProperty("stopwatchName", "Stopwatch");
                jsonObject2.add("options", (JsonElement)stringArray);
            }
            stringArray = new String[]{"x", "y", "position"};
            for (String string : stringArray) {
                if (!jsonObject.has(string) || jsonObject.get(string).isJsonNull()) continue;
                jsonObject2.add(string, jsonObject.get(string));
            }
            if (!jsonObject.has("stopwatches")) {
                object2 = new JsonArray();
                jsonObject.add("stopwatches", (JsonElement)object2);
            } else {
                object2 = jsonObject.getAsJsonArray("stopwatches");
            }
            String string = "MIGRATED_STOPWATCH";
            ((JsonArray)object2).add(string);
            jsonObject.add("stopwatches", (JsonElement)object2);
            jsonObject.add(string, jsonObject2);
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RHCOROCOCRHCCOHCOHOROIIIRIHCII(true);
        }
    }
}

