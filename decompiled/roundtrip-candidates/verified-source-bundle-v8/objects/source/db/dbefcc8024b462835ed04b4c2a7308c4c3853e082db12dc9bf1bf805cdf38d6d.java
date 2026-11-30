/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3i
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.joml.Vector3i;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
implements JsonDeserializer<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> {
    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RHRIIIOICIOOICOHOIHHIIRORHORIR(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        HashMap<String, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> hashMap = new HashMap<String, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>();
        JsonObject jsonObject2 = jsonObject.getAsJsonObject("pearl");
        for (Map.Entry<String, JsonElement> object22 : jsonObject2.entrySet()) {
            Object object2;
            String string = object22.getKey();
            JsonElement jsonElement2 = object22.getValue().getAsJsonObject();
            Vector3i vector3i = this.IRIHCHCOHCRRCHIOORCHRORHOOHIRH(((JsonObject)jsonElement2).get("pos").getAsString());
            ArrayList<Vector3i> arrayList = new ArrayList<Vector3i>();
            for (Object object2 : ((JsonObject)jsonElement2).getAsJsonArray("waypoints")) {
                Object object3 = this.IRIHCHCOHCRRCHIOORCHRORHOOHIRH(((JsonElement)object2).getAsString());
                arrayList.add((Vector3i)object3);
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object object3 : ((JsonObject)jsonElement2).getAsJsonArray("second")) {
                Vector3i vector3i2 = this.IRIHCHCOHCRRCHIOORCHRORHOOHIRH(((JsonElement)object3).getAsString());
                arrayList2.add(vector3i2);
            }
            object2 = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(vector3i, arrayList, arrayList2);
            hashMap.put(string, (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)object2);
        }
        ArrayList arrayList = new ArrayList();
        JsonArray jsonArray = jsonObject.getAsJsonArray("stun");
        for (JsonElement jsonElement2 : jsonArray) {
            arrayList.add(this.IRIHCHCOHCRRCHIOORCHRORHOOHIRH(jsonElement2.getAsString()));
        }
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(hashMap, arrayList);
    }

    private Vector3i IRIHCHCOHCRRCHIOORCHRORHOOHIRH(String string) {
        String[] stringArray = string.split(",");
        int n = Integer.parseInt(stringArray[0]);
        int n2 = Integer.parseInt(stringArray[1]);
        int n3 = Integer.parseInt(stringArray[2]);
        return new Vector3i(n, n2, n3);
    }

    @Override
    public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        return this.RHRIIIOICIOOICOHOIHHIIRORHORIR(jsonElement, type, jsonDeserializationContext);
    }
}

