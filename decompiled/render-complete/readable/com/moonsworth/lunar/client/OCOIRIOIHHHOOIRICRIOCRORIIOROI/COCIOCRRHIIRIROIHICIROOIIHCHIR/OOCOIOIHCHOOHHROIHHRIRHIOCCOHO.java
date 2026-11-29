/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.COCIOCRRHIIRIROIHICIROOIIHCHIR;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.lunarclient.websocket.jam.v1.OwnedJam;
import com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.CCCIIRCCRROOHRROOHRICOCRRIIHOO;
import com.moonsworth.lunar.client.util.CCIHRCIHIIRIRCCRORROORHRRRICCC;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.OCHHHHHRIHRHHOORORCIHOOOIOHIRC;
import java.io.IOException;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import lombok.Generated;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
implements CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC,
HRIIORRRCCIIHRRIOHOHHIHROCIOHI,
OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    final private com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC ICRCOOIRHROCORRCIIIRROHORRIOII = new com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC();
    static final private Map<Integer, com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HRCIIRORCCRIHOIIIRCRIHRHHHIRRI = new HashMap<Integer, com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
    final private Map<UUID, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> CCCRIROCOOIHOIOOCCOORRCRROIIIH = new ConcurrentHashMap<UUID, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
    final private Map<String, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> IOOROCHCICRCRCHHCRHCCHOOHRIICR = new ConcurrentHashMap<String, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
    final private Map<String, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> COOIHOCIROOHHHOIICRICCCIRIHOOR = new ConcurrentHashMap<String, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
    final private long ICIRRIRIRIOOCOCHIIIHICHRRCOORH = 6600000L;
    private List<OwnedJam> HHIRRRICOOHHOOCICIRRICIHIHCRHH = new ArrayList<OwnedJam>();
    final private Logger logger = LogManager.getLogger((String)OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class.getName());

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    private void IROOICRHIOHHCHCHOCCRCROCRRCOHR(Consumer<String> consumer) {
        UUID uUID = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getSession().bridge$getProfile().getId();
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = this.CCCRIROCOOIHOIOOCCOORRCRROIIIH.get(uUID);
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC != null && cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OICRCICRHHOCRRORRHCCCHIIIOCHCO > System.currentTimeMillis()) {
            consumer.accept(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HOCIRIHCRCICCIIHICIIHOCRRORRIH);
            return;
        }
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.IOIHIHRHHRHHIICRCCOHHOCORIRROO().isEmpty()) {
            consumer.accept(null);
            return;
        }
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.IOIHIHRHHRHHIICRCCOHHOCORIRROO().get().OOHHIIRCRCIRRICHICOIRHICIHRHHC().HRIIORRRCCIIHRRIOHOHHIHROCIOHI("GAME_STYNGR_JWT", string -> {
            try {
                this.logger.info("Fetching Styngr JWT...");
                HttpRequest httpRequest = HttpRequest.newBuilder().uri(URI.create(CCIHRCIHIIRIRCCRORROORHRRRICCC.HIICICROHRCCOCCIHOHRCCIHCCHHII() + "/styngr/jwt")).header("Content-Type", "application/json").header("x-installation-id", CCCIIRCCRROOHRROOHRICOCRRIIHOO.CRRCRRHCCRIRHCHHHIRCICRHROHHIC).header("X-Overwolf-Muid", CCCIIRCCRROOHRROOHRICOCRRIIHOO.CCCIIHHCHCHHORHRHIOCHRIOORIIRI).header("Authorization", (String)string).POST(HttpRequest.BodyPublishers.ofString("{\"platform\": \"GAME\"}")).build();
                HttpResponse<String> httpResponse = HttpClient.newHttpClient().send(httpRequest, HttpResponse.BodyHandlers.ofString());
                JsonObject jsonObject = JsonParser.parseString(httpResponse.body()).getAsJsonObject();
                String string2 = jsonObject.get("styngrJwt").getAsString();
                this.CCCRIROCOOIHOIOOCCOORRCRROIIIH.put(uUID, new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string2, System.currentTimeMillis() + 6600000L));
                consumer.accept(string2);
            }
            catch (Exception exception) {
                this.logger.info("An error occurred while attempting to get a Styngr JWT: " + exception.getMessage());
                exception.printStackTrace();
            }
        });
    }

    private void OOOIOHCCCRHHIIRHHIORRIOIRORICO(String string, Consumer<String> consumer) {
        if (string == null) {
            consumer.accept(null);
            return;
        }
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = this.IOOROCHCICRCRCHHCRHCCHOOHRIICR.get(string);
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC != null && cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OICRCICRHHOCRRORRHCCCHIIIOCHCO > System.currentTimeMillis()) {
            consumer.accept(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HOCIRIHCRCICCIIHICIIHOCRRORRIH);
            return;
        }
        try {
            this.logger.info("Fetching Styngr store token...");
            HttpRequest httpRequest = HttpRequest.newBuilder().uri(URI.create(CCIHRCIHIIRIRCCRORROORHRRRICCC.RRCROHCRICIRCRHHIOOOIHOCOIIHIH() + "/v2/sdk/tokens/sdkuser")).header("Content-Type", "application/json").header("Authorization", "Bearer " + string).POST(HttpRequest.BodyPublishers.noBody()).build();
            HttpResponse<String> httpResponse = HttpClient.newHttpClient().send(httpRequest, HttpResponse.BodyHandlers.ofString());
            JsonObject jsonObject = JsonParser.parseString(httpResponse.body()).getAsJsonObject();
            String string2 = jsonObject.get("accessToken").getAsString();
            this.IOOROCHCICRCRCHHCRHCCHOOHRIICR.put(string, new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string2, System.currentTimeMillis() + 6600000L));
            consumer.accept(string2);
        }
        catch (Exception exception) {
            this.logger.info("An error occurred while attempting to get a Styngr Store Token: " + exception.getMessage());
            exception.printStackTrace();
        }
    }

    public void CRIHCRIRROOHHOHCCHOCIICHHIRRHR(String string, Consumer<String> consumer) {
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = this.COOIHOCIROOHHHOIICRICCCIRIHOOR.get(string);
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC != null && cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OICRCICRHHOCRRORRHCCCHIIIOCHCO > System.currentTimeMillis()) {
            consumer.accept(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HOCIRIHCRCICCIIHICIIHOCRRORRIH);
            return;
        }
        new Thread(() -> this.IROOICRHIOHHCHCHOCCRCROCRRCOHR(string3 -> this.OOOIOHCCCRHHIIRHHIORRIOIRORICO((String)string3, string2 -> {
            try {
                this.logger.info("Fetching styng url for styng_id: " + string);
                HttpRequest httpRequest = HttpRequest.newBuilder().uri(URI.create(CCIHRCIHIIRIRCCRORROORHRRRICCC.RRCROHCRICIRCRHHIOOOIHOCOIIHIH() + "/v1/sdk/styngs/" + string + "/play")).header("Content-Type", "application/json").header("Authorization", "Bearer " + string2).POST(HttpRequest.BodyPublishers.noBody()).build();
                HttpResponse<String> httpResponse = HttpClient.newHttpClient().send(httpRequest, HttpResponse.BodyHandlers.ofString());
                JsonObject jsonObject = JsonParser.parseString(httpResponse.body()).getAsJsonObject();
                String string3 = jsonObject.get("url").getAsString();
                long l = Instant.parse(jsonObject.get("expiresAt").getAsString()).toEpochMilli();
                long l2 = l - System.currentTimeMillis();
                CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string3, (long)((double)System.currentTimeMillis() + (double)l2 * 0.9));
                this.COOIHOCIROOHHHOIICRICCCIRIHOOR.put(string, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
                consumer.accept(string3);
            }
            catch (Exception exception) {
                this.logger.info("An error occurred while attempting to get styng url: " + exception.getMessage());
                exception.printStackTrace();
                consumer.accept("");
            }
        }))).start();
    }

    @Override
    public void init() {
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CHICOCHHHIRRCIRCCRIIHRHRROICOH().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> {
            this.CCCRIROCOOIHOIOOCCOORRCRROIIIH.clear();
            this.IOOROCHCICRCRCHHCRHCCHOOHRIICR.clear();
            this.ICRCOOIRHROCORRCIIIRROHORRIOII.clear();
        });
        this.IIRCCICOHCIRIOHRIICHHOOCHORIHI();
    }

    @Override
    public void close() {
    }

    private void OOOIOHCCCRHHIIRHHIORRIOIRORICO(JsonArray jsonArray) {
        for (com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : COIRICIRIIORIRCORHOHICHOHHHRHO.HHRIOCCICHIOHOHCRRCIOOCCHCOICI.fromJson((JsonElement)jsonArray, com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[].class)) {
            HRCIIRORCCRIHOIIIRCRIHRHHHIRRI.put(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getId(), cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        }
    }

    @Override
    public void load(JsonObject jsonObject) {
        this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(jsonObject.getAsJsonArray("jams"));
        this.HHRCIRORROORRCRIICRRHCROCOHOOH();
    }

    @Override
    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject jsonObject) {
        jsonObject.add("jams", COIRICIRIIORIRCORHOHICHOHHHRHO.HHRIOCCICHIOHOHCRRCIOOCCHCOICI.toJsonTree(HRCIIRORCCRIHOIIIRCRIHRHHHIRRI.values()));
    }

    @Override
    public String CHHCIHCHCHIIHOCICIICHHCRCOOOOI() {
        return "jams.json";
    }

    public void IIRCCICOHCIRIOHRIICHHOOCHORIHI() {
        try {
            HttpRequest httpRequest = HttpRequest.newBuilder().uri(URI.create(CCIHRCIHIIRIRCCRORROORHRRRICCC.HIICICROHRCCOCCIHOHRCCIHCCHHII() + "/styngr/jams")).header("X-Installation-Id", CCCIIRCCRROOHRROOHRICOCRRIIHOO.CRRCRRHCCRIRHCHHHIRCICRHROHHIC).header("X-Overwolf-Muid", CCCIIRCCRROOHRROOHRICOCRRIIHOO.CCCIIHHCHCHHORHRHIOCHRIOORIIRI).GET().build();
            HttpClient.newHttpClient().sendAsync(httpRequest, HttpResponse.BodyHandlers.ofString()).thenAccept(httpResponse -> {
                JsonElement jsonElement;
                try {
                    jsonElement = JsonParser.parseString((String)httpResponse.body());
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    this.IOHICCCIICRHRCRRRHROIHCOCIOICI();
                    return;
                }
                if (!jsonElement.isJsonArray()) {
                    this.IOHICCCIICRHRCRRRHROIHCOCIOICI();
                    return;
                }
                JsonObject jsonObject = new JsonObject();
                try {
                    jsonObject.add("jams", jsonElement.getAsJsonArray());
                    this.load(jsonObject);
                }
                catch (IOException iOException) {
                    com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(iOException, "Jams Processor - Download");
                    this.IOHICCCIICRHRCRRRHROIHCOCIOICI();
                }
            });
        }
        catch (Exception exception) {
            exception.printStackTrace();
            this.IOHICCCIICRHRCRRRHROIHCOCIOICI();
        }
    }

    public void IICCRCRRHROHHHCICHHIIRIRHCOROH() {
        JsonArray jsonArray = new JsonArray();
        for (OwnedJam ownedJam : OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().OOCIRRIHOICHIIIRHIOOIIHHICHCIC().CRORRCORIIIOCHROIIRHHHHHOHIRHR()) {
            com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HROOHHOHCIHOIRCICHRHRIRIIIRIHH().get(ownedJam.getJamId());
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null) continue;
            JsonElement jsonElement = COIRICIRIIORIRCORHOHICHOHHHRHO.HHRIOCCICHIOHOHCRRCIOOCCHCOICI.toJsonTree(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
            if (ownedJam.hasGiftInfo()) {
                CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ownedJam.getGiftInfo().getGiftedBy().getUuid()), ownedJam.getGiftInfo().getGiftedBy().getUsername(), ownedJam.getGiftInfo().getMessage(), ownedJam.getGiftInfo().getIsAnonymous());
                jsonElement.getAsJsonObject().add("gifter", cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.provide());
            }
            jsonArray.add(jsonElement);
        }
        this.ICRCOOIRHROCORRCIIIRROHORRIOII.CRIHCRIRROOHHOHCCHOCIICHHIRRHR("items", jsonArray);
    }

    @Override
    @Generated
    public com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC OIHORHCRHIIHROHCIHIIIICCRIOORI() {
        return this.ICRCOOIRHROCORRCIIIRROHORRIOII;
    }

    @Generated
    public static Map<Integer, com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HROOHHOHCIHOIRCICHRHRIRIIIRIHH() {
        return HRCIIRORCCRIHOIIIRCRIHRHHHIRRI;
    }

    @Generated
    public List<OwnedJam> CRORRCORIIIOCHROIIRHHHHHOHIRHR() {
        return this.HHIRRRICOOHHOOCICIRRICIHIHCRHH;
    }

    @Generated
    public void RHRCHOOIIHCRHHHOIOHIHRIIIOOCHI(List<OwnedJam> list) {
        this.HHIRRRICOOHHOOCICIRRICIHIHCRHH = list;
    }

    static {
    }

    static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends Record {
        final private String HOCIRIHCRCICCIIHICIIHOCRRORRIH;
        final private long OICRCICRHHOCRRORRHCCCHIIIOCHCO;

        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, long l) {
            super();
            this.HOCIRIHCRCICCIIHICIIHOCRRORRIH = string;
            this.OICRCICRHHOCRRORRHCCCHIIIOCHCO = l;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "value;expires_at", "HOCIRIHCRCICCIIHICIIHOCRRORRIH", "OICRCICRHHOCRRORRHCCCHIIIOCHCO"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "value;expires_at", "HOCIRIHCRCICCIIHICIIHOCRRORRIH", "OICRCICRHHOCRRORRHCCCHIIIOCHCO"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "value;expires_at", "HOCIRIHCRCICCIIHICIIHOCRRORRIH", "OICRCICRHHOCRRORRHCCCHIIIOCHCO"}, this, object);
        }

        public String value() {
            return this.HOCIRIHCRCICCIIHICIIHOCRRORRIH;
        }

        public long CRHHCOCHHCCHHRRIHHROOCROOICHRO() {
            return this.OICRCICRHHOCRRORRHCCCHIIIOCHCO;
        }
    }
}

