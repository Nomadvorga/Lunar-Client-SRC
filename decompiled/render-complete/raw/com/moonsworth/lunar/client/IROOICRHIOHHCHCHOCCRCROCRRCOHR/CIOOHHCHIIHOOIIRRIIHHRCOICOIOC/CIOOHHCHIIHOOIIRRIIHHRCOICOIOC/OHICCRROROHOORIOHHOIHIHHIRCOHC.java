/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import java.util.Map;

public class OHICCRROROHOORIOHHOIHIHHIRCOHC
implements CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    public OHICCRROROHOORIOHHOIHIHHIRCOHC() {
        super();
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, Object object, JsonObject jsonObject) {
        JsonObject jsonObject2;
        boolean bl;
        JsonObject jsonObject3;
        if (!(object instanceof CRRRHIIOROHIIOHRHHHRHOHIHCROHC)) {
            return;
        }
        JsonObject jsonObject4 = new JsonObject();
        JsonObject jsonObject5 = new JsonObject();
        boolean bl2 = false;
        if (jsonObject.has("SKYBLOCK_HIGHLIGHT_SPIRIT_BOW")) {
            jsonObject3 = jsonObject.getAsJsonObject("SKYBLOCK_HIGHLIGHT_SPIRIT_BOW");
            bl = jsonObject3.has("enabled") && jsonObject3.get("enabled").getAsBoolean();
            bl2 |= bl;
            jsonObject5.addProperty("highlightSpiritBow", bl);
            if (jsonObject3.has("options")) {
                jsonObject2 = jsonObject3.getAsJsonObject("options");
                jsonObject2.entrySet().forEach(entry -> jsonObject5.add((String)entry.getKey(), (JsonElement)entry.getValue()));
            }
            jsonObject.remove("SKYBLOCK_HIGHLIGHT_SPIRIT_BOW");
        }
        if (jsonObject.has("SKYBLOCK_SPIRIT_BEAR_TIMER_HUD")) {
            jsonObject3 = jsonObject.getAsJsonObject("SKYBLOCK_SPIRIT_BEAR_TIMER_HUD");
            bl = jsonObject3.has("enabled") && jsonObject3.get("enabled").getAsBoolean();
            bl2 |= bl;
            jsonObject5.addProperty("spiritBearTimerHud", bl);
            if (jsonObject3.has("options")) {
                jsonObject2 = jsonObject3.getAsJsonObject("options");
                for (Map.Entry<String, JsonElement> entry2 : jsonObject2.entrySet()) {
                    String string = entry2.getKey();
                    string = string.equals("spiritBearColor") ? "spiritBearTimerColor" : string;
                    jsonObject5.add(string, entry2.getValue());
                }
            }
            jsonObject.remove("SKYBLOCK_SPIRIT_BEAR_TIMER_HUD");
        }
        jsonObject4.addProperty("enabled", bl2);
        jsonObject4.add("options", jsonObject5);
        jsonObject.add("SKYBLOCK_FLOOR_FOUR", jsonObject4);
    }
}

