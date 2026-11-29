/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.apache.commons.lang3.tuple.Pair
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCOICIHIROCHHIHOICCIIOOIRHOHII;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.net.URI;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import lombok.Generated;
import org.apache.commons.lang3.tuple.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    @Nullable
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IOOIRIRICCIHRCHRIRIROHIRHICROH(UUID var1);

    public List<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> CRCOOOORHOOHHHOICOHHOHCIOCOCRC();

    public String CCORORCIRCRHIORCIHOHICCRORHCRC();

    @NotNull
    public List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HICCRIOIROCHHOHOIROCICIIIHOROI();

    public void clearCache();

    public void RCOCIHIHRHOHCCHCHOICHHOOIOCOHI();

    default public Optional<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> RHHHCRCRIORHIIIIRCRIRHCIIOORHI(String string) {
        return this.HICCRIOIROCHHOHOIROCICIIIHOROI().stream().filter(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IRIOOCICRRHCRCCORHIROHCOORICCR.equalsIgnoreCase(string)).findFirst();
    }

    default public CompletableFuture<Optional<JsonElement>> COCIOCRRHIIRIROIHICIROOIIHCHIR(String string, boolean bl) {
        if (string.endsWith("/")) {
            string = string.substring(0, string.length() - 1);
        }
        String string2 = string;
        HttpRequest.Builder builder = HttpRequest.newBuilder().uri(URI.create(string2)).timeout(Duration.ofSeconds(10L)).header("User-Agent", "LunarClient/" + com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIRHCRIIRHRIROCCOIHHROHHCCCORR);
        Function<HttpResponse, Optional> function = httpResponse -> {
            if (httpResponse == null) {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"httpGet failed: %s (null response)", string2);
                return Optional.empty();
            }
            int n = httpResponse.statusCode();
            if (n != 200) {
                if (n != 404 && n != 400) {
                    com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"httpGet failed: %s (status %s)", string2, n);
                }
                return n == 404 || n == 422 || n == 400 ? Optional.of(new JsonObject()) : Optional.empty();
            }
            try {
                return Optional.of(JsonParser.parseString((String)httpResponse.body()));
            }
            catch (Exception exception) {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(exception, "httpGet json parse failed %s: %s", string2, httpResponse.body());
                return Optional.of(new JsonObject());
            }
        };
        if (bl) {
            return ((CompletableFuture)com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCOICIHIROCHHIHOICCIIOOIRHOHII.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HOIIOORORRHOOICCOCCHHROCRHHRRH.sendAsync(builder.GET().build(), HttpResponse.BodyHandlers.ofString()).thenApply(function)).orTimeout(10L, TimeUnit.SECONDS).exceptionally(throwable -> {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(throwable, "httpGet exception %s", string2);
                return Optional.empty();
            });
        }
        CompletableFuture<Optional<JsonElement>> completableFuture = new CompletableFuture<Optional<JsonElement>>();
        try {
            HttpResponse<String> httpResponse2 = com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCOICIHIROCHHIHOICCIIOOIRHOHII.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HOIIOORORRHOOICCOCCHHROCRHHRRH.send(builder.GET().build(), HttpResponse.BodyHandlers.ofString());
            completableFuture.complete(function.apply(httpResponse2));
        }
        catch (Exception exception) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(exception, "httpGet exception %s", string2);
            completableFuture.complete(Optional.empty());
        }
        return completableFuture;
    }

    public static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends Record {
        final private String IRIOOCICRRHCRCCORHIROHCOORICCR;
        final private String RIIHIOHIIRRRROROIHCORCOIHCROIH;
        @Nullable
        final private String RCIIIROROHHIHRROCRCCHHIICHCRIO;
        final private int IIHIIICIHRHOORHRCIOHRIHCOOOCII;
        static public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HHCRIHORRHIIHIOHHCRCIIROCROCII = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("none", "None", null, 0);

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, String string2, @Nullable String string3, int n) {
            super();
            this.IRIOOCICRRHCRCCORHIROHCOORICCR = string;
            this.RIIHIOHIIRRRROROIHCORCOIHCROIH = string2;
            this.RCIIIROROHHIHRROCRCCHHIICHCRIO = string3;
            this.IIHIIICIHRHOORHRCIOHRIHCOOOCII = n;
        }

        @Override
        public String toString() {
            return this.IRIOOCICRRHCRCCORHIROHCOORICCR;
        }

        @Override
        public boolean equals(Object object) {
            return object == this || object instanceof CIOOHHCHIIHOOIIRRIIHHRCOICOIOC && Objects.equals(((CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)object).IRIOOCICRRHCRCCORHIROHCOORICCR, this.IRIOOCICRRHCRCCORHIROHCOORICCR);
        }

        @Override
        public int hashCode() {
            return Objects.hash(this.IRIOOCICRRHCRCCORHIROHCOORICCR);
        }

        public String apiName() {
            return this.IRIOOCICRRHCRCCORHIROHCOORICCR;
        }

        public String niceName() {
            return this.RIIHIOHIIRRRROROIHCORCOIHCROIH;
        }

        @Nullable
        public String HRHHOROOHCHCIOHRHOHHIHCIOICHHI() {
            return this.RCIIIROROHHIHRROCRCCHHIICHCRIO;
        }

        public int RHICHHHHCCCORCICORHOOHICIIHCCR() {
            return this.IIHIIICIHRHOORHRCIOHRIHCOOOCII;
        }

        static {
        }
    }

    public static final class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
    extends Record {
        final private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IIHCORCIICHCRCRRCCOOCOHOIIOROC;
        final private int RIHOCOIHIIOCOCHIRIORORRHIOCHHH;
        final private int HHRHIHIRHOIRCOHIRCCRROIICIHCRH;
        final private int IOHIIHRIOCOORIHHRHRRHOIHRRCHOC;
        final private int HRIRCHOCRIOCCOOHRHHOCHCCORRRRR;
        final private long CRIIHCOOHCOIHRCOIRHHRRIORRIOCO;
        final private boolean ICRIROOOOOHOCRHRCHHHIHOHHIHOHO;

        public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, int n, int n2, int n3, int n4, long l, boolean bl) {
            super();
            this.IIHCORCIICHCRCRRCCOOCOHOIIOROC = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
            this.RIHOCOIHIIOCOCHIRIORORRHIOCHHH = n;
            this.HHRHIHIRHOIRCOHIRCCRROIICIHCRH = n2;
            this.IOHIIHRIOCOORIHHRHRRHOIHRRCHOC = n3;
            this.HRIRCHOCRIOCCOOHRHHOCHCCORRRRR = n4;
            this.CRIIHCOOHCOIHRCOIRHHRRIORRIOCO = l;
            this.ICRIROOOOOHOCRHRCHHHIHOHHIHOHO = bl;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class, "gameMode;tier;pos;peak_tier;peak_pos;attained;retired", "IIHCORCIICHCRCRRCCOOCOHOIIOROC", "RIHOCOIHIIOCOCHIRIORORRHIOCHHH", "HHRHIHIRHOIRCOHIRCCRROIICIHCRH", "IOHIIHRIOCOORIHHRHRRHOIHRRCHOC", "HRIRCHOCRIOCCOOHRHHOCHCCORRRRR", "CRIIHCOOHCOIHRCOIRHHRRIORRIOCO", "ICRIROOOOOHOCRHRCHHHIHOHHIHOHO"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class, "gameMode;tier;pos;peak_tier;peak_pos;attained;retired", "IIHCORCIICHCRCRRCCOOCOHOIIOROC", "RIHOCOIHIIOCOCHIRIORORRHIOCHHH", "HHRHIHIRHOIRCOHIRCCRROIICIHCRH", "IOHIIHRIOCOORIHHRHRRHOIHRRCHOC", "HRIRCHOCRIOCCOOHRHHOCHCCORRRRR", "CRIIHCOOHCOIHRCOIRHHRRIORRIOCO", "ICRIROOOOOHOCRHRCHHHIHOHHIHOHO"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class, "gameMode;tier;pos;peak_tier;peak_pos;attained;retired", "IIHCORCIICHCRCRRCCOOCOHOIIOROC", "RIHOCOIHIIOCOCHIRIORORRHIOCHHH", "HHRHIHIRHOIRCOHIRCCRROIICIHCRH", "IOHIIHRIOCOORIHHRHRRHOIHRRCHOC", "HRIRCHOCRIOCCOOHRHHOCHCCORRRRR", "CRIIHCOOHCOIHRCOIRHHRRIORRIOCO", "ICRIROOOOOHOCRHRCHHHIHOHHIHOHO"}, this, object);
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IHHIHRRCRRRHHIIROICICHIORRHIRR() {
            return this.IIHCORCIICHCRCRRCCOOCOHOIIOROC;
        }

        public int tier() {
            return this.RIHOCOIHIIOCOCHIRIORORRHIOCHHH;
        }

        public int HHCOOOCHRHRCOIHCCIOCOCHIIOCIHO() {
            return this.HHRHIHIRHOIRCOHIRCCRROIICIHCRH;
        }

        public int HRCRHRCIOCOROICROORRIHCHCCIRRO() {
            return this.IOHIIHRIOCOORIHHRHRRHOIHRRCHOC;
        }

        public int CHOHROHIIHCIRRHIOOCIRCCOICOHOO() {
            return this.HRIRCHOCRIOCCOOHRHHOCHCCORRRRR;
        }

        public long RRCIHCRCOCOHORIIRHIHROIOHOIRHH() {
            return this.CRIIHCOOHCOIHRCOIRHHRRIORRIOCO;
        }

        public boolean OCORIHHRHORHRRORHORCIHOICCRRIC() {
            return this.ICRIROOOOOHOCRHRCHHHIHOHHIHOHO;
        }
    }

    public static final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    extends Record {
        final private Pair<UUID, String> IHHIOHOHHCIOIHHRCHIICOIICHCICI;
        @Nullable
        final private CRRRHIIOROHIIOHRHHHRHOHIHCROHC RICHHRHCIIIHCRCOOCOCIHRHHHICOI;
        final private int HORCCORIOCICICIOHIHOHRCRHRRRHR;
        final private int ICCHIOCCHCIIIICRIRIIOHIIOOIOHC;
        @NotNull
        final private Map<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> RICOOICCICCRHHCORRCOOCIHHOOROO;

        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Pair<UUID, String> pair, @Nullable CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC, int n, int n2, @NotNull Map<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> map) {
            super();
            this.IHHIOHOHHCIOIHHRCHIICOIICHCICI = pair;
            this.RICHHRHCIIIHCRCOOCOCIHRHHHICOI = cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
            this.HORCCORIOCICICIOHIHOHRCRHRRRHR = n;
            this.ICCHIOCCHCIIIICRIRIIOHIIOOIOHC = n2;
            this.RICOOICCICCRHHCORRCOOCIHHOOROO = map;
        }

        public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Pair<UUID, String> pair) {
            return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(pair, null, -1, -1, Collections.emptyMap());
        }

        public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC IHRIHHCIIRIHOORIIRHRCHHROHIIIR() {
            return this.RICOOICCICCRHHCORRCOOCIHHOOROO.values().stream().min(Comparator.comparingInt(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC -> cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RIHOCOIHIIOCOCHIRIORORRHIOCHHH * 2 + cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HHRHIHIRHOIRCOHIRCCRROIICIHCRH)).orElse(null);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "idOrUsername;region;points;overall;rankings", "IHHIOHOHHCIOIHHRCHIICOIICHCICI", "RICHHRHCIIIHCRCOOCOCIHRHHHICOI", "HORCCORIOCICICIOHIHOHRCRHRRRHR", "ICCHIOCCHCIIIICRIRIIOHIIOOIOHC", "RICOOICCICCRHHCORRCOOCIHHOOROO"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "idOrUsername;region;points;overall;rankings", "IHHIOHOHHCIOIHHRCHIICOIICHCICI", "RICHHRHCIIIHCRCOOCOCIHRHHHICOI", "HORCCORIOCICICIOHIHOHRCRHRRRHR", "ICCHIOCCHCIIIICRIRIIOHIIOOIOHC", "RICOOICCICCRHHCORRCOOCIHHOOROO"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "idOrUsername;region;points;overall;rankings", "IHHIOHOHHCIOIHHRCHIICOIICHCICI", "RICHHRHCIIIHCRCOOCOCIHRHHHICOI", "HORCCORIOCICICIOHIHOHRCRHRRRHR", "ICCHIOCCHCIIIICRIRIIOHIIOOIOHC", "RICOOICCICCRHHCORRCOOCIHHOOROO"}, this, object);
        }

        public Pair<UUID, String> IOIOIRRCHHIHOIORRCICRIRHOCCCCO() {
            return this.IHHIOHOHHCIOIHHRCHIICOIICHCICI;
        }

        @Nullable
        public CRRRHIIOROHIIOHRHHHRHOHIHCROHC HIROIOOHROOORRRRHRIOHIROORICIH() {
            return this.RICHHRHCIIIHCRCOOCOCIHRHHHICOI;
        }

        public int RHIIIROORRROHRRCIOIHIRCCRIOIOR() {
            return this.HORCCORIOCICICIOHIHOHRCRHRRRHR;
        }

        public int HHOORRHIOCHRICRROCIHOHIIICOIIH() {
            return this.ICCHIOCCHCIIIICRIRIIOHIIOOIOHC;
        }

        @NotNull
        public Map<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> HCCRIOHHCIIRIRCIHIHHHORCCOCIRC() {
            return this.RICOOICCICCRHHCORRCOOCIHHOOROO;
        }
    }

    public static enum CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
        NA(14244970),
        EU(9040284),
        AS(11501457),
        SA(0x5DCCDC),
        ME(15061894),
        AU(14003584),
        AF(0xBD5BBD);

        final public int color;

        public static CRRRHIIOROHIIOHRHHHRHOHIHCROHC fromString(String string) {
            String[] stringArray = string.split("_");
            if (stringArray.length == 1) {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.valueOf(stringArray[0].substring(0, 2));
            }
            StringBuilder stringBuilder = new StringBuilder();
            for (String string2 : stringArray) {
                stringBuilder.append(string2.charAt(0));
            }
            return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.valueOf(stringBuilder.toString());
        }

        @Generated
        private CRRRHIIOROHIIOHRHHHRHOHIHCROHC(int n2) {
            this.color = n2;
        }

        static {
        }
    }
}

