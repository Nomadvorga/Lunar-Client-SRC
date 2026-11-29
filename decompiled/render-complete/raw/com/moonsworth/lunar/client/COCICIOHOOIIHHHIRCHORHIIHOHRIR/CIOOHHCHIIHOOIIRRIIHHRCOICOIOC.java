/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.COCICIOHOOIIHHHIRCHORHIIHOHRIR;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.lunarclient.gameipc.browser.v1.OpenUrlRequest;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import com.moonsworth.lunar.client.OIHIOOCCCHCCROOIHIRCOIIRRRHRCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.util.CCCIIRCCRROOHRROOHRICOCRRIIHOO;
import com.moonsworth.lunar.client.util.CCIHRCIHIIRIRCCRORROORHRRRICCC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BiConsumer;
import java.util.regex.Pattern;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private final AtomicBoolean HRRRROHCOHRHICICIIOIOICOCCRCOI = new AtomicBoolean(false);
    private Set<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> HHIRIIOOICCCROIORIHOOHRHRIIHIO;
    private Set<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> HCOHHRHHIHIROCHRCCHRRROICORCHI;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
        try {
            this.OCRIIRRRICHIHCHHICIIOIHIORRCOR();
        }
        catch (Exception exception) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.error("Unexpected error while fetching malicious data!", exception);
        }
    }

    private void OCRIIRRRICHIHCHHICIIOIHIORRCOR() {
        HttpRequest httpRequest = HttpRequest.newBuilder().uri(URI.create(CCIHRCIHIIRIRCCRORROORHRRRICCC.HIICICROHRCCOCCIHOHRCCIHCCHHII() + "/game/safety")).header("X-Installation-Id", CCCIIRCCRROOHRROOHRICOCRRIIHOO.CRRCRRHCCRIRHCHHHIRCICRHROHHIC).header("X-Overwolf-Muid", CCCIIRCCRROOHRROOHRICOCRRIIHOO.CCCIIHHCHCHHORHRHIOCHRIOORIIRI).GET().build();
        HttpClient.newHttpClient().sendAsync(httpRequest, HttpResponse.BodyHandlers.ofString()).thenAccept(httpResponse -> {
            JsonElement jsonElement;
            try {
                jsonElement = JsonParser.parseString((String)httpResponse.body());
            }
            catch (Exception exception) {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.error("Invalid JSON received for malicious data: " + (String)httpResponse.body(), exception);
                return;
            }
            if (!jsonElement.isJsonObject()) {
                return;
            }
            JsonObject jsonObject = jsonElement.getAsJsonObject();
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, "maliciousServers", (String string, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) -> hashSet.add(new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((String)string, (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)((Object)((Object)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC)))));
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, "maliciousUrls", (String string, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) -> {
                try {
                    hashSet2.add(new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Pattern.compile(string), (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)((Object)((Object)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC))));
                }
                catch (Exception exception) {
                    com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.error(String.format("Invalid regex '%s' in maliciousUrls list", string), exception);
                }
            });
            this.HHIRIIOOICCCROIORIHOOHRHRIIHIO = Set.copyOf(hashSet);
            this.HCOHHRHHIHIROCHRCCHRRROICORCHI = Set.copyOf(hashSet2);
            this.HRRRROHCOHRHICICIIOIOICOCCRCOI.set(true);
        });
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, String string, BiConsumer<String, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> biConsumer) {
        if (!jsonObject.has(string) || !jsonObject.get(string).isJsonArray()) {
            return;
        }
        for (JsonElement jsonElement : jsonObject.getAsJsonArray(string)) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
            JsonObject jsonObject2;
            if (!jsonElement.isJsonObject() || !(jsonObject2 = jsonElement.getAsJsonObject()).has("pattern") || !jsonObject2.get("pattern").isJsonPrimitive() || !jsonObject2.has("behaviour") || !jsonObject2.get("behaviour").isJsonArray()) continue;
            String string2 = jsonObject2.get("pattern").getAsString();
            String string3 = jsonObject2.getAsJsonArray("behaviour").get(0).getAsString();
            try {
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.valueOf(string3);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.warn(String.format("Invalid behaviour '%s' for pattern '%s'", string3, string2), illegalArgumentException);
                continue;
            }
            biConsumer.accept(string2, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        }
    }

    public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HRRIHIOIRHRCOCIHRHIRIHRROCOOHI hRRIHIOIRHRCOCIHRHIRIHRROCOOHI, URI uRI) {
        ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII();
        String string = uRI.toString();
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uRI, () -> {
            if (iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$getGameSettings().bridge$isChatPromptLinks()) {
                iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$displayScreen(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(hRRIHIOIRHRCOCIHRHIRIHRROCOOHI, string, uRI, false));
            } else {
                OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(string, OpenUrlRequest.Initiator.INITIATOR_UNSPECIFIED);
                iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$displayScreen(hRRIHIOIRHRCOCIHRHIRIHRROCOOHI);
            }
        }, () -> iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$displayScreen(hRRIHIOIRHRCOCIHRHIRIHRROCOOHI));
    }

    public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(URI uRI, Runnable runnable, Runnable runnable2) {
        String string = uRI.toString();
        if (!this.HRRRROHCOHRHICICIIOIOICOCCRCOI.get()) {
            return false;
        }
        Optional<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> optional = this.HCOHHRHHIHIROCHRCCHRRROICORCHI.stream().filter(cRRRHIIOROHIIOHRHHHRHOHIHCROHC -> cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HORIHOIHOICIOOHRCICRORIOICIIHO().matcher(string).find()).findFirst();
        if (optional.isEmpty()) {
            return false;
        }
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC2 = optional.get();
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = cRRRHIIOROHIIOHRHHHRHOHIHCROHC2.RCOIOOHOROOORIRRHRCIIRHRCOCRHO();
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.PROMPT && !OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RCORCIHOIIRIHOIROIOCCCCHHOCHHC().IHHRIHHRIROIICHHCHHRHRHCRRICIR().IOIOIOHHOOCRIORHCOOCRCIOOHHORO().contains(string)) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(string), "safety.maliciousUrl.prompt", runnable, runnable2);
            return true;
        }
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.BLOCK) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("safety.maliciousUrl.block", runnable2);
            return true;
        }
        return false;
    }

    public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, Runnable runnable, Runnable runnable2) {
        if (!this.HRRRROHCOHRHICICIIOIOICOCCRCOI.get()) {
            return false;
        }
        Optional<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> optional = this.HHIRIIOOICCCROIORIHOOHRHRIIHIO.stream().filter(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO -> com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IHIOHCHHRIORORHICRRIOCROHRIRIO(), string)).findFirst();
        if (optional.isEmpty()) {
            return false;
        }
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 = optional.get();
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.RCOIOOHOROOORIRRHRCIIRHRCOCRHO();
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.PROMPT && !OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RCORCIHOIIRIHOIROIOCCCCHHOCHHC().IHHRIHHRIROIICHHCHHRHRHCRRICIR().CHHHCORIOORCOROCOHRHCICOOHHRHC().contains(string)) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(new com.moonsworth.lunar.client.OIHIOOCCCHCCROOIHIRCOIIRRRHRCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(string), "safety.maliciousServer.prompt", runnable, runnable2);
            return true;
        }
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.BLOCK) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("safety.maliciousServer.block", runnable2);
            return true;
        }
        return false;
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.OIHIOOCCCHCCROOIHIRCOIIRRRHRCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, String string, Runnable runnable, Runnable runnable2) {
        CRHICOOOCRHRIIHHOHHCRHICHIHROC cRHICOOOCRHRIIHHOHHCRHICHIHROC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().OIHIOICCCIHOCIHIHHIIOIHICIICCI();
        com.moonsworth.lunar.client.OIHIOOCCCHCCROOIHIRCOIIRRRHRCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IHOCOCHHOCOORCIIIRHICOCRHHRICH();
        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$displayScreen(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, "header", new Object[0]), cRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, "warning", new Object[0]), cRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, "confirmButton", new Object[0]), cRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, "denyButton", new Object[0]), () -> {
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.HIICROIROICIROOOHICIIIHRCHICHO();
            runnable.run();
        }, () -> {
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.HIICROIROICIROOOHICIIIHRCHICHO();
            runnable2.run();
        }));
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, Runnable runnable) {
        CRHICOOOCRHRIIHHOHHCRHICHIHROC cRHICOOOCRHRIIHHOHHCRHICHIHROC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().OIHIOICCCIHOCIHIHHIIOIHICIICCI();
        com.moonsworth.lunar.client.OIHIOOCCCHCCROOIHIRCOIIRRRHRCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IHOCOCHHOCOORCIIIRHICOCRHHRICH();
        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(new com.moonsworth.lunar.client.OIHIOOCCCHCCROOIHIRCOIIRRRHRCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC());
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$displayScreen(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(() -> {
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HIICROIROICIROOOHICIIIHRCHICHO();
            runnable.run();
        }, cRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, "header", new Object[0]), cRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, "warning", new Object[0])));
    }

    protected static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        PROMPT,
        BLOCK;


        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        }

        static {
        }
    }

    protected static final class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
    extends Record {
        private final Pattern HRCHICOROIRIOOCOHHRCICRICIRRRR;
        private final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RCOCCIIOROHCHRRCRCIHOHOHRHRCRC;

        protected CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Pattern pattern, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
            super();
            this.HRCHICOROIRIOOCOHHRCICRICIRRRR = pattern;
            this.RCOCCIIOROHCHRRCRCIHOHOHRHRCRC = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "pattern;behaviour", "HRCHICOROIRIOOCOHHRCICRICIRRRR", "RCOCCIIOROHCHRRCRCIHOHOHRHRCRC"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "pattern;behaviour", "HRCHICOROIRIOOCOHHRCICRICIRRRR", "RCOCCIIOROHCHRRCRCIHOHOHRHRCRC"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "pattern;behaviour", "HRCHICOROIRIOOCOHHRCICRICIRRRR", "RCOCCIIOROHCHRRCRCIHOHOHRHRCRC"}, this, object);
        }

        public Pattern HORIHOIHOICIOOHRCICRORIOICIIHO() {
            return this.HRCHICOROIRIOOCOHHRCICRICIRRRR;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RCOIOOHOROOORIRRHRCIIRHRCOCRHO() {
            return this.RCOCCIIOROHCHRRCRCIHOHOHRHRCRC;
        }
    }

    protected static final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    extends Record {
        private final String IICCIHCHHOORRHORRRRIHIRHCCCROI;
        private final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIHIRCHORCRCIRCHCIIRIRCIICHHIO;

        protected OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
            super();
            this.IICCIHCHHOORRHORRRRIHIRHCCCROI = string;
            this.CIHIRCHORCRCIRCHCIIRIRCIICHHIO = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "ip;behaviour", "IICCIHCHHOORRHORRRRIHIRHCCCROI", "CIHIRCHORCRCIRCHCIIRIRCIICHHIO"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "ip;behaviour", "IICCIHCHHOORRHORRRRIHIRHCCCROI", "CIHIRCHORCRCIRCHCIIRIRCIICHHIO"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "ip;behaviour", "IICCIHCHHOORRHORRRRIHIRHCCCROI", "CIHIRCHORCRCIRCHCIIRIRCIICHHIO"}, this, object);
        }

        public String IHIOHCHHRIORORHICRRIOCROHRIRIO() {
            return this.IICCIHCHHOORRHORRRRIHIRHCCCROI;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RCOIOOHOROOORIRRHRCIIRHRCOCRHO() {
            return this.CIHIRCHORCRCIRCHCIIRIRCIICHHIO;
        }
    }
}

