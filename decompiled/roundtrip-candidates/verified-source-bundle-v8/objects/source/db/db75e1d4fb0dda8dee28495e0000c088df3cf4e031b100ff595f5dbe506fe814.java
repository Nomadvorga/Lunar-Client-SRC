/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private JsonArray HIHHOCORHHRHROHROIOCHIIIIOCROI = new JsonArray();
    private JsonArray CRHIRIOIIROICIICCIIOIHCRRCHIRR = new JsonArray();
    private JsonArray IOIHRHHOOHHCIORCCHOICIRRORRIOC = new JsonArray();

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        JsonObject jsonObject = new JsonObject();
        String string2 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.asMojangType();
        int n = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getCount();
        JsonArray jsonArray = new JsonArray();
        for (int i = 0; i < n; ++i) {
            jsonArray.add(0);
        }
        jsonObject.addProperty("name", string);
        jsonObject.addProperty("type", string2);
        jsonObject.addProperty("count", n);
        jsonObject.add("values", jsonArray);
        this.CRHIRIOIIROICIICCIIOIHCRRCHIRR.add(jsonObject);
        return this;
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HCIRIRCRCHROCCHHCCRHCOICCROCCR(String string) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("name", string);
        this.HIHHOCORHHRHROHROIOCHIIIIOCROI.add(jsonObject);
        return this;
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OOCIIROHICCOCOOCIIOCOHCHOIRIIH(String string) {
        this.IOIHRHHOOHHCIORCCHOICIRRORRIOC.add(string);
        return this;
    }

    public JsonObject CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR, HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR2) {
        JsonObject jsonObject = new JsonObject();
        String string = OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 26 ? hHHIHHHCCHIORIOORIHOICHOORCOOR.toString() : hHHIHHHCCHIORIOORIHOICHOORCOOR.bridge$getPath();
        String string2 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 26 ? hHHIHHHCCHIORIOORIHOICHOORCOOR2.toString() : hHHIHHHCCHIORIOORIHOICHOORCOOR2.bridge$getPath();
        jsonObject.addProperty("vertex", string);
        jsonObject.addProperty("fragment", string2);
        jsonObject.add("samplers", this.HIHHOCORHHRHROHROIOCHIIIIOCROI);
        jsonObject.add("uniforms", this.CRHIRIOIIROICIICCIIOIHCRRCHIRR);
        jsonObject.add("attributes", this.IOIHRHHOOHHCIORCCHOICIRRORRIOC);
        return jsonObject;
    }
}

