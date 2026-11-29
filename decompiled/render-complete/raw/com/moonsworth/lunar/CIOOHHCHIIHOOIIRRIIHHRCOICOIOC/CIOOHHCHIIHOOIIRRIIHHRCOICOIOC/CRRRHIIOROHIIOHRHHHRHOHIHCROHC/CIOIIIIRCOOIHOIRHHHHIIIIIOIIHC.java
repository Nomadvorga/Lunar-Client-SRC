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
import javax.annotation.Nullable;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
implements Serializable {
    private static final long ICICICCCCIIOIROIRHRCROICORCHII = 1L;
    public static final String HRHOCCCIROCHRHCICOCRRROOCIIRHH = "type";
    @SerializedName(value="type")
    private String type;
    public static final String RCROIRIHIHHHRCHROCHRCCCICCROHR = "server_ip";
    @SerializedName(value="server_ip")
    private String serverIp;
    public static HashSet<String> ICIRCOCOCIOCCCOHHIHHOIRHICRCHC = new HashSet();
    public static HashSet<String> RHCOROCOCRHCCOHCOHOROIIIRIHCII;

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
        super();
    }

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC CHROIIOOOOICOOOROICIRHHOOORHHR(String string) {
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

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC IIHCHIIHCOIICRRCIOCOIRHHHHHRHR(String string) {
        this.serverIp = string;
        return this;
    }

    @Nullable
    public String getServerIp() {
        return this.serverIp;
    }

    public void OCHHHHHRIHRHHOORORCIHOOOIOHIRC(String string) {
        this.serverIp = string;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)object;
        return Objects.equals(this.type, cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.type) && Objects.equals(this.serverIp, cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.serverIp);
    }

    public int hashCode() {
        return Objects.hash(this.type, this.serverIp);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("class BaseGameEventInboundLocation {\n");
        stringBuilder.append("    type: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.type)).append("\n");
        stringBuilder.append("    serverIp: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.serverIp)).append("\n");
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
            throw new IllegalArgumentException(String.format("The required field(s) %s in BaseGameEventInboundLocation is not found in the empty JSON string", RHCOROCOCRHCCOHCOHOROIIIRIHCII.toString()));
        }
        Set<Map.Entry<String, JsonElement>> set = jsonElement.getAsJsonObject().entrySet();
        for (Map.Entry<String, JsonElement> entry : set) {
            if (ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.contains(entry.getKey())) continue;
            throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `BaseGameEventInboundLocation` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
        for (String string : RHCOROCOCRHCCOHCOHOROIIIRIHCII) {
            if (jsonElement.getAsJsonObject().get(string) != null) continue;
            throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", string, jsonElement.toString()));
        }
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        if (!jsonObject.get("type").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `type` to be a primitive type in the JSON string but got `%s`", jsonObject.get("type").toString()));
        }
        if (jsonObject.get("server_ip") != null && !jsonObject.get("server_ip").isJsonNull() && !jsonObject.get("server_ip").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `server_ip` to be a primitive type in the JSON string but got `%s`", jsonObject.get("server_ip").toString()));
        }
    }

    public static CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC HCCHCOOHHRCRCCOROCHHCHRIIRCIRR(String string) {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().fromJson(string, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class);
    }

    public String IIOHIHHOIRROOCCRCRIRCRCRCCCRRI() {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().toJson(this);
    }

    static {
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("type");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("server_ip");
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
            if (!CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class.isAssignableFrom(typeToken.getRawType())) {
                return null;
            }
            final TypeAdapter<JsonElement> typeAdapter = gson.getAdapter(JsonElement.class);
            final TypeAdapter<CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> typeAdapter2 = gson.getDelegateAdapter(this, TypeToken.get(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class));
            return new TypeAdapter<CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC>(){

                public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonWriter jsonWriter, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
                    JsonObject jsonObject = typeAdapter2.toJsonTree(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC).getAsJsonObject();
                    typeAdapter.write(jsonWriter, jsonObject);
                }

                public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC ICOIIRIRRICCHHCCHRIHCHIROCOOHO(JsonReader jsonReader) {
                    JsonElement jsonElement = (JsonElement)typeAdapter.read(jsonReader);
                    CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.validateJsonElement(jsonElement);
                    return (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)typeAdapter2.fromJsonTree(jsonElement);
                }

                @Override
                public /* synthetic */ Object read(JsonReader jsonReader) {
                    return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(jsonReader);
                }

                @Override
                public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonWriter, (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)object);
                }
            }.nullSafe();
        }
    }
}

