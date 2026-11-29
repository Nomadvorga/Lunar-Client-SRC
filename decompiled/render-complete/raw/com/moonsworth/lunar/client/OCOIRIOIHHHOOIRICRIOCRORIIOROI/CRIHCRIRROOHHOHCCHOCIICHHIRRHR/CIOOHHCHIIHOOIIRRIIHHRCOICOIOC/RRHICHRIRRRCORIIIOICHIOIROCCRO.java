/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.CCHRCIIOCOOCHICHORRHRRORCHOIOH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.CCCIIRCCRROOHRROOHRICOCRRIIHOO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.Optional;

public class RRHICHRIRRRCORIIIOICHIOIROCCRO
extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    public RRHICHRIRRRCORIIIOICHIOIROCCRO() {
        super();
    }

    @Override
    public void OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(JsonElement jsonElement) {
        JsonArray jsonArray = jsonElement.getAsJsonArray();
        ArrayList<Object> arrayList = new ArrayList<Object>(jsonArray.size());
        ArrayList<Object> arrayList2 = new ArrayList<Object>(jsonArray.size());
        for (JsonElement jsonElement2 : jsonArray) {
            Object object;
            JsonObject jsonObject = jsonElement2.getAsJsonObject();
            ArrayList<com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> arrayList3 = new ArrayList<com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>();
            for (JsonElement jsonElement3 : jsonObject.get("versions").getAsJsonArray()) {
                object = com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.get((String)jsonElement3.getAsString());
                if (((Optional)object).isEmpty()) continue;
                arrayList3.add((com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)((Optional)object).get());
            }
            boolean bl = false;
            if (jsonObject.has("removable")) {
                bl = jsonObject.get("removable").getAsBoolean();
            }
            boolean bl2 = false;
            if (jsonObject.has("modpacks") && !((JsonArray)(object = jsonObject.get("modpacks").getAsJsonArray())).isEmpty()) {
                bl2 = true;
                boolean bl3 = false;
                Iterator<JsonElement> iterator = ((JsonArray)object).iterator();
                while (iterator.hasNext()) {
                    JsonElement jsonElement4 = iterator.next();
                    String string = jsonElement4.getAsString();
                    if (!Objects.equals(string, CCCIIRCCRROOHRROOHRICOCRRIIHOO.HROCROCHIOICORIIIOOIOOCIHRCOCC) && !Objects.equals(string, CCCIIRCCRROOHRROOHRICOCRRIIHOO.ICCIOICROCHOIRICCCCHHOOIHRRROI)) continue;
                    bl3 = true;
                    break;
                }
                if (!bl3) continue;
            }
            object = new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject.get("name").getAsString(), jsonObject.get("ip").getAsString(), jsonObject.get("expirationDate").getAsLong(), arrayList3.contains(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getMinecraftVersion()), bl);
            if (bl2) {
                arrayList2.add(object);
                continue;
            }
            arrayList.add(object);
        }
        if (!arrayList2.isEmpty()) {
            arrayList2.forEach(OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().ROHHRHRRCIHHCOHOHHIOHCOCIHROHR()::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        } else {
            arrayList.forEach(OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().ROHHRHRRCIHHCOHOHHIOHCOCIHROHR()::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        }
    }
}

