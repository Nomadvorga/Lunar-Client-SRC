/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jspecify.annotations.Nullable
 */
package com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CICIOCIOOCROCIORCRHOHHRRIOOHHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.CROHIIIHCIROOIIIRHORHOIIHOICHO;
import org.jspecify.annotations.Nullable;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
implements CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, Object object, JsonObject jsonObject) {
        if (object instanceof com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCIOHOHIHCHRRCORCCHRICCRRHICII.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
            com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCIOHOHIHCHRRCORCCHRICCRRHICII.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCIOHOHIHCHRRCORCCHRICCRRHICII.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)object;
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, jsonObject);
        } else if (object instanceof CRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
            this.IHCIOIHHOIIRHHRCCCICOHCCRHOHCI(jsonObject);
        } else if (object instanceof com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.COIRICIRIIORIRCORHOHICHOHHHRHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
            this.CROHOCIHCIORCIRRCHOHHRORIOHRHH(jsonObject);
        } else if (object instanceof com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
            com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 = (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)object;
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2, jsonObject);
        }
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCIOHOHIHCHRRCORCCHRICCRRHICII.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, JsonObject jsonObject) {
        if (jsonObject.has("options")) {
            JsonObject jsonObject2 = jsonObject.getAsJsonObject("options");
            String string = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HHIICHROIRHHCIRCIIOCOOHICCRIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CROHCOCCRHIRCCOCHCRCIHOHIHCHOC());
            String string2 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HHIICHROIRHHCIRCIIOCOOHICCRIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COOCHCIRRRCRHHRCHROIIRRRRRHHOO());
            if (!jsonObject2.has(string) && jsonObject2.has(string2)) {
                jsonObject2.add(string, jsonObject2.get(string2));
            }
        }
    }

    private void IHCIOIHHOIIRHHRCCCICOHCCRHOHCI(JsonObject jsonObject) {
        Double d;
        JsonObject jsonObject2;
        if (jsonObject.has("options") && (jsonObject2 = jsonObject.getAsJsonObject("options")).has("scale") && (d = this.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(jsonObject2, "scale")) != null) {
            jsonObject2.addProperty("childScale", d);
        }
    }

    private void CROHOCIHCIORCIRRCHOHHRORIOHRHH(JsonObject jsonObject) {
        boolean bl;
        JsonObject jsonObject2;
        if (jsonObject.has("options") && !(jsonObject2 = jsonObject.getAsJsonObject("options")).has("hudStyle") && jsonObject2.has("useLegacyStyle") && (bl = jsonObject2.remove("useLegacyStyle").getAsBoolean())) {
            jsonObject2.addProperty("hudStyle", "legacy");
        }
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2, JsonObject jsonObject) {
        Object object;
        if (!jsonObject.has("options")) {
            return;
        }
        JsonObject jsonObject2 = jsonObject.remove("options").getAsJsonObject();
        String string = null;
        if (jsonObject.has("custom_crosshair")) {
            string = jsonObject.remove("custom_crosshair").getAsString();
        }
        String string2 = "crosshairColorVanilla";
        if (jsonObject2.has("crosshairColor")) {
            string2 = jsonObject2.remove("crosshairColor").getAsString();
        }
        jsonObject2.addProperty(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HHIICHROIRHHCIRCIIOCOOHICCRIOC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.IHOCCRCOCORHCCHCIOCHCHRRCICORO.RRIICIRRRHHCCRRRRRROCOCIROORCR()), "crosshairColorVanilla".equals(string2));
        if (jsonObject2.has("crosshairSize") && (object = this.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(jsonObject2, "crosshairSize")) != null) {
            jsonObject2.addProperty("crosshairWidth", ((Double)object).intValue());
            jsonObject2.addProperty("crosshairHeight", ((Double)object).intValue());
        }
        if (jsonObject2.has("crosshairThickness") && (object = this.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(jsonObject2, "crosshairThickness")) != null) {
            jsonObject2.addProperty("dotSize", ((Double)object).intValue() * 3);
        }
        object = CROHIIIHCIROOIIIRHORHOIIHOICHO.RRIRRIHICRHRRHORRCIRIRRCRHHROR(jsonObject2, "friendlyColor");
        JsonObject jsonObject3 = CROHIIIHCIROOIIIRHORHOIIHOICHO.RRIRRIHICRHRRHORRCIRIRRCRHHROR(jsonObject2, "enemyColor");
        if ("crosshairColorDynamic".equals(string2)) {
            JsonObject jsonObject4;
            if (object != null) {
                jsonObject4 = jsonObject2.deepCopy();
                this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((JsonObject)object, jsonObject4);
                jsonObject.add(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HCHOIHIRCROIOHHRHIOIOIOORRRIRC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.OHHCICRRRCHHHRCRIOOORIHHCRRHRH), this.OHICCRROROHOORIOHHOIHIHHIRCOHC(jsonObject4, string));
            }
            if (jsonObject3 != null) {
                jsonObject4 = jsonObject2.deepCopy();
                this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(jsonObject3, jsonObject4);
                jsonObject.add(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HCHOIHIRCROIOHHRHIOIOIOORRRIRC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.OIIRRIHRHOORIRHOHOHCCRIRIIIRCI), this.OHICCRROROHOORIOHHOIHIHHIRCOHC(jsonObject4, string));
            }
        }
        jsonObject.add(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HCHOIHIRCROIOHHRHIOIOIOORRRIRC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.IHOCCRCOCORHCCHCIOCHCHRRCICORO), this.OHICCRROROHOORIOHHOIHIHHIRCOHC(jsonObject2.deepCopy(), string));
    }

    private void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(JsonObject jsonObject, JsonObject jsonObject2) {
        if (jsonObject2.has("color")) {
            jsonObject2.remove("color");
        }
        jsonObject2.add("color", jsonObject);
    }

    private JsonObject OHICCRROROHOORIOHHOIHIHHIRCOHC(JsonObject jsonObject, String string) {
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("enabled", true);
        jsonObject2.add("options", jsonObject);
        if (string != null) {
            jsonObject2.addProperty("customCrosshair", string);
        }
        return jsonObject2;
    }

    private @Nullable Double OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(JsonObject jsonObject, String string) {
        JsonElement jsonElement = jsonObject.remove(string);
        if (jsonElement instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive)jsonElement;
            if (jsonPrimitive.isString()) {
                return Double.parseDouble(jsonElement.getAsString());
            }
            return jsonElement.getAsDouble();
        }
        return null;
    }
}

