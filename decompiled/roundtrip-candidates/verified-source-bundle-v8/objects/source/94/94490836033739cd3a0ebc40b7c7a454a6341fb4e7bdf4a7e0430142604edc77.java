/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 *  lombok.Generated
 *  org.apache.commons.lang3.text.WordUtils
 */
package com.moonsworth.lunar.client.util;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.CCHRCIIOCOOCHICHORRHRRORCHOIOH.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.CCHRCIIOCOOCHICHORRHRRORCHOIOH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.Generated;
import org.apache.commons.lang3.text.WordUtils;

public final class HCROIIRROOIHHCRIHOIOCRHRCHRORH {
    private static final Pattern OIOHHCHROOHHIIIRORRIIRIRRCOCOI = Pattern.compile("(.+) (?:<- .+)?");
    private static String server;

    public static void ORHIIHOOCHCCIIORICORHIIOIRRCHC() {
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH() == null || OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getCurrentServerData() == null) {
            server = null;
            return;
        }
        if (!CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HYPIXEL)) {
            server = null;
            return;
        }
        String string = HCROIIRROOIHHCRIHOIOCRHRCHRORH.HHHHIORROIHIHHOOIHOCIHOHCIIOOI();
        if (string == null) {
            server = null;
            return;
        }
        server = WordUtils.capitalize((String)HCROIIRROOIHHCRIHOIOCRHRCHRORH.IRIRROIHOOOOHIOHRIRIOHCOROOIRC(string).toLowerCase(), null);
    }

    public static String IRIRROIHOOOOHIOHRIRIOHCOROOIRC(String string) {
        if ((string = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.stripColor(string)).equalsIgnoreCase("skyblock co-op")) {
            return "SKYBLOCK";
        }
        return string;
    }

    private static String HHHHIORROIHIHHOOIHOCIHOHCIIOOI() {
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getWorld().bridge$getScoreboard();
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 = null;
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.bridge$getPlayersTeam(OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getPlayer().bridge$getName());
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC != null) {
            int n = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getChatFormat().getColorIndex();
            if (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getMinecraftVersion() == com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IOOHHIHIRCOIRRCRROCHIOHIHHRCCH) {
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.bridge$getObjectiveInDisplaySlot(1);
            } else if (n >= 0) {
                try {
                    oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.bridge$getObjectiveInDisplaySlot(3 + n);
                }
                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                    // empty catch block
                }
            }
        }
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO3 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 != null ? oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 : cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.bridge$getObjectiveInDisplaySlot(1);
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO == null) {
            return null;
        }
        return ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getTextContent(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asAdventure(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$getDisplayName()));
    }

    public static boolean OHRROIIRRCHIRHIHROOOHICHRICCOC(String string) {
        return server != null && server.equalsIgnoreCase(string);
    }

    public static boolean IHHORRRHIRHHRRHRIIRHCHOCRRCRCH(String string) {
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getPlayer() != null && OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getPlayer().bridge$getClientBrand().isPresent()) {
            String string2 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getPlayer().bridge$getClientBrand().get();
            if (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getMinecraftVersion().OICOHIHIOROHRIRIIHCHOCOHHCCHOH()) {
                return string2.startsWith(string);
            }
            Matcher matcher = OIOHHCHROOHHIIIRORRIIRIRRCOCOI.matcher(string2);
            if (matcher.find()) {
                return matcher.group(1).startsWith(string);
            }
        }
        return false;
    }

    @Generated
    private HCROIIRROOIHHCRIHOIOCRHRCHRORH() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    @Generated
    public static String getServer() {
        return server;
    }

    static {
    }
}

