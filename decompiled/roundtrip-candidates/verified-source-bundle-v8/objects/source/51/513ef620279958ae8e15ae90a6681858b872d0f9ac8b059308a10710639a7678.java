/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.OHICCRROROHOORIOHHOIHIHHIRCOHC;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.joml.Vector3d;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
implements JsonDeserializer<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> {
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OCOIRIOIHHHOOIRICRIOCRORIIOROI(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        HashMap<String, List<Vector3d>> hashMap = new HashMap<String, List<Vector3d>>();
        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
            ArrayList<Vector3d> arrayList = new ArrayList<Vector3d>();
            for (JsonElement jsonElement2 : entry.getValue().getAsJsonArray()) {
                arrayList.add(this.RCRICHIRHOOCRHCRIORCRRRHROHCOI(jsonElement2.getAsJsonObject().get("pos").getAsString()));
            }
            hashMap.put(entry.getKey(), arrayList);
        }
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(hashMap);
    }

    private Vector3d RCRICHIRHOOCRHCRIORCRRRHROHCOI(String string) {
        String[] stringArray = string.split(",");
        double d = Double.parseDouble(stringArray[0]);
        double d2 = Double.parseDouble(stringArray[1]);
        double d3 = Double.parseDouble(stringArray[2]);
        return new Vector3d(d, d2, d3);
    }

    @Override
    public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        return this.OCOIRIOIHHHOOIRICRIOCRORIIOROI(jsonElement, type, jsonDeserializationContext);
    }
}

