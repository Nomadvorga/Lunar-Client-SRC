/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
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

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string) {
        super(string, null);
    }

    @Override
    public List<ICOIIRIRRICCHHCCHRIHCHIROCOOHO<String, String>> HOOCIRHCIHOHCIRCCOIIHORHRICIHR() {
        File file = new File(OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getMcDataDir(), "journeymap/data");
        if (!file.exists() || !file.isDirectory()) {
            return Collections.emptyList();
        }
        File[] fileArray = file.listFiles();
        if (fileArray == null) {
            return Collections.emptyList();
        }
        ArrayList<ICOIIRIRRICCHHCCHRIHCHIROCOOHO<String, String>> arrayList = new ArrayList<ICOIIRIRRICCHHCCHRIHCHIROCOOHO<String, String>>();
        for (File file2 : fileArray) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(file2, arrayList);
        }
        return arrayList;
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(File file, List<ICOIIRIRRICCHHCCHRIHCHIROCOOHO<String, String>> list) {
        if (!file.isDirectory()) {
            return;
        }
        String string = file.getName();
        File[] fileArray = file.listFiles();
        if (fileArray == null) {
            return;
        }
        for (File file2 : fileArray) {
            if (!file2.isDirectory()) continue;
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(file2, string, list);
        }
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(File file, String string, List<ICOIIRIRRICCHHCCHRIHCHIROCOOHO<String, String>> list) {
        String string2 = file.getName().replaceAll("~", " ");
        File file2 = new File(file, "waypoints");
        if (!file2.exists() || !file2.isDirectory()) {
            return;
        }
        File[] fileArray = file2.listFiles();
        if (fileArray == null) {
            return;
        }
        for (File file3 : fileArray) {
            if (!file3.isFile() || !file3.getName().endsWith(".json")) continue;
            try {
                String string3 = Files.readString(file3.toPath());
                String string4 = string + ":" + string2;
                list.add((ICOIIRIRRICCHHCCHRIHCHIROCOOHO<String, String>)ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RHOIROOICIIRHHIHICCHOCCHIOHROO((Object)string4, (Object)string3));
            }
            catch (IOException iOException) {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("JourneyMap", (Object)("Failed to read waypoint file: " + file3.getPath()), iOException);
            }
        }
    }

    @Override
    protected Collection<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HIHIOORROORIICRIHCRIIHRRHIRHOR(String string, String string2) {
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("JourneyMap", (Object)("Importing waypoints from JourneyMap: " + string), new Object[0]);
        try {
            JsonObject jsonObject = JsonParser.parseString(string2).getAsJsonObject();
            return this.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(jsonObject, string);
        }
        catch (JsonParseException jsonParseException) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("JourneyMap", (Object)("Failed to parse JSON data: " + jsonParseException.getMessage()), jsonParseException);
            return Collections.emptyList();
        }
    }

    private Collection<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> CRIHCRIRROOHHOHCCHOCIICHHIRRHR(JsonObject jsonObject, String string) {
        List<String> list = List.of("name", "x", "y", "z", "dimensions");
        for (String string2 : list) {
            if (jsonObject.has(string2)) continue;
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("JourneyMap", (Object)("Skipping waypoint with missing required field: " + string2), new Object[0]);
            return Collections.emptyList();
        }
        String string3 = jsonObject.get("name").getAsString();
        float f = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject.get("x").getAsString(), 0.0f);
        float f2 = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject.get("y").getAsString(), 0.0f);
        float f3 = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject.get("z").getAsString(), 0.0f);
        boolean bl = !jsonObject.has("enable") || jsonObject.get("enable").getAsBoolean();
        JsonArray jsonArray = jsonObject.get("dimensions").getAsJsonArray();
        ArrayList<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> arrayList = new ArrayList<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
        for (JsonElement jsonElement : jsonArray) {
            String string4 = jsonElement.getAsString();
            int n = this.ICRIROOHCRHHCHROORRCROOIOOROOI(string4);
            com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HCICOORORIORHIOHRRHCCOOOICIOCR().RHOCRHCCCHRHRCCHIRRROOHHIICHHO(string3).HRRIOCCRRHOHIRHCIHIRHHHRIORRCR(bl).HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(COCRHOOHOCCIIRORRHHCRCHOHHCHCI.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(f, f2, f3)).OOCICCRCRHCIHCCOHCOCHOIIHRICOH(string).HCHOROIRRCCORHROCICIRIIROCHCHR(n).OHIHHCRIHHOROCHIIICHCRIRROORII("").IICRCIROHRRHRCCHOOOCCRHCRRRCRH(false).CIOOORRIHCCCOHOROICOCHHRRCHHOO();
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, jsonObject);
            arrayList.add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        }
        return arrayList;
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, JsonObject jsonObject) {
        if (jsonObject.has("r") && jsonObject.has("g") && jsonObject.has("b")) {
            float f = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject.get("r").getAsString(), 0.0f) / 255.0f;
            float f2 = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject.get("g").getAsString(), 0.0f) / 255.0f;
            float f3 = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject.get("b").getAsString(), 0.0f) / 255.0f;
            float f4 = jsonObject.has("a") ? this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject.get("a").getAsString(), 255.0f) / 255.0f : 1.0f;
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HROICCRIHOICROORCIOHIHIRHROHII().COOIOIRIHHHIHCCHICICCHHCCHIROR().CCHRCIIOCOOCHICHORRHRRORCHOIOH(f);
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HROICCRIHOICROORCIOHIHIRHROHII().COOIOIRIHHHIHCCHICICCHHCCHIROR().IROOICRHIOHHCHCHOCCRCROCRRCOHR(f2);
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HROICCRIHOICROORCIOHIHIRHROHII().COOIOIRIHHHIHCCHICICCHHCCHIROR().IHIHROICRRHCROCIIIOOHIIHICORIH(f3);
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HROICCRIHOICROORCIOHIHIRHROHII().COOIOIRIHHHIHCCHICICCHHCCHIROR().OCRRHOIHRICOCOOCCCCRCRRORRRIRR(f4);
        } else {
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HROICCRIHOICROORCIOHIHIRHROHII().COOIOIRIHHHIHCCHICICCHHCCHIROR().HIROCRRHOHHIHRCOHRRRIOICHOIRRC();
        }
    }
}

