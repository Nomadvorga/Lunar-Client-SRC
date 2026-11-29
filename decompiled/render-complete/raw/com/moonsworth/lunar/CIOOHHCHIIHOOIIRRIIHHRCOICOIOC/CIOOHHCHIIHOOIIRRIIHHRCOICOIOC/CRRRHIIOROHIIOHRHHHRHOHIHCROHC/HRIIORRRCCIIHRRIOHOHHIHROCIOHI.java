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
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public class HRIIORRRCCIIHRRIOHOHHIHROCIOHI
implements Serializable {
    private static final long ICCRRORCICHHCRHROIOHOIOROHHROH = 1L;
    public static final String OHRHCHRCRHRRHICOCRRCOROHIOCHOO = "type";
    @SerializedName(value="type")
    private String type;
    public static final String OHCOOCHRIORIROIHHCOOIRRCCHOCOC = "public_server";
    @SerializedName(value="public_server")
    private CRIHCRIRROOHHOHCCHOCIICHHIRRHR HROOHCOIOIOCOHHHCIOHHOOCRHROOR;
    public static final String HRIIHIRIRHRHCRRHOIIRRRRCIRHRHH = "hosted_world";
    @SerializedName(value="hosted_world")
    private com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO COCIOHCCRRICOHHIOOIRCRHRIIRIRC;
    public static HashSet<String> ICIRCOCOCIOCCCOHHIHHOIRHICRCHC = new HashSet();
    public static HashSet<String> RHCOROCOCRHCCOHCOHOROIIIRIHCII;

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI() {
        super();
    }

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI RHOOIOOIORIIOOICHOOIICOHORIIHI(String string) {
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

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
        this.HROOHCOIOIOCOHHHCIOHHOOCRHROOR = cRIHCRIRROOHHOHCCHOCIICHHIRRHR;
        return this;
    }

    @Nullable
    public CRIHCRIRROOHHOHCCHOCIICHHIRRHR IOCOCCRCOORRCRIIHHHICRROHROROC() {
        return this.HROOHCOIOIOCOHHHCIOHHOOCRHROOR;
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
        this.HROOHCOIOIOCOHHHCIOHHOOCRHROOR = cRIHCRIRROOHHOHCCHOCIICHHIRRHR;
    }

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO) {
        this.COCIOHCCRRICOHHIOOIRCRHRIIRIRC = oOOIOHCCCRHHIIRHHIORRIOIRORICO;
        return this;
    }

    @Nullable
    public com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO ORRHHIHHRIOOHOHIROIRRCIOCOCCCO() {
        return this.COCIOHCCRRICOHHIOOIRCRHRIIRIRC;
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO) {
        this.COCIOHCCRRICOHHIOOIRCRHRIIRIRC = oOOIOHCCCRHHIIRHHIORRIOIRORICO;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI = (HRIIORRRCCIIHRRIOHOHHIHROCIOHI)object;
        return Objects.equals(this.type, hRIIORRRCCIIHRRIOHOHHIHROCIOHI.type) && Objects.equals(this.HROOHCOIOIOCOHHHCIOHHOOCRHROOR, hRIIORRRCCIIHRRIOHOHHIHROCIOHI.HROOHCOIOIOCOHHHCIOHHOOCRHROOR) && Objects.equals(this.COCIOHCCRRICOHHIOOIRCRHRIIRIRC, hRIIORRRCCIIHRRIOHOHHIHROCIOHI.COCIOHCCRRICOHHIOOIRCRHRIIRIRC);
    }

    public int hashCode() {
        return Objects.hash(this.type, this.HROOHCOIOIOCOHHHCIOHHOOCRHROOR, this.COCIOHCCRRICOHHIOOIRCRHRIIRIRC);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("class BaseGameEventLocation {\n");
        stringBuilder.append("    type: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.type)).append("\n");
        stringBuilder.append("    publicServer: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.HROOHCOIOIOCOHHHCIOHHOOCRHROOR)).append("\n");
        stringBuilder.append("    hostedWorld: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.COCIOHCCRRICOHHIOOIRCRHRIIRIRC)).append("\n");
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
            throw new IllegalArgumentException(String.format("The required field(s) %s in BaseGameEventLocation is not found in the empty JSON string", RHCOROCOCRHCCOHCOHOROIIIRIHCII.toString()));
        }
        Set<Map.Entry<String, JsonElement>> set = jsonElement.getAsJsonObject().entrySet();
        for (Map.Entry<String, JsonElement> entry : set) {
            if (ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.contains(entry.getKey())) continue;
            throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `BaseGameEventLocation` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
        for (String string : RHCOROCOCRHCCOHCOHOROIIIRIHCII) {
            if (jsonElement.getAsJsonObject().get(string) != null) continue;
            throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", string, jsonElement.toString()));
        }
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        if (!jsonObject.get("type").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `type` to be a primitive type in the JSON string but got `%s`", jsonObject.get("type").toString()));
        }
        if (jsonObject.get("public_server") != null && !jsonObject.get("public_server").isJsonNull()) {
            CRIHCRIRROOHHOHCCHOCIICHHIRRHR.validateJsonElement(jsonObject.get("public_server"));
        }
        if (jsonObject.get("hosted_world") != null && !jsonObject.get("hosted_world").isJsonNull()) {
            com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO.validateJsonElement(jsonObject.get("hosted_world"));
        }
    }

    public static HRIIORRRCCIIHRRIOHOHHIHROCIOHI COCCOICCHCIOHCHHOHOCIHOHOICIIH(String string) {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().fromJson(string, HRIIORRRCCIIHRRIOHOHHIHROCIOHI.class);
    }

    public String IIOHIHHOIRROOCCRCRIRCRCRCCCRRI() {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().toJson(this);
    }

    static {
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("type");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("public_server");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("hosted_world");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII = new HashSet();
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("type");
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements TypeAdapterFactory {
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        @Override
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
            if (!HRIIORRRCCIIHRRIOHOHHIHROCIOHI.class.isAssignableFrom(typeToken.getRawType())) {
                return null;
            }
            final TypeAdapter<JsonElement> typeAdapter = gson.getAdapter(JsonElement.class);
            final TypeAdapter<HRIIORRRCCIIHRRIOHOHHIHROCIOHI> typeAdapter2 = gson.getDelegateAdapter(this, TypeToken.get(HRIIORRRCCIIHRRIOHOHHIHROCIOHI.class));
            return new TypeAdapter<HRIIORRRCCIIHRRIOHOHHIHROCIOHI>(){

                public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonWriter jsonWriter, HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI) {
                    JsonObject jsonObject = typeAdapter2.toJsonTree(hRIIORRRCCIIHRRIOHOHHIHROCIOHI).getAsJsonObject();
                    typeAdapter.write(jsonWriter, jsonObject);
                }

                public HRIIORRRCCIIHRRIOHOHHIHROCIOHI OOOIOHCCCRHHIIRHHIORRIOIRORICO(JsonReader jsonReader) {
                    JsonElement jsonElement = (JsonElement)typeAdapter.read(jsonReader);
                    HRIIORRRCCIIHRRIOHOHHIHROCIOHI.validateJsonElement(jsonElement);
                    return (HRIIORRRCCIIHRRIOHOHHIHROCIOHI)typeAdapter2.fromJsonTree(jsonElement);
                }

                @Override
                public /* synthetic */ Object read(JsonReader jsonReader) {
                    return this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(jsonReader);
                }

                @Override
                public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonWriter, (HRIIORRRCCIIHRRIOHOHHIHROCIOHI)object);
                }
            }.nullSafe();
        }
    }
}

