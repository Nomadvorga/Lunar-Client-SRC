/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.HCROIIRROOIHHCRIHOIOCRHRCHRORH;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import org.jetbrains.annotations.Nullable;

public class OHICCRROROHOORIOHHOIHIHHIRCOHC
extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    public OHICCRROROHOORIOHHOIHIHHIRCOHC() {
        super();
    }

    @Override
    public void OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(JsonElement jsonElement) {
        for (JsonElement jsonElement2 : jsonElement.getAsJsonArray()) {
            JsonObject jsonObject = jsonElement2.getAsJsonObject();
            List<String> list = OHICCRROROHOORIOHHOIHIHHIRCOHC.CCHCCRIHHCROOCROOIHHOOORCOOHIO(jsonObject);
            String string = OHICCRROROHOORIOHHOIHIHHIRCOHC.RROCCHHCCCHHOOHOIIHHHRRICIROHO(jsonObject);
            Predicate<@Nullable String> predicate = OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(string, list);
            if (jsonObject.has("modSettings")) {
                ((CRIHCRIRROOHHOHCCHOCIICHHIRRHR)OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().OHIRIOCCCIHRRHHCIOIIIOCHHHHRIH().RIHOIIRICHOCIOIHRHOICIOICCHIRI("modSettings")).OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(jsonObject.get("modSettings").getAsJsonObject(), predicate);
            }
            if (!jsonObject.has("clientSettings")) continue;
            ((CRRRHIIOROHIIOHRHHHRHOHIHCROHC)OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().OHIRIOCCCIHRRHHCIOIIIOCHHHHRIH().RIHOIIRICHOCIOIHRHOICIOICCHIRI("clientSettings")).CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject.get("clientSettings").getAsJsonObject(), predicate);
        }
    }

    @Nullable
    private static String RROCCHHCCCHHOOHOIIHHHRRICIROHO(JsonObject jsonObject) {
        return jsonObject.has("brand") ? jsonObject.get("brand").getAsString() : null;
    }

    @Nullable
    private static List<String> CCHCCRIHHCROOCROOIHHOOORCOOHIO(JsonObject jsonObject) {
        if (jsonObject.has("ip")) {
            JsonArray jsonArray = null;
            if (jsonObject.get("ip").isJsonPrimitive()) {
                jsonArray = new JsonArray();
                jsonArray.add(jsonObject.get("ip"));
            } else if (jsonObject.get("ip").isJsonArray()) {
                jsonArray = jsonObject.get("ip").getAsJsonArray();
            }
            if (jsonArray != null) {
                ArrayList<String> arrayList = new ArrayList<String>();
                for (JsonElement jsonElement : jsonArray) {
                    if (!jsonElement.isJsonPrimitive() || !jsonElement.getAsJsonPrimitive().isString()) continue;
                    arrayList.add(jsonElement.getAsJsonPrimitive().getAsString().toLowerCase());
                }
                return arrayList;
            }
        }
        return null;
    }

    @Nullable
    private static @Nullable Predicate<@Nullable String> CRRRHIIOROHIIOHRHHHRHOHIHCROHC(@Nullable String string3, @Nullable List<String> list) {
        Predicate<@Nullable String> predicate = string3 != null ? (list == null || list.isEmpty() ? string2 -> HCROIIRROOIHHCRIHOIOCRHRCHRORH.IHHORRRHIRHHRRHRIIRHCHOCRRCRCH(string3) : string2 -> {
            if (HCROIIRROOIHHCRIHOIOCRHRCHRORH.IHHORRRHIRHHRRHRIIRHCHOCRRCRCH(string3)) {
                return true;
            }
            if (string2 != null) {
                for (String string3 : list) {
                    if (!string2.toLowerCase().endsWith(string3)) continue;
                    return true;
                }
            }
            return false;
        }) : (list != null && !list.isEmpty() ? string -> {
            if (string != null) {
                for (String string2 : list) {
                    if (!string.toLowerCase().endsWith(string2)) continue;
                    return true;
                }
            }
            return false;
        } : null);
        return predicate;
    }
}

