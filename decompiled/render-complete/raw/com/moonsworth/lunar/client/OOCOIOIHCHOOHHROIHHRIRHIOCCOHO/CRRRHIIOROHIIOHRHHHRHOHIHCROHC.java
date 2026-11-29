/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.util.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.function.Consumer;
import lombok.Generated;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    private String CRRIRCOORIRIHRIRCHHCHCCRCCOIHH;

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
    }

    public void HRIIORRRCCIIHRRIOHOHHIHROCIOHI(String string2, Consumer<String> consumer) {
        JsonObject jsonObject = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RHCOIHIIRICIRRCHIIOCRRRIRRCRCO(this.CRRIRCOORIRIHRIRCHHCHCCRCCOIHH);
        if (!jsonObject.has("exp")) {
            return;
        }
        if (System.currentTimeMillis() < (long)jsonObject.get("exp").getAsInt() * 1000L) {
            consumer.accept(this.CRRIRCOORIRIHRIRCHHCHCCRCCOIHH);
            return;
        }
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string2, (String string) -> {
            this.CRRIRCOORIRIHRIRCHHCHCCRCCOIHH = string;
            consumer.accept((String)string);
        });
    }

    @Generated
    public void ROHRCOCIOHCROOHCICRRCRHIHHOIOI(String string) {
        this.CRRIRCOORIRIHRIRCHHCHCCRCCOIHH = string;
    }
}

