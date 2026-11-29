/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util;

import com.lunarclient.gameipc.paynow.v1.OpenPayNowJsCheckoutRequest;
import com.lunarclient.gameipc.tebex.v1.OpenTebexJsCheckoutRequest;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CORCRIRHROCICICHRHCIRCIHRHCIIO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.Optional;
import lombok.Generated;

public final class ICIRHCORRIORIIHIHICIIIHIOROHRC {
    public static void ORHCIRRHIIIOHOCOOIOIRORIOCCICR(String string, String string2) {
        Optional<com.moonsworth.lunar.client.RHRIIIOICIOOICOHOIHHIIRORHORIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> optional = OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCROHIOCIHCHIOROCOIROOORIRRCRI();
        if (optional.isEmpty()) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("Tebex", (Object)"Ignoring open request as we have no launcher IPC connection", new Object[0]);
            return;
        }
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Tebex", (Object)("Opening checkout for basket " + string + " in locale " + string2), new Object[0]);
        com.moonsworth.lunar.client.RHRIIIOICIOOICOHOIHHIIRORHORIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = optional.get();
        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IHRCRRCCOHIOOORRCHCIRIRCIRORRC().openTebexJsCheckout(null, OpenTebexJsCheckoutRequest.newBuilder().setBasketIdent(string).setLocale(string2).build(), openTebexJsCheckoutResponse -> {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Tebex", (Object)("Sent open request to launcher. Response: " + String.valueOf(openTebexJsCheckoutResponse.getStatus())), new Object[0]);
            if (openTebexJsCheckoutResponse.getOpenMinecraftScreen()) {
                CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Tebex", (Object)"Opening Minecraft screen to prevent movement", new Object[0]);
                OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$submit(() -> {
                    CORCRIRHROCICICHRHCIRCIHRHCIIO cORCRIRHROCICICHRHCIRCIHRHCIIO = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(new com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC());
                    OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$displayScreen(cORCRIRHROCICICHRHCIRCIHRHCIIO);
                });
            } else {
                CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Tebex", (Object)"Skipping opening Minecraft screen", new Object[0]);
            }
        });
    }

    public static void ORCIHICCCCOIORCICCOCOCOICHICCR(String string) {
        Optional<com.moonsworth.lunar.client.RHRIIIOICIOOICOHOIHHIIRORHORIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> optional = OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCROHIOCIHCHIOROCOIROOORIRRCRI();
        if (optional.isEmpty()) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("PayNow", (Object)"Ignoring open request as we have no launcher IPC connection", new Object[0]);
            return;
        }
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("PayNow", (Object)("Opening checkout for token " + string), new Object[0]);
        com.moonsworth.lunar.client.RHRIIIOICIOOICOHOIHHIIRORHORIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = optional.get();
        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HCOIOHOHROHRCORCHRRHRIRIRRRCCH().openPayNowJsCheckout(null, OpenPayNowJsCheckoutRequest.newBuilder().setCheckoutToken(string).build(), openPayNowJsCheckoutResponse -> {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("PayNow", (Object)("Sent open request to launcher. Response: " + String.valueOf(openPayNowJsCheckoutResponse.getStatus())), new Object[0]);
            if (openPayNowJsCheckoutResponse.getOpenMinecraftScreen()) {
                CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("PayNow", (Object)"Opening Minecraft screen to prevent movement", new Object[0]);
                OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$submit(() -> {
                    CORCRIRHROCICICHRHCIRCIHRHCIIO cORCRIRHROCICICHRHCIRCIHRHCIIO = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(new com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC());
                    OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$displayScreen(cORCRIRHROCICICHRHCIRCIHRHCIIO);
                });
            } else {
                CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("PayNow", (Object)"Skipping opening Minecraft screen", new Object[0]);
            }
        });
    }

    @Generated
    private ICIRHCORRIORIIHIHICIIIHIOROHRC() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

