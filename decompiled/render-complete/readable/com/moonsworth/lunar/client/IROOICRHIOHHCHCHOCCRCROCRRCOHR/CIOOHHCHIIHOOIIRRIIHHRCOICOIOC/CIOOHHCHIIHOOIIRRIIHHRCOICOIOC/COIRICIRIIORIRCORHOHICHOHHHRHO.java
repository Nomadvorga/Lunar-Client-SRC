/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.CROHIIIHCIROOIIIRHORHOIIHOICHO;

public class COIRICIRIIORIRCORHOHICHOHHHRHO
implements CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    public COIRICIRIIORIRCORHOHICHOHHHRHO() {
        super();
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, Object object, JsonObject jsonObject) {
        if (!(object instanceof com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CCHCCRIHHCROOCROOIHHOOORCOOHIO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)) {
            return;
        }
        CROHIIIHCIROOIIIRHORHOIIHOICHO.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(jsonObject, "options").ifPresent(jsonObject2 -> {
            JsonObject jsonObject3 = new JsonObject();
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("showBloodParticles", (JsonObject)jsonObject2, "enabled", jsonObject3);
            JsonObject jsonObject4 = new JsonObject();
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("bloodMultiplier", (JsonObject)jsonObject2, "particleMultiplier", jsonObject4);
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("playerBloodParticles", (JsonObject)jsonObject2, jsonObject4);
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("entityBloodParticles", (JsonObject)jsonObject2, jsonObject4);
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("playBloodSound", (JsonObject)jsonObject2, jsonObject4);
            if (!jsonObject4.isEmpty()) {
                jsonObject3.add("options", jsonObject4);
            }
            if (!jsonObject3.isEmpty()) {
                jsonObject.add("PARTICLE_CHANGER_BLOOD_CHILD", jsonObject3);
            }
        });
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, JsonObject jsonObject, String string2, JsonObject jsonObject2) {
        if (jsonObject.has(string)) {
            jsonObject2.add(string2, jsonObject.remove(string));
        }
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, JsonObject jsonObject, JsonObject jsonObject2) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, jsonObject, string, jsonObject2);
    }
}

