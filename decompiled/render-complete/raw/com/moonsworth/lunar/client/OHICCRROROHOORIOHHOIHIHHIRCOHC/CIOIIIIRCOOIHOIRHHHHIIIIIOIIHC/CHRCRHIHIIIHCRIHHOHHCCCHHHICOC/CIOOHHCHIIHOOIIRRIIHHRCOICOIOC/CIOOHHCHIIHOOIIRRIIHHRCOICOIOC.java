/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import lombok.Generated;

public abstract class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
implements OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    private final String CRHCRIOCICCIHHICHCHHCHOCOOOCOC;
    private final HHHIHHHCCHIORIOORIHOICHOORCOOR OOHCRORROCCRHORIRCOIICHORIOHRC;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, String string2) {
        super();
        this.CRHCRIOCICCIHHICHCHHCHOCOOOCOC = string;
        this.OOHCRORROCCRHORIRCOIICHORIOHRC = string2 == null ? null : HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", string2);
    }

    public abstract List<ICOIIRIRRICCHHCCHRIHCHIROCOOHO<String, String>> HOOCIRHCIHOHCIRCCOIIHORHRICIHR();

    public List<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> OCRHHHROOCROHHCRCROHCCRRRCRCCC() {
        List<ICOIIRIRRICCHHCCHRIHCHIROCOOHO<String, String>> list = this.HOOCIRHCIHOHCIRCCOIIHORHRICIHR();
        if (list == null || list.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> arrayList = new ArrayList<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
        for (ICOIIRIRRICCHHCCHRIHCHIROCOOHO<String, String> iCOIIRIRRICCHHCCHRIHCHIROCOOHO : list) {
            try {
                Collection<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> collection = this.HHOROIOROHOCRHCRCCCHORRCIORIRI((String)iCOIIRIRRICCHHCCHRIHCHIROCOOHO.RIHRHOHHOORHCHOOHICRRHRRCICCRI, (String)iCOIIRIRRICCHHCCHRIHCHIROCOOHO.ROHICRCORCHCHIIHHOROIORIRRCIIO);
                if (collection == null) continue;
                arrayList.addAll(collection);
            }
            catch (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("Waypoints", (Object)("Failed to decode waypoint data from " + (String)iCOIIRIRRICCHHCCHRIHCHIROCOOHO.RIHRHOHHOORHCHOOHICRRHRRCICCRI + ": " + cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getMessage()), new Object[0]);
            }
        }
        return arrayList;
    }

    public Collection<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HHOROIOROHOCRHCRCCCHORRCIORIRI(@Nullable String string, String string2) {
        if (string2 == null || string2.trim().isEmpty()) {
            return Collections.emptyList();
        }
        try {
            Collection<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> collection = this.HIHIOORROORIICRIHCRIIHRRHIRHOR(string, string2);
            return collection != null ? collection : Collections.emptyList();
        }
        catch (Exception exception) {
            throw new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("Failed to decode waypoint data: " + exception.getMessage(), exception);
        }
    }

    protected abstract Collection<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HIHIOORROORIICRIHCRIIHRRHIRHOR(@Nullable String var1, String var2);

    protected int parseInt(String string, int n) {
        try {
            return string != null ? Integer.parseInt(string.trim()) : n;
        }
        catch (NumberFormatException numberFormatException) {
            return n;
        }
    }

    protected float CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string, float f) {
        try {
            return string != null ? Float.parseFloat(string.trim()) : f;
        }
        catch (NumberFormatException numberFormatException) {
            return f;
        }
    }

    protected boolean parseBoolean(String string, boolean bl) {
        String string2;
        if (string == null) {
            return bl;
        }
        return switch (string2 = string.trim().toLowerCase()) {
            case "true", "1", "yes", "enabled" -> true;
            case "false", "0", "no", "disabled" -> false;
            default -> bl;
        };
    }

    protected int ICRIROOHCRHHCHROORRCROOIOOROOI(String string) {
        if (string == null) {
            return 0;
        }
        String string2 = string.toLowerCase();
        if (string2.contains("nether") || string2.equals("-1")) {
            return -1;
        }
        if (string2.contains("end") || string2.equals("1")) {
            return 1;
        }
        return 0;
    }

    protected String HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(String string, boolean bl) {
        if (string == null || string.trim().isEmpty()) {
            return bl ? "mp:unknown" : "sp:unknown";
        }
        String string2 = string.trim();
        if (bl) {
            return "mp:" + string2;
        }
        return "sp:" + string2;
    }

    @Override
    public JsonElement provide() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("name", this.CRHCRIOCICCIHHICHCHHCHOCOOOCOC);
        if (this.OOHCRORROCCRHORIRCOIICHORIOHRC != null) {
            jsonObject.addProperty("icon", this.OOHCRORROCCRHORIRCOIICHORIOHRC.bridge$getPath());
        }
        return jsonObject;
    }

    @Generated
    public String getName() {
        return this.CRHCRIOCICCIHHICHCHHCHOCOOOCOC;
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends IOException {
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string) {
            super(string);
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, Throwable throwable) {
            super(string, throwable);
        }
    }
}

