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

public class OCOCOCCRHCHOHCCHOROCHRHOIIIIRR
extends com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
implements Serializable {
    private static final long CROICRIRIOIHIHOORRCIRCIRORORCH = 1L;
    public static final String ROIRHRCROROCCCIIIHOIIROHOOIRRR = "post_id";
    @SerializedName(value="post_id")
    private String OHOIHCOCRIRRRRCHIOCCRROCCROOOC;
    public static final String OCIRCIICHCCHIORIIRIHIOROROCOOI = "interaction_type";
    @SerializedName(value="interaction_type")
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OICOHIHIOROHRIRIIHCHOCOHHCCHOH;
    public static HashSet<String> ICIRCOCOCIOCCCOHHIHHOIRHICRCHC = new HashSet();
    public static HashSet<String> RHCOROCOCRHCCOHCOHOROIIIRIHCII;

    public OCOCOCCRHCHOHCCHOROCHRHOIIIIRR() {
        super();
    }

    public OCOCOCCRHCHOHCCHOROCHRHOIIIIRR RIIICORIRHHHRIRCROICROOIIORCOI(String string) {
        this.OHOIHCOCRIRRRRCHIOCCRROCCROOOC = string;
        return this;
    }

    @Nonnull
    public String OOHIORROICIOOIIORRHRCHIHCRCIHR() {
        return this.OHOIHCOCRIRRRRCHIOCCRROCCROOOC;
    }

    public void HCIOROHIIHHIRCIRCRIHCROICOOOCR(String string) {
        this.OHOIHCOCRIRRRRCHIOCCRROCCROOOC = string;
    }

    public OCOCOCCRHCHOHCCHOROCHRHOIIIIRR CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        this.OICOHIHIOROHRIRIIHCHOCOHHCCHOH = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        return this;
    }

    @Nonnull
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HIOOCCRHRHROOOCIIRHHORORHOOIIH() {
        return this.OICOHIHIOROHRIRIIHCHOCOHHCCHOH;
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        this.OICOHIHIOROHRIRIIHCHOCOHHCCHOH = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR = (OCOCOCCRHCHOHCCHOROCHRHOIIIIRR)object;
        return Objects.equals(this.OHOIHCOCRIRRRRCHIOCCRROCCROOOC, oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.OHOIHCOCRIRRRRCHIOCCRROCCROOOC) && Objects.equals((Object)this.OICOHIHIOROHRIRIIHCHOCOHHCCHOH, (Object)oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.OICOHIHIOROHRIRIIHCHOCOHHCCHOH) && super.equals(object);
    }

    @Override
    public int hashCode() {
        return Objects.hash(new Object[]{this.OHOIHCOCRIRRRRCHIOCCRROCCROOOC, this.OICOHIHIOROHRIRIIHCHOCOHHCCHOH, super.hashCode()});
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("class GameBlogPostInteractionEventData {\n");
        stringBuilder.append("    ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(super.toString())).append("\n");
        stringBuilder.append("    postId: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.OHOIHCOCRIRRRRCHIOCCRROCCROOOC)).append("\n");
        stringBuilder.append("    interactionType: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI((Object)this.OICOHIHIOROHRIRIIHCHOCOHHCCHOH)).append("\n");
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
            throw new IllegalArgumentException(String.format("The required field(s) %s in GameBlogPostInteractionEventData is not found in the empty JSON string", RHCOROCOCRHCCOHCOHOROIIIRIHCII.toString()));
        }
        Set<Map.Entry<String, JsonElement>> set = jsonElement.getAsJsonObject().entrySet();
        for (Map.Entry<String, JsonElement> entry : set) {
            if (ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.contains(entry.getKey())) continue;
            throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `GameBlogPostInteractionEventData` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
        for (String string : RHCOROCOCRHCCOHCOHOROIIIRIHCII) {
            if (jsonElement.getAsJsonObject().get(string) != null) continue;
            throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", string, jsonElement.toString()));
        }
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        if (!jsonObject.get("post_id").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `post_id` to be a primitive type in the JSON string but got `%s`", jsonObject.get("post_id").toString()));
        }
        if (!jsonObject.get("interaction_type").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `interaction_type` to be a primitive type in the JSON string but got `%s`", jsonObject.get("interaction_type").toString()));
        }
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.validateJsonElement(jsonObject.get("interaction_type"));
    }

    public static OCOCOCCRHCHOHCCHOROCHRHOIIIIRR CCCIIHRCCROORCCCRCRICHICOIOHHH(String string) {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().fromJson(string, OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.class);
    }

    @Override
    public String IIOHIHHOIRROOCCRCRIRCRCRCCCRRI() {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().toJson(this);
    }

    static {
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("player_uuid");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("installation_id");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("overwolf_muid");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("timestamp");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("event_id");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("assetserver_session_id");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("launch_id");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("inbound_location");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("location");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("minecraft_version");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("lunar_client_git_commit");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("lunar_client_git_branch");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("lunar_client_semver");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("lunar_client_ui_git_commit");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("lunar_client_ui_git_branch");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("operating_system");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("operating_system_release");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("cpu_architecture");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("launcher_version");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("canary_token");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("ichor_modules");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("gl_extensions");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("installed_mods");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("wearer_uuid");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("wearer_cosmetic_ids");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("wearer_outfit_id");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("trigger");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("geo_location");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("post_id");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("interaction_type");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII = new HashSet();
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("post_id");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("interaction_type");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("installation_id");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("installed_mods");
    }

    @JsonAdapter(value=CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class)
    public static enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
        IMPRESSION("impression"),
        CLICK("click");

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

            public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO ROHRORIOICHORHHHCRCIIRRHCCCOIR(JsonReader jsonReader) {
                String string = jsonReader.nextString();
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.fromValue(string);
            }

            @Override
            public /* synthetic */ Object read(JsonReader jsonReader) {
                return this.ROHRORIOICHORHHHCRCIIRRHCCCOIR(jsonReader);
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
            if (!OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.class.isAssignableFrom(typeToken.getRawType())) {
                return null;
            }
            final TypeAdapter<JsonElement> typeAdapter = gson.getAdapter(JsonElement.class);
            final TypeAdapter<OCOCOCCRHCHOHCCHOROCHRHOIIIIRR> typeAdapter2 = gson.getDelegateAdapter(this, TypeToken.get(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.class));
            return new TypeAdapter<OCOCOCCRHCHOHCCHOROCHRHOIIIIRR>(){

                public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonWriter jsonWriter, OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR) {
                    JsonObject jsonObject = typeAdapter2.toJsonTree(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR).getAsJsonObject();
                    typeAdapter.write(jsonWriter, jsonObject);
                }

                public OCOCOCCRHCHOHCCHOROCHRHOIIIIRR HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(JsonReader jsonReader) {
                    JsonElement jsonElement = (JsonElement)typeAdapter.read(jsonReader);
                    return (OCOCOCCRHCHOHCCHOROCHRHOIIIIRR)typeAdapter2.fromJsonTree(jsonElement);
                }

                @Override
                public /* synthetic */ Object read(JsonReader jsonReader) {
                    return this.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(jsonReader);
                }

                @Override
                public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonWriter, (OCOCOCCRHCHOHCCHOROCHRHOIIIIRR)object);
                }
            }.nullSafe();
        }
    }
}

