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
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.annotation.Nonnull;

public class CRHICOOOCRHRIIHHOHHCRHICHIHROC
implements com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO,
Serializable {
    private static final long HHOCRRRICCOOHRORRIOCIIHCCICICI = 1L;
    public static final String HIORHIHOHICHHCCCCIHHCIIRIHCCCC = "type";
    @SerializedName(value="type")
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RHIRIIOHHICCCHRHOCHOIHCHOOCCCH = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.REWIND_EDITOR_SESSION;
    public static final String HIRHCORCIIRROIHHORHORIOIOOHRHC = "data";
    @SerializedName(value="data")
    private IHRRIHORRHOCOIOROOCIHROHHCOIRH RIICCOOIHHCICCHOOIHRRCOHIROOHC;
    public static HashSet<String> ICIRCOCOCIOCCCOHHIHHOIRHICRCHC = new HashSet();
    public static HashSet<String> RHCOROCOCRHCCOHCOHOROIIIRIHCII;

    public CRHICOOOCRHRIIHHOHHCRHICHIHROC() {
        super();
    }

    public CRHICOOOCRHRIIHHOHHCRHICHIHROC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        this.RHIRIIOHHICCCHRHOCHOIHCHOOCCCH = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        return this;
    }

    @Nonnull
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HIHRCOCCIOCIIRIOOIIIRHCCCRHHCI() {
        return this.RHIRIIOHHICCCHRHOCHOIHCHOOCCCH;
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        this.RHIRIIOHHICCCHRHOCHOIHCHOOCCCH = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
    }

    public CRHICOOOCRHRIIHHOHHCRHICHIHROC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(IHRRIHORRHOCOIOROOCIHROHHCOIRH iHRRIHORRHOCOIOROOCIHROHHCOIRH) {
        this.RIICCOOIHHCICCHOOIHRRCOHIROOHC = iHRRIHORRHOCOIOROOCIHROHHCOIRH;
        return this;
    }

    @Nonnull
    public IHRRIHORRHOCOIOROOCIHROHHCOIRH OIIHCHHCORRCOOCCHCRHCHCCHRIIIH() {
        return this.RIICCOOIHHCICCHOOIHRRCOHIROOHC;
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(IHRRIHORRHOCOIOROOCIHROHHCOIRH iHRRIHORRHOCOIOROOCIHROHHCOIRH) {
        this.RIICCOOIHHCICCHOOIHRRCOHIROOHC = iHRRIHORRHOCOIOROOCIHROHHCOIRH;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        CRHICOOOCRHRIIHHOHHCRHICHIHROC cRHICOOOCRHRIIHHOHHCRHICHIHROC = (CRHICOOOCRHRIIHHOHHCRHICHIHROC)object;
        return Objects.equals((Object)this.RHIRIIOHHICCCHRHOCHOIHCHOOCCCH, (Object)cRHICOOOCRHRIIHHOHHCRHICHIHROC.RHIRIIOHHICCCHRHOCHOIHCHOOCCCH) && Objects.equals(this.RIICCOOIHHCICCHOOIHRRCOHIROOHC, cRHICOOOCRHRIIHHOHHCRHICHIHROC.RIICCOOIHHCICCHOOIHRRCOHIROOHC);
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.RHIRIIOHHICCCHRHOCHOIHCHOOCCCH, this.RIICCOOIHHCICCHOOIHRRCOHIROOHC});
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("class GameRewindEditorSessionEvent {\n");
        stringBuilder.append("    type: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI((Object)this.RHIRIIOHHICCCHRHOCHOIHCHOOCCCH)).append("\n");
        stringBuilder.append("    data: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.RIICCOOIHHCICCHOOIHRRCOHIROOHC)).append("\n");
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
            throw new IllegalArgumentException(String.format("The required field(s) %s in GameRewindEditorSessionEvent is not found in the empty JSON string", RHCOROCOCRHCCOHCOHOROIIIRIHCII.toString()));
        }
        Set<Map.Entry<String, JsonElement>> set = jsonElement.getAsJsonObject().entrySet();
        for (Map.Entry<String, JsonElement> entry : set) {
            if (ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.contains(entry.getKey())) continue;
            throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `GameRewindEditorSessionEvent` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
        for (String string : RHCOROCOCRHCCOHCOHOROIIIRIHCII) {
            if (jsonElement.getAsJsonObject().get(string) != null) continue;
            throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", string, jsonElement.toString()));
        }
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        if (!jsonObject.get("type").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `type` to be a primitive type in the JSON string but got `%s`", jsonObject.get("type").toString()));
        }
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.validateJsonElement(jsonObject.get("type"));
        IHRRIHORRHOCOIOROOCIHROHHCOIRH.validateJsonElement(jsonObject.get("data"));
    }

    public static CRHICOOOCRHRIIHHOHHCRHICHIHROC IICRIIOHRCCIRHCCRCOCHCOIRORROO(String string) {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().fromJson(string, CRHICOOOCRHRIIHHOHHCRHICHIHROC.class);
    }

    public String IIOHIHHOIRROOCCRCRIRCRCRCCCRRI() {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().toJson(this);
    }

    @Override
    public com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HHOROIOROHOCRHCRCCCHORRCIORIRI() {
        return this.OIIHCHHCORRCOOCCHCRHCHCCHRIIIH();
    }

    static {
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("type");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("data");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII = new HashSet();
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("type");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("data");
    }

    @JsonAdapter(value=CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class)
    public static enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
        REWIND_EDITOR_SESSION("rewind.editor.session");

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

            public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HHIICHROIRHHCIRCIIOCOOHICCRIOC(JsonReader jsonReader) {
                String string = jsonReader.nextString();
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.fromValue(string);
            }

            @Override
            public /* synthetic */ Object read(JsonReader jsonReader) {
                return this.HHIICHROIRHHCIRCIIOCOOHICCRIOC(jsonReader);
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
            if (!CRHICOOOCRHRIIHHOHHCRHICHIHROC.class.isAssignableFrom(typeToken.getRawType())) {
                return null;
            }
            final TypeAdapter<JsonElement> typeAdapter = gson.getAdapter(JsonElement.class);
            final TypeAdapter<CRHICOOOCRHRIIHHOHHCRHICHIHROC> typeAdapter2 = gson.getDelegateAdapter(this, TypeToken.get(CRHICOOOCRHRIIHHOHHCRHICHIHROC.class));
            return new TypeAdapter<CRHICOOOCRHRIIHHOHHCRHICHIHROC>(){

                public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonWriter jsonWriter, CRHICOOOCRHRIIHHOHHCRHICHIHROC cRHICOOOCRHRIIHHOHHCRHICHIHROC) {
                    JsonObject jsonObject = typeAdapter2.toJsonTree(cRHICOOOCRHRIIHHOHHCRHICHIHROC).getAsJsonObject();
                    typeAdapter.write(jsonWriter, jsonObject);
                }

                public CRHICOOOCRHRIIHHOHHCRHICHIHROC CCIHRCIHIIRIRCCRORROORHRRRICCC(JsonReader jsonReader) {
                    JsonElement jsonElement = (JsonElement)typeAdapter.read(jsonReader);
                    return (CRHICOOOCRHRIIHHOHHCRHICHIHROC)typeAdapter2.fromJsonTree(jsonElement);
                }

                @Override
                public /* synthetic */ Object read(JsonReader jsonReader) {
                    return this.CCIHRCIHIIRIRCCRORROORHRRRICCC(jsonReader);
                }

                @Override
                public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonWriter, (CRHICOOOCRHRIIHHOHHCRHICHIHROC)object);
                }
            }.nullSafe();
        }
    }
}

