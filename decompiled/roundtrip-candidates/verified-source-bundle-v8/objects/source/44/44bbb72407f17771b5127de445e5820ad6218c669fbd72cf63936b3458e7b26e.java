/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

public class OOOIOHCCCRHHIIRHHIORRIOIRORICO
implements JsonDeserializer<OHICCRROROHOORIOHHOIHIHHIRCOHC> {
    public OOOIOHCCCRHHIIRHHIORRIOIRORICO() {
        super();
    }

    public OHICCRROROHOORIOHHOIHIHHIRCOHC HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        String string = jsonObject.get("skyBlockYearQuestion").getAsString();
        String string2 = jsonObject.get("totalFairySoulsQuestion").getAsString();
        String string3 = jsonObject.get("totalFairySoulsAnswer").getAsString();
        Pattern pattern = Pattern.compile(jsonObject.get("success").getAsString());
        Pattern pattern2 = Pattern.compile(jsonObject.get("failure").getAsString());
        HashSet<CRIHCRIRROOHHOHCCHOCIICHHIRRHR> hashSet = new HashSet<CRIHCRIRROOHHOHCCHOCIICHHIRRHR>();
        JsonArray jsonArray = jsonObject.get("questions").getAsJsonArray();
        for (JsonElement jsonElement2 : jsonArray) {
            Object object;
            Object object2;
            JsonObject jsonObject2 = jsonElement2.getAsJsonObject();
            Pattern pattern3 = Pattern.compile(jsonObject2.get("question").getAsString());
            JsonElement jsonElement3 = jsonObject2.get("answerSet");
            JsonElement jsonElement4 = jsonObject2.get("answerMap");
            if (jsonElement4 == null && jsonElement3 == null) {
                throw new JsonParseException("no answers specified for question");
            }
            if (jsonElement4 == null) {
                object2 = jsonElement3.getAsJsonArray();
                object = new HashSet();
                Iterator<Object> iterator = ((JsonArray)object2).iterator();
                while (iterator.hasNext()) {
                    JsonElement jsonElement5 = (JsonElement)iterator.next();
                    object.add(jsonElement5.getAsString());
                }
                hashSet.add(new CRIHCRIRROOHHOHCCHOCIICHHIRRHR(pattern3, (Set<String>)object));
                continue;
            }
            object2 = new HashMap();
            object = jsonElement4.getAsJsonObject();
            for (Map.Entry entry : ((JsonObject)object).entrySet()) {
                object2.put((String)entry.getKey(), ((JsonElement)entry.getValue()).getAsString());
            }
            int n = jsonObject2.get("group").getAsInt();
            hashSet.add(new CRIHCRIRROOHHOHCCHOCIICHHIRRHR(pattern3, (Map<String, String>)object2, n));
        }
        return new OHICCRROROHOORIOHHOIHIHHIRCOHC(string, string2, string3, pattern, pattern2, hashSet);
    }

    @Override
    public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        return this.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(jsonElement, type, jsonDeserializationContext);
    }
}

