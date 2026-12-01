/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CCIHRCIHIIRIRCCRORROORHRRRICCC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCHOIHIRCROIOHHRHIOIOIOORRRIRC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.CROHIIIHCIROOIIIRHORHOIIHOICHO;
import java.util.ArrayList;
import java.util.Map;

public class CRIHCRIRROOHHOHCCHOCIICHHIRRHR
implements CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    public CRIHCRIRROOHHOHCCHOCIICHHIRRHR() {
        super();
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, Object object, JsonObject jsonObject) {
        if (object instanceof CCIHRCIHIIRIRCCRORROORHRRRICCC) {
            this.RHOIROOICIIRHHIHICCHOCCHIOHROO(jsonObject);
            this.IOOIRIRICCIHRCHRIRIROHIRHICROH(jsonObject);
        } else if (object instanceof CRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
            this.RCIHRICOHHRRCHICIICHOHCCIROROH(jsonObject);
        }
    }

    private void IOOIRIRICCIHRCHRIRIROHIRHICROH(JsonObject jsonObject3) {
        CROHIIIHCIROOIIIRHORHOIIHOICHO.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(jsonObject3, "OVERLAY_MOD").flatMap(jsonObject -> CROHIIIHCIROOIIIRHORHOIIHOICHO.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(jsonObject, "options")).ifPresent(jsonObject2 -> {
            if (!jsonObject2.has("heldItemScale") && !jsonObject2.has("totemScale")) {
                return;
            }
            boolean bl = CROHIIIHCIROOIIIRHORHOIIHOICHO.RHRIIIOICIOOICOHOIHHIIRORHORIR(jsonObject3.getAsJsonObject("OVERLAY_MOD"), "enabled").orElse(false);
            JsonObject jsonObject3 = this.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(jsonObject3, "ITEM_CUSTOMIZER");
            if (bl) {
                this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(jsonObject3, true);
            }
            JsonObject jsonObject4 = this.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(jsonObject3, "CUSTOM_HELD_ITEMS");
            if (bl) {
                this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(jsonObject4, true);
            }
            JsonObject jsonObject5 = this.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(jsonObject4, "individualConfigs");
            CROHIIIHCIROOIIIRHORHOIIHOICHO.OCOIRIOIHHHOOIRICRIOCRORIIOROI(jsonObject2, "heldItemScale").ifPresent(f -> {
                JsonObject jsonObject2 = this.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(jsonObject5, "global");
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject2, f.floatValue(), bl);
            });
            CROHIIIHCIROOIIIRHORHOIIHOICHO.OCOIRIOIHHHOOIRICRIOCRORIIOROI(jsonObject2, "totemScale").ifPresent(f -> {
                JsonObject jsonObject2 = this.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(jsonObject5, "minecraft:totem_of_undying");
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject2, f.floatValue(), bl);
            });
        });
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, float f, boolean bl) {
        if (bl) {
            this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(jsonObject, true);
        }
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, "splitHands", new JsonPrimitive(true));
        JsonObject jsonObject2 = this.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(jsonObject, "leftHand");
        if (bl) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject2, "leftHand", new JsonPrimitive(true));
        }
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject2, "scale", new JsonPrimitive(String.valueOf(f)));
        JsonObject jsonObject3 = this.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(jsonObject, "rightHand");
        if (bl) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject3, "rightHand", new JsonPrimitive(true));
        }
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject3, "scale", new JsonPrimitive(String.valueOf(f)));
    }

    private void RCIHRICOHHRRCHICIICHOHCCIROROH(JsonObject jsonObject) {
        boolean bl = CROHIIIHCIROOIIIRHORHOIIHOICHO.RHRIIIOICIOOICOHOIHHIIRORHORIR(jsonObject, "enabled").orElse(true);
        JsonObject jsonObject2 = this.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(jsonObject, "ONE_SEVEN_ITEMS_LEGACY");
        this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(jsonObject2, bl);
        JsonObject jsonObject4 = this.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(jsonObject, "ONE_SEVEN_ANIMATIONS_LEGACY");
        this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(jsonObject4, bl);
        CROHIIIHCIROOIIIRHORHOIIHOICHO.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(jsonObject, "options").ifPresent(jsonObject3 -> {
            for (Map.Entry<String, JsonElement> entry : new ArrayList<Map.Entry<String, JsonElement>>(jsonObject3.entrySet())) {
                JsonElement jsonElement = entry.getValue();
                if (!jsonElement.isJsonPrimitive() || !"1.8".equals(jsonElement.getAsString()) && !"1.7".equals(jsonElement.getAsString())) continue;
                jsonElement = new JsonPrimitive("1.7".equals(jsonElement.getAsString()));
                String string = entry.getKey();
                jsonObject3.remove(string);
                JsonObject jsonObject4 = string.endsWith("Animation") && !string.equals("blockHitAnimation") || string.equals("hurtCameraShake") ? this.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(jsonObject4, "options") : (string.startsWith("firstPerson") || string.equals("thirdPersonHeldItems") || string.equals("itemTransforms") || string.equals("blockHitAnimation") ? this.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(jsonObject2, "options") : jsonObject3);
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject4, string, jsonElement);
            }
        });
    }

    private void RHOIROOICIIRHHIHICCHOCCHIOHROO(JsonObject jsonObject) {
        if (!jsonObject.has("UHC_OVERLAY") || !jsonObject.get("UHC_OVERLAY").isJsonObject()) {
            return;
        }
        JsonObject jsonObject2 = jsonObject.remove("UHC_OVERLAY").getAsJsonObject();
        CROHIIIHCIROOIIIRHORHOIIHOICHO.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(jsonObject2, "options").ifPresent(jsonObject3 -> {
            JsonObject jsonObject4 = this.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(jsonObject, "ITEM_CUSTOMIZER");
            JsonObject jsonObject5 = this.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(jsonObject4, "CUSTOM_DROPPED_ITEMS");
            boolean bl = CROHIIIHCIROOIIIRHORHOIIHOICHO.RHRIIIOICIOOICOHOIHHIIRORHORIR(jsonObject2, "enabled").orElse(false);
            if (bl) {
                this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(jsonObject4, bl);
                this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(jsonObject5, bl);
            }
            JsonObject jsonObject6 = this.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(jsonObject5, "options");
            CROHIIIHCIROOIIIRHORHOIIHOICHO.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(jsonObject3, "selectedItems").ifPresent(jsonArray -> this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject6, "selectedItems", (JsonElement)jsonArray));
            for (Map.Entry<String, JsonElement> entry : jsonObject3.entrySet()) {
                String string = entry.getKey();
                JsonElement jsonElement = entry.getValue();
                if (!string.endsWith("Scale") || !jsonElement.isJsonPrimitive()) continue;
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject6, string, jsonElement);
            }
        });
    }

    private JsonObject HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(JsonObject jsonObject, String string) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(jsonObject, string).orElseGet(() -> {
            JsonObject jsonObject2 = new JsonObject();
            jsonObject.add(string, jsonObject2);
            return jsonObject2;
        });
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, String string, JsonElement jsonElement) {
        if (jsonObject.has(string)) {
            jsonObject.remove(string);
        }
        jsonObject.add(string, jsonElement);
    }

    private void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(JsonObject jsonObject, boolean bl) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, "enabled", new JsonPrimitive(bl));
    }
}

