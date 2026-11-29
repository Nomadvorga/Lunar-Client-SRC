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
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.annotation.Nonnull;

public class OCOIRIOIHHHOOIRICRIOCRORIIOROI
implements Serializable {
    private static final long CRHRIOHIHHRIIRHRRIHOHIHHORCRII = 1L;
    public static final String RCCCIRROIHCICICHHIOHORCRIRCCIC = "channels";
    @SerializedName(value="channels")
    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HCCIHHCHOCIRIHIIRIICRROCCRCICC;
    public static final String IOORIHRIIORRHHORHRRHIIIHOIRRCC = "frequency";
    @SerializedName(value="frequency")
    private BigDecimal RHHOCRRIHIRORIORIRRCHOOHORCICI;
    public static HashSet<String> ICIRCOCOCIOCCCOHHIHHOIRHICRCHC = new HashSet();
    public static HashSet<String> RHCOROCOCRHCCOHCOHOROIIIRIHCII;

    public OCOIRIOIHHHOOIRICRIOCRORIIOROI() {
        super();
    }

    public OCOIRIOIHHHOOIRICRIOCRORIIOROI CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        this.HCCIHHCHOCIRIHIIRIICRROCCRCICC = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        return this;
    }

    @Nonnull
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HRIHCRHHRICRORRIRORRCCOHHCIOCR() {
        return this.HCCIHHCHOCIRIHIIRIICRROCCRCICC;
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        this.HCCIHHCHOCIRIHIIRIICRROCCRCICC = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    public OCOIRIOIHHHOOIRICRIOCRORIIOROI HRIIORRRCCIIHRRIOHOHHIHROCIOHI(BigDecimal bigDecimal) {
        this.RHHOCRRIHIRORIORIRRCHOOHORCICI = bigDecimal;
        return this;
    }

    @Nonnull
    public BigDecimal ICRHHCCCCORROROOCRCIROCCRHHCCR() {
        return this.RHHOCRRIHIRORIORIRRCHOOHORCICI;
    }

    public void OOOIOHCCCRHHIIRHHIORRIOIRORICO(BigDecimal bigDecimal) {
        this.RHHOCRRIHIRORIORIRRCHOOHORCICI = bigDecimal;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        OCOIRIOIHHHOOIRICRIOCRORIIOROI oCOIRIOIHHHOOIRICRIOCRORIIOROI = (OCOIRIOIHHHOOIRICRIOCRORIIOROI)object;
        return Objects.equals((Object)this.HCCIHHCHOCIRIHIIRIICRROCCRCICC, (Object)oCOIRIOIHHHOOIRICRIOCRORIIOROI.HCCIHHCHOCIRIHIIRIICRROCCRCICC) && Objects.equals(this.RHHOCRRIHIRORIORIRRCHOOHORCICI, oCOIRIOIHHHOOIRICRIOCRORIIOROI.RHHOCRRIHIRORIORIRRCHOOHORCICI);
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.HCCIHHCHOCIRIHIIRIICRROCCRCICC, this.RHHOCRRIHIRORIORIRRCHOOHORCICI});
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("class GameRewindExportAudio {\n");
        stringBuilder.append("    channels: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI((Object)this.HCCIHHCHOCIRIHIIRIICRROCCRCICC)).append("\n");
        stringBuilder.append("    frequency: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI((Object)this.RHHOCRRIHIRORIORIRRCHOOHORCICI)).append("\n");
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
            throw new IllegalArgumentException(String.format("The required field(s) %s in GameRewindExportAudio is not found in the empty JSON string", RHCOROCOCRHCCOHCOHOROIIIRIHCII.toString()));
        }
        Set<Map.Entry<String, JsonElement>> set = jsonElement.getAsJsonObject().entrySet();
        for (Map.Entry<String, JsonElement> entry : set) {
            if (ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.contains(entry.getKey())) continue;
            throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `GameRewindExportAudio` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
        for (String string : RHCOROCOCRHCCOHCOHOROIIIRIHCII) {
            if (jsonElement.getAsJsonObject().get(string) != null) continue;
            throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", string, jsonElement.toString()));
        }
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        if (!jsonObject.get("channels").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `channels` to be a primitive type in the JSON string but got `%s`", jsonObject.get("channels").toString()));
        }
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.validateJsonElement(jsonObject.get("channels"));
    }

    public static OCOIRIOIHHHOOIRICRIOCRORIIOROI OICOCCIIICRHIRRROCORRIICHOHICR(String string) {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().fromJson(string, OCOIRIOIHHHOOIRICRIOCRORIIOROI.class);
    }

    public String IIOHIHHOIRROOCCRCRIRCRCRCCCRRI() {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().toJson(this);
    }

    static {
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("channels");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("frequency");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII = new HashSet();
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("channels");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("frequency");
    }

    @JsonAdapter(value=CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class)
    public static enum com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OCOIRIOIHHHOOIRICRIOCRORIIOROI$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        MONO("mono"),
        STEREO("stereo");

        private String value;

        private com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OCOIRIOIHHHOOIRICRIOCRORIIOROI$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string2) {
            this.value = string2;
        }

        public String getValue() {
            return this.value;
        }

        public String toString() {
            return String.valueOf(this.value);
        }

        public static com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OCOIRIOIHHHOOIRICRIOCRORIIOROI$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC fromValue(String string) {
            for (com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OCOIRIOIHHHOOIRICRIOCRORIIOROI$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OCOIRIOIHHHOOIRICRIOCRORIIOROI$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.values()) {
                if (!cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.value.equals(string)) continue;
                return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
            }
            throw new IllegalArgumentException("Unexpected value '" + string + "'");
        }

        public static void validateJsonElement(JsonElement jsonElement) {
            String string = jsonElement.getAsString();
            com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OCOIRIOIHHHOOIRICRIOCRORIIOROI$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.fromValue(string);
        }

        static {
        }

        public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
        extends TypeAdapter<com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OCOIRIOIHHHOOIRICRIOCRORIIOROI$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> {
            public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
                super();
            }

            public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonWriter jsonWriter, com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OCOIRIOIHHHOOIRICRIOCRORIIOROI$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
                jsonWriter.value(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getValue());
            }

            public com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OCOIRIOIHHHOOIRICRIOCRORIIOROI$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RCORHCHCCORHIOICHIHCOOHHHOOHHH(JsonReader jsonReader) {
                String string = jsonReader.nextString();
                return com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OCOIRIOIHHHOOIRICRIOCRORIIOROI$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.fromValue(string);
            }

            @Override
            public /* synthetic */ Object read(JsonReader jsonReader) {
                return this.RCORHCHCCORHIOICHIHCOOHHHOOHHH(jsonReader);
            }

            @Override
            public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonWriter, (com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OCOIRIOIHHHOOIRICRIOCRORIIOROI$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)((Object)object));
            }
        }
    }

    public static class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    implements TypeAdapterFactory {
        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
            super();
        }

        @Override
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
            if (!OCOIRIOIHHHOOIRICRIOCRORIIOROI.class.isAssignableFrom(typeToken.getRawType())) {
                return null;
            }
            final TypeAdapter<JsonElement> typeAdapter = gson.getAdapter(JsonElement.class);
            final TypeAdapter<OCOIRIOIHHHOOIRICRIOCRORIIOROI> typeAdapter2 = gson.getDelegateAdapter(this, TypeToken.get(OCOIRIOIHHHOOIRICRIOCRORIIOROI.class));
            return new TypeAdapter<OCOIRIOIHHHOOIRICRIOCRORIIOROI>(){

                public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonWriter jsonWriter, OCOIRIOIHHHOOIRICRIOCRORIIOROI oCOIRIOIHHHOOIRICRIOCRORIIOROI) {
                    JsonObject jsonObject = typeAdapter2.toJsonTree(oCOIRIOIHHHOOIRICRIOCRORIIOROI).getAsJsonObject();
                    typeAdapter.write(jsonWriter, jsonObject);
                }

                public OCOIRIOIHHHOOIRICRIOCRORIIOROI HRHHIHCRCCIORIOOIIHROOIIRHIOHH(JsonReader jsonReader) {
                    JsonElement jsonElement = (JsonElement)typeAdapter.read(jsonReader);
                    return (OCOIRIOIHHHOOIRICRIOCRORIIOROI)typeAdapter2.fromJsonTree(jsonElement);
                }

                @Override
                public /* synthetic */ Object read(JsonReader jsonReader) {
                    return this.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(jsonReader);
                }

                @Override
                public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonWriter, (OCOIRIOIHHHOOIRICRIOCRORIIOROI)object);
                }
            }.nullSafe();
        }
    }
}

