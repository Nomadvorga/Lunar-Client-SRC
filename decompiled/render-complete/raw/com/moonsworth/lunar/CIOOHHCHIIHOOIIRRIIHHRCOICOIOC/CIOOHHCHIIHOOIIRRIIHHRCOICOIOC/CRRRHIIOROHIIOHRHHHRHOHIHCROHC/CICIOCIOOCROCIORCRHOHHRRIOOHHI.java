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
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCICIOHOOIIHHHIRCHORHIIHOHRIR;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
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

public class CICIOCIOOCROCIORCRHOHHRRIOOHHI
extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
implements Serializable {
    private static final long CRICHOIIRORRHOOOICROHIIHRHCCRC = 1L;
    public static final String CICCHRIOIIOIOIRCRCOHIHRHIRIOHR = "duration_ms";
    @SerializedName(value="duration_ms")
    private BigDecimal RHOIOHIHROOCRCOOHRHHRHHIOOOOOR;
    public static final String CICROCHOCHICCHRHHCHOHHHROHIRIR = "locations";
    @SerializedName(value="locations")
    private List<COCICIOHOOIIHHHIRCHORHIIHOHRIR> RRRRHIHHRICROIRHCIHOICOIHIHHCO = new ArrayList<COCICIOHOOIIHHHIRCHORHIIHOHRIR>();
    public static final String IORRHHCRCRICHHOCHRCOCIOIHHRHOR = "shadow_rewind";
    @SerializedName(value="shadow_rewind")
    private Boolean IHICCIOHICICOHCCRIOIIRCHIROICR = false;
    public static final String HRIORROCHCICHCHCIRHRIRHCCCCOII = "mic_recording";
    @SerializedName(value="mic_recording")
    private Boolean HCIHRCIIIOIHOCCOHCHOCRHHOHRCIR = false;
    public static final String HCRCCIRICIICHCHROIOOIIHOHHIIOI = "system_audio_recording";
    @SerializedName(value="system_audio_recording")
    private Boolean HRRICRHICORRROICICRCHRCIOHHHIR = false;
    public static HashSet<String> ICIRCOCOCIOCCCOHHIHHOIRHICRCHC = new HashSet();
    public static HashSet<String> RHCOROCOCRHCCOHCOHOROIIIRIHCII;

    public CICIOCIOOCROCIORCRHOHHRRIOOHHI() {
        super();
    }

    public CICIOCIOOCROCIORCRHOHHRRIOOHHI RHRIIIOICIOOICOHOIHHIIRORHORIR(BigDecimal bigDecimal) {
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

    public CICIOCIOOCROCIORCRHOHHRRIOOHHI CRHICOOOCRHRIIHHOHHCRHICHIHROC(List<COCICIOHOOIIHHHIRCHORHIIHOHRIR> list) {
        this.RRRRHIHHRICROIRHCIHOICOIHIHHCO = list;
        return this;
    }

    public CICIOCIOOCROCIORCRHOHHRRIOOHHI CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(COCICIOHOOIIHHHIRCHORHIIHOHRIR cOCICIOHOOIIHHHIRCHORHIIHOHRIR) {
        if (this.RRRRHIHHRICROIRHCIHOICOIHIHHCO == null) {
            this.RRRRHIHHRICROIRHCIHOICOIHIHHCO = new ArrayList<COCICIOHOOIIHHHIRCHORHIIHOHRIR>();
        }
        this.RRRRHIHHRICROIRHCIHOICOIHIHHCO.add(cOCICIOHOOIIHHHIRCHORHIIHOHRIR);
        return this;
    }

    @Nonnull
    public List<COCICIOHOOIIHHHIRCHORHIIHOHRIR> OOCRHRIRROHCIHRRCOIROIHOCRIHRO() {
        return this.RRRRHIHHRICROIRHCIHOICOIHIHHCO;
    }

    public void IHRRIHORRHOCOIOROOCIHROHHCOIRH(List<COCICIOHOOIIHHHIRCHORHIIHOHRIR> list) {
        this.RRRRHIHHRICROIRHCIHOICOIHIHHCO = list;
    }

    public CICIOCIOOCROCIORCRHOHHRRIOOHHI ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Boolean bl) {
        this.IHICCIOHICICOHCCRIOIIRCHIROICR = bl;
        return this;
    }

    @Nullable
    public Boolean RCHHHRIHROOIHRIHCCIIHRICIRORHC() {
        return this.IHICCIOHICICOHCCRIOIIRCHIROICR;
    }

    public void HRIIORRRCCIIHRRIOHOHHIHROCIOHI(Boolean bl) {
        this.IHICCIOHICICOHCCRIOIIRCHIROICR = bl;
    }

    public CICIOCIOOCROCIORCRHOHHRRIOOHHI OOOIOHCCCRHHIIRHHIORRIOIRORICO(Boolean bl) {
        this.HCIHRCIIIOIHOCCOHCHOCRHHOHRCIR = bl;
        return this;
    }

    @Nullable
    public Boolean CCOROHICRRICCICCIIOIIORRRIRHIC() {
        return this.HCIHRCIIIOIHOCCOHCHOCRHHOHRCIR;
    }

    public void CRIHCRIRROOHHOHCCHOCIICHHIRRHR(Boolean bl) {
        this.HCIHRCIIIOIHOCCOHCHOCRHHOHRCIR = bl;
    }

    public CICIOCIOOCROCIORCRHOHHRRIOOHHI RRHICHRIRRRCORIIIOICHIOIROCCRO(Boolean bl) {
        this.HRRICRHICORRROICICRCHRCIOHHHIR = bl;
        return this;
    }

    @Nullable
    public Boolean HCCOHCROCRROOOCRIROCOOHORHOHII() {
        return this.HRRICRHICORRROICICRCHRCIOHHHIR;
    }

    public void OHICCRROROHOORIOHHOIHIHHIRCOHC(Boolean bl) {
        this.HRRICRHICORRROICICRCHRCIOHHHIR = bl;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        CICIOCIOOCROCIORCRHOHHRRIOOHHI cICIOCIOOCROCIORCRHOHHRRIOOHHI = (CICIOCIOOCROCIORCRHOHHRRIOOHHI)object;
        return Objects.equals(this.RHOIOHIHROOCRCOOHRHHRHHIOOOOOR, cICIOCIOOCROCIORCRHOHHRRIOOHHI.RHOIOHIHROOCRCOOHRHHRHHIOOOOOR) && Objects.equals(this.RRRRHIHHRICROIRHCIHOICOIHIHHCO, cICIOCIOOCROCIORCRHOHHRRIOOHHI.RRRRHIHHRICROIRHCIHOICOIHIHHCO) && Objects.equals(this.IHICCIOHICICOHCCRIOIIRCHIROICR, cICIOCIOOCROCIORCRHOHHRRIOOHHI.IHICCIOHICICOHCCRIOIIRCHIROICR) && Objects.equals(this.HCIHRCIIIOIHOCCOHCHOCRHHOHRCIR, cICIOCIOOCROCIORCRHOHHRRIOOHHI.HCIHRCIIIOIHOCCOHCHOCRHHOHRCIR) && Objects.equals(this.HRRICRHICORRROICICRCHRCIOHHHIR, cICIOCIOOCROCIORCRHOHHRRIOOHHI.HRRICRHICORRROICICRCHRCIOHHHIR) && super.equals(object);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.RHOIOHIHROOCRCOOHRHHRHHIOOOOOR, this.RRRRHIHHRICROIRHCIHOICOIHIHHCO, this.IHICCIOHICICOHCCRIOIIRCHIROICR, this.HCIHRCIIIOIHOCCOHCHOCRHHOHRCIR, this.HRRICRHICORRROICICRCHRCIOHHHIR, super.hashCode());
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("class GameRewindRecordingEventData {\n");
        stringBuilder.append("    ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(super.toString())).append("\n");
        stringBuilder.append("    durationMs: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.RHOIOHIHROOCRCOOHRHHRHHIOOOOOR)).append("\n");
        stringBuilder.append("    locations: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.RRRRHIHHRICROIRHCIHOICOIHIHHCO)).append("\n");
        stringBuilder.append("    shadowRewind: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI((Object)this.IHICCIOHICICOHCCRIOIIRCHIROICR)).append("\n");
        stringBuilder.append("    micRecording: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI((Object)this.HCIHRCIIIOIHOCCOHCHOCRHHOHRCIR)).append("\n");
        stringBuilder.append("    systemAudioRecording: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI((Object)this.HRRICRHICORRROICICRCHRCIOHHHIR)).append("\n");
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
            throw new IllegalArgumentException(String.format("The required field(s) %s in GameRewindRecordingEventData is not found in the empty JSON string", RHCOROCOCRHCCOHCOHOROIIIRIHCII.toString()));
        }
        Set<Map.Entry<String, JsonElement>> set = jsonElement.getAsJsonObject().entrySet();
        for (Map.Entry<String, JsonElement> entry2 : set) {
            if (ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.contains(entry2.getKey())) continue;
            throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `GameRewindRecordingEventData` properties. JSON: %s", entry2.getKey(), jsonElement.toString()));
        }
        for (String string : RHCOROCOCRHCCOHCOHOROIIIRIHCII) {
            if (jsonElement.getAsJsonObject().get(string) != null) continue;
            throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", string, jsonElement.toString()));
        }
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        if (!jsonObject.get("locations").isJsonArray()) {
            throw new IllegalArgumentException(String.format("Expected the field `locations` to be an array in the JSON string but got `%s`", jsonObject.get("locations").toString()));
        }
        JsonArray jsonArray = jsonObject.getAsJsonArray("locations");
        for (int i = 0; i < jsonArray.size(); ++i) {
            COCICIOHOOIIHHHIRCHORHIIHOHRIR.validateJsonElement(jsonArray.get(i));
        }
    }

    public static CICIOCIOOCROCIORCRHOHHRRIOOHHI IIHRRRRRHOIRHIIHHORIORCHCOHIRH(String string) {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().fromJson(string, CICIOCIOOCROCIORCRHOHHRRIOOHHI.class);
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
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("duration_ms");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("locations");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("shadow_rewind");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("mic_recording");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("system_audio_recording");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII = new HashSet();
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("duration_ms");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("locations");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("installation_id");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("installed_mods");
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements TypeAdapterFactory {
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        @Override
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
            if (!CICIOCIOOCROCIORCRHOHHRRIOOHHI.class.isAssignableFrom(typeToken.getRawType())) {
                return null;
            }
            final TypeAdapter<JsonElement> typeAdapter = gson.getAdapter(JsonElement.class);
            final TypeAdapter<CICIOCIOOCROCIORCRHOHHRRIOOHHI> typeAdapter2 = gson.getDelegateAdapter(this, TypeToken.get(CICIOCIOOCROCIORCRHOHHRRIOOHHI.class));
            return new TypeAdapter<CICIOCIOOCROCIORCRHOHHRRIOOHHI>(){

                public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonWriter jsonWriter, CICIOCIOOCROCIORCRHOHHRRIOOHHI cICIOCIOOCROCIORCRHOHHRRIOOHHI) {
                    JsonObject jsonObject = typeAdapter2.toJsonTree(cICIOCIOOCROCIORCRHOHHRRIOOHHI).getAsJsonObject();
                    typeAdapter.write(jsonWriter, jsonObject);
                }

                public CICIOCIOOCROCIORCRHOHHRRIOOHHI IRIRRICCOHORHCCCIIOHOOCOIIROHI(JsonReader jsonReader) {
                    JsonElement jsonElement = (JsonElement)typeAdapter.read(jsonReader);
                    return (CICIOCIOOCROCIORCRHOHHRRIOOHHI)typeAdapter2.fromJsonTree(jsonElement);
                }

                @Override
                public /* synthetic */ Object read(JsonReader jsonReader) {
                    return this.IRIRRICCOHORHCCCIIOHOOCOIIROHI(jsonReader);
                }

                @Override
                public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonWriter, (CICIOCIOOCROCIORCRHOHHRRIOOHHI)object);
                }
            }.nullSafe();
        }
    }
}

