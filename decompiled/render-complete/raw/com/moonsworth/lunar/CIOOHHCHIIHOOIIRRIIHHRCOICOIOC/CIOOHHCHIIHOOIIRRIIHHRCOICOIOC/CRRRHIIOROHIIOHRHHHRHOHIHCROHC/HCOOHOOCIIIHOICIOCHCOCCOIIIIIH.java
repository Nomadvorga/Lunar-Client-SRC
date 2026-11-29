/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ROHRORIOICHORHHHCRCIIRRHCCCOIR;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public class HCOOHOOCIIIHOICIOCHCOCCOIIIIIH
implements Serializable {
    private static final long CHROICHIRCIOIRRCRRRHHIRHHORHIO = 1L;
    public static final String IOICIIRIROIRORHCCHHHHICCIIOIRO = "type";
    @SerializedName(value="type")
    private String type;
    public static final String COHCOICHCRIRHRICOIOCOIROOIRCIC = "data";
    @SerializedName(value="data")
    private ROHRORIOICHORHHHCRCIIRRHCCCOIR RCCCHCHRRCIIHRRRHOHHRCHHICRRRI;
    public static final String HORRCIHRRICOHIRCROHHICHHOIHCRR = "__failed_parse";
    @SerializedName(value="__failed_parse")
    private Boolean ORHRRCORORRHIRIHHHICIOORIHOOIR = true;
    public static HashSet<String> ICIRCOCOCIOCCCOHHIHHOIRHICRCHC = new HashSet();
    public static HashSet<String> RHCOROCOCRHCCOHCOHOROIIIRIHCII;

    public HCOOHOOCIIIHOICIOCHCOCCOIIIIIH() {
        super();
    }

    public HCOOHOOCIIIHOICIOCHCOCCOIIIIIH CHHHHCHIOOOCICOIIRCORCIHCRCOII(String string) {
        this.type = string;
        return this;
    }

    @Nonnull
    public String getType() {
        return this.type;
    }

    public void setType(String string) {
        this.type = string;
    }

    public HCOOHOOCIIIHOICIOCHCOCCOIIIIIH CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ROHRORIOICHORHHHCRCIIRRHCCCOIR rOHRORIOICHORHHHCRCIIRRHCCCOIR) {
        this.RCCCHCHRRCIIHRRRHOHHRCHHICRRRI = rOHRORIOICHORHHHCRCIIRRHCCCOIR;
        return this;
    }

    @Nonnull
    public ROHRORIOICHORHHHCRCIIRRHCCCOIR OICOCCIIICRHIRRROCORRIICHOHICR() {
        return this.RCCCHCHRRCIIHRRRHOHHRCHHICRRRI;
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(ROHRORIOICHORHHHCRCIIRRHCCCOIR rOHRORIOICHORHHHCRCIIRRHCCCOIR) {
        this.RCCCHCHRRCIIHRRRHOHHRCHHICRRRI = rOHRORIOICHORHHHCRCIIRRHCCCOIR;
    }

    public HCOOHOOCIIIHOICIOCHCOCCOIIIIIH CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Boolean bl) {
        this.ORHRRCORORRHIRIHHHICIOORIHOOIR = bl;
        return this;
    }

    @Nullable
    public Boolean RHOOHHRCORHRHOOHHCIIHHROHCRCCO() {
        return this.ORHRRCORORRHIRIHHHICIOORIHOOIR;
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Boolean bl) {
        this.ORHRRCORORRHIRIHHHICIOORIHOOIR = bl;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH = (HCOOHOOCIIIHOICIOCHCOCCOIIIIIH)object;
        return Objects.equals(this.type, hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.type) && Objects.equals(this.RCCCHCHRRCIIHRRRHOHHRCHHICRRRI, hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.RCCCHCHRRCIIHRRRHOHHRCHHICRRRI) && Objects.equals(this.ORHRRCORORRHIRIHHHICIOORIHOOIR, hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ORHRRCORORRHIRIHHHICIOORIHOOIR);
    }

    public int hashCode() {
        return Objects.hash(this.type, this.RCCCHCHRRCIIHRRRHOHHRCHHICRRRI, this.ORHRRCORORRHIRIHHHICIOORIHOOIR);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("class GameFailedParseEvent {\n");
        stringBuilder.append("    type: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.type)).append("\n");
        stringBuilder.append("    data: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.RCCCHCHRRCIIHRRRHOHHRCHHICRRRI)).append("\n");
        stringBuilder.append("    failedParse: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.ORHRRCORORRHIRIHHHICIOORIHOOIR)).append("\n");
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
            throw new IllegalArgumentException(String.format("The required field(s) %s in GameFailedParseEvent is not found in the empty JSON string", RHCOROCOCRHCCOHCOHOROIIIRIHCII.toString()));
        }
        Set<Map.Entry<String, JsonElement>> set = jsonElement.getAsJsonObject().entrySet();
        for (Map.Entry<String, JsonElement> entry : set) {
            if (ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.contains(entry.getKey())) continue;
            throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `GameFailedParseEvent` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
        for (String string : RHCOROCOCRHCCOHCOHOROIIIRIHCII) {
            if (jsonElement.getAsJsonObject().get(string) != null) continue;
            throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", string, jsonElement.toString()));
        }
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        if (!jsonObject.get("type").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `type` to be a primitive type in the JSON string but got `%s`", jsonObject.get("type").toString()));
        }
    }

    public static HCOOHOOCIIIHOICIOCHCOCCOIIIIIH IICCRHRCRICCROHHHHHIOHIHICHCRH(String string) {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().fromJson(string, HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.class);
    }

    public String IIOHIHHOIRROOCCRCRIRCRCRCCCRRI() {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().toJson(this);
    }

    static {
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("type");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("data");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("__failed_parse");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII = new HashSet();
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("type");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("data");
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements TypeAdapterFactory {
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        @Override
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
            if (!HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.class.isAssignableFrom(typeToken.getRawType())) {
                return null;
            }
            final TypeAdapter<JsonElement> typeAdapter = gson.getAdapter(JsonElement.class);
            final TypeAdapter<HCOOHOOCIIIHOICIOCHCOCCOIIIIIH> typeAdapter2 = gson.getDelegateAdapter(this, TypeToken.get(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.class));
            return new TypeAdapter<HCOOHOOCIIIHOICIOCHCOCCOIIIIIH>(){

                public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonWriter jsonWriter, HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH) {
                    JsonObject jsonObject = typeAdapter2.toJsonTree(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH).getAsJsonObject();
                    typeAdapter.write(jsonWriter, jsonObject);
                }

                public HCOOHOOCIIIHOICIOCHCOCCOIIIIIH RHRIIIOICIOOICOHOIHHIIRORHORIR(JsonReader jsonReader) {
                    JsonElement jsonElement = (JsonElement)typeAdapter.read(jsonReader);
                    return (HCOOHOOCIIIHOICIOCHCOCCOIIIIIH)typeAdapter2.fromJsonTree(jsonElement);
                }

                @Override
                public /* synthetic */ Object read(JsonReader jsonReader) {
                    return this.RHRIIIOICIOOICOHOIHHIIRORHORIR(jsonReader);
                }

                @Override
                public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonWriter, (HCOOHOOCIIIHOICIOCHCOCCOIIIIIH)object);
                }
            }.nullSafe();
        }
    }
}

