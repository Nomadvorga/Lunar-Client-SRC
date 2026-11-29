/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.moonsworth.lunar.client.util.CCCIIRCCRROOHRROOHRICOCRRIIHOO;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public final class ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    public static CRIHCRIRROOHHOHCCHOCIICHHIRRHR CRHICOOOCRHRIIHHOHHCRHICHIHROC(@Nullable String string, int n) {
        String string2;
        String string3 = string2 = string == null ? "" : string.trim();
        if (string2.length() > 200) {
            return ICOIIRIRRICCHHCCHRIHCHIROCOOHO.IICIIIIRRRRCHCRRIHIORIRIOIIOHR();
        }
        try {
            StringBuilder stringBuilder = new StringBuilder("https://api.klipy.com/api/v1/RpEJNT11YK7VjO07Z75cV8iEybS1DXSnhbsIeGP84Azp7xMsAY9oxcS7ZuVhMISv/gifs").append("/").append(string2.isEmpty() ? "trending" : "search").append("?page=").append(Math.max(1, n)).append("&per_page=").append(Math.min(100, Math.max(1, 24))).append("&customer_id=").append(URLEncoder.encode(CCCIIRCCRROOHRROOHRICOCRRIIHOO.CRRCRRHCCRIRHCHHHIRCICRHROHHIC, StandardCharsets.UTF_8)).append("&content_filter=high");
            if (!string2.isEmpty()) {
                stringBuilder.append("&q=").append(URLEncoder.encode(string2, StandardCharsets.UTF_8));
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection)new URL(stringBuilder.toString()).openConnection();
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setConnectTimeout(15000);
            httpURLConnection.setReadTimeout(15000);
            int n2 = httpURLConnection.getResponseCode();
            InputStream inputStream = n2 >= 200 && n2 < 300 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
            String string4 = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(inputStream);
            httpURLConnection.disconnect();
            if (n2 < 200 || n2 >= 300 || string4.isEmpty()) {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("Conversation", (Object)("Klipy HTTP error: " + n2), new Object[0]);
                return ICOIIRIRRICCHHCCHRIHCHIROCOOHO.IICIIIIRRRRCHCRRIHIORIRIOIIOHR();
            }
            HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI = COIRICIRIIORIRCORHOHICHOHHHRHO.HHRIOCCICHIOHOHCRRCIOOCCHCOICI.fromJson(string4, HRIIORRRCCIIHRRIOHOHHIHROCIOHI.class);
            if (hRIIORRRCCIIHRRIOHOHHIHROCIOHI == null || !hRIIORRRCCIIHRRIOHOHHIHROCIOHI.result() || hRIIORRRCCIIHRRIOHOHHIHROCIOHI.OCRRIIRIRCIRRCROHOCRIIRCROHRCH() == null) {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("Conversation", (Object)"Klipy API returned unsuccessful result", new Object[0]);
                return ICOIIRIRRICCHHCCHRIHCHIROCOOHO.IICIIIIRRRRCHCRRIHIORIRIOIIOHR();
            }
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = hRIIORRRCCIIHRRIOHOHHIHROCIOHI.OCRRIIRIRCIRRCROHOCRIIRCROHRCH();
            CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC[] cIOIIIIRCOOIHOIRHHHHIIIIIOIIHCArray = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IHICORROCHHORCROCRIHRRHIICCCOO();
            if (cIOIIIIRCOOIHOIRHHHHIIIIIOIIHCArray == null) {
                return ICOIIRIRRICCHHCCHRIHCHIROCOOHO.IICIIIIRRRRCHCRRIHIORIRIOIIOHR();
            }
            ArrayList<OOOIOHCCCRHHIIRHHIORRIOIRORICO> arrayList = new ArrayList<OOOIOHCCCRHHIIRHHIORRIOIRORICO>();
            for (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC : cIOIIIIRCOOIHOIRHHHHIIIIIOIIHCArray) {
                String string5;
                if (cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC == null || (string5 = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.IHRRIHORRHOCOIOROOCIHROHHCOIRH(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RHRIRCIROIORCCIOCHCRHCHHHICOHO())) == null || string5.isBlank()) continue;
                String string6 = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CCOOICIHHCOHROIHOOIOHOHRCOCRCI(), false);
                String string7 = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CCOOICIHHCOHROIHOOIOHOHRCOCRCI(), true);
                if (string6 == null || string7 == null) continue;
                String string8 = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCICCRIHCCOIIIRCRRRRCIHCHHHICO() == null ? "" : cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCICCRIHCCOIIIRCRRRRCIHCHHHICO();
                String string9 = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.title() == null ? "" : cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.title();
                arrayList.add(new OOOIOHCCCRHHIIRHHIORRIOIRORICO(string5, string8, string9, string6, string7));
            }
            return new CRIHCRIRROOHHOHCCHOCIICHHIRRHR(arrayList.toArray(new OOOIOHCCCRHHIIRHHIORRIOIRORICO[0]), cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.hasNext());
        }
        catch (Exception exception) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("Conversation", (Object)"Klipy request failed", exception);
            return ICOIIRIRRICCHHCCHRIHCHIROCOOHO.IICIIIIRRRRCHCRRIHIORIRIOIIOHR();
        }
    }

    private static CRIHCRIRROOHHOHCCHOCIICHHIRRHR IICIIIIRRRRCHCRRIHIORIRIOIIOHR() {
        return new CRIHCRIRROOHHOHCCHOCIICHHIRRHR(new OOOIOHCCCRHHIIRHHIORRIOIRORICO[0], false);
    }

    @Nullable
    private static String IHRRIHORRHOCOIOROOCIHROHHCOIRH(@Nullable JsonElement jsonElement) {
        if (jsonElement == null || jsonElement.isJsonNull() || !jsonElement.isJsonPrimitive()) {
            return null;
        }
        return jsonElement.getAsJsonPrimitive().isNumber() ? jsonElement.getAsNumber().toString() : jsonElement.getAsString();
    }

    @Nullable
    private static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(@Nullable OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, boolean bl) {
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO == null) {
            return null;
        }
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC2 = cRRRHIIOROHIIOHRHHHRHOHIHCROHC = bl ? oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HCOIICRCROCCOHOOCRIRHIHCCCRIHH() : oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIRHHCOHHCRCORHIOROOIRHRCIHIOO();
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC == null || cRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHHIHRICOOIRIHORCIHOIHCICOICOH() == null) {
            return null;
        }
        return cRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHHIHRICOOIRIHORCIHOIHCICOICOH().url();
    }

    private static String ICOIIRIRRICCHHCCHRIHCHIROCOOHO(@Nullable InputStream inputStream) {
        if (inputStream == null) {
            return "";
        }
        StringBuilder stringBuilder = new StringBuilder();
        try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));){
            String string;
            while ((string = bufferedReader.readLine()) != null) {
                stringBuilder.append(string);
            }
        }
        return stringBuilder.toString();
    }

    @Generated
    private ICOIIRIRRICCHHCCHRIHCHIROCOOHO() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static final class CRIHCRIRROOHHOHCCHOCIICHHIRRHR
    extends Record {
        @SerializedName(value="gifs")
        private final OOOIOHCCCRHHIIRHHIORRIOIRORICO[] ROHICCRRICHRHOHHOCORIHIHCHHHRO;
        @SerializedName(value="hasMore")
        private final boolean COHRIIOHCOORRROHHRHHCRCRCOHOIH;

        public CRIHCRIRROOHHOHCCHOCIICHHIRRHR(OOOIOHCCCRHHIIRHHIORRIOIRORICO[] oOOIOHCCCRHHIIRHHIORRIOIRORICOArray, boolean bl) {
            super();
            this.ROHICCRRICHRHOHHOCORIHIHCHHHRO = oOOIOHCCCRHHIIRHHIORRIOIRORICOArray;
            this.COHRIIOHCOORRROHHRHHCRCRCOHOIH = bl;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CRIHCRIRROOHHOHCCHOCIICHHIRRHR.class, "gifs;hasMore", "ROHICCRRICHRHOHHOCORIHIHCHHHRO", "COHRIIOHCOORRROHHRHHCRCRCOHOIH"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CRIHCRIRROOHHOHCCHOCIICHHIRRHR.class, "gifs;hasMore", "ROHICCRRICHRHOHHOCORIHIHCHHHRO", "COHRIIOHCOORRROHHRHHCRCRCOHOIH"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CRIHCRIRROOHHOHCCHOCIICHHIRRHR.class, "gifs;hasMore", "ROHICCRRICHRHOHHOCORIHIHCHHHRO", "COHRIIOHCOORRROHHRHHCRCRCOHOIH"}, this, object);
        }

        @SerializedName(value="gifs")
        public OOOIOHCCCRHHIIRHHIORRIOIRORICO[] OORCRORHCRIOIHRHHCHIRRCICOCOHC() {
            return this.ROHICCRRICHRHOHHOCORIHIHCHHHRO;
        }

        @SerializedName(value="hasMore")
        public boolean hasMore() {
            return this.COHRIIOHCOORRROHHRHHCRCRCOHOIH;
        }
    }

    private static final class HRIIORRRCCIIHRRIOHOHHIHROCIOHI
    extends Record {
        @SerializedName(value="result")
        private final boolean result;
        @SerializedName(value="data")
        private final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IHHIHCHRCOHIOCIOHOOHRHHHIOICIH;

        private HRIIORRRCCIIHRRIOHOHHIHROCIOHI(boolean bl, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
            super();
            this.result = bl;
            this.IHHIHCHRCOHIOCIOHOOHRHHHIOICIH = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{HRIIORRRCCIIHRRIOHOHHIHROCIOHI.class, "result;data", "result", "IHHIHCHRCOHIOCIOHOOHRHHHIOICIH"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{HRIIORRRCCIIHRRIOHOHHIHROCIOHI.class, "result;data", "result", "IHHIHCHRCOHIOCIOHOOHRHHHIOICIH"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{HRIIORRRCCIIHRRIOHOHHIHROCIOHI.class, "result;data", "result", "IHHIHCHRCOHIOCIOHOOHRHHHIOICIH"}, this, object);
        }

        @SerializedName(value="result")
        public boolean result() {
            return this.result;
        }

        @SerializedName(value="data")
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OCRRIIRIRCIRRCROHOCRIIRCROHRCH() {
            return this.IHHIHCHRCOHIOCIOHOOHRHHHIOICIH;
        }
    }

    private static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends Record {
        @SerializedName(value="data")
        private final CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC[] IOHHOHCHROHRHRROIRRIOROIHHIHRC;
        @SerializedName(value="has_next")
        private final boolean hasNext;

        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC[] cIOIIIIRCOOIHOIRHHHHIIIIIOIIHCArray, boolean bl) {
            super();
            this.IOHHOHCHROHRHRROIRRIOROIHHIHRC = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHCArray;
            this.hasNext = bl;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "data;hasNext", "IOHHOHCHROHRHRROIRRIOROIHHIHRC", "hasNext"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "data;hasNext", "IOHHOHCHROHRHRROIRRIOROIHHIHRC", "hasNext"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "data;hasNext", "IOHHOHCHROHRHRROIRRIOROIHHIHRC", "hasNext"}, this, object);
        }

        @SerializedName(value="data")
        public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC[] IHICORROCHHORCROCRIHRRHIICCCOO() {
            return this.IOHHOHCHROHRHRROIRRIOROIHHIHRC;
        }

        @SerializedName(value="has_next")
        public boolean hasNext() {
            return this.hasNext;
        }
    }

    private static final class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
    extends Record {
        @SerializedName(value="id")
        private final JsonElement RHCHCHHHHHOIHCOHHHIOOHOICHHCCC;
        @SerializedName(value="slug")
        private final String RCRRHCRCOHIIOHOHOCHRCOICHCCCOO;
        @SerializedName(value="title")
        private final String CRHIICIHHRCRHRRRORIIRCCRIOIOHH;
        @SerializedName(value="file")
        private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO ORHICHIOCICOIHHICCOCIHCHIIRRRO;

        private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(JsonElement jsonElement, String string, String string2, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
            super();
            this.RHCHCHHHHHOIHCOHHHIOOHOICHHCCC = jsonElement;
            this.RCRRHCRCOHIIOHOHOCHRCOICHCCCOO = string;
            this.CRHIICIHHRCRHRRRORIIRCCRIOIOHH = string2;
            this.ORHICHIOCICOIHHICCOCIHCHIIRRRO = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class, "id;slug;title;file", "RHCHCHHHHHOIHCOHHHIOOHOICHHCCC", "RCRRHCRCOHIIOHOHOCHRCOICHCCCOO", "CRHIICIHHRCRHRRRORIIRCCRIOIOHH", "ORHICHIOCICOIHHICCOCIHCHIIRRRO"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class, "id;slug;title;file", "RHCHCHHHHHOIHCOHHHIOOHOICHHCCC", "RCRRHCRCOHIIOHOHOCHRCOICHCCCOO", "CRHIICIHHRCRHRRRORIIRCCRIOIOHH", "ORHICHIOCICOIHHICCOCIHCHIIRRRO"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class, "id;slug;title;file", "RHCHCHHHHHOIHCOHHHIOOHOICHHCCC", "RCRRHCRCOHIIOHOHOCHRCOICHCCCOO", "CRHIICIHHRCRHRRRORIIRCCRIOIOHH", "ORHICHIOCICOIHHICCOCIHCHIIRRRO"}, this, object);
        }

        @SerializedName(value="id")
        public JsonElement RHRIRCIROIORCCIOCHCRHCHHHICOHO() {
            return this.RHCHCHHHHHOIHCOHHHIOOHOICHHCCC;
        }

        @SerializedName(value="slug")
        public String HCICCRIHCCOIIIRCRRRRCIHCHHHICO() {
            return this.RCRRHCRCOHIIOHOHOCHRCOICHCCCOO;
        }

        @SerializedName(value="title")
        public String title() {
            return this.CRHIICIHHRCRHRRRORIIRCCRIOIOHH;
        }

        @SerializedName(value="file")
        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CCOOICIHHCOHROIHOOIOHOHRCOCRCI() {
            return this.ORHICHIOCICOIHHICCOCIHCHIIRRRO;
        }
    }

    private static final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    extends Record {
        @SerializedName(value="md")
        private final CRRRHIIOROHIIOHRHHHRHOHIHCROHC RCCORRIHCRHRCHIHROCRRRCICCIHII;
        @SerializedName(value="sm")
        private final CRRRHIIOROHIIOHRHHHRHOHIHCROHC ICIROOCHCRCIROIHOOIHRRCHHCOIRI;

        private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC, CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC2) {
            super();
            this.RCCORRIHCRHRCHIHROCRRRCICCIHII = cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
            this.ICIROOCHCRCIROIHOOIHRRCHHCOIRI = cRRRHIIOROHIIOHRHHHRHOHIHCROHC2;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "md;sm", "RCCORRIHCRHRCHIHROCRRRCICCIHII", "ICIROOCHCRCIROIHOOIHRRCHHCOIRI"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "md;sm", "RCCORRIHCRHRCHIHROCRRRCICCIHII", "ICIROOCHCRCIROIHOOIHRRCHHCOIRI"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "md;sm", "RCCORRIHCRHRCHIHROCRRRCICCIHII", "ICIROOCHCRCIROIHOOIHRRCHHCOIRI"}, this, object);
        }

        @SerializedName(value="md")
        public CRRRHIIOROHIIOHRHHHRHOHIHCROHC CIRHHCOHHCRCORHIOROOIRHRCIHIOO() {
            return this.RCCORRIHCRHRCHIHROCRRRCICCIHII;
        }

        @SerializedName(value="sm")
        public CRRRHIIOROHIIOHRHHHRHOHIHCROHC HCOIICRCROCCOHOOCRIRHIHCCCRIHH() {
            return this.ICIROOCHCRCIROIHOOIHRRCHHCOIRI;
        }
    }

    public static final class OOOIOHCCCRHHIIRHHIORRIOIRORICO
    extends Record {
        @SerializedName(value="id")
        private final String HCCHHHROHCIIHOOHHOIIIIOIRCCORC;
        @SerializedName(value="slug")
        private final String RROOCCOIRRHOIIIHROHHRIRIIIOIIH;
        @SerializedName(value="title")
        private final String CIRRHOICRHRHRCORIOOCIIRORRRIOI;
        @SerializedName(value="url")
        private final String RHORHOCCOIOHCCIRCIIOHICROHRHOI;
        @SerializedName(value="previewUrl")
        private final String CHROHRRCRCIHIHOOHIIRIRHHCCRORR;

        public OOOIOHCCCRHHIIRHHIORRIOIRORICO(String string, String string2, String string3, String string4, String string5) {
            super();
            this.HCCHHHROHCIIHOOHHOIIIIOIRCCORC = string;
            this.RROOCCOIRRHOIIIHROHHRIRIIIOIIH = string2;
            this.CIRRHOICRHRHRCORIOOCIIRORRRIOI = string3;
            this.RHORHOCCOIOHCCIRCIIOHICROHRHOI = string4;
            this.CHROHRRCRCIHIHOOHIIRIRHHCCRORR = string5;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{OOOIOHCCCRHHIIRHHIORRIOIRORICO.class, "id;slug;title;url;previewUrl", "HCCHHHROHCIIHOOHHOIIIIOIRCCORC", "RROOCCOIRRHOIIIHROHHRIRIIIOIIH", "CIRRHOICRHRHRCORIOOCIIRORRRIOI", "RHORHOCCOIOHCCIRCIIOHICROHRHOI", "CHROHRRCRCIHIHOOHIIRIRHHCCRORR"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{OOOIOHCCCRHHIIRHHIORRIOIRORICO.class, "id;slug;title;url;previewUrl", "HCCHHHROHCIIHOOHHOIIIIOIRCCORC", "RROOCCOIRRHOIIIHROHHRIRIIIOIIH", "CIRRHOICRHRHRCORIOOCIIRORRRIOI", "RHORHOCCOIOHCCIRCIIOHICROHRHOI", "CHROHRRCRCIHIHOOHIIRIRHHCCRORR"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{OOOIOHCCCRHHIIRHHIORRIOIRORICO.class, "id;slug;title;url;previewUrl", "HCCHHHROHCIIHOOHHOIIIIOIRCCORC", "RROOCCOIRRHOIIIHROHHRIRIIIOIIH", "CIRRHOICRHRHRCORIOOCIIRORRRIOI", "RHORHOCCOIOHCCIRCIIOHICROHRHOI", "CHROHRRCRCIHIHOOHIIRIRHHCCRORR"}, this, object);
        }

        @SerializedName(value="id")
        public String id() {
            return this.HCCHHHROHCIIHOOHHOIIIIOIRCCORC;
        }

        @SerializedName(value="slug")
        public String HCICCRIHCCOIIIRCRRRRCIHCHHHICO() {
            return this.RROOCCOIRRHOIIIHROHHRIRIIIOIIH;
        }

        @SerializedName(value="title")
        public String title() {
            return this.CIRRHOICRHRHRCORIOOCIIRORRRIOI;
        }

        @SerializedName(value="url")
        public String url() {
            return this.RHORHOCCOIOHCCIRCIIOHICROHRHOI;
        }

        @SerializedName(value="previewUrl")
        public String OIHIORRCRIOCIRICHCOORCIIRRHRRO() {
            return this.CHROHRRCRCIHIHOOHIIRIRHHCCRORR;
        }
    }

    private static final class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
    extends Record {
        @SerializedName(value="gif")
        private final ICOIIRIRRICCHHCCHRIHCHIROCOOHO HRIHRIOCOCCCCRRRCCOHIHOIHCCOIR;

        private CRRRHIIOROHIIOHRHHHRHOHIHCROHC(ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO) {
            super();
            this.HRIHRIOCOCCCCRRRCCOHIHOIHCCOIR = iCOIIRIRRICCHHCCHRIHCHIROCOOHO;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "gif", "HRIHRIOCOCCCCRRRCCOHIHOIHCCOIR"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "gif", "HRIHRIOCOCCCCRRRCCOHIHOIHCCOIR"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "gif", "HRIHRIOCOCCCCRRRCCOHIHOIHCCOIR"}, this, object);
        }

        @SerializedName(value="gif")
        public ICOIIRIRRICCHHCCHRIHCHIROCOOHO RHHIHRICOOIRIHORCIHOIHCICOICOH() {
            return this.HRIHRIOCOCCCCRRRCCOHIHOIHCCOIR;
        }
    }

    private static final class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
    extends Record {
        @SerializedName(value="url")
        private final String OCCRORRORHHHHHIRCIRHCROOHRRIHC;

        private ICOIIRIRRICCHHCCHRIHCHIROCOOHO(String string) {
            super();
            this.OCCRORRORHHHHHIRCIRHCROOHRRIHC = string;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class, "url", "OCCRORRORHHHHHIRCIRHCROOHRRIHC"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class, "url", "OCCRORRORHHHHHIRCIRHCROOHRRIHC"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class, "url", "OCCRORRORHHHHHIRCIRHCROOHRRIHC"}, this, object);
        }

        @SerializedName(value="url")
        public String url() {
            return this.OCCRORRORHHHHHIRCIRHCROOHRRIHC;
        }
    }
}

