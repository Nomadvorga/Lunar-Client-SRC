/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import lombok.Generated;

public class RHRIIIOICIOOICOHOIHHIIRORHORIR
implements CRIHCRIRROOHHOHCCHOCIICHHIRRHR,
CRHICOOOCRHRIIHHOHHCRHICHIHROC {
    private float IRCCRICRRHOOHIRHOHRCOICOOOORCR;
    private float OIICICICORCHCRRHIRHOROHOHIIRHO;
    private int RIIIIOOIHRIROOICRROHCHCHOOOCRC;
    private boolean reset;

    public RHRIIIOICIOOICOHOIHHIIRORHORIR() {
        super();
    }

    @Override
    public void load(JsonObject jsonObject) {
        JsonElement jsonElement = jsonObject.get("panelIndex");
        if (jsonElement != null && !jsonElement.isJsonNull()) {
            this.RHOIROOICIIRHHIHICCHOCCHIOHROO(jsonElement.getAsInt());
        } else {
            this.RHOIROOICIIRHHIHICCHOCCHIOHROO(0);
        }
    }

    @Override
    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject jsonObject) {
        int n = this.ICCRCIICRIRHRCHHIROIOOCOCOCIRC();
        if (n != 0) {
            jsonObject.addProperty("panelIndex", n);
        }
    }

    @Override
    @Generated
    public float OCOHRIHHOIHIRIROIOHHHROCRRCIRO() {
        return this.IRCCRICRRHOOHIRHOHRCOICOOOORCR;
    }

    @Override
    @Generated
    public float CCCCOHRIRCHCHHOOOCICCIRCHIICOC() {
        return this.OIICICICORCHCRRHIRHOROHOHIIRHO;
    }

    @Override
    @Generated
    public int ICCRCIICRIRHRCHHIROIOOCOCOCIRC() {
        return this.RIIIIOOIHRIROOICRROHCHCHOOOCRC;
    }

    @Override
    @Generated
    public boolean IRIRROOIHIHIRRCIRHHHIICHCOORHC() {
        return this.reset;
    }

    @Override
    @Generated
    public void HHOROIOROHOCRHCRCCCHORRCIORIRI(float f) {
        this.IRCCRICRRHOOHIRHOHRCOICOOOORCR = f;
    }

    @Override
    @Generated
    public void HIHIOORROORIICRIHCRIIHRRHIRHOR(float f) {
        this.OIICICICORCHCRRHIRHOROHOHIIRHO = f;
    }

    @Override
    @Generated
    public void RHOIROOICIIRHHIHICCHOCCHIOHROO(int n) {
        this.RIIIIOOIHRIROOICRROHCHCHOOOCRC = n;
    }

    @Override
    @Generated
    public void IIOCHICCOCIOOHOOIRIROHRHHIOIHH(boolean bl) {
        this.reset = bl;
    }
}

