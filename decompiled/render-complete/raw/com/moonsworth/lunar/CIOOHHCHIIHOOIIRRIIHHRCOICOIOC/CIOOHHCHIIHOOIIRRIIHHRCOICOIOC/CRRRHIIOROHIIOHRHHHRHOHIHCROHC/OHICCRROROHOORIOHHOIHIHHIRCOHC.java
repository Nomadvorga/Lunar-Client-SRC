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
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.annotation.Nonnull;

public class OHICCRROROHOORIOHHOIHIHHIRCOHC
implements com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO,
Serializable {
    private static final long RHRHRRIORRIOHCHIRRCRORCCIRHRHO = 1L;
    public static final String CCHOOOCRCCIICIRROICHCCHCIIHRRO = "type";
    @SerializedName(value="type")
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IRHOCRRHHHCHHHIOOHCRIIHHIIOIIH = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.BLOGPOST_INTERACTION;
    public static final String ORRIRICIRCHIIOCIROCORIOIOIRHIR = "data";
    @SerializedName(value="data")
    private OCOCOCCRHCHOHCCHOROCHRHOIIIIRR ORORRCIRHORCOHRCRHOHRCHHCCCIRH;
    public static HashSet<String> ICIRCOCOCIOCCCOHHIHHOIRHICRCHC = new HashSet();
    public static HashSet<String> RHCOROCOCRHCCOHCOHOROIIIRIHCII;

    public OHICCRROROHOORIOHHOIHIHHIRCOHC() {
        super();
    }

    public OHICCRROROHOORIOHHOIHIHHIRCOHC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        this.IRHOCRRHHHCHHHIOOHCRIIHHIIOIIH = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        return this;
    }

    @Nonnull
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RHOCOOHORRIHICOCICCCCIROOOOCOR() {
        return this.IRHOCRRHHHCHHHIOOHCRIIHHIIOIIH;
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        this.IRHOCRRHHHCHHHIOOHCRIIHHIIOIIH = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
    }

    public OHICCRROROHOORIOHHOIHIHHIRCOHC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR) {
        this.ORORRCIRHORCOHRCRHOHRCHHCCCIRH = oCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
        return this;
    }

    @Nonnull
    public OCOCOCCRHCHOHCCHOROCHRHOIIIIRR IICRIIOHRCCIRHCCRCOCHCOIRORROO() {
        return this.ORORRCIRHORCOHRCRHOHRCHHCCCIRH;
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR) {
        this.ORORRCIRHORCOHRCRHOHRCHHCCCIRH = oCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        OHICCRROROHOORIOHHOIHIHHIRCOHC oHICCRROROHOORIOHHOIHIHHIRCOHC = (OHICCRROROHOORIOHHOIHIHHIRCOHC)object;
        return Objects.equals((Object)this.IRHOCRRHHHCHHHIOOHCRIIHHIIOIIH, (Object)oHICCRROROHOORIOHHOIHIHHIRCOHC.IRHOCRRHHHCHHHIOOHCRIIHHIIOIIH) && Objects.equals(this.ORORRCIRHORCOHRCRHOHRCHHCCCIRH, oHICCRROROHOORIOHHOIHIHHIRCOHC.ORORRCIRHORCOHRCRHOHRCHHCCCIRH);
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.IRHOCRRHHHCHHHIOOHCRIIHHIIOIIH, this.ORORRCIRHORCOHRCRHOHRCHHCCCIRH});
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("class GameBlogPostInteractionEvent {\n");
        stringBuilder.append("    type: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI((Object)this.IRHOCRRHHHCHHHIOOHCRIIHHIIOIIH)).append("\n");
        stringBuilder.append("    data: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.ORORRCIRHORCOHRCRHOHRCHHCCCIRH)).append("\n");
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
            throw new IllegalArgumentException(String.format("The required field(s) %s in GameBlogPostInteractionEvent is not found in the empty JSON string", RHCOROCOCRHCCOHCOHOROIIIRIHCII.toString()));
        }
        Set<Map.Entry<String, JsonElement>> set = jsonElement.getAsJsonObject().entrySet();
        for (Map.Entry<String, JsonElement> entry : set) {
            if (ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.contains(entry.getKey())) continue;
            throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `GameBlogPostInteractionEvent` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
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
        OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.validateJsonElement(jsonObject.get("data"));
    }

    public static OHICCRROROHOORIOHHOIHIHHIRCOHC OIRHRIHCRIIIROHRCHRHRHHICCRCIR(String string) {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().fromJson(string, OHICCRROROHOORIOHHOIHIHHIRCOHC.class);
    }

    public String IIOHIHHOIRROOCCRCRIRCRCRCCCRRI() {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().toJson(this);
    }

    @Override
    public com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HHOROIOROHOCRHCRCCCHORRCIORIRI() {
        return this.IICRIIOHRCCIRHCCRCOCHCOIRORROO();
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
        BLOGPOST_INTERACTION("blogpost.interaction");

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

            public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO COCIOCRRHIIRIROIHICIROOIIHCHIR(JsonReader jsonReader) {
                String string = jsonReader.nextString();
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.fromValue(string);
            }

            @Override
            public /* synthetic */ Object read(JsonReader jsonReader) {
                return this.COCIOCRRHIIRIROIHICIROOIIHCHIR(jsonReader);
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
            if (!OHICCRROROHOORIOHHOIHIHHIRCOHC.class.isAssignableFrom(typeToken.getRawType())) {
                return null;
            }
            final TypeAdapter<JsonElement> typeAdapter = gson.getAdapter(JsonElement.class);
            final TypeAdapter<OHICCRROROHOORIOHHOIHIHHIRCOHC> typeAdapter2 = gson.getDelegateAdapter(this, TypeToken.get(OHICCRROROHOORIOHHOIHIHHIRCOHC.class));
            return new TypeAdapter<OHICCRROROHOORIOHHOIHIHHIRCOHC>(){

                public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonWriter jsonWriter, OHICCRROROHOORIOHHOIHIHHIRCOHC oHICCRROROHOORIOHHOIHIHHIRCOHC) {
                    JsonObject jsonObject = typeAdapter2.toJsonTree(oHICCRROROHOORIOHHOIHIHHIRCOHC).getAsJsonObject();
                    typeAdapter.write(jsonWriter, jsonObject);
                }

                public OHICCRROROHOORIOHHOIHIHHIRCOHC OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(JsonReader jsonReader) {
                    JsonElement jsonElement = (JsonElement)typeAdapter.read(jsonReader);
                    return (OHICCRROROHOORIOHHOIHIHHIRCOHC)typeAdapter2.fromJsonTree(jsonElement);
                }

                @Override
                public /* synthetic */ Object read(JsonReader jsonReader) {
                    return this.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(jsonReader);
                }

                @Override
                public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonWriter, (OHICCRROROHOORIOHHOIHIHHIRCOHC)object);
                }
            }.nullSafe();
        }
    }
}

