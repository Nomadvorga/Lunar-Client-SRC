/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HHRORCOIORCORROCIRORIIOROOCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR;
import com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;

public class RHRIIIOICIOOICOHOIHHIIRORHORIR
implements CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    final private List<Consumer<JsonObject>> OCCCHRIHRHOCROOCIHHICOIHHHHHCH = new ArrayList<Consumer<JsonObject>>();

    public RHRIIIOICIOOICOHOIHHIIRORHORIR() {
        super();
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC() != null) {
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().HCCCHHRHRCCRHROICCCIHHRIOOORRC().HRCHIIOIOHCCICORIOHHCRROCCOHIH().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOICCHCCOIRCIIHHHCIRIICRIROIRR, (OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, T cOOCOOOHIOOOOCHRIRIRORHOHIOCHR, T cOOCOOOHIOOOOCHRIRIRORHOHIOCHR2) -> {
                if (cOOCOOOHIOOOOCHRIRIRORHOHIOCHR2 == COOCOOOHIOOOOCHRIRIRORHOHIOCHR.LOADED_CONFIG) {
                    this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().HCCCHHRHRCCRHROICCCIHHRIOOORRC());
                }
            });
        }
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, Object object, JsonObject jsonObject2) {
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
        if (object instanceof com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("clearGlass", jsonObject2, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("redString", jsonObject2, (JsonElement jsonElement, JsonObject jsonObject) -> jsonObject.add("coloredString", jsonElement));
            this.RRHICHRIRRRCORIIIOICHIOIROCCRO("fireHeight", jsonObject2);
            this.RRHICHRIRRRCORIIIOICHIOIROCCRO("shieldHeight", jsonObject2);
            this.RRHICHRIRRRCORIIIOICHIOIROCCRO("minimalViewBobbing", jsonObject2);
        } else if (object instanceof com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
            this.RRHICHRIRRRCORIIIOICHIOIROCCRO("glint", jsonObject2);
            this.RRHICHRIRRRCORIIIOICHIOIROCCRO("hideFoliage", jsonObject2);
            this.RRHICHRIRRRCORIIIOICHIOIROCCRO("groundArrows", jsonObject2);
            this.RRHICHRIRRRCORIIIOICHIOIROCCRO("stuckArrows", jsonObject2);
            this.RRHICHRIRRRCORIIIOICHIOIROCCRO("hideSkulls", jsonObject2);
            this.RRHICHRIRRRCORIIIOICHIOIROCCRO("hideHelmet", jsonObject2);
            this.RRHICHRIRRRCORIIIOICHIOIROCCRO("hideChest", jsonObject2);
            this.RRHICHRIRRRCORIIIOICHIOIROCCRO("hideLeggings", jsonObject2);
            this.RRHICHRIRRRCORIIIOICHIOIROCCRO("hideBoots", jsonObject2);
            this.RRHICHRIRRRCORIIIOICHIOIROCCRO("selfOnly", jsonObject2);
            this.RRHICHRIRRRCORIIIOICHIOIROCCRO("hideEndportals", jsonObject2);
            this.RRHICHRIRRRCORIIIOICHIOIROCCRO("entityShadow", jsonObject2);
        } else if (object instanceof com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.RHRIIIOICIOOICOHOIHHIIRORHORIR) {
            jsonObject2.addProperty("seenOverlayMigration", false);
        }
        if (object instanceof CRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
            if (this.RRIRRIHICRHRRHORRCIRIRRCRHHROR(jsonObject2)) {
                if (jsonObject2.has("enabled")) {
                    jsonObject2.remove("enabled");
                }
                jsonObject2.add("enabled", new JsonPrimitive(true));
            }
        } else if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC() != null && (cRRRHIIOROHIIOHRHHHRHOHIHCROHC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().HCCCHHRHRCCRHROICCCIHHRIOOORRC()).ORRHOCCIOCCOHRHRRCRHRCROROCIOI(CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOICCHCCOIRCIIHHHCIRIICRIROIRR) == COOCOOOHIOOOOCHRIRIRORHOHIOCHR.LOADED_CONFIG) {
            this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
        }
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonElement jsonElement, JsonObject jsonObject) {
        String string = jsonElement.getAsString();
        if (string.equalsIgnoreCase("regular")) {
            jsonObject.addProperty("clearGlass", true);
        } else if (string.equalsIgnoreCase("all")) {
            jsonObject.addProperty("clearGlass", true);
            jsonObject.addProperty("clearColoredGlass", true);
        }
    }

    private void RRHICHRIRRRCORIIIOICHIOIROCCRO(String string, JsonObject jsonObject2) {
        if (jsonObject2.has(string)) {
            JsonElement jsonElement = jsonObject2.remove(string);
            this.OCCCHRIHRHOCROOCIHHICOIHHHHHCH.add(jsonObject -> jsonObject.add(string, jsonElement));
        }
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, JsonObject jsonObject2, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        if (jsonObject2.has(string)) {
            JsonElement jsonElement = jsonObject2.remove(string);
            this.OCCCHRIHRHOCROOCIHHICOIHHHHHCH.add(jsonObject -> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.addOption(jsonElement, (JsonObject)jsonObject));
        }
    }

    private void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        if (this.OCCCHRIHRHOCROOCIHHICOIHHHHHCH.isEmpty()) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject);
        if (this.RRIRRIHICRHRRHORRCIRIRRCRHHROR(jsonObject)) {
            if (jsonObject.has("enabled")) {
                jsonObject.remove("enabled");
            }
            jsonObject.add("enabled", new JsonPrimitive(true));
        }
        if (jsonObject.has("version")) {
            jsonObject.remove("version");
        }
        jsonObject.addProperty("version", ICOIIRIRRICCHHCCHRIHCHIROCOOHO.IOHHRRIHOHRIRIHCRRRIOOIIORIRIH);
        cRRRHIIOROHIIOHRHHHRHOHIHCROHC.load(jsonObject);
    }

    private boolean RRIRRIHICRHRRHORRCIRIRRCRHHROR(JsonObject jsonObject) {
        JsonObject jsonObject2;
        if (this.OCCCHRIHRHOCROOCIHHICOIHHHHHCH.isEmpty()) {
            return false;
        }
        if (jsonObject.has("options")) {
            jsonObject2 = jsonObject.getAsJsonObject("options");
        } else {
            jsonObject2 = new JsonObject();
            jsonObject.add("options", jsonObject2);
        }
        Iterator<Consumer<JsonObject>> iterator = this.OCCCHRIHRHOCROOCIHHICOIHHHHHCH.iterator();
        while (iterator.hasNext()) {
            iterator.next().accept(jsonObject2);
            iterator.remove();
        }
        return true;
    }

    @FunctionalInterface
    private static interface CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        public void addOption(JsonElement var1, JsonObject var2);
    }
}

