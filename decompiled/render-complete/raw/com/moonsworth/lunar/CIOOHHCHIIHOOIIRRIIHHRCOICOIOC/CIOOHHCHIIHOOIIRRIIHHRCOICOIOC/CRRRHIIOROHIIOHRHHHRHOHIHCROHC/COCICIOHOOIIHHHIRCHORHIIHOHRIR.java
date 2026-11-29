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
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public class COCICIOHOOIIHHHIRCHORHIIHOHRIR
implements Serializable {
    private static final long RRCORHCRIHIHRIHCHOROHRCIIRHCOR = 1L;
    public static final String IIHOIOHHHHRCHOIHORHCROOICCOORC = "type";
    @SerializedName(value="type")
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OHCOCHHHIRCCRCOIHIIROORRIHRRHR;
    public static final String CROHIICRHROROICCHOIROICICHIHHC = "name";
    @SerializedName(value="name")
    private String name;
    public static final String IOHCCRORIHHICIICCRRRIIIRHHOICC = "ip";
    @SerializedName(value="ip")
    private String ip;
    public static final String IIIHOROOCIHCCRCHHRCOCRRCICIICR = "server_mappings_id";
    @SerializedName(value="server_mappings_id")
    private String OOCOICCCRHRHHORIIOOOHCHROROOCI;
    public static final String HRHHROOCOHCOCIHCCCCCIRCIORRHIO = "live_experience_id";
    @SerializedName(value="live_experience_id")
    private String IRIRRCORCORRCCIROIIRIRRORHCRII;
    public static HashSet<String> ICIRCOCOCIOCCCOHHIHHOIRHICRCHC = new HashSet();
    public static HashSet<String> RHCOROCOCRHCCOHCOHOROIIIRIHCII;

    public COCICIOHOOIIHHHIRCHORHIIHOHRIR() {
        super();
    }

    public COCICIOHOOIIHHHIRCHORHIIHOHRIR CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        this.OHCOCHHHIRCCRCOIHIIROORRIHRRHR = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        return this;
    }

    @Nonnull
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RORCHHORCIHICIIHOIIROIHROICHRI() {
        return this.OHCOCHHHIRCCRCOIHIIROORRIHRRHR;
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        this.OHCOCHHHIRCCRCOIHIIROORRIHRRHR = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
    }

    public COCICIOHOOIIHHHIRCHORHIIHOHRIR RHCHOIOHIOCRCIHIHHORRHRCHCCHIO(String string) {
        this.name = string;
        return this;
    }

    @Nullable
    public String getName() {
        return this.name;
    }

    public void setName(String string) {
        this.name = string;
    }

    public COCICIOHOOIIHHHIRCHORHIIHOHRIR ROHRCCRORRHROCIICOIRIOHORCICOO(String string) {
        this.ip = string;
        return this;
    }

    @Nullable
    public String IRRCIRCHROCROOCORIOHOOHHCIIHRI() {
        return this.ip;
    }

    public void RRRRHORCHIICOCRIOCHIIOCIIRHIOH(String string) {
        this.ip = string;
    }

    public COCICIOHOOIIHHHIRCHORHIIHOHRIR OCHHHRRRHHRIRCRCOCIIHCRRIRIRRH(String string) {
        this.OOCOICCCRHRHHORIIOOOHCHROROOCI = string;
        return this;
    }

    @Nullable
    public String getServerMappingsId() {
        return this.OOCOICCCRHRHHORIIOOOHCHROROOCI;
    }

    public void CCOICHHORHHIHOCCROHHOHORCOOCII(String string) {
        this.OOCOICCCRHRHHORIIOOOHCHROROOCI = string;
    }

    public COCICIOHOOIIHHHIRCHORHIIHOHRIR IHIHICCCCHRHHOHICICOIHCCIRRIII(String string) {
        this.IRIRRCORCORRCCIROIIRIRRORHCRII = string;
        return this;
    }

    @Nullable
    public String RHOIHCCCHHIIOOHIHRRHIHIIHCRHOC() {
        return this.IRIRRCORCORRCCIROIIRIRRORHCRII;
    }

    public void RRIHCHOIICRRHOOHCICHCRIIOCOCHC(String string) {
        this.IRIRRCORCORRCCIROIIRIRRORHCRII = string;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        COCICIOHOOIIHHHIRCHORHIIHOHRIR cOCICIOHOOIIHHHIRCHORHIIHOHRIR = (COCICIOHOOIIHHHIRCHORHIIHOHRIR)object;
        return Objects.equals((Object)this.OHCOCHHHIRCCRCOIHIIROORRIHRRHR, (Object)cOCICIOHOOIIHHHIRCHORHIIHOHRIR.OHCOCHHHIRCCRCOIHIIROORRIHRRHR) && Objects.equals(this.name, cOCICIOHOOIIHHHIRCHORHIIHOHRIR.name) && Objects.equals(this.ip, cOCICIOHOOIIHHHIRCHORHIIHOHRIR.ip) && Objects.equals(this.OOCOICCCRHRHHORIIOOOHCHROROOCI, cOCICIOHOOIIHHHIRCHORHIIHOHRIR.OOCOICCCRHRHHORIIOOOHCHROROOCI) && Objects.equals(this.IRIRRCORCORRCCIROIIRIRRORHCRII, cOCICIOHOOIIHHHIRCHORHIIHOHRIR.IRIRRCORCORRCCIROIIRIRRORHCRII);
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.OHCOCHHHIRCCRCOIHIIROORRIHRRHR, this.name, this.ip, this.OOCOICCCRHRHHORIIOOOHCHROROOCI, this.IRIRRCORCORRCCIROIIRIRRORHCRII});
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("class GameRewindRecordingLocation {\n");
        stringBuilder.append("    type: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI((Object)this.OHCOCHHHIRCCRCOIHIIROORRIHRRHR)).append("\n");
        stringBuilder.append("    name: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.name)).append("\n");
        stringBuilder.append("    ip: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.ip)).append("\n");
        stringBuilder.append("    serverMappingsId: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.OOCOICCCRHRHHORIIOOOHCHROROOCI)).append("\n");
        stringBuilder.append("    liveExperienceId: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.IRIRRCORCORRCCIROIIRIRRORHCRII)).append("\n");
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
            throw new IllegalArgumentException(String.format("The required field(s) %s in GameRewindRecordingLocation is not found in the empty JSON string", RHCOROCOCRHCCOHCOHOROIIIRIHCII.toString()));
        }
        Set<Map.Entry<String, JsonElement>> set = jsonElement.getAsJsonObject().entrySet();
        for (Map.Entry<String, JsonElement> entry : set) {
            if (ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.contains(entry.getKey())) continue;
            throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `GameRewindRecordingLocation` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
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
        if (jsonObject.get("name") != null && !jsonObject.get("name").isJsonNull() && !jsonObject.get("name").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `name` to be a primitive type in the JSON string but got `%s`", jsonObject.get("name").toString()));
        }
        if (jsonObject.get("ip") != null && !jsonObject.get("ip").isJsonNull() && !jsonObject.get("ip").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `ip` to be a primitive type in the JSON string but got `%s`", jsonObject.get("ip").toString()));
        }
        if (jsonObject.get("server_mappings_id") != null && !jsonObject.get("server_mappings_id").isJsonNull() && !jsonObject.get("server_mappings_id").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `server_mappings_id` to be a primitive type in the JSON string but got `%s`", jsonObject.get("server_mappings_id").toString()));
        }
        if (jsonObject.get("live_experience_id") != null && !jsonObject.get("live_experience_id").isJsonNull() && !jsonObject.get("live_experience_id").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `live_experience_id` to be a primitive type in the JSON string but got `%s`", jsonObject.get("live_experience_id").toString()));
        }
    }

    public static COCICIOHOOIIHHHIRCHORHIIHOHRIR HICOHIHCROOORCCICHOOOOORRCHOIC(String string) {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().fromJson(string, COCICIOHOOIIHHHIRCHORHIIHOHRIR.class);
    }

    public String IIOHIHHOIRROOCCRCRIRCRCRCCCRRI() {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().toJson(this);
    }

    static {
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("type");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("name");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("ip");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("server_mappings_id");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("live_experience_id");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII = new HashSet();
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("type");
    }

    @JsonAdapter(value=CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class)
    public static enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
        LIVE_EXPERIENCE("LIVE_EXPERIENCE"),
        HOSTED_WORLD("HOSTED_WORLD"),
        SINGLE_PLAYER("SINGLE_PLAYER"),
        SERVER("SERVER");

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

            public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CROHIIIHCIROOIIIRHORHOIIHOICHO(JsonReader jsonReader) {
                String string = jsonReader.nextString();
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.fromValue(string);
            }

            @Override
            public /* synthetic */ Object read(JsonReader jsonReader) {
                return this.CROHIIIHCIROOIIIRHORHOIIHOICHO(jsonReader);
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
            if (!COCICIOHOOIIHHHIRCHORHIIHOHRIR.class.isAssignableFrom(typeToken.getRawType())) {
                return null;
            }
            final TypeAdapter<JsonElement> typeAdapter = gson.getAdapter(JsonElement.class);
            final TypeAdapter<COCICIOHOOIIHHHIRCHORHIIHOHRIR> typeAdapter2 = gson.getDelegateAdapter(this, TypeToken.get(COCICIOHOOIIHHHIRCHORHIIHOHRIR.class));
            return new TypeAdapter<COCICIOHOOIIHHHIRCHORHIIHOHRIR>(){

                public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonWriter jsonWriter, COCICIOHOOIIHHHIRCHORHIIHOHRIR cOCICIOHOOIIHHHIRCHORHIIHOHRIR) {
                    JsonObject jsonObject = typeAdapter2.toJsonTree(cOCICIOHOOIIHHHIRCHORHIIHOHRIR).getAsJsonObject();
                    typeAdapter.write(jsonWriter, jsonObject);
                }

                public COCICIOHOOIIHHHIRCHORHIIHOHRIR RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(JsonReader jsonReader) {
                    JsonElement jsonElement = (JsonElement)typeAdapter.read(jsonReader);
                    return (COCICIOHOOIIHHHIRCHORHIIHOHRIR)typeAdapter2.fromJsonTree(jsonElement);
                }

                @Override
                public /* synthetic */ Object read(JsonReader jsonReader) {
                    return this.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(jsonReader);
                }

                @Override
                public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonWriter, (COCICIOHOOIIHHHIRCHORHIIHOHRIR)object);
                }
            }.nullSafe();
        }
    }
}

