/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

import com.google.gson.JsonParseException;
import com.lunarclient.apollo.common.ApolloComponent;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.OHICCRROROHOORIOHHOIHIHHIRCOHC.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.net.URI;
import java.net.URISyntaxException;
import lombok.Generated;
import net.kyori.adventure.text.Component;

public final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public static void COOCOOOHIOOOOCHRIRIRORHOHIOCHR(Object object) {
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Apollo", (Object)"Received invalid item stack from the server.", new Object[0]);
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Apollo", (Object)("Item: " + String.valueOf(object)), new Object[0]);
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CHHCCRHIOIIHOHIOHRHIIHHRIRICOI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RRHICHRIRRRCORIIIOICHIOIROCCRO.WARNING, "Apollo Item Stack Icon Error", "Received an unknown item. Check logs for more info.");
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Exception exception, String string) {
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Apollo", (Object)"Received invalid resource location path from the server.", new Object[0]);
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Apollo", (Object)("Location: " + string), new Object[0]);
        if (exception != null) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Apollo", (Object)("Parser error message: " + exception.getMessage()), new Object[0]);
            exception.printStackTrace();
        }
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CHHCCRHIOIIHOHIOHRHIIHHRIRICOI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RRHICHRIRRRCORIIIOICHIOIROCCRO.WARNING, "Apollo Resource Path Error", "Received an invalid resource location path. Check logs for more info.");
    }

    public static Component RCROIRIHIHHHRCHROCHRCCCICCROHR(String string) {
        try {
            return ApolloComponent.fromJson(string);
        }
        catch (JsonParseException jsonParseException) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(jsonParseException, string);
            return null;
        }
    }

    public static void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Exception exception, String string) {
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Apollo", (Object)"Received invalid component packet from the server.", new Object[0]);
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Apollo", (Object)("Payload: " + string), new Object[0]);
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Apollo", (Object)("Parser error message: " + exception.getMessage()), new Object[0]);
        exception.printStackTrace();
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CHHCCRHIOIIHOHIOHRHIIHHRIRICOI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RRHICHRIRRRCORIIIOICHIOIROCCRO.WARNING, "Apollo Component Error", "Received an invalid Component. Check logs for more info.");
    }

    public static void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Exception exception, String string) {
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Apollo", (Object)"Received invalid Apollo packet from the server.", new Object[0]);
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Apollo", (Object)("Payload: " + string), new Object[0]);
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Apollo", (Object)("Parser error message: " + exception.getMessage()), new Object[0]);
        exception.printStackTrace();
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CHHCCRHIOIIHOHIOHRHIIHHRIRICOI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RRHICHRIRRRCORIIIOICHIOIROCCRO.WARNING, "Apollo Error", "Received an invalid Apollo packet. Check logs for more info.");
    }

    public static URI HOCCCHCIRCORHRCCHCCORIICCROIRO(String string) {
        try {
            return new URI(string);
        }
        catch (URISyntaxException uRISyntaxException) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(uRISyntaxException, string);
            return null;
        }
    }

    public static void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(Exception exception, String string) {
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Apollo", (Object)"Received invalid url from the server.", new Object[0]);
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Apollo", (Object)("URL: " + string), new Object[0]);
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Apollo", (Object)("Parser error message: " + exception.getMessage()), new Object[0]);
        exception.printStackTrace();
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CHHCCRHIOIIHOHIOHRHIIHHRIRICOI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RRHICHRIRRRCORIIIOICHIOIROCCRO.WARNING, "Apollo URL Error", "Received an invalid URL. Check logs for more info.");
    }

    @Generated
    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

