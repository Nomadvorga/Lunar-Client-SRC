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

public class RHRIIIOICIOOICOHOIHHIIRORHORIR
extends com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
implements Serializable {
    private static final long ICRHICRHRIOHRORRIHIIHOIIROIOHC = 1L;
    public static final String ORRIROCCOHHIIRHHRIOROOHICIRIOC = "interaction_type";
    @SerializedName(value="interaction_type")
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHROCRROCCORRIOOORORRCIRIOH;
    public static final String IOCOIHCIHCHCIHOOICIHHHOCORHCOH = "promotion_type";
    @SerializedName(value="promotion_type")
    private String ICOOIOIOOIHIRIICHRICCIHHRRHHCC;
    public static HashSet<String> ICIRCOCOCIOCCCOHHIHHOIRHICRCHC = new HashSet();
    public static HashSet<String> RHCOROCOCRHCCOHCOHOROIIIRIHCII;

    public RHRIIIOICIOOICOHOIHHIIRORHORIR() {
        super();
    }

    public RHRIIIOICIOOICOHOIHHIIRORHORIR CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        this.CIOOHROCRROCCORRIOOORORRCIRIOH = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        return this;
    }

    @Nonnull
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CICICICCRCCCIIRIHRRRIHCOCCCRCI() {
        return this.CIOOHROCRROCCORRIOOORORRCIRIOH;
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        this.CIOOHROCRROCCORRIOOORORRCIRIOH = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
    }

    public RHRIIIOICIOOICOHOIHHIIRORHORIR OCRRHOIHRICOCOOCCCCRCRRORRRIRR(String string) {
        this.ICOOIOIOOIHIRIICHRICCIHHRRHHCC = string;
        return this;
    }

    @Nonnull
    public String IIHRIHOCOOHROHCHCCRCHCHHRORIHI() {
        return this.ICOOIOIOOIHIRIICHRICCIHHRRHHCC;
    }

    public void IRRRHCCICRHCRIOOCIRHRIHHORHORI(String string) {
        this.ICOOIOIOOIHIRIICHRICCIHHRRHHCC = string;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR = (RHRIIIOICIOOICOHOIHHIIRORHORIR)object;
        return Objects.equals((Object)this.CIOOHROCRROCCORRIOOORORRCIRIOH, (Object)rHRIIIOICIOOICOHOIHHIIRORHORIR.CIOOHROCRROCCORRIOOORORRCIRIOH) && Objects.equals(this.ICOOIOIOOIHIRIICHRICCIHHRRHHCC, rHRIIIOICIOOICOHOIHHIIRORHORIR.ICOOIOIOOIHIRIICHRICCIHHRRHHCC) && super.equals(object);
    }

    @Override
    public int hashCode() {
        return Objects.hash(new Object[]{this.CIOOHROCRROCCORRIOOORORRCIRIOH, this.ICOOIOIOOIHIRIICHRICCIHHRRHHCC, super.hashCode()});
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("class GamePromotionInteractionEventData {\n");
        stringBuilder.append("    ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(super.toString())).append("\n");
        stringBuilder.append("    interactionType: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI((Object)this.CIOOHROCRROCCORRIOOORORRCIRIOH)).append("\n");
        stringBuilder.append("    promotionType: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.ICOOIOIOOIHIRIICHRICCIHHRRHHCC)).append("\n");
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
            throw new IllegalArgumentException(String.format("The required field(s) %s in GamePromotionInteractionEventData is not found in the empty JSON string", RHCOROCOCRHCCOHCOHOROIIIRIHCII.toString()));
        }
        Set<Map.Entry<String, JsonElement>> set = jsonElement.getAsJsonObject().entrySet();
        for (Map.Entry<String, JsonElement> entry : set) {
            if (ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.contains(entry.getKey())) continue;
            throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `GamePromotionInteractionEventData` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
        for (String string : RHCOROCOCRHCCOHCOHOROIIIRIHCII) {
            if (jsonElement.getAsJsonObject().get(string) != null) continue;
            throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", string, jsonElement.toString()));
        }
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        if (!jsonObject.get("interaction_type").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `interaction_type` to be a primitive type in the JSON string but got `%s`", jsonObject.get("interaction_type").toString()));
        }
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.validateJsonElement(jsonObject.get("interaction_type"));
        if (!jsonObject.get("promotion_type").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `promotion_type` to be a primitive type in the JSON string but got `%s`", jsonObject.get("promotion_type").toString()));
        }
    }

    public static RHRIIIOICIOOICOHOIHHIIRORHORIR OOIRHICIRHHHCOIRRRHIRCHCIOCOII(String string) {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().fromJson(string, RHRIIIOICIOOICOHOIHHIIRORHORIR.class);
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
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("interaction_type");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("promotion_type");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII = new HashSet();
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("interaction_type");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("promotion_type");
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

            public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OCOIRIOIHHHOOIRICRIOCRORIIOROI(JsonReader jsonReader) {
                String string = jsonReader.nextString();
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.fromValue(string);
            }

            @Override
            public /* synthetic */ Object read(JsonReader jsonReader) {
                return this.OCOIRIOIHHHOOIRICRIOCRORIIOROI(jsonReader);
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
            if (!RHRIIIOICIOOICOHOIHHIIRORHORIR.class.isAssignableFrom(typeToken.getRawType())) {
                return null;
            }
            final TypeAdapter<JsonElement> typeAdapter = gson.getAdapter(JsonElement.class);
            final TypeAdapter<RHRIIIOICIOOICOHOIHHIIRORHORIR> typeAdapter2 = gson.getDelegateAdapter(this, TypeToken.get(RHRIIIOICIOOICOHOIHHIIRORHORIR.class));
            return new TypeAdapter<RHRIIIOICIOOICOHOIHHIIRORHORIR>(){

                public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonWriter jsonWriter, RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR) {
                    JsonObject jsonObject = typeAdapter2.toJsonTree(rHRIIIOICIOOICOHOIHHIIRORHORIR).getAsJsonObject();
                    typeAdapter.write(jsonWriter, jsonObject);
                }

                public RHRIIIOICIOOICOHOIHHIIRORHORIR OICHIRCRICRRCCOCCIRIIOCOOHOHCR(JsonReader jsonReader) {
                    JsonElement jsonElement = (JsonElement)typeAdapter.read(jsonReader);
                    return (RHRIIIOICIOOICOHOIHHIIRORHORIR)typeAdapter2.fromJsonTree(jsonElement);
                }

                @Override
                public /* synthetic */ Object read(JsonReader jsonReader) {
                    return this.OICHIRCRICRRCCOCCIRIIOCOOHOHCR(jsonReader);
                }

                @Override
                public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonWriter, (RHRIIIOICIOOICOHOIHHIIRORHORIR)object);
                }
            }.nullSafe();
        }
    }
}

