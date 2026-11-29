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
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.annotation.Nonnull;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
implements Serializable {
    private static final long CHHRICCRCCOORIRCOOCOHRRHRRROCO = 1L;
    public static final String ORIIIROHHCIROHHRIRRHOIROOCOICO = "city";
    @SerializedName(value="city")
    private String city;
    public static final String OHCHCIIRRHCIOICIRRHHCRICOHCIOO = "continent";
    @SerializedName(value="continent")
    private String CHCCRIHCHHCOIOCHICOIIRIRCRRRCC;
    public static final String OHHIIRHIHORROIHCOCCRIHCRRHRCHC = "country";
    @SerializedName(value="country")
    private String CCRHRCHCHRROCRRCRIICHCHRRHRRRH;
    public static final String HIROCRRRRIOROOOCOHRIHICHCIRRIC = "region";
    @SerializedName(value="region")
    private String region;
    public static final String HRRIOCCRRHOHIRHCIHIRHHHRIORRCR = "region_code";
    @SerializedName(value="region_code")
    private String IIROHCHIHCHRRIHCCHHHRIHIHICRII;
    public static final String IICRCIROHRRHRCCHOOOCCRHCRRRCRH = "postal_code";
    @SerializedName(value="postal_code")
    private String COIHOHIIRHHRROORIIRORHIOHHRCRO;
    public static final String OOICCIORCRIRCCCHICHOOCHIOOORIC = "metro_code";
    @SerializedName(value="metro_code")
    private String OOHOHORRHICIRHROHCORROIIOIRICO;
    public static final String CIROCHRHRCOOIIRIOROIOICOOHHORH = "timezone";
    @SerializedName(value="timezone")
    private String timezone;
    public static HashSet<String> ICIRCOCOCIOCCCOHHIHHOIRHICRCHC = new HashSet();
    public static HashSet<String> RHCOROCOCRHCCOHCOHOROIIIRIHCII;

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
    }

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC RCOROIRCCIOOIOHIOICHOHIHCRIRRO(String string) {
        this.city = string;
        return this;
    }

    @Nonnull
    public String getCity() {
        return this.city;
    }

    public void setCity(String string) {
        this.city = string;
    }

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC ROOHICICCOOOCHOHCCRCCIRHCHOHCI(String string) {
        this.CHCCRIHCHHCOIOCHICOIIRIRCRRRCC = string;
        return this;
    }

    @Nonnull
    public String RIHOOHIRHCIOROHICIIRRRHOICHOCC() {
        return this.CHCCRIHCHHCOIOCHICOIIRIRCRRRCC;
    }

    public void RRIRRIHICRHRRHORRCIRIRRCRHHROR(String string) {
        this.CHCCRIHCHHCOIOCHICOIIRIRCRRRCC = string;
    }

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC HCIOHOHIHCHRRCORCCHRICCRRHICII(String string) {
        this.CCRHRCHCHRROCRRCRIICHCHRRHRRRH = string;
        return this;
    }

    @Nonnull
    public String CCCCROOICIHRIRRCOOHHRROHOHOOIH() {
        return this.CCRHRCHCHRROCRRCRIICHCHRRHRRRH;
    }

    public void RRHIROCICOCCHRIIOHHIIIOIHIRRHC(String string) {
        this.CCRHRCHCHRROCRRCRIICHCHRRHRRRH = string;
    }

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC IHRHHOICCIRIRICIORCICOICIRIORH(String string) {
        this.region = string;
        return this;
    }

    @Nonnull
    public String getRegion() {
        return this.region;
    }

    public void setRegion(String string) {
        this.region = string;
    }

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC IOHORHROICOIIHOCIHCRCCIOHHIHRH(String string) {
        this.IIROHCHIHCHRRIHCCHHHRIHIHICRII = string;
        return this;
    }

    @Nonnull
    public String RHRCHOOIIHCRHHHOIOHIHRIIIOOCHI() {
        return this.IIROHCHIHCHRRIHCCHHHRIHIHICRII;
    }

    public void OICHOCHRCHHIOORCOHIOROOROHOIOO(String string) {
        this.IIROHCHIHCHRRIHCCHHHRIHIHICRII = string;
    }

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC CHHOCHRCRRORIOIHOOCCCHIHRIHROC(String string) {
        this.COIHOHIIRHHRROORIIRORHIOHHRCRO = string;
        return this;
    }

    @Nonnull
    public String ORICIOIIIIIORCHCICCRHRORRRCCHR() {
        return this.COIHOHIIRHHRROORIIRORHIOHHRCRO;
    }

    public void ORHCIRRHIIIOHOCOOIOIRORIOCCICR(String string) {
        this.COIHOHIIRHHRROORIIRORHIOHHRCRO = string;
    }

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC RHOOCIRCIOICHIOOOCHOIHRRROIIOC(String string) {
        this.OOHOHORRHICIRHROHCORROIIOIRICO = string;
        return this;
    }

    @Nonnull
    public String RORRORIHIIOIOOIRHIHIIIHROCOHHR() {
        return this.OOHOHORRHICIRHROHCORROIIOIRICO;
    }

    public void RRRHHRIRCHOHIRORRCRCHIROOHCHRO(String string) {
        this.OOHOHORRHICIRHROHCORROIIOIRICO = string;
    }

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC HCCROCCCIOOCIORICICOICCCCIIIOI(String string) {
        this.timezone = string;
        return this;
    }

    @Nonnull
    public String getTimezone() {
        return this.timezone;
    }

    public void setTimezone(String string) {
        this.timezone = string;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = (CRRRHIIOROHIIOHRHHHRHOHIHCROHC)object;
        return Objects.equals(this.city, cRRRHIIOROHIIOHRHHHRHOHIHCROHC.city) && Objects.equals(this.CHCCRIHCHHCOIOCHICOIIRIRCRRRCC, cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CHCCRIHCHHCOIOCHICOIIRIRCRRRCC) && Objects.equals(this.CCRHRCHCHRROCRRCRIICHCHRRHRRRH, cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CCRHRCHCHRROCRRCRIICHCHRRHRRRH) && Objects.equals(this.region, cRRRHIIOROHIIOHRHHHRHOHIHCROHC.region) && Objects.equals(this.IIROHCHIHCHRRIHCCHHHRIHIHICRII, cRRRHIIOROHIIOHRHHHRHOHIHCROHC.IIROHCHIHCHRRIHCCHHHRIHIHICRII) && Objects.equals(this.COIHOHIIRHHRROORIIRORHIOHHRCRO, cRRRHIIOROHIIOHRHHHRHOHIHCROHC.COIHOHIIRHHRROORIIRORHIOHHRCRO) && Objects.equals(this.OOHOHORRHICIRHROHCORROIIOIRICO, cRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOHOHORRHICIRHROHCORROIIOIRICO) && Objects.equals(this.timezone, cRRRHIIOROHIIOHRHHHRHOHIHCROHC.timezone);
    }

    public int hashCode() {
        return Objects.hash(this.city, this.CHCCRIHCHHCOIOCHICOIIRIRCRRRCC, this.CCRHRCHCHRROCRRCRIICHCHRRHRRRH, this.region, this.IIROHCHIHCHRRIHCCHHHRIHIHICRII, this.COIHOHIIRHHRROORIIRORHIOHHRCRO, this.OOHOHORRHICIRHROHCORROIIOIRICO, this.timezone);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("class BaseGameEventGeoLocation {\n");
        stringBuilder.append("    city: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.city)).append("\n");
        stringBuilder.append("    continent: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.CHCCRIHCHHCOIOCHICOIIRIRCRRRCC)).append("\n");
        stringBuilder.append("    country: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.CCRHRCHCHRROCRRCRIICHCHRRHRRRH)).append("\n");
        stringBuilder.append("    region: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.region)).append("\n");
        stringBuilder.append("    regionCode: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.IIROHCHIHCHRRIHCCHHHRIHIHICRII)).append("\n");
        stringBuilder.append("    postalCode: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.COIHOHIIRHHRROORIIRORHIOHHRCRO)).append("\n");
        stringBuilder.append("    metroCode: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.OOHOHORRHICIRHROHCORROIIOIRICO)).append("\n");
        stringBuilder.append("    timezone: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.timezone)).append("\n");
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
            throw new IllegalArgumentException(String.format("The required field(s) %s in BaseGameEventGeoLocation is not found in the empty JSON string", RHCOROCOCRHCCOHCOHOROIIIRIHCII.toString()));
        }
        Set<Map.Entry<String, JsonElement>> set = jsonElement.getAsJsonObject().entrySet();
        for (Map.Entry<String, JsonElement> entry : set) {
            if (ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.contains(entry.getKey())) continue;
            throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `BaseGameEventGeoLocation` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
        for (String string : RHCOROCOCRHCCOHCOHOROIIIRIHCII) {
            if (jsonElement.getAsJsonObject().get(string) != null) continue;
            throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", string, jsonElement.toString()));
        }
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        if (!jsonObject.get("city").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `city` to be a primitive type in the JSON string but got `%s`", jsonObject.get("city").toString()));
        }
        if (!jsonObject.get("continent").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `continent` to be a primitive type in the JSON string but got `%s`", jsonObject.get("continent").toString()));
        }
        if (!jsonObject.get("country").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `country` to be a primitive type in the JSON string but got `%s`", jsonObject.get("country").toString()));
        }
        if (!jsonObject.get("region").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `region` to be a primitive type in the JSON string but got `%s`", jsonObject.get("region").toString()));
        }
        if (!jsonObject.get("region_code").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `region_code` to be a primitive type in the JSON string but got `%s`", jsonObject.get("region_code").toString()));
        }
        if (!jsonObject.get("postal_code").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `postal_code` to be a primitive type in the JSON string but got `%s`", jsonObject.get("postal_code").toString()));
        }
        if (!jsonObject.get("metro_code").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `metro_code` to be a primitive type in the JSON string but got `%s`", jsonObject.get("metro_code").toString()));
        }
        if (!jsonObject.get("timezone").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `timezone` to be a primitive type in the JSON string but got `%s`", jsonObject.get("timezone").toString()));
        }
    }

    public static CRRRHIIOROHIIOHRHHHRHOHIHCROHC ICIRHCORRIORIIHIHICIIIHIOROHRC(String string) {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().fromJson(string, CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class);
    }

    public String IIOHIHHOIRROOCCRCRIRCRCRCCCRRI() {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().toJson(this);
    }

    static {
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("city");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("continent");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("country");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("region");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("region_code");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("postal_code");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("metro_code");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("timezone");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII = new HashSet();
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("city");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("continent");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("country");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("region");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("region_code");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("postal_code");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("metro_code");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("timezone");
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements TypeAdapterFactory {
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        @Override
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
            if (!CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class.isAssignableFrom(typeToken.getRawType())) {
                return null;
            }
            final TypeAdapter<JsonElement> typeAdapter = gson.getAdapter(JsonElement.class);
            final TypeAdapter<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> typeAdapter2 = gson.getDelegateAdapter(this, TypeToken.get(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class));
            return new TypeAdapter<CRRRHIIOROHIIOHRHHHRHOHIHCROHC>(){

                public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonWriter jsonWriter, CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
                    JsonObject jsonObject = typeAdapter2.toJsonTree(cRRRHIIOROHIIOHRHHHRHOHIHCROHC).getAsJsonObject();
                    typeAdapter.write(jsonWriter, jsonObject);
                }

                public CRRRHIIOROHIIOHRHHHRHOHIHCROHC CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(JsonReader jsonReader) {
                    JsonElement jsonElement = (JsonElement)typeAdapter.read(jsonReader);
                    CRRRHIIOROHIIOHRHHHRHOHIHCROHC.validateJsonElement(jsonElement);
                    return (CRRRHIIOROHIIOHRHHHRHOHIHCROHC)typeAdapter2.fromJsonTree(jsonElement);
                }

                @Override
                public /* synthetic */ Object read(JsonReader jsonReader) {
                    return this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(jsonReader);
                }

                @Override
                public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonWriter, (CRRRHIIOROHIIOHRHHHRHOHIHCROHC)object);
                }
            }.nullSafe();
        }
    }
}

