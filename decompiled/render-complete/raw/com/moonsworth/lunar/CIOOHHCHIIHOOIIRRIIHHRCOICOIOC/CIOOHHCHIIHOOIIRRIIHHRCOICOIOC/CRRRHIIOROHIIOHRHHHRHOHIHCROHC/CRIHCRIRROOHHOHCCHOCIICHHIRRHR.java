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

public class CRIHCRIRROOHHOHCCHOCIICHHIRRHR
implements Serializable {
    private static final long IOCCCCHCCRCROCHROIRCHCHHHRIOHC = 1L;
    public static final String HOCHIIRIOIRORCHIRHCOORORCIOCHR = "server_mappings_id";
    @SerializedName(value="server_mappings_id")
    private String OOCOICCCRHRHHORIIOOOHCHROROOCI;
    public static final String HRORHRCOCCRRRCOOCICOOIIHHOIORO = "rich_status_source";
    @SerializedName(value="rich_status_source")
    private String RORIIRIHCOCCRRORHRIHRRROOOHOOO;
    public static final String CHCOIIHRHRCOHROOORCOHHHCIRHCHI = "rich_status_game_name";
    @SerializedName(value="rich_status_game_name")
    private String CHHIORCOCROOHIRHRORRICCOHHHHCO;
    public static final String HOCOICHCHHHCIOHCIIIOOCCRHOHCCO = "rich_status_game_variant_name";
    @SerializedName(value="rich_status_game_variant_name")
    private String IHOHIOCIIOHCOHRCHOHOHHHIOCOCII;
    public static final String RROOCHRHHOOHRIRICRIOROCIRCCCRR = "rich_status_game_state";
    @SerializedName(value="rich_status_game_state")
    private String OICOHRRRIIROHHCIHCRRRIOHCCRROC;
    public static final String HRRCOOIIOIIICOCOCCIROHHRIOIRRC = "rich_status_player_state";
    @SerializedName(value="rich_status_player_state")
    private String ROCOHOOIRICOHRRCORHOROOCHOHIRC;
    public static final String OCCCHHHRROCIOIIRHOCRHIOCCRHCRC = "rich_status_map_name";
    @SerializedName(value="rich_status_map_name")
    private String CRICRRRRCICCOHOOOCCHOOROIHCRCH;
    public static final String CCHOOROORRIIIRCHIROHHRIIHIRRIC = "rich_status_sub_server";
    @SerializedName(value="rich_status_sub_server")
    private String OCCICOHIOIHOIIIIOCICIHCRIIHIHI;
    public static HashSet<String> ICIRCOCOCIOCCCOHHIHHOIRHICRCHC = new HashSet();
    public static HashSet<String> RHCOROCOCRHCCOHCOHOROIIIRIHCII;

    public CRIHCRIRROOHHOHCCHOCIICHHIRRHR() {
        super();
    }

    public CRIHCRIRROOHHOHCCHOCIICHHIRRHR RCRRCRHHHROHIICRIORCORRRHOIHOO(String string) {
        this.OOCOICCCRHRHHORIIOOOHCHROROOCI = string;
        return this;
    }

    @Nullable
    public String getServerMappingsId() {
        return this.OOCOICCCRHRHHORIIOOOHCHROROOCI;
    }

    public void CCOICHHORHHIHOCCROHHOHORCOOCII(String string) {
        this.OOCOICCCRHRHHORIIOOOHCHROROOCI = string;
    }

    public CRIHCRIRROOHHOHCCHOCIICHHIRRHR CCCIIRCCRROOHRROOHRICOCRRIIHOO(String string) {
        this.RORIIRIHCOCCRRORHRIHRRROOOHOOO = string;
        return this;
    }

    @Nullable
    public String OIRHRIHCRIIIROHRCHRHRHHICCRCIR() {
        return this.RORIIRIHCOCCRRORHRIHRRROOOHOOO;
    }

    public void HOCHCCRHOCCRIIRHHOCHOOCRIHOIHH(String string) {
        this.RORIIRIHCOCCRRORHRIHRRROOOHOOO = string;
    }

    public CRIHCRIRROOHHOHCCHOCIICHHIRRHR HOCOROROOHOOCRHOROHHCIOOHIIIRO(String string) {
        this.CHHIORCOCROOHIRHRORRICCOHHHHCO = string;
        return this;
    }

    @Nullable
    public String RIIICORIRHHHRIRCROICROOIIORCOI() {
        return this.CHHIORCOCROOHIRHRORRICCOHHHHCO;
    }

    public void HHCRICOHICCHRIORHROHRICHRCRRCH(String string) {
        this.CHHIORCOCROOHIRHRORRICCOHHHHCO = string;
    }

    public CRIHCRIRROOHHOHCCHOCIICHHIRRHR OIOOOOOHIHOOOCOOOIOHCIIRROHIOI(String string) {
        this.IHOHIOCIIOHCOHRCHOHOHHHIOCOCII = string;
        return this;
    }

    @Nullable
    public String HCIOROHIIHHIRCIRCRIHCROICOOOCR() {
        return this.IHOHIOCIIOHCOHRCHOHOHHHIOCOCII;
    }

    public void OIICCOCCCHHRCRHHHOHIRROICCOHCH(String string) {
        this.IHOHIOCIIOHCOHRCHOHOHHHIOCOCII = string;
    }

    public CRIHCRIRROOHHOHCCHOCIICHHIRRHR IIOHIHHOIRROOCCRCRIRCRCRCCCRRI(String string) {
        this.OICOHRRRIIROHHCIHCRRRIOHCCRROC = string;
        return this;
    }

    @Nullable
    public String CCCIIHRCCROORCCCRCRICHICOIOHHH() {
        return this.OICOHRRRIIROHHCIHCRRRIOHCCRROC;
    }

    public void RIHOOHIRHCIOROHICIIRRRHOICHOCC(String string) {
        this.OICOHRRRIIROHHCIHCRRRIOHCCRROC = string;
    }

    public CRIHCRIRROOHHOHCCHOCIICHHIRRHR CCCCROOICIHRIRRCOOHHRROHOHOOIH(String string) {
        this.ROCOHOOIRICOHRRCORHOROOCHOHIRC = string;
        return this;
    }

    @Nullable
    public String CCOCHOIHHOORHCHRHHRHORROIORICR() {
        return this.ROCOHOOIRICOHRRCORHOROOCHOHIRC;
    }

    public void RHRCHOOIIHCRHHHOIOHIHRIIIOOCHI(String string) {
        this.ROCOHOOIRICOHRRCORHOROOCHOHIRC = string;
    }

    public CRIHCRIRROOHHOHCCHOCIICHHIRRHR ORICIOIIIIIORCHCICCRHRORRRCCHR(String string) {
        this.CRICRRRRCICCOHOOOCCHOOROIHCRCH = string;
        return this;
    }

    @Nullable
    public String CHHHHCHIOOOCICOIIRCORCIHCRCOII() {
        return this.CRICRRRRCICCOHOOOCCHOOROIHCRCH;
    }

    public void RORRORIHIIOIOOIRHIHIIIHROCOHHR(String string) {
        this.CRICRRRRCICCOHOOOCCHOOROIHCRCH = string;
    }

    public CRIHCRIRROOHHOHCCHOCIICHHIRRHR IOCOCCRCOORRCRIIHHHICRROHROROC(String string) {
        this.OCCICOHIOIHOIIIIOCICIHCRIIHIHI = string;
        return this;
    }

    @Nullable
    public String IICCRHRCRICCROHHHHHIOHIHICHCRH() {
        return this.OCCICOHIOIHOIIIIOCICIHCRIIHIHI;
    }

    public void ORRHHIHHRIOOHOHIROIRRCIOCOCCCO(String string) {
        this.OCCICOHIOIHOIIIIOCICIHCRIIHIHI = string;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR = (CRIHCRIRROOHHOHCCHOCIICHHIRRHR)object;
        return Objects.equals(this.OOCOICCCRHRHHORIIOOOHCHROROOCI, cRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOICCCRHRHHORIIOOOHCHROROOCI) && Objects.equals(this.RORIIRIHCOCCRRORHRIHRRROOOHOOO, cRIHCRIRROOHHOHCCHOCIICHHIRRHR.RORIIRIHCOCCRRORHRIHRRROOOHOOO) && Objects.equals(this.CHHIORCOCROOHIRHRORRICCOHHHHCO, cRIHCRIRROOHHOHCCHOCIICHHIRRHR.CHHIORCOCROOHIRHRORRICCOHHHHCO) && Objects.equals(this.IHOHIOCIIOHCOHRCHOHOHHHIOCOCII, cRIHCRIRROOHHOHCCHOCIICHHIRRHR.IHOHIOCIIOHCOHRCHOHOHHHIOCOCII) && Objects.equals(this.OICOHRRRIIROHHCIHCRRRIOHCCRROC, cRIHCRIRROOHHOHCCHOCIICHHIRRHR.OICOHRRRIIROHHCIHCRRRIOHCCRROC) && Objects.equals(this.ROCOHOOIRICOHRRCORHOROOCHOHIRC, cRIHCRIRROOHHOHCCHOCIICHHIRRHR.ROCOHOOIRICOHRRCORHOROOCHOHIRC) && Objects.equals(this.CRICRRRRCICCOHOOOCCHOOROIHCRCH, cRIHCRIRROOHHOHCCHOCIICHHIRRHR.CRICRRRRCICCOHOOOCCHOOROIHCRCH) && Objects.equals(this.OCCICOHIOIHOIIIIOCICIHCRIIHIHI, cRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCCICOHIOIHOIIIIOCICIHCRIIHIHI);
    }

    public int hashCode() {
        return Objects.hash(this.OOCOICCCRHRHHORIIOOOHCHROROOCI, this.RORIIRIHCOCCRRORHRIHRRROOOHOOO, this.CHHIORCOCROOHIRHRORRICCOHHHHCO, this.IHOHIOCIIOHCOHRCHOHOHHHIOCOCII, this.OICOHRRRIIROHHCIHCRRRIOHCCRROC, this.ROCOHOOIRICOHRRCORHOROOCHOHIRC, this.CRICRRRRCICCOHOOOCCHOOROIHCRCH, this.OCCICOHIOIHOIIIIOCICIHCRIIHIHI);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("class BaseGameEventLocationPublicServer {\n");
        stringBuilder.append("    serverMappingsId: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.OOCOICCCRHRHHORIIOOOHCHROROOCI)).append("\n");
        stringBuilder.append("    richStatusSource: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.RORIIRIHCOCCRRORHRIHRRROOOHOOO)).append("\n");
        stringBuilder.append("    richStatusGameName: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.CHHIORCOCROOHIRHRORRICCOHHHHCO)).append("\n");
        stringBuilder.append("    richStatusGameVariantName: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.IHOHIOCIIOHCOHRCHOHOHHHIOCOCII)).append("\n");
        stringBuilder.append("    richStatusGameState: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.OICOHRRRIIROHHCIHCRRRIOHCCRROC)).append("\n");
        stringBuilder.append("    richStatusPlayerState: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.ROCOHOOIRICOHRRCORHOROOCHOHIRC)).append("\n");
        stringBuilder.append("    richStatusMapName: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.CRICRRRRCICCOHOOOCCHOOROIHCRCH)).append("\n");
        stringBuilder.append("    richStatusSubServer: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.OCCICOHIOIHOIIIIOCICIHCRIIHIHI)).append("\n");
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
            throw new IllegalArgumentException(String.format("The required field(s) %s in BaseGameEventLocationPublicServer is not found in the empty JSON string", RHCOROCOCRHCCOHCOHOROIIIRIHCII.toString()));
        }
        Set<Map.Entry<String, JsonElement>> set = jsonElement.getAsJsonObject().entrySet();
        for (Map.Entry<String, JsonElement> entry : set) {
            if (ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.contains(entry.getKey())) continue;
            throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `BaseGameEventLocationPublicServer` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        if (jsonObject.get("server_mappings_id") != null && !jsonObject.get("server_mappings_id").isJsonNull() && !jsonObject.get("server_mappings_id").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `server_mappings_id` to be a primitive type in the JSON string but got `%s`", jsonObject.get("server_mappings_id").toString()));
        }
        if (jsonObject.get("rich_status_source") != null && !jsonObject.get("rich_status_source").isJsonNull() && !jsonObject.get("rich_status_source").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `rich_status_source` to be a primitive type in the JSON string but got `%s`", jsonObject.get("rich_status_source").toString()));
        }
        if (jsonObject.get("rich_status_game_name") != null && !jsonObject.get("rich_status_game_name").isJsonNull() && !jsonObject.get("rich_status_game_name").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `rich_status_game_name` to be a primitive type in the JSON string but got `%s`", jsonObject.get("rich_status_game_name").toString()));
        }
        if (jsonObject.get("rich_status_game_variant_name") != null && !jsonObject.get("rich_status_game_variant_name").isJsonNull() && !jsonObject.get("rich_status_game_variant_name").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `rich_status_game_variant_name` to be a primitive type in the JSON string but got `%s`", jsonObject.get("rich_status_game_variant_name").toString()));
        }
        if (jsonObject.get("rich_status_game_state") != null && !jsonObject.get("rich_status_game_state").isJsonNull() && !jsonObject.get("rich_status_game_state").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `rich_status_game_state` to be a primitive type in the JSON string but got `%s`", jsonObject.get("rich_status_game_state").toString()));
        }
        if (jsonObject.get("rich_status_player_state") != null && !jsonObject.get("rich_status_player_state").isJsonNull() && !jsonObject.get("rich_status_player_state").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `rich_status_player_state` to be a primitive type in the JSON string but got `%s`", jsonObject.get("rich_status_player_state").toString()));
        }
        if (jsonObject.get("rich_status_map_name") != null && !jsonObject.get("rich_status_map_name").isJsonNull() && !jsonObject.get("rich_status_map_name").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `rich_status_map_name` to be a primitive type in the JSON string but got `%s`", jsonObject.get("rich_status_map_name").toString()));
        }
        if (jsonObject.get("rich_status_sub_server") != null && !jsonObject.get("rich_status_sub_server").isJsonNull() && !jsonObject.get("rich_status_sub_server").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `rich_status_sub_server` to be a primitive type in the JSON string but got `%s`", jsonObject.get("rich_status_sub_server").toString()));
        }
    }

    public static CRIHCRIRROOHHOHCCHOCIICHHIRRHR HRRHHHIIHHOCIRCHHIHIOIRIIRCRCO(String string) {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().fromJson(string, CRIHCRIRROOHHOHCCHOCIICHHIRRHR.class);
    }

    public String IIOHIHHOIRROOCCRCRIRCRCRCCCRRI() {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().toJson(this);
    }

    static {
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("server_mappings_id");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("rich_status_source");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("rich_status_game_name");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("rich_status_game_variant_name");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("rich_status_game_state");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("rich_status_player_state");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("rich_status_map_name");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("rich_status_sub_server");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII = new HashSet();
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements TypeAdapterFactory {
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        @Override
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
            if (!CRIHCRIRROOHHOHCCHOCIICHHIRRHR.class.isAssignableFrom(typeToken.getRawType())) {
                return null;
            }
            final TypeAdapter<JsonElement> typeAdapter = gson.getAdapter(JsonElement.class);
            final TypeAdapter<CRIHCRIRROOHHOHCCHOCIICHHIRRHR> typeAdapter2 = gson.getDelegateAdapter(this, TypeToken.get(CRIHCRIRROOHHOHCCHOCIICHHIRRHR.class));
            return new TypeAdapter<CRIHCRIRROOHHOHCCHOCIICHHIRRHR>(){

                public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonWriter jsonWriter, CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
                    JsonObject jsonObject = typeAdapter2.toJsonTree(cRIHCRIRROOHHOHCCHOCIICHHIRRHR).getAsJsonObject();
                    typeAdapter.write(jsonWriter, jsonObject);
                }

                public CRIHCRIRROOHHOHCCHOCIICHHIRRHR RRHICHRIRRRCORIIIOICHIOIROCCRO(JsonReader jsonReader) {
                    JsonElement jsonElement = (JsonElement)typeAdapter.read(jsonReader);
                    CRIHCRIRROOHHOHCCHOCIICHHIRRHR.validateJsonElement(jsonElement);
                    return (CRIHCRIRROOHHOHCCHOCIICHHIRRHR)typeAdapter2.fromJsonTree(jsonElement);
                }

                @Override
                public /* synthetic */ Object read(JsonReader jsonReader) {
                    return this.RRHICHRIRRRCORIIIOICHIOIROCCRO(jsonReader);
                }

                @Override
                public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonWriter, (CRIHCRIRROOHHOHCCHOCIICHHIRRHR)object);
                }
            }.nullSafe();
        }
    }
}

