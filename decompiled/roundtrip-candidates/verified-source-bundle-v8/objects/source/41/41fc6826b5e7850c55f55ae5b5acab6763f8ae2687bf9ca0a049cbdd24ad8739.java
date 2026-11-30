/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.CROHIIIHCIROOIIIRHORHOIIHOICHO;
import com.moonsworth.lunar.client.util.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.jetbrains.annotations.Nullable;

public abstract class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    public boolean CRIHCRIRROOHHOHCCHOCIICHHIRRHR(Collection<String> collection) {
        boolean bl = false;
        for (String string : collection) {
            try {
                bl |= this.CHCOROORIIROORIIRHRHIRCOICRHRC(string);
            }
            catch (Throwable throwable) {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(throwable, "[TextureUpdater] Error while updating %s", string);
            }
        }
        return bl;
    }

    protected Set<String> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(COIRICIRIIORIRCORHOHICHOHHHRHO cOIRICIRIIORIRCORHOHICHOHHHRHO, String string) {
        HashSet<String> hashSet = new HashSet<String>();
        hashSet.add(string);
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().HCCCHHRHRCCRHROICCCIHHRIOOORRC().HCIHIHRIHCHHHICHRHCROHRHICIOHR().IIORHRROROIOCHHRHRHCHCRCCIOCOR().flatMap(iCOIIRIRRICCHHCCHRIHCHIROCOOHO -> iCOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cOIRICIRIIORIRCORHOHICHOHHHRHO)).map(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC::HHOCHCCHRIOOOOHIICROCIIHCHHORI).ifPresent(hashSet::addAll);
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION < 1) {
            return hashSet;
        }
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 6 && string.contains("ancient_debris_side")) {
            string = "ancient_debris";
        }
        HashSet hashSet2 = new HashSet();
        try {
            this.IHCIOIHHOIIRHHRCCCICOHCCRHOHCI("blockstates", string).forEach(jsonElement -> this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(null, (JsonElement)jsonElement, hashSet2));
        }
        catch (IOException iOException) {
            return hashSet;
        }
        for (String string2 : hashSet2) {
            try {
                this.IHCIOIHHOIIRHHRCCCICOHCCRHOHCI("models/block", string2).forEach(jsonElement -> {
                    if (jsonElement.isJsonObject()) {
                        CROHIIIHCIROOIIIRHORHOIIHOICHO.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(jsonElement.getAsJsonObject(), "textures").ifPresent(jsonObject -> {
                            for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                                if ("particle".equals(entry.getKey())) continue;
                                String string = entry.getValue().isJsonObject() ? entry.getValue().getAsJsonObject().get("sprite").getAsString() : entry.getValue().getAsString();
                                hashSet.add(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHIOCRRCHRHRCCIHORIOHIIICRIICH(string));
                            }
                        });
                    }
                });
            }
            catch (IOException iOException) {}
        }
        return hashSet;
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(@Nullable String string, JsonElement jsonElement, Set<String> set) {
        if (jsonElement.isJsonObject()) {
            for (Map.Entry<String, JsonElement> entry : jsonElement.getAsJsonObject().entrySet()) {
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(entry.getKey(), entry.getValue(), set);
            }
        } else if (jsonElement.isJsonArray()) {
            for (JsonElement jsonElement2 : jsonElement.getAsJsonArray()) {
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(null, jsonElement2, set);
            }
        } else if (jsonElement.isJsonPrimitive() && "model".equals(string)) {
            set.add(jsonElement.getAsString());
        }
    }

    private List<JsonElement> IHCIOIHHOIIRHHRCCCICOHCCRHOHCI(String object, String string) {
        Object object2;
        String string2 = "minecraft";
        if (string.contains(":")) {
            object2 = string.split(":");
            string2 = object2[0];
            string = object2[1];
        }
        if (string.contains("/")) {
            string = string.split("/")[1];
        }
        if (!((String)object).endsWith("/")) {
            object = (String)object + "/";
        }
        object2 = HHHIHHHCCHIORIOORIHOICHOORCOOR.create(string2, (String)object + string + ".json");
        return OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getResourceManager().bridge$getAllResources((HHHIHHHCCHIORIOORIHOICHOORCOOR)object2).stream().map(iCOIIRIRRICCHHCCHRIHCHIROCOOHO -> JsonParser.parseReader(new InputStreamReader(iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$getInputStream()))).filter(Objects::nonNull).toList();
    }

    protected abstract boolean CHCOROORIIROORIIRHRHIRCOICRHRC(String var1);
}

