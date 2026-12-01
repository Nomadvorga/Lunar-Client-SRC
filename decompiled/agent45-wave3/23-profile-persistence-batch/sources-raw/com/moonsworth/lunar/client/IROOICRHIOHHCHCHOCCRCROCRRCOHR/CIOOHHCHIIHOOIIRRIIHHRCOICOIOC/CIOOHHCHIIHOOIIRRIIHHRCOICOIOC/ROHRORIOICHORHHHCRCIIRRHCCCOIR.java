/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CCIHRCIHIIRIRCCRORROORHRRRICCC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COOCOOOHIOOOOCHRIRIRORHOHIOCHR;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.COCICIOHOOIIHHHIRCHORHIIHOHRIR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

public class ROHRORIOICHORHHHCRCIIRRHCCCOIR
implements CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    public ROHRORIOICHORHHHCRCIIRRHCCCOIR() {
        super();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, Object object, JsonObject jsonObject2) {
        if (object instanceof com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
            Object object2;
            JsonElement jsonElement;
            Map.Entry<String, JsonElement> entry3;
            Map.Entry<String, JsonElement> entry22;
            Iterator<Map.Entry<String, JsonElement>> iterator;
            com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC)object;
            if (ROHRORIOICHORHHHCRCIIRRHCCCOIR.OHICCRROROHOORIOHHOIHIHHIRCOHC("options", jsonObject2)) {
                iterator = jsonObject2.getAsJsonObject("options");
                entry22 = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(CRHICOOOCRHRIIHHOHHCRHICHIHROC.ICIRCRIHROIOOORRIRRHOCRRICIICH);
                if (entry22 != null) {
                    for (Map.Entry<String, JsonElement> entry3 : entry22.OIHRRRIICIHICCIICCICRICOCRIOOC()) {
                        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, (HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>)((Object)entry3), (JsonObject)((Object)iterator));
                    }
                }
                if (object instanceof com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HRHHIHCRCCIORIOOIIHROOIIRHIOHH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
                    void hHIICHROIRHHCIRCIIOCOOHICCRIOC2;
                    boolean i = false;
                    while (hHIICHROIRHHCIRCIIOCOOHICCRIOC2 < 50) {
                        entry3 = (int)hHIICHROIRHHCIRCIIOCOOHICCRIOC2 + "hotkey";
                        jsonElement = ((JsonObject)((Object)iterator)).get((String)((Object)entry3));
                        if (jsonElement instanceof JsonObject) {
                            object2 = (JsonObject)jsonElement;
                            this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((String)((Object)entry3), (String)((Object)entry3), (JsonObject)object2);
                            if (ROHRORIOICHORHHHCRCIIRRHCCCOIR.OHICCRROROHOORIOHHOIHIHHIRCOHC("text", (JsonObject)object2) && !ROHRORIOICHORHHHCRCIIRRHCCCOIR.OHICCRROROHOORIOHHOIHIHHIRCOHC("value", (JsonObject)object2)) {
                                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("text", "value", (JsonObject)object2, (JsonObject)object2);
                            }
                        }
                        ++hHIICHROIRHHCIRCIIOCOOHICCRIOC2;
                    }
                }
                if (object instanceof com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HRIOHIIRHHRHHCRORHHIIIICCRRICC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
                    for (Map.Entry<String, JsonElement> entry3 : ((JsonObject)((Object)iterator)).entrySet()) {
                        object2 = entry3.getKey();
                        if (!((String)object2).endsWith("Size")) continue;
                        this.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR((String)object2, (JsonObject)((Object)iterator));
                    }
                }
            }
            if (object instanceof CRRRHIIOROHIIOHRHHHRHOHIHCROHC && ROHRORIOICHORHHHCRCIIRRHCCCOIR.OHICCRROROHOORIOHHOIHIHHIRCOHC("CUSTOM_DROPPED_ITEMS", jsonObject2) && ROHRORIOICHORHHHCRCIIRRHCCCOIR.OHICCRROROHOORIOHHOIHIHHIRCOHC("options", (JsonObject)((Object)(iterator = jsonObject2.getAsJsonObject("CUSTOM_DROPPED_ITEMS"))))) {
                entry22 = ((JsonObject)((Object)iterator)).getAsJsonObject("options");
                for (Map.Entry<String, JsonElement> entry3 : new HashSet<Map.Entry<String, JsonElement>>(((JsonObject)((Object)entry22)).entrySet())) {
                    Object v;
                    object2 = entry3.getKey();
                    if (!((String)object2).endsWith("Scale") || !((v = entry3.getValue()) instanceof JsonPrimitive) || !((JsonPrimitive)(jsonElement = (JsonPrimitive)v)).isString()) continue;
                    ((JsonObject)((Object)entry22)).remove((String)object2);
                    ((JsonObject)((Object)entry22)).add((String)object2, new JsonPrimitive(Float.valueOf(Float.parseFloat(((JsonPrimitive)jsonElement).getAsString()))));
                }
            }
            if (object instanceof com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC && ROHRORIOICHORHHHCRCIIRRHCCCOIR.OHICCRROROHOORIOHHOIHIHHIRCOHC("sbCommandKeyBinds", jsonObject2)) {
                iterator = jsonObject2.getAsJsonObject("sbCommandKeyBinds");
                for (Map.Entry entry4 : ((JsonObject)((Object)iterator)).entrySet()) {
                    object2 = entry4.getValue();
                    if (!(object2 instanceof JsonObject)) continue;
                    entry3 = (JsonObject)object2;
                    this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((String)entry4.getKey(), (String)entry4.getKey(), (JsonObject)((Object)entry3));
                }
            }
            if (object instanceof com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ICIRHCORRIORIIHIHICIIIHIOROHRC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC && (iterator = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(CRHICOOOCRHRIIHHOHHCRHICHIHROC.ICIRCRIHROIOOORRIRRHOCRRICIICH)) != null) {
                for (HHIICHROIRHHCIRCIIOCOOHICCRIOC hHIICHROIRHHCIRCIIOCOOHICCRIOC2 : iterator.OIHRRRIICIHICCIICCICRICOCRIOOC()) {
                    this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, hHIICHROIRHHCIRCIIOCOOHICCRIOC2, jsonObject2);
                }
            }
            if (object instanceof com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
                for (Map.Entry<String, JsonElement> entry22 : jsonObject2.entrySet()) {
                    JsonObject jsonObject3;
                    if (!((String)entry22.getKey()).startsWith("CROSSHAIR_") || !((object2 = entry22.getValue()) instanceof JsonObject) || !((object2 = (jsonObject3 = (JsonObject)object2).get("options")) instanceof JsonObject)) continue;
                    entry3 = (JsonObject)object2;
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("help_box_open", "crosshairDraw", (JsonObject)((Object)entry3), (JsonObject)((Object)entry3));
                }
            }
        } else if (object instanceof com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
            com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 = (com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)object;
            for (Object t2 : oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.IROOOHHROICCHORCICOCRCORHIRROH()) {
                if (!(t2 instanceof HHIICHROIRHHCIRCIIOCOOHICCRIOC)) continue;
                HHIICHROIRHHCIRCIIOCOOHICCRIOC hHIICHROIRHHCIRCIIOCOOHICCRIOC3 = (HHIICHROIRHHCIRCIIOCOOHICCRIOC)t2;
                this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, hHIICHROIRHHCIRCIIOCOOHICCRIOC3, jsonObject2);
            }
        } else if (object instanceof CRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
            for (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC : OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().IROOOHHROICCHORCICOCRCORHIRROH()) {
                RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR;
                String string = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HCHOIHIRCROIOHHRHIOIOIOORRRIRC(cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
                if (!ROHRORIOICHORHHHCRCIIRRHCCCOIR.OHICCRROROHOORIOHHOIHIHHIRCOHC(string, jsonObject2) || (rHRIIIOICIOOICOHOIHHIIRORHORIR = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(CRHICOOOCRHRIIHHOHHCRHICHIHROC.ICIRCRIHROIOOORRIRRHOCRRICIICH)) == null) continue;
                JsonObject jsonObject4 = jsonObject2.getAsJsonObject(string);
                for (HHIICHROIRHHCIRCIIOCOOHICCRIOC<?> hHIICHROIRHHCIRCIIOCOOHICCRIOC4 : rHRIIIOICIOOICOHOIHHIIRORHORIR.OIHRRRIICIHICCIICCICRICOCRIOOC()) {
                    this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, hHIICHROIRHHCIRCIIOCOOHICCRIOC4, jsonObject4);
                }
            }
        } else if (object instanceof com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
            com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)object;
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, jsonObject2, (hHIICHROIRHHCIRCIIOCOOHICCRIOC, jsonObject) -> this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, (HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>)hHIICHROIRHHCIRCIIOCOOHICCRIOC, (JsonObject)jsonObject));
        }
    }

    private void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, HHIICHROIRHHCIRCIIOCOOHICCRIOC<?> hHIICHROIRHHCIRCIIOCOOHICCRIOC, JsonObject jsonObject) {
        if (hHIICHROIRHHCIRCIIOCOOHICCRIOC instanceof CCIHRCIHIIRIRCCRORROORHRRRICCC) {
            this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, hHIICHROIRHHCIRCIIOCOOHICCRIOC, jsonObject);
            if (hHIICHROIRHHCIRCIIOCOOHICCRIOC instanceof OOOIOHCCCRHHIIRHHIORRIOIRORICO) {
                JsonElement jsonElement;
                OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = (OOOIOHCCCRHHIIRHHIORRIOIRORICO)hHIICHROIRHHCIRCIIOCOOHICCRIOC;
                String string = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HHIICHROIRHHCIRCIIOCOOHICCRIOC(hHIICHROIRHHCIRCIIOCOOHICCRIOC);
                if (jsonObject.has(string) && (jsonElement = jsonObject.get(string)).isJsonObject()) {
                    JsonObject jsonObject2 = jsonElement.getAsJsonObject();
                    this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, oOOIOHCCCRHHIIRHHIORRIOIRORICO.ICOOOHHIRCHHHHCOCOOCCCICOHHHII(), jsonObject2);
                    this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, oOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRCRORIRIOOIIOORIOIRHHOICOHCO(), jsonObject2);
                    this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, oOOIOHCCCRHHIIRHHIORRIOIRORICO.OIOIORIOOIOHROOORCHHOCOCCHIIIR(), jsonObject2);
                }
            }
        } else if (hHIICHROIRHHCIRCIIOCOOHICCRIOC instanceof com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.ROHRORIOICHORHHHCRCIIRRHCCCOIR) {
            String string = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HHIICHROIRHHCIRCIIOCOOHICCRIOC(hHIICHROIRHHCIRCIIOCOOHICCRIOC);
            this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(string, hHIICHROIRHHCIRCIIOCOOHICCRIOC.getId(), jsonObject);
        } else if (hHIICHROIRHHCIRCIIOCOOHICCRIOC instanceof HRIIORRRCCIIHRRIOHOHHIHROCIOHI) {
            HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI = (HRIIORRRCCIIHRRIOHOHHIHROCIOHI)hHIICHROIRHHCIRCIIOCOOHICCRIOC;
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, hRIIORRRCCIIHRRIOHOHHIHROCIOHI, jsonObject);
        } else if (hHIICHROIRHHCIRCIIOCOOHICCRIOC instanceof COOCOOOHIOOOOCHRIRIRORHOHIOCHR) {
            String string = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HHIICHROIRHHCIRCIIOCOOHICCRIOC(hHIICHROIRHHCIRCIIOCOOHICCRIOC);
            if (ROHRORIOICHORHHHCRCIIRRHCCCOIR.OHICCRROROHOORIOHHOIHIHHIRCOHC(string, jsonObject)) {
                Object object = jsonObject.get(string).getAsString().toUpperCase();
                if (!((String)object).startsWith("KEY_")) {
                    object = "KEY_" + (String)object;
                }
                jsonObject.addProperty(string, (String)object);
            }
        } else if (hHIICHROIRHHCIRCIIOCOOHICCRIOC instanceof OCOCOCCRHCHOHCCHOROCHRHOIIIIRR && ROHRORIOICHORHHHCRCIIRRHCCCOIR.OHICCRROROHOORIOHHOIHIHHIRCOHC("text", jsonObject) && !ROHRORIOICHORHHHCRCIIRRHCCCOIR.OHICCRROROHOORIOHHOIHIHHIRCOHC("value", jsonObject)) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("text", "value", jsonObject, jsonObject);
        }
    }

    private void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(String string, String string2, JsonObject jsonObject) {
        JsonElement jsonElement;
        JsonObject jsonObject2 = new JsonObject();
        if (jsonObject.has(string) && (jsonElement = jsonObject.get(string)).isJsonObject()) {
            jsonObject = jsonElement.getAsJsonObject();
        }
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string2, "value", jsonObject, jsonObject2);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string2 + "Shift", "shift", jsonObject, jsonObject2);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string2 + "Alt", "alt", jsonObject, jsonObject2);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string2 + "Control", "control", jsonObject, jsonObject2);
        if (!jsonObject2.isEmpty()) {
            jsonObject.add(string, jsonObject2);
        }
    }

    private void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, HHIICHROIRHHCIRCIIOCOOHICCRIOC<?> hHIICHROIRHHCIRCIIOCOOHICCRIOC, JsonObject jsonObject) {
        this.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HHIICHROIRHHCIRCIIOCOOHICCRIOC(hHIICHROIRHHCIRCIIOCOOHICCRIOC), jsonObject);
    }

    private void OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(String string, JsonObject jsonObject) {
        JsonElement jsonElement;
        if (ROHRORIOICHORHHHCRCIIRRHCCCOIR.OHICCRROROHOORIOHHOIHIHHIRCOHC(string, jsonObject) && (jsonElement = jsonObject.get(string)).isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isString()) {
            try {
                double d = Double.parseDouble(jsonElement.getAsString());
                jsonObject.remove(string);
                jsonObject.addProperty(string, d);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI, JsonObject jsonObject) {
        Object object;
        String string = hRIIORRRCCIIHRRIOHOHHIHROCIOHI.getId();
        if (ROHRORIOICHORHHHCRCIIRRHCCCOIR.OHICCRROROHOORIOHHOIHIHHIRCOHC(string, jsonObject) && ((JsonElement)(object = jsonObject.get(string))).isJsonPrimitive() && ((JsonElement)object).getAsJsonPrimitive().isString()) {
            try {
                boolean bl = Boolean.parseBoolean(((JsonElement)object).getAsString());
                jsonObject.remove(string);
                jsonObject.addProperty(string, bl);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        for (HHIICHROIRHHCIRCIIOCOOHICCRIOC hHIICHROIRHHCIRCIIOCOOHICCRIOC : hRIIORRRCCIIHRRIOHOHHIHROCIOHI.ICHCCIHRRRICCCRIHCHIIRICHCIOOI()) {
            if (hHIICHROIRHHCIRCIIOCOOHICCRIOC instanceof CCIHRCIHIIRIRCCRORROORHRRRICCC) {
                this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, hHIICHROIRHHCIRCIIOCOOHICCRIOC, jsonObject);
                continue;
            }
            if (!(hHIICHROIRHHCIRCIIOCOOHICCRIOC instanceof HRIIORRRCCIIHRRIOHOHHIHROCIOHI)) continue;
            HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI2 = (HRIIORRRCCIIHRRIOHOHHIHROCIOHI)hHIICHROIRHHCIRCIIOCOOHICCRIOC;
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, hRIIORRRCCIIHRRIOHOHHIHROCIOHI2, jsonObject);
        }
    }

    private static boolean OHICCRROROHOORIOHHOIHIHHIRCOHC(String string, JsonObject jsonObject) {
        return jsonObject.has(string) && !jsonObject.get(string).isJsonNull();
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, String string2, JsonObject jsonObject, JsonObject jsonObject2) {
        if (ROHRORIOICHORHHHCRCIIRRHCCCOIR.OHICCRROROHOORIOHHOIHIHHIRCOHC(string, jsonObject)) {
            jsonObject2.add(string2, jsonObject.remove(string));
        }
    }
}

