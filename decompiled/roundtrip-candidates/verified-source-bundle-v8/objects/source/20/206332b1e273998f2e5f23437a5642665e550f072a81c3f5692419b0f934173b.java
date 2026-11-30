/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OHICCRROROHOORIOHHOIHIHHIRCOHC;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.moonsworth.lunar.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OHICCRROROHOORIOHHOIHIHHIRCOHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.COCRHOOHOCCIIRORRHHCRCHOHHCHCI;
import java.io.StringReader;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;
import java.util.function.Consumer;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private static final URI RIICCHIRCCOROCICIRRHOORCRIOROI;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, boolean bl, boolean bl2, Runnable runnable, Consumer<String> consumer) {
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ORRHHORHCIOCCOHIOCHCHCCCHOCIIO(), oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getUrl(), bl, bl2, runnable, consumer);
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO, String string, boolean bl, boolean bl2, Runnable runnable, Consumer<String> consumer) {
        com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().HCORRCOIOOIICHCIOHIHICOIOHCOIC();
        com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICIHCORCHCOHHOOOIHIIHHRIHHRCRO();
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 == null) {
            System.out.println("Cannot change skin: no account selected.");
            return;
        }
        String string2 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.getAccessToken();
        if (string2 == null || !cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.IIORHCRIRRHOOHIHIRRHCCIIIICRCO()) {
            System.out.println("Cannot change skin: access token is not valid.");
            return;
        }
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string2, iCOIIRIRRICCHHCCHRIHCHIROCOOHO, string, bl, bl2, runnable, consumer);
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO, byte[] byArray, boolean bl, Consumer<JsonObject> consumer, Consumer<String> consumer2) {
        com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().HCORRCOIOOIICHCIOHIHICOIOHCOIC();
        com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICIHCORCHCOHHOOOIHIIHHRIHHRCRO();
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 == null) {
            System.out.println("Cannot change skin: no account selected.");
            return;
        }
        String string = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.getAccessToken();
        if (string == null || !cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.IIORHCRIRRHOOHIHIRRHCCIIIICRCO()) {
            System.out.println("Cannot change skin: access token is not valid.");
            return;
        }
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, iCOIIRIRRICCHHCCHRIHCHIROCOOHO, byArray, bl, consumer, consumer2);
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO, String string2, boolean bl, boolean bl2, Runnable runnable, Consumer<String> consumer) {
        try {
            Object object;
            Object object2;
            HttpRequest.Builder builder = HttpRequest.newBuilder();
            builder.uri(RIICCHIRCCOROCICIRRHOORCRIOROI);
            builder.header("Authorization", "Bearer " + string);
            if (bl2) {
                object2 = RRHICHRIRRRCORIIIOICHIOIROCCRO.CCRIIRCIHCOIHOCCOIIOIHOOHCHHOI((String)string2);
                if (object2 == null) {
                    consumer.accept("Invalid skin URL. Please provide a direct link to the skin's image.");
                    return;
                }
                object = COCRHOOHOCCIIRORRHHCRCHOHHCHCI.RCIIRRHOOCOOOCCCHRCHHIIOIHRHOH();
                builder.header("Content-Type", "multipart/form-data; boundary=" + (String)object + "; charset=utf-8");
                builder.POST(COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((String)object, Map.of("variant", iCOIIRIRRICCHHCCHRIHCHIROCOOHO.getName(), "file", new COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("skin.png", "image/png", (byte[])object2))));
            } else {
                builder.header("Content-Type", "application/json; charset=utf-8");
                builder.POST(COCRHOOHOCCIIRORRHHCRCHOHHCHCI.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(Map.of("variant", iCOIIRIRRICCHHCCHRIHCHIROCOOHO.getName(), "url", string2)));
            }
            object2 = builder.build();
            object = HttpClient.newBuilder().build();
            Consumer<HttpResponse> consumer2 = httpResponse -> {
                String string = (String)httpResponse.body();
                if (httpResponse.statusCode() != 200) {
                    Object object;
                    if (httpResponse.statusCode() == 429) {
                        consumer.accept("Rate limited by Mojang. Please try again later.");
                        return;
                    }
                    try {
                        object = new JsonParser().parse(new StringReader((String)httpResponse.body()));
                        String string2 = ((JsonElement)object).getAsJsonObject().get("errorMessage").getAsString();
                        if (string2.equals("Could not read image data.") || string2.equals("Invalid skin image")) {
                            consumer.accept("Invalid skin URL. Please provide a direct link to the skin's image.");
                            return;
                        }
                    }
                    catch (Exception exception) {
                        exception.printStackTrace();
                    }
                    object = "";
                    if (!string.isEmpty()) {
                        object = " (body: " + string + ")";
                    }
                    consumer.accept("Non-200 status code " + httpResponse.statusCode() + " received from server" + (String)object);
                    return;
                }
                if (!string.isEmpty()) {
                    try {
                        JsonElement jsonElement;
                        JsonElement jsonElement2 = new JsonParser().parse(new StringReader((String)httpResponse.body()));
                        if (jsonElement2.isJsonObject() && (jsonElement = jsonElement2.getAsJsonObject().get("message")) != null && jsonElement.isJsonPrimitive()) {
                            consumer.accept(jsonElement.getAsString());
                            return;
                        }
                    }
                    catch (Exception exception) {
                        consumer.accept("Unexpected exception: " + exception.getMessage());
                        return;
                    }
                }
                runnable.run();
            };
            if (bl) {
                ((HttpClient)object).sendAsync((HttpRequest)object2, HttpResponse.BodyHandlers.ofString()).thenAccept(consumer2);
            } else {
                consumer2.accept(((HttpClient)object).send((HttpRequest)object2, HttpResponse.BodyHandlers.ofString()));
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
            consumer.accept("Unexpected error: " + exception.getMessage());
        }
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO, byte[] byArray, boolean bl, Consumer<JsonObject> consumer, Consumer<String> consumer2) {
        try {
            HttpRequest.Builder builder = HttpRequest.newBuilder();
            builder.uri(RIICCHIRCCOROCICIRRHOORCRIOROI);
            builder.header("Authorization", "Bearer " + string);
            if (byArray == null) {
                consumer2.accept("Invalid skin URL. Please provide a direct link to the skin's image.");
                return;
            }
            String string2 = COCRHOOHOCCIIRORRHHCRCHOHHCHCI.RCIIRRHOOCOOOCCCHRCHHIIOIHRHOH();
            builder.header("Content-Type", "multipart/form-data; boundary=" + string2 + "; charset=utf-8");
            builder.POST(COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(string2, Map.of("variant", iCOIIRIRRICCHHCCHRIHCHIROCOOHO.getName(), "file", new COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("skin.png", "image/png", byArray))));
            HttpRequest httpRequest = builder.build();
            HttpClient httpClient = HttpClient.newBuilder().build();
            Consumer<HttpResponse> consumer3 = httpResponse -> {
                String string = (String)httpResponse.body();
                if (httpResponse.statusCode() != 200) {
                    Object object;
                    if (httpResponse.statusCode() == 429) {
                        consumer2.accept("Rate limited by Mojang. Please try again later.");
                        return;
                    }
                    try {
                        object = new JsonParser().parse(new StringReader((String)httpResponse.body()));
                        String string2 = ((JsonElement)object).getAsJsonObject().get("errorMessage").getAsString();
                        if (string2.equals("Could not read image data.") || string2.equals("Invalid skin image")) {
                            consumer2.accept("Invalid skin URL. Please provide a direct link to the skin's image.");
                            return;
                        }
                    }
                    catch (Exception exception) {
                        exception.printStackTrace();
                    }
                    object = "";
                    if (!string.isEmpty()) {
                        object = " (body: " + string + ")";
                    }
                    consumer2.accept("Non-200 status code " + httpResponse.statusCode() + " received from server" + (String)object);
                    return;
                }
                if (!string.isEmpty()) {
                    try {
                        JsonElement jsonElement = new JsonParser().parse(new StringReader((String)httpResponse.body()));
                        if (jsonElement.isJsonObject()) {
                            JsonElement jsonElement2 = jsonElement.getAsJsonObject().get("message");
                            if (jsonElement2 != null && jsonElement2.isJsonPrimitive()) {
                                consumer2.accept(jsonElement2.getAsString());
                                return;
                            }
                            consumer.accept(jsonElement.getAsJsonObject());
                        }
                    }
                    catch (Exception exception) {
                        consumer2.accept("Unexpected exception: " + exception.getMessage());
                    }
                }
            };
            if (bl) {
                httpClient.sendAsync(httpRequest, HttpResponse.BodyHandlers.ofString()).thenAccept(consumer3);
            } else {
                consumer3.accept(httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString()));
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
            consumer2.accept("Unexpected error: " + exception.getMessage());
        }
    }

    static {
        try {
            RIICCHIRCCOROCICIRRHOORCRIOROI = new URI("https://api.minecraftservices.com/minecraft/profile/skins");
        }
        catch (URISyntaxException uRISyntaxException) {
            throw new AssertionError((Object)uRISyntaxException);
        }
    }
}

