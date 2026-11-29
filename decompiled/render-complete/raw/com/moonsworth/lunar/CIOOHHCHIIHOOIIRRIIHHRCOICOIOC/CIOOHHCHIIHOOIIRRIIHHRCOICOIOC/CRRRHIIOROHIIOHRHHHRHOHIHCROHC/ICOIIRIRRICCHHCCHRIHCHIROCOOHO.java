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
import javax.annotation.Nullable;

public class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
implements Serializable {
    private static final long COICOHIIRHIHIRRICCROCCIHCHRCOI = 1L;
    public static final String ICICIOOORCCCCHCCRHRCHIOOHOOROR = "id";
    @SerializedName(value="id")
    private String id;
    public static final String OICHCOHRIHROHHICHRHIIOOHCIIOIH = "name";
    @SerializedName(value="name")
    private String name;
    public static final String RIOOOCICOOICIOCHCRHIICOOIRHHHI = "version";
    @SerializedName(value="version")
    private String version;
    public static final String RIHCCORIIOOHOIHHICCHRRHRCHHCIH = "type";
    @SerializedName(value="type")
    private String type;
    public static HashSet<String> ICIRCOCOCIOCCCOHHIHHOIRHICRCHC = new HashSet();
    public static HashSet<String> RHCOROCOCRHCCOHCOHOROIIIRIHCII;

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO() {
        super();
    }

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO CCIOOIIHCICRRIRHCOHCOIOCORRIRC(String string) {
        this.id = string;
        return this;
    }

    @Nullable
    public String getId() {
        return this.id;
    }

    public void setId(String string) {
        this.id = string;
    }

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO HRRIRIIHRHHHCHCRIHCRROCOOCOICI(String string) {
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

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO RCOICIHIROCHHIHOICCIIOOIRHOHII(String string) {
        this.version = string;
        return this;
    }

    @Nullable
    public String getVersion() {
        return this.version;
    }

    public void setVersion(String string) {
        this.version = string;
    }

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO OCCCRIOCCCOCOHHROCOICRIIHCICIC(String string) {
        this.type = string;
        return this;
    }

    @Nullable
    public String getType() {
        return this.type;
    }

    public void setType(String string) {
        this.type = string;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = (ICOIIRIRRICCHHCCHRIHCHIROCOOHO)object;
        return Objects.equals(this.id, iCOIIRIRRICCHHCCHRIHCHIROCOOHO.id) && Objects.equals(this.name, iCOIIRIRRICCHHCCHRIHCHIROCOOHO.name) && Objects.equals(this.version, iCOIIRIRRICCHHCCHRIHCHIROCOOHO.version) && Objects.equals(this.type, iCOIIRIRRICCHHCCHRIHCHIROCOOHO.type);
    }

    public int hashCode() {
        return Objects.hash(this.id, this.name, this.version, this.type);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("class BaseGameEventInstalledModsInner {\n");
        stringBuilder.append("    id: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.id)).append("\n");
        stringBuilder.append("    name: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.name)).append("\n");
        stringBuilder.append("    version: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.version)).append("\n");
        stringBuilder.append("    type: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.type)).append("\n");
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
            throw new IllegalArgumentException(String.format("The required field(s) %s in BaseGameEventInstalledModsInner is not found in the empty JSON string", RHCOROCOCRHCCOHCOHOROIIIRIHCII.toString()));
        }
        Set<Map.Entry<String, JsonElement>> set = jsonElement.getAsJsonObject().entrySet();
        for (Map.Entry<String, JsonElement> entry : set) {
            if (ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.contains(entry.getKey())) continue;
            throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `BaseGameEventInstalledModsInner` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        if (jsonObject.get("id") != null && !jsonObject.get("id").isJsonNull() && !jsonObject.get("id").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `id` to be a primitive type in the JSON string but got `%s`", jsonObject.get("id").toString()));
        }
        if (jsonObject.get("name") != null && !jsonObject.get("name").isJsonNull() && !jsonObject.get("name").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `name` to be a primitive type in the JSON string but got `%s`", jsonObject.get("name").toString()));
        }
        if (jsonObject.get("version") != null && !jsonObject.get("version").isJsonNull() && !jsonObject.get("version").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `version` to be a primitive type in the JSON string but got `%s`", jsonObject.get("version").toString()));
        }
        if (jsonObject.get("type") != null && !jsonObject.get("type").isJsonNull() && !jsonObject.get("type").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `type` to be a primitive type in the JSON string but got `%s`", jsonObject.get("type").toString()));
        }
    }

    public static ICOIIRIRRICCHHCCHRIHCHIROCOOHO HIICRROROOHOHROORCHHCIIRRCIORC(String string) {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().fromJson(string, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class);
    }

    public String IIOHIHHOIRROOCCRCRIRCRCRCCCRRI() {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().toJson(this);
    }

    static {
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("id");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("name");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("version");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("type");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII = new HashSet();
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements TypeAdapterFactory {
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        @Override
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
            if (!ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class.isAssignableFrom(typeToken.getRawType())) {
                return null;
            }
            final TypeAdapter<JsonElement> typeAdapter = gson.getAdapter(JsonElement.class);
            final TypeAdapter<ICOIIRIRRICCHHCCHRIHCHIROCOOHO> typeAdapter2 = gson.getDelegateAdapter(this, TypeToken.get(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class));
            return new TypeAdapter<ICOIIRIRRICCHHCCHRIHCHIROCOOHO>(){

                public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonWriter jsonWriter, ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO) {
                    JsonObject jsonObject = typeAdapter2.toJsonTree(iCOIIRIRRICCHHCCHRIHCHIROCOOHO).getAsJsonObject();
                    typeAdapter.write(jsonWriter, jsonObject);
                }

                public ICOIIRIRRICCHHCCHRIHCHIROCOOHO HRIIORRRCCIIHRRIOHOHHIHROCIOHI(JsonReader jsonReader) {
                    JsonElement jsonElement = (JsonElement)typeAdapter.read(jsonReader);
                    ICOIIRIRRICCHHCCHRIHCHIROCOOHO.validateJsonElement(jsonElement);
                    return (ICOIIRIRRICCHHCCHRIHCHIROCOOHO)typeAdapter2.fromJsonTree(jsonElement);
                }

                @Override
                public /* synthetic */ Object read(JsonReader jsonReader) {
                    return this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(jsonReader);
                }

                @Override
                public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonWriter, (ICOIIRIRRICCHHCCHRIHCHIROCOOHO)object);
                }
            }.nullSafe();
        }
    }
}

