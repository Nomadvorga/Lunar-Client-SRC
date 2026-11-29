/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC;

import com.google.gson.JsonObject;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.List;
import lombok.Generated;

public class COCIOCRRHIIRIROIHICIROOIIHCHIR
implements CRIHCRIRROOHHOHCCHOCIICHHIRRHR {
    private final String HHCHRCHCOIICHOCOOROCRCCCOOCOIO;
    private final String RHOICHRRRORCCOCCCOOROIRCICHORC;
    private final String CIRORORCHIHCHRHRHHRCHCICCOIOOO;
    private final List<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> RIHOICIIIOCCOIRHOROROHHCIOCOIR;
    private JsonObject RIOCORHOICCHIIIIOHIROCHOIIHHHO;

    public boolean IHRCROIRORRHHIHOOOCCIIOIHROOOI() {
        return this.HHCHRCHCOIICHOCOOROCRCCCOOCOIO != null && this.RHOICHRRRORCCOCCCOOROIRCICHORC != null;
    }

    public void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(JsonObject jsonObject) {
        this.RIOCORHOICCHIIIIOHIROCHOIIHHHO = jsonObject;
    }

    @Override
    public void load(JsonObject jsonObject) {
        JsonObject jsonObject2 = new JsonObject();
        if (jsonObject.isJsonObject() && jsonObject.has("keybinds")) {
            jsonObject2 = jsonObject.get("keybinds").getAsJsonObject();
        }
        this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(jsonObject2);
    }

    @Override
    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject jsonObject) {
        String string = this.HRRORIROCROOHCHOOOROIRHRRORCOH();
        if (string != null) {
            JsonObject jsonObject2 = new JsonObject();
            for (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO : OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getGameSettings().bridge$getKeyBindings()) {
                if (!oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$getCategory().equals(string)) continue;
                jsonObject2.addProperty(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$getUntranslatedKeyDescription(), oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$getKey().name());
            }
            if (!jsonObject2.isEmpty()) {
                jsonObject.add("keybinds", jsonObject2);
            }
            this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(jsonObject2);
        }
    }

    @Generated
    public String OCHHHRRIOHCHCOCHRHRIRICORIIORR() {
        return this.HHCHRCHCOIICHOCOOROCRCCCOOCOIO;
    }

    @Generated
    public String HRRORIROCROOHCHOOOROIRHRRORCOH() {
        return this.RHOICHRRRORCCOCCCOOROIRCICHORC;
    }

    @Generated
    public String COIOCOHHHORCRHOCHHRHCOIIOHHRRR() {
        return this.CIRORORCHIHCHRHRHHRCHCICCOIOOO;
    }

    @Generated
    public List<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> CCRIRCCIRROOCROOCROROHIROCRCOH() {
        return this.RIHOICIIIOCCOIRHOROROHHCIOCOIR;
    }

    @Generated
    public JsonObject HHROIORHOIOIROOCHCHHRCICRHOCCC() {
        return this.RIOCORHOICCHIIIIOHIROCHOIIHHHO;
    }

    @Generated
    public COCIOCRRHIIRIROIHICIROOIIHCHIR(String string, String string2, String string3, List<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> list, JsonObject jsonObject) {
        super();
        this.HHCHRCHCOIICHOCOOROCRCCCOOCOIO = string;
        this.RHOICHRRRORCCOCCCOOROIRCICHORC = string2;
        this.CIRORORCHIHCHRHRHHRCHCICCOIOOO = string3;
        this.RIHOICIIIOCCOIRHOROROHHCIOCOIR = list;
        this.RIOCORHOICCHIIIIOHIROCHOIIHHHO = jsonObject;
    }
}

