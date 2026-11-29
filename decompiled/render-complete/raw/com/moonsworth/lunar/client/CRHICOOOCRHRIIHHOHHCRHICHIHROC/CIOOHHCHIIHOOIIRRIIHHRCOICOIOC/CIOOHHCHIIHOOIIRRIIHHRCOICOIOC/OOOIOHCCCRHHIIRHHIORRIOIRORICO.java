/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.apache.commons.lang3.text.WordUtils
 */
package com.moonsworth.lunar.client.CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.lunarclient.dfu.serialization.Codec;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI;
import com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CCIHRCIHIIRIRCCRORROORHRRRICCC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.IHRRIHORRHOCOIOROOCIHROHHCOIRH;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import org.apache.commons.lang3.text.WordUtils;

public class OOOIOHCCCRHHIIRHHIORRIOIRORICO
implements com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    private String id;
    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RCCOIRORIRCHORORCRIOOHCHCHOHOO;
    private String CICHICHIROHORCOOOHIRCOHCCHHHIR;
    private Object defaultValue;
    private float OOIRRRHIICIHOORHCOIIIHHOHRIRII = 0.0f;
    private float HCOCORCOCRCCRCHHIROOHHRHHCRCHI = 100.0f;
    private List<String> IRHORRIORHHCRRCOHIRHOORRRIRRIC = new ArrayList<String>();

    @Override
    public JsonElement provide() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("id", this.id);
        jsonObject.add("defaultValue", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getJsonPrimitive(this.defaultValue));
        return jsonObject;
    }

    @Generated
    public OOOIOHCCCRHHIIRHHIORRIOIRORICO() {
        super();
    }

    @Generated
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof OOOIOHCCCRHHIIRHHIORRIOIRORICO)) {
            return false;
        }
        OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = (OOOIOHCCCRHHIIRHHIORRIOIRORICO)object;
        if (!oOOIOHCCCRHHIIRHHIORRIOIRORICO.canEqual(this)) {
            return false;
        }
        if (Float.compare(this.OIRHIHCCIRRIICCCOOHICORRIRRHHO(), oOOIOHCCCRHHIIRHHIORRIOIRORICO.OIRHIHCCIRRIICCCOOHICORRIRRHHO()) != 0) {
            return false;
        }
        if (Float.compare(this.IICIRRRHIROROROOCIRCRIRHRCIIIH(), oOOIOHCCCRHHIIRHHIORRIOIRORICO.IICIRRRHIROROROOCIRCRIRHRCIIIH()) != 0) {
            return false;
        }
        String string = this.getId();
        String string2 = oOOIOHCCCRHHIIRHHIORRIOIRORICO.getId();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = this.ROROCOIHIIHIIRIIRORHHRIRHCCROH();
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 = oOOIOHCCCRHHIIRHHIORRIOIRORICO.ROROCOIHIIHIIRIIRORHHRIRHCCROH();
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null ? cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 != null : !((Object)((Object)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC)).equals((Object)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2)) {
            return false;
        }
        String string3 = this.OCCCHOHCRIORHRRRRCCOCRIHORRCIO();
        String string4 = oOOIOHCCCRHHIIRHHIORRIOIRORICO.OCCCHOHCRIORHRRRRCCOCRIHORRCIO();
        if (string3 == null ? string4 != null : !string3.equals(string4)) {
            return false;
        }
        Object object2 = this.getDefaultValue();
        Object object3 = oOOIOHCCCRHHIIRHHIORRIOIRORICO.getDefaultValue();
        if (object2 == null ? object3 != null : !object2.equals(object3)) {
            return false;
        }
        List<String> list = this.IHOCCHCCOCOCRRCHCROIRCHHOOOROC();
        List<String> list2 = oOOIOHCCCRHHIIRHHIORRIOIRORICO.IHOCCHCCOCOCRRCHCROIRCHHOOOROC();
        return !(list == null ? list2 != null : !((Object)list).equals(list2));
    }

    @Generated
    protected boolean canEqual(Object object) {
        return object instanceof OOOIOHCCCRHHIIRHHIORRIOIRORICO;
    }

    @Generated
    public int hashCode() {
        int n = 59;
        int n2 = 1;
        n2 = n2 * 59 + Float.floatToIntBits(this.OIRHIHCCIRRIICCCOOHICORRIRRHHO());
        n2 = n2 * 59 + Float.floatToIntBits(this.IICIRRRHIROROROOCIRCRIRHRCIIIH());
        String string = this.getId();
        n2 = n2 * 59 + (string == null ? 43 : string.hashCode());
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = this.ROROCOIHIIHIIRIIRORHHRIRHCCROH();
        n2 = n2 * 59 + (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null ? 43 : ((Object)((Object)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC)).hashCode());
        String string2 = this.OCCCHOHCRIORHRRRRCCOCRIHORRCIO();
        n2 = n2 * 59 + (string2 == null ? 43 : string2.hashCode());
        Object object = this.getDefaultValue();
        n2 = n2 * 59 + (object == null ? 43 : object.hashCode());
        List<String> list = this.IHOCCHCCOCOCRRCHCROIRCHHOOOROC();
        n2 = n2 * 59 + (list == null ? 43 : ((Object)list).hashCode());
        return n2;
    }

    @Generated
    public String toString() {
        return "GeckolibCosmeticOption(id=" + this.getId() + ", type=" + String.valueOf((Object)this.ROROCOIHIIHIIRIIRORHHRIRHCCROH()) + ", molangQuery=" + this.OCCCHOHCRIORHRRRRCCOCRIHORRCIO() + ", defaultValue=" + String.valueOf(this.getDefaultValue()) + ", minValue=" + this.OIRHIHCCIRRIICCCOOHICORRIRRHHO() + ", maxValue=" + this.IICIRRRHIROROROOCIRCRIRHRCIIIH() + ", enumValues=" + String.valueOf(this.IHOCCHCCOCOCRRCHCROIRCHHOOOROC()) + ")";
    }

    @HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(value="id")
    @Generated
    public String getId() {
        return this.id;
    }

    @HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(value="id")
    @Generated
    public void setId(String string) {
        this.id = string;
    }

    @HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(value="type")
    @Generated
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ROROCOIHIIHIIRIIRORHHRIRHCCROH() {
        return this.RCCOIRORIRCHORORCRIOOHCHCHOHOO;
    }

    @HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(value="type")
    @Generated
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        this.RCCOIRORIRCHORORCRIOOHCHCHOHOO = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    @HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(value="molang_query")
    @Generated
    public String OCCCHOHCRIORHRRRRCCOCRIHORRCIO() {
        return this.CICHICHIROHORCOOOHIRCOHCCHHHIR;
    }

    @HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(value="molang_query")
    @Generated
    public void COOOIHRIORIRRCRROHOHOCHRCIIRIR(String string) {
        this.CICHICHIROHORCOOOHIRCOHCCHHHIR = string;
    }

    @HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(value="default")
    @Generated
    public Object getDefaultValue() {
        return this.defaultValue;
    }

    @HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(value="default")
    @Generated
    public void RRIIHIRHRCOROIRHHIRRIROHCOCRRH(Object object) {
        this.defaultValue = object;
    }

    @HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(value="min")
    @Generated
    public float OIRHIHCCIRRIICCCOOHICORRIRRHHO() {
        return this.OOIRRRHIICIHOORHCOIIIHHOHRIRII;
    }

    @HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(value="min")
    @Generated
    public void IOCOCCRCOORRCRIIHHHICRROHROROC(float f) {
        this.OOIRRRHIICIHOORHCOIIIHHOHRIRII = f;
    }

    @HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(value="max")
    @Generated
    public float IICIRRRHIROROROOCIRCRIRHRCIIIH() {
        return this.HCOCORCOCRCCRCHHIROOHHRHHCRCHI;
    }

    @HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(value="max")
    @Generated
    public void ORRHHIHHRIOOHOHIROIRRCIOCOCCCO(float f) {
        this.HCOCORCOCRCCRCHHIROOHHRHHCRCHI = f;
    }

    @HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(value="enum_values")
    @Generated
    public List<String> IHOCCHCCOCOCRRCHCROIRCHHOOOROC() {
        return this.IRHORRIORHHCRRCOHIRHOORRRIRRIC;
    }

    @HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(value="enum_values")
    @Generated
    public void HIICRROROOHOHROORCHHCIIRRCIORC(List<String> list) {
        this.IRHORRIORHHCRRCOHIRHOORRRIRRIC = list;
    }

    public static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        INT,
        FLOAT,
        BOOLEAN,
        ENUM;


        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        }

        public static void loadDefaults(ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO, OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO) {
            JsonObject jsonObject = iCOIIRIRRICCHHCCHRIHCHIROCOOHO.CHIOROOCCHIHCOOOROOHORCOOROICI();
            if (!jsonObject.has(oOOIOHCCCRHHIIRHHIORRIOIRORICO.id)) {
                jsonObject.add(oOOIOHCCCRHHIIRHHIORRIOIRORICO.id, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getJsonPrimitive(oOOIOHCCCRHHIIRHHIORRIOIRORICO.defaultValue));
            }
        }

        public static HHIICHROIRHHCIRCIIOCOOHICCRIOC getOption(ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO, OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.loadDefaults(iCOIIRIRRICCHHCCHRIHCHIROCOOHO, oOOIOHCCCRHHIIRHHIORRIOIRORICO);
            JsonObject jsonObject = iCOIIRIRRICCHHCCHRIHCHIROCOOHO.CHIOROOCCHIHCOOOROOHORCOOROICI();
            HHIICHROIRHHCIRCIIOCOOHICCRIOC hHIICHROIRHHCIRCIIOCOOHICCRIOC = switch (oOOIOHCCCRHHIIRHHIORRIOIRORICO.ROROCOIHIIHIIRIIRORHHRIRHCCROH()) {
                default -> throw new IncompatibleClassChangeError();
                case BOOLEAN -> {
                    HHIICHROIRHHCIRCIIOCOOHICCRIOC var4_3 = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(oOOIOHCCCRHHIIRHHIORRIOIRORICO.id, (boolean)((Boolean)oOOIOHCCCRHHIIRHHIORRIOIRORICO.getDefaultValue())){
                        private final String COCIHCHIIOORIICCCHROHCORHCCHIH = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.findOrFormatName(this);

                        @Override
                        public String getName() {
                            return this.COCIHCHIIOORIICCCHROHCORHCCHIH;
                        }
                    };
                    var4_3.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(jsonObject.get(oOOIOHCCCRHHIIRHHIORRIOIRORICO.id).getAsBoolean());
                    yield var4_3;
                }
                case INT -> {
                    HHIICHROIRHHCIRCIIOCOOHICCRIOC var4_3 = new CCIHRCIHIIRIRCCRORROORHRRRICCC(oOOIOHCCCRHHIIRHHIORRIOIRORICO.id, (int)((Integer)oOOIOHCCCRHHIIRHHIORRIOIRORICO.getDefaultValue()), Math.round(oOOIOHCCCRHHIIRHHIORRIOIRORICO.OOIRRRHIICIHOORHCOIIIHHOHRIRII), Math.round(oOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOCORCOCRCCRCHHIROOHHRHHCRCHI)){
                        private final String IOHCCIIOIOOORRICHRHORIHOOCOOHR = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.findOrFormatName(this);

                        @Override
                        public String getName() {
                            return this.IOHCCIIOIOOORRICHRHORIHOOCOOHR;
                        }
                    };
                    ((CCIHRCIHIIRIRCCRORROORHRRRICCC)var4_3).CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject.get(oOOIOHCCCRHHIIRHHIORRIOIRORICO.id).getAsInt());
                    yield var4_3;
                }
                case FLOAT -> {
                    HHIICHROIRHHCIRCIIOCOOHICCRIOC var4_3 = new CCIHRCIHIIRIRCCRORROORHRRRICCC(oOOIOHCCCRHHIIRHHIORRIOIRORICO.id, Float.valueOf(((Number)oOOIOHCCCRHHIIRHHIORRIOIRORICO.getDefaultValue()).floatValue()), Float.valueOf(oOOIOHCCCRHHIIRHHIORRIOIRORICO.OOIRRRHIICIHOORHCOIIIHHOHRIRII), Float.valueOf(oOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOCORCOCRCCRCHHIROOHHRHHCRCHI)){
                        private final String HOIOHIRCRHIRHIICHHIHCHCHIHIHHH = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.findOrFormatName(this);

                        @Override
                        public String getName() {
                            return this.HOIOHIRCRHIRHIICHHIHCHCHIHIHHH;
                        }
                    };
                    ((CCIHRCIHIIRIRCCRORROORHRRRICCC)var4_3).CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Float.valueOf(jsonObject.get(oOOIOHCCCRHHIIRHHIORRIOIRORICO.id).getAsFloat()));
                    yield var4_3;
                }
                case ENUM -> {
                    HHIICHROIRHHCIRCIIOCOOHICCRIOC var4_3 = new IHRRIHORRHOCOIOROOCIHROHHCOIRH(oOOIOHCCCRHHIIRHHIORRIOIRORICO.id, com.moonsworth.lunar.client.util.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Codec.STRING), jsonObject.get(oOOIOHCCCRHHIIRHHIORRIOIRORICO.id).getAsString(), oOOIOHCCCRHHIIRHHIORRIOIRORICO.IRHORRIORHHCRRCOHIRHOORRRIRRIC){
                        private final String IRHHHCHORCIRHOCHHOICIIIHHHCRRC = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.findOrFormatName(this);

                        @Override
                        public String getName() {
                            return this.IRHHHCHORCIRHOCHHOICIIIHHHCRRC;
                        }
                    };
                    ((IHRRIHORRHOCOIOROOCIHROHHCOIRH)var4_3).RROROORHOCIHOHRICIOICCHICCRORH(jsonObject.get(oOOIOHCCCRHHIIRHHIORRIOIRORICO.id).getAsString());
                    yield var4_3;
                }
            };
            hHIICHROIRHHCIRCIIOCOOHICCRIOC.HRIOHIIRHHRHHCRORHHIIIICCRRICC(object -> jsonObject.add(oOOIOHCCCRHHIIRHHIORRIOIRORICO.id, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getJsonPrimitive(object)));
            return hHIICHROIRHHCIRCIIOCOOHICCRIOC;
        }

        private static String findOrFormatName(HHIICHROIRHHCIRCIIOCOOHICCRIOC<?> hHIICHROIRHHCIRCIIOCOOHICCRIOC) {
            if (!com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().OIHIOICCCIHOCIHIHHIIOIHICIICCI().RRIIHIRHRCOROIRHHIRRIROHCOCRRH(hHIICHROIRHHCIRCIIOCOOHICCRIOC.getLanguagePath(), hHIICHROIRHHCIRCIIOCOOHICCRIOC.getId())) {
                return WordUtils.capitalize((String)hHIICHROIRHHCIRCIIOCOOHICCRIOC.getId().replaceAll("_", " "));
            }
            return hHIICHROIRHHCIRCIIOCOOHICCRIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(hHIICHROIRHHCIRCIIOCOOHICCRIOC.getId(), new Object[0]);
        }

        public static JsonPrimitive getJsonPrimitive(Object object) {
            if (object instanceof String) {
                String string = (String)object;
                return new JsonPrimitive(string);
            }
            if (object instanceof Integer) {
                Integer n = (Integer)object;
                return new JsonPrimitive(n);
            }
            if (object instanceof Float) {
                Float f = (Float)object;
                return new JsonPrimitive(f);
            }
            if (object instanceof Double) {
                Double d = (Double)object;
                return new JsonPrimitive(d);
            }
            if (object instanceof Boolean) {
                Boolean bl = (Boolean)object;
                return new JsonPrimitive(bl);
            }
            throw new IllegalArgumentException("Must be a string, int, float, or boolean");
        }

        static {
        }
    }
}

