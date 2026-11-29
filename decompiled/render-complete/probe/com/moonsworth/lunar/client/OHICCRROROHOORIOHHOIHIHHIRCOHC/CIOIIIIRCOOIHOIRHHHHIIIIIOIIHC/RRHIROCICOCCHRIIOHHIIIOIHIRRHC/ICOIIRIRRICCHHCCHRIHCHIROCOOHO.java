/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRHIROCICOCCHRIIOHHIIIOIHIRRHC;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.OHICCRROROHOORIOHHOIHIHHIRCOHC.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRHIROCICOCCHRIIOHHIIIOIHIRRHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.util.CCIHRCIHIIRIRCCRORROORHRRRICCC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.function.IntConsumer;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
implements Callable<String> {
    private static final HttpClient IOOCRCIOHRIIIIRCCCORICORHRROIH = HttpClient.newBuilder().build();
    private final Path path;
    private final String RCCOOCCIRHRRCCRRRHCIRCOHRICCOR;
    @Nullable
    private final UUID IRORIIOROIHCHOHCCORHORHOOIIORR;
    private IntConsumer ROIRCRRHRIORORIHHORRRCRIRCRCCO;
    private final String OIHIRIIROOIHRHRCOHHOCRHCCOOROC;
    private final String CHROICROCRCIHCCROOCROCHHCRRIRI;

    public String HIHRCOIHIRRIIHOIHICRHOOIHRIRIR() {
        try {
            JsonObject jsonObject = new JsonObject();
            byte[] byArray = Files.readAllBytes(this.path);
            jsonObject.addProperty("imageBase64", Base64.getEncoder().encodeToString(byArray));
            if (this.IRORIIOROIHCHOHCCORHORHOOIIORR != null) {
                jsonObject.addProperty("localId", this.IRORIIOROIHCHOHCCORHORHOOIIORR.toString());
            }
            if (this.OIHIRIIROOIHRHRCOHHOCRHCCOOROC != null) {
                jsonObject.addProperty("title", this.OIHIRIIROOIHRHRCOHHOCRHCCOOROC);
            }
            if (this.CHROICROCRCIHCCROOCROCHHCRRIRI != null) {
                jsonObject.addProperty("privacy", this.CHROICROCRCIHCCROOCROCHHCRRIRI);
            }
            byte[] byArray2 = jsonObject.toString().getBytes(StandardCharsets.UTF_8);
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(byArray2);
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(l -> {
                int n = (int)((float)l / (float)byArray2.length * 100.0f);
                if (this.ROIRCRRHRIORORIHHORRRCRIRCRCCO != null) {
                    this.ROIRCRRHRIORORIHHORRRCRIRCRCCO.accept(n);
                }
            });
            HttpRequest httpRequest = HttpRequest.newBuilder().uri(URI.create(CCIHRCIHIIRIRCCRORROORHRRRICCC.HIICICROHRCCOCCIHOHRCCIHCCHHII() + "/game/screenshot/upload")).POST(HttpRequest.BodyPublishers.ofInputStream(() -> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC)).header("Content-Type", "application/json").header("Authorization", this.RCCOOCCIRHRRCCRRRHCIRCOHRICCOR).build();
            HttpResponse<String> httpResponse = IOOCRCIOHRIIIIRCCCORICORHRROIH.send(httpRequest, HttpResponse.BodyHandlers.ofString());
            JsonObject jsonObject2 = JsonParser.parseString(httpResponse.body()).getAsJsonObject();
            CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CHHCCRHIOIIHOHIOHRHIIHHRIRICOI();
            if (httpResponse.statusCode() == 200) {
                return jsonObject2.get("link").getAsString();
            }
            if (httpResponse.statusCode() == 403) {
                String string = jsonObject2.get("code").getAsString();
                cRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RRHICHRIRRRCORIIIOICHIOIROCCRO.ERROR, "Error while uploading screenshot", string);
                throw new RuntimeException("Error code " + string + " from API.");
            }
            cRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RRHICHRIRRRCORIIIOICHIOIROCCRO.ERROR, "Error while uploading screenshot", "HTTP Status " + httpResponse.statusCode());
            throw new RuntimeException("HTTP status " + httpResponse.statusCode() + " from API.");
        }
        catch (IOException | InterruptedException exception) {
            throw new RuntimeException("Failed to upload screenshot to Lunar Client backend", exception);
        }
    }

    @Generated
    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Path path, String string, @Nullable UUID uUID, IntConsumer intConsumer, String string2, String string3) {
        super();
        this.path = path;
        this.RCCOOCCIRHRRCCRRRHCIRCOHRICCOR = string;
        this.IRORIIOROIHCHOHCCORHORHOOIIORR = uUID;
        this.ROIRCRRHRIORORIHHORRRCRIRCRCCO = intConsumer;
        this.OIHIRIIROOIHRHRCOHHOCRHCCOOROC = string2;
        this.CHROICROCRCIHCCROOCROCHHCRRIRI = string3;
    }

    @Override
    public /* synthetic */ Object call() {
        return this.HIHRCOIHIRRIIHOIHICRHOOIHRIRIR();
    }

    static {
    }
}

