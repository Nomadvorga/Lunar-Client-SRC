/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import com.moonsworth.lunar.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.COCRHOOHOCCIIRORRHHCRCHOHHCHCI;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    static final private Pattern ICIRRICOHIORICCOHHRRHOROOOOHII = Pattern.compile("Multiplayer_(.+)");
    static final private Pattern OCIORHOIOCCOCORROICCHRRIRIHORR = Pattern.compile("(.+)");
    static final private Pattern ROIROHIRIIHROCOCRCRHORIRCRRCHO = Pattern.compile("dim%([\\-0-9]+)");

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string) {
        super(string, null);
    }

    @Override
    public List<ICOIIRIRRICCHHCCHRIHCHIROCOOHO<String, String>> HOOCIRHCIHOHCIRCCOIIHORHRICIHR() {
        File file = new File(OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getMcDataDir(), "xaero/minimap");
        if (!file.exists() || !file.isDirectory()) {
            return Collections.emptyList();
        }
        File[] fileArray = file.listFiles();
        if (fileArray == null) {
            return Collections.emptyList();
        }
        ArrayList<ICOIIRIRRICCHHCCHRIHCHIROCOOHO<String, String>> arrayList = new ArrayList<ICOIIRIRRICCHHCCHRIHCHIROCOOHO<String, String>>();
        for (File file2 : fileArray) {
            if (!file2.isDirectory()) continue;
            this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(file2, arrayList);
        }
        return arrayList;
    }

    private void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(File file, List<ICOIIRIRRICCHHCCHRIHCHIROCOOHO<String, String>> list) {
        String string = file.getName();
        boolean bl = string.startsWith("Multiplayer_");
        String string2 = this.ROHRORIOICHORHHHCRCIIRRHCCCOIR(string, bl);
        File[] fileArray = file.listFiles();
        if (fileArray == null) {
            return;
        }
        for (File file2 : fileArray) {
            if (!file2.isDirectory()) continue;
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(file2, string2, bl, list);
        }
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(File file, String string, boolean bl, List<ICOIIRIRRICCHHCCHRIHCHIROCOOHO<String, String>> list) {
        Matcher matcher = ROIROHIRIIHROCOCRCRHORIRCRRCHO.matcher(file.getName());
        if (!matcher.matches()) {
            return;
        }
        int n = this.parseInt(matcher.group(1), 0);
        File file2 = new File(file, "waypoints.txt");
        if (!file2.exists() || !file2.isFile()) {
            return;
        }
        try {
            String string2 = Files.readString(file2.toPath());
            String string3 = (bl ? "mp:" : "sp:") + string + ":" + n;
            list.add((ICOIIRIRRICCHHCCHRIHCHIROCOOHO<String, String>)ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RHOIROOICIIRHHIHICCHOCCHIOHROO((Object)string3, (Object)string2));
        }
        catch (IOException iOException) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("Waypoints", (Object)("Failed to read Xaero's waypoints file: " + file2.getPath()), iOException);
        }
    }

    private String ROHRORIOICHORHHHCRCIIRRHCCCOIR(String string, boolean bl) {
        if (bl) {
            Matcher matcher = ICIRRICOHIORICCOHHRRHOROOOOHII.matcher(string);
            return matcher.matches() ? matcher.group(1) : string;
        }
        Matcher matcher = OCIORHOIOCCOCORROICCHRRIRIHORR.matcher(string);
        return matcher.matches() ? matcher.group(1).replaceAll("%us%", "_") : string;
    }

    @Override
    protected Collection<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HIHIOORROORIICRIHCRIIHRRHIRHOR(String string, String string2) {
        String[] stringArray;
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Waypoints", (Object)("Importing waypoints from Xaero's Minimap: " + string), new Object[0]);
        if (string2 == null || string2.isEmpty()) {
            return Collections.emptyList();
        }
        String[] stringArray2 = string.split(":");
        if (stringArray2.length < 3) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("Waypoints", (Object)("Invalid name format for Xaero's waypoints: " + string), new Object[0]);
            return Collections.emptyList();
        }
        String string3 = stringArray2[0];
        String string4 = stringArray2[1];
        int n = this.parseInt(stringArray2[2], 0);
        ArrayList<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> arrayList = new ArrayList<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
        for (String string5 : stringArray = string2.split("\n")) {
            com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string5, string3, string4, n);
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null) continue;
            arrayList.add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        }
        return arrayList;
    }

    private com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, String string2, String string3, int n) {
        if (string.startsWith("#") || string.trim().isEmpty()) {
            return null;
        }
        String[] stringArray = string.split(":");
        if (stringArray.length < 8 || !stringArray[0].equals("waypoint")) {
            return null;
        }
        String string4 = stringArray[1];
        int n2 = this.parseInt(stringArray[3], 0);
        int n3 = this.parseInt(stringArray[4], 0);
        int n4 = this.parseInt(stringArray[5], 0);
        boolean bl = this.parseBoolean(stringArray[7], false);
        com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HCICOORORIORHIOHRRHCCOOOICIOCR().RHOCRHCCCHRHRCCHIRRROOHHIICHHO(string4).HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(COCRHOOHOCCIIRORRHHCRCHOHHCHCI.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(n2, n3, n4)).HRRIOCCRRHOHIRHCIHIRHHHRIORRCR(!bl).OOCICCRCRHCIHCCOHCOCHOIIHRICOH(string2 + ":" + string3).HCHOROIRRCCORHROCICIRIIROCHCHR(n).OHIHHCRIHHOROCHIIICHCRIRROORII("").IICRCIROHRRHRCCHOOOCCRHCRRRCRH(false).CIOOORRIHCCCOHOROICOCHHRRCHHOO();
        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HROICCRIHOICROORCIOHIHIRHROHII().COOIOIRIHHHIHCCHICICCHHCCHIROR().HIROCRRHOHHIHRCOHRRRIOICHOIRRC();
        return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    static {
    }
}

