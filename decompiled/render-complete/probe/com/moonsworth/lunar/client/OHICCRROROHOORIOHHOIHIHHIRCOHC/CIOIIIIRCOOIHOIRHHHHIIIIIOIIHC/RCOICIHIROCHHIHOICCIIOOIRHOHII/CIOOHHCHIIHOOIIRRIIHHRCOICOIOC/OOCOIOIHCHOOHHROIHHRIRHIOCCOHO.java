/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.cache.CacheBuilder
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.commons.lang3.tuple.Pair
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCOICIHIROCHHIHOICCIIOOIRHOHII.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.common.cache.CacheBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCOICIHIROCHHIHOICCIIOOIRHOHII.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCOICIHIROCHHIHOICCIIOOIRHOHII.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCOICIHIROCHHIHOICCIIOOIRHOHII.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCOICIHIROCHHIHOICCIIOOIRHOHII.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
implements com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCOICIHIROCHHIHOICCIIOOIRHOHII.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HCIIHCIIOHIIIIHCCIRROHOHHRHOOH = null;
    private final String RCOHOHCOROORRRIOOCCRRHIRIRHRIC;
    private RRHICHRIRRRCORIIIOICHIOIROCCRO<UUID, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> IROOICCHOCCIHHRRIHRIRHHHOROOII;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string) {
        super();
        this.RCOHOHCOROORRRIOOCCRRHIRIRHRIC = string;
    }

    private String IHIORCHHHRCCORORCOIIHIOCCRCOOI() {
        return "https://" + this.RCOHOHCOROORRRIOOCCRRHIRIRHRIC + "/api/";
    }

    @Override
    @Nullable
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IOOIRIRICCIHRCHRIRIROHIRHICROH(UUID uUID) {
        if (this.IROOICCHOCCIHHRRIHRIRHHHOROOII == null) {
            this.IROOICCHOCCIHHRRIHRIRHHHOROOII = new RRHICHRIRRRCORIIIOICHIOIROCCRO<UUID, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IRCHRHICOCIHHRIHIROCRHCOOCRRRR, 150L, 2, CacheBuilder.newBuilder().expireAfterWrite(15L, TimeUnit.MINUTES).initialCapacity(150).concurrencyLevel(6).maximumSize(650L)){

                public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RHOIROOICIIRHHIHICCHOCCHIOHROO(UUID uUID) {
                    return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.this.RCIHRICOHHRRCHICIICHOHCCIROROH(uUID);
                }

                @Override
                public /* synthetic */ Object IRIRRICCOHORHCCCIIOHOOCOIIROHI(Object object) {
                    return this.RHOIROOICIIRHHIHICCHOCCHIOHROO((UUID)object);
                }
            }.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(7, TimeUnit.SECONDS);
            this.IROOICCHOCCIHHRRIHRIRHHHOROOII.setName(this.RCOHOHCOROORRRIOOCCRRHIRIRHRIC + " Fetch Thread");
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
        if (!OCCCRIOCCCOCOHHROCOICRIIHCICIC.RHHRHCIHOHICCRCRRCIOOCIHOCOCII && this.HCIIHCIIOHIIIIHCCIRROHOHHRHOOH == null && ("subtiers.net".equals(this.RCOHOHCOROORRRIOOCCRRHIRIRHRIC) && CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IROHRROHCHHICIIOHHHCOOCCHRRORO().isLoaded() || CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RHCOOCIOHOCCHHIIIRIOCRICIOOHCR().isLoaded())) {
            this.HCIIHCIIOHIIIIHCCIRROHOHHRHOOH = new CopyOnWriteArrayList<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
            this.COCIOCRRHIIRIROIHICIROOIIHCHIR(this.IHIORCHHHRCCORORCOIIHIOCCRCOOI() + "tierlists", true).thenAccept(optional -> {
                if (optional.isEmpty()) {
                    com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"Unable to fetch %s gamemodes!", this.RCOHOHCOROORRRIOOCCRRHIRIRHRIC);
                    return;
                }
                JsonElement jsonElement = (JsonElement)optional.get();
                if (jsonElement.isJsonNull() || !jsonElement.isJsonObject()) {
                    com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"Unable to fetch %s gamemodes (invalid json)!", this.RCOHOHCOROORRRIOOCCRRHIRIRHRIC);
                    return;
                }
                JsonObject jsonObject = jsonElement.getAsJsonObject();
                ArrayList<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> arrayList = new ArrayList<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
                for (String string : jsonObject.keySet()) {
                    JsonObject jsonObject2 = jsonObject.getAsJsonObject(string);
                    String string2 = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("title", jsonObject2) ? jsonObject2.get("title").getAsString() : StringUtils.capitalize((String)string);
                    arrayList.add(new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, string2, this.HOIORRRIRICOCOOCOCICCCCOIHCROI(string), this.CIRCIROCRIIRIHCHHCICHCIIIOCROH(string)));
                }
                this.HCIIHCIIOHIIIIHCCIRROHOHHRHOOH.clear();
                this.HCIIHCIIOHIIIIHCCIRROHOHHRHOOH.addAll(arrayList);
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((Object)"Got %s %s gamemodes", arrayList.size(), this.RCOHOHCOROORRRIOOCCRRHIRIRHRIC);
            });
        }
        if (this.HCIIHCIIOHIIIIHCCIRROHOHHRHOOH == null || this.HCIIHCIIOHIIIIHCCIRROHOHHRHOOH.isEmpty()) {
            return switch (this.RCOHOHCOROORRRIOOCCRRHIRIRHRIC) {
                case "mctiers.com" -> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RHCOOCIOHOCCHHIIIRIOCRICIOOHCR().HICRIROCROIHOOOHCORHICOOIHOHOO();
                case "pvptiers.com" -> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RHCOOCIOHOCCHHIIIRIOCRICIOOHCR().HHIROHCOCIRCOCOOORRRHHHCOICHOH();
                case "subtiers.net" -> CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IROHRROHCHHICIIOHHHCOOCCHRRORO().COHOIHCROCRHIICROIOHHIOHHCCIOH();
                default -> throw new IllegalStateException("Unexpected value: " + this.RCOHOHCOROORRRIOOCCRRHIRIRHRIC);
            };
        }
        return this.HCIIHCIIOHIIIIHCCIRROHOHHRHOOH;
    }

    private int CIRCIROCRIIRIHCHHCICHCIIIOCROH(String string) {
        if ("subtiers.net".equals(this.RCOHOHCOROORRRIOOCCRRHIRIRHRIC)) {
            return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IROHRROHCHHICIIOHHHCOOCCHRRORO().CIRCIROCRIIRIHCHHCICHCIIIOCROH(string);
        }
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RHCOOCIOHOCCHHIIIRIOCRICIOOHCR().CIRCIROCRIIRIHCHHCICHCIIIOCROH(string);
    }

    private String HOIORRRIRICOCOOCOCICCCCOIHCROI(String string) {
        if ("subtiers.net".equals(this.RCOHOHCOROORRRIOOCCRRHIRIRHRIC)) {
            return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IROHRROHCHHICIIOHHHCOOCCHRRORO().HOIORRRIRICOCOOCOCICCCCOIHCROI(string);
        }
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RHCOOCIOHOCCHHIIIRIOCRICIOOHCR().HOIORRRIRICOCOOCOCICCCCOIHCROI(string);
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
        String string = this.IHIORCHHHRCCORORCOIIHIOCCRCOOI() + "profile/" + uUID.toString().replace("-", "");
        Optional<JsonElement> optional = this.COCIOCRRHIIRIROIHICIROOIIHCHIR(string, false).get();
        if (optional.isEmpty()) {
            throw new Exception("Error while fetching");
        }
        JsonElement jsonElement = optional.get();
        if (jsonElement.isJsonNull() || !jsonElement.isJsonObject()) {
            return null;
        }
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        if (jsonObject.isEmpty()) {
            return null;
        }
        String string2 = null;
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = null;
        int n = -1;
        int n2 = -1;
        Map<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> map = this.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(jsonObject);
        if (this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("name", jsonObject)) {
            string2 = jsonObject.get("name").getAsString();
        }
        if (this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("region", jsonObject)) {
            try {
                cRRRHIIOROHIIOHRHHHRHOHIHCROHC = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.fromString(jsonObject.get("region").getAsString());
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        if (this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("points", jsonObject)) {
            n = jsonObject.get("points").getAsInt();
        }
        if (this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("overall", jsonObject)) {
            n2 = jsonObject.get("overall").getAsInt();
        }
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((Pair<UUID, String>)Pair.of((Object)uUID, (Object)string2), cRRRHIIOROHIIOHRHHHRHOHIHCROHC, n, n2, map);
    }

    private Map<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> HRHHIHCRCCIORIOOIIHROOIIRHIOHH(JsonObject jsonObject) {
        if (!this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("rankings", jsonObject) || !jsonObject.get("rankings").isJsonObject()) {
            return Collections.emptyMap();
        }
        JsonObject jsonObject2 = jsonObject.get("rankings").getAsJsonObject();
        HashMap<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> hashMap = new HashMap<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC>();
        for (String string : jsonObject2.keySet()) {
            Optional<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> optional = this.RHHHCRCRIORHIIIIRCRIRHCIIOORHI(string);
            if (optional.isEmpty()) {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)("Invalid " + this.RCOHOHCOROORRRIOOCCRRHIRIRHRIC + " gamemode %s"), string);
                continue;
            }
            if (!jsonObject2.get(string).isJsonObject()) {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)("Malformed ranking object " + this.RCOHOHCOROORRRIOOCCRRHIRIRHRIC), new Object[0]);
                continue;
            }
            JsonObject jsonObject3 = jsonObject2.get(string).getAsJsonObject();
            if (!this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("tier", jsonObject3) || !this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("pos", jsonObject3)) {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)("Malformed ranking " + this.RCOHOHCOROORRRIOOCCRRHIRIRHRIC), new Object[0]);
                continue;
            }
            int n = jsonObject3.get("tier").getAsInt();
            int n2 = jsonObject3.get("pos").getAsInt();
            int n3 = -1;
            int n4 = -1;
            long l = -1L;
            boolean bl = false;
            if (this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("peak_tier", jsonObject3)) {
                n3 = jsonObject3.get("peak_tier").getAsInt();
            }
            if (this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("peak_pos", jsonObject3)) {
                n4 = jsonObject3.get("peak_pos").getAsInt();
            }
            if (this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("attained", jsonObject3)) {
                l = jsonObject3.get("attained").getAsLong();
            }
            if (this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("retired", jsonObject3)) {
                bl = jsonObject3.get("retired").getAsBoolean();
            }
            hashMap.put(optional.get(), new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(optional.get(), n, n2, n3, n4, l, bl));
        }
        return hashMap;
    }

    private boolean CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string, JsonObject jsonObject) {
        return jsonObject.has(string) && !jsonObject.get(string).isJsonNull();
    }
}

