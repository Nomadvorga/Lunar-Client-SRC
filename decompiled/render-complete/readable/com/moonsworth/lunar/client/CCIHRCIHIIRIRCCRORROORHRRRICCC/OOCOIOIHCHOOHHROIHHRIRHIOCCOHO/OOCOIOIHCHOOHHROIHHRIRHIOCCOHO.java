/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.google.gson.TypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import lombok.Generated;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    @SerializedName(value="id")
    final private int COHHOOOOOICROOCCIHCOOORIIHCROO;
    @SerializedName(value="name")
    final private String ORIRCRICHOORRIRHIHHOCORRHOCRRC;
    @JsonAdapter(value=CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class)
    @SerializedName(value="resource")
    final private String resource;
    @SerializedName(value="category")
    final private String CRIIOCORRORROIRCOHHCOIHHHRHOHH;
    @SerializedName(value="indexType")
    final private String HCORRCICCRRORROICROIIICCCOIHOO;
    @SerializedName(value="morph")
    final private String ICOIHRCIHOOIIRHCCOOHHRCHICCOCC;
    @SerializedName(value="morphDuration")
    final private Integer HIOIROORHOOCIRCORCICCCCCORIROI;
    @SerializedName(value="geckolibCosmetic")
    final private boolean CCOOHIROCCOIOCRIRRICICIHIRORHI;
    @SerializedName(value="special")
    final private boolean OIIRCHHHRHRROIOIRHOIOIIICIICIO;
    @SerializedName(value="animated")
    final private boolean IIHHRRCHCOCCIRCHHHRHIHCROOHIIR;
    @SerializedName(value="item_material")
    final private RRHICHRIRRRCORIIIOICHIOIROCCRO HIIRHHIIHHRIHOOCHHIHRHCHIROCCC;
    @SerializedName(value="hideOnProfileExternal")
    final private boolean CORCHOIROOCIHHCIOCIOCIHCRROIHO;
    @SerializedName(value="colors")
    final private List<String> RIOCHOICIORRHOHHOCCIIIORCIHRCO;
    @SerializedName(value="tags")
    final private List<String> HHOIRCOCCCIOHIIRHRCRRORCHRHOHR;
    @SerializedName(value="releasedAt")
    final private Date ROHRIROOHRORCOOOHHCOORIORHHHIO;
    private boolean RICIIOOIRIICOIHHRCOIOIIRIOHHIR;

    public String HHROCCOIORIRHHHOIIIORHCCHIHRHO() {
        int n = this.resource.indexOf(58);
        if (n >= 0) {
            return this.resource.substring(n + 1);
        }
        return this.resource;
    }

    public Optional<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> OIRIHRHICRHOIOHRIHRIRRROHOHOOC() {
        return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.from(this.CRIIOCORRORROIRCOHHCOIHHHRHOHH);
    }

    public boolean CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        return this.OIRIHRHICRHOIOHRIHRIRRROHOHOOC().map(cRRRHIIOROHIIOHRHHHRHOHIHCROHC::equals).orElse(false);
    }

    @Generated
    public int getId() {
        return this.COHHOOOOOICROOCCIHCOOORIIHCROO;
    }

    @Generated
    public String getName() {
        return this.ORIRCRICHOORRIRHIHHOCORRHOCRRC;
    }

    @Generated
    public String CRHCIOICHHCRROIHCHRHORHCOHOHOC() {
        return this.resource;
    }

    @Generated
    public String RIRRRIIHHOIIIRHCCROHCICOOIHICC() {
        return this.HCORRCICCRRORROICROIIICCCOIHOO;
    }

    @Generated
    public String HOHHRCOROIIRIIOHHCIRIOCIIHRHRC() {
        return this.ICOIHRCIHOOIIRHCCOOHHRCHICCOCC;
    }

    @Generated
    public Integer OHOIRHCCORRHIHOOHHRHOCRIOCOIIO() {
        return this.HIOIROORHOOCIRCORCICCCCCORIROI;
    }

    @Generated
    public boolean ORRCCHRIRRCOHIRIIHRHCIROHCRORI() {
        return this.CCOOHIROCCOIOCRIRRICICIHIRORHI;
    }

    @Generated
    public boolean isSpecial() {
        return this.OIIRCHHHRHRROIOIRHOIOIIICIICIO;
    }

    @Generated
    public boolean RHIRHICCROROHOIOIIORORCCRRCHIH() {
        return this.IIHHRRCHCOCCIRCHHHRHIHCROOHIIR;
    }

    @Generated
    public RRHICHRIRRRCORIIIOICHIOIROCCRO HOHHRCHRRRCROCCCHORHOIOCCIOROI() {
        return this.HIIRHHIIHHRIHOOCHHIHRHCHIROCCC;
    }

    @Generated
    public boolean RHIIOROORIHRIICCOIIOHHOIRCHCHC() {
        return this.CORCHOIROOCIHHCIOCIOCIHCRROIHO;
    }

    @Generated
    public List<String> OHOORRRORRIHICIROORHCHRICRRIIR() {
        return this.RIOCHOICIORRHOHHOCCIIIORCIHRCO;
    }

    @Generated
    public List<String> CHIRRRCCOIIOHHIHHRIRRCIIICRIOH() {
        return this.HHOIRCOCCCIOHIIRHRCRRORCHRHOHR;
    }

    @Generated
    public Date OIORRCOOORHRCICROCHHOHIICHOOCO() {
        return this.ROHRIROOHRORCOOOHHCOORIORHHHIO;
    }

    @Generated
    public boolean OCOCICHCIIOCRIICOIOHROOHHOIIIC() {
        return this.RICIIOOIRIICOIHHRCOIOIIRIOHHIR;
    }

    @Generated
    public String toString() {
        return "CosmeticIndexEntry(id=" + this.getId() + ", name=" + this.getName() + ", resource=" + this.CRHCIOICHHCRROIHCHRHORHCOHOHOC() + ", category=" + String.valueOf(this.OIRIHRHICRHOIOHRIHRIRRROHOHOOC()) + ", indexType=" + this.RIRRRIIHHOIIIRHCCROHCICOOIHICC() + ", morph=" + this.HOHHRCOROIIRIIOHHCIRIOCIIHRHRC() + ", morphDuration=" + this.OHOIRHCCORRHIHOOHHRHOCRIOCOIIO() + ", geckolibCosmetic=" + this.ORRCCHRIRRCOHIRIIHRHCIROHCRORI() + ", special=" + this.isSpecial() + ", animated=" + this.RHIRHICCROROHOIOIIORORCCRRCHIH() + ", itemRenderMaterial=" + String.valueOf((Object)this.HOHHRCHRRRCROCCCHORHOIOCCIOROI()) + ", hideOnProfileExternal=" + this.RHIIOROORIHRIICCOIIOHHOIRCHCHC() + ", colors=" + String.valueOf(this.OHOORRRORRIHICIROORHCHRICRRIIR()) + ", tags=" + String.valueOf(this.CHIRRRCCOIIOHHIHHRIRRCIIICRIOH()) + ", releasedAt=" + String.valueOf(this.OIORRCOOORHRCICROCHHOHIICHOOCO()) + ", isDev=" + this.OCOCICHCIIOCRIICOIOHROOHHOIIIC() + ")";
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(int n, String string, String string2, String string3, String string4, String string5, Integer n2, boolean bl, boolean bl2, boolean bl3, RRHICHRIRRRCORIIIOICHIOIROCCRO rRHICHRIRRRCORIIIOICHIOIROCCRO, boolean bl4, List<String> list, List<String> list2, Date date, boolean bl5) {
        super();
        this.COHHOOOOOICROOCCIHCOOORIIHCROO = n;
        this.ORIRCRICHOORRIRHIHHOCORRHOCRRC = string;
        this.resource = string2;
        this.CRIIOCORRORROIRCOHHCOIHHHRHOHH = string3;
        this.HCORRCICCRRORROICROIIICCCOIHOO = string4;
        this.ICOIHRCIHOOIIRHCCOOHHRCHICCOCC = string5;
        this.HIOIROORHOOCIRCORCICCCCCORIROI = n2;
        this.CCOOHIROCCOIOCRIRRICICIHIRORHI = bl;
        this.OIIRCHHHRHRROIOIRHOIOIIICIICIO = bl2;
        this.IIHHRRCHCOCCIRCHHHRHIHCROOHIIR = bl3;
        this.HIIRHHIIHHRIHOOCHHIHRHCHIROCCC = rRHICHRIRRRCORIIIOICHIOIROCCRO;
        this.CORCHOIROOCIHHCIOCIOCIHCRROIHO = bl4;
        this.RIOCHOICIORRHOHHOCCIIIORCIHRCO = list;
        this.HHOIRCOCCCIOHIIRHRCRRORCHRHOHR = list2;
        this.ROHRIROOHRORCOOOHHCOORIORHHHIO = date;
        this.RICIIOOIRIICOIHHRCOIOIIRIOHHIR = bl5;
    }

    @Generated
    public void COHCOICHCRIRHRICOIOCOIROOIRCIC(boolean bl) {
        this.RICIIOOIRIICOIHHRCOIOIIRIOHHIR = bl;
    }

    private static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends TypeAdapter<String> {
        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        @Override
        public void write(JsonWriter jsonWriter, String string) {
            jsonWriter.value(string);
        }

        @Override
        public String java_lang_String_read(JsonReader jsonReader) {
            String string = jsonReader.nextString();
            int n = string.indexOf(58);
            if (n >= 0) {
                string = string.substring(n + 1);
            }
            return "lunar-jit:" + string;
        }

        @Override
        public Object java_lang_Object_read(JsonReader jsonReader) {
            return this.java_lang_String_read(jsonReader);
        }

        @Override
        public void write(JsonWriter jsonWriter, Object object) {
            this.write(jsonWriter, (String)object);
        }
    }
}

