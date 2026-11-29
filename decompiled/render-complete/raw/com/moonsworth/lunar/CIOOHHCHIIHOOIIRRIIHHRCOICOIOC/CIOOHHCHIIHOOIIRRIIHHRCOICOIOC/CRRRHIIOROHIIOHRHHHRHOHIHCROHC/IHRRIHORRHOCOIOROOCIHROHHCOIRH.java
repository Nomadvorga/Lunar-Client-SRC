/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OICHIRCRICRRCCOCCIRIIOCOOHOHCR;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public class IHRRIHORRHOCOIOROOCIHROHHCOIRH
extends com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
implements Serializable {
    private static final long OIIOROIHHHHRIORIHICRHIOICOCIOI = 1L;
    public static final String CHCIICCOIIOCHRRIIRCRCIOORRIOOH = "session_type";
    @SerializedName(value="session_type")
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CICHHOIRHHOHIHICIIIICCHOCRORCH;
    public static final String ROHROICCHIICCIHIICCIRIHHCCRRCH = "duration_ms";
    @SerializedName(value="duration_ms")
    private BigDecimal RHOIOHIHROOCRCOOHRHHRHHIOOOOOR;
    public static final String OCRIOORRCCICRCIRHHCHCHOHIIRIRO = "timelines";
    @SerializedName(value="timelines")
    private List<OICHIRCRICRRCCOCCIRIIOCOOHOHCR> ROIRIRIOCRCCCIOIIHHCOHOCRRIHRO = new ArrayList<OICHIRCRICRRCCOCCIRIIOCOOHOHCR>();
    public static final String IOOHORIHRCOCCOCRRHRCHOCCORIROO = "fast_rewind";
    @SerializedName(value="fast_rewind")
    private Boolean OICHCIROIRRCORRCHIRRIHICICCIIO;
    public static HashSet<String> ICIRCOCOCIOCCCOHHIHHOIRHICRCHC = new HashSet();
    public static HashSet<String> RHCOROCOCRHCCOHCOHOROIIIRIHCII;

    public IHRRIHORRHOCOIOROOCIHROHHCOIRH() {
        super();
    }

    public IHRRIHORRHOCOIOROOCIHROHHCOIRH CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        this.CICHHOIRHHOHIHICIIIICCHOCRORCH = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        return this;
    }

    @Nonnull
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RRCOHHOROHOIOHORRROIHCOCRRHROR() {
        return this.CICHHOIRHHOHIHICIIIICCHOCRORCH;
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        this.CICHHOIRHHOHIHICIIIICCHOCRORCH = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
    }

    public IHRRIHORRHOCOIOROOCIHROHHCOIRH CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(BigDecimal bigDecimal) {
        this.RHOIOHIHROOCRCOOHRHHRHHIOOOOOR = bigDecimal;
        return this;
    }

    @Nonnull
    public BigDecimal RCROOCHOCIRIRHCOHOCORRHCRCHIOI() {
        return this.RHOIOHIHROOCRCOOHRHHRHHIOOOOOR;
    }

    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(BigDecimal bigDecimal) {
        this.RHOIOHIHROOCRCOOHRHHRHHIOOOOOR = bigDecimal;
    }

    public IHRRIHORRHOCOIOROOCIHROHHCOIRH ROHRORIOICHORHHHCRCIIRRHCCCOIR(List<OICHIRCRICRRCCOCCIRIIOCOOHOHCR> list) {
        this.ROIRIRIOCRCCCIOIIHHCOHOCRRIHRO = list;
        return this;
    }

    public IHRRIHORRHOCOIOROOCIHROHHCOIRH CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OICHIRCRICRRCCOCCIRIIOCOOHOHCR oICHIRCRICRRCCOCCIRIIOCOOHOHCR) {
        if (this.ROIRIRIOCRCCCIOIIHHCOHOCRRIHRO == null) {
            this.ROIRIRIOCRCCCIOIIHHCOHOCRRIHRO = new ArrayList<OICHIRCRICRRCCOCCIRIIOCOOHOHCR>();
        }
        this.ROIRIRIOCRCCCIOIIHHCOHOCRRIHRO.add(oICHIRCRICRRCCOCCIRIIOCOOHOHCR);
        return this;
    }

    @Nullable
    public List<OICHIRCRICRRCCOCCIRIIOCOOHOHCR> ORHCORIOORICHOCHOHHCCRRHOICOCH() {
        return this.ROIRIRIOCRCCCIOIIHHCOHOCRRIHRO;
    }

    public void COOCOOOHIOOOOCHRIRIRORHOHIOCHR(List<OICHIRCRICRRCCOCCIRIIOCOOHOHCR> list) {
        this.ROIRIRIOCRCCCIOIIHHCOHOCRRIHRO = list;
    }

    public IHRRIHORRHOCOIOROOCIHROHHCOIRH CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Boolean bl) {
        this.OICHCIROIRRCORRCHIRRIHICICCIIO = bl;
        return this;
    }

    @Nullable
    public Boolean RCHOHOHRIRRCICROCRHIHHRIHIRICH() {
        return this.OICHCIROIRRCORRCHIRRIHICICCIIO;
    }

    public void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(Boolean bl) {
        this.OICHCIROIRRCORRCHIRRIHICICCIIO = bl;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        IHRRIHORRHOCOIOROOCIHROHHCOIRH iHRRIHORRHOCOIOROOCIHROHHCOIRH = (IHRRIHORRHOCOIOROOCIHROHHCOIRH)object;
        return Objects.equals((Object)this.CICHHOIRHHOHIHICIIIICCHOCRORCH, (Object)iHRRIHORRHOCOIOROOCIHROHHCOIRH.CICHHOIRHHOHIHICIIIICCHOCRORCH) && Objects.equals(this.RHOIOHIHROOCRCOOHRHHRHHIOOOOOR, iHRRIHORRHOCOIOROOCIHROHHCOIRH.RHOIOHIHROOCRCOOHRHHRHHIOOOOOR) && Objects.equals(this.ROIRIRIOCRCCCIOIIHHCOHOCRRIHRO, iHRRIHORRHOCOIOROOCIHROHHCOIRH.ROIRIRIOCRCCCIOIIHHCOHOCRRIHRO) && Objects.equals(this.OICHCIROIRRCORRCHIRRIHICICCIIO, iHRRIHORRHOCOIOROOCIHROHHCOIRH.OICHCIROIRRCORRCHIRRIHICICCIIO) && super.equals(object);
    }

    @Override
    public int hashCode() {
        return Objects.hash(new Object[]{this.CICHHOIRHHOHIHICIIIICCHOCRORCH, this.RHOIOHIHROOCRCOOHRHHRHHIOOOOOR, this.ROIRIRIOCRCCCIOIIHHCOHOCRRIHRO, this.OICHCIROIRRCORRCHIRRIHICICCIIO, super.hashCode()});
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("class GameRewindEditorSessionEventData {\n");
        stringBuilder.append("    ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(super.toString())).append("\n");
        stringBuilder.append("    sessionType: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI((Object)this.CICHHOIRHHOHIHICIIIICCHOCRORCH)).append("\n");
        stringBuilder.append("    durationMs: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.RHOIOHIHROOCRCOOHRHHRHHIOOOOOR)).append("\n");
        stringBuilder.append("    timelines: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.ROIRIRIOCRCCCIOIIHHCOHOCRRIHRO)).append("\n");
        stringBuilder.append("    fastRewind: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.OICHCIROIRRCORRCHIRRIHICICCIIO)).append("\n");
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
        JsonArray jsonArray;
        if (jsonElement == null && !RHCOROCOCRHCCOHCOHOROIIIRIHCII.isEmpty()) {
            throw new IllegalArgumentException(String.format("The required field(s) %s in GameRewindEditorSessionEventData is not found in the empty JSON string", RHCOROCOCRHCCOHCOHOROIIIRIHCII.toString()));
        }
        Set<Map.Entry<String, JsonElement>> set = jsonElement.getAsJsonObject().entrySet();
        for (Map.Entry<String, JsonElement> entry2 : set) {
            if (ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.contains(entry2.getKey())) continue;
            throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `GameRewindEditorSessionEventData` properties. JSON: %s", entry2.getKey(), jsonElement.toString()));
        }
        for (String string : RHCOROCOCRHCCOHCOHOROIIIRIHCII) {
            if (jsonElement.getAsJsonObject().get(string) != null) continue;
            throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", string, jsonElement.toString()));
        }
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        if (!jsonObject.get("session_type").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `session_type` to be a primitive type in the JSON string but got `%s`", jsonObject.get("session_type").toString()));
        }
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.validateJsonElement(jsonObject.get("session_type"));
        if (jsonObject.get("timelines") != null && !jsonObject.get("timelines").isJsonNull() && (jsonArray = jsonObject.getAsJsonArray("timelines")) != null) {
            if (!jsonObject.get("timelines").isJsonArray()) {
                throw new IllegalArgumentException(String.format("Expected the field `timelines` to be an array in the JSON string but got `%s`", jsonObject.get("timelines").toString()));
            }
            for (int i = 0; i < jsonArray.size(); ++i) {
                OICHIRCRICRRCCOCCIRIIOCOOHOHCR.validateJsonElement(jsonArray.get(i));
            }
        }
    }

    public static IHRRIHORRHOCOIOROOCIHROHHCOIRH OOHIORROICIOOIIORRHRCHIHCRCIHR(String string) {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().fromJson(string, IHRRIHORRHOCOIOROOCIHROHHCOIRH.class);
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
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("session_type");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("duration_ms");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("timelines");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("fast_rewind");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII = new HashSet();
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("session_type");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("duration_ms");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("installation_id");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("installed_mods");
    }

    @JsonAdapter(value=CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class)
    public static enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
        PROJECT("project"),
        QUICK_VIEW("quick_view");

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

            public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(JsonReader jsonReader) {
                String string = jsonReader.nextString();
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.fromValue(string);
            }

            @Override
            public /* synthetic */ Object read(JsonReader jsonReader) {
                return this.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(jsonReader);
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
            if (!IHRRIHORRHOCOIOROOCIHROHHCOIRH.class.isAssignableFrom(typeToken.getRawType())) {
                return null;
            }
            final TypeAdapter<JsonElement> typeAdapter = gson.getAdapter(JsonElement.class);
            final TypeAdapter<IHRRIHORRHOCOIOROOCIHROHHCOIRH> typeAdapter2 = gson.getDelegateAdapter(this, TypeToken.get(IHRRIHORRHOCOIOROOCIHROHHCOIRH.class));
            return new TypeAdapter<IHRRIHORRHOCOIOROOCIHROHHCOIRH>(){

                public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonWriter jsonWriter, IHRRIHORRHOCOIOROOCIHROHHCOIRH iHRRIHORRHOCOIOROOCIHROHHCOIRH) {
                    JsonObject jsonObject = typeAdapter2.toJsonTree(iHRRIHORRHOCOIOROOCIHROHHCOIRH).getAsJsonObject();
                    typeAdapter.write(jsonWriter, jsonObject);
                }

                public IHRRIHORRHOCOIOROOCIHROHHCOIRH HRCICCIHHCRCROOIHHCIIHRHOIHOOI(JsonReader jsonReader) {
                    JsonElement jsonElement = (JsonElement)typeAdapter.read(jsonReader);
                    return (IHRRIHORRHOCOIOROOCIHROHHCOIRH)typeAdapter2.fromJsonTree(jsonElement);
                }

                @Override
                public /* synthetic */ Object read(JsonReader jsonReader) {
                    return this.HRCICCIHHCRCROOIHHCIIHRHOIHOOI(jsonReader);
                }

                @Override
                public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonWriter, (IHRRIHORRHOCOIOROOCIHROHHCOIRH)object);
                }
            }.nullSafe();
        }
    }
}

