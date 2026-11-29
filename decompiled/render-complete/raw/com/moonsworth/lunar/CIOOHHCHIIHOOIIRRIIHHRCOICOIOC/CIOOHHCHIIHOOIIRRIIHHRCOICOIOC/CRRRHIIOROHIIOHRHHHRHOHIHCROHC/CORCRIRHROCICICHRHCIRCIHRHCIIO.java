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
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CCIHRCIHIIRIRCCRORROORHRRRICCC;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OCOIRIOIHHHOOIRICRIOCRORIIOROI;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public class CORCRIRHROCICICHRHCIRCIHRHCIIO
extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
implements Serializable {
    private static final long HHHOICIIIRCHHOIOCRRRIRHOROOCHH = 1L;
    public static final String COORCROIOIIHIRRCOHOOOHHICRRCII = "length_ms";
    @SerializedName(value="length_ms")
    private BigDecimal RRCHOHCICHCHHHRRRRCRCCRRCRIOHH;
    public static final String RHOIIIRRIRCHCHOHORICOCCRHHIROO = "path";
    @SerializedName(value="path")
    private String path;
    public static final String COOIRRORHICRCRORHIIOORCRRCHRHC = "format";
    @SerializedName(value="format")
    private String format;
    public static final String OOOCHRCHHIOOHICCOICIHIHOHRRCOR = "codec";
    @SerializedName(value="codec")
    private String RICIIOCRRIRRRCOIORCHRICHIOCIII;
    public static final String COHIRIOHIORRRIOHCOIRHRRHIOCHRC = "encoder";
    @SerializedName(value="encoder")
    private String HOIIRHRRRCHCOIHHCIOOOCCCIORIIR;
    public static final String RHOCOHHRHCCIRCRRIROHORCIHIOHOO = "resolution";
    @SerializedName(value="resolution")
    private CCIHRCIHIIRIRCCRORROORHRRRICCC RIOCCHCRRCCOIOHHORHRCIIICCRIIO;
    public static final String CRIICHIRRCHHICHIOHIOIOHHIRIIRI = "framerate";
    @SerializedName(value="framerate")
    private BigDecimal IRIHCHCOHCRRCHIOORCHRORHOOHIRH;
    public static final String CRCORRCHCOOOHORCHIOCHCCIHHOCOH = "bitrate";
    @SerializedName(value="bitrate")
    private String HOICHCRIORCOCICIHHOROHIOIHHCCR;
    public static final String CCCRCHCORCIIRCRRORRCCIIRROOIRO = "audio";
    @SerializedName(value="audio")
    private OCOIRIOIHHHOOIRICRIOCRORIIOROI ICOIHHIROHOOIHICHORCCCOCHORRRH;
    public static HashSet<String> ICIRCOCOCIOCCCOHHIHHOIRHICRCHC = new HashSet();
    public static HashSet<String> RHCOROCOCRHCCOHCOHOROIIIRIHCII;

    public CORCRIRHROCICICHRHCIRCIHRHCIIO() {
        super();
    }

    public CORCRIRHROCICICHRHCIRCIHRHCIIO COCIOCRRHIIRIROIHICIROOIIHCHIR(BigDecimal bigDecimal) {
        this.RRCHOHCICHCHHHRRRRCRCCRRCRIOHH = bigDecimal;
        return this;
    }

    @Nonnull
    public BigDecimal IHIHICCCCHRHHOHICICOIHCCIRRIII() {
        return this.RRCHOHCICHCHHHRRRRCRCCRRCRIOHH;
    }

    public void HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(BigDecimal bigDecimal) {
        this.RRCHOHCICHCHHHRRRRCRCCRRCRIOHH = bigDecimal;
    }

    public CORCRIRHROCICICHRHCIRCIHRHCIIO ORHCORIOORICHOCHOHHCCRRHOICOCH(String string) {
        this.path = string;
        return this;
    }

    @Nonnull
    public String getPath() {
        return this.path;
    }

    public void RCHOHOHRIRRCICROCRHIHHRIHIRICH(String string) {
        this.path = string;
    }

    public CORCRIRHROCICICHRHCIRCIHRHCIIO HRIHCRHHRICRORRIRORRCCOHHCIOCR(String string) {
        this.format = string;
        return this;
    }

    @Nonnull
    public String getFormat() {
        return this.format;
    }

    public void ICRHHCCCCORROROOCRCIROCCRHHCCR(String string) {
        this.format = string;
    }

    public CORCRIRHROCICICHRHCIRCIHRHCIIO CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(String string) {
        this.RICIIOCRRIRRRCOIORCHRICHIOCIII = string;
        return this;
    }

    @Nonnull
    public String RRIHCHOIICRRHOOHCICHCRIIOCOCHC() {
        return this.RICIIOCRRIRRRCOIORCHRICHIOCIII;
    }

    public void HIRIRRCOOOORIICRCCCRCRRCIRCRHO(String string) {
        this.RICIIOCRRIRRRCOIORCHRICHIOCIII = string;
    }

    public CORCRIRHROCICICHRHCIRCIHRHCIIO CIHCOHCHICIIRHIHRCCIRORRIOOHHO(String string) {
        this.HOIIRHRRRCHCOIHHCIOOOCCCIORIIR = string;
        return this;
    }

    @Nonnull
    public String HICOHIHCROOORCCICHOOOOORRCHOIC() {
        return this.HOIIRHRRRCHCOIHHCIOOOCCCIORIIR;
    }

    public void IIOCORIORHRIIHHRIOIIHHRIHOCRRC(String string) {
        this.HOIIRHRRRCHCOIHHCIOOOCCCIORIIR = string;
    }

    public CORCRIRHROCICICHRHCIRCIHRHCIIO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CCIHRCIHIIRIRCCRORROORHRRRICCC cCIHRCIHIIRIRCCRORROORHRRRICCC) {
        this.RIOCCHCRRCCOIOHHORHRCIIICCRIIO = cCIHRCIHIIRIRCCRORROORHRRRICCC;
        return this;
    }

    @Nonnull
    public CCIHRCIHIIRIRCCRORROORHRRRICCC HIROOCOHCROOIIICROIHHCHCORORIO() {
        return this.RIOCCHCRRCCOIOHHORHRCIIICCRIIO;
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CCIHRCIHIIRIRCCRORROORHRRRICCC cCIHRCIHIIRIRCCRORROORHRRRICCC) {
        this.RIOCCHCRRCCOIOHHORHRCIIICCRIIO = cCIHRCIHIIRIRCCRORROORHRRRICCC;
    }

    public CORCRIRHROCICICHRHCIRCIHRHCIIO ROHRORIOICHORHHHCRCIIRRHCCCOIR(BigDecimal bigDecimal) {
        this.IRIHCHCOHCRRCHIOORCHRORHOOHIRH = bigDecimal;
        return this;
    }

    @Nullable
    public BigDecimal HHCICROCIOHICHCIIRRHCIOIHHCIOR() {
        return this.IRIHCHCOHCRRCHIOORCHRORHOOHIRH;
    }

    public void COOCOOOHIOOOOCHRIRIRORHOHIOCHR(BigDecimal bigDecimal) {
        this.IRIHCHCOHCRRCHIOORCHRORHOOHIRH = bigDecimal;
    }

    public CORCRIRHROCICICHRHCIRCIHRHCIIO OCCHRIHOHCRHRROIRHOOCHICOHHRCR(String string) {
        this.HOICHCRIORCOCICIHHOROHIOIHHCCR = string;
        return this;
    }

    @Nonnull
    public String IHORIORCORHCCCIHHHIICHIHOHICIC() {
        return this.HOICHCRIORCOCICIHHOROHIOIHHCCR;
    }

    public void HHHIRIIOCCHHRORHCOCROIHCOCIHRI(String string) {
        this.HOICHCRIORCOCICIHHOROHIOIHHCCR = string;
    }

    public CORCRIRHROCICICHRHCIRCIHRHCIIO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOIRIOIHHHOOIRICRIOCRORIIOROI oCOIRIOIHHHOOIRICRIOCRORIIOROI) {
        this.ICOIHHIROHOOIHICHORCCCOCHORRRH = oCOIRIOIHHHOOIRICRIOCRORIIOROI;
        return this;
    }

    @Nullable
    public OCOIRIOIHHHOOIRICRIOCRORIIOROI RRRHRHICRHOCRRIIROORCHRHOICHCO() {
        return this.ICOIHHIROHOOIHICHORCCCOCHORRRH;
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OCOIRIOIHHHOOIRICRIOCRORIIOROI oCOIRIOIHHHOOIRICRIOCRORIIOROI) {
        this.ICOIHHIROHOOIHICHORCCCOCHORRRH = oCOIRIOIHHHOOIRICRIOCRORIIOROI;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        CORCRIRHROCICICHRHCIRCIHRHCIIO cORCRIRHROCICICHRHCIRCIHRHCIIO = (CORCRIRHROCICICHRHCIRCIHRHCIIO)object;
        return Objects.equals(this.RRCHOHCICHCHHHRRRRCRCCRRCRIOHH, cORCRIRHROCICICHRHCIRCIHRHCIIO.RRCHOHCICHCHHHRRRRCRCCRRCRIOHH) && Objects.equals(this.path, cORCRIRHROCICICHRHCIRCIHRHCIIO.path) && Objects.equals(this.format, cORCRIRHROCICICHRHCIRCIHRHCIIO.format) && Objects.equals(this.RICIIOCRRIRRRCOIORCHRICHIOCIII, cORCRIRHROCICICHRHCIRCIHRHCIIO.RICIIOCRRIRRRCOIORCHRICHIOCIII) && Objects.equals(this.HOIIRHRRRCHCOIHHCIOOOCCCIORIIR, cORCRIRHROCICICHRHCIRCIHRHCIIO.HOIIRHRRRCHCOIHHCIOOOCCCIORIIR) && Objects.equals(this.RIOCCHCRRCCOIOHHORHRCIIICCRIIO, cORCRIRHROCICICHRHCIRCIHRHCIIO.RIOCCHCRRCCOIOHHORHRCIIICCRIIO) && Objects.equals(this.IRIHCHCOHCRRCHIOORCHRORHOOHIRH, cORCRIRHROCICICHRHCIRCIHRHCIIO.IRIHCHCOHCRRCHIOORCHRORHOOHIRH) && Objects.equals(this.HOICHCRIORCOCICIHHOROHIOIHHCCR, cORCRIRHROCICICHRHCIRCIHRHCIIO.HOICHCRIORCOCICIHHOROHIOIHHCCR) && Objects.equals(this.ICOIHHIROHOOIHICHORCCCOCHORRRH, cORCRIRHROCICICHRHCIRCIHRHCIIO.ICOIHHIROHOOIHICHORCCCOCHORRRH) && super.equals(object);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.RRCHOHCICHCHHHRRRRCRCCRRCRIOHH, this.path, this.format, this.RICIIOCRRIRRRCOIORCHRICHIOCIII, this.HOIIRHRRRCHCOIHHCIOOOCCCIORIIR, this.RIOCCHCRRCCOIOHHORHRCIIICCRIIO, this.IRIHCHCOHCRRCHIOORCHRORHOOHIRH, this.HOICHCRIORCOCICIHHOROHIOIHHCCR, this.ICOIHHIROHOOIHICHORCCCOCHORRRH, super.hashCode());
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("class GameRewindProjectExportEventData {\n");
        stringBuilder.append("    ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(super.toString())).append("\n");
        stringBuilder.append("    lengthMs: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.RRCHOHCICHCHHHRRRRCRCCRRCRIOHH)).append("\n");
        stringBuilder.append("    path: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.path)).append("\n");
        stringBuilder.append("    format: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.format)).append("\n");
        stringBuilder.append("    codec: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.RICIIOCRRIRRRCOIORCHRICHIOCIII)).append("\n");
        stringBuilder.append("    encoder: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.HOIIRHRRRCHCOIHHCIOOOCCCIORIIR)).append("\n");
        stringBuilder.append("    resolution: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.RIOCCHCRRCCOIOHHORHRCIIICCRIIO)).append("\n");
        stringBuilder.append("    framerate: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.IRIHCHCOHCRRCHIOORCHRORHOOHIRH)).append("\n");
        stringBuilder.append("    bitrate: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.HOICHCRIORCOCICIHHOROHIOIHHCCR)).append("\n");
        stringBuilder.append("    audio: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.ICOIHHIROHOOIHICHORCCCOCHORRRH)).append("\n");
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
            throw new IllegalArgumentException(String.format("The required field(s) %s in GameRewindProjectExportEventData is not found in the empty JSON string", RHCOROCOCRHCCOHCOHOROIIIRIHCII.toString()));
        }
        Set<Map.Entry<String, JsonElement>> set = jsonElement.getAsJsonObject().entrySet();
        for (Map.Entry<String, JsonElement> entry : set) {
            if (ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.contains(entry.getKey())) continue;
            throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `GameRewindProjectExportEventData` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
        for (String string : RHCOROCOCRHCCOHCOHOROIIIRIHCII) {
            if (jsonElement.getAsJsonObject().get(string) != null) continue;
            throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", string, jsonElement.toString()));
        }
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        if (!jsonObject.get("path").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `path` to be a primitive type in the JSON string but got `%s`", jsonObject.get("path").toString()));
        }
        if (!jsonObject.get("format").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `format` to be a primitive type in the JSON string but got `%s`", jsonObject.get("format").toString()));
        }
        if (!jsonObject.get("codec").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `codec` to be a primitive type in the JSON string but got `%s`", jsonObject.get("codec").toString()));
        }
        if (!jsonObject.get("encoder").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `encoder` to be a primitive type in the JSON string but got `%s`", jsonObject.get("encoder").toString()));
        }
        CCIHRCIHIIRIRCCRORROORHRRRICCC.validateJsonElement(jsonObject.get("resolution"));
        if (!jsonObject.get("bitrate").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `bitrate` to be a primitive type in the JSON string but got `%s`", jsonObject.get("bitrate").toString()));
        }
        if (jsonObject.get("audio") != null && !jsonObject.get("audio").isJsonNull()) {
            OCOIRIOIHHHOOIRICRIOCRORIIOROI.validateJsonElement(jsonObject.get("audio"));
        }
    }

    public static CORCRIRHROCICICHRHCIRCIHRHCIIO HHCOHRHHHOICHORIHROCHRROOHRIHI(String string) {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().fromJson(string, CORCRIRHROCICICHRHCIRCIHRHCIIO.class);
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
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("length_ms");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("path");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("format");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("codec");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("encoder");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("resolution");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("framerate");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("bitrate");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("audio");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII = new HashSet();
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("length_ms");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("path");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("format");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("codec");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("encoder");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("resolution");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("framerate");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("bitrate");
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
            if (!CORCRIRHROCICICHRHCIRCIHRHCIIO.class.isAssignableFrom(typeToken.getRawType())) {
                return null;
            }
            final TypeAdapter<JsonElement> typeAdapter = gson.getAdapter(JsonElement.class);
            final TypeAdapter<CORCRIRHROCICICHRHCIRCIHRHCIIO> typeAdapter2 = gson.getDelegateAdapter(this, TypeToken.get(CORCRIRHROCICICHRHCIRCIHRHCIIO.class));
            return new TypeAdapter<CORCRIRHROCICICHRHCIRCIHRHCIIO>(){

                public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonWriter jsonWriter, CORCRIRHROCICICHRHCIRCIHRHCIIO cORCRIRHROCICICHRHCIRCIHRHCIIO) {
                    JsonObject jsonObject = typeAdapter2.toJsonTree(cORCRIRHROCICICHRHCIRCIHRHCIIO).getAsJsonObject();
                    typeAdapter.write(jsonWriter, jsonObject);
                }

                public CORCRIRHROCICICHRHCIRCIHRHCIIO HRIOHIIRHHRHHCRORHHIIIICCRRICC(JsonReader jsonReader) {
                    JsonElement jsonElement = (JsonElement)typeAdapter.read(jsonReader);
                    return (CORCRIRHROCICICHRHCIRCIHRHCIIO)typeAdapter2.fromJsonTree(jsonElement);
                }

                @Override
                public /* synthetic */ Object read(JsonReader jsonReader) {
                    return this.HRIOHIIRHHRHHCRORHHIIIICCRRICC(jsonReader);
                }

                @Override
                public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonWriter, (CORCRIRHROCICICHRHCIRCIHRHCIIO)object);
                }
            }.nullSafe();
        }
    }
}

