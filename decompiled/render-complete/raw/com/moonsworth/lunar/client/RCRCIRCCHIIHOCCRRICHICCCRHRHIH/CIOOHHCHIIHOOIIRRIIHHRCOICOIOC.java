/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.RCRCIRCCHIIHOCCRRICHICCCRHRHIH;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.time.LocalDate;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends TypeAdapter<LocalDate> {
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonWriter jsonWriter, LocalDate localDate) {
        jsonWriter.value(localDate.toString());
    }

    public LocalDate OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(JsonReader jsonReader) {
        return LocalDate.parse(jsonReader.nextString());
    }

    @Override
    public /* synthetic */ Object read(JsonReader jsonReader) {
        return this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(jsonReader);
    }

    @Override
    public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonWriter, (LocalDate)object);
    }
}

