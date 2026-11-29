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
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CORCRIRHROCICICHRHCIRCIHRHCIIO;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.annotation.Nonnull;

public class ORRHOCCIOCCOHRHRRCRHRCROROCIOI
implements com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO,
Serializable {
    private static final long IHOCHHICHCCRRCOOOCICIIRCCORHIH = 1L;
    public static final String IHCIHCOOIRHOCCIIRCCRCIIHCRRROH = "type";
    @SerializedName(value="type")
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HRICHORICCCRCCHOICIRRHOROORIHI = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.REWIND_PROJECT_EXPORT;
    public static final String OCHCHHRHHCIIIHRHIROOIHRCIRIHHI = "data";
    @SerializedName(value="data")
    private CORCRIRHROCICICHRHCIRCIHRHCIIO RICIHHRRRHIOIRRIIHOORICHICIORC;
    public static HashSet<String> ICIRCOCOCIOCCCOHHIHHOIRHICRCHC = new HashSet();
    public static HashSet<String> RHCOROCOCRHCCOHCOHOROIIIRIHCII;

    public ORRHOCCIOCCOHRHRRCRHRCROROCIOI() {
        super();
    }

    public ORRHOCCIOCCOHRHRRCRHRCROROCIOI CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        this.HRICHORICCCRCCHOICIRRHOROORIHI = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        return this;
    }

    @Nonnull
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RRRRHORCHIICOCRIOCHIIOCIIRHIOH() {
        return this.HRICHORICCCRCCHOICIRRHOROORIHI;
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        this.HRICHORICCCRCCHOICIRRHOROORIHI = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
    }

    public ORRHOCCIOCCOHRHRRCRHRCROROCIOI CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CORCRIRHROCICICHRHCIRCIHRHCIIO cORCRIRHROCICICHRHCIRCIHRHCIIO) {
        this.RICIHHRRRHIOIRRIIHOORICHICIORC = cORCRIRHROCICICHRHCIRCIHRHCIIO;
        return this;
    }

    @Nonnull
    public CORCRIRHROCICICHRHCIRCIHRHCIIO OCHHHRRRHHRIRCRCOCIIHCRRIRIRRH() {
        return this.RICIHHRRRHIOIRRIIHOORICHICIORC;
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CORCRIRHROCICICHRHCIRCIHRHCIIO cORCRIRHROCICICHRHCIRCIHRHCIIO) {
        this.RICIHHRRRHIOIRRIIHOORICHICIORC = cORCRIRHROCICICHRHCIRCIHRHCIIO;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        ORRHOCCIOCCOHRHRRCRHRCROROCIOI oRRHOCCIOCCOHRHRRCRHRCROROCIOI = (ORRHOCCIOCCOHRHRRCRHRCROROCIOI)object;
        return Objects.equals((Object)this.HRICHORICCCRCCHOICIRRHOROORIHI, (Object)oRRHOCCIOCCOHRHRRCRHRCROROCIOI.HRICHORICCCRCCHOICIRRHOROORIHI) && Objects.equals(this.RICIHHRRRHIOIRRIIHOORICHICIORC, oRRHOCCIOCCOHRHRRCRHRCROROCIOI.RICIHHRRRHIOIRRIIHOORICHICIORC);
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.HRICHORICCCRCCHOICIRRHOROORIHI, this.RICIHHRRRHIOIRRIIHOORICHICIORC});
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("class GameRewindProjectExportEvent {\n");
        stringBuilder.append("    type: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI((Object)this.HRICHORICCCRCCHOICIRRHOROORIHI)).append("\n");
        stringBuilder.append("    data: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.RICIHHRRRHIOIRRIIHOORICHICIORC)).append("\n");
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
            throw new IllegalArgumentException(String.format("The required field(s) %s in GameRewindProjectExportEvent is not found in the empty JSON string", RHCOROCOCRHCCOHCOHOROIIIRIHCII.toString()));
        }
        Set<Map.Entry<String, JsonElement>> set = jsonElement.getAsJsonObject().entrySet();
        for (Map.Entry<String, JsonElement> entry : set) {
            if (ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.contains(entry.getKey())) continue;
            throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `GameRewindProjectExportEvent` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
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
        CORCRIRHROCICICHRHCIRCIHRHCIIO.validateJsonElement(jsonObject.get("data"));
    }

    public static ORRHOCCIOCCOHRHRRCRHRCROROCIOI RRCOHHOROHOIOHORRROIHCOCRRHROR(String string) {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().fromJson(string, ORRHOCCIOCCOHRHRRCRHRCROROCIOI.class);
    }

    public String IIOHIHHOIRROOCCRCRIRCRCRCCCRRI() {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().toJson(this);
    }

    @Override
    public com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HHOROIOROHOCRHCRCCCHORRCIORIRI() {
        return this.OCHHHRRRHHRIRCRCOCIIHCRRIRIRRH();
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
        REWIND_PROJECT_EXPORT("rewind.project.export");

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

            public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO COCRHOOHOCCIIRORRHHCRCHOHHCHCI(JsonReader jsonReader) {
                String string = jsonReader.nextString();
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.fromValue(string);
            }

            @Override
            public /* synthetic */ Object read(JsonReader jsonReader) {
                return this.COCRHOOHOCCIIRORRHHCRCHOHHCHCI(jsonReader);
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
            if (!ORRHOCCIOCCOHRHRRCRHRCROROCIOI.class.isAssignableFrom(typeToken.getRawType())) {
                return null;
            }
            final TypeAdapter<JsonElement> typeAdapter = gson.getAdapter(JsonElement.class);
            final TypeAdapter<ORRHOCCIOCCOHRHRRCRHRCROROCIOI> typeAdapter2 = gson.getDelegateAdapter(this, TypeToken.get(ORRHOCCIOCCOHRHRRCRHRCROROCIOI.class));
            return new TypeAdapter<ORRHOCCIOCCOHRHRRCRHRCROROCIOI>(){

                public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonWriter jsonWriter, ORRHOCCIOCCOHRHRRCRHRCROROCIOI oRRHOCCIOCCOHRHRRCRHRCROROCIOI) {
                    JsonObject jsonObject = typeAdapter2.toJsonTree(oRRHOCCIOCCOHRHRRCRHRCROROCIOI).getAsJsonObject();
                    typeAdapter.write(jsonWriter, jsonObject);
                }

                public ORRHOCCIOCCOHRHRRCRHRCROROCIOI ORHHHIOORROROCCHCIRHHCIHHHIHRC(JsonReader jsonReader) {
                    JsonElement jsonElement = (JsonElement)typeAdapter.read(jsonReader);
                    return (ORRHOCCIOCCOHRHRRCRHRCROROCIOI)typeAdapter2.fromJsonTree(jsonElement);
                }

                @Override
                public /* synthetic */ Object read(JsonReader jsonReader) {
                    return this.ORHHHIOORROROCCHCIRHHCIHHHIHRC(jsonReader);
                }

                @Override
                public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonWriter, (ORRHOCCIOCCOHRHRRCRHRCROROCIOI)object);
                }
            }.nullSafe();
        }
    }
}

