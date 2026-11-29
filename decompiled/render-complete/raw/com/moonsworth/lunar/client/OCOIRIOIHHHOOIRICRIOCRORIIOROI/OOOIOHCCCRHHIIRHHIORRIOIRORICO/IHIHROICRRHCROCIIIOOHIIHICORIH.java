/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.util.HashMap;
import java.util.Map;
import lombok.Generated;

public class IHIHROICRRHCROCIIIOOHIIHICORIH
extends CRRRHIIOROHIIOHRHHHRHOHIHCROHC<String, JsonObject>
implements OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    private final com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC HOCOICIICCRCHOOROIHROIOHCCROIR = new com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC();

    public IHIHROICRRHCROCIIIOOHIIHICORIH() {
        super();
    }

    @Override
    protected Map<String, JsonObject> RCRROOHROIHRCRIOHRRIRICOCHIHRI() {
        return new HashMap<String, JsonObject>();
    }

    @Override
    public String CHHCIHCHCHIIHOCICIICHHCRCOOOOI() {
        return "ui-state.json";
    }

    @Override
    public void init() {
        super.init();
        this.IOHICCCIICRHRCRRRHROIHCOCIOICI();
    }

    @Override
    public void load(JsonObject jsonObject) {
        this.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().clear();
        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
            if (!entry.getValue().isJsonObject()) continue;
            this.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().put(entry.getKey(), entry.getValue().getAsJsonObject());
        }
        this.HOOHRRICRHIOROOCOHRHOOOCIIRIOI();
    }

    @Override
    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject jsonObject) {
        for (Map.Entry entry : this.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().entrySet()) {
            jsonObject.add((String)entry.getKey(), (JsonElement)entry.getValue());
        }
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, Double d, Double d2, Double d3, Double d4, Boolean bl, Boolean bl2) {
        JsonObject jsonObject;
        if (string == null || string.isBlank()) {
            return;
        }
        JsonObject jsonObject2 = this.ROORRCOORHCIRCORROHHIHHRRROIHC("windows");
        JsonObject jsonObject3 = jsonObject = jsonObject2.has(string) && jsonObject2.get(string).isJsonObject() ? jsonObject2.getAsJsonObject(string).deepCopy() : new JsonObject();
        if (d != null) {
            jsonObject.addProperty("width", d);
        }
        if (d2 != null) {
            jsonObject.addProperty("height", d2);
        }
        if (d3 != null) {
            jsonObject.addProperty("x", d3);
        }
        if (d4 != null) {
            jsonObject.addProperty("y", d4);
        }
        if (bl != null) {
            jsonObject.addProperty("fullscreen", bl);
        }
        if (bl2 != null) {
            jsonObject.addProperty("shown", bl2);
        }
        jsonObject2.add(string, jsonObject);
        this.HHRCIRORROORRCRIICRRHCROCOHOOH();
        this.HOOHRRICRHIOROOCOHRHOOOCIIRIOI();
    }

    public void HHRORCOIORCORROCIRORIIOROOCOHC(String string, String string2) {
        if (string == null || string.isBlank()) {
            return;
        }
        JsonObject jsonObject = this.ROORRCOORHCIRCORROHHIHHRRROIHC("sorts");
        jsonObject.addProperty(string, string2);
        this.HHRCIRORROORRCRIICRRHCROCOHOOH();
        this.HOOHRRICRHIOROOCOHRHOOOCIIRIOI();
    }

    public void RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(JsonObject jsonObject) {
        if (jsonObject == null) {
            return;
        }
        this.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().put("quickNavigation", jsonObject);
        this.HHRCIRORROORRCRIICRRHCROCOHOOH();
        this.HOOHRRICRHIOROOCOHRHOOOCIIRIOI();
    }

    private JsonObject ROORRCOORHCIRCORROHHIHHRRROIHC(String string2) {
        return this.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().computeIfAbsent(string2, string -> new JsonObject());
    }

    private void HOOHRRICRHIOROOCOHRHOOOCIIRIOI() {
        for (Map.Entry entry : this.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().entrySet()) {
            this.HOCOICIICCRCHOOROIHROIOHCCROIR.CRIHCRIRROOHHOHCCHOCIICHHIRRHR((String)entry.getKey(), ((JsonObject)entry.getValue()).deepCopy());
        }
    }

    @Generated
    public com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC OIHORHCRHIIHROHCIHIIIICCRIOORI() {
        return this.HOCOICIICCRCHOOROIHROIOHCCROIR;
    }
}

