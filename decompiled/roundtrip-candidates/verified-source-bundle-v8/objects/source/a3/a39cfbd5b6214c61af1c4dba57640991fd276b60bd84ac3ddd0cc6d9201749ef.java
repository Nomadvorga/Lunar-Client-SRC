/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.CCHRCIIOCOOCHICHORRHRRORCHOIOH.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;

public class OCOCOCCRHCHOHCCHOROCHRHOIIIIRR
extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    public OCOCOCCRHCHOHCCHOROCHRHOIIIIRR() {
        super();
    }

    @Override
    public void OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(JsonElement jsonElement) {
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HORHRRORCICCORHRHCIHIIHRHHOOHH().clear();
        for (JsonElement jsonElement2 : jsonElement.getAsJsonArray()) {
            Object object;
            JsonObject jsonObject = jsonElement2.getAsJsonObject();
            String string = null;
            if (jsonObject.has("resource") && !((JsonElement)(object = jsonObject.get("resource"))).isJsonNull()) {
                string = ((JsonElement)object).getAsString();
            }
            object = jsonObject.get("pattern").getAsString();
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HORHRRORCICCORHRHCIHIIHRHHOOHH().IROOOHHROICCHORCICOCRCORHIRROH().add(new ICOIIRIRRICCHHCCHRIHCHIROCOOHO((String)object, string));
        }
    }
}

