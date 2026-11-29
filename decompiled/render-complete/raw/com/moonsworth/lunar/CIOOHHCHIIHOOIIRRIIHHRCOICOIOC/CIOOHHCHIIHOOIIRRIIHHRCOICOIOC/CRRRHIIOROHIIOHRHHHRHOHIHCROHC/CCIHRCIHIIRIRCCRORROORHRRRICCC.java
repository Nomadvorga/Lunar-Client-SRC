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
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.annotation.Nullable;

public class CCIHRCIHIIRIRCCRORROORHRRRICCC
implements Serializable {
    private static final long ROIIIIOIOHCHROHIRORHRIRCOCROHC = 1L;
    public static final String IOROICHCRHRIIOCICRHICIRICIROHO = "width";
    @SerializedName(value="width")
    private BigDecimal CCHCIOCRCRHIHRCHIIHCCIIHCHIRCR;
    public static final String HIRHCOHOCRHCHHRRCRICIROORRRIRH = "height";
    @SerializedName(value="height")
    private BigDecimal HRIIRRIIHRCCOHORCCROHHRRROORRR;
    public static HashSet<String> ICIRCOCOCIOCCCOHHIHHOIRHICRCHC = new HashSet();
    public static HashSet<String> RHCOROCOCRHCCOHCOHOROIIIRIHCII;

    public CCIHRCIHIIRIRCCRORROORHRRRICCC() {
        super();
    }

    public CCIHRCIHIIRIRCCRORROORHRRRICCC CRIHCRIRROOHHOHCCHOCIICHHIRRHR(BigDecimal bigDecimal) {
        this.CCHCIOCRCRHIHRCHIIHCCIIHCHIRCR = bigDecimal;
        return this;
    }

    @Nullable
    public BigDecimal CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC() {
        return this.CCHCIOCRCRHIHRCHIIHCCIIHCHIRCR;
    }

    public void RRHICHRIRRRCORIIIOICHIOIROCCRO(BigDecimal bigDecimal) {
        this.CCHCIOCRCRHIHRCHIIHCCIIHCHIRCR = bigDecimal;
    }

    public CCIHRCIHIIRIRCCRORROORHRRRICCC OHICCRROROHOORIOHHOIHIHHIRCOHC(BigDecimal bigDecimal) {
        this.HRIIRRIIHRCCOHORCCROHHRRROORRR = bigDecimal;
        return this;
    }

    @Nullable
    public BigDecimal HIRIRRCOOOORIICRCCCRCRRCIRCRHO() {
        return this.HRIIRRIIHRCCOHORCCROHHRRROORRR;
    }

    public void OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(BigDecimal bigDecimal) {
        this.HRIIRRIIHRCCOHORCCROHHRRROORRR = bigDecimal;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        CCIHRCIHIIRIRCCRORROORHRRRICCC cCIHRCIHIIRIRCCRORROORHRRRICCC = (CCIHRCIHIIRIRCCRORROORHRRRICCC)object;
        return Objects.equals(this.CCHCIOCRCRHIHRCHIIHCCIIHCHIRCR, cCIHRCIHIIRIRCCRORROORHRRRICCC.CCHCIOCRCRHIHRCHIIHCCIIHCHIRCR) && Objects.equals(this.HRIIRRIIHRCCOHORCCROHHRRROORRR, cCIHRCIHIIRIRCCRORROORHRRRICCC.HRIIRRIIHRCCOHORCCROHHRRROORRR);
    }

    public int hashCode() {
        return Objects.hash(this.CCHCIOCRCRHIHRCHIIHCCIIHCHIRCR, this.HRIIRRIIHRCCOHORCCROHHRRROORRR);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("class GameRewindExportResolution {\n");
        stringBuilder.append("    width: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.CCHCIOCRCRHIHRCHIIHCCIIHCHIRCR)).append("\n");
        stringBuilder.append("    height: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.HRIIRRIIHRCCOHORCCROHHRRROORRR)).append("\n");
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
            throw new IllegalArgumentException(String.format("The required field(s) %s in GameRewindExportResolution is not found in the empty JSON string", RHCOROCOCRHCCOHCOHOROIIIRIHCII.toString()));
        }
        Set<Map.Entry<String, JsonElement>> set = jsonElement.getAsJsonObject().entrySet();
        for (Map.Entry<String, JsonElement> entry : set) {
            if (ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.contains(entry.getKey())) continue;
            throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `GameRewindExportResolution` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
        for (String string : RHCOROCOCRHCCOHCOHOROIIIRIHCII) {
            if (jsonElement.getAsJsonObject().get(string) != null) continue;
            throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", string, jsonElement.toString()));
        }
        JsonObject jsonObject = jsonElement.getAsJsonObject();
    }

    public static CCIHRCIHIIRIRCCRORROORHRRRICCC RHOOHHRCORHRHOOHHCIIHHROHCRCCO(String string) {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().fromJson(string, CCIHRCIHIIRIRCCRORROORHRRRICCC.class);
    }

    public String IIOHIHHOIRROOCCRCRIRCRCRCCCRRI() {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().toJson(this);
    }

    static {
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("width");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("height");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII = new HashSet();
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("width");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("height");
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements TypeAdapterFactory {
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        @Override
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
            if (!CCIHRCIHIIRIRCCRORROORHRRRICCC.class.isAssignableFrom(typeToken.getRawType())) {
                return null;
            }
            final TypeAdapter<JsonElement> typeAdapter = gson.getAdapter(JsonElement.class);
            final TypeAdapter<CCIHRCIHIIRIRCCRORROORHRRRICCC> typeAdapter2 = gson.getDelegateAdapter(this, TypeToken.get(CCIHRCIHIIRIRCCRORROORHRRRICCC.class));
            return new TypeAdapter<CCIHRCIHIIRIRCCRORROORHRRRICCC>(){

                public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonWriter jsonWriter, CCIHRCIHIIRIRCCRORROORHRRRICCC cCIHRCIHIIRIRCCRORROORHRRRICCC) {
                    JsonObject jsonObject = typeAdapter2.toJsonTree(cCIHRCIHIIRIRCCRORROORHRRRICCC).getAsJsonObject();
                    typeAdapter.write(jsonWriter, jsonObject);
                }

                public CCIHRCIHIIRIRCCRORROORHRRRICCC ORRHOCCIOCCOHRHRRCRHRCROROCIOI(JsonReader jsonReader) {
                    JsonElement jsonElement = (JsonElement)typeAdapter.read(jsonReader);
                    return (CCIHRCIHIIRIRCCRORROORHRRRICCC)typeAdapter2.fromJsonTree(jsonElement);
                }

                @Override
                public /* synthetic */ Object read(JsonReader jsonReader) {
                    return this.ORRHOCCIOCCOHRHRRCRHRCROROCIOI(jsonReader);
                }

                @Override
                public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonWriter, (CCIHRCIHIIRIRCCRORROORHRRRICCC)object);
                }
            }.nullSafe();
        }
    }
}

