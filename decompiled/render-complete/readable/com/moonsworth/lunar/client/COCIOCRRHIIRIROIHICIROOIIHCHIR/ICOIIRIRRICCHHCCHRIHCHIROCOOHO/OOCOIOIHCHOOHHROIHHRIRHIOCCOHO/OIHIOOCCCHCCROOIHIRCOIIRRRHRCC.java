/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RRIIHIRHRCOROIRHHIRRIROHCOCRRH;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import com.moonsworth.lunar.client.util.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;

public class OIHIOOCCCHCCROOIHIRCOIIRRRHRCC
extends RRIIHIRHRCOROIRHHIRRIROHCOCRRH {
    public OIHIOOCCCHCCROOIHIRCOIIRRRHRCC(@CCCCROOICIHRIRRCOOHHRROHOHOOIH(ICCOICCHHHCRRRCCOIIRRCIORIOOHO=CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING) String string, String string2) {
        super(string, string2);
        this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.PLAYERS);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public JsonElement provide() {
        Object object;
        JsonObject jsonObject;
        JsonObject jsonObject2 = super.provide().getAsJsonObject();
        JsonArray jsonArray = new JsonArray();
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.HIRRCRCOOCOCCIIHOOIOCCIICIRROO() != null) {
            for (CRRRHIIOROHIIOHRHHHRHOHIHCROHC object2 : OCCCRIOCCCOCOHHROCOICRIIHCICIC.HIRRCRCOOCOCCIIHOOIOCCIICIRROO().bridge$getPlayerEntities()) {
                jsonObject = new JsonObject();
                jsonObject.addProperty("name", ICOIIRIRRICCHHCCHRIHCHIROCOOHO.stripColor(object2.bridge$getName()).isBlank() ? object2.bridge$getUniqueID().toString() : object2.bridge$getName());
                jsonObject.addProperty("uuid", object2.bridge$getUniqueID().toString());
                jsonArray.add(jsonObject);
            }
        }
        if (!((String)this.get()).isEmpty() && !((String)this.get()).contains("-")) {
            void var4_9;
            String string;
            object = null;
            try {
                object = IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.ICRHICRHRIOHRORRIHIIHOIIROIOHC(Integer.parseInt((String)this.get()));
            }
            catch (Exception exception) {
                CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Rewind", (Object)"Failed to get entity name for ID: %s %s", this.get(), exception.getMessage());
            }
            if (object == null) {
                object = "Entity";
            }
            if ((string = (String)this.get()).length() > 3) {
                String string2 = string.substring(string.length() - 3);
            }
            jsonObject = new JsonObject();
            jsonObject.addProperty("name", (String)object + " (" + (String)var4_9 + ")");
            jsonObject.addProperty("uuid", (String)this.get());
            jsonObject.addProperty("noAvatar", true);
            jsonArray.add(jsonObject);
        }
        jsonObject2.add("players", jsonArray);
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH() != null) {
            object = new JsonObject();
            ((JsonObject)object).addProperty("name", ICOIIRIRRICCHHCCHRIHCHIROCOOHO.stripColor(OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().bridge$getName()).isBlank() ? OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().bridge$getUniqueID().toString() : OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().bridge$getName());
            ((JsonObject)object).addProperty("uuid", OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().bridge$getUniqueID().toString());
            jsonObject2.add("player", (JsonElement)object);
        }
        return jsonObject2;
    }
}

