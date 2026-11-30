/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import lombok.Generated;

public class CRIHCRIRROOHHOHCCHOCIICHHIRRHR
implements OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    private final int RHHCOOCORHROHOHCOCHOIOROHICRCI;
    private int CHIICRORICRHROCOHCOHCCCIOIOOOH;
    private int ICIICRCCHRRIOROOHIIOHHHORIHORC;
    private CRRRHIIOROHIIOHRHHHRHOHIHCROHC HOHRHIOOOCROHRIICCCCHOHRCRCOHO;

    public CRIHCRIRROOHHOHCCHOCIICHHIRRHR(int n, int n2, int n3) {
        super();
        this.RHHCOOCORHROHOHCOCHOIOROHICRCI = n;
        this.CHIICRORICRHROCOHCOHCCCIOIOOOH = n2;
        this.ICIICRCCHRRIOROOHIIOHHHORIHORC = n3;
    }

    @Override
    public JsonElement provide() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("emoteId", this.RHHCOOCORHROHOHCOCHOIOROHICRCI);
        jsonObject.addProperty("slotId", this.CHIICRORICRHROCOHCOHCCCIOIOOOH);
        jsonObject.addProperty("jamId", this.ICIICRCCHRRIOROOHIIOHHHORIHORC == 0 ? null : Integer.valueOf(this.ICIICRCCHRRIOROOHIIOHHHORIHORC));
        if (this.HOHRHIOOOCROHRIICCCCHOHRCRCOHO != null) {
            jsonObject.addProperty("expireTime", this.HOHRHIOOOCROHRIICCCCHOHRCRCOHO.OHOHOHHHIRRCCROCCIHICCICRRIROR());
            if (this.HOHRHIOOOCROHRIICCCCHOHRCRCOHO.OICIORHIRHOICIHRHCOCHHORIORIII() != null) {
                jsonObject.addProperty("grantedAt", this.HOHRHIOOOCROHRIICCCCHOHRCRCOHO.IRRRCRHHIHICOIRROCROOCHIRCRHRI());
            }
        }
        return jsonObject;
    }

    @Generated
    public void HCHOIHIRCROIOHHRHIOIOIOORRRIRC(int n) {
        this.CHIICRORICRHROCOHCOHCCCIOIOOOH = n;
    }

    @Generated
    public void HHRORCOIORCORROCIRORIIOROOCOHC(int n) {
        this.ICIICRCCHRRIOROOHIIOHHHORIHORC = n;
    }

    @Generated
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        this.HOHRHIOOOCROHRIICCCCHOHRCRCOHO = cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
    }

    @Generated
    public int getEmoteId() {
        return this.RHHCOOCORHROHOHCOCHOIOROHICRCI;
    }

    @Generated
    public int getSlotId() {
        return this.CHIICRORICRHROCOHCOHCCCIOIOOOH;
    }

    @Generated
    public int getJamId() {
        return this.ICIICRCCHRRIOROOHIIOHHHORIHORC;
    }

    @Generated
    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC ROHCOHIIHHORRCHHCOIICOIIORHOOO() {
        return this.HOHRHIOOOCROHRIICCCCHOHRCRCOHO;
    }
}

