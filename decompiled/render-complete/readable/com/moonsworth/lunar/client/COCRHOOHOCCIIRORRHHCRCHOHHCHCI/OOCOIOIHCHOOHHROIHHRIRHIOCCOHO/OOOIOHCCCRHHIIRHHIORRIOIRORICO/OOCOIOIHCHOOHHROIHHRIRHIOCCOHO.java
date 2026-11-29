/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 */
package com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.COIRICIRIIORIRCORHOHICHOHHHRHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import java.util.function.BooleanSupplier;
import lombok.Generated;
import lombok.NonNull;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
implements OOOIOHCCCRHHIIRHHIORRIOIRORICO,
CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    @NonNull
    final private String CCIICHCROHIIHOORRIRCHOHRHRCHHO;
    final private com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RIIRRICCRHHCHOCCHICCORICIRCOHO;
    final private String IROICOHIOIHOORIHHCHRIIICCCRHII;
    private String RCOCHRHCOOOCHOCCRROIIOHHHIIOCC;
    private Boolean ROOHIHRIIIHIRORHRIRRHRHHHIOOIH;
    final private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IRIRIHCIORICHOCOHCRCOHIHIIOIIH;
    private boolean IOHHOCCIIIOOORHRHOCIRHROOOCCRI;
    private boolean OIRIHICROOROCCROOIHIRIHHRROOOI;
    @NonNull
    final private Runnable CCOHRHHCOIOCCCOCRRCRORIIICRIRI;
    final private BooleanSupplier CRCRHHCHHCIIOCHOOCOHCIRRCRRHCR;
    final private CRRRHIIOROHIIOHRHHHRHOHIHCROHC CICRCRORCCHHHHIHCCIIROOCHIRCCC;

    @Override
    public JsonElement provide() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("id", this.CCIICHCROHIIHOORRIRCHOHRHRCHHO);
        jsonObject.addProperty("style", this.IRIRIHCIORICHOCOHCRCOHIHIIOIIH.id);
        jsonObject.addProperty("type", this.CICRCRORCCHHHHIHCCIIROOCHIRCCC.id);
        if (this.RIIRRICCRHHCHOCCHICCORICIRCOHO != null) {
            jsonObject.addProperty("icon", this.RIIRRICCRHHCHOCCHICCORICIRCOHO.ordinal());
        } else if (this.IROICOHIOIHOORIHHCHRIIICCCRHII != null) {
            jsonObject.addProperty("icon", this.IROICOHIOIHOORIHHCHRIIICCCRHII);
        }
        if (this.RCOCHRHCOOOCHOCCRROIIOHHHIIOCC != null) {
            jsonObject.addProperty("badge", this.RCOCHRHCOOOCHOCCRROIIOHHHIIOCC);
        }
        if (this.ROOHIHRIIIHIRORHRIRRHRHHHIOOIH != null) {
            jsonObject.addProperty("defaultPinned", this.ROOHIHRIIIHIRORHRIRRHRHHHIOOIH);
        }
        if (this.IOHHOCCIIIOOORHRHOCIRHROOOCCRI) {
            jsonObject.addProperty("unread", true);
        }
        if (this.OIRIHICROOROCCROOIHIRIHHRROOOI) {
            jsonObject.addProperty("notification", true);
        }
        return jsonObject;
    }

    @Override
    public String getLanguagePath() {
        return "gui.components";
    }

    @Generated
    private static Boolean HCRCIIHCRRIOIIOOIHOIRIOHHIOIIR() {
        return true;
    }

    @Generated
    private static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RCRCCCOIORCRCOCIOCORHCCROCOICH() {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.PRIMARY;
    }

    @Generated
    private static boolean CCCHHOHHCIRRCOIOCCHRRIRCOIHOHC() {
        return false;
    }

    @Generated
    private static boolean HHOCRHHCCOHIIHHICIHHRHIHHIIIHH() {
        return false;
    }

    @Generated
    private static BooleanSupplier ORIRIHORROCIHRHRCHRCOOCCRIIROO() {
        return () -> true;
    }

    @Generated
    private static CRRRHIIOROHIIOHRHHHRHOHIHCROHC IOCHIOHOHHCHOIRRRRCCOROOCCRRHC() {
        return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.LUNAR;
    }

    @Generated
    OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(@NonNull String string, com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, String string2, String string3, Boolean bl, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, boolean bl2, boolean bl3, @NonNull Runnable runnable, BooleanSupplier booleanSupplier, CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        super();
        if (string == null) {
            throw new NullPointerException("id is marked non-null but is null");
        }
        if (runnable == null) {
            throw new NullPointerException("onClick is marked non-null but is null");
        }
        this.CCIICHCROHIIHOORRIRCHOHRHRCHHO = string;
        this.RIIRRICCRHHCHOCCHICCORICIRCOHO = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        this.IROICOHIOIHOORIHHCHRIIICCCRHII = string2;
        this.RCOCHRHCOOOCHOCCRROIIOHHHIIOCC = string3;
        this.ROOHIHRIIIHIRORHRIRRHRHHHIOOIH = bl;
        this.IRIRIHCIORICHOCOHCRCOHIHIIOIIH = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        this.IOHHOCCIIIOOORHRHOCIRHROOOCCRI = bl2;
        this.OIRIHICROOROCCROOIHIRIHHRROOOI = bl3;
        this.CCOHRHHCOIOCCCOCRRCRORIIICRIRI = runnable;
        this.CRCRHHCHHCIIOCHOOCOHCIRRCRRHCR = booleanSupplier;
        this.CICRCRORCCHHHHIHCCIIROOCHIRCCC = cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
    }

    @Generated
    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CHIHHOHHIHRHROIOHHIHRRHRCICCIC() {
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC();
    }

    @NonNull
    @Generated
    public String getId() {
        return this.CCIICHCROHIIHOORRIRCHOHRHRCHHO;
    }

    @Generated
    public void IIOICIHORCOHOIIIOOCORHRIHHCIIO(String string) {
        this.RCOCHRHCOOOCHOCCRROIIOHHHIIOCC = string;
    }

    @Generated
    public void CCHCIOCRCRHIHRCHIIHCCIIHCHIRCR(boolean bl) {
        this.IOHHOCCIIIOOORHRHOCIRHROOOCCRI = bl;
    }

    @Generated
    public void HIRHCOHOCRHCHHRRCRICIROORRRIRH(boolean bl) {
        this.OIRIHICROOROCCROOIHIRIHHRROOOI = bl;
    }

    @NonNull
    @Generated
    public Runnable ICRIORCIHOOIIHRRIHOIRHHCCOIRHR() {
        return this.CCOHRHHCOIOCCCOCRRCRORIIICRIRI;
    }

    @Generated
    public BooleanSupplier IHRCCOHIRRIHHOHHRIOHICOIIOHRCO() {
        return this.CRCRHHCHHCIIOCHOOCOHCIRRCRRHCR;
    }

    @Generated
    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC CCHCICIOIIIRROIHRHOIORRIHHOIIR() {
        return this.CICRCRORCCHHHHIHCCIIROOCHIRCCC;
    }

    public static enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
        PRIMARY("primary"),
        SECONDARY("secondary");

        final String id;

        @Generated
        private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string2) {
            this.id = string2;
        }

        static {
        }
    }

    public static enum CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
        LUNAR("lunar"),
        VANILLA("vanilla"),
        EXTERNAL("external"),
        FABRIC("fabric"),
        FORGE("forge"),
        NEOFORGE("neoforge"),
        QUILT("quilt");

        final String id;

        @Generated
        private CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string2) {
            this.id = string2;
        }

        static {
        }
    }

    @Generated
    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        @Generated
        private String id;
        @Generated
        private com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RCORCIOOOCRICOCCHRICIRIRIOOICC;
        @Generated
        private String iconPath;
        @Generated
        private String RCOCHRHCOOOCHOCCRROIIOHHHIIOCC;
        @Generated
        private boolean CHIRCRRCCHROHHIIORHRCOCORRIOHC;
        @Generated
        private Boolean IOHCIHOCIRRHOOORICOHRIHOORIHRO;
        @Generated
        private boolean OIHOCOCRIHIICHCHIIIRRIRCCHHCOC;
        @Generated
        private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HCOCHRCHRHRRROHCIORIICCRCIRRHC;
        @Generated
        private boolean HRHCOIOCIOOOICIOROOIICCHRCICIR;
        @Generated
        private boolean ICHCCCOHHOHORIHRCCHCCHRCIRHROI;
        @Generated
        private boolean HCROROCIOIROCICRCOHCCOHRCHHRRC;
        @Generated
        private boolean IRRHHHIOOIORHHCIIROCIIIOICRHHO;
        @Generated
        private Runnable ICIRCIIHIROCIOCOCRCCIHRRCROCCR;
        @Generated
        private boolean CIHIIORIIHHRHRRHCROIHHHOHCHIIR;
        @Generated
        private BooleanSupplier HOCOHRRCOICICHIHHOOOORCIIRHOIH;
        @Generated
        private boolean OOOOORRRIHOCOHCIOCIIORRCIIIRRO;
        @Generated
        private CRRRHIIOROHIIOHRHHHRHOHIHCROHC ORCCCROHCRHRCOIHCIOCRHORHIICHO;

        @Generated
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ORIHCOIRHCOIHCORCCIRCICCCOOOOR(@NonNull String string) {
            if (string == null) {
                throw new NullPointerException("id is marked non-null but is null");
            }
            this.id = string;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CRRRHIIOROHIIOHRHHHRHOHIHCROHC(com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
            this.RCORCIOOOCRICOCCHRICIRIRIOOICC = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HCCORHOOICRRHCROCRIHIHROORCCII(String string) {
            this.iconPath = string;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CRRRCCOHRIOIRHOIOCCRHROHCHHCRI(String string) {
            this.RCOCHRHCOOOCHOCCRROIIOHHHIIOCC = string;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IHRHHOICCIRIRICIORCICOICIRIORH(Boolean bl) {
            this.IOHCIHOCIRRHOOORICOHRIHOORIHRO = bl;
            this.CHIRCRRCCHROHHIIORHRCOCORRIOHC = true;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
            this.HCOCHRCHRHRRROHCIORIICCRCIRRHC = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
            this.OIHOCOCRIHIICHCHIIIRRIRCCHHCOC = true;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HRIIRRIIHRCCOHORCCROHHRRROORRR(boolean bl) {
            this.ICHCCCOHHOHORIHRCCHCCHRCIRHROI = bl;
            this.HRHCOIOCIOOOICIOROOIICCHRCICIR = true;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IIOOICICROOIOCIHHIICOCOOHROCRI(boolean bl) {
            this.IRRHHHIOOIORHHCIIROCIIIOICRHHO = bl;
            this.HCROROCIOIROCICRCOHCCOHRCHHRRC = true;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IHIHROICRRHCROCIIIOOHIIHICORIH(@NonNull Runnable runnable) {
            if (runnable == null) {
                throw new NullPointerException("onClick is marked non-null but is null");
            }
            this.ICIRCIIHIROCIOCOCRCCIHRRCROCCR = runnable;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC COOCOOOHIOOOOCHRIRIRORHOHIOCHR(BooleanSupplier booleanSupplier) {
            this.HOCOHRRCOICICHIHHOOOORCIIRHOIH = booleanSupplier;
            this.CIHIIORIIHHRHRRHCROIHHHOHCHIIR = true;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
            this.ORCCCROHCRHRCOIHCIOCRHORHIICHO = cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
            this.OOOOORRRIHOCOHCIOCIIORRCIIIRRO = true;
            return this;
        }

        @Generated
        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CCOCCHOCIOHOOOHCCHHOCCCICRHOCO() {
            Boolean bl = this.IOHCIHOCIRRHOOORICOHRIHOORIHRO;
            if (!this.CHIRCRRCCHROHHIIORHRCOCORRIOHC) {
                bl = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HCRCIIHCRRIOIIOOIHOIRIOHHIOIIR();
            }
            OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = this.HCOCHRCHRHRRROHCIORIICCRCIRRHC;
            if (!this.OIHOCOCRIHIICHCHIIIRRIRCCHHCOC) {
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RCRCCCOIORCRCOCIOCORHCCROCOICH();
            }
            boolean bl2 = this.ICHCCCOHHOHORIHRCCHCCHRCIRHROI;
            if (!this.HRHCOIOCIOOOICIOROOIICCHRCICIR) {
                bl2 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CCCHHOHHCIRRCOIOCCHRRIRCOIHOHC();
            }
            boolean bl3 = this.IRRHHHIOOIORHHCIIROCIIIOICRHHO;
            if (!this.HCROROCIOIROCICRCOHCCOHRCHHRRC) {
                bl3 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HHOCRHHCCOHIIHHICIHHRHIHHIIIHH();
            }
            BooleanSupplier booleanSupplier = this.HOCOHRRCOICICHIHHOOOORCIIRHOIH;
            if (!this.CIHIIORIIHHRHRRHCROIHHHOHCHIIR) {
                booleanSupplier = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ORIRIHORROCIHRHRCHRCOOCCRIIROO();
            }
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = this.ORCCCROHCRHRCOIHCIOCRHORHIICHO;
            if (!this.OOOOORRRIHOCOHCIOCIIORRCIIIRRO) {
                cRRRHIIOROHIIOHRHHHRHOHIHCROHC = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IOCHIOHOHHCHOIRRRRCCOROOCCRRHC();
            }
            return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(this.id, this.RCORCIOOOCRICOCCHRICIRIRIOOICC, this.iconPath, this.RCOCHRHCOOOCHOCCRROIIOHHHIIOCC, bl, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, bl2, bl3, this.ICIRCIIHIROCIOCOCRCCIHRRCROCCR, booleanSupplier, cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
        }

        @Generated
        public String toString() {
            return "ButtonProvider.ButtonProviderBuilder(id=" + this.id + ", icon=" + String.valueOf((Object)this.RCORCIOOOCRICOCCHRICIRIRIOOICC) + ", iconPath=" + this.iconPath + ", badge=" + this.RCOCHRHCOOOCHOCCRROIIOHHHIIOCC + ", defaultPinned$value=" + this.IOHCIHOCIRRHOOORICOHRIHOORIHRO + ", style$value=" + String.valueOf((Object)this.HCOCHRCHRHRRROHCIORIICCRCIRRHC) + ", unread$value=" + this.ICHCCCOHHOHORIHRCCHCCHRCIRHROI + ", notification$value=" + this.IRRHHHIOOIORHHCIIROCIIIOICRHHO + ", onClick=" + String.valueOf(this.ICIRCIIHIROCIOCOCRCCIHRRCROCCR) + ", visible$value=" + String.valueOf(this.HOCOHRRCOICICHIHHOOOORCIIRHOIH) + ", type$value=" + String.valueOf((Object)this.ORCCCROHCRHRCOIHCIOCRHORHIICHO) + ")";
        }
    }
}

