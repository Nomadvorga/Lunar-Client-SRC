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
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.annotation.Nonnull;

public class HRCICCIHHCRCROOIHHCIIHRHOIHOOI
implements com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO,
Serializable {
    private static final long IRCHIHOOCHHRCORCIHIOIOROOHOOIC = 1L;
    public static final String ROIHIRCRIOIIIOCHOCORIIICHOIRHR = "type";
    @SerializedName(value="type")
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RIHIRCIIIRHRHHCOOHCCOCOHCCOOHI = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.REWIND_LAYER_ADD;
    public static final String HIOIICCICIOICOHOICHOHHOCICHHHO = "data";
    @SerializedName(value="data")
    private IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH HHICROOCIRCHRCCOOOICIRRHCHOIRC;
    public static HashSet<String> ICIRCOCOCIOCCCOHHIHHOIRHICRCHC = new HashSet();
    public static HashSet<String> RHCOROCOCRHCCOHCOHOROIIIRIHCII;

    public HRCICCIHHCRCROOIHHCIIHRHOIHOOI() {
        super();
    }

    public HRCICCIHHCRCROOIHHCIIHRHOIHOOI CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        this.RIHIRCIIIRHRHHCOOHCCOCOHCCOOHI = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        return this;
    }

    @Nonnull
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HHHIRIIOCCHHRORHCOCROIHCOCIHRI() {
        return this.RIHIRCIIIRHRHHCOOHCCOCOHCCOOHI;
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        this.RIHIRCIIIRHRHHCOOHCCOCOHCCOOHI = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
    }

    public HRCICCIHHCRCROOIHHCIIHRHOIHOOI CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH iOIHHCOIHRCIOHIHCOHIIHCRHHRCOH) {
        this.HHICROOCIRCHRCCOOOICIRRHCHOIRC = iOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;
        return this;
    }

    @Nonnull
    public IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH HHCOHRHHHOICHORIHROCHRROOHRIHI() {
        return this.HHICROOCIRCHRCCOOOICIRRHCHOIRC;
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH iOIHHCOIHRCIOHIHCOHIIHCRHHRCOH) {
        this.HHICROOCIRCHRCCOOOICIRRHCHOIRC = iOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        HRCICCIHHCRCROOIHHCIIHRHOIHOOI hRCICCIHHCRCROOIHHCIIHRHOIHOOI = (HRCICCIHHCRCROOIHHCIIHRHOIHOOI)object;
        return Objects.equals((Object)this.RIHIRCIIIRHRHHCOOHCCOCOHCCOOHI, (Object)hRCICCIHHCRCROOIHHCIIHRHOIHOOI.RIHIRCIIIRHRHHCOOHCCOCOHCCOOHI) && Objects.equals(this.HHICROOCIRCHRCCOOOICIRRHCHOIRC, hRCICCIHHCRCROOIHHCIIHRHOIHOOI.HHICROOCIRCHRCCOOOICIRRHCHOIRC);
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.RIHIRCIIIRHRHHCOOHCCOCOHCCOOHI, this.HHICROOCIRCHRCCOOOICIRRHCHOIRC});
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("class GameRewindLayerAddEvent {\n");
        stringBuilder.append("    type: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI((Object)this.RIHIRCIIIRHRHHCOOHCCOCOHCCOOHI)).append("\n");
        stringBuilder.append("    data: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.HHICROOCIRCHRCCOOOICIRRHCHOIRC)).append("\n");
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
            throw new IllegalArgumentException(String.format("The required field(s) %s in GameRewindLayerAddEvent is not found in the empty JSON string", RHCOROCOCRHCCOHCOHOROIIIRIHCII.toString()));
        }
        Set<Map.Entry<String, JsonElement>> set = jsonElement.getAsJsonObject().entrySet();
        for (Map.Entry<String, JsonElement> entry : set) {
            if (ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.contains(entry.getKey())) continue;
            throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `GameRewindLayerAddEvent` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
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
        IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.validateJsonElement(jsonObject.get("data"));
    }

    public static HRCICCIHHCRCROOIHHCIIHRHOIHOOI RRHORHCIOHOROIIHCHRCHHICRIRROO(String string) {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().fromJson(string, HRCICCIHHCRCROOIHHCIIHRHOIHOOI.class);
    }

    public String IIOHIHHOIRROOCCRCRIRCRCRCCCRRI() {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().toJson(this);
    }

    @Override
    public com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HHOROIOROHOCRHCRCCCHORRCIORIRI() {
        return this.HHCOHRHHHOICHORIHROCHRROOHRIHI();
    }

    static {
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("type");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("data");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII = new HashSet();
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("type");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("data");
    }

    @JsonAdapter(value=CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class)
    public static enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
        REWIND_LAYER_ADD("rewind.layer.add");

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

            public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CICIOCIOOCROCIORCRHOHHRRIOOHHI(JsonReader jsonReader) {
                String string = jsonReader.nextString();
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.fromValue(string);
            }

            @Override
            public /* synthetic */ Object read(JsonReader jsonReader) {
                return this.CICIOCIOOCROCIORCRHOHHRRIOOHHI(jsonReader);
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
            if (!HRCICCIHHCRCROOIHHCIIHRHOIHOOI.class.isAssignableFrom(typeToken.getRawType())) {
                return null;
            }
            final TypeAdapter<JsonElement> typeAdapter = gson.getAdapter(JsonElement.class);
            final TypeAdapter<HRCICCIHHCRCROOIHHCIIHRHOIHOOI> typeAdapter2 = gson.getDelegateAdapter(this, TypeToken.get(HRCICCIHHCRCROOIHHCIIHRHOIHOOI.class));
            return new TypeAdapter<HRCICCIHHCRCROOIHHCIIHRHOIHOOI>(){

                public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonWriter jsonWriter, HRCICCIHHCRCROOIHHCIIHRHOIHOOI hRCICCIHHCRCROOIHHCIIHRHOIHOOI) {
                    JsonObject jsonObject = typeAdapter2.toJsonTree(hRCICCIHHCRCROOIHHCIIHRHOIHOOI).getAsJsonObject();
                    typeAdapter.write(jsonWriter, jsonObject);
                }

                public HRCICCIHHCRCROOIHHCIIHRHOIHOOI ORROHCOIIRHIHRRRICICIHOOCIOIRO(JsonReader jsonReader) {
                    JsonElement jsonElement = (JsonElement)typeAdapter.read(jsonReader);
                    return (HRCICCIHHCRCROOIHHCIIHRHOIHOOI)typeAdapter2.fromJsonTree(jsonElement);
                }

                @Override
                public /* synthetic */ Object read(JsonReader jsonReader) {
                    return this.ORROHCOIIRHIHRRRICICIHOOCIOIRO(jsonReader);
                }

                @Override
                public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonWriter, (HRCICCIHHCRCROOIHHCIIHRHOIHOOI)object);
                }
            }.nullSafe();
        }
    }
}

