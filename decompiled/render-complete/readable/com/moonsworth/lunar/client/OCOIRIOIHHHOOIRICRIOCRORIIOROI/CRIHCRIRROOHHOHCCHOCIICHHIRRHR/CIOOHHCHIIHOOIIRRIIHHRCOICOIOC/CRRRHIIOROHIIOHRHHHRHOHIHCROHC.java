/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.Map;
import java.util.function.Predicate;
import org.jetbrains.annotations.Nullable;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
    }

    @Override
    public void OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(JsonElement jsonElement) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonElement.getAsJsonObject(), null);
    }

    protected void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, Predicate<String> predicate) {
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().OHIRIOCCCIHRRHHCIOIIIOCHHHHRIH();
        for (Map.Entry entry : OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RCORCIHOIIRIHOIROIOCCCCHHOCHHC().HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().entrySet()) {
            String string = ((com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.ICOIIRIRRICCHHCCHRIHCHIROCOOHO)entry.getKey()).name();
            if (!jsonObject.has(string) || !jsonObject.get(string).isJsonObject()) continue;
            JsonObject jsonObject2 = jsonObject.get(string).getAsJsonObject();
            for (HHIICHROIRHHCIRCIIOCOOHICCRIOC<?> hHIICHROIRHHCIRCIIOCOOHICCRIOC : ((CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)entry.getValue()).IROOOHHROICCHORCICOCRCORHIRROH()) {
                String string2 = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(hHIICHROIRHHCIRCIIOCOOHICCRIOC.getId(), hHIICHROIRHHCIRCIIOCOOHICCRIOC, jsonObject2);
                if (string2 == null) continue;
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject2, string2, hHIICHROIRHHCIRCIIOCOOHICCRIOC, predicate);
            }
        }
    }

    @Nullable
    private String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, HHIICHROIRHHCIRCIIOCOOHICCRIOC<?> hHIICHROIRHHCIRCIIOCOOHICCRIOC, JsonObject jsonObject) {
        if (jsonObject.has(string)) {
            return string;
        }
        String string2 = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(hHIICHROIRHHCIRCIIOCOOHICCRIOC, jsonObject::has);
        if (!string.equals(string2) && jsonObject.has(string2)) {
            return string2;
        }
        return null;
    }
}

