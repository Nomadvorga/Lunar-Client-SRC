/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.stream.JsonWriter;
import java.io.StringWriter;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
    }

    public static String jsonToPretty(JsonElement jsonElement) {
        StringWriter stringWriter = new StringWriter();
        JsonWriter jsonWriter = new JsonWriter(stringWriter);
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        jsonWriter.setIndent("    ");
        gson.toJson(jsonElement, jsonWriter);
        return stringWriter.toString();
    }
}

