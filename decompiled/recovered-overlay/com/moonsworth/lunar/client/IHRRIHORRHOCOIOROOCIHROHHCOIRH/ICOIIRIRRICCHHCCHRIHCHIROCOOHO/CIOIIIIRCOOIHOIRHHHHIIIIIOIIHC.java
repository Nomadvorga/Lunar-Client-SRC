/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.CCHRCIIOCOOCHICHORRHRRORCHOIOH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OICHIRCRICRRCCOCCIRIIOCOOHOHCR;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.IOOIRIRICCIHRCHRIRIROHIRHICROH;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
extends com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    final static private Pattern RIOHIHROCROCHHORIOHRROHRHHCIRI = Pattern.compile("Party Finder > ([a-zA-Z_0-9]+) joined the dungeon group! \\([a-zA-Z]+ Level [0-9]+\\)");
    final static private Component ORCRHOIOOOIHHIROORICOCHRCIROCI = Component.text("-----------------------------------------------------", (TextColor)NamedTextColor.BLUE, TextDecoration.STRIKETHROUGH);
    final static private Pattern OIHRRCCICROROORIHRCRCOCOCHIIOR = Pattern.compile("(?i)\u00a7.");
    private CRRRHIIOROHIIOHRHHHRHOHIHCROHC RIROICOHCIRCOCIRHIRCCCCRRCHRRO = null;
    private boolean HRCOORCHIIOIRHIRHHOHCOORIRRRIO = false;
    private int ORRRHHHOIOCCOHCOORHCCCCHROOHIO = 0;

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
        super();
        this.handle(OICHIRCRICRRCCOCCIRIIOCOOHOHCR.class, this::ICOIIRIRRICCHHCCHRIHCHIROCOOHO);
        this.handle(com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class, this::RRHICHRIRRRCORIIIOICHIOIROCCRO);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, this::COCIOCRRHIIRIROIHICIROOIIHCHIR, Integer.MAX_VALUE);
    }

    @Override
    public void onEnable() {
        if (!com.moonsworth.lunar.client.CCHRCIIOCOOCHICHORRHRRORCHOIOH.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HYPIXEL)) {
            this.RIROICOHCIRCOCIRHIRCCCCRRCHRRO = null;
        } else if (!this.HRCOORCHIIOIRHIRHHOHCOORIRRRIO) {
            this.HRCOORCHIIOIRHIRHHOHCOORIRRRIO = true;
            this.RIROICOHCIRCOCIRHIRCCCCRRCHRRO = null;
            this.RCIOICOOCCCOOHHOHIOIRROOOCCRIH();
        }
        this.ORRRHHHOIOCCOHCOORHCCCCHROOHIO = 0;
    }

    @Override
    public void onDisable() {
        this.RIROICOHCIRCOCIRHIRCCCCRRCHRRO = null;
        this.HRCOORCHIIOIRHIRHHOHCOORIRRRIO = false;
        this.ORRRHHHOIOCCOHCOORHCCCCHROOHIO = 0;
    }

    @Override
    protected boolean isEnabled() {
        return com.moonsworth.lunar.client.CCHRCIIOCOOCHICHORRHRRORCHOIOH.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HYPIXEL);
    }

    private void ICOIIRIRRICCHHCCHRIHCHIROCOOHO(OICHIRCRICRRCCOCCIRIIOCOOHOHCR oICHIRCRICRRCCOCCIRIIOCOOHOHCR) {
        this.onEnable();
    }

    private void RRHICHRIRRRCORIIIOICHIOIROCCRO(com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
        this.onDisable();
    }

    private void COCIOCRRHIIRIROIHICIROOIIHCHIR(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        if (this.ORRRHHHOIOCCOHCOORHCCCCHROOHIO > 0) {
            if (ORCRHOIOOOIHHIROORICOCHRCIROCI.equals(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HICRCRHCRIICORHHIRICCRCOOCOOOH())) {
                --this.ORRRHHHOIOCCOHCOORHCCCCHROOHIO;
            }
            if (this.ORRRHHHOIOCCOHCOORHCCCCHROOHIO != 2) {
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.setCancelled(true);
            }
        }
        this.RIROICOHCIRCOCIRHIRCCCCRRCHRRO = this.CCIHRCIHIIRIRCCRORROORHRRRICCC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
    }

    /*
     * WARNING - void declaration
     */
    private CRRRHIIOROHIIOHRHHHRHOHIHCROHC CCIHRCIHIIRIRCCRORROORHRRRICCC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        boolean bl;
        int n;
        Object object;
        Object object3;
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
        String string = LegacyComponentSerializer.legacySection().serialize(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HICRCRHCRIICORHHIRICCRCOOCOOOH());
        String string2 = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getTextWithoutFormattingCodes(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ORCIHIRRIHRCRHOOCIORIIIIIICCHI());
        if (string.startsWith("\u00a7cYou are not currently in a party") || string.startsWith("\u00a7eYou left the party.") || string.startsWith("\u00a7You have been kicked from the party") || string.startsWith("\u00a7cThe party was disbanded") || string2.equals("The party was disbanded because all invites expired and the party was empty") || string.endsWith("\u00a7ehas disbanded the party!")) {
            if (this.RIROICOHCIRCOCIRHIRCCCCRRCHRRO != null) {
                this.RIROICOHCIRCOCIRHIRCCCCRRCHRRO.IIHHICORORRCHHOCICICIHCCHHIHHC = null;
                this.RIROICOHCIRCOCIRHIRCCCCRRCHRRO.CRHIOHOHCROIOHIOROOCHCOOOICCCH.clear();
            }
            return null;
        }
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC2 = cRRRHIIOROHIIOHRHHHRHOHIHCROHC = this.RIROICOHCIRCOCIRHIRCCCCRRCHRRO == null ? new CRRRHIIOROHIIOHRHHHRHOHIHCROHC() : this.RIROICOHCIRCOCIRHIRCCCCRRCHRRO;
        if (string2.startsWith("Party Leader: ")) {
            String bl2;
            object3 = string2.replace("Party Leader: ", "").split(" ");
            bl2 = null;
            object = object3;
            n = ((String[])object).length;
            for (int i = 0; i < n; ++i) {
                String string3 = ((String[])object)[i];
                if (string3.equals("\u25cf") || string3.startsWith("[")) continue;
                bl2 = string3;
            }
            if (bl2 != null) {
                cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHIOHOHCROIOHIOROOCHCOOOICCCH.add((String)bl2);
                cRRRHIIOROHIIOHRHHHRHOHIHCROHC.IIHHICORORRCHHOCICICIHCCHHIHHC = bl2;
            }
        }
        if (string2.startsWith("Party Leader: ") || string2.startsWith("Party Members: ") || string2.startsWith("Party Moderators: ")) {
            object3 = string2.replace("Party Leader: ", "").replace("Party Members: ", "").replace("Party Moderators: ", "").split(" ");
            String[] stringArray = (String[])object3;
            int n2 = stringArray.length;
            for (n = 0; n < n2; ++n) {
                String string5 = stringArray[n];
                if ((string5 = string5.replace(",", "")).equals("\u25cf") || string5.startsWith("[")) continue;
                cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHIOHOHCROIOHIOROOCHCOOOICCCH.add(string5);
            }
        }
        if (string2.startsWith("The party was transferred to ")) {
            object3 = string2.replace("The party was transferred to ", "").split(" by ");
            String[] stringArray = ((String[])object3)[0].split(" ");
            cRRRHIIOROHIIOHRHHHRHOHIHCROHC.IIHHICORORRCHHOCICICIHCCHHIHHC = stringArray[stringArray.length - 1];
        }
        if (string.startsWith("\u00a7eYou have joined") && string.endsWith("'s \u00a7eparty!")) {
            String string6;
            object3 = string.split(" ");
            cRRRHIIOROHIIOHRHHHRHOHIHCROHC.IIHHICORORRCHHOCICICIHCCHHIHHC = string6 = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRHCHHIIRRCCCRRRHOOCCOROCOIIHI(((String[])object3)[((String[])object3).length - 2].replace("'s", ""));
            cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHIOHOHCROIOHIOROOCHCOOOICCCH.clear();
            cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHIOHOHCROIOHIOROOCHCOOOICCCH.add(OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().bridge$getName());
            cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHIOHOHCROIOHIOROOCHCOOOICCCH.add(string6);
            return cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
        }
        if (string.startsWith("\u00a7eYou'll be partying with:")) {
            object3 = string2.replace("You'll be partying with: ", "").split(" ");
            for (String string7 : (String[])object3) {
                if ((string7 = string7.replace(",", "")).equals("\u25cf") || string7.startsWith("[")) continue;
                cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHIOHOHCROIOHIOROOCHCOOOICCCH.add(string7);
            }
            return cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
        }
        object3 = null;
        bl = false;
        if (string.startsWith("Party Finder \u00a7r\u00a7f> ") && string.contains("\u00a7r\u00a7ejoined the ")) {
            object = string.split(" ");
            object3 = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRHCHHIIRRCCCRRRHOOCCOROCOIIHI(((String[])object)[3]);
            bl = true;
        }
        if (string.endsWith(" \u00a7ejoined the party.")) {
            object = string.split(" \u00a7ejoined the party.");
            object3 = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRHCHHIIRRCCCRRRHOOCCOROCOIIHI(((String[])object)[0]);
            bl = true;
        }
        if (string.endsWith(" \u00a7ehas left the party.")) {
            object = string.split(" \u00a7ehas left the party.");
            object3 = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRHCHHIIRRCCCRRRHOOCCOROCOIIHI(((String[])object)[0]);
            cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHIOHOHCROIOHIOROOCHCOOOICCCH.remove(object3);
            bl = false;
        }
        if (string.endsWith(" \u00a7ehas been removed from the party.")) {
            object = string.split(" \u00a7ehas been removed from the party.");
            object3 = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRHCHHIIRRCCCRRRHOOCCOROCOIIHI(((String[])object)[0]);
            cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHIOHOHCROIOHIOROOCHCOOOICCCH.remove(object3);
            bl = false;
        }
        if (string.endsWith(" \u00a7ewas removed from your party because they disconnected")) {
            object = string.split(" \u00a7ewas removed from your party because they disconnected");
            object3 = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRHCHHIIRRCCCRRRHOOCCOROCOIIHI(((String[])object)[0]);
            cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHIOHOHCROIOHIOROOCHCOOOICCCH.remove(object3);
            bl = false;
        }
        if (object3 == null && ((Matcher)(object = RIOHIHROCROCHHORIOHRROHRHHCIRI.matcher(string2))).matches()) {
            object3 = ((Matcher)object).group(1);
            bl = true;
            if (((String)object3).equalsIgnoreCase(OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().bridge$getName())) {
                this.RCIOICOOCCCOOHHOHIOIRROOOCCRIH();
                return cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
            }
        }
        if (object3 != null) {
            if (((String)(object3 = ((String)object3).trim())).contains("] ")) {
                object3 = ((String)object3).split(" ")[1];
            }
            if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC.IIHHICORORRCHHOCICICIHCCHHIHHC == null) {
                if (bl) {
                    cRRRHIIOROHIIOHRHHHRHOHIHCROHC.IIHHICORORRCHHOCICICIHCCHHIHHC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().bridge$getName();
                    cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHIOHOHCROIOHIOROOCHCOOOICCCH.clear();
                    cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHIOHOHCROIOHIOROOCHCOOOICCCH.add(OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().bridge$getName());
                } else {
                    return cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
                }
            }
            if (bl) {
                cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHIOHOHCROIOHIOROOCHCOOOICCCH.add((String)object3);
            } else {
                cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHIOHOHCROIOHIOROOCHCOOOICCCH.remove(object3);
            }
        }
        return cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
    }

    private static String RRHCHHIIRRCCCRRRHOOCCOROCOIIHI(String string) {
        return string == null ? null : OIHRRCCICROROORIHRCRCOCOCHIIOR.matcher(string).replaceAll("");
    }

    private void RCIOICOOCCCOOHHOHIOIRROOOCCRIH() {
        IOOIRIRICCIHRCHRIRIROHIRHICROH.HRCICHRCOCCRCOIHIHHCRHRRIOCRHH().schedule(() -> IOOIRIRICCIHRCHRIRIROHIRHICROH.HHOROIOROHOCRHCRCCCHORRCIORIRI(() -> {
            if (this.RIROICOHCIRCOCIRHIRCCCCRRCHRRO != null) {
                this.RIROICOHCIRCOCIRHIRCCCCRRCHRRO.CRHIOHOHCROIOHIOROOCHCOOOICCCH.clear();
            }
            this.ORRRHHHOIOCCOHCOORHCCCCHROOHIO = 2;
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().bridge$sendChatMessage("/party list");
        }), 500L, TimeUnit.MILLISECONDS);
    }

    public Optional<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> HIRICHCCOHROCIOCRIOIIICRIROIIH() {
        if (!com.moonsworth.lunar.client.CCHRCIIOCOOCHICHORRHRRORCHOIOH.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HYPIXEL)) {
            return Optional.empty();
        }
        return Optional.ofNullable(this.RIROICOHCIRCOCIRHIRCCCCRRCHRRO);
    }

    static {
    }
}
