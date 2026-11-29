/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.annotation.Nonnull;

public class RCORHCHCCORHIOICHIHCOOHHHOOHHH
extends COIRICIRIIORIRCORHOHICHOHHHRHO
implements Serializable {
    private static final long OHCRICOCHIIHIIICHCRRRCIRHIOHOI = 1L;
    public static final String OCRCRCOCCHRRHIHIIIHHRIHIRRRHHH = "type";
    @SerializedName(value="type")
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO ICROCCIRIOHHHHHIRRHCIRHRORCCCH = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.EFFECT;
    public static final String CHOOCCCIRRHRHCHRCORCHCRHORRHOI = "sub_type";
    @SerializedName(value="sub_type")
    private String IRIOIICOCIHIICHCIOCIOIHRHCOIHR;
    public static HashSet<String> ICIRCOCOCIOCCCOHHIHHOIRHICRCHC = new HashSet();
    public static HashSet<String> RHCOROCOCRHCCOHCOHOROIIIRIHCII;

    public RCORHCHCCORHIOICHIHCOOHHHOOHHH() {
        super();
    }

    public RCORHCHCCORHIOICHIHCOOHHHOOHHH CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        this.ICROCCIRIOHHHHHIRRHCIRHRORCCCH = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        return this;
    }

    @Nonnull
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RHCHOIOHIOCRCIHIHHORRHRCHCCHIO() {
        return this.ICROCCIRIOHHHHHIRRHCIRHRORCCCH;
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        this.ICROCCIRIOHHHHHIRRHCIRHRORCCCH = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
    }

    public RCORHCHCCORHIOICHIHCOOHHHOOHHH RCROOCHOCIRIRHCOHOCORRHCRCHIOI(String string) {
        this.IRIOIICOCIHIICHCIOCIOIHRHCOIHR = string;
        return this;
    }

    @Nonnull
    public String getSubType() {
        return this.IRIOIICOCIHIICHCIOCIOIHRHCOIHR;
    }

    public void RRHOROCHIOOIOIIICCOHHHCHOCOCRH(String string) {
        this.IRIOIICOCIHIICHCIOCIOIHRHCOIHR = string;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        RCORHCHCCORHIOICHIHCOOHHHOOHHH rCORHCHCCORHIOICHIHCOOHHHOOHHH = (RCORHCHCCORHIOICHIHCOOHHHOOHHH)object;
        return Objects.equals((Object)this.ICROCCIRIOHHHHHIRRHCIRHRORCCCH, (Object)rCORHCHCCORHIOICHIHCOOHHHOOHHH.ICROCCIRIOHHHHHIRRHCIRHRORCCCH) && Objects.equals(this.IRIOIICOCIHIICHCIOCIOIHRHCOIHR, rCORHCHCCORHIOICHIHCOOHHHOOHHH.IRIOIICOCIHIICHCIOCIOIHRHCOIHR) && super.equals(object);
    }

    @Override
    public int hashCode() {
        return Objects.hash(new Object[]{this.ICROCCIRIOHHHHHIRRHCIRHRORCCCH, this.IRIOIICOCIHIICHCIOCIOIHRHCOIHR, super.hashCode()});
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("class GameRewindLayerEffect {\n");
        stringBuilder.append("    ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(super.toString())).append("\n");
        stringBuilder.append("    type: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI((Object)this.ICROCCIRIOHHHHHIRRHCIRHRORCCCH)).append("\n");
        stringBuilder.append("    subType: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.IRIOIICOCIHIICHCIOCIOIHRHCOIHR)).append("\n");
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
            throw new IllegalArgumentException(String.format("The required field(s) %s in GameRewindLayerEffect is not found in the empty JSON string", RHCOROCOCRHCCOHCOHOROIIIRIHCII.toString()));
        }
        Set<Map.Entry<String, JsonElement>> set = jsonElement.getAsJsonObject().entrySet();
        for (Map.Entry<String, JsonElement> entry : set) {
            if (ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.contains(entry.getKey())) continue;
            throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `GameRewindLayerEffect` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
        for (String string : RHCOROCOCRHCCOHCOHOROIIIRIHCII) {
            if (jsonElement.getAsJsonObject().get(string) != null) continue;
            throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", string, jsonElement.toString()));
        }
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        if (!jsonObject.get("type").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `type` to be a primitive type in the JSON string but got `%s`", jsonObject.get("type").toString()));
        }
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.validateJsonElement(jsonObject.get("type"));
        if (!jsonObject.get("sub_type").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `sub_type` to be a primitive type in the JSON string but got `%s`", jsonObject.get("sub_type").toString()));
        }
    }

    public static RCORHCHCCORHIOICHIHCOOHHHOOHHH HIHRCOCCIOCIIRIOOIIIRHCCCRHHCI(String string) {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().fromJson(string, RCORHCHCCORHIOICHIHCOOHHHOOHHH.class);
    }

    @Override
    public String IIOHIHHOIRROOCCRCRIRCRCRCCCRRI() {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().toJson(this);
    }

    static {
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("duration_ms");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("properties");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("type");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("sub_type");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII = new HashSet();
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("type");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("sub_type");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("duration_ms");
    }

    @JsonAdapter(value=CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class)
    public static enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
        EFFECT("effect");

        private String value;

        private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string2) {
            this.value = string2;
        }

        public String getValue() {
            return this.value;
        }

        public String toString() {
            return String.valueOf(this.value);
        }

        public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO fromValue(String string) {
            for (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO : OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.values()) {
                if (!oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.value.equals(string)) continue;
                return oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
            }
            throw new IllegalArgumentException("Unexpected value '" + string + "'");
        }

        public static void validateJsonElement(JsonElement jsonElement) {
            String string = jsonElement.getAsString();
            OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.fromValue(string);
        }

        static {
        }

        public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
        extends TypeAdapter<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> {
            public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
                super();
            }

            public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonWriter jsonWriter, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
                jsonWriter.value(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getValue());
            }

            public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CCHRCIIOCOOCHICHORRHRRORCHOIOH(JsonReader jsonReader) {
                String string = jsonReader.nextString();
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.fromValue(string);
            }

            @Override
            public /* synthetic */ Object read(JsonReader jsonReader) {
                return this.CCHRCIIOCOOCHICHORRHRRORCHOIOH(jsonReader);
            }

            @Override
            public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonWriter, (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)((Object)object));
            }
        }
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements TypeAdapterFactory {
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        @Override
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
            if (!RCORHCHCCORHIOICHIHCOOHHHOOHHH.class.isAssignableFrom(typeToken.getRawType())) {
                return null;
            }
            final TypeAdapter<JsonElement> typeAdapter = gson.getAdapter(JsonElement.class);
            final TypeAdapter<RCORHCHCCORHIOICHIHCOOHHHOOHHH> typeAdapter2 = gson.getDelegateAdapter(this, TypeToken.get(RCORHCHCCORHIOICHIHCOOHHHOOHHH.class));
            return new TypeAdapter<RCORHCHCCORHIOICHIHCOOHHHOOHHH>(){

                public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonWriter jsonWriter, RCORHCHCCORHIOICHIHCOOHHHOOHHH rCORHCHCCORHIOICHIHCOOHHHOOHHH) {
                    JsonObject jsonObject = typeAdapter2.toJsonTree(rCORHCHCCORHIOICHIHCOOHHHOOHHH).getAsJsonObject();
                    typeAdapter.write(jsonWriter, jsonObject);
                }

                public RCORHCHCCORHIOICHIHCOOHHHOOHHH RCRCIRCCHIIHOCCRRICHICCCRHRHIH(JsonReader jsonReader) {
                    JsonElement jsonElement = (JsonElement)typeAdapter.read(jsonReader);
                    return (RCORHCHCCORHIOICHIHCOOHHHOOHHH)typeAdapter2.fromJsonTree(jsonElement);
                }

                @Override
                public /* synthetic */ Object read(JsonReader jsonReader) {
                    return this.RCRCIRCCHIIHOCCRRICHICCCRHRHIH(jsonReader);
                }

                @Override
                public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonWriter, (RCORHCHCCORHIOICHIHCOOHHHOOHHH)object);
                }
            }.nullSafe();
        }
    }
}

