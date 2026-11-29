/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.HashMap;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
        super();
    }

    @Override
    public void OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(JsonElement jsonElement) {
        HashMap<String, com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> hashMap = new HashMap<String, com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
        for (Object object : com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.values()) {
            hashMap.put(object.getIdentifier().toLowerCase(), (com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)((Object)object));
        }
        for (JsonElement jsonElement2 : jsonElement.getAsJsonArray()) {
            Object object;
            if (!jsonElement2.isJsonObject()) continue;
            JsonObject jsonObject = jsonElement2.getAsJsonObject();
            object = jsonObject.get("identifier").getAsString().toLowerCase();
            boolean bl = jsonObject.get("value").getAsBoolean();
            com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = (com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)((Object)hashMap.get(object));
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null) continue;
            boolean bl2 = !CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIOHICOHHCOICORRHIRICCOOCIICHC || bl;
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.setValue(bl2);
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getDynamicReset() == null) continue;
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$submit(() -> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getDynamicReset().accept(bl2));
        }
    }
}

