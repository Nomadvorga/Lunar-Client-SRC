/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCOICIHIROCHHIHOICCIIOOIRHOHII;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.ROHRORIOICHORHHHCRCIIRRHCCCOIR;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import javax.annotation.Nullable;

public abstract class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    protected abstract void CCIHRCIHIIRIRCCRORROORHRRRICCC(JsonObject var1);

    public void init() {
        String string = "tier-tagger.json";
        Path path = COIRICIRIIORIRCORHOHICHOHHHRHO.OCCOCIOCCCCROROCRHCORRICHHCORR.resolve(string);
        if (!path.toFile().exists()) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"Unable to load %s, file doesn't exist", string);
            return;
        }
        String string2 = Files.readString(path);
        JsonElement jsonElement = JsonParser.parseString(string2);
        if (!jsonElement.isJsonObject()) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"Unable to load %s, not a json object", string);
            return;
        }
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        this.CCIHRCIHIIRIRCCRORROORHRRRICCC(jsonObject);
    }

    @Nullable
    protected String HHIICHROIRHHCIRCIIOCOOHICCRIOC(JsonObject jsonObject) {
        if (!jsonObject.has("icon")) {
            return null;
        }
        JsonElement jsonElement = jsonObject.get("icon");
        String string = null;
        if (jsonElement.isJsonObject()) {
            JsonObject jsonObject2 = jsonElement.getAsJsonObject();
            if (jsonObject2.has("minVersion")) {
                String string2 = jsonObject2.get("minVersion").getAsString();
                Optional<com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> optional = com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.get((String)string2);
                if (optional.isEmpty()) {
                    CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"Invalid MinecraftVersion? %s", string2);
                    optional = Optional.of(com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HICHOCORRIOIOHCROCCIOIHOHIHICR);
                }
                if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= ((com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)optional.get()).getOrdinal()) {
                    string = jsonObject2.get("value").getAsString();
                } else if (jsonObject2.has("orElse")) {
                    string = jsonObject2.get("orElse").getAsString();
                } else {
                    CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"Missing 'orElse' in icon object", new Object[0]);
                }
            } else {
                string = jsonObject2.get("value").getAsString();
            }
        } else {
            string = jsonElement.getAsString();
        }
        return string;
    }

    @Nullable
    protected Integer HRCICCIHHCRCROOIHHCIIHRHOIHOOI(JsonObject jsonObject) {
        if (jsonObject.has("color")) {
            String string = jsonObject.get("color").getAsString();
            return ROHRORIOICHORHHHCRCIIRRHCCCOIR.OIHOROOROHORHIOHOIRIRCOROIOOCO(string);
        }
        return null;
    }
}

