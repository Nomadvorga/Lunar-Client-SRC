/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HRRIRIIHRHHHCHCRIHCRROCOOCOICI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import java.util.Objects;

public class HRCICCIHHCRCROOIHHCIIHRHOIHOOI
implements CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    public HRCICCIHHCRCROOIHHCIIHRHOIHOOI() {
        super();
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, Object object, JsonObject jsonObject) {
        if (object instanceof CIOOHHCHIIHOOIIRRIIHHRCOICOIOC && jsonObject.has("actions")) {
            JsonArray jsonArray = jsonObject.getAsJsonArray("actions");
            for (JsonElement jsonElement : jsonArray) {
                JsonObject jsonObject2;
                if (!jsonElement.isJsonObject() || !(jsonObject2 = jsonElement.getAsJsonObject()).has("action")) continue;
                String string = jsonObject2.remove("action").getAsString();
                if (Objects.equals(string, "hide_msg")) {
                    jsonObject2.addProperty("hideMessage", true);
                    continue;
                }
                if (Objects.equals(string, "show_title")) {
                    jsonObject2.addProperty("showTitleAction", true);
                    continue;
                }
                if (!Objects.equals(string, "hide_and_show_title")) continue;
                jsonObject2.addProperty("hideMessage", true);
                jsonObject2.addProperty("showTitleAction", true);
            }
        }
    }
}

