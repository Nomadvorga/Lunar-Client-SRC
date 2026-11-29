/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.cache.CacheBuilder
 *  org.apache.commons.lang3.tuple.Pair
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCOICIHIROCHHIHOICCIIOOIRHOHII.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.common.cache.CacheBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCOICIHIROCHHIHOICCIIOOIRHOHII.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCOICIHIROCHHIHOICCIIOOIRHOHII.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import org.apache.commons.lang3.tuple.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
implements CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private RRHICHRIRRRCORIIIOICHIOIROCCRO<UUID, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> IROOICCHOCCIHHRRIHRIRHHHOROOII;
    private List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HCIIHCIIOHIIIIHCCIRROHOHHRHOOH = null;

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO() {
        super();
    }

    @Override
    @Nullable
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IOOIRIRICCIHRCHRIRIROHIRHICROH(UUID uUID) {
        if (this.IROOICCHOCCIHHRRIHRIRHHHOROOII == null) {
            this.IROOICCHOCCIHHRRIHRIRHHHOROOII = new RRHICHRIRRRCORIIIOICHIOIROCCRO<UUID, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>(com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCOICIHIROCHHIHOICCIIOOIRHOHII.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IRCHRHICOCIHHRIHIROCRHCOOCRRRR, 150L, 2, CacheBuilder.newBuilder().expireAfterWrite(15L, TimeUnit.MINUTES).initialCapacity(150).concurrencyLevel(6).maximumSize(650L)){

                public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RHOIROOICIIRHHIHICCHOCCHIOHROO(UUID uUID) {
                    return ICOIIRIRRICCHHCCHRIHCHIROCOOHO.this.RCIHRICOHHRRCHICIICHOHCCIROROH(uUID);
                }

                @Override
                public /* synthetic */ Object IRIRRICCOHORHCCCIIOHOOCOIIROHI(Object object) {
                    return this.RHOIROOICIIRHHIHICCHOCCHIOHROO((UUID)object);
                }
            }.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(7, TimeUnit.SECONDS);
            this.IROOICCHOCCIHHRRIHRIRHHHOROOII.setName("TierTests Fetch Thread");
            this.IROOICCHOCCIHHRRIHRIRHHHOROOII.start();
        }
        return this.IROOICCHOCCIHHRRIHRIRHHHOROOII.get(uUID);
    }

    @Override
    public List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> CRCOOOORHOOHHHOICOHHOHCIOCOCRC() {
        if (this.IROOICCHOCCIHHRRIHRIRHHHOROOII == null) {
            return Collections.emptyList();
        }
        return this.IROOICCHOCCIHHRRIHRIRHHHOROOII.CHRHRRCIOCRHOIOOIRCCOOCOICRRIR();
    }

    @Override
    public String CCORORCIRCRHIORCIHOHICCRORHCRC() {
        if (this.IROOICCHOCCIHHRRIHRIRHHHOROOII == null) {
            return "N/A";
        }
        return this.IROOICCHOCCIHHRRIHRIRHHHOROOII.getInfo();
    }

    @Override
    @NotNull
    public List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HICCRIOIROCHHOHOIROCICIIIHOROI() {
        CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CICIRRIIRHROCHCIICIHICRCRRICRH();
        if (!OCCCRIOCCCOCOHHROCOICRIIHCICIC.RHHRHCIHOHICCRCRRCIOOCIHOCOCII && this.HCIIHCIIOHIIIIHCCIRROHOHHRHOOH == null && cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.isLoaded()) {
            this.HCIIHCIIOHIIIIHCCIRROHOHHRHOOH = new CopyOnWriteArrayList<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
            String string = OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION > 1 ? cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOIIIHOCHHCIICIOOOIOHCIOOHIORO() : cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OORCCCIIRCOORHICHICOIOIHOIHRCO();
            this.COCIOCRRHIIRIROIHICIROOIIHCHIR(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OHHROCORICHIIHHCIRHCOOCROHCCCC() + string, true).thenAccept(optional -> {
                if (optional.isEmpty()) {
                    com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"Unable to fetch tiertests gamemodes!", new Object[0]);
                    return;
                }
                JsonElement jsonElement = (JsonElement)optional.get();
                if (jsonElement.isJsonNull() || !jsonElement.isJsonObject()) {
                    com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"Unable to fetch tiertests gamemodes (invalid json)!", new Object[0]);
                    return;
                }
                JsonObject jsonObject = jsonElement.getAsJsonObject();
                if (!jsonObject.has("data")) {
                    com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"No tiertests gamemodes array!", new Object[0]);
                    return;
                }
                JsonArray jsonArray = jsonObject.getAsJsonArray("data");
                ArrayList<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> arrayList = new ArrayList<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
                for (JsonElement jsonElement2 : jsonArray) {
                    JsonObject jsonObject2;
                    if (!jsonElement2.isJsonObject() || !(jsonObject2 = jsonElement2.getAsJsonObject()).has("name")) continue;
                    String string = jsonObject2.get("name").getAsString();
                    arrayList.add(new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(jsonObject2, string), this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(jsonObject2, string, cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC), this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject2, string, cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)));
                }
                this.HCIIHCIIOHIIIIHCCIRROHOHHRHOOH.clear();
                this.HCIIHCIIOHIIIIHCCIRROHOHHRHOOH.addAll(arrayList);
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((Object)"Got %s tiertests gamemodes", arrayList.size());
            });
        }
        return this.HCIIHCIIOHIIIIHCCIRROHOHHRHOOH == null || this.HCIIHCIIOHIIIIHCCIRROHOHHRHOOH.isEmpty() ? cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.COHOIHCROCRHIICROIOHHIOHHCCIOH() : this.HCIIHCIIOHIIIIHCCIRROHOHHRHOOH;
    }

    private int CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, String string, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
        if (jsonObject.has("colorHex")) {
            String string2 = jsonObject.get("colorHex").getAsString();
            try {
                return Color.decode(string2).getRGB();
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        return cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIRCIROCRIIRIHCHHCICHCIIIOCROH(string);
    }

    private String OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(JsonObject jsonObject, String string, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
        String string2 = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HOIORRRIRICOCOOCOCICCCCOIHCROI(string);
        if (string2 != null) {
            return string2;
        }
        if (jsonObject.has("unicode")) {
            return jsonObject.get("unicode").getAsString();
        }
        return null;
    }

    private String OOOIOHCCCRHHIIRHHIORRIOIRORICO(JsonObject jsonObject, String string) {
        if (!jsonObject.has("beautifiedName")) {
            return this.capitalize(string);
        }
        String string2 = jsonObject.get("beautifiedName").getAsString();
        if (string2.trim().isEmpty()) {
            return this.capitalize(string);
        }
        return string2;
    }

    private String capitalize(String string) {
        if (string.isEmpty()) {
            return "";
        }
        return Character.toUpperCase(string.charAt(0)) + string.substring(1).toLowerCase(Locale.ROOT);
    }

    @Override
    public void clearCache() {
        if (this.IROOICCHOCCIHHRRIHRIRHHHOROOII != null) {
            this.IROOICCHOCCIHHRRIHRIRHHHOROOII.invalidateAll();
        }
    }

    @Override
    public void RCOCIHIHRHOHCCHCHOICHHOOIOCOHI() {
        if (this.IROOICCHOCCIHHRRIHRIRHHHOROOII != null) {
            this.IROOICCHOCCIHHRRIHRIRHHHOROOII.IHCCICRIOCICHOROIHIOHCROCHRIOO();
        }
    }

    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RCIHRICOHHRRCHICIICHOHCCIROROH(UUID uUID) {
        if (uUID == null) {
            return null;
        }
        CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CICIRRIIRHROCHCIICIHICRCRRICRH();
        String string = String.format(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OHHROCORICHIIHHCIRHCOOCROHCCCC() + cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IIHRCCHRHIROOCROICCCIORHHHCHOO(), uUID);
        Optional<JsonElement> optional = this.COCIOCRRHIIRIROIHICIROOIIHCHIR(string, false).get();
        if (optional.isEmpty()) {
            throw new Exception("Error while fetching");
        }
        JsonElement jsonElement = optional.get();
        if (jsonElement.isJsonNull() || !jsonElement.isJsonObject()) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"Unable to fetch tiertests ranking for %s (%s)!", uUID, jsonElement.toString());
            return null;
        }
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        if (!jsonObject.has("data") || !jsonObject.get("data").isJsonArray()) {
            return null;
        }
        JsonArray jsonArray = jsonObject.getAsJsonArray("data");
        if (jsonArray.isEmpty()) {
            return null;
        }
        HashMap<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> hashMap = new HashMap<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC>();
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = null;
        int n = -1;
        int n2 = -1;
        for (JsonElement jsonElement2 : jsonArray) {
            Object object;
            JsonObject jsonObject2 = jsonElement2.getAsJsonObject();
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = this.CORCRIRHROCICICHRHCIRCIHRHCIIO(jsonObject2);
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null) continue;
            if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC == null) {
                cRRRHIIOROHIIOHRHHHRHOHIHCROHC = this.ORROHCOIIRHIHRRRICICIHOOCIOIRO(jsonObject2);
            }
            if (n == -1 || n2 == -1) {
                Object object2 = object = OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION > 1 ? "rankModern" : "rankLegacy";
                if (jsonObject2.has((String)object) && jsonObject2.get((String)object).isJsonObject()) {
                    JsonObject jsonObject3 = jsonObject2.getAsJsonObject((String)object);
                    if (jsonObject3.has("points")) {
                        n = jsonObject3.get("points").getAsInt();
                    }
                    if (jsonObject3.has("rank")) {
                        n2 = jsonObject3.get("rank").getAsInt();
                    }
                }
            }
            if ((object = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.COCHOIOHROHIRCRHOIIOCRHCIOIRIC(jsonObject2.get("tier").getAsString().toUpperCase(Locale.ROOT))) == null) {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"[TierTests] Found unsupported tier (%s), skipping (!!)", jsonObject2.get("tier").getAsString());
                continue;
            }
            int n3 = ((CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)object).tier();
            int n4 = ((CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)object).HHCOOOCHRHRCOIHCCIOCOCHIIOCIHO();
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC2 = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, n3, n4, -1, -1, -1L, false);
            hashMap.put(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC2);
        }
        if (hashMap.isEmpty()) {
            return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((Pair<UUID, String>)Pair.of((Object)uUID, null));
        }
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((Pair<UUID, String>)Pair.of((Object)uUID, null), cRRRHIIOROHIIOHRHHHRHOHIHCROHC, n, n2, hashMap);
    }

    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CORCRIRHROCICICHRHCIRCIHRHCIIO(JsonObject jsonObject) {
        if (!jsonObject.has("gamemode") || !jsonObject.get("gamemode").isJsonObject()) {
            return null;
        }
        JsonObject jsonObject2 = jsonObject.getAsJsonObject("gamemode");
        if (!jsonObject2.has("name") || !jsonObject2.get("name").isJsonPrimitive()) {
            return null;
        }
        String string = jsonObject2.get("name").getAsString();
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = this.RHHHCRCRIORHIIIIRCRIRHCIIOORHI(string).orElse(null);
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((Object)"[TierTests] Found unsupported gamemode (%s), skipping", string);
        }
        return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC ORROHCOIIRHIHRRRICICIHOOCIOIRO(JsonObject jsonObject) {
        if (!jsonObject.has("user") || !jsonObject.get("user").isJsonObject()) {
            return null;
        }
        JsonObject jsonObject2 = jsonObject.getAsJsonObject("user");
        if (!jsonObject2.has("region") || !jsonObject2.get("region").isJsonPrimitive()) {
            return null;
        }
        String string = jsonObject2.get("region").getAsString();
        try {
            return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.fromString(string);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"Unable to parse tiertests region %s", string);
            return null;
        }
    }
}

