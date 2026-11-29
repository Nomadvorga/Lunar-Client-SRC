/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.RRHICHRIRRRCORIIIOICHIOIROCCRO;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CCIHRCIHIIRIRCCRORROORHRRRICCC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.io.File;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;
import org.jetbrains.annotations.Nullable;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
implements OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
        this.IOHICCCIICRHRCRRRHROIHCOCIOICI();
    }

    @Override
    public File ORCHOHHRRIHOOOHIHRRHHOOROIOORR() {
        String string = String.valueOf(OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getMcDataDir()) + File.separator + "config" + File.separator;
        return new File(string, this.CHHCIHCHCHIIHOCICIICHHCRCOOOOI());
    }

    @Override
    public String CHHCIHCHCHIIHOCICIICHHCRCOOOOI() {
        return "lunar_option_overrides.json";
    }

    @Override
    public void load(JsonObject jsonObject) {
        Object object;
        JsonElement jsonElement;
        Object object2;
        Object object3;
        JsonElement jsonElement2;
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((Object)"Applying Config option overrides", new Object[0]);
        JsonElement jsonElement3 = jsonObject.get("mods");
        if (jsonElement3 != null && jsonElement3.isJsonObject()) {
            jsonElement2 = jsonElement3.getAsJsonObject();
            object3 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI();
            for (Map.Entry object4 : ((JsonObject)jsonElement2).entrySet()) {
                CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((String)object4.getKey(), (CCIHRCIHIIRIRCCRORROORHRRRICCC)object3);
                if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC == null || !((JsonElement)(object2 = (JsonElement)object4.getValue())).isJsonObject()) continue;
                jsonElement = ((JsonElement)object2).getAsJsonObject();
                this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(cRRRHIIOROHIIOHRHHHRHOHIHCROHC, (JsonObject)jsonElement);
                object = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(CRHICOOOCRHRIIHHOHHCRHICHIHROC.ICIRCRIHROIOOORRIRRHOCRRICIICH);
                if (object == null) continue;
                for (HHIICHROIRHHCIRCIIOCOOHICCRIOC<?> hHIICHROIRHHCIRCIIOCOOHICCRIOC : object.RRRIIIRIORHCIHRRORIRCOCHOCHRHC()) {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(hHIICHROIRHHCIRCIIOCOOHICCRIOC, (JsonObject)jsonElement);
                }
            }
        }
        if ((jsonElement2 = jsonObject.get("settings")) != null && jsonElement2.isJsonObject()) {
            object3 = jsonElement2.getAsJsonObject();
            Map map = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RCORCIHOIIRIHOIROIOCCCCHHOCHHC().HCCHHCIIRHOOIHCHRIHIOOIOOIHOII();
            for (Map.Entry entry : map.entrySet()) {
                object2 = ((ICOIIRIRRICCHHCCHRIHCHIROCOOHO)entry.getKey()).name();
                jsonElement = ((JsonObject)object3).get((String)object2);
                if (jsonElement == null || !jsonElement.isJsonObject()) continue;
                object = jsonElement.getAsJsonObject();
                for (HHIICHROIRHHCIRCIIOCOOHICCRIOC<?> hHIICHROIRHHCIRCIIOCOOHICCRIOC : ((CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)entry.getValue()).IROOOHHROICCHORCICOCRCORHIRROH()) {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(hHIICHROIRHHCIRCIIOCOOHICCRIOC, (JsonObject)object);
                }
            }
        }
    }

    private void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC, JsonObject jsonObject) {
        JsonElement jsonElement = jsonObject.get("enabled");
        if (jsonElement == null || !jsonElement.isJsonPrimitive()) {
            return;
        }
        cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CORCRIRHROCICICHRHCIRCIHRHCIIO(CRHICOOOCRHRIIHHOHHCRHICHIHROC.RIOIHCHHHRIHRCOOHCICOCOOHRIORI).ifPresent(cRRRHIIOROHIIOHRHHHRHOHIHCROHC2 -> cRRRHIIOROHIIOHRHHHRHOHIHCROHC2.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cRRRHIIOROHIIOHRHHHRHOHIHCROHC, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CLIENT_OVERRIDE, jsonElement.getAsBoolean()));
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HHIICHROIRHHCIRCIIOCOOHICCRIOC hHIICHROIRHHCIRCIIOCOOHICCRIOC, JsonObject jsonObject) {
        if (hHIICHROIRHHCIRCIIOCOOHICCRIOC.isHidden()) {
            return;
        }
        JsonElement jsonElement = jsonObject.get(hHIICHROIRHHCIRCIIOCOOHICCRIOC.getId());
        if (jsonElement == null) {
            return;
        }
        Optional optional = hHIICHROIRHHCIRCIIOCOOHICCRIOC.CHCHHICOCCCOCHRIHRICCOIHOIOCIO(jsonElement.getAsString());
        if (optional.isEmpty()) {
            return;
        }
        Object t2 = optional.get();
        hHIICHROIRHHCIRCIIOCOOHICCRIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(hHIICHROIRHHCIRCIIOCOOHICCRIOC, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CLIENT_OVERRIDE, t2);
        hHIICHROIRHHCIRCIIOCOOHICCRIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((Predicate<String>)null, null);
    }

    @Nullable
    private static CRRRHIIOROHIIOHRHHHRHOHIHCROHC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, CCIHRCIHIIRIRCCRORROORHRRRICCC cCIHRCIHIIRIRCCRORROORHRRRICCC) {
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = null;
        for (CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC3 : cCIHRCIHIIRIRCCRORROORHRRRICCC.IROOOHHROICCHORCICOCRCORHIRROH()) {
            if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC3.getId().equals(string)) {
                cRRRHIIOROHIIOHRHHHRHOHIHCROHC = cRRRHIIOROHIIOHRHHHRHOHIHCROHC3;
                continue;
            }
            HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI = cRRRHIIOROHIIOHRHHHRHOHIHCROHC3.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(CRHICOOOCRHRIIHHOHHCRHICHIHROC.HCOORCHIRORROCCRIHRHCHOIOOHICC);
            if (hRIIORRRCCIIHRRIOHOHHIHROCIOHI == null) continue;
            cRRRHIIOROHIIOHRHHHRHOHIHCROHC = hRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(cRRRHIIOROHIIOHRHHHRHOHIHCROHC2 -> cRRRHIIOROHIIOHRHHHRHOHIHCROHC3.getId().equals(string));
        }
        return cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
    }

    @Override
    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject jsonObject) {
    }

    @Override
    public void HHRCIRORROORRCRIICRRHCROCOHOOH() {
    }
}

