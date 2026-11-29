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
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.annotation.Nonnull;

public class OICHIRCRICRRCCOCCIRIIOCOOHOHCR
implements Serializable {
    private static final long HCOIRORCRIHORORCOHIRROICCCROOO = 1L;
    public static final String OOOCROOHHCIHOIIORRCOIIOHCIROOR = "duration_ms";
    @SerializedName(value="duration_ms")
    private BigDecimal RHOIOHIHROOCRCOOHRHHRHHIOOOOOR;
    public static final String IIRHHOHCRIOHROCHCICCHIRRRCCOOI = "layers";
    @SerializedName(value="layers")
    private List<HHIICHROIRHHCIRCIIOCOOHICCRIOC> layers = new ArrayList<HHIICHROIRHHCIRCIIOCOOHICCRIOC>();
    public static HashSet<String> ICIRCOCOCIOCCCOHHIHHOIRHICRCHC = new HashSet();
    public static HashSet<String> RHCOROCOCRHCCOHCOHOROIIIRIHCII;

    public OICHIRCRICRRCCOCCIRIIOCOOHOHCR() {
        super();
    }

    public OICHIRCRICRRCCOCCIRIIOCOOHOHCR ICOIIRIRRICCHHCCHRIHCHIROCOOHO(BigDecimal bigDecimal) {
        this.RHOIOHIHROOCRCOOHRHHRHHIOOOOOR = bigDecimal;
        return this;
    }

    @Nonnull
    public BigDecimal RCROOCHOCIRIRHCOHOCORRHCRCHIOI() {
        return this.RHOIOHIHROOCRCOOHRHHRHHIOOOOOR;
    }

    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(BigDecimal bigDecimal) {
        this.RHOIOHIHROOCRCOOHRHHRHHIOOOOOR = bigDecimal;
    }

    public OICHIRCRICRRCCOCCIRIIOCOOHOHCR RHRIIIOICIOOICOHOIHHIIRORHORIR(List<HHIICHROIRHHCIRCIIOCOOHICCRIOC> list) {
        this.layers = list;
        return this;
    }

    public OICHIRCRICRRCCOCCIRIIOCOOHOHCR CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HHIICHROIRHHCIRCIIOCOOHICCRIOC hHIICHROIRHHCIRCIIOCOOHICCRIOC) {
        if (this.layers == null) {
            this.layers = new ArrayList<HHIICHROIRHHCIRCIIOCOOHICCRIOC>();
        }
        this.layers.add(hHIICHROIRHHCIRCIIOCOOHICCRIOC);
        return this;
    }

    @Nonnull
    public List<HHIICHROIRHHCIRCIIOCOOHICCRIOC> getLayers() {
        return this.layers;
    }

    public void COIRICIRIIORIRCORHOHICHOHHHRHO(List<HHIICHROIRHHCIRCIIOCOOHICCRIOC> list) {
        this.layers = list;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        OICHIRCRICRRCCOCCIRIIOCOOHOHCR oICHIRCRICRRCCOCCIRIIOCOOHOHCR = (OICHIRCRICRRCCOCCIRIIOCOOHOHCR)object;
        return Objects.equals(this.RHOIOHIHROOCRCOOHRHHRHHIOOOOOR, oICHIRCRICRRCCOCCIRIIOCOOHOHCR.RHOIOHIHROOCRCOOHRHHRHHIOOOOOR) && Objects.equals(this.layers, oICHIRCRICRRCCOCCIRIIOCOOHOHCR.layers);
    }

    public int hashCode() {
        return Objects.hash(this.RHOIOHIHROOCRCOOHRHHRHHIOOOOOR, this.layers);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("class GameRewindEditorTimeline {\n");
        stringBuilder.append("    durationMs: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.RHOIOHIHROOCRCOOHRHHRHHIOOOOOR)).append("\n");
        stringBuilder.append("    layers: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.layers)).append("\n");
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
            throw new IllegalArgumentException(String.format("The required field(s) %s in GameRewindEditorTimeline is not found in the empty JSON string", RHCOROCOCRHCCOHCOHOROIIIRIHCII.toString()));
        }
        Set<Map.Entry<String, JsonElement>> set = jsonElement.getAsJsonObject().entrySet();
        for (Map.Entry<String, JsonElement> entry2 : set) {
            if (ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.contains(entry2.getKey())) continue;
            throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `GameRewindEditorTimeline` properties. JSON: %s", entry2.getKey(), jsonElement.toString()));
        }
        for (String string : RHCOROCOCRHCCOHCOHOROIIIRIHCII) {
            if (jsonElement.getAsJsonObject().get(string) != null) continue;
            throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", string, jsonElement.toString()));
        }
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        if (!jsonObject.get("layers").isJsonArray()) {
            throw new IllegalArgumentException(String.format("Expected the field `layers` to be an array in the JSON string but got `%s`", jsonObject.get("layers").toString()));
        }
        JsonArray jsonArray = jsonObject.getAsJsonArray("layers");
        for (int i = 0; i < jsonArray.size(); ++i) {
            HHIICHROIRHHCIRCIIOCOOHICCRIOC.validateJsonElement(jsonArray.get(i));
        }
    }

    public static OICHIRCRICRRCCOCCIRIIOCOOHOHCR HIOOCCRHRHROOOCIIRHHORORHOOIIH(String string) {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().fromJson(string, OICHIRCRICRRCCOCCIRIIOCOOHOHCR.class);
    }

    public String IIOHIHHOIRROOCCRCRIRCRCRCCCRRI() {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().toJson(this);
    }

    static {
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("duration_ms");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("layers");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII = new HashSet();
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("duration_ms");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("layers");
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements TypeAdapterFactory {
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        @Override
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
            if (!OICHIRCRICRRCCOCCIRIIOCOOHOHCR.class.isAssignableFrom(typeToken.getRawType())) {
                return null;
            }
            final TypeAdapter<JsonElement> typeAdapter = gson.getAdapter(JsonElement.class);
            final TypeAdapter<OICHIRCRICRRCCOCCIRIIOCOOHOHCR> typeAdapter2 = gson.getDelegateAdapter(this, TypeToken.get(OICHIRCRICRRCCOCCIRIIOCOOHOHCR.class));
            return new TypeAdapter<OICHIRCRICRRCCOCCIRIIOCOOHOHCR>(){

                public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonWriter jsonWriter, OICHIRCRICRRCCOCCIRIIOCOOHOHCR oICHIRCRICRRCCOCCIRIIOCOOHOHCR) {
                    JsonObject jsonObject = typeAdapter2.toJsonTree(oICHIRCRICRRCCOCCIRIIOCOOHOHCR).getAsJsonObject();
                    typeAdapter.write(jsonWriter, jsonObject);
                }

                public OICHIRCRICRRCCOCCIRIIOCOOHOHCR HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(JsonReader jsonReader) {
                    JsonElement jsonElement = (JsonElement)typeAdapter.read(jsonReader);
                    return (OICHIRCRICRRCCOCCIRIIOCOOHOHCR)typeAdapter2.fromJsonTree(jsonElement);
                }

                @Override
                public /* synthetic */ Object read(JsonReader jsonReader) {
                    return this.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(jsonReader);
                }

                @Override
                public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonWriter, (OICHIRCRICRRCCOCCIRIIOCOOHOHCR)object);
                }
            }.nullSafe();
        }
    }
}

