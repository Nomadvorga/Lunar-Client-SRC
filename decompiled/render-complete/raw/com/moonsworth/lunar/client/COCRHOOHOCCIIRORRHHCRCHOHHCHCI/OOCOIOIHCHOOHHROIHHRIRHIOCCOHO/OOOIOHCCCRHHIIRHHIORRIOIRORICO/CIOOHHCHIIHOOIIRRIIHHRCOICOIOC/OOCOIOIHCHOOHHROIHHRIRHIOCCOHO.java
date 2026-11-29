/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.COIRICIRIIORIRCORHOHICHOHHHRHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import org.jetbrains.annotations.Nullable;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
implements CIOOHHCHIIHOOIIRRIIHHRCOICOIOC,
CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    @Override
    @Nullable
    public JsonElement IRHOORHHHHOHCCCHORHCICHIIHHCII() {
        return null;
    }

    @Override
    public JsonElement provide() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("title", this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO("reportABug", new Object[0]));
        jsonObject.addProperty("shortDescription", this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO("shortDescriptionChars", new Object[0]));
        jsonObject.addProperty("description", this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO("description", new Object[0]));
        JsonArray jsonArray = new JsonArray();
        for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.values()) {
            jsonArray.add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.toString());
        }
        jsonObject.add("categories", jsonArray);
        return jsonObject;
    }

    @Override
    public String getLanguagePath() {
        return "gui.bug";
    }
}

