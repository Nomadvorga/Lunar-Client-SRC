/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util;

import com.lunarclient.gameipc.browser.v1.OpenUrlRequest;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.io.File;
import java.net.URI;
import java.net.URL;
import lombok.Generated;

public final class OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    public static boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(URI uRI, OpenUrlRequest.Initiator initiator) {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uRI, initiator, false);
    }

    public static boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(URI uRI, OpenUrlRequest.Initiator initiator, boolean bl) {
        if (OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(uRI.toString(), initiator, bl)) {
            return true;
        }
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uRI);
    }

    public static boolean OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, OpenUrlRequest.Initiator initiator) {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, initiator, false);
    }

    public static boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, OpenUrlRequest.Initiator initiator, boolean bl) {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(string, initiator, bl);
    }

    public static boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(URL uRL, OpenUrlRequest.Initiator initiator) {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(uRL.toString(), initiator, false);
    }

    public static boolean HRHHIHCRCCIORIOOIIHROOIIRHIOHH(File file) {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(file);
    }

    private static boolean OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, OpenUrlRequest.Initiator initiator, boolean bl) {
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCROHIOCIHCHIOROCOIROOORIRRCRI().isEmpty() || OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCROHIOCIHCHIOROCOIROOORIRRCRI().get().ORRCCRORCHRCHICCIIHRHHIHIOIIRR() == HRIIORRRCCIIHRRIOHOHHIHROCIOHI.DISCONNECTED) {
            return false;
        }
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCROHIOCIHCHIOROCOIROOORIRRCRI().get().CCCOCRROIICRROORHHIRHIHCHOIORH().openUrl(null, OpenUrlRequest.newBuilder().setUrl(string).setInitiator(initiator).setOpenType(bl ? OpenUrlRequest.OpenType.OPEN_TYPE_FORCE_EMBEDDED : OpenUrlRequest.OpenType.OPEN_TYPE_UNSPECIFIED).build(), openUrlResponse -> {});
        return true;
    }

    @Generated
    private OOOIOHCCCRHHIIRHHIORRIOIRORICO() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

