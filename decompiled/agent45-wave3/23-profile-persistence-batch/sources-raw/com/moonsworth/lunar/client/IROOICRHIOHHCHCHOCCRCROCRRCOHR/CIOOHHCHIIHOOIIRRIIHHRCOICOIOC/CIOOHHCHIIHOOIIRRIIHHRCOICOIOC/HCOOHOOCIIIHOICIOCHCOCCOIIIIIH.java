/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.Pair
 */
package com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CCIHRCIHIIRIRCCRORROORHRRRICCC;
import com.moonsworth.lunar.client.util.CROHIIIHCIROOIIIRHORHOIIHOICHO;
import it.unimi.dsi.fastutil.Pair;
import java.util.List;

public class HCOOHOOCIIIHOICIOCHCOCCOIIIIIH
implements CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    public HCOOHOOCIIIHOICIOCHCOCCOIIIIIH() {
        super();
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, Object object, JsonObject jsonObject2) {
        if (object instanceof CCIHRCIHIIRIRCCRORROORHRRRICCC) {
            CROHIIIHCIROOIIIRHORHOIIHOICHO.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(jsonObject2, "UHC_OVERLAY").flatMap(jsonObject -> CROHIIIHCIROOIIIRHORHOIIHOICHO.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(jsonObject, "options")).ifPresent(jsonObject -> {
                JsonArray jsonArray = new JsonArray();
                String string = "skullScale";
                if (jsonObject.has(string) && !jsonObject.get(string).isJsonNull()) {
                    float f = jsonObject.remove(string).getAsFloat();
                    jsonObject.addProperty("playerHeadScale", Float.valueOf(f));
                    jsonArray.add("minecraft:player_head");
                }
                for (Pair pair : List.of(Pair.of((Object)"minecraft:gold_ingot", (Object)"goldIngotScale"), Pair.of((Object)"minecraft:gold_nugget", (Object)"goldNuggetScale"), Pair.of((Object)"minecraft:gold_ore", (Object)"goldOreScale"), Pair.of((Object)"minecraft:golden_apple", (Object)"goldAppleScale"))) {
                    String string2 = (String)pair.second();
                    if (!jsonObject.has(string2) || jsonObject.get(string2).isJsonNull()) continue;
                    jsonArray.add((String)pair.first());
                }
                if (!jsonArray.isEmpty()) {
                    jsonObject.add("selectedItems", jsonArray);
                }
            });
        }
    }
}

