/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.util.UUID;
import javax.annotation.Nullable;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
implements OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    private final boolean RHOROIOOIIHHHICCIROCOCHRCIRIIC;
    private final UUID CCOIRCROOOHROCORHICHRIIRIHRIRI;
    private final String IHCCIIIORCCOORIROIRRROIRRRRRRR;
    private final String CHCHOHHRIICCHROIOORRHHRROOIORH;

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(@Nullable UUID uUID, String string, String string2, boolean bl) {
        super();
        this.CCOIRCROOOHROCORHICHRIIRIHRIRI = uUID;
        this.IHCCIIIORCCOORIROIRRROIRRRRRRR = string;
        this.CHCHOHHRIICCHROIOORRHHRROOIORH = string2;
        this.RHOROIOOIIHHHICCIROCOCHRCIRIIC = bl;
    }

    @Override
    public JsonElement provide() {
        JsonObject jsonObject = new JsonObject();
        if (this.RHOROIOOIIHHHICCIROCOCHRCIRIIC) {
            jsonObject.addProperty("anonymous", true);
        } else if (this.CCOIRCROOOHROCORHICHRIIRIHRIRI != null && this.CCOIRCROOOHROCORHICHRIIRIHRIRI.getLeastSignificantBits() != 0L && this.CCOIRCROOOHROCORHICHRIIRIHRIRI.getMostSignificantBits() != 0L) {
            jsonObject.addProperty("uuid", this.CCOIRCROOOHROCORHICHRIIRIHRIRI.toString());
            jsonObject.addProperty("username", this.IHCCIIIORCCOORIROIRRROIRRRRRRR);
        }
        jsonObject.addProperty("message", this.CHCHOHHRIICCHROIOORRHHRROOIORH);
        return jsonObject;
    }
}

