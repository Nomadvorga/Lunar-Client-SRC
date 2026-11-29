/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
implements Serializable {
    private static final long OIIHCHHCORRCOOCCHCRHCHCCHRIIIH = 1L;
    public static final String RRCOHHOROHOIOHORRROIHCOCRRHROR = "player_uuid";
    @SerializedName(value="player_uuid")
    private String playerUuid;
    public static final String ORHCORIOORICHOCHOHHCCRRHOICOCH = "installation_id";
    @SerializedName(value="installation_id")
    private String RCHOHOHRIRRCICROCRHIHHRIHIRICH;
    public static final String HRIHCRHHRICRORRIRORRCCOHHCIOCR = "overwolf_muid";
    @SerializedName(value="overwolf_muid")
    private String ICRHHCCCCORROROOCRCIROCCRHHCCR;
    public static final String CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC = "timestamp";
    @SerializedName(value="timestamp")
    private OffsetDateTime HIRIRRCOOOORIICRCCCRCRRCIRCRHO;
    public static final String CIHCOHCHICIIRHIHRCCIRORRIOOHHO = "event_id";
    @SerializedName(value="event_id")
    private String IIOCORIORHRIIHHRIOIIHHRIHOCRRC;
    public static final String OCCHRIHOHCRHRROIRHOOCHICOHHRCR = "assetserver_session_id";
    @SerializedName(value="assetserver_session_id")
    private UUID HHHIRIIOCCHHRORHCOCROIHCOCIHRI;
    public static final String HHCOHRHHHOICHORIHROCHRROOHRIHI = "launch_id";
    @SerializedName(value="launch_id")
    private String RCHCRROHHCHOCOCRCICIICCICIHRIC;
    public static final String IIHRRRRRHOIRHIIHHORIORCHCOHIRH = "inbound_location";
    @SerializedName(value="inbound_location")
    private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC RHCHOIOHIOCRCIHIHHORRHRCHCCHIO;
    public static final String ROHRCCRORRHROCIICOIRIOHORCICOO = "location";
    @SerializedName(value="location")
    private HRIIORRRCCIIHRRIOHOHHIHROCIOHI RRRRHORCHIICOCRIOCHIIOCIIRHIOH;
    public static final String OCHHHRRRHHRIRCRCOCIIHCRRIRIRRH = "minecraft_version";
    @SerializedName(value="minecraft_version")
    private String IHIHICCCCHRHHOHICICOIHCCIRRIII;
    public static final String RRIHCHOIICRRHOOHCICHCRIIOCOCHC = "lunar_client_git_commit";
    @SerializedName(value="lunar_client_git_commit")
    private String HICOHIHCROOORCCICHOOOOORRCHOIC;
    public static final String HIROOCOHCROOIIICROIHHCHCORORIO = "lunar_client_git_branch";
    @SerializedName(value="lunar_client_git_branch")
    private String HHCICROCIOHICHCIIRRHCIOIHHCIOR;
    public static final String IHORIORCORHCCCIHHHIICHIHOHICIC = "lunar_client_semver";
    @SerializedName(value="lunar_client_semver")
    private String RRRHRHICRHOCRRIIROORCHRHOICHCO;
    public static final String OCCCHHIHRHICCOOHIIHCIORIIRIHCH = "lunar_client_ui_git_commit";
    @SerializedName(value="lunar_client_ui_git_commit")
    private String IHCOIIOCRIRIRIOIHHRIRCIIOHCHIH;
    public static final String OOCRHRIRROHCIHRRCOIROIHOCRIHRO = "lunar_client_ui_git_branch";
    @SerializedName(value="lunar_client_ui_git_branch")
    private String RCHHHRIHROOIHRIHCCIIHRICIRORHC;
    public static final String CCOROHICRRICCICCIIOIIORRRIRHIC = "operating_system";
    @SerializedName(value="operating_system")
    private String operatingSystem;
    public static final String HCCOHCROCRROOOCRIROCOOHORHOHII = "operating_system_release";
    @SerializedName(value="operating_system_release")
    private String operatingSystemRelease;
    public static final String RORCHHORCIHICIIHOIIROIHROICHRI = "cpu_architecture";
    @SerializedName(value="cpu_architecture")
    private String cpuArchitecture;
    public static final String IRRCIRCHROCROOCORIOHOOHHCIIHRI = "launcher_version";
    @SerializedName(value="launcher_version")
    private String RHOIHCCCHHIIOOHIHRRHIHIIHCRHOC;
    public static final String IRRROIRIICHRCRCRHRRHHHRRCIRRHR = "canary_token";
    @SerializedName(value="canary_token")
    private String OICOICRCRHCRORHRCCOCRRHROCOORR;
    public static final String IIRIIIHHORRHCCIOCRHIRHHCOCCCCH = "ichor_modules";
    @SerializedName(value="ichor_modules")
    private List<String> OIROHRRICCCRCIIIIRHHIORCOHCIHH = new ArrayList<String>();
    public static final String IOCRHOICCHCCOOHOIIOCOIHHRRCHHI = "gl_extensions";
    @SerializedName(value="gl_extensions")
    private List<String> OCCCHRCICRIRCCOCCRHHIHHCRICHRI = new ArrayList<String>();
    public static final String OICROHIICHRROOHCOIHROHOROIHCHH = "installed_mods";
    @SerializedName(value="installed_mods")
    private List<ICOIIRIRRICCHHCCHRIHCHIROCOOHO> installedMods = new ArrayList<ICOIIRIRRICCHHCCHRIHCHIROCOOHO>();
    public static final String IORICCOHRORHOIROROHOCRCORCHORI = "wearer_uuid";
    @SerializedName(value="wearer_uuid")
    private String ICHOCHCHOIORIOCHHCOROIIRICICIC;
    public static final String IHOROIOOICOOHOCCRCOHHRCHICICHC = "wearer_cosmetic_ids";
    @SerializedName(value="wearer_cosmetic_ids")
    private List<BigDecimal> CRHOIHOICCCHCRHCCCOOCCRRIICCRC = new ArrayList<BigDecimal>();
    public static final String CHRHRRCRCRORROCROOOCOOCHIOHOHO = "wearer_outfit_id";
    @SerializedName(value="wearer_outfit_id")
    private String HIHCRHHRRCCOOCIRHHOROHRROOIHCO;
    public static final String ICRRCCIHHHOCCCHCHHOICHRRHRIROR = "trigger";
    @SerializedName(value="trigger")
    private String HCHOROIRRCCORHROCICIRIIROCHCHR;
    public static final String CROCIIIIHCOHCRHOOCIHCOCRIOHOIR = "geo_location";
    @SerializedName(value="geo_location")
    private CRRRHIIOROHIIOHRHHHRHOHIHCROHC IRRRICRICIOHRRICOROHRIRIHRIOOI;
    public static HashSet<String> ICIRCOCOCIOCCCOHHIHHOIRHICRCHC = new HashSet();
    public static HashSet<String> RHCOROCOCRHCCOHCOHOROIIIRIHCII;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CCIHRCIHIIRIRCCRORROORHRRRICCC(String string) {
        this.playerUuid = string;
        return this;
    }

    @Nullable
    public String CCIOOIIHCICRRIRHCOHCOIOCORRIRC() {
        return this.playerUuid;
    }

    public void HHIICHROIRHHCIRCIIOCOOHICCRIOC(String string) {
        this.playerUuid = string;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HRCICCIHHCRCROOIHHCIIHRHOIHOOI(String string) {
        this.RCHOHOHRIRRCICROCRHIHHRIHIRICH = string;
        return this;
    }

    @Nonnull
    public String getInstallationId() {
        return this.RCHOHOHRIRRCICROCRHIHHRIHIRICH;
    }

    public void IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(String string) {
        this.RCHOHOHRIRRCICROCRHIHHRIHIRICH = string;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(String string) {
        this.ICRHHCCCCORROROOCRCIROCCRHHCCR = string;
        return this;
    }

    @Nullable
    public String getOverwolfMuid() {
        return this.ICRHHCCCCORROROOCRCIROCCRHHCCR;
    }

    public void RCORHCHCCORHIOICHIHCOOHHHOOHHH(String string) {
        this.ICRHHCCCCORROROOCRCIROCCRHHCCR = string;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OffsetDateTime offsetDateTime) {
        this.HIRIRRCOOOORIICRCCCRCRRCIRCRHO = offsetDateTime;
        return this;
    }

    @Nullable
    public OffsetDateTime HRRIRIIHRHHHCHCRIHCRROCOOCOICI() {
        return this.HIRIRRCOOOORIICRCCCRCRRCIRCRHO;
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OffsetDateTime offsetDateTime) {
        this.HIRIRRCOOOORIICRCCCRCRRCIRCRHO = offsetDateTime;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HRHHIHCRCCIORIOOIIHROOIIRHIOHH(String string) {
        this.IIOCORIORHRIIHHRIOIIHHRIHOCRRC = string;
        return this;
    }

    @Nullable
    public String RCOICIHIROCHHIHOICCIIOOIRHOHII() {
        return this.IIOCORIORHRIIHHRIOIIHHRIHOCRRC;
    }

    public void ORRHOCCIOCCOHRHRRCRHRCROROCIOI(String string) {
        this.IIOCORIORHRIIHHRIOIIHHRIHOCRRC = string;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(UUID uUID) {
        this.HHHIRIIOCCHHRORHCOCROIHCOCIHRI = uUID;
        return this;
    }

    @Nullable
    public UUID OCCCRIOCCCOCOHHROCOICRIIHCICIC() {
        return this.HHHIRIIOCCHHRORHCOCROIHCOCIHRI;
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(UUID uUID) {
        this.HHHIRIIOCCHHRORHCOCROIHCOCIHRI = uUID;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CORCRIRHROCICICHRHCIRCIHRHCIIO(String string) {
        this.RCHCRROHHCHOCOCRCICIICCICIHRIC = string;
        return this;
    }

    @Nullable
    public String getLaunchId() {
        return this.RCHCRROHHCHOCOCRCICIICCICIHRIC;
    }

    public void ORROHCOIIRHIHRRRICICIHOOCIOIRO(String string) {
        this.RCHCRROHHCHOCOCRCICIICCICIHRIC = string;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
        this.RHCHOIOHIOCRCIHIHHORRHRCHCCHIO = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
        return this;
    }

    @Nullable
    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC HIICRROROOHOHROORCHHCIIRRCIORC() {
        return this.RHCHOIOHIOCRCIHIHHORRHRCHCCHIO;
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
        this.RHCHOIOHIOCRCIHIHHORRHRCHCCHIO = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI) {
        this.RRRRHORCHIICOCRIOCHIIOCIIRHIOH = hRIIORRRCCIIHRRIOHOHHIHROCIOHI;
        return this;
    }

    @Nullable
    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI RHOOIOOIORIIOOICHOOIICOHORIIHI() {
        return this.RRRRHORCHIICOCRIOCHIIOCIIRHIOH;
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI) {
        this.RRRRHORCHIICOCRIOCHIIOCIIRHIOH = hRIIORRRCCIIHRRIOHOHHIHROCIOHI;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CICIOCIOOCROCIORCRHOHHRRIOOHHI(String string) {
        this.IHIHICCCCHRHHOHICICOIHCCIRRIII = string;
        return this;
    }

    @Nullable
    public String COCCOICCHCIOHCHHOHOCIHOHOICIIH() {
        return this.IHIHICCCCHRHHOHICICOIHCCIRRIII;
    }

    public void COCICIOHOOIIHHHIRCHORHIIHOHRIR(String string) {
        this.IHIHICCCCHRHHOHICICOIHCCIRRIII = string;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OIHIOOCCCHCCROOIHIRCOIIRRRHRCC(String string) {
        this.HICOHIHCROOORCCICHOOOOORRCHOIC = string;
        return this;
    }

    @Nullable
    public String HHICRHICCCHHHHCHIRORCOHIOIOOOH() {
        return this.HICOHIHCROOORCCICHOOOOORRCHOIC;
    }

    public void HHHIHHHCCHIORIOORIHOICHOORCOOR(String string) {
        this.HICOHIHCROOORCCICHOOOOORRCHOIC = string;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RCRCIRCCHIIHOCCRRICHICCCRHRHIH(String string) {
        this.HHCICROCIOHICHCIIRRHCIOIHHCIOR = string;
        return this;
    }

    @Nullable
    public String RCIROCCCRORRRCOCCOIRIOIROCIICH() {
        return this.HHCICROCIOHICHCIIRRHCIOIHHCIOR;
    }

    public void CCHRCIIOCOOCHICHORRHRRORCHOIOH(String string) {
        this.HHCICROCIOHICHCIIRRHCIOIHHCIOR = string;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IROOICRHIOHHCHCHOCCRCROCRRCOHR(String string) {
        this.RRRHRHICRHOCRRIIROORCHRHOICHCO = string;
        return this;
    }

    @Nullable
    public String CHRCRHIHIIIHCRIHHOHHCCCHHHICOC() {
        return this.RRRHRHICRHOCRRIIROORCHRHOICHCO;
    }

    public void IHIHROICRRHCROCIIIOOHIIHICORIH(String string) {
        this.RRRHRHICRHOCRRIIROORCHRHOICHCO = string;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO ORHHHIOORROROCCHCIRHHCIHHHIHRC(String string) {
        this.IHCOIIOCRIRIRIOIHHRIRCIIOHCHIH = string;
        return this;
    }

    @Nullable
    public String IICICHCOORCHOCOHHHRIICIRCOOROC() {
        return this.IHCOIIOCRIRIRIOIHHRIRCIIOHCHIH;
    }

    public void COCRHOOHOCCIIRORRHHCRCHOHHCHCI(String string) {
        this.IHCOIIOCRIRIRIOIHHRIRCIIOHCHIH = string;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HRIOHIIRHHRHHCRORHHIIIICCRRICC(String string) {
        this.RCHHHRIHROOIHRIHCCIIHRICIRORHC = string;
        return this;
    }

    @Nullable
    public String HCROIIRROOIHHCRIHOIOCRHRCHRORH() {
        return this.RCHHHRIHROOIHRIHCCIIHRICIRORHC;
    }

    public void HHOROIOROHOCRHCRCCCHORRCIORIRI(String string) {
        this.RCHHHRIHROOIHRIHCCIIHRICIRORHC = string;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HIHIOORROORIICRIHCRIIHRRHIRHOR(String string) {
        this.operatingSystem = string;
        return this;
    }

    @Nullable
    public String getOperatingSystem() {
        return this.operatingSystem;
    }

    public void IRIRRICCOHORHCCCIIOHOOCOIIROHI(String string) {
        this.operatingSystem = string;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(String string) {
        this.operatingSystemRelease = string;
        return this;
    }

    @Nullable
    public String getOperatingSystemRelease() {
        return this.operatingSystemRelease;
    }

    public void CROHIIIHCIROOIIIRHORHOIIHOICHO(String string) {
        this.operatingSystemRelease = string;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RRIIHIRHRCOROIRHHIRRIROHCOCRRH(String string) {
        this.cpuArchitecture = string;
        return this;
    }

    @Nullable
    public String getCpuArchitecture() {
        return this.cpuArchitecture;
    }

    public void setCpuArchitecture(String string) {
        this.cpuArchitecture = string;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HCHOIHIRCROIOHHRHIOIOIOORRRIRC(String string) {
        this.RHOIHCCCHHIIOOHIHRRHIHIIHCRHOC = string;
        return this;
    }

    @Nullable
    public String RCRRCRHHHROHIICRIORCORRRHOIHOO() {
        return this.RHOIHCCCHHIIOOHIHRRHIHIIHCRHOC;
    }

    public void HHRORCOIORCORROCIRORIIOROOCOHC(String string) {
        this.RHOIHCCCHHIIOOHIHRRHIHIIHCRHOC = string;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IIOCHICCOCIOOHOOIRIROHRHHIOIHH(String string) {
        this.OICOICRCRHCRORHRCCOCRRHROCOORR = string;
        return this;
    }

    @Nullable
    public String getCanaryToken() {
        return this.OICOICRCRHCRORHRCCOCRRHROCOORR;
    }

    public void RROCCHHCCCHHOOHOIIHHHRRICIROHO(String string) {
        this.OICOICRCRHCRORHRCCOCRRHROCOORR = string;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CRRRHIIOROHIIOHRHHHRHOHIHCROHC(List<String> list) {
        this.OIROHRRICCCRCIIIIRHHIORCOHCIHH = list;
        return this;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CCHCCRIHHCROOCROOIHHOOORCOOHIO(String string) {
        if (this.OIROHRRICCCRCIIIIRHHIORCOHCIHH == null) {
            this.OIROHRRICCCRCIIIIRHHIORCOHCIHH = new ArrayList<String>();
        }
        this.OIROHRRICCCRCIIIIRHHIORCOHCIHH.add(string);
        return this;
    }

    @Nullable
    public List<String> CCOICHHORHHIHOCCROHHOHORCOOCII() {
        return this.OIROHRRICCCRCIIIIRHHIORCOHCIHH;
    }

    public void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(List<String> list) {
        this.OIROHRRICCCRCIIIIRHHIORCOHCIHH = list;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO ICOIIRIRRICCHHCCHRIHCHIROCOOHO(List<String> list) {
        this.OCCCHRCICRIRCCOCCRHHIHHCRICHRI = list;
        return this;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HCRCOOIIRICOIRIOORHHHHIICHIRCC(String string) {
        if (this.OCCCHRCICRIRCCOCCRHHIHHCRICHRI == null) {
            this.OCCCHRCICRIRCCOCCRHHIHHCRICHRI = new ArrayList<String>();
        }
        this.OCCCHRCICRIRCCOCCRHHIHHCRICHRI.add(string);
        return this;
    }

    @Nullable
    public List<String> CCCIIRCCRROOHRROOHRICOCRRIIHOO() {
        return this.OCCCHRCICRIRCCOCCRHHIHHCRICHRI;
    }

    public void HRIIORRRCCIIHRRIOHOHHIHROCIOHI(List<String> list) {
        this.OCCCHRCICRIRCCOCCRHHIHHCRICHRI = list;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OOOIOHCCCRHHIIRHHIORRIOIRORICO(List<ICOIIRIRRICCHHCCHRIHCHIROCOOHO> list) {
        this.installedMods = list;
        return this;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO) {
        if (this.installedMods == null) {
            this.installedMods = new ArrayList<ICOIIRIRRICCHHCCHRIHCHIROCOOHO>();
        }
        this.installedMods.add(iCOIIRIRRICCHHCCHRIHCHIROCOOHO);
        return this;
    }

    @Nonnull
    public List<ICOIIRIRRICCHHCCHRIHCHIROCOOHO> getInstalledMods() {
        return this.installedMods;
    }

    public void setInstalledMods(List<ICOIIRIRRICCHHCCHRIHCHIROCOOHO> list) {
        this.installedMods = list;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IHCIOIHHOIIRHHRCCCICOHCCRHOHCI(String string) {
        this.ICHOCHCHOIORIOCHHCOROIIRICICIC = string;
        return this;
    }

    @Nullable
    public String HOCHCCRHOCCRIIRHHOCHOOCRIHOIHH() {
        return this.ICHOCHCHOIORIOCHHCOROIIRICICIC;
    }

    public void CROHOCIHCIORCIRRCHOHHRORIOHRHH(String string) {
        this.ICHOCHCHOIORIOCHHCOROIIRICICIC = string;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CRIHCRIRROOHHOHCCHOCIICHHIRRHR(List<BigDecimal> list) {
        this.CRHOIHOICCCHCRHCCCOOCCRRIICCRC = list;
        return this;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(BigDecimal bigDecimal) {
        if (this.CRHOIHOICCCHCRHCCCOOCCRRIICCRC == null) {
            this.CRHOIHOICCCHCRHCCCOOCCRRIICCRC = new ArrayList<BigDecimal>();
        }
        this.CRHOIHOICCCHCRHCCCOOCCRRIICCRC.add(bigDecimal);
        return this;
    }

    @Nullable
    public List<BigDecimal> HOCOROROOHOOCRHOROHHCIOOHIIIRO() {
        return this.CRHOIHOICCCHCRHCCCOOCCRRIICCRC;
    }

    public void RRHICHRIRRRCORIIIOICHIOIROCCRO(List<BigDecimal> list) {
        this.CRHOIHOICCCHCRHCCCOOCCRRIICCRC = list;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IOOIRIRICCIHRCHRIRIROHIRHICROH(String string) {
        this.HIHCRHHRRCCOOCIRHHOROHRROOIHCO = string;
        return this;
    }

    @Nullable
    public String HHCRICOHICCHRIORHROHRICHRCRRCH() {
        return this.HIHCRHHRRCCOOCIRHHOROHRROOIHCO;
    }

    public void RCIHRICOHHRRCHICIICHOHCCIROROH(String string) {
        this.HIHCRHHRRCCOOCIRHHOROHRROOIHCO = string;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RHOIROOICIIRHHIHICCHOCCHIOHROO(String string) {
        this.HCHOROIRRCCORHROCICIRIIROCHCHR = string;
        return this;
    }

    @Nullable
    public String OIOOOOOHIHOOOCOOOIOHCIIRROHIOI() {
        return this.HCHOROIRRCCORHROCICIRIIROCHCHR;
    }

    public void RIHCHRHCOIHIIOIRIHOROCOCCCROHH(String string) {
        this.HCHOROIRRCCORHROCICIRIIROCHCHR = string;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        this.IRRRICRICIOHRRICOROHRIRIHRIOOI = cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
        return this;
    }

    @Nullable
    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC OIICCOCCCHHRCRHHHOHIRROICCOHCH() {
        return this.IRRRICRICIOHRRICOROHRIRIHRIOOI;
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        this.IRRRICRICIOHRRICOROHRIRIHRIOOI = cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)object;
        return Objects.equals(this.playerUuid, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.playerUuid) && Objects.equals(this.RCHOHOHRIRRCICROCRHIHHRIHIRICH, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RCHOHOHRIRRCICROCRHIHHRIHIRICH) && Objects.equals(this.ICRHHCCCCORROROOCRCIROCCRHHCCR, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICRHHCCCCORROROOCRCIROCCRHHCCR) && Objects.equals(this.HIRIRRCOOOORIICRCCCRCRRCIRCRHO, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIRIRRCOOOORIICRCCCRCRRCIRCRHO) && Objects.equals(this.IIOCORIORHRIIHHRIOIIHHRIHOCRRC, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IIOCORIORHRIIHHRIOIIHHRIHOCRRC) && Objects.equals(this.HHHIRIIOCCHHRORHCOCROIHCOCIHRI, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HHHIRIIOCCHHRORHCOCROIHCOCIHRI) && Objects.equals(this.RCHCRROHHCHOCOCRCICIICCICIHRIC, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RCHCRROHHCHOCOCRCICIICCICIHRIC) && Objects.equals(this.RHCHOIOHIOCRCIHIHHORRHRCHCCHIO, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RHCHOIOHIOCRCIHIHHORRHRCHCCHIO) && Objects.equals(this.RRRRHORCHIICOCRIOCHIIOCIIRHIOH, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RRRRHORCHIICOCRIOCHIIOCIIRHIOH) && Objects.equals(this.IHIHICCCCHRHHOHICICOIHCCIRRIII, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IHIHICCCCHRHHOHICICOIHCCIRRIII) && Objects.equals(this.HICOHIHCROOORCCICHOOOOORRCHOIC, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HICOHIHCROOORCCICHOOOOORRCHOIC) && Objects.equals(this.HHCICROCIOHICHCIIRRHCIOIHHCIOR, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HHCICROCIOHICHCIIRRHCIOIHHCIOR) && Objects.equals(this.RRRHRHICRHOCRRIIROORCHRHOICHCO, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RRRHRHICRHOCRRIIROORCHRHOICHCO) && Objects.equals(this.IHCOIIOCRIRIRIOIHHRIRCIIOHCHIH, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IHCOIIOCRIRIRIOIHHRIRCIIOHCHIH) && Objects.equals(this.RCHHHRIHROOIHRIHCCIIHRICIRORHC, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RCHHHRIHROOIHRIHCCIIHRICIRORHC) && Objects.equals(this.operatingSystem, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.operatingSystem) && Objects.equals(this.operatingSystemRelease, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.operatingSystemRelease) && Objects.equals(this.cpuArchitecture, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.cpuArchitecture) && Objects.equals(this.RHOIHCCCHHIIOOHIHRRHIHIIHCRHOC, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RHOIHCCCHHIIOOHIHRRHIHIIHCRHOC) && Objects.equals(this.OICOICRCRHCRORHRCCOCRRHROCOORR, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OICOICRCRHCRORHRCCOCRRHROCOORR) && Objects.equals(this.OIROHRRICCCRCIIIIRHHIORCOHCIHH, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OIROHRRICCCRCIIIIRHHIORCOHCIHH) && Objects.equals(this.OCCCHRCICRIRCCOCCRHHIHHCRICHRI, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OCCCHRCICRIRCCOCCRHHIHHCRICHRI) && Objects.equals(this.installedMods, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.installedMods) && Objects.equals(this.ICHOCHCHOIORIOCHHCOROIIRICICIC, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICHOCHCHOIORIOCHHCOROIIRICICIC) && Objects.equals(this.CRHOIHOICCCHCRHCCCOOCCRRIICCRC, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRHOIHOICCCHCRHCCCOOCCRRIICCRC) && Objects.equals(this.HIHCRHHRRCCOOCIRHHOROHRROOIHCO, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIHCRHHRRCCOOCIRHHOROHRROOIHCO) && Objects.equals(this.HCHOROIRRCCORHROCICIRIIROCHCHR, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HCHOROIRRCCORHROCICIRIIROCHCHR) && Objects.equals(this.IRRRICRICIOHRRICOROHRIRIHRIOOI, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IRRRICRICIOHRRICOROHRIRIHRIOOI);
    }

    public int hashCode() {
        return Objects.hash(this.playerUuid, this.RCHOHOHRIRRCICROCRHIHHRIHIRICH, this.ICRHHCCCCORROROOCRCIROCCRHHCCR, this.HIRIRRCOOOORIICRCCCRCRRCIRCRHO, this.IIOCORIORHRIIHHRIOIIHHRIHOCRRC, this.HHHIRIIOCCHHRORHCOCROIHCOCIHRI, this.RCHCRROHHCHOCOCRCICIICCICIHRIC, this.RHCHOIOHIOCRCIHIHHORRHRCHCCHIO, this.RRRRHORCHIICOCRIOCHIIOCIIRHIOH, this.IHIHICCCCHRHHOHICICOIHCCIRRIII, this.HICOHIHCROOORCCICHOOOOORRCHOIC, this.HHCICROCIOHICHCIIRRHCIOIHHCIOR, this.RRRHRHICRHOCRRIIROORCHRHOICHCO, this.IHCOIIOCRIRIRIOIHHRIRCIIOHCHIH, this.RCHHHRIHROOIHRIHCCIIHRICIRORHC, this.operatingSystem, this.operatingSystemRelease, this.cpuArchitecture, this.RHOIHCCCHHIIOOHIHRRHIHIIHCRHOC, this.OICOICRCRHCRORHRCCOCRRHROCOORR, this.OIROHRRICCCRCIIIIRHHIORCOHCIHH, this.OCCCHRCICRIRCCOCCRHHIHHCRICHRI, this.installedMods, this.ICHOCHCHOIORIOCHHCOROIIRICICIC, this.CRHOIHOICCCHCRHCCCOOCCRRIICCRC, this.HIHCRHHRRCCOOCIRHHOROHRROOIHCO, this.HCHOROIRRCCORHROCICIRIIROCHCHR, this.IRRRICRICIOHRRICOROHRIRIHRIOOI);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("class BaseGameEvent {\n");
        stringBuilder.append("    playerUuid: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.playerUuid)).append("\n");
        stringBuilder.append("    installationId: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.RCHOHOHRIRRCICROCRHIHHRIHIRICH)).append("\n");
        stringBuilder.append("    overwolfMuid: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.ICRHHCCCCORROROOCRCIROCCRHHCCR)).append("\n");
        stringBuilder.append("    timestamp: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.HIRIRRCOOOORIICRCCCRCRRCIRCRHO)).append("\n");
        stringBuilder.append("    eventId: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.IIOCORIORHRIIHHRIOIIHHRIHOCRRC)).append("\n");
        stringBuilder.append("    assetserverSessionId: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.HHHIRIIOCCHHRORHCOCROIHCOCIHRI)).append("\n");
        stringBuilder.append("    launchId: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.RCHCRROHHCHOCOCRCICIICCICIHRIC)).append("\n");
        stringBuilder.append("    inboundLocation: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.RHCHOIOHIOCRCIHIHHORRHRCHCCHIO)).append("\n");
        stringBuilder.append("    location: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.RRRRHORCHIICOCRIOCHIIOCIIRHIOH)).append("\n");
        stringBuilder.append("    minecraftVersion: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.IHIHICCCCHRHHOHICICOIHCCIRRIII)).append("\n");
        stringBuilder.append("    lunarClientGitCommit: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.HICOHIHCROOORCCICHOOOOORRCHOIC)).append("\n");
        stringBuilder.append("    lunarClientGitBranch: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.HHCICROCIOHICHCIIRRHCIOIHHCIOR)).append("\n");
        stringBuilder.append("    lunarClientSemver: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.RRRHRHICRHOCRRIIROORCHRHOICHCO)).append("\n");
        stringBuilder.append("    lunarClientUiGitCommit: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.IHCOIIOCRIRIRIOIHHRIRCIIOHCHIH)).append("\n");
        stringBuilder.append("    lunarClientUiGitBranch: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.RCHHHRIHROOIHRIHCCIIHRICIRORHC)).append("\n");
        stringBuilder.append("    operatingSystem: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.operatingSystem)).append("\n");
        stringBuilder.append("    operatingSystemRelease: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.operatingSystemRelease)).append("\n");
        stringBuilder.append("    cpuArchitecture: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.cpuArchitecture)).append("\n");
        stringBuilder.append("    launcherVersion: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.RHOIHCCCHHIIOOHIHRRHIHIIHCRHOC)).append("\n");
        stringBuilder.append("    canaryToken: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.OICOICRCRHCRORHRCCOCRRHROCOORR)).append("\n");
        stringBuilder.append("    ichorModules: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI((Object)this.OIROHRRICCCRCIIIIRHHIORCOHCIHH)).append("\n");
        stringBuilder.append("    glExtensions: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI((Object)this.OCCCHRCICRIRCCOCCRHHIHHCRICHRI)).append("\n");
        stringBuilder.append("    installedMods: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.installedMods)).append("\n");
        stringBuilder.append("    wearerUuid: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.ICHOCHCHOIORIOCHHCOROIIRICICIC)).append("\n");
        stringBuilder.append("    wearerCosmeticIds: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.CRHOIHOICCCHCRHCCCOOCCRRIICCRC)).append("\n");
        stringBuilder.append("    wearerOutfitId: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.HIHCRHHRRCCOOCIRHHOROHRROOIHCO)).append("\n");
        stringBuilder.append("    trigger: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.HCHOROIRRCCORHROCICIRIIROCHCHR)).append("\n");
        stringBuilder.append("    geoLocation: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.IRRRICRICIOHRRICOROHRIRIHRIOOI)).append("\n");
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
            throw new IllegalArgumentException(String.format("The required field(s) %s in BaseGameEvent is not found in the empty JSON string", RHCOROCOCRHCCOHCOHOROIIIRIHCII.toString()));
        }
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        if (jsonObject.get("player_uuid") != null && !jsonObject.get("player_uuid").isJsonNull() && !jsonObject.get("player_uuid").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `player_uuid` to be a primitive type in the JSON string but got `%s`", jsonObject.get("player_uuid").toString()));
        }
        if (!jsonObject.get("installation_id").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `installation_id` to be a primitive type in the JSON string but got `%s`", jsonObject.get("installation_id").toString()));
        }
        if (jsonObject.get("overwolf_muid") != null && !jsonObject.get("overwolf_muid").isJsonNull() && !jsonObject.get("overwolf_muid").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `overwolf_muid` to be a primitive type in the JSON string but got `%s`", jsonObject.get("overwolf_muid").toString()));
        }
        if (jsonObject.get("event_id") != null && !jsonObject.get("event_id").isJsonNull() && !jsonObject.get("event_id").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `event_id` to be a primitive type in the JSON string but got `%s`", jsonObject.get("event_id").toString()));
        }
        if (jsonObject.get("assetserver_session_id") != null && !jsonObject.get("assetserver_session_id").isJsonNull() && !jsonObject.get("assetserver_session_id").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `assetserver_session_id` to be a primitive type in the JSON string but got `%s`", jsonObject.get("assetserver_session_id").toString()));
        }
        if (jsonObject.get("launch_id") != null && !jsonObject.get("launch_id").isJsonNull() && !jsonObject.get("launch_id").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `launch_id` to be a primitive type in the JSON string but got `%s`", jsonObject.get("launch_id").toString()));
        }
        if (jsonObject.get("inbound_location") != null && !jsonObject.get("inbound_location").isJsonNull()) {
            CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.validateJsonElement(jsonObject.get("inbound_location"));
        }
        if (jsonObject.get("location") != null && !jsonObject.get("location").isJsonNull()) {
            HRIIORRRCCIIHRRIOHOHHIHROCIOHI.validateJsonElement(jsonObject.get("location"));
        }
        if (jsonObject.get("minecraft_version") != null && !jsonObject.get("minecraft_version").isJsonNull() && !jsonObject.get("minecraft_version").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `minecraft_version` to be a primitive type in the JSON string but got `%s`", jsonObject.get("minecraft_version").toString()));
        }
        if (jsonObject.get("lunar_client_git_commit") != null && !jsonObject.get("lunar_client_git_commit").isJsonNull() && !jsonObject.get("lunar_client_git_commit").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `lunar_client_git_commit` to be a primitive type in the JSON string but got `%s`", jsonObject.get("lunar_client_git_commit").toString()));
        }
        if (jsonObject.get("lunar_client_git_branch") != null && !jsonObject.get("lunar_client_git_branch").isJsonNull() && !jsonObject.get("lunar_client_git_branch").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `lunar_client_git_branch` to be a primitive type in the JSON string but got `%s`", jsonObject.get("lunar_client_git_branch").toString()));
        }
        if (jsonObject.get("lunar_client_semver") != null && !jsonObject.get("lunar_client_semver").isJsonNull() && !jsonObject.get("lunar_client_semver").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `lunar_client_semver` to be a primitive type in the JSON string but got `%s`", jsonObject.get("lunar_client_semver").toString()));
        }
        if (jsonObject.get("lunar_client_ui_git_commit") != null && !jsonObject.get("lunar_client_ui_git_commit").isJsonNull() && !jsonObject.get("lunar_client_ui_git_commit").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `lunar_client_ui_git_commit` to be a primitive type in the JSON string but got `%s`", jsonObject.get("lunar_client_ui_git_commit").toString()));
        }
        if (jsonObject.get("lunar_client_ui_git_branch") != null && !jsonObject.get("lunar_client_ui_git_branch").isJsonNull() && !jsonObject.get("lunar_client_ui_git_branch").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `lunar_client_ui_git_branch` to be a primitive type in the JSON string but got `%s`", jsonObject.get("lunar_client_ui_git_branch").toString()));
        }
        if (jsonObject.get("operating_system") != null && !jsonObject.get("operating_system").isJsonNull() && !jsonObject.get("operating_system").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `operating_system` to be a primitive type in the JSON string but got `%s`", jsonObject.get("operating_system").toString()));
        }
        if (jsonObject.get("operating_system_release") != null && !jsonObject.get("operating_system_release").isJsonNull() && !jsonObject.get("operating_system_release").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `operating_system_release` to be a primitive type in the JSON string but got `%s`", jsonObject.get("operating_system_release").toString()));
        }
        if (jsonObject.get("cpu_architecture") != null && !jsonObject.get("cpu_architecture").isJsonNull() && !jsonObject.get("cpu_architecture").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `cpu_architecture` to be a primitive type in the JSON string but got `%s`", jsonObject.get("cpu_architecture").toString()));
        }
        if (jsonObject.get("launcher_version") != null && !jsonObject.get("launcher_version").isJsonNull() && !jsonObject.get("launcher_version").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `launcher_version` to be a primitive type in the JSON string but got `%s`", jsonObject.get("launcher_version").toString()));
        }
        if (jsonObject.get("canary_token") != null && !jsonObject.get("canary_token").isJsonNull() && !jsonObject.get("canary_token").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `canary_token` to be a primitive type in the JSON string but got `%s`", jsonObject.get("canary_token").toString()));
        }
        if (jsonObject.get("ichor_modules") != null && !jsonObject.get("ichor_modules").isJsonNull() && !jsonObject.get("ichor_modules").isJsonArray()) {
            throw new IllegalArgumentException(String.format("Expected the field `ichor_modules` to be an array in the JSON string but got `%s`", jsonObject.get("ichor_modules").toString()));
        }
        if (jsonObject.get("gl_extensions") != null && !jsonObject.get("gl_extensions").isJsonNull() && !jsonObject.get("gl_extensions").isJsonArray()) {
            throw new IllegalArgumentException(String.format("Expected the field `gl_extensions` to be an array in the JSON string but got `%s`", jsonObject.get("gl_extensions").toString()));
        }
        if (!jsonObject.get("installed_mods").isJsonArray()) {
            throw new IllegalArgumentException(String.format("Expected the field `installed_mods` to be an array in the JSON string but got `%s`", jsonObject.get("installed_mods").toString()));
        }
        JsonArray jsonArray = jsonObject.getAsJsonArray("installed_mods");
        for (int i = 0; i < jsonArray.size(); ++i) {
            ICOIIRIRRICCHHCCHRIHCHIROCOOHO.validateJsonElement(jsonArray.get(i));
        }
        if (jsonObject.get("wearer_uuid") != null && !jsonObject.get("wearer_uuid").isJsonNull() && !jsonObject.get("wearer_uuid").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `wearer_uuid` to be a primitive type in the JSON string but got `%s`", jsonObject.get("wearer_uuid").toString()));
        }
        if (jsonObject.get("wearer_cosmetic_ids") != null && !jsonObject.get("wearer_cosmetic_ids").isJsonNull() && !jsonObject.get("wearer_cosmetic_ids").isJsonArray()) {
            throw new IllegalArgumentException(String.format("Expected the field `wearer_cosmetic_ids` to be an array in the JSON string but got `%s`", jsonObject.get("wearer_cosmetic_ids").toString()));
        }
        if (jsonObject.get("wearer_outfit_id") != null && !jsonObject.get("wearer_outfit_id").isJsonNull() && !jsonObject.get("wearer_outfit_id").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `wearer_outfit_id` to be a primitive type in the JSON string but got `%s`", jsonObject.get("wearer_outfit_id").toString()));
        }
        if (jsonObject.get("trigger") != null && !jsonObject.get("trigger").isJsonNull() && !jsonObject.get("trigger").isJsonPrimitive()) {
            throw new IllegalArgumentException(String.format("Expected the field `trigger` to be a primitive type in the JSON string but got `%s`", jsonObject.get("trigger").toString()));
        }
        if (jsonObject.get("geo_location") != null && !jsonObject.get("geo_location").isJsonNull()) {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.validateJsonElement(jsonObject.get("geo_location"));
        }
    }

    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO COCOIIIHIRCIHIRRROHHRIRIHHOOCR(String string) {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().fromJson(string, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class);
    }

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
        RHCOROCOCRHCCOHCOHOROIIIRIHCII = new HashSet();
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("installation_id");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("installed_mods");
    }
}

