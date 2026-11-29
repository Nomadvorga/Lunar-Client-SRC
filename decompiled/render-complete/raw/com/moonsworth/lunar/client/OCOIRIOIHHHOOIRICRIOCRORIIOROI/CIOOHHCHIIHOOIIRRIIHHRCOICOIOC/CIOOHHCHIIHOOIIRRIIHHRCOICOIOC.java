/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.IROOICRHIOHHCHCHOCCRCROCRRCOHR;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.util.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.OCOIRIOIHHHOOIRICRIOCRORIIOROI;
import com.moonsworth.lunar.client.util.ROOHICICCOOOCHOHCCRCCIRHCHOHCI;
import com.moonsworth.lunar.client.util.RORRORIHIIOIOOIRHIHIIIHROCOHHR;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.UUID;
import java.util.function.Consumer;
import lombok.Generated;

public abstract class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
implements CRIHCRIRROOHHOHCCHOCIICHHIRRHR {
    private static final HHHIHHHCCHIORIOORIHOICHOORCOOR OHIIORRCIHHCRCCCCRHRRRCICIORRR = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "steve.png");
    private String OCRHCRHCORCHHHCROOHRRRIRCIHIII;
    private Instant RROICHCRHOHRIRHRCCOHHICOHCCORI;
    private String CCRROHOIIHIRORRRRRRCCOCCCCIORC;
    private ICOIIRIRRICCHHCCHRIHCHIROCOOHO OCHOHIRIRIIRRHIOIRHHRHOHRRRIIC;
    private String RHOICCOHCRIOHORHICOHHOHRRHIICH;
    private CRRRHIIOROHIIOHRHHHRHOHIHCROHC ORCOCIORIRRIRIOOOORRCCHIOCOCOR;
    private String username;
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IIRHCHORHIHIROIHRHIRHORRICICOO;
    private boolean IOCCCHIOCIRHOOCIICCIROIOOIRCIR = false;
    private transient String RIHOROCRRORRCRHRHORRIHIOOHCRIH;
    private transient HHHIHHHCCHIORIOORIHOICHOORCOOR HROCIOCHCIICROCROOCHICRRHHIHRC;
    private transient boolean IHRROOOHRRICHORRRROOIRHOROHOOI;
    private transient boolean invalid;
    private Instant RRHOIHIHCCHCHHCRORCCCOIOOHIRRC;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string) {
        super();
        this.CCRROHOIIHIRORRRRRRCCOCCCCIORC = string;
    }

    @Override
    public void load(JsonObject jsonObject) {
        this.RROICHCRHOHRIRHRCCOHHICOHCCORI = jsonObject.has("accessTokenExpiresAt") && !jsonObject.get("accessTokenExpiresAt").isJsonNull() ? Instant.parse(jsonObject.get("accessTokenExpiresAt").getAsString()) : null;
        this.CCRROHOIIHIRORRRRRRCCOCCCCIORC = jsonObject.get("localId").getAsString();
        this.OCHOHIRIRIIRRHIOIRHHRHOHRRRIIC = new ICOIIRIRRICCHHCCHRIHCHIROCOOHO();
        this.OCHOHIRIRIIRRHIOIRHHRHOHRRRIIC.load(jsonObject.get("minecraftProfile").getAsJsonObject());
        this.RHOICCOHCRIOHORHICOHHOHRRHIICH = jsonObject.get("remoteId").getAsString();
        this.ORCOCIORIRRIRIOOOORRCCHIOCOCOR = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.valueOf(jsonObject.get("type").getAsString().toUpperCase());
        if (jsonObject.has("username")) {
            this.username = jsonObject.get("username").getAsString();
        }
        if (jsonObject.has("accessToken") && !jsonObject.get("accessToken").getAsString().isEmpty()) {
            this.OCRHCRHCORCHHHCROOHRRRIRCIHIII = jsonObject.get("accessToken").getAsString();
        } else {
            com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO("No access token found for [%s]", this.username);
        }
        if (jsonObject.has("refreshToken")) {
            this.RIHOROCRRORRCRHRHORRIHIOOHCRIH = jsonObject.get("refreshToken").getAsString();
        }
        this.IIRHCHORHIHIROIHRHIRHORRICICOO = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO();
        this.IIRHCHORHIHIROIHRHIRHORRICICOO.load(jsonObject);
    }

    @Override
    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject jsonObject) {
        JsonObject jsonObject2 = new JsonObject();
        jsonObject.add(this.CCRROHOIIHIRORRRRRRCCOCCCCIORC, jsonObject2);
        jsonObject2.addProperty("accessToken", this.OCRHCRHCORCHHHCROOHRRRIRCIHIII);
        if (this.RROICHCRHOHRIRHRCCOHHICOHCCORI != null) {
            jsonObject2.addProperty("accessTokenExpiresAt", this.RROICHCRHOHRIRHRCCOHHICOHCCORI.toString());
        }
        if (this.IIRHCHORHIHIROIHRHIRHORRICICOO == null) {
            this.IIRHCHORHIHIROIHRHIRHORRICICOO = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO();
        }
        this.IIRHCHORHIHIROIHRHIRHORRICICOO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject2);
        jsonObject2.addProperty("localId", this.CCRROHOIIHIRORRRRRRCCOCCCCIORC);
        jsonObject2.addProperty("refreshToken", this.RIHOROCRRORRCRHRHORRIHIOOHCRIH);
        this.OCHOHIRIRIIRRHIOIRHHRHOHRRRIIC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject2);
        jsonObject2.addProperty("remoteId", this.RHOICCOHCRIOHORHICOHHOHRRHIICH);
        jsonObject2.addProperty("type", this.ORCOCIORIRRIRIOOOORRCCHIOCOCOR.getFormatted());
        jsonObject2.addProperty("username", this.username);
    }

    public abstract void OIHIOOCCCHCCROOIHIRCOIIRRRHRCC(Consumer<CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> var1);

    public abstract boolean IIORHCRIRRHOOHIHIRRHCCIIIICRCO();

    public abstract long ORROOCRCOCOOCICHRIHOROCIHOCCCI();

    public abstract int COOROHIOHHRCIOOHROROCOHCCHOROR();

    public HHHIHHHCCHIORIOORIHOICHOORCOOR CIICHOCCIHOOOHCOOHCHCOOHHIRHIO() {
        if (this.HROCIOCHCIICROCROOCHICRRHHIHRC == null) {
            if (this.OCHOHIRIRIIRRHIOIRHHRHOHRRRIIC == null) {
                return OHIIORRCIHHCRCCCCRHRRRCICIORRR;
            }
            String string = RORRORIHIIOIOOIRHIHIIIHROCOHHR.IORIOHHOCCIROHIRHIORRRCRRCCHIR(this.OCHOHIRIRIIRRHIOIRHHRHOHRRRIIC.getId());
            this.HROCIOCHCIICROCROOCHICRRHHIHRC = ROOHICICCOOOCHOHCCRCCIRHCHOHCI.HHOOHHCICIICOHRRCORRHIOOCORHII(UUID.fromString(string));
        }
        return this.HROCIOCHCIICROCROOCHICRRHHIHRC;
    }

    public void CIHCIHHRCRCCHIHCIOCCHHROHRRHOH() {
        com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO("Setting account '%s' as the current session.", this.username);
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$setSession(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(this.OHROCRHCRHHRHHOCICCOOCRIHIOIRO().getName(), this.OHROCRHCRHHRHHOCICCOOCRIHIOIRO().getId(), this.getAccessToken(), "msa"));
        IROOICRHIOHHCHCHOCCRCROCRRCOHR iROOICRHIOHHCHCHOCCRCROCRRCOHR = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getSession();
        if (iROOICRHIOHHCHCHOCCRCROCRRCOHR != null && iROOICRHIOHHCHCHOCCRCROCRRCOHR.bridge$getProfile() != null && iROOICRHIOHHCHCHOCCRCROCRRCOHR.bridge$getProfile().getId() != null && (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOHIRCHCCHIIOROORCCOHIIRRHOHCR().IRRRCHORRHOHIIRRROCCHHCRHIRHHI()) != null) {
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOHIRCHCCHIIOROORCCOHIIRRHOHCR().CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
            if (com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RIHIICICOHHCIOICIORRHROOCIRCIR() != null) {
                HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR = com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRIRRIHICRHRRHORRCIRIRRCRHHROR(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getHash(), oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getUrl());
                String string = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ORRHHORHCIOCCOHIOCHCHCCCHOCIIO().toString().equals("classic") ? "default" : oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ORRHHORHCIOCCOHIOCHCHCCCHOCIIO().toString();
                com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RIHIICICOHHCIOICIORRHROOCIRCIR().bridge$setSkinLocation(hHHIHHHCCHIORIOORIHOICHOORCOOR, string);
                com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHOOCIRCIOICHIOOOCHOIHRRROIIOC(hHHIHHHCCHIORIOORIHOICHOORCOOR);
                GameProfile gameProfile = com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RIHIICICOHHCIOICIORRHROOCIRCIR().bridge$getGameProfile();
                ((HHIICHROIRHHCIRCIIOCOOHICCRIOC)((Object)com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RIHIICICOHHCIOICIORRHROOCIRCIR())).setGameProfile(new GameProfile(gameProfile.getId(), iROOICRHIOHHCHCHOCCRCROCRRCOHR.bridge$getProfile().getName()));
            }
        }
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOHIRCHCCHIIOROORCCOHIIRRHOHCR().ICRORRRHIRCRCOHCCRRIIHRHROIOIO();
    }

    @CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(value="accounts")
    public JsonElement provide() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("uuid", RORRORIHIIOIOOIRHIHIIIHROCOHHR.IORIOHHOCCIROHIRHIORRRCRRCCHIR(this.OCHOHIRIRIIRRHIOIRHHRHOHRRRIIC.getId()));
        jsonObject.addProperty("username", this.username);
        jsonObject.addProperty("accountType", this.ORCOCIORIRRIRIOOOORRCCHIOCOCOR.getFormatted());
        boolean bl = this.IIORHCRIRRHOOHIHIRRHCCIIIICRCO();
        jsonObject.addProperty("validSession", bl);
        jsonObject.addProperty("loading", this.IHRROOOHRRICHORRRROOIRHOROHOOI);
        jsonObject.addProperty("invalid", this.invalid);
        jsonObject.addProperty("localId", this.CCRROHOIIHIRORRRRRRCCOCCCCIORC);
        Instant instant = this.RROICHCRHOHRIRHRCCOHHICOHCCORI != null ? this.RROICHCRHOHRIRHRCCOHHICOHCCORI.minus(1L, ChronoUnit.DAYS) : (this.ORROOCRCOCOOCICHRIHOROCIHOCCCI() > 0L ? Instant.ofEpochMilli(this.ORROOCRCOCOOCICHRIHOROCIHOCCCI()).minus(1L, ChronoUnit.DAYS) : Instant.now());
        jsonObject.addProperty("lastUsedAt", instant.getEpochSecond());
        jsonObject.addProperty("lastUsedAtReadable", "Last used " + OCOIRIOIHHHOOIRICRIOCRORIIOROI.RRHICHRIRRRCORIIIOICHIOIROCCRO(instant));
        if (this.RRHOIHIHCCHCHHCRORCCCOIOOHIRRC != null) {
            LocalDateTime localDateTime = LocalDateTime.ofInstant(this.RRHOIHIHCCHCHHCRORCCCOIOOHIRRC, ZoneId.systemDefault());
            jsonObject.addProperty("createdAt", localDateTime.format(OCOIRIOIHHHOOIRICRIOCRORIIOROI.ORHIIHOHHCRRHIIIHHCCOORCHIIIRO));
        }
        return jsonObject;
    }

    @Generated
    public String getAccessToken() {
        return this.OCRHCRHCORCHHHCROOHRRRIRCIHIII;
    }

    @Generated
    public Instant RCCHHOCOROIHORHCCCOICCHROOOHOR() {
        return this.RROICHCRHOHRIRHRCCOHHICOHCCORI;
    }

    @Generated
    public String IOIOHOIOHHIHCIOOOCCCRHHCORROCO() {
        return this.CCRROHOIIHIRORRRRRRCCOCCCCIORC;
    }

    @Generated
    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO OHROCRHCRHHRHHOCICCOOCRIHIOIRO() {
        return this.OCHOHIRIRIIRRHIOIRHHRHOHRRRIIC;
    }

    @Generated
    public String HHIHIOOHOHOORCCRRIOOCOIIOCOIOI() {
        return this.RHOICCOHCRIOHORHICOHHOHRRHIICH;
    }

    @Generated
    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC IHCOCCHOHHRICIRRHROICHCHOCHOCO() {
        return this.ORCOCIORIRRIRIOOOORRCCHIOCOCOR;
    }

    @Generated
    public String getUsername() {
        return this.username;
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HHHORRORICHRRCHIOCRCCICIRORIHH() {
        return this.IIRHCHORHIHIROIHRHIRHORRICICOO;
    }

    @Generated
    public boolean IOCRROOOOOIRHRCRCRICROROHRHRII() {
        return this.IOCCCHIOCIRHOOCIICCIROIOOIRCIR;
    }

    @Generated
    public String RHRHHOORCOCRHROROHORORICCCRRRI() {
        return this.RIHOROCRRORRCRHRHORRIHIOOHCRIH;
    }

    @Generated
    public boolean isLoading() {
        return this.IHRROOOHRRICHORRRROOIRHOROHOOI;
    }

    @Generated
    public boolean isInvalid() {
        return this.invalid;
    }

    @Generated
    public Instant RCCRCHIRIOOIROOHORHIICHHHCRHII() {
        return this.RRHOIHIHCCHCHHCRORCCCOIOOHIRRC;
    }

    @Generated
    public void COCIOCRRHIIRIROIHICIROOIIHCHIR(String string) {
        this.OCRHCRHCORCHHHCROOHRRRIRCIHIII = string;
    }

    @Generated
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Instant instant) {
        this.RROICHCRHOHRIRHRCCOHHICOHCCORI = instant;
    }

    @Generated
    public void COOIOIOHORIHCHCCIOOIHCRHIHIIHR(String string) {
        this.CCRROHOIIHIRORRRRRRCCOCCCCIORC = string;
    }

    @Generated
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO) {
        this.OCHOHIRIRIIRRHIOIRHHRHOHRRRIIC = iCOIIRIRRICCHHCCHRIHCHIROCOOHO;
    }

    @Generated
    public void HHIOORHROHOHICIOORCORIIOOCIOHR(String string) {
        this.RHOICCOHCRIOHORHICOHHOHRRHIICH = string;
    }

    @Generated
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        this.ORCOCIORIRRIRIOOOORRCCHIOCOCOR = cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
    }

    @Generated
    public void setUsername(String string) {
        this.username = string;
    }

    @Generated
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        this.IIRHCHORHIHIROIHRHIRHORRICICOO = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
    }

    @Generated
    public void IHOIIRCOCCHIHOOOHOCOIRRHOIICRI(boolean bl) {
        this.IOCCCHIOCIRHOOCIICCIROIOOIRCIR = bl;
    }

    @Generated
    public void IOHCRHOCHHHROCICCROHIHRRIHRRHH(String string) {
        this.RIHOROCRRORRCRHRHORRIHIOOHCRIH = string;
    }

    @Generated
    public void CCHCCRIHHCROOCROOIHHOOORCOOHIO(HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR) {
        this.HROCIOCHCIICROCROOCHICRRHHIHRC = hHHIHHHCCHIORIOORIHOICHOORCOOR;
    }

    @Generated
    public void RHRHRRIORRIOHCHIRRCRORCCIRHRHO(boolean bl) {
        this.IHRROOOHRRICHORRRROOIRHOROHOOI = bl;
    }

    @Generated
    public void setInvalid(boolean bl) {
        this.invalid = bl;
    }

    @Generated
    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Instant instant) {
        this.RRHOIHIHCCHCHHCRORCCCOIOOHIRRC = instant;
    }

    @Generated
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)) {
            return false;
        }
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)object;
        if (!cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.canEqual(this)) {
            return false;
        }
        if (this.IOCRROOOOOIRHRCRCRICROROHRHRII() != cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IOCRROOOOOIRHRCRCRICROROHRHRII()) {
            return false;
        }
        String string = this.getAccessToken();
        String string2 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getAccessToken();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        Instant instant = this.RCCHHOCOROIHORHCCCOICCHROOOHOR();
        Instant instant2 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RCCHHOCOROIHORHCCCOICCHROOOHOR();
        if (instant == null ? instant2 != null : !((Object)instant).equals(instant2)) {
            return false;
        }
        String string3 = this.IOIOHOIOHHIHCIOOOCCCRHHCORROCO();
        String string4 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IOIOHOIOHHIHCIOOOCCCRHHCORROCO();
        if (string3 == null ? string4 != null : !string3.equals(string4)) {
            return false;
        }
        ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = this.OHROCRHCRHHRHHOCICCOOCRIHIOIRO();
        ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO2 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHROCRHCRHHRHHOCICCOOCRIHIOIRO();
        if (iCOIIRIRRICCHHCCHRIHCHIROCOOHO == null ? iCOIIRIRRICCHHCCHRIHCHIROCOOHO2 != null : !((Object)iCOIIRIRRICCHHCCHRIHCHIROCOOHO).equals(iCOIIRIRRICCHHCCHRIHCHIROCOOHO2)) {
            return false;
        }
        String string5 = this.HHIHIOOHOHOORCCRRIOOCOIIOCOIOI();
        String string6 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HHIHIOOHOHOORCCRRIOOCOIIOCOIOI();
        if (string5 == null ? string6 != null : !string5.equals(string6)) {
            return false;
        }
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = this.IHCOCCHOHHRICIRRHROICHCHOCHOCO();
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC2 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IHCOCCHOHHRICIRRHROICHCHOCHOCO();
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC == null ? cRRRHIIOROHIIOHRHHHRHOHIHCROHC2 != null : !((Object)((Object)cRRRHIIOROHIIOHRHHHRHOHIHCROHC)).equals((Object)cRRRHIIOROHIIOHRHHHRHOHIHCROHC2)) {
            return false;
        }
        String string7 = this.getUsername();
        String string8 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getUsername();
        if (string7 == null ? string8 != null : !string7.equals(string8)) {
            return false;
        }
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = this.HHHORRORICHRRCHIOCRCCICIRORIHH();
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HHHORRORICHRRCHIOCRCCICIRORIHH();
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO == null ? oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 != null : !oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.equals(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2)) {
            return false;
        }
        Instant instant3 = this.RCCRCHIRIOOIROOHORHIICHHHCRHII();
        Instant instant4 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RCCRCHIRIOOIROOHORHIICHHHCRHII();
        return !(instant3 == null ? instant4 != null : !((Object)instant3).equals(instant4));
    }

    @Generated
    protected boolean canEqual(Object object) {
        return object instanceof CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    @Generated
    public int hashCode() {
        int n = 59;
        int n2 = 1;
        n2 = n2 * 59 + (this.IOCRROOOOOIRHRCRCRICROROHRHRII() ? 79 : 97);
        String string = this.getAccessToken();
        n2 = n2 * 59 + (string == null ? 43 : string.hashCode());
        Instant instant = this.RCCHHOCOROIHORHCCCOICCHROOOHOR();
        n2 = n2 * 59 + (instant == null ? 43 : ((Object)instant).hashCode());
        String string2 = this.IOIOHOIOHHIHCIOOOCCCRHHCORROCO();
        n2 = n2 * 59 + (string2 == null ? 43 : string2.hashCode());
        ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = this.OHROCRHCRHHRHHOCICCOOCRIHIOIRO();
        n2 = n2 * 59 + (iCOIIRIRRICCHHCCHRIHCHIROCOOHO == null ? 43 : ((Object)iCOIIRIRRICCHHCCHRIHCHIROCOOHO).hashCode());
        String string3 = this.HHIHIOOHOHOORCCRRIOOCOIIOCOIOI();
        n2 = n2 * 59 + (string3 == null ? 43 : string3.hashCode());
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = this.IHCOCCHOHHRICIRRHROICHCHOCHOCO();
        n2 = n2 * 59 + (cRRRHIIOROHIIOHRHHHRHOHIHCROHC == null ? 43 : ((Object)((Object)cRRRHIIOROHIIOHRHHHRHOHIHCROHC)).hashCode());
        String string4 = this.getUsername();
        n2 = n2 * 59 + (string4 == null ? 43 : string4.hashCode());
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = this.HHHORRORICHRRCHIOCRCCICIRORIHH();
        n2 = n2 * 59 + (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO == null ? 43 : oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.hashCode());
        Instant instant2 = this.RCCRCHIRIOOIROOHORHIICHHHCRHII();
        n2 = n2 * 59 + (instant2 == null ? 43 : ((Object)instant2).hashCode());
        return n2;
    }

    @Generated
    public String toString() {
        return "Account(accessToken=" + this.getAccessToken() + ", accessTokenExpiresAt=" + String.valueOf(this.RCCHHOCOROIHORHCCCOICCHROOOHOR()) + ", localId=" + this.IOIOHOIOHHIHCIOOOCCCRHHCORROCO() + ", profile=" + String.valueOf(this.OHROCRHCRHHRHHOCICCOOCRIHIOIRO()) + ", remoteId=" + this.HHIHIOOHOHOORCCRRIOOCOIIOCOIOI() + ", type=" + String.valueOf((Object)this.IHCOCCHOHHRICIRRHROICHCHOCHOCO()) + ", username=" + this.getUsername() + ", accountComplianceData=" + String.valueOf(this.HHHORRORICHRRCHIOCRCCICIRORIHH()) + ", triedRefreshing=" + this.IOCRROOOOOIRHRCRCRICROROHRHRII() + ", refreshToken=" + this.RHRHHOORCOCRHROROHORORICCCRRRI() + ", head=" + String.valueOf(this.CIICHOCCIHOOOHCOOHCHCOOHHIRHIO()) + ", loading=" + this.isLoading() + ", invalid=" + this.isInvalid() + ", createdAt=" + String.valueOf(this.RCCRCHIRIOOIROOHORHIICHHHCRHII()) + ")";
    }

    static {
    }
}

