/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.util.HashMap;
import java.util.Map;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    @Override
    public void OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(JsonElement jsonElement) {
        Object object;
        if (jsonElement.getAsJsonObject().has("active")) {
            object = jsonElement.getAsJsonObject().get("active");
            if (((JsonElement)object).isJsonArray()) {
                for (Object object2 : ((JsonElement)object).getAsJsonArray()) {
                    this.IIOCHICCOCIOOHOOIRIROHRHHIOIHH(((JsonElement)object2).getAsJsonObject());
                }
            } else {
                this.IIOCHICCOCIOOHOOIRIROHRHHIOIHH(((JsonElement)object).getAsJsonObject());
            }
        }
        object = new HashMap();
        if (jsonElement.getAsJsonObject().has("colors")) {
            JsonObject jsonObject = jsonElement.getAsJsonObject().get("colors").getAsJsonObject();
            for (String string : jsonObject.keySet()) {
                JsonObject jsonObject2 = jsonObject.get(string).getAsJsonObject();
                String string2 = jsonObject2.get("default").getAsString();
                String string3 = jsonObject2.get("hover").getAsString();
                int n = (int)Long.parseLong(string2.substring(1), 16);
                int n2 = (int)Long.parseLong(string3.substring(1), 16);
                object.put(string, new com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(n, n2));
            }
        }
        com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().RORCCRHCRHHORCHRRHRCOIRIORHROH().OICHIRCRICRRCCOCCIRIIOCOOHOHCR((Map<String, com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>)object);
    }

    private void IIOCHICCOCIOOHOOIRIROHRHHIOIHH(JsonObject jsonObject) {
        com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = new com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject.get("id").getAsInt(), jsonObject.get("name").getAsString(), jsonObject.get("text").getAsString(), jsonObject.get("color").getAsString(), jsonObject.get("icon").getAsString(), jsonObject.get("link").getAsString(), jsonObject.get("dismissable").getAsBoolean());
        com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().RORCCRHCRHHORCHRRHRCOIRIORHROH().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
    }
}

