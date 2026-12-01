/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

public class IHRRIHORRHOCOIOROOCIHROHHCOIRH
implements CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    public IHRRIHORRHOCOIOROOCIHROHHCOIRH() {
        super();
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, Object object, JsonObject jsonObject) {
        boolean bl;
        JsonObject jsonObject2;
        JsonObject jsonObject3;
        JsonObject jsonObject4;
        if (!(object instanceof com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCRCOOIIRICOIRIOORHHHHIICHIRCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)) {
            return;
        }
        if (this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("options", jsonObject)) {
            jsonObject4 = jsonObject.getAsJsonObject("options");
            if (this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("PING_NAMETAG", jsonObject)) {
                jsonObject3 = jsonObject.getAsJsonObject("PING_NAMETAG");
                jsonObject2 = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("options", jsonObject3) ? jsonObject3.getAsJsonObject("options") : new JsonObject();
            } else {
                jsonObject3 = new JsonObject();
                jsonObject2 = new JsonObject();
                jsonObject3.add("options", jsonObject2);
                jsonObject.add("PING_NAMETAG", jsonObject3);
            }
            if (this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("enablePingNametag", jsonObject4) && (bl = jsonObject4.remove("enablePingNametag").getAsBoolean())) {
                jsonObject3.remove("enabled");
                jsonObject3.addProperty("enabled", true);
            }
            if (this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("pingAbove", jsonObject4)) {
                bl = jsonObject4.remove("pingAbove").getAsBoolean();
                jsonObject2.addProperty("pingAbove", bl);
            }
        } else {
            jsonObject4 = new JsonObject();
            jsonObject.add("options", jsonObject4);
        }
        if (this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("PING_HUD", jsonObject) && this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("options", jsonObject3 = jsonObject.getAsJsonObject("PING_HUD")) && this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("pingShowMs", jsonObject2 = jsonObject3.getAsJsonObject("options"))) {
            bl = jsonObject2.remove("pingShowMs").getAsBoolean();
            jsonObject4.addProperty("pingShowMs", bl);
        }
    }

    private boolean CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string, JsonObject jsonObject) {
        return jsonObject.has(string) && !jsonObject.get(string).isJsonNull();
    }
}

