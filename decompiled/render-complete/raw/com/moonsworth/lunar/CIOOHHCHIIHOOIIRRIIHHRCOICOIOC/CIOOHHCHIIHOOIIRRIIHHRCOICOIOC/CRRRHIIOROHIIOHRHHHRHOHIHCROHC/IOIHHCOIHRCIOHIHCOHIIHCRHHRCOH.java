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
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.annotation.Nonnull;

public class IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH
extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
implements Serializable {
    private static final long HCRCRCRIIOIHCCOIIOOIIRIOIRCIRR = 1L;
    public static final String IRRCICIOCCICCHIHCICIHROHOIIIII = "layer";
    @SerializedName(value="layer")
    private HHIICHROIRHHCIRCIIOCOOHICCRIOC OOOCIHOOCRRCCOIHIHOCHHRCICHHCH;
    public static HashSet<String> ICIRCOCOCIOCCCOHHIHHOIRHICRCHC = new HashSet();
    public static HashSet<String> RHCOROCOCRHCCOHCOHOROIIIRIHCII;

    public IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH() {
        super();
    }

    public IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(HHIICHROIRHHCIRCIIOCOOHICCRIOC hHIICHROIRHHCIRCIIOCOOHICCRIOC) {
        this.OOOCIHOOCRRCCOIHIHOCHHRCICHHCH = hHIICHROIRHHCIRCIIOCOOHICCRIOC;
        return this;
    }

    @Nonnull
    public HHIICHROIRHHCIRCIIOCOOHICCRIOC RCHCRROHHCHOCOCRCICIICCICIHRIC() {
        return this.OOOCIHOOCRRCCOIHIHOCHHRCICHHCH;
    }

    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(HHIICHROIRHHCIRCIIOCOOHICCRIOC hHIICHROIRHHCIRCIIOCOOHICCRIOC) {
        this.OOOCIHOOCRRCCOIHIHOCHHRCICHHCH = hHIICHROIRHHCIRCIIOCOOHICCRIOC;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH iOIHHCOIHRCIOHIHCOHIIHCRHHRCOH = (IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH)object;
        return Objects.equals(this.OOOCIHOOCRRCCOIHIHOCHHRCICHHCH, iOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOOCIHOOCRRCCOIHIHOCHHRCICHHCH) && super.equals(object);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.OOOCIHOOCRRCCOIHIHOCHHRCICHHCH, super.hashCode());
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("class GameRewindLayerAddEventData {\n");
        stringBuilder.append("    ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(super.toString())).append("\n");
        stringBuilder.append("    layer: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.OOOCIHOOCRRCCOIHIHOCHHRCICHHCH)).append("\n");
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
            throw new IllegalArgumentException(String.format("The required field(s) %s in GameRewindLayerAddEventData is not found in the empty JSON string", RHCOROCOCRHCCOHCOHOROIIIRIHCII.toString()));
        }
        Set<Map.Entry<String, JsonElement>> set = jsonElement.getAsJsonObject().entrySet();
        for (Map.Entry<String, JsonElement> entry : set) {
            if (ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.contains(entry.getKey())) continue;
            throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `GameRewindLayerAddEventData` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
        for (String string : RHCOROCOCRHCCOHCOHOROIIIRIHCII) {
            if (jsonElement.getAsJsonObject().get(string) != null) continue;
            throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", string, jsonElement.toString()));
        }
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        HHIICHROIRHHCIRCIIOCOOHICCRIOC.validateJsonElement(jsonObject.get("layer"));
    }

    public static IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH HRHIOCRCOIROOCRROCHOIICHCCROIH(String string) {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().fromJson(string, IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.class);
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
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("layer");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII = new HashSet();
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("layer");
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
            if (!IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.class.isAssignableFrom(typeToken.getRawType())) {
                return null;
            }
            final TypeAdapter<JsonElement> typeAdapter = gson.getAdapter(JsonElement.class);
            final TypeAdapter<IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH> typeAdapter2 = gson.getDelegateAdapter(this, TypeToken.get(IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.class));
            return new TypeAdapter<IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH>(){

                public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonWriter jsonWriter, IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH iOIHHCOIHRCIOHIHCOHIIHCRHHRCOH) {
                    JsonObject jsonObject = typeAdapter2.toJsonTree(iOIHHCOIHRCIOHIHCOHIIHCRHHRCOH).getAsJsonObject();
                    typeAdapter.write(jsonWriter, jsonObject);
                }

                public IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH COCICIOHOOIIHHHIRCHORHIIHOHRIR(JsonReader jsonReader) {
                    JsonElement jsonElement = (JsonElement)typeAdapter.read(jsonReader);
                    return (IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH)typeAdapter2.fromJsonTree(jsonElement);
                }

                @Override
                public /* synthetic */ Object read(JsonReader jsonReader) {
                    return this.COCICIOHOOIIHHHIRCHORHIIHOHRIR(jsonReader);
                }

                @Override
                public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonWriter, (IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH)object);
                }
            }.nullSafe();
        }
    }
}

