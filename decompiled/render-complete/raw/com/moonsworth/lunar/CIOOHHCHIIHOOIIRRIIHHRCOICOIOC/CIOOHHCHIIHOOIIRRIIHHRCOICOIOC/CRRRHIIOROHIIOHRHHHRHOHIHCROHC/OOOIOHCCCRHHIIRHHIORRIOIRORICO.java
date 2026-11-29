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
import java.io.Serializable;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.annotation.Nullable;

public class OOOIOHCCCRHHIIRHHIORRIOIRORICO
implements Serializable {
    private static final long HORHOHRHCIHRRCHOHRRRCOHIOCHCIC = 1L;
    public static final String OORCIRIHOOHOOIIOIICCOCICOORIIC = "host_uuid";
    @SerializedName(value="host_uuid")
    private String OCCCCHHRRIRIIHIICRRIORHCRCOHRO;
    public static final String CHCHHICOCCCOCHRIHRICCOIHOIOCIO = "host_username";
    @SerializedName(value="host_username")
    private String CROCIHRCHRHIIHHOIIIRRHOHIOORIC;
    public static HashSet<String> ICIRCOCOCIOCCCOHHIHHOIRHICRCHC = new HashSet();
    public static HashSet<String> RHCOROCOCRHCCOHCOHOROIIIRIHCII;

    public OOOIOHCCCRHHIIRHHIORRIOIRORICO() {
        super();
    }

    public OOOIOHCCCRHHIIRHHIORRIOIRORICO HHICRHICCCHHHHCHIRORCOHIOIOOOH(String string) {
        this.OCCCCHHRRIRIIHIICRRIORHCRCOHRO = string;
        return this;
    }

    @Nullable
    public String HRRHHHIIHHOCIRCHHIHIOIRIIRCRCO() {
        return this.OCCCCHHRRIRIIHIICRRIORHCRCOHRO;
    }

    public void RCIROCCCRORRRCOCCOIRIOIROCIICH(String string) {
        this.OCCCCHHRRIRIIHIICRRIORHCRCOHRO = string;
    }

    public OOOIOHCCCRHHIIRHHIORRIOIRORICO CHRCRHIHIIIHCRIHHOHHCCCHHHICOC(String string) {
        this.CROCIHRCHRHIIHHOIIIRRHOHIOORIC = string;
        return this;
    }

    @Nullable
    public String IROHHIRHRCOOHRHIOOCRHCHHIIRRII() {
        return this.CROCIHRCHRHIIHHOIIIRRHOHIOORIC;
    }

    public void IICICHCOORCHOCOHHHRIICIRCOOROC(String string) {
        this.CROCIHRCHRHIIHHOIIIRRHOHIOORIC = string;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = (OOOIOHCCCRHHIIRHHIORRIOIRORICO)object;
        return Objects.equals(this.OCCCCHHRRIRIIHIICRRIORHCRCOHRO, oOOIOHCCCRHHIIRHHIORRIOIRORICO.OCCCCHHRRIRIIHIICRRIORHCRCOHRO) && Objects.equals(this.CROCIHRCHRHIIHHOIIIRRHOHIOORIC, oOOIOHCCCRHHIIRHHIORRIOIRORICO.CROCIHRCHRHIIHHOIIIRRHOHIOORIC);
    }

    public int hashCode() {
        return Objects.hash(this.OCCCCHHRRIRIIHIICRRIORHCRCOHRO, this.CROCIHRCHRHIIHHOIIIRRHOHIOORIC);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("class BaseGameEventLocationHostedWorld {\n");
        stringBuilder.append("    hostUuid: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.OCCCCHHRRIRIIHIICRRIORHCRCOHRO)).append("\n");
        stringBuilder.append("    hostUsername: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.CROCIHRCHRHIIHHOIIIRRHOHIOORIC)).append("\n");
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
            throw new IllegalArgumentException(String.format("The required field(s) %s in BaseGameEventLocationHostedWorld is not found in the empty JSON string", RHCOROCOCRHCCOHCOHOROIIIRIHCII.toString()));
        }
        Set<Map.Entry<String, JsonElement>> set = jsonElement.getAsJsonObject().entrySet();
        for (Map.Entry<String, JsonElement> entry : set) {
            if (ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.contains(entry.getKey())) continue;
            throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `BaseGameEventLocationHostedWorld` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        if (jsonObject.get("host_uuid") != null && !jsonObject.get("host_uuid").isJsonNull() && !jsonObject.get("host_uuid").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `host_uuid` to be a primitive type in the JSON string but got `%s`", jsonObject.get("host_uuid").toString()));
        }
        if (jsonObject.get("host_username") != null && !jsonObject.get("host_username").isJsonNull() && !jsonObject.get("host_username").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `host_username` to be a primitive type in the JSON string but got `%s`", jsonObject.get("host_username").toString()));
        }
    }

    public static OOOIOHCCCRHHIIRHHIORRIOIRORICO HCROIIRROOIHHCRIHOIOCRHRCHRORH(String string) {
        return com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().fromJson(string, OOOIOHCCCRHHIIRHHIORRIOIRORICO.class);
    }

    public String IIOHIHHOIRROOCCRCRIRCRCRCCCRRI() {
        return com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().toJson(this);
    }

    static {
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("host_uuid");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("host_username");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII = new HashSet();
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements TypeAdapterFactory {
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        @Override
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
            if (!OOOIOHCCCRHHIIRHHIORRIOIRORICO.class.isAssignableFrom(typeToken.getRawType())) {
                return null;
            }
            final TypeAdapter<JsonElement> typeAdapter = gson.getAdapter(JsonElement.class);
            final TypeAdapter<OOOIOHCCCRHHIIRHHIORRIOIRORICO> typeAdapter2 = gson.getDelegateAdapter(this, TypeToken.get(OOOIOHCCCRHHIIRHHIORRIOIRORICO.class));
            return new TypeAdapter<OOOIOHCCCRHHIIRHHIORRIOIRORICO>(){

                public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonWriter jsonWriter, OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO) {
                    JsonObject jsonObject = typeAdapter2.toJsonTree(oOOIOHCCCRHHIIRHHIORRIOIRORICO).getAsJsonObject();
                    typeAdapter.write(jsonWriter, jsonObject);
                }

                public OOOIOHCCCRHHIIRHHIORRIOIRORICO CRIHCRIRROOHHOHCCHOCIICHHIRRHR(JsonReader jsonReader) {
                    JsonElement jsonElement = (JsonElement)typeAdapter.read(jsonReader);
                    OOOIOHCCCRHHIIRHHIORRIOIRORICO.validateJsonElement(jsonElement);
                    return (OOOIOHCCCRHHIIRHHIORRIOIRORICO)typeAdapter2.fromJsonTree(jsonElement);
                }

                @Override
                public /* synthetic */ Object read(JsonReader jsonReader) {
                    return this.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(jsonReader);
                }

                @Override
                public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonWriter, (OOOIOHCCCRHHIIRHHIORRIOIRORICO)object);
                }
            }.nullSafe();
        }
    }
}

