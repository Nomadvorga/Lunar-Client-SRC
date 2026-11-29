/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 *  org.apache.commons.lang3.text.WordUtils
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.COCRHOOHOCCIIRORRHHCRCHOHHCHCI;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.OCOIRIOIHHHOOIRICRIOCRORIIOROI;
import javax.annotation.Nullable;
import lombok.Generated;
import lombok.NonNull;
import org.apache.commons.lang3.text.WordUtils;
import org.intellij.lang.annotations.Subst;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
implements HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
    transient private double distance;
    @NonNull
    private String name;
    @NonNull
    private com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.COCRHOOHOCCIIRORRHHCRCHOHHCHCI HIHRCOIROCOROOCHIHRIRIOCIRIIOO;
    @NonNull
    private String world;
    private int dimension;
    private CRRRHIIOROHIIOHRHHHRHOHIHCROHC IICIHRORORIOCIRCCHRIRCRIHIOCCC;
    private boolean RHHIOORIOIRCIOOOCHHCHOCHROOCHI;
    private boolean HHICHHOIHOOIHOOOCIRCCRCRIIHOCR;
    @Nullable
    private String CHIIOHROHRHICRRHRRRHRCCRCOHOOO;
    private boolean visible;
    private boolean HIOHCCHRRICCCRROCIIRROIHOIIOCI;
    @NonNull
    private String server;
    private boolean HOHHOIOHRHHHHCCOHCOHRHCORRCHOO;
    private long ICICOHRRCCIOOCOCROIIIOIRCIROCH;
    private int HHIOHHRIICIHCHRCOIOIOOORRRCICI;
    @Nullable
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO ROHRHIRCRCCHROCCHOHIOOICRHRHIO;
    private int ICIHOROHIROHRIOCOHCICCCOIIHCCI;
    private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC ORHCOCIORROCIRIIHIOHHHIRIOHROC;

    public boolean shouldRender() {
        return !(com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().CHOCIRHRCOHCCIROHRCCORIRIHOCHC().HRHHOCROHHIOHRRHIHRICRIOORICRO() || OCCCRIOCCCOCOHHROCOICRIIHCICIC.HIRRCRCOOCOCCIIHOOIOCCIICIRROO() == null || !com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().ORIIIROHHCIROHHRIRRHOIROOCOICO(this.world) || this.dimension != -999 && OCCCRIOCCCOCOHHROCOICRIIHCICIC.HIRRCRCOOCOCCIIHOOIOCCIICIRROO().bridge$getDimensionId() != this.dimension || !this.RHHIOORIOIRCIOOOCHHCHOCHROOCHI && !this.server.equals(COCRHOOHOCCIIRORRHHCRCHOHHCHCI.IIOIIHOOOCIOCOHOIOIHHIHROCHIHI()) || this.RHHIOORIOIRCIOOOCHHCHOCHROOCHI && !OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().ICHCRCHCRHOOCIHOHCHIHCHICCCOOC().isEnabled() || this.RHHIOORIOIRCIOOOCHHCHOCHROOCHI && OHICCRROROHOORIOHHOIHIHHIRCOHC.IRCRRROCOHCHCHCOHCOIORCCCRIHHH() != this.IICIHRORORIOCIRCCHRIRCRIHIOCCC || this.HHICHHOIHOOIHOOOCIRCCRCRIIHOCR && OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().IHCOIOROHCIIIIHHCCIOHRIIRIHRHR().CICRCIHIICCRIIIIHRHHRRRRHRIORH().CRROCOHOCHOCHHCOCRCRHCOROOIIIR() == false);
    }

    public boolean ORIIIROHHCIROHHRIRRHOIROOCOICO(String string) {
        return string.isEmpty() || this.world.isEmpty() || com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().ORIIIROHHCIROHHRIRRHOIROOCOICO(string);
    }

    public String getLabel() {
        return this.name.isEmpty() ? "W" : this.name.substring(0, 1).toUpperCase();
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        this.name = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.name;
        this.HIHRCOIROCOROOCHIHRIRIOCIRIIOO = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HIHRCOIROCOROOCHIHRIRIOCIRIIOO;
        this.dimension = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.dimension;
        this.CHIIOHROHRHICRRHRRRHRCCRCOHOOO = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHIIOHROHRHICRRHRRRHRCCRCOHOOO;
        this.IICIHRORORIOCIRCCHRIRCRIHIOCCC = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IICIHRORORIOCIRCCHRIRCRIHIOCCC;
        this.RHHIOORIOIRCIOOOCHHCHOCHROOCHI = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RHHIOORIOIRCIOOOCHHCHOCHROOCHI;
        this.ROHRHIRCRCCHROCCHOHIOOICRHRHIO = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ROHRHIRCRCCHROCCHOHIOOICRHRHIO;
        this.ORHCOCIORROCIRIIHIOHHHIRIOHROC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ORHCOCIORROCIRIIHIOHHHIRIOHROC);
    }

    @Override
    public JsonElement IRHOORHHHHOHCCCHORHCICHIIHHCII() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("name", this.name);
        jsonObject.addProperty("icon", this.ORHCOCIORROCIRIIHIOHHHIRIOHROC.getIcon().name());
        jsonObject.addProperty("server", this.server);
        jsonObject.addProperty("isHandledByServer", this.CHHCIHOCCIRIIOICROOCRHHCRHRHHR());
        jsonObject.addProperty("isDeathWaypoint", this.HHICHHOIHOOIHOOOCIRCCRCRIIHOCR);
        jsonObject.addProperty("skyBlockLocation", this.IICIHRORORIOCIRCCHRIRCRIHIOCCC.name());
        jsonObject.addProperty("skyBlockLocationName", this.IICIHRORORIOCIRCCHRIRCRIHIOCCC.getMapValue());
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("x", this.HIHRCOIROCOROOCHIHRIRIOCIRIIOO.bridge$xCoord());
        jsonObject2.addProperty("y", this.HIHRCOIROCOROOCHIHRIRIOCIRIIOO.bridge$yCoord());
        jsonObject2.addProperty("z", this.HIHRCOIROCOROOCHIHRIRIOCIRIIOO.bridge$zCoord());
        JsonObject jsonObject3 = new JsonObject();
        jsonObject3.addProperty("name", this.world);
        jsonObject2.add("world", jsonObject3);
        jsonObject.add("location", jsonObject2);
        jsonObject.addProperty("dimension", this.dimension);
        if (!(this.OOOIRHOOHIHHRIRCOIHRIIIOHHRIIC() == null || this.OOOIRHOOHIHHRIRCOIHRIIIOHHRIIC().isEmpty() || this.dimension >= -1 && this.dimension <= 1)) {
            jsonObject.addProperty("dimensionKey", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ROHRRROHHICRHHICOHOCHIRHCRHHIR(this.OOOIRHOOHIHHRIRCOIHRIIIOHHRIIC()));
        }
        jsonObject.addProperty("visible", this.visible);
        jsonObject.add("renderConfig", this.ORHCOCIORROCIRIIHIOHHHIRIOHROC.IRHOORHHHHOHCCCHORHCICHIIHHCII());
        jsonObject.addProperty("sortIndex", this.HHIOHHRIICIHCHRCOIOIOOORRRCICI);
        if (this.ROHRHIRCRCCHROCCHOHIOOICRHRHIO != null) {
            jsonObject.addProperty("groupId", this.ROHRHIRCRCCHROCCHOHIOOICRHRHIO.getId().toString());
        }
        jsonObject.addProperty("addedAt", OCOIRIOIHHHOOIRICRIOCRORIIOROI.CHROIIOOOOICOOOROICIRHHOOORHHR(this.ICICOHRRCCIOOCOCROIIIOIRCIROCH));
        return jsonObject;
    }

    @Subst(value="dimensionName")
    public static String ROHRRROHHICRHHICOHOCHIRHCRHHIR(String string) {
        string = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().RRRHRHICRHOCRRIIROORCHRHOICHCO(string);
        if (string.contains(":")) {
            return WordUtils.capitalizeFully((String)string.substring(string.indexOf(58) + 1).replace('_', ' '));
        }
        return string;
    }

    @Generated
    private static double HCOOHIRORIHOROIRIOIIHRCRIIIHCH() {
        return -1.0;
    }

    @Generated
    private static String HRRCCOOOOCIIORIIROCIRICHIOHRCI() {
        return "";
    }

    @Generated
    private static int CHIHOIHHIOOOICICIIHRCHRIIOCCRR() {
        return -999;
    }

    @Generated
    private static CRRRHIIOROHIIOHRHHHRHOHIHCROHC HICCRHCCCCRIHIOCHIOIOHRCHHCIIR() {
        return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.NONE;
    }

    @Generated
    private static boolean OOROICCRRHCOCHCOHHRCCROHOICRHI() {
        return false;
    }

    @Generated
    private static boolean CICCIROOCIOIIORRRHHHHHHRIRRRIC() {
        return false;
    }

    @Generated
    private static boolean CICICIOHICHIICHOOIHCIRCCCRHRRO() {
        return true;
    }

    @Generated
    private static boolean OHHROIOIIHRRHCIIOIRHOROCHHORCC() {
        return false;
    }

    @Generated
    private static boolean CIOIRRCHICOCIICRRIORRORRIICIRC() {
        return true;
    }

    @Generated
    private static long OIORRRORCOIHIHRCRHOIRCCROICORO() {
        return System.currentTimeMillis();
    }

    @Generated
    private static int ICRRORICHHHOROIROHOHIHRIOICIHC() {
        return -1;
    }

    @Generated
    private static int OOHROIOICICCOOHHIRHHOOOCOHROII() {
        return -1;
    }

    @Generated
    private static CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC CIOICHIOCIROOOHRICHRRCHHRORROO() {
        return CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HIHOOHHRCCHRROHROIRCCROCIIOORO;
    }

    @Generated
    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HCICOORORIORHIOHRRHCCOOOICIOCR() {
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC();
    }

    @Generated
    public void HCHOIHIRCROIOHHRHIOIOIOORRRIRC(double d) {
        this.distance = d;
    }

    @Generated
    public void setName(@NonNull String string) {
        if (string == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        this.name = string;
    }

    @Generated
    public void COCIOCRRHIIRIROIHICIROOIIHCHIR(@NonNull com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.COCRHOOHOCCIIRORRHHCRCHOHHCHCI cOCRHOOHOCCIIRORRHHCRCHOHHCHCI) {
        if (cOCRHOOHOCCIIRORRHHCRCHOHHCHCI == null) {
            throw new NullPointerException("location is marked non-null but is null");
        }
        this.HIHRCOIROCOROOCHIHRIRIOCIRIIOO = cOCRHOOHOCCIIRORRHHCRCHOHHCHCI;
    }

    @Generated
    public void OHCHCIIRRHCIOICIRRHHCRICOHCIOO(@NonNull String string) {
        if (string == null) {
            throw new NullPointerException("world is marked non-null but is null");
        }
        this.world = string;
    }

    @Generated
    public void CHRHRRCRCRORROCROOOCOOCHIOHOHO(int n) {
        this.dimension = n;
    }

    @Generated
    public void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        this.IICIHRORORIOCIRCCHRIRCRIHIOCCC = cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
    }

    @Generated
    public void ORIIIROHHCIROHHRIRRHOIROOCOICO(boolean bl) {
        this.RHHIOORIOIRCIOOOCHHCHOCHROOCHI = bl;
    }

    @Generated
    public void OHCHCIIRRHCIOICIRRHHCRICOHCIOO(boolean bl) {
        this.HHICHHOIHOOIHOOOCIRCCRCRIIHOCR = bl;
    }

    @Generated
    public void CHOCHCRIRRCCRHCIHOHRHORORCCICC(@Nullable String string) {
        this.CHIIOHROHRHICRRHRRRHRCCRCOHOOO = string;
    }

    @Generated
    public void setVisible(boolean bl) {
        this.visible = bl;
    }

    @Generated
    public void CHCCRIHCHHCOIOCHICOIIRIRCRRRCC(boolean bl) {
        this.HIOHCCHRRICCCRROCIIRROIHOIIOCI = bl;
    }

    @Generated
    public void RHOHOHIRCCOIIRIRIHOROIIOCCRHHC(@NonNull String string) {
        if (string == null) {
            throw new NullPointerException("server is marked non-null but is null");
        }
        this.server = string;
    }

    @Generated
    public void OHHIIRHIHORROIHCOCCRIHCRRHRCHC(boolean bl) {
        this.HOHHOIOHRHHHHCCOHCOHRHCORRCHOO = bl;
    }

    @Generated
    public void IIOCHICCOCIOOHOOIRIROHRHHIOIHH(long l) {
        this.ICICOHRRCCIOOCOCROIIIOIRCIROCH = l;
    }

    @Generated
    public void HIHCRHHRRCCOOCIRHHOROHRROOIHCO(int n) {
        this.HHIOHHRIICIHCHRCOIOIOOORRRCICI = n;
    }

    @Generated
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(@Nullable OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        this.ROHRHIRCRCCHROCCHOHIOOICRHRHIO = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
    }

    @Generated
    public void ICRRCCIHHHOCCCHCHHOICHRRHRIROR(int n) {
        this.ICIHOROHIROHRIOCOHCICCCOIIHCCI = n;
    }

    @Generated
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
        this.ORHCOCIORROCIRIIHIOHHHIRIOHROC = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
    }

    @Generated
    public double getDistance() {
        return this.distance;
    }

    @NonNull
    @Generated
    public String getName() {
        return this.name;
    }

    @NonNull
    @Generated
    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.COCRHOOHOCCIIRORRHHCRCHOHHCHCI RROROHIROIIHRCICHHRHICOOROCCCH() {
        return this.HIHRCOIROCOROOCHIHRIRIOCIRIIOO;
    }

    @NonNull
    @Generated
    public String getWorld() {
        return this.world;
    }

    @Generated
    public int getDimension() {
        return this.dimension;
    }

    @Generated
    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC RHICIIOCROHROHIROIOOCIIHIHROCI() {
        return this.IICIHRORORIOCIRCCHRIRCRIHIOCCC;
    }

    @Generated
    public boolean ORROCOCIOHORHOIRICORHIIOHHIHHO() {
        return this.RHHIOORIOIRCIOOOCHHCHOCHROOCHI;
    }

    @Generated
    public boolean HCIHCCIHHIOCRCIIIIIICCIOCOHRRC() {
        return this.HHICHHOIHOOIHOOOCIRCCRCRIIHOCR;
    }

    @Nullable
    @Generated
    public String OOOIRHOOHIHHRIRCOIHRIIIOHHRIIC() {
        return this.CHIIOHROHRHICRRHRRRHRCCRCOHOOO;
    }

    @Generated
    public boolean isVisible() {
        return this.visible;
    }

    @Generated
    public boolean RCHCIOCHRIOIORIOCOICIRHHOOIRIR() {
        return this.HIOHCCHRRICCCRROCIIRROIHOIIOCI;
    }

    @NonNull
    @Generated
    public String getServer() {
        return this.server;
    }

    @Generated
    public boolean CHHCIHOCCIRIIOICROOCRHHCRHRHHR() {
        return this.HOHHOIOHRHHHHCCOHCOHRHCORRCHOO;
    }

    @Generated
    public long HIOCCCRIOOOHCIRCRHIOCCHROOOCIR() {
        return this.ICICOHRRCCIOOCOCROIIIOIRCIROCH;
    }

    @Generated
    public int RRHOHCIOIHHCIIRRORRHCOHCOROOOI() {
        return this.HHIOHHRIICIHCHRCOIOIOOORRRCICI;
    }

    @Nullable
    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CHCICCRROICIRICOIIIOHCICCCIHIH() {
        return this.ROHRHIRCRCCHROCCHOHIOOICRHRHIO;
    }

    @Generated
    public int IRCIIRHRIHCICCIOHCCOCCRIIHHRHO() {
        return this.ICIHOROHIROHRIOCOHCICCCOIIHCCI;
    }

    @Generated
    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC HROICCRIHOICROORCIOHIHIRHROHII() {
        return this.ORHCOCIORROCIRIIHIOHHHIRIOHROC;
    }

    @Generated
    public String toString() {
        return "Waypoint(distance=" + this.getDistance() + ", name=" + this.getName() + ", location=" + String.valueOf(this.RROROHIROIIHRCICHHRHICOOROCCCH()) + ", world=" + this.getWorld() + ", dimension=" + this.getDimension() + ", skyBlockLocation=" + String.valueOf(this.RHICIIOCROHROHIROIOOCIIHIHROCI()) + ", isSkyBlockWaypoint=" + this.ORROCOCIOHORHOIRICORHIIOHHIHHO() + ", isDeathWaypoint=" + this.HCIHCCIHHIOCRCIIIIIICCIOCOHRRC() + ", customDimensionKey=" + this.OOOIRHOOHIHHRIRCOIHRIIIOHHRIIC() + ", visible=" + this.isVisible() + ", forced=" + this.RCHCIOCHRIOIORIOCOICIRHHOOIRIR() + ", server=" + this.getServer() + ", handledByServer=" + this.CHHCIHOCCIRIIOICROOCRHHCRHRHHR() + ", addedAtMs=" + this.HIOCCCRIOOOHCIRCRHIOCCHROOOCIR() + ", sortIndex=" + this.RRHOHCIOIHHCIIRRORRHCOHCOROOOI() + ", group=" + String.valueOf(this.CHCICCRROICIRICOIIIOHCICCCIHIH()) + ", groupIndex=" + this.IRCIIRHRIHCICCIOHCCOCCRIIHHRHO() + ", renderConfig=" + String.valueOf(this.HROICCRIHOICROORCIOHIHIRHROHII()) + ")";
    }

    @Generated
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(double d, @NonNull String string, @NonNull com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.COCRHOOHOCCIIRORRHHCRCHOHHCHCI cOCRHOOHOCCIIRORRHHCRCHOHHCHCI, @NonNull String string2, int n, CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC, boolean bl, boolean bl2, @Nullable String string3, boolean bl3, boolean bl4, @NonNull String string4, boolean bl5, long l, int n2, @Nullable OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, int n3, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
        super();
        if (string == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        if (cOCRHOOHOCCIIRORRHHCRCHOHHCHCI == null) {
            throw new NullPointerException("location is marked non-null but is null");
        }
        if (string2 == null) {
            throw new NullPointerException("world is marked non-null but is null");
        }
        if (string4 == null) {
            throw new NullPointerException("server is marked non-null but is null");
        }
        this.distance = d;
        this.name = string;
        this.HIHRCOIROCOROOCHIHRIRIOCIRIIOO = cOCRHOOHOCCIIRORRHHCRCHOHHCHCI;
        this.world = string2;
        this.dimension = n;
        this.IICIHRORORIOCIRCCHRIRCRIHIOCCC = cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
        this.RHHIOORIOIRCIOOOCHHCHOCHROOCHI = bl;
        this.HHICHHOIHOOIHOOOCIRCCRCRIIHOCR = bl2;
        this.CHIIOHROHRHICRRHRRRHRCCRCOHOOO = string3;
        this.visible = bl3;
        this.HIOHCCHRRICCCRROCIIRROIHOIIOCI = bl4;
        this.server = string4;
        this.HOHHOIOHRHHHHCCOHCOHRHCORRCHOO = bl5;
        this.ICICOHRRCCIOOCOCROIIIOIRCIROCH = l;
        this.HHIOHHRIICIHCHRCOIOIOOORRRCICI = n2;
        this.ROHRHIRCRCCHROCCHOHIOOICRHRHIO = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        this.ICIHOROHIROHRIOCOHCICCCOIIHCCI = n3;
        this.ORHCOCIORROCIRIIHIOHHHIRIOHROC = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
    }

    @Generated
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
        this.distance = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HCOOHIRORIHOROIRIOIIHRCRIIIHCH();
        this.name = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRRCCOOOOCIIORIIROCIRICHIOHRCI();
        this.dimension = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHIHOIHHIOOOICICIIHRCHRIIOCCRR();
        this.IICIHRORORIOCIRCCHRIRCRIHIOCCC = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HICCRHCCCCRIHIOCHIOIOHRCHHCIIR();
        this.RHHIOORIOIRCIOOOCHHCHOCHROOCHI = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOROICCRRHCOCHCOHHRCCROHOICRHI();
        this.HHICHHOIHOOIHOOOCIRCCRCRIIHOCR = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CICCIROOCIOIIORRRHHHHHHRIRRRIC();
        this.visible = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CICICIOHICHIICHOOIHCIRCCCRHRRO();
        this.HIOHCCHRRICCCRROCIIRROIHOIIOCI = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHHROIOIIHRRHCIIOIRHOROCHHORCC();
        this.HOHHOIOHRHHHHCCOHCOHRHCORRCHOO = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIRRCHICOCIICRRIORRORRIICIRC();
        this.ICICOHRRCCIOOCOCROIIIOIRCIROCH = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OIORRRORCOIHIHRCRHOIRCCROICORO();
        this.HHIOHHRIICIHCHRCOIOIOOORRRCICI = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICRRORICHHHOROIROHOHIHRIOICIHC();
        this.ICIHOROHIROHRIOCOHCICCCOIIHCCI = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOHROIOICICCOOHHIRHHOOOCOHROII();
        this.ORHCOCIORROCIRIIHIOHHHIRIOHROC = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOICHIOCIROOOHRICHRRCHHRORROO();
    }

    @Generated
    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        @Generated
        private boolean IRCHCORCIHHICHHCIHORORIHROIIOR;
        @Generated
        private double CCCOOICOOIICHCHOCIOHIOOOORCRII;
        @Generated
        private boolean HIROOICRRIOOOCRRRHHHOHHHCIHIOC;
        @Generated
        private String ROCORCOIHHROIICCOCHIIOCCIIOCHR;
        @Generated
        private com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.COCRHOOHOCCIIRORRHHCRCHOHHCHCI HIHRCOIROCOROOCHIHRIRIOCIRIIOO;
        @Generated
        private String world;
        @Generated
        private boolean ROHIORRCRIIHCCHHOIHOHICCCOHRHH;
        @Generated
        private int OHOHIROOCOIOROCCORHHIRRHHHOHRC;
        @Generated
        private boolean OIOHCRIHIICHIIHIIHHOOCCROCCIRH;
        @Generated
        private CRRRHIIOROHIIOHRHHHRHOHIHCROHC COHOIIHRIOIHRHORRRORCHOOIRHOHO;
        @Generated
        private boolean HCOHRRIICORHHHOHRORCOIOCHROOCR;
        @Generated
        private boolean OIHRCOIOROOIIHRCCICRCIIRCIROCR;
        @Generated
        private boolean RIRHCOIOIIOCORRCCOCIHCOOCIHCRC;
        @Generated
        private boolean IHCCICRCICROIIOICHIHIOHOIORHIR;
        @Generated
        private String CHIIOHROHRHICRRHRRRHRCCRCOHOOO;
        @Generated
        private boolean CIHIIORIIHHRHRRHCROIHHHOHCHIIR;
        @Generated
        private boolean CRORCRICOCICCIRCOROIHIRHIHOOCI;
        @Generated
        private boolean OCICHCHIHHCCHIHIRHOCCIHOHRCOCR;
        @Generated
        private boolean CHHCRICHRIRHCORICORRIOHRIIRHRO;
        @Generated
        private String server;
        @Generated
        private boolean IOICOIRICCRHHRRHHOOHIIOHOHHROI;
        @Generated
        private boolean CCOHHHRIHHHCCICHROORRCHORIIRII;
        @Generated
        private boolean IRRCCCRCHHOHRCHCHRHRIIHCRROICH;
        @Generated
        private long OIHICRCHOOICRICIIOHOIRICIHROHI;
        @Generated
        private boolean RRHCCCOHHCOIORIORCIHCICHOCOIRH;
        @Generated
        private int CHIHHICRIIOHRHRHRCICHCOHRIICRO;
        @Generated
        private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO ROHRHIRCRCCHROCCHOHIOOICRHRHIO;
        @Generated
        private boolean CROHHIOHOOHIRCHHIHHOHCHHCOCRRO;
        @Generated
        private int HCRCOCCCRRCRHHIIHOHRHOOIORRRIC;
        @Generated
        private boolean IORIRRRHCOCOCIRCROHIHROOCOIHII;
        @Generated
        private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC CCIROROICOROIHIICCHRHCCRIHOCCI;

        @Generated
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HHRORCOIORCORROCIRORIIOROOCOHC(double d) {
            this.CCCOOICOOIICHCHOCIOHIOOOORCRII = d;
            this.IRCHCORCIHHICHHCIHORORIHROIIOR = true;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RHOCRHCCCHRHRCCHIRRROOHHIICHHO(@NonNull String string) {
            if (string == null) {
                throw new NullPointerException("name is marked non-null but is null");
            }
            this.ROCORCOIHHROIICCOCHIIOCCIIOCHR = string;
            this.HIROOICRRIOOOCRRRHHHOHHHCIHIOC = true;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(@NonNull com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.COCRHOOHOCCIIRORRHHCRCHOHHCHCI cOCRHOOHOCCIIRORRHHCRCHOHHCHCI) {
            if (cOCRHOOHOCCIIRORRHHCRCHOHHCHCI == null) {
                throw new NullPointerException("location is marked non-null but is null");
            }
            this.HIHRCOIROCOROOCHIHRIRIOCIRIIOO = cOCRHOOHOCCIIRORRHHCRCHOHHCHCI;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OHIHHCRIHHOROCHIIICHCRIRROORII(@NonNull String string) {
            if (string == null) {
                throw new NullPointerException("world is marked non-null but is null");
            }
            this.world = string;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HCHOROIRRCCORHROCICIRIIROCHCHR(int n) {
            this.OHOHIROOCOIOROCCORHHIRRHHHOHRC = n;
            this.ROHIORRCRIIHCCHHOIHOHICCCOHRHH = true;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ICOIIRIRRICCHHCCHRIHCHIROCOOHO(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
            this.COHOIIHRIOIHRHORRRORCHOOIRHOHO = cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
            this.OIOHCRIHIICHIIHIIHHOOCCROCCIRH = true;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CCRHRCHCHRROCRRCRIICHCHRRHRRRH(boolean bl) {
            this.OIHRCOIOROOIIHRCCICRCIIRCIROCR = bl;
            this.HCOHRRIICORHHHOHRORCOIOCHROOCR = true;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HIROCRRRRIOROOOCOHRIHICHCIRRIC(boolean bl) {
            this.IHCCICRCICROIIOICHIHIOHOIORHIR = bl;
            this.RIRHCOIOIIOCORRCCOCIHCOOCIHCRC = true;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ICHIOHHHICCICOHIRCCRCIIHCCCRRO(@Nullable String string) {
            this.CHIIOHROHRHICRRHRRRHRCCRCOHOOO = string;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HRRIOCCRRHOHIRHCIHIRHHHRIORRCR(boolean bl) {
            this.CRORCRICOCICCIRCOROIHIRHIHOOCI = bl;
            this.CIHIIORIIHHRHRRHCROIHHHOHCHIIR = true;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IIROHCHIHCHRRIHCCHHHRIHIHICRII(boolean bl) {
            this.CHHCRICHRIRHCORICORRIOHRIIRHRO = bl;
            this.OCICHCHIHHCCHIHIRHOCCIHOHRCOCR = true;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OOCICCRCRHCIHCCOHCOCHOIIHRICOH(@NonNull String string) {
            if (string == null) {
                throw new NullPointerException("server is marked non-null but is null");
            }
            this.server = string;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IICRCIROHRRHRCCHOOOCCRHCRRRCRH(boolean bl) {
            this.CCOHHHRIHHHCCICHROORRCHORIIRII = bl;
            this.IOICOIRICCRHHRRHHOOHIIOHOHHROI = true;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RROCCHHCCCHHOOHOIIHHHRRICIROHO(long l) {
            this.OIHICRCHOOICRICIIOHOIRICIHROHI = l;
            this.IRRCCCRCHHOHRCHCHRHRIIHCRROICH = true;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CROCIIIIHCOHCRHOOCIHCOCRIOHOIR(int n) {
            this.CHIHHICRIIOHRHRHRCICHCOHRIICRO = n;
            this.RRHCCCOHHCOIORIORCIHCICHOCOIRH = true;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(@Nullable OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
            this.ROHRHIRCRCCHROCCHOHIOOICRHRHIO = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IRRRICRICIOHRRICOROHRIRIHRIOOI(int n) {
            this.HCRCOCCCRRCRHHIIHOHRHOOIORRRIC = n;
            this.CROHHIOHOOHIRCHHIHHOHCHHCOCRRO = true;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
            this.CCIROROICOROIHIICCHRHCCRIHOCCI = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
            this.IORIRRRHCOCOCIRCROHIHROOCOIHII = true;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOOORRIHCCCOHOROICOCHHRRCHHOO() {
            double d = this.CCCOOICOOIICHCHOCIOHIOOOORCRII;
            if (!this.IRCHCORCIHHICHHCIHORORIHROIIOR) {
                d = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HCOOHIRORIHOROIRIOIIHRCRIIIHCH();
            }
            String string = this.ROCORCOIHHROIICCOCHIIOCCIIOCHR;
            if (!this.HIROOICRRIOOOCRRRHHHOHHHCIHIOC) {
                string = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRRCCOOOOCIIORIIROCIRICHIOHRCI();
            }
            int n = this.OHOHIROOCOIOROCCORHHIRRHHHOHRC;
            if (!this.ROHIORRCRIIHCCHHOIHOHICCCOHRHH) {
                n = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHIHOIHHIOOOICICIIHRCHRIIOCCRR();
            }
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = this.COHOIIHRIOIHRHORRRORCHOOIRHOHO;
            if (!this.OIOHCRIHIICHIIHIIHHOOCCROCCIRH) {
                cRRRHIIOROHIIOHRHHHRHOHIHCROHC = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HICCRHCCCCRIHIOCHIOIOHRCHHCIIR();
            }
            boolean bl = this.OIHRCOIOROOIIHRCCICRCIIRCIROCR;
            if (!this.HCOHRRIICORHHHOHRORCOIOCHROOCR) {
                bl = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOROICCRRHCOCHCOHHRCCROHOICRHI();
            }
            boolean bl2 = this.IHCCICRCICROIIOICHIHIOHOIORHIR;
            if (!this.RIRHCOIOIIOCORRCCOCIHCOOCIHCRC) {
                bl2 = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CICCIROOCIOIIORRRHHHHHHRIRRRIC();
            }
            boolean bl3 = this.CRORCRICOCICCIRCOROIHIRHIHOOCI;
            if (!this.CIHIIORIIHHRHRRHCROIHHHOHCHIIR) {
                bl3 = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CICICIOHICHIICHOOIHCIRCCCRHRRO();
            }
            boolean bl4 = this.CHHCRICHRIRHCORICORRIOHRIIRHRO;
            if (!this.OCICHCHIHHCCHIHIRHOCCIHOHRCOCR) {
                bl4 = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHHROIOIIHRRHCIIOIRHOROCHHORCC();
            }
            boolean bl5 = this.CCOHHHRIHHHCCICHROORRCHORIIRII;
            if (!this.IOICOIRICCRHHRRHHOOHIIOHOHHROI) {
                bl5 = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIRRCHICOCIICRRIORRORRIICIRC();
            }
            long l = this.OIHICRCHOOICRICIIOHOIRICIHROHI;
            if (!this.IRRCCCRCHHOHRCHCHRHRIIHCRROICH) {
                l = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OIORRRORCOIHIHRCRHOIRCCROICORO();
            }
            int n2 = this.CHIHHICRIIOHRHRHRCICHCOHRIICRO;
            if (!this.RRHCCCOHHCOIORIORCIHCICHOCOIRH) {
                n2 = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICRRORICHHHOROIROHOHIHRIOICIHC();
            }
            int n3 = this.HCRCOCCCRRCRHHIIHOHRHOOIORRRIC;
            if (!this.CROHHIOHOOHIRCHHIHHOHCHHCOCRRO) {
                n3 = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOHROIOICICCOOHHIRHHOOOCOHROII();
            }
            CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = this.CCIROROICOROIHIICCHRHCCRIHOCCI;
            if (!this.IORIRRRHCOCOCIRCROHIHROOCOIHII) {
                cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOICHIOCIROOOHRICHRRCHHRORROO();
            }
            return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(d, string, this.HIHRCOIROCOROOCHIHRIRIOCIRIIOO, this.world, n, cRRRHIIOROHIIOHRHHHRHOHIHCROHC, bl, bl2, this.CHIIOHROHRHICRRHRRRHRCCRCOHOOO, bl3, bl4, this.server, bl5, l, n2, this.ROHRHIRCRCCHROCCHOHIOOICRHRHIO, n3, cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC);
        }

        @Generated
        public String toString() {
            return "Waypoint.WaypointBuilder(distance$value=" + this.CCCOOICOOIICHCHOCIOHIOOOORCRII + ", name$value=" + this.ROCORCOIHHROIICCOCHIIOCCIIOCHR + ", location=" + String.valueOf(this.HIHRCOIROCOROOCHIHRIRIOCIRIIOO) + ", world=" + this.world + ", dimension$value=" + this.OHOHIROOCOIOROCCORHHIRRHHHOHRC + ", skyBlockLocation$value=" + String.valueOf(this.COHOIIHRIOIHRHORRRORCHOOIRHOHO) + ", isSkyBlockWaypoint$value=" + this.OIHRCOIOROOIIHRCCICRCIIRCIROCR + ", isDeathWaypoint$value=" + this.IHCCICRCICROIIOICHIHIOHOIORHIR + ", customDimensionKey=" + this.CHIIOHROHRHICRRHRRRHRCCRCOHOOO + ", visible$value=" + this.CRORCRICOCICCIRCOROIHIRHIHOOCI + ", forced$value=" + this.CHHCRICHRIRHCORICORRIOHRIIRHRO + ", server=" + this.server + ", handledByServer$value=" + this.CCOHHHRIHHHCCICHROORRCHORIIRII + ", addedAtMs$value=" + this.OIHICRCHOOICRICIIOHOIRICIHROHI + ", sortIndex$value=" + this.CHIHHICRIIOHRHRHRCICHCOHRIICRO + ", group=" + String.valueOf(this.ROHRHIRCRCCHROCCHOHIOOICRHRHIO) + ", groupIndex$value=" + this.HCRCOCCCRRCRHHIIHOHRHOOIORRRIC + ", renderConfig$value=" + String.valueOf(this.CCIROROICOROIHIICCHRHCCRIHOCCI) + ")";
        }
    }
}

