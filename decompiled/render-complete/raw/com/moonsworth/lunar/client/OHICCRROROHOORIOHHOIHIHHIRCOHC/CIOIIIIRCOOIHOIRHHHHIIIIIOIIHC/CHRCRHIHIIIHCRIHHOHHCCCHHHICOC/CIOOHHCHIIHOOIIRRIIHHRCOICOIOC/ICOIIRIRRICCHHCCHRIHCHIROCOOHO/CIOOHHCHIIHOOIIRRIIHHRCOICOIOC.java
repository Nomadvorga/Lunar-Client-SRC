/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

import com.moonsworth.lunar.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.COCRHOOHOCCIIRORRHHCRCHOHHCHCI;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private static final Pattern CIHOCHHIHRRRCRRHCOOIICIOOOIOOR = Pattern.compile("^(\\d{1,3}\\.){3}\\d{1,3}$");
    private static final Pattern ROIHCRIORRHRIOIORCOIORCIIIICCR = Pattern.compile("^[a-zA-Z0-9][-a-zA-Z0-9.]*\\.[a-zA-Z]{2,}$");

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string) {
        super(string, null);
    }

    @Override
    public List<ICOIIRIRRICCHHCCHRIHCHIROCOOHO<String, String>> HOOCIRHCIHOHCIRCCOIIHORHRICIHR() {
        File file2 = new File(OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getMcDataDir(), "voxelmap");
        if (!file2.exists() || !file2.isDirectory()) {
            return Collections.emptyList();
        }
        File[] fileArray = file2.listFiles(file -> file.getName().endsWith(".points"));
        if (fileArray == null) {
            return Collections.emptyList();
        }
        ArrayList<ICOIIRIRRICCHHCCHRIHCHIROCOOHO<String, String>> arrayList = new ArrayList<ICOIIRIRRICCHHCCHRIHCHIROCOOHO<String, String>>();
        for (File file3 : fileArray) {
            try {
                String string = Files.readString(file3.toPath());
                arrayList.add((ICOIIRIRRICCHHCCHRIHCHIROCOOHO<String, String>)ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RHOIROOICIIRHHIHICCHOCCHIOHROO((Object)file3.getName(), (Object)string));
            }
            catch (IOException iOException) {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("Waypoints", (Object)("Failed to read VoxelMap file: " + file3.getPath()), iOException);
            }
        }
        return arrayList;
    }

    @Override
    protected Collection<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HIHIOORROORIICRIHCRIIHRRHIRHOR(String string, String string2) {
        String[] stringArray;
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Waypoints", (Object)("Importing waypoints from VoxelMap: " + string), new Object[0]);
        if (string2 == null || string2.trim().isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> arrayList = new ArrayList<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
        for (String string3 : stringArray = string2.split("\n")) {
            com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
            if (!string3.startsWith("name:") || (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = this.IRIRRICCOHORHCCCIIOHOOCOIIROHI(string3, string)) == null) continue;
            arrayList.add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        }
        return arrayList;
    }

    private com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IRIRRICCOHORHCCCIIOHOOCOIIROHI(String string, String string2) {
        Map<String, String> map = this.HRORHIIHIOIHHOHHHOHIIIHIIOHOIR(string);
        List<String> list = List.of("name", "x", "y", "z", "dimensions");
        for (String string3 : list) {
            if (map.containsKey(string3)) continue;
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("Waypoints", (Object)("Skipping waypoint with missing required field: " + string3), new Object[0]);
            return null;
        }
        String string4 = map.get("name");
        int n = this.parseInt(map.get("x"), 0);
        int n2 = this.parseInt(map.get("y"), 0);
        int n3 = this.parseInt(map.get("z"), 0);
        boolean bl = this.parseBoolean(map.get("enabled"), true);
        String string5 = map.get("dimensions").toLowerCase();
        int n4 = this.ICRIROOHCRHHCHROORRCROOIOOROOI(string5);
        String string6 = map.getOrDefault("world", "");
        String string7 = this.ORORCHIIIRCCOCHHHROIRIOIOICIRH(string2.replace(".points", ""));
        com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HCICOORORIORHIOHRRHCCOOOICIOCR().RHOCRHCCCHRHRCCHIRRROOHHIICHHO(string4).HRRIOCCRRHOHIRHCIHIRHHHRIORRCR(bl).HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(COCRHOOHOCCIIRORRHHCRCHOHHCHCI.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(n, n2, n3)).OOCICCRCRHCIHCCOHCOCHOIIHRICOH(string7).HCHOROIRRCCORHROCICIRIIROCHCHR(n4).OHIHHCRIHHOROCHIIICHCRIRROORII(string6).IICRCIROHRRHRCCHOOOCCRHCRRRCRH(false).CIOOORRIHCCCOHOROICOCHHRRCHHOO();
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, map);
        return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    private Map<String, String> HRORHIIHIOIHHOHHHOHIIIHIIOHOIR(String string) {
        String[] stringArray;
        HashMap<String, String> hashMap = new HashMap<String, String>();
        for (String string2 : stringArray = string.split(",")) {
            int n = string2.indexOf(58);
            if (n <= 0) continue;
            String string3 = string2.substring(0, n);
            String string4 = string2.substring(n + 1).replaceAll("~comma~", ",");
            hashMap.put(string3, string4);
        }
        return hashMap;
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, Map<String, String> map) {
        if (map.containsKey("red") && map.containsKey("green") && map.containsKey("blue")) {
            float f = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(map.get("red"), 1.0f);
            float f2 = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(map.get("green"), 1.0f);
            float f3 = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(map.get("blue"), 1.0f);
            float f4 = map.containsKey("alpha") ? this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(map.get("alpha"), 1.0f) : 1.0f;
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HROICCRIHOICROORCIOHIHIRHROHII().COOIOIRIHHHIHCCHICICCHHCCHIROR().CCHRCIIOCOOCHICHORRHRRORCHOIOH(f);
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HROICCRIHOICROORCIOHIHIRHROHII().COOIOIRIHHHIHCCHICICCHHCCHIROR().IROOICRHIOHHCHCHOCCRCROCRRCOHR(f2);
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HROICCRIHOICROORCIOHIHIRHROHII().COOIOIRIHHHIHCCHICICCHHCCHIROR().IHIHROICRRHCROCIIIOOHIIHICORIH(f3);
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HROICCRIHOICROORCIOHIHIRHROHII().COOIOIRIHHHIHCCHICICCHHCCHIROR().OCRRHOIHRICOCOOCCCCRCRRORRRIRR(f4);
        } else {
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HROICCRIHOICROORCIOHIHIRHROHII().COOIOIRIHHHIHCCHICICCHHCCHIROR().HIROCRRHOHHIHRCOHRRRIOICHOIRRC();
        }
    }

    private String ORORCHIIIRCCOCHHHROIRIOIOICIRH(String string) {
        String string2 = string.trim();
        if (CIHOCHHIHRRRCRRHCOOIICIOOOIOOR.matcher(string2).matches()) {
            return "mp:" + string2;
        }
        if (ROIHCRIORRHRIOIORCOIORCIIIICCR.matcher(string2).matches()) {
            return "mp:" + string2;
        }
        return "sp:" + string2;
    }

    static {
    }
}

