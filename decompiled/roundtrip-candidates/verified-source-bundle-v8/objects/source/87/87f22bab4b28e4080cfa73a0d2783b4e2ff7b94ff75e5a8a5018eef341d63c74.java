/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.HRIOHIIRHHRHHCRORHHIIIICCRRICC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.HOCOROROOHOOCRHOROHHCIOOHIIIRO;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import lombok.Generated;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
implements OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    private static final DateTimeFormatter ICIROOOCOIHOOHROCRCOHIIHRHRHIC = DateTimeFormatter.ofPattern("HH:mm:ss");
    private final String OIRCIIOHHRIHOICIIIORRRCCRHCHHR;
    private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HHCRCORRROORHIOIIIRHCHIHRHRIIC;
    private final String ORRHIHOROOHRRRCRIOICOORCRRIOOH;
    private final String RHIIIRHOHIROIICHOCCHRIIIIIIHOR;
    private final List<String> HOHROIRCRCIORHRIHIRIIORHIIICOR;
    private boolean ROOCHHICIICIROOIOIICRRRRRIIOHO;

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, String string) {
        super();
        this.HHCRCORRROORHIOIIIRHCHIHRHRIIC = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        this.OIRCIIOHHRIHOICIIIORRRCCRHCHHR = LocalDateTime.now().format(ICIROOOCOIHOOHROCRCOHIIHRHRHIC);
        String string2 = this.OIRCIIOHHRIHOICIIIORRRCCRHCHHR + " " + oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICHHHRROOHHHOOOHRICIOHHORRIHRI() + ": ";
        this.RHIIIRHOHIROIICHOCCHRIIIIIIHOR = string;
        this.ORRHIHOROOHRRRCRIOICOORCRRIOOH = string2 + string;
        this.HOHROIRCRCIORHRIHIRIIORHIIICOR = HOCOROROOHOOCRHOROHHCIOOHIIIRO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getTextWithoutFormattingCodes(this.ORRHIHOROOHRRRCRIOICOORCRRIOOH), 180.0f, true);
        this.ROOCHHICIICIROOIOIICRRRRRIIOHO = false;
        String string3 = this.getLines().get(0).replaceFirst(string2, "");
        this.HOHROIRCRCIORHRIHIRIIORHIIICOR.remove(0);
        this.HOHROIRCRCIORHRIHIRIIORHIIICOR.add(0, string3);
    }

    public void OCIICIRCRCOORRIOIIIRRHCOOOIHOH() {
        this.ROOCHHICIICIROOIOIICRRRRRIIOHO = true;
    }

    @Override
    public JsonElement provide() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("user", this.HHCRCORRROORHIOIIIRHCHIHRHRIIC.OHOCHHIRIOHRROOHICCRIROIIROCRR().toString());
        jsonObject.addProperty("time", this.OIRCIIOHHRIHOICIIIORRRCCRHCHHR);
        jsonObject.addProperty("message", this.RHIIIRHOHIROIICHOCCHRIIIIIIHOR);
        return jsonObject;
    }

    @Generated
    public String CIOICIIORCORICIIIIOOIOCHHORCCI() {
        return this.OIRCIIOHHRIHOICIIIORRRCCRHCHHR;
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OHRIIIRRHCIHROHICRHROCHRRORRRI() {
        return this.HHCRCORRROORHIOIIIRHCHIHRHRIIC;
    }

    @Generated
    public String RROHHIHIIROCIROCRHOHCCCHIHHRIO() {
        return this.ORRHIHOROOHRRRCRIOICOORCRRIOOH;
    }

    @Generated
    public List<String> getLines() {
        return this.HOHROIRCRCIORHRIHIRIIORHIIICOR;
    }

    @Generated
    public boolean OHRCOCRIOCORRCOOIRCOOIRICORRIH() {
        return this.ROOCHHICIICIROOIOIICRRRRRIIOHO;
    }

    static {
    }
}

