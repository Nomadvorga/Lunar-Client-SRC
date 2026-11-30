/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

public class OOOIOHCCCRHHIIRHHIORRIOIRORICO
extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    public OOOIOHCCCRHHIIRHHIORRIOIRORICO() {
        super();
    }

    @Override
    public void OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(JsonElement jsonElement) {
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        for (String string : jsonObject.keySet()) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().HRCOCHRHOIOORCORHCHOOCRCCRCOHC().HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().put(string, jsonObject.get(string).getAsString());
        }
    }
}

