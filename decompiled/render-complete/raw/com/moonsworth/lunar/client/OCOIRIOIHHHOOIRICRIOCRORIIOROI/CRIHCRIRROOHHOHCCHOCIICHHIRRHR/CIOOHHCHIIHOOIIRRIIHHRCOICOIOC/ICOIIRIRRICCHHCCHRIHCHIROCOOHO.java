/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.util.regex.Pattern;

public class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO() {
        super();
    }

    @Override
    public void OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(JsonElement jsonElement) {
        for (JsonElement jsonElement2 : jsonElement.getAsJsonArray()) {
            if (!jsonElement2.isJsonObject()) continue;
            JsonObject jsonObject = jsonElement2.getAsJsonObject();
            String string = jsonObject.get("identifier").getAsString();
            Pattern pattern = Pattern.compile(jsonObject.get("regex").getAsString());
            com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, pattern);
        }
    }
}

