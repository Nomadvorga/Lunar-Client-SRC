/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.util.OCOIRIOIHHHOOIRICRIOCRORIIOROI;
import java.util.UUID;
import javax.annotation.Nullable;
import lombok.Generated;
import lombok.NonNull;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
implements HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
    @NonNull
    private UUID id;
    @NonNull
    private String name;
    @Nullable
    private String server;
    private boolean visible;
    private int HHIOHHRIICIHCHRCOIOIOOORRRCICI;
    private boolean isDefault;
    private long ICICOHRRCCIOOCOCROIIIOIRCIROCH;
    private boolean ICCCIRCICCICOCRHOHRCIRICRCCRHR;
    private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC ORHCOCIORROCIRIIHIOHHHIRIOHROC;
    private boolean OHOHOHHHHRICCCCRORIIOROOHHOORR;

    @Override
    public JsonElement IRHOORHHHHOHCCCHORHCICHIIHHCII() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("id", this.id.toString());
        jsonObject.addProperty("name", this.name);
        if (this.server != null) {
            jsonObject.addProperty("server", this.server);
        }
        jsonObject.addProperty("visible", this.visible);
        jsonObject.addProperty("sortIndex", this.HHIOHHRIICIHCHRCOIOIOOORRRCICI);
        jsonObject.addProperty("isDefault", this.isDefault);
        jsonObject.addProperty("renderOptionsOverrideMembers", this.ROIRIHRRCCIIHCHOICRHRCICCRCCOR());
        jsonObject.add("renderConfig", this.ORHCOCIORROCIRIIHIOHHHIRIOHROC.IRHOORHHHHOHCCCHORHCICHIIHHCII());
        jsonObject.addProperty("addedAt", OCOIRIOIHHHOOIRICRIOCRORIIOROI.CHROIIOOOOICOOOROICIRHHOOORHHR(this.ICICOHRRCCIOOCOCROIIIOIRCIROCH));
        return jsonObject;
    }

    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject jsonObject) {
        jsonObject.addProperty("id", this.getId().toString());
        jsonObject.addProperty("name", this.getName());
        jsonObject.addProperty("visible", this.isVisible());
        jsonObject.addProperty("sortIndex", this.RRHOHCIOIHHCIIRRORRHCOHCOROOOI());
        jsonObject.addProperty("isDefault", this.isDefault());
        jsonObject.addProperty("addedAtMs", this.HIOCCCRIOOOHCIRCRHIOCCHROOOCIR());
        jsonObject.addProperty("renderOptionsOverrideMembers", this.ROIRIHRRCCIIHCHOICRHRCICCRCCOR());
        if (this.getServer() != null) {
            jsonObject.addProperty("server", this.getServer());
        }
        CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = this.HROICCRIHOICROORCIOHIHIRHROHII();
        JsonObject jsonObject2 = new JsonObject();
        cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject2);
        jsonObject.add("renderConfig", jsonObject2);
    }

    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO ICOIIRIRRICCHHCCHRIHCHIROCOOHO(String string, JsonObject jsonObject) {
        CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC();
        cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.load(jsonObject.get("renderConfig").getAsJsonObject());
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIIOCHOCCCOCRIHCORORRHCCOIICHC().RIHCHRHCOIHIIOIRIHOROCOCCCROHH(UUID.fromString(string)).ICOICHIIIHRCCRCIHCIHORCROHIOIH(jsonObject.get("name").getAsString()).OOHOHORRHICIRHROHCORROIIOIRICO(jsonObject.get("visible").getAsBoolean()).ICIRCOCOCIOCCCOHHIHHOIRHICRCHC(jsonObject.get("sortIndex").getAsInt()).CIROCHRHRCOOIIRIOROIOICOOHHORH(jsonObject.get("isDefault").getAsBoolean()).CCHCCRIHHCROOCROOIHHOOORCOOHIO(jsonObject.get("addedAtMs").getAsLong()).ICCOICHROCRHRICRIIHRRHRIOOOIRO(jsonObject.get("renderOptionsOverrideMembers").getAsBoolean()).CRRRHIIOROHIIOHRHHHRHOHIHCROHC(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC).IHOORRHHOHIHCCORRHIOHRIIIOCRCO();
        if (jsonObject.has("server")) {
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RHOHOHIRCCOIIRIRIHOROIIOCCRHHC(jsonObject.get("server").getAsString());
        }
        return oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
    }

    @Generated
    private static UUID CHIHIOICRRIOOCOCRIRCRHRCHCOCOO() {
        return UUID.randomUUID();
    }

    @Generated
    private static String HRRCCOOOOCIIORIIROCIRICHIOHRCI() {
        return "";
    }

    @Generated
    private static boolean CICICIOHICHIICHOOIHCIRCCCRHRRO() {
        return true;
    }

    @Generated
    private static int ICRRORICHHHOROIROHOHIHRIOICIHC() {
        return -1;
    }

    @Generated
    private static boolean HIOOHOIHIRHCHRIRROIOIRHCHHHROC() {
        return false;
    }

    @Generated
    private static long OIORRRORCOIHIHRCRHOIRCCROICORO() {
        return System.currentTimeMillis();
    }

    @Generated
    private static boolean CRHORCIIOOIOOOICCRRRRICIHCORCH() {
        return false;
    }

    @Generated
    private static CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC CIOICHIOCIROOOHRICHRRCHHRORROO() {
        return CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HIHOOHHRCCHRROHROIRCCROCIIOORO;
    }

    @Generated
    private static boolean COIHIOCIOCOCROHIROOOHIIIRRHCIR() {
        return false;
    }

    @Generated
    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HIIOCHOCCCOCRIHCORORRHCCOIICHC() {
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC();
    }

    @Generated
    public void CCIHRCIHIIRIRCCRORROORHRRRICCC(@NonNull UUID uUID) {
        if (uUID == null) {
            throw new NullPointerException("id is marked non-null but is null");
        }
        this.id = uUID;
    }

    @Generated
    public void setName(@NonNull String string) {
        if (string == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        this.name = string;
    }

    @Generated
    public void RHOHOHIRCCOIIRIRIHOROIIOCCRHHC(@Nullable String string) {
        this.server = string;
    }

    @Generated
    public void setVisible(boolean bl) {
        this.visible = bl;
    }

    @Generated
    public void HIHCRHHRRCCOOCIRHHOROHRROOIHCO(int n) {
        this.HHIOHHRIICIHCHRCOIOIOOORRRCICI = n;
    }

    @Generated
    public void setDefault(boolean bl) {
        this.isDefault = bl;
    }

    @Generated
    public void IIOCHICCOCIOOHOOIRIROHRHHIOIHH(long l) {
        this.ICICOHRRCCIOOCOCROIIIOIRCIROCH = l;
    }

    @Generated
    public void COIHOHIIRHHRROORIIRORHIOHHRCRO(boolean bl) {
        this.ICCCIRCICCICOCRHOHRCIRICRCCRHR = bl;
    }

    @Generated
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
        this.ORHCOCIORROCIRIIHIOHHHIRIOHROC = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
    }

    @Generated
    public void OOICCIORCRIRCCCHICHOOCHIOOORIC(boolean bl) {
        this.OHOHOHHHHRICCCCRORIIOROOHHOORR = bl;
    }

    @NonNull
    @Generated
    public UUID getId() {
        return this.id;
    }

    @NonNull
    @Generated
    public String getName() {
        return this.name;
    }

    @Nullable
    @Generated
    public String getServer() {
        return this.server;
    }

    @Generated
    public boolean isVisible() {
        return this.visible;
    }

    @Generated
    public int RRHOHCIOIHHCIIRRORRHCOHCOROOOI() {
        return this.HHIOHHRIICIHCHRCOIOIOOORRRCICI;
    }

    @Generated
    public boolean isDefault() {
        return this.isDefault;
    }

    @Generated
    public long HIOCCCRIOOOHCIRCRHIOCCHROOOCIR() {
        return this.ICICOHRRCCIOOCOCROIIIOIRCIROCH;
    }

    @Generated
    public boolean isOrdered() {
        return this.ICCCIRCICCICOCRHOHRCIRICRCCRHR;
    }

    @Generated
    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC HROICCRIHOICROORCIOHIHIRHROHII() {
        return this.ORHCOCIORROCIRIIHIOHHHIRIOHROC;
    }

    @Generated
    public boolean ROIRIHRRCCIIHCHOICRHRCICCRCCOR() {
        return this.OHOHOHHHHRICCCCRORIIOROOHHOORR;
    }

    @Generated
    public String toString() {
        return "WaypointGroup(id=" + String.valueOf(this.getId()) + ", name=" + this.getName() + ", server=" + this.getServer() + ", visible=" + this.isVisible() + ", sortIndex=" + this.RRHOHCIOIHHCIIRRORRHCOHCOROOOI() + ", isDefault=" + this.isDefault() + ", addedAtMs=" + this.HIOCCCRIOOOHCIRCRHIOCCHROOOCIR() + ", isOrdered=" + this.isOrdered() + ", renderConfig=" + String.valueOf(this.HROICCRIHOICROORCIOHIHIRHROHII()) + ", renderOptionsOverrideMembers=" + this.ROIRIHRRCCIIHCHOICRHRCICCRCCOR() + ")";
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(@NonNull UUID uUID, @NonNull String string, @Nullable String string2, boolean bl, int n, boolean bl2, long l, boolean bl3, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, boolean bl4) {
        super();
        if (uUID == null) {
            throw new NullPointerException("id is marked non-null but is null");
        }
        if (string == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        this.id = uUID;
        this.name = string;
        this.server = string2;
        this.visible = bl;
        this.HHIOHHRIICIHCHRCOIOIOOORRRCICI = n;
        this.isDefault = bl2;
        this.ICICOHRRCCIOOCOCROIIIOIRCIROCH = l;
        this.ICCCIRCICCICOCRHOHRCIRICRCCRHR = bl3;
        this.ORHCOCIORROCIRIIHIOHHHIRIOHROC = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
        this.OHOHOHHHHRICCCCRORIIOROOHHOORR = bl4;
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
        this.id = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CHIHIOICRRIOOCOCRIRCRHRCHCOCOO();
        this.name = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRRCCOOOOCIIORIIROCIRICHIOHRCI();
        this.visible = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CICICIOHICHIICHOOIHCIRCCCRHRRO();
        this.HHIOHHRIICIHCHRCOIOIOOORRRCICI = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICRRORICHHHOROIROHOHIHRIOICIHC();
        this.isDefault = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIOOHOIHIRHCHRIRROIOIRHCHHHROC();
        this.ICICOHRRCCIOOCOCROIIIOIRCIROCH = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OIORRRORCOIHIHRCRHOIRCCROICORO();
        this.ICCCIRCICCICOCRHOHRCIRICRCCRHR = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRHORCIIOOIOOOICCRRRRICIHCORCH();
        this.ORHCOCIORROCIRIIHIOHHHIRIOHROC = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOICHIOCIROOOHRICHRRCHHRORROO();
        this.OHOHOHHHHRICCCCRORIIOROOHHOORR = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COIHIOCIOCOCROHIROOOHIIIRRHCIR();
    }

    @Generated
    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        @Generated
        private boolean ICOHORCCHRORRRCOIHIICCHOICOHHH;
        @Generated
        private UUID OOROROIIIORHOICOHRCCRIRRRROHIR;
        @Generated
        private boolean HIROOICRRIOOOCRRRHHHOHHHCIHIOC;
        @Generated
        private String ROCORCOIHHROIICCOCHIIOCCIIOCHR;
        @Generated
        private String server;
        @Generated
        private boolean CIHIIORIIHHRHRRHCROIHHHOHCHIIR;
        @Generated
        private boolean CRORCRICOCICCIRCOROIHIRHIHOOCI;
        @Generated
        private boolean RRHCCCOHHCOIORIORCIHCICHOCOIRH;
        @Generated
        private int CHIHHICRIIOHRHRHRCICHCOHRIICRO;
        @Generated
        private boolean HHHOORRORIRIROICRRRICOHHHOOICI;
        @Generated
        private boolean OIHCOCROCICICIICHOOHCHCRIOCRHH;
        @Generated
        private boolean IRRCCCRCHHOHRCHCHRHRIIHCRROICH;
        @Generated
        private long OIHICRCHOOICRICIIOHOIRICIHROHI;
        @Generated
        private boolean RIOORHHCIHCCRICCCHRIRRORHHROCH;
        @Generated
        private boolean IHIRCICHCRIRORICOCCOCHCICHICOC;
        @Generated
        private boolean IORIRRRHCOCOCIRCROHIHROOCOIHII;
        @Generated
        private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC CCIROROICOROIHIICCHRHCCRIHOCCI;
        @Generated
        private boolean RRIIRCHRRRRIOHOOICHCCICCROHRCC;
        @Generated
        private boolean HCIORCHIHHCCRHHOORCICIOCOIHHOI;

        @Generated
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RIHCHRHCOIHIIOIRIHOROCOCCCROHH(@NonNull UUID uUID) {
            if (uUID == null) {
                throw new NullPointerException("id is marked non-null but is null");
            }
            this.OOROROIIIORHOICOHRCCRIRRRROHIR = uUID;
            this.ICOHORCCHRORRRCOIHIICCHOICOHHH = true;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ICOICHIIIHRCCRCIHCIHORCROHIOIH(@NonNull String string) {
            if (string == null) {
                throw new NullPointerException("name is marked non-null but is null");
            }
            this.ROCORCOIHHROIICCOCHIIOCCIIOCHR = string;
            this.HIROOICRRIOOOCRRRHHHOHHHCIHIOC = true;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RCIRIHCCRIICOCRCOHOHRHOHHIRRIR(@Nullable String string) {
            this.server = string;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OOHOHORRHICIRHROHCORROIIOIRICO(boolean bl) {
            this.CRORCRICOCICCIRCOROIHIRHIHOOCI = bl;
            this.CIHIIORIIHHRHRRHCROIHHHOHCHIIR = true;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ICIRCOCOCIOCCCOHHIHHOIRHICRCHC(int n) {
            this.CHIHHICRIIOHRHRHRCICHCOHRIICRO = n;
            this.RRHCCCOHHCOIORIORCIHCICHOCOIRH = true;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIROCHRHRCOOIIRIOROIOICOOHHORH(boolean bl) {
            this.OIHCOCROCICICIICHOOHCHCRIOCRHH = bl;
            this.HHHOORRORIRIROICRRRICOHHHOOICI = true;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CCHCCRIHHCROOCROOIHHOOORCOOHIO(long l) {
            this.OIHICRCHOOICRICIIOHOIRICIHROHI = l;
            this.IRRCCCRCHHOHRCHCHRHRIIHCRROICH = true;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RCRCOHOIRHIIRIIIOOOHIIHOCIICRI(boolean bl) {
            this.IHIRCICHCRIRORICOCCOCHCICHICOC = bl;
            this.RIOORHHCIHCCRICCCHRIRRORHHROCH = true;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CRRRHIIOROHIIOHRHHHRHOHIHCROHC(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
            this.CCIROROICOROIHIICCHRHCCRIHOCCI = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
            this.IORIRRRHCOCOCIRCROHIHROOCOIHII = true;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ICCOICHROCRHRICRIIHRRHRIOOOIRO(boolean bl) {
            this.HCIORCHIHHCCRHHOORCICIOCOIHHOI = bl;
            this.RRIIRCHRRRRIOHOOICHCCICCROHRCC = true;
            return this;
        }

        @Generated
        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IHOORRHHOHIHCCORRHIOHRIIIOCRCO() {
            UUID uUID = this.OOROROIIIORHOICOHRCCRIRRRROHIR;
            if (!this.ICOHORCCHRORRRCOIHIICCHOICOHHH) {
                uUID = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CHIHIOICRRIOOCOCRIRCRHRCHCOCOO();
            }
            String string = this.ROCORCOIHHROIICCOCHIIOCCIIOCHR;
            if (!this.HIROOICRRIOOOCRRRHHHOHHHCIHIOC) {
                string = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRRCCOOOOCIIORIIROCIRICHIOHRCI();
            }
            boolean bl = this.CRORCRICOCICCIRCOROIHIRHIHOOCI;
            if (!this.CIHIIORIIHHRHRRHCROIHHHOHCHIIR) {
                bl = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CICICIOHICHIICHOOIHCIRCCCRHRRO();
            }
            int n = this.CHIHHICRIIOHRHRHRCICHCOHRIICRO;
            if (!this.RRHCCCOHHCOIORIORCIHCICHOCOIRH) {
                n = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICRRORICHHHOROIROHOHIHRIOICIHC();
            }
            boolean bl2 = this.OIHCOCROCICICIICHOOHCHCRIOCRHH;
            if (!this.HHHOORRORIRIROICRRRICOHHHOOICI) {
                bl2 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIOOHOIHIRHCHRIRROIOIRHCHHHROC();
            }
            long l = this.OIHICRCHOOICRICIIOHOIRICIHROHI;
            if (!this.IRRCCCRCHHOHRCHCHRHRIIHCRROICH) {
                l = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OIORRRORCOIHIHRCRHOIRCCROICORO();
            }
            boolean bl3 = this.IHIRCICHCRIRORICOCCOCHCICHICOC;
            if (!this.RIOORHHCIHCCRICCCHRIRRORHHROCH) {
                bl3 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRHORCIIOOIOOOICCRRRRICIHCORCH();
            }
            CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = this.CCIROROICOROIHIICCHRHCCRIHOCCI;
            if (!this.IORIRRRHCOCOCIRCROHIHROOCOIHII) {
                cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOICHIOCIROOOHRICHRRCHHRORROO();
            }
            boolean bl4 = this.HCIORCHIHHCCRHHOORCICIOCOIHHOI;
            if (!this.RRIIRCHRRRRIOHOOICHCCICCROHRCC) {
                bl4 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COIHIOCIOCOCROHIROOOHIIIRRHCIR();
            }
            return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(uUID, string, this.server, bl, n, bl2, l, bl3, cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, bl4);
        }

        @Generated
        public String toString() {
            return "WaypointGroup.WaypointGroupBuilder(id$value=" + String.valueOf(this.OOROROIIIORHOICOHRCCRIRRRROHIR) + ", name$value=" + this.ROCORCOIHHROIICCOCHIIOCCIIOCHR + ", server=" + this.server + ", visible$value=" + this.CRORCRICOCICCIRCOROIHIRHIHOOCI + ", sortIndex$value=" + this.CHIHHICRIIOHRHRHRCICHCOHRIICRO + ", isDefault$value=" + this.OIHCOCROCICICIICHOOHCHCRIOCRHH + ", addedAtMs$value=" + this.OIHICRCHOOICRICIIOHOIRICIHROHI + ", isOrdered$value=" + this.IHIRCICHCRIRORICOCCOCHCICHICOC + ", renderConfig$value=" + String.valueOf(this.CCIROROICOROIHIICCHRHCCRIHOCCI) + ", renderOptionsOverrideMembers$value=" + this.HCIORCHIHHCCRHHOORCICIOCOIHHOI + ")";
        }
    }
}

