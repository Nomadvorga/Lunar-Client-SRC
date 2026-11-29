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
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nonnull;

public class ROHRORIOICHORHHHCRCIIRRHCCCOIR
implements Serializable {
    private static final long ORCIOOIIHRRRHRHOHIROHIIOROIOIO = 1L;
    public static final String HHRIHRRCCRRRIHRIORCORHIHRICORR = "timestamp";
    @SerializedName(value="timestamp")
    private OffsetDateTime HIRIRRCOOOORIICRCCCRCRRCIRCRHO;
    private Map<String, Object> OIIRHIIOIORCIRIOHCHIOOICRHRHIR;
    public static HashSet<String> ICIRCOCOCIOCCCOHHIHHOIRHICRCHC = new HashSet();
    public static HashSet<String> RHCOROCOCRHCCOHCOHOROIIIRIHCII;

    public ROHRORIOICHORHHHCRCIIRRHCCCOIR() {
        super();
    }

    public ROHRORIOICHORHHHCRCIIRRHCCCOIR CRRRHIIOROHIIOHRHHHRHOHIHCROHC(OffsetDateTime offsetDateTime) {
        this.HIRIRRCOOOORIICRCCCRCRRCIRCRHO = offsetDateTime;
        return this;
    }

    @Nonnull
    public OffsetDateTime HRRIRIIHRHHHCHCRIHCRROCOOCOICI() {
        return this.HIRIRRCOOOORIICRCCCRCRRCIRCRHO;
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OffsetDateTime offsetDateTime) {
        this.HIRIRRCOOOORIICRCCCRCRRCIRCRHO = offsetDateTime;
    }

    public ROHRORIOICHORHHHCRCIIRRHCCCOIR OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, Object object) {
        if (this.OIIRHIIOIORCIRIOHCHIOOICRHRHIR == null) {
            this.OIIRHIIOIORCIRIOHCHIOOICRHRHIR = new HashMap<String, Object>();
        }
        this.OIIRHIIOIORCIRIOHCHIOOICRHRHIR.put(string, object);
        return this;
    }

    public Map<String, Object> HCHIOORRIIOHRRCROIOHICRIOIROII() {
        return this.OIIRHIIOIORCIRIOHCHIOOICRHRHIR;
    }

    public Object HHIICOHCRCHCOHRCRHHROHRRRIRCCC(String string) {
        if (this.OIIRHIIOIORCIRIOHCHIOOICRHRHIR == null) {
            return null;
        }
        return this.OIIRHIIOIORCIRIOHCHIOOICRHRHIR.get(string);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        ROHRORIOICHORHHHCRCIIRRHCCCOIR rOHRORIOICHORHHHCRCIIRRHCCCOIR = (ROHRORIOICHORHHHCRCIIRRHCCCOIR)object;
        return Objects.equals(this.HIRIRRCOOOORIICRCCCRCRRCIRCRHO, rOHRORIOICHORHHHCRCIIRRHCCCOIR.HIRIRRCOOOORIICRCCCRCRRCIRCRHO) && Objects.equals(this.OIIRHIIOIORCIRIOHCHIOOICRHRHIR, rOHRORIOICHORHHHCRCIIRRHCCCOIR.OIIRHIIOIORCIRIOHCHIOOICRHRHIR);
    }

    public int hashCode() {
        return Objects.hash(this.HIRIRRCOOOORIICRCCCRCRRCIRCRHO, this.OIIRHIIOIORCIRIOHCHIOOICRHRHIR);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("class GameFailedParseEventData {\n");
        stringBuilder.append("    timestamp: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.HIRIRRCOOOORIICRCCCRCRRCIRCRHO)).append("\n");
        stringBuilder.append("    additionalProperties: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.OIIRHIIOIORCIRIOHCHIOOICRHRHIR)).append("\n");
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
            throw new IllegalArgumentException(String.format("The required field(s) %s in GameFailedParseEventData is not found in the empty JSON string", RHCOROCOCRHCCOHCOHOROIIIRIHCII.toString()));
        }
        for (String string : RHCOROCOCRHCCOHCOHOROIIIRIHCII) {
            if (jsonElement.getAsJsonObject().get(string) != null) continue;
            throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", string, jsonElement.toString()));
        }
        JsonObject jsonObject = jsonElement.getAsJsonObject();
    }

    public static ROHRORIOICHORHHHCRCIIRRHCCCOIR OROIHHRCRICIRHHHCOIHRRCIICIHOO(String string) {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().fromJson(string, ROHRORIOICHORHHHCRCIIRRHCCCOIR.class);
    }

    public String IIOHIHHOIRROOCCRCRIRCRCRCCCRRI() {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().toJson(this);
    }

    static {
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("timestamp");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII = new HashSet();
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("timestamp");
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements TypeAdapterFactory {
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        @Override
        public <T> TypeAdapter<T> create(final Gson gson, TypeToken<T> typeToken) {
            if (!ROHRORIOICHORHHHCRCIIRRHCCCOIR.class.isAssignableFrom(typeToken.getRawType())) {
                return null;
            }
            final TypeAdapter<JsonElement> typeAdapter = gson.getAdapter(JsonElement.class);
            final TypeAdapter<ROHRORIOICHORHHHCRCIIRRHCCCOIR> typeAdapter2 = gson.getDelegateAdapter(this, TypeToken.get(ROHRORIOICHORHHHCRCIIRRHCCCOIR.class));
            return new TypeAdapter<ROHRORIOICHORHHHCRCIIRRHCCCOIR>(){

                public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonWriter jsonWriter, ROHRORIOICHORHHHCRCIIRRHCCCOIR rOHRORIOICHORHHHCRCIIRRHCCCOIR) {
                    JsonObject jsonObject = typeAdapter2.toJsonTree(rOHRORIOICHORHHHCRCIIRRHCCCOIR).getAsJsonObject();
                    jsonObject.remove("additionalProperties");
                    if (rOHRORIOICHORHHHCRCIIRRHCCCOIR.HCHIOORRIIOHRRCROIOHICRIOIROII() != null) {
                        for (Map.Entry<String, Object> entry : rOHRORIOICHORHHHCRCIIRRHCCCOIR.HCHIOORRIIOHRRCROIOHICRIOIROII().entrySet()) {
                            if (entry.getValue() instanceof String) {
                                jsonObject.addProperty(entry.getKey(), (String)entry.getValue());
                                continue;
                            }
                            if (entry.getValue() instanceof Number) {
                                jsonObject.addProperty(entry.getKey(), (Number)entry.getValue());
                                continue;
                            }
                            if (entry.getValue() instanceof Boolean) {
                                jsonObject.addProperty(entry.getKey(), (Boolean)entry.getValue());
                                continue;
                            }
                            if (entry.getValue() instanceof Character) {
                                jsonObject.addProperty(entry.getKey(), (Character)entry.getValue());
                                continue;
                            }
                            JsonElement jsonElement = gson.toJsonTree(entry.getValue());
                            if (jsonElement.isJsonArray()) {
                                jsonObject.add(entry.getKey(), jsonElement.getAsJsonArray());
                                continue;
                            }
                            jsonObject.add(entry.getKey(), jsonElement.getAsJsonObject());
                        }
                    }
                    typeAdapter.write(jsonWriter, jsonObject);
                }

                public ROHRORIOICHORHHHCRCIIRRHCCCOIR COIRICIRIIORIRCORHOHICHOHHHRHO(JsonReader jsonReader) {
                    JsonElement jsonElement = (JsonElement)typeAdapter.read(jsonReader);
                    JsonObject jsonObject = jsonElement.getAsJsonObject();
                    ROHRORIOICHORHHHCRCIIRRHCCCOIR rOHRORIOICHORHHHCRCIIRRHCCCOIR = (ROHRORIOICHORHHHCRCIIRRHCCCOIR)typeAdapter2.fromJsonTree(jsonObject);
                    for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                        if (ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.contains(entry.getKey())) continue;
                        if (entry.getValue().isJsonPrimitive()) {
                            if (entry.getValue().getAsJsonPrimitive().isString()) {
                                rOHRORIOICHORHHHCRCIIRRHCCCOIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(entry.getKey(), entry.getValue().getAsString());
                                continue;
                            }
                            if (entry.getValue().getAsJsonPrimitive().isNumber()) {
                                rOHRORIOICHORHHHCRCIIRRHCCCOIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(entry.getKey(), entry.getValue().getAsNumber());
                                continue;
                            }
                            if (entry.getValue().getAsJsonPrimitive().isBoolean()) {
                                rOHRORIOICHORHHHCRCIIRRHCCCOIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(entry.getKey(), entry.getValue().getAsBoolean());
                                continue;
                            }
                            throw new IllegalArgumentException(String.format("The field `%s` has unknown primitive type. Value: %s", entry.getKey(), entry.getValue().toString()));
                        }
                        if (entry.getValue().isJsonArray()) {
                            rOHRORIOICHORHHHCRCIIRRHCCCOIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(entry.getKey(), gson.fromJson(entry.getValue(), List.class));
                            continue;
                        }
                        rOHRORIOICHORHHHCRCIIRRHCCCOIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(entry.getKey(), gson.fromJson(entry.getValue(), HashMap.class));
                    }
                    return rOHRORIOICHORHHHCRCIIRRHCCCOIR;
                }

                @Override
                public /* synthetic */ Object read(JsonReader jsonReader) {
                    return this.COIRICIRIIORIRCORHOHICHOHHHRHO(jsonReader);
                }

                @Override
                public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonWriter, (ROHRORIOICHORHHHCRCIIRRHCCCOIR)object);
                }
            }.nullSafe();
        }
    }
}

