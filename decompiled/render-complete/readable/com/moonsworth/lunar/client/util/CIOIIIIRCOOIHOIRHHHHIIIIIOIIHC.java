/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.primitives.Ints
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util;

import com.google.common.primitives.Ints;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.lunarclient.gameipc.auth.v1.AddAccountRequest;
import com.lunarclient.gameipc.auth.v1.AddAccountResponse;
import com.lunarclient.gameipc.auth.v1.RefreshAccountRequest;
import com.lunarclient.gameipc.auth.v1.RefreshAccountResponse;
import com.moonsworth.lunar.client.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.util.CCCIIRCCRROOHRROOHRICOCRRIIHOO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.OCHHHHHRIHRHHOORORCIHOOOIOHIRC;
import com.moonsworth.lunar.client.util.RORRORIHIIOIOOIRHIHIIIHROCOHHR;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Consumer;
import lombok.Generated;

public final class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    public static void CROHIIIHCIROOIIIRHORHOIIHOICHO(Consumer<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> consumer) {
        Integer n = Ints.tryParse((String)CCCIIRCCRROOHRROOHRICOCRRIIHOO.IIOIICRRCCCIRHCHHOCOOROCIRCCIH.replace(".", ""));
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Microsoft Auth", (Object)("Launcher version (as int): " + n), new Object[0]);
        Optional<com.moonsworth.lunar.client.RHRIIIOICIOOICOHOIHHIIRORHORIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> optional = OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCROHIOCIHCHIOROCOIROOORIRRCRI();
        if (optional.isEmpty() || optional.get().ORRCCRORCHRCHICCIIHRHHIHIOIIRR() != HRIIORRRCCIIHRRIOHOHHIHROCIOHI.READY) {
            consumer.accept(new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(false, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.LAUNCHER_NOT_OPEN));
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Microsoft Auth", (Object)"No launcher open", new Object[0]);
            return;
        }
        optional.get().IORRCCOHROHHHOHRHIOCROCCIRCCRH().addAccount(null, AddAccountRequest.newBuilder().build(), addAccountResponse -> {
            if (addAccountResponse.getSuccess()) {
                consumer.accept(new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(true));
                return;
            }
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = switch (addAccountResponse.getError()) {
                default -> throw new IncompatibleClassChangeError();
                case AddAccountResponse.AccountError.ACCOUNT_ERROR_NOT_PURCHASED_MINECRAFT -> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.NOT_PURCHASED_MINECRAFT;
                case AddAccountResponse.AccountError.ACCOUNT_ERROR_UNSPECIFIED, AddAccountResponse.AccountError.UNRECOGNIZED -> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.UNKNOWN;
            };
            consumer.accept(new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(false, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC));
        });
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, Consumer<CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> consumer) {
        com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO("Refreshing account: %s", cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getUsername());
        Optional<com.moonsworth.lunar.client.RHRIIIOICIOOICOHOIHHIIRORHORIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> optional = OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCROHIOCIHCHIOROCOIROOORIRRCRI();
        if (optional.isEmpty() || optional.get().ORRCCRORCHRCHICCIIHRHHIHIOIIRR() != HRIIORRRCCIIHRRIOHOHHIHROCIOHI.READY) {
            consumer.accept(new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(false, CRRRHIIOROHIIOHRHHHRHOHIHCROHC.LAUNCHER_NOT_OPEN));
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Microsoft Auth", (Object)"No launcher open", new Object[0]);
            return;
        }
        optional.get().IORRCCOHROHHHOHRHIOCROCCIRCCRH().refreshAccount(null, RefreshAccountRequest.newBuilder().setUuid(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.OORHCRIROIRCRHHOHIORRHIIHHOIRH(UUID.fromString(RORRORIHIIOIOOIRHIHIIIHROCOHHR.IORIOHHOCCIROHIRHIORRRCRRCCHIR(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHROCRHCRHHRHHOCICCOOCRIHIOIRO().getId())))).build(), refreshAccountResponse -> {
            if (refreshAccountResponse.getSuccess()) {
                consumer.accept(new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(true));
                return;
            }
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = switch (refreshAccountResponse.getError()) {
                case RefreshAccountResponse.AccountError.ACCOUNT_ERROR_MISSING_REFRESH_TOKEN -> CRRRHIIOROHIIOHRHHHRHOHIHCROHC.MISSING_REFRESH_TOKEN;
                case RefreshAccountResponse.AccountError.ACCOUNT_ERROR_NOT_PURCHASED_MINECRAFT -> CRRRHIIOROHIIOHRHHHRHOHIHCROHC.NOT_PURCHASED_MINECRAFT;
                case RefreshAccountResponse.AccountError.ACCOUNT_ERROR_ACCOUNTS_FILE_EMPTY -> CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ACCOUNTS_FILE_EMPTY;
                default -> CRRRHIIOROHIIOHRHHHRHOHIHCROHC.UNKNOWN;
            };
            consumer.accept(new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(false, cRRRHIIOROHIIOHRHHHRHOHIHCROHC));
        });
    }

    public static JsonObject RHCOIHIIRICIRRCHIIOCRRRIRRCRCO(String string) {
        JsonObject jsonObject = new JsonObject();
        if (string == null) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("Auth", (Object)"Invalid JWT in AuthUtil...", new Object[0]);
            return jsonObject;
        }
        if (string.contains(".") && string.split("\\.").length >= 2) {
            String string2 = new String(Base64.getDecoder().decode(string.split("\\.")[1]), StandardCharsets.UTF_8);
            JsonParser jsonParser = new JsonParser();
            try {
                JsonElement jsonElement = jsonParser.parse(string2);
                if (jsonElement.isJsonObject()) {
                    jsonObject = (JsonObject)jsonElement;
                }
            }
            catch (Exception exception) {
                return jsonObject;
            }
        }
        return jsonObject;
    }

    @Generated
    private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
        private final boolean HICOHOCCRHOCCRICHCORROIHOOOCIO;
        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HIHHOORRHCIORIOHCCHORRIOHIRIOR;

        @Generated
        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(boolean bl) {
            super();
            this.HICOHOCCRHOCCRICHCORROIHOOOCIO = bl;
        }

        @Generated
        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(boolean bl, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
            super();
            this.HICOHOCCRHOCCRICHCORROIHOOOCIO = bl;
            this.HIHHOORRHCIORIOHCCHORRIOHIRIOR = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        }

        @Generated
        public boolean isSuccessful() {
            return this.HICOHOCCRHOCCRICHCORROIHOOOCIO;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CRRCRIHROCHROCRRROCIIORHROOIRC() {
            return this.HIHHOORRHCIORIOHCCHORRIOHIRIOR;
        }
    }

    public static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC implements com.moonsworth.lunar.client.COIRICIRIIORIRCORHOHICHOHHHRHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
    {
        UNKNOWN("unknown"),
        LAUNCHER_NOT_OPEN("launcher_not_open"),
        NOT_PURCHASED_MINECRAFT("not_purchased_minecraft");

        private final String id;

        public static Optional<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> getFromId(String string) {
            for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.values()) {
                if (!cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getId().equals(string)) continue;
                return Optional.of(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
            }
            return Optional.empty();
        }

        @Override
        public String getLanguagePath() {
            return "popups.add_account";
        }

        public String toString() {
            return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.id, new Object[0]);
        }

        @Generated
        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string2) {
            this.id = string2;
        }

        @Generated
        public String getId() {
            return this.id;
        }

        static {
        }
    }

    public static class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
        private final boolean CRCCRCORCROIOOCCHOORORHHRCOCHC;
        private CRRRHIIOROHIIOHRHHHRHOHIHCROHC OCHRCIIRCCHRHHHIRRHRIRCCOOCRIR;

        @Generated
        public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(boolean bl) {
            super();
            this.CRCCRCORCROIOOCCHOORORHHRCOCHC = bl;
        }

        @Generated
        public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(boolean bl, CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
            super();
            this.CRCCRCORCROIOOCCHOORORHHRCOCHC = bl;
            this.OCHRCIIRCCHRHHHIRRHRIRCCOOCRIR = cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
        }

        @Generated
        public boolean isSuccessful() {
            return this.CRCCRCORCROIOOCCHOORORHHRCOCHC;
        }

        @Generated
        public CRRRHIIOROHIIOHRHHHRHOHIHCROHC HCOOHHIOOIIRHIROICOIORRIHCCCHH() {
            return this.OCHRCIIRCCHRHHHIRRHRIRCCOOCRIR;
        }
    }

    public static enum CRRRHIIOROHIIOHRHHHRHOHIHCROHC implements com.moonsworth.lunar.client.COIRICIRIIORIRCORHOHICHOHHHRHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
    {
        UNKNOWN("unknown"),
        ACCOUNTS_FILE_EMPTY("accounts_file_empty"),
        LAUNCHER_NOT_OPEN("launcher_not_open"),
        NOT_PURCHASED_MINECRAFT("not_purchased_minecraft"),
        MISSING_REFRESH_TOKEN("missing_refresh_token");

        private final String id;

        public static Optional<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> getFromId(String string) {
            for (CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC : CRRRHIIOROHIIOHRHHHRHOHIHCROHC.values()) {
                if (!cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getId().equals(string)) continue;
                return Optional.of(cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
            }
            return Optional.empty();
        }

        @Override
        public String getLanguagePath() {
            return "popups.refresh_auth";
        }

        public String toString() {
            return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.id, new Object[0]);
        }

        @Generated
        private CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string2) {
            this.id = string2;
        }

        @Generated
        public String getId() {
            return this.id;
        }

        static {
        }
    }
}

