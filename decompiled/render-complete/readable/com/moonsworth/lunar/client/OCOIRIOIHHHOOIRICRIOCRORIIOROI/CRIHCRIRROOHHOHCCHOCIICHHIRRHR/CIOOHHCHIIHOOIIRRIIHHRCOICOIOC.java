/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.util.CCCIIRCCRROOHRROOHRICOCRRIIHOO;
import com.moonsworth.lunar.client.util.CCIHRCIHIIRIRCCRORROORHRRRICCC;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Predicate;
import org.jetbrains.annotations.Nullable;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends CRRRHIIOROHIIOHRHHHRHOHIHCROHC<String, com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>
implements com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO,
OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    private JsonObject IIIRICRROIOCHCROCOCHOIRHICCICH = new JsonObject();

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    @Override
    protected Map<String, com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> RCRROOHROIHRCRIOHRRIRICOCHIHRI() {
        HashMap<String, com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> hashMap = new HashMap<String, com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>();
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("blogPosts", new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(), hashMap);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("alert", new com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(), hashMap);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("modSettings", new CRIHCRIRROOHHOHCCHOCIICHHIRRHR(), hashMap);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("clientSettings", new com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(), hashMap);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("pinnedServers", new RRHICHRIRRRCORIIIOICHIOIROCCRO(), hashMap);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("serverIntegration", new OHICCRROROHOORIOHHOIHIHHIRCOHC(), hashMap);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("starServers", new OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(), hashMap);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("featureFlag", new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(), hashMap);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("sentryFilteredExceptions", new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(), hashMap);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("links", new com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO(), hashMap);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("langOverride", new HRIIORRRCCIIHRRIOHOHHIHROCIOHI(), hashMap);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("storeBadge", new COCIOCRRHIIRIROIHICIROOIIHCHIR(), hashMap);
        this.OCOIRIOIHHHOOIRICRIOCRORIIOROI(hashMap);
        return hashMap;
    }

    @Override
    public String CHHCIHCHCHIIHOCICIICHHCRCOOOOI() {
        return "metadata_fallback.json";
    }

    @Override
    public void load(JsonObject jsonObject) {
        jsonObject = jsonObject.get("metaData").getAsJsonObject();
        boolean bl = false;
        for (Map.Entry entry : this.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().entrySet()) {
            String string = (String)entry.getKey();
            Consumer consumer = (Consumer)entry.getValue();
            if (!jsonObject.has(string) || this.IIIRICRROIOCHCROCOCHOIRHICCICH.has(string)) continue;
            try {
                JsonElement jsonElement = jsonObject.get(string);
                consumer.accept(jsonElement);
                this.IIIRICRROIOCHCROCOCHOIRHICCICH.add(string, jsonElement);
            }
            catch (Exception exception) {
                bl = true;
                com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(exception, "GameMeta Processor");
            }
        }
        if (bl && jsonObject.has("webCopy")) {
            this.IOHICCCIICRHRCRRRHROIHCOCIOICI();
            return;
        }
        this.HHRCIRORROORRCRIICRRHCROCOHOOH();
    }

    @Override
    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject jsonObject) {
        jsonObject.add("metaData", this.IIIRICRROIOCHCROCOCHOIRHICCICH);
    }

    public com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RIHOIIRICHOCIOIHRHOICIOICCHIRI(String string) {
        return (com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)this.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().get(string);
    }

    @Nullable
    public String CRHOIIRCIHCHCROORCOIOIICICIHCO() {
        String string;
        com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = this.RIHOIIRICHOCIOIHRHOICIOICCHIRI("storeBadge");
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO instanceof COCIOCRRHIIRIROIHICIROOIIHCHIR) {
            COCIOCRRHIIRIROIHICIROOIIHCHIR cOCIOCRRHIIRIROIHICIROOIIHCHIR = (COCIOCRRHIIRIROIHICIROOIIHCHIR)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
            string = cOCIOCRRHIIRIROIHICIROOIIHCHIR.CRHOIIRCIHCHCROORCOIOIICICIHCO();
        } else {
            string = null;
        }
        return string;
    }

    private com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, HashMap<String, com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> hashMap) {
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.setName(string);
        hashMap.put(string, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
        return oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
    }

    public void OCOIRIOIHHHOOIRICRIOCRORIIOROI(Map<String, com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> map) {
        if (map == null) {
            map = this.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII();
        }
        this.IIIRICRROIOCHCROCOCHOIRHICCICH = new JsonObject();
        try {
            String string = URLEncoder.encode(COIRICIRIIORIRCORHOHICHOHHHRHO.CORRHRORRHOCIICCHHOCRRIHRCRCCC, StandardCharsets.UTF_8);
            String string2 = URLEncoder.encode(COIRICIRIIORIRCORHOHICHOHHHRHO.CHHRRIHHCIHRCRIIOHIORRRRHRCIRR, StandardCharsets.UTF_8);
            String string3 = URLEncoder.encode(com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIOHHCOCIHRROHCHIIIHROHORICROO, StandardCharsets.UTF_8);
            String string4 = URLEncoder.encode(com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HCOCCHHCIHIHCRIIIHHCOIRRHCHORC, StandardCharsets.UTF_8);
            String string5 = com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC() == null || com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().OIHIOICCCIHOCIHIHHIIOIHICIICCI() == null ? CCCIIRCCRROOHRROOHRICOCRRIIHOO.IORCICIIRRROOHCICCHHCRRHOIHIHI.split("_")[0] : com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().OIHIOICCCIHOCIHIHHIIOIHICIICCI().IHCCCCRHRHOIOROCHCHOICIHHHRHOR().getBase();
            String string6 = URLEncoder.encode(string5, StandardCharsets.UTF_8);
            HttpRequest httpRequest = HttpRequest.newBuilder().uri(URI.create(CCIHRCIHIIRIRCCRORROORHRRRICCC.HIICICROHRCCOCCIHOHRCCIHCCHHII() + "/game/metadata?os=" + string + "&version=" + com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHICICIIIHIRCRIIIIHHROHHOIOORR() + "&arch=" + string2 + "&gitCommit=" + string3 + "&branch=" + string4 + "&language=" + string6)).header("X-Installation-Id", CCCIIRCCRROOHRROOHRICOCRRIIHOO.CRRCRRHCCRIRHCHHHIRCICRHROHHIC).header("X-Overwolf-Muid", CCCIIRCCRROOHRROOHRICOCRRIIHOO.CCCIIHHCHCHHORHRHIOCHRIOORIIRI).header("sentry-trace", CCCIIRCCRROOHRROOHRICOCRRIIHOO.IHIRRRCHHIHIHRCHICOICCIIHIIOHH).GET().build();
            Map<String, com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> map2 = map;
            HttpClient.newHttpClient().sendAsync(httpRequest, HttpResponse.BodyHandlers.ofString()).thenAccept(httpResponse -> {
                JsonElement jsonElement;
                try {
                    jsonElement = new JsonParser().parse((String)httpResponse.body());
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    this.IOHICCCIICRHRCRRRHROIHCOCIOICI();
                    return;
                }
                if (!jsonElement.isJsonObject()) {
                    this.IOHICCCIICRHRCRRRHROIHCOCIOICI();
                    return;
                }
                boolean bl = false;
                for (String string : map2.keySet()) {
                    if (!jsonElement.getAsJsonObject().has(string)) continue;
                    bl = true;
                    break;
                }
                if (!bl) {
                    this.IOHICCCIICRHRCRRRHROIHCOCIOICI();
                    return;
                }
                JsonObject jsonObject = new JsonObject();
                try {
                    jsonObject.addProperty("webCopy", true);
                    jsonObject.add("metaData", jsonElement.getAsJsonObject());
                    this.load(jsonObject);
                }
                catch (IOException iOException) {
                    com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(iOException, "GameMeta Processor - Download");
                    this.IOHICCCIICRHRCRRRHROIHCOCIOICI();
                }
            });
        }
        catch (Exception exception) {
            com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(exception, "GameMeta Processor - Outbound Request");
            this.IOHICCCIICRHRCRRRHROIHCOCIOICI();
        }
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, String string, com.moonsworth.lunar.client.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC, Predicate<@Nullable String> predicate) {
        Optional optional = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CHCHHICOCCCOCHRIHRICCOIHOIOCIO(jsonObject.get(string).getAsString());
        if (optional.isEmpty()) {
            return;
        }
        if (predicate == null) {
            cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cRRRHIIOROHIIOHRHHHRHOHIHCROHC, com.moonsworth.lunar.client.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CLIENT_REMOTE, optional.get());
            return;
        }
        cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(predicate, optional.get());
    }

    @Override
    public String getCategory() {
        return "Metadata";
    }

    @Override
    public Set<? extends com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> OOIRCCCHRRCIROOOHOORIIHCIOCCIR() {
        return new HashSet(this.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().values());
    }
}

