/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.annotation.Nonnull;

public class COCIOCRRHIIRIROIHICIROOIIHCHIR
implements Serializable {
    private static final long IHRHRICROCIOROHHHOHIIOIIRIRCRI = 1L;
    public static final String RHICOHHOOOORRICHCHCCOICIORCCHO = "events";
    @SerializedName(value="events")
    private List<RRHICHRIRRRCORIIIOICHIOIROCCRO> IOORCIHOHCHHHIIIIHHIHRHORICOCR = new ArrayList<RRHICHRIRRRCORIIIOICHIOIROCCRO>();
    public static HashSet<String> ICIRCOCOCIOCCCOHHIHHOIRHICRCHC = new HashSet();
    public static HashSet<String> RHCOROCOCRHCCOHCOHOROIIIRIHCII;

    public COCIOCRRHIIRIROIHICIROOIIHCHIR() {
        super();
    }

    public COCIOCRRHIIRIROIHICIROOIIHCHIR OHICCRROROHOORIOHHOIHIHHIRCOHC(List<RRHICHRIRRRCORIIIOICHIOIROCCRO> list) {
        this.IOORCIHOHCHHHIIIIHHIHRHORICOCR = list;
        return this;
    }

    public COCIOCRRHIIRIROIHICIROOIIHCHIR CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RRHICHRIRRRCORIIIOICHIOIROCCRO rRHICHRIRRRCORIIIOICHIOIROCCRO) {
        if (this.IOORCIHOHCHHHIIIIHHIHRHORICOCR == null) {
            this.IOORCIHOHCHHHIIIIHHIHRHORICOCR = new ArrayList<RRHICHRIRRRCORIIIOICHIOIROCCRO>();
        }
        this.IOORCIHOHCHHHIIIIHHIHRHORICOCR.add(rRHICHRIRRRCORIIIOICHIOIROCCRO);
        return this;
    }

    @Nonnull
    public List<RRHICHRIRRRCORIIIOICHIOIROCCRO> getEvents() {
        return this.IOORCIHOHCHHHIIIIHHIHRHORICOCR;
    }

    public void OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(List<RRHICHRIRRRCORIIIOICHIOIROCCRO> list) {
        this.IOORCIHOHCHHHIIIIHHIHRHORICOCR = list;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        COCIOCRRHIIRIROIHICIROOIIHCHIR cOCIOCRRHIIRIROIHICIROOIIHCHIR = (COCIOCRRHIIRIROIHICIROOIIHCHIR)object;
        return Objects.equals(this.IOORCIHOHCHHHIIIIHHIHRHORICOCR, cOCIOCRRHIIRIROIHICIROOIIHCHIR.IOORCIHOHCHHHIIIIHHIHRHORICOCR);
    }

    public int hashCode() {
        return Objects.hash(this.IOORCIHOHCHHHIIIIHHIHRHORICOCR);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("class GameEventBatchPostRequest {\n");
        stringBuilder.append("    events: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.IOORCIHOHCHHHIIIIHHIHRHORICOCR)).append("\n");
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    private String HRIIORRRCCIIHRRIOHOHHIHROCIOHI(Object object) {
        if (object == null) {
            return "null";
        }
        return object.toString().replace("\n", "\n    ");
    }

    public static void validateJsonElement(JsonElement jsonElement) {
        if (jsonElement == null && !RHCOROCOCRHCCOHCOHOROIIIRIHCII.isEmpty()) {
            throw new IllegalArgumentException(String.format("The required field(s) %s in GameEventBatchPostRequest is not found in the empty JSON string", RHCOROCOCRHCCOHCOHOROIIIRIHCII.toString()));
        }
        Set<Map.Entry<String, JsonElement>> set = jsonElement.getAsJsonObject().entrySet();
        for (Map.Entry<String, JsonElement> entry2 : set) {
            if (ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.contains(entry2.getKey())) continue;
            throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `GameEventBatchPostRequest` properties. JSON: %s", entry2.getKey(), jsonElement.toString()));
        }
        for (String string : RHCOROCOCRHCCOHCOHOROIIIRIHCII) {
            if (jsonElement.getAsJsonObject().get(string) != null) continue;
            throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", string, jsonElement.toString()));
        }
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        if (!jsonObject.get("events").isJsonArray()) {
            throw new IllegalArgumentException(String.format("Expected the field `events` to be an array in the JSON string but got `%s`", jsonObject.get("events").toString()));
        }
        JsonArray jsonArray = jsonObject.getAsJsonArray("events");
        for (int i = 0; i < jsonArray.size(); ++i) {
            RRHICHRIRRRCORIIIOICHIOIROCCRO.validateJsonElement(jsonArray.get(i));
        }
    }

    public static COCIOCRRHIIRIROIHICIROOIIHCHIR CCOCHOIHHOORHCHRHHRHORROIORICR(String string) {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().fromJson(string, COCIOCRRHIIRIROIHICIROOIIHCHIR.class);
    }

    public String IIOHIHHOIRROOCCRCRIRCRCRCCCRRI() {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().toJson(this);
    }

    static {
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("events");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII = new HashSet();
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("events");
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements TypeAdapterFactory {
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        @Override
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
            if (!COCIOCRRHIIRIROIHICIROOIIHCHIR.class.isAssignableFrom(typeToken.getRawType())) {
                return null;
            }
            final TypeAdapter<JsonElement> typeAdapter = gson.getAdapter(JsonElement.class);
            final TypeAdapter<COCIOCRRHIIRIROIHICIROOIIHCHIR> typeAdapter2 = gson.getDelegateAdapter(this, TypeToken.get(COCIOCRRHIIRIROIHICIROOIIHCHIR.class));
            return new TypeAdapter<COCIOCRRHIIRIROIHICIROOIIHCHIR>(){

                public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonWriter jsonWriter, COCIOCRRHIIRIROIHICIROOIIHCHIR cOCIOCRRHIIRIROIHICIROOIIHCHIR) {
                    JsonObject jsonObject = typeAdapter2.toJsonTree(cOCIOCRRHIIRIROIHICIROOIIHCHIR).getAsJsonObject();
                    typeAdapter.write(jsonWriter, jsonObject);
                }

                public COCIOCRRHIIRIROIHICIROOIIHCHIR COOCOOOHIOOOOCHRIRIRORHOHIOCHR(JsonReader jsonReader) {
                    JsonElement jsonElement = (JsonElement)typeAdapter.read(jsonReader);
                    return (COCIOCRRHIIRIROIHICIROOIIHCHIR)typeAdapter2.fromJsonTree(jsonElement);
                }

                @Override
                public /* synthetic */ Object read(JsonReader jsonReader) {
                    return this.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(jsonReader);
                }

                @Override
                public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonWriter, (COCIOCRRHIIRIROIHICIROOIIHCHIR)object);
                }
            }.nullSafe();
        }
    }
}

