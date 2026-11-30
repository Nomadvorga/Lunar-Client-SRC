/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import java.time.Instant;
import java.util.function.Consumer;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(String string) {
        super(string);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.XBOX);
    }

    @Override
    public boolean IIORHCRIRRHOOHIHIRRHCCIIIICRCO() {
        if (this.getAccessToken() == null || this.RCCHHOCOROIHORHCCCOICCHROOOHOR() == null) {
            return false;
        }
        return Instant.now().isBefore(this.RCCHHOCOROIHORHCCCOICCHROOOHOR());
    }

    @Override
    public long ORROOCRCOCOOCICHRIHOROCIHOCCCI() {
        JsonObject jsonObject = com.moonsworth.lunar.client.util.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RHCOIHIIRICIRRCHIIOCRRRIRRCRCO(this.getAccessToken());
        if (!jsonObject.has("exp")) {
            return 0L;
        }
        return (long)jsonObject.get("exp").getAsInt() * 1000L;
    }

    @Override
    public int COOROHIOHHRCIOOHROROCOHCCHOROR() {
        JsonObject jsonObject = com.moonsworth.lunar.client.util.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RHCOIHIIRICIRRCHIIOCRRRIRRCRCO(this.getAccessToken());
        if (!jsonObject.has("iat")) {
            return 0;
        }
        return jsonObject.get("iat").getAsInt();
    }

    @Override
    public void OIHIOOCCCHCCROOIHIRCOIIRRRHRCC(Consumer<CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> consumer) {
        com.moonsworth.lunar.client.util.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this, consumer);
    }
}

