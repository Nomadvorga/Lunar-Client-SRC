/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import org.jetbrains.annotations.Nullable;

public class HCOOHOOCIIIHOICIOCHCOCCOIIIIIH
implements com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public HCOOHOOCIIIHOICIOCHCOCCOIIIIIH() {
        super();
    }

    @Override
    @Nullable
    public JsonElement IRHOORHHHHOHCCCHORHCICHIIHHCII() {
        JsonObject jsonObject = new JsonObject();
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH();
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC != null) {
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("x", cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getPosX());
            jsonObject2.addProperty("y", cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getPosY());
            jsonObject2.addProperty("z", cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getPosZ());
            JsonObject jsonObject3 = new JsonObject();
            jsonObject3.addProperty("name", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().getWorld());
            jsonObject2.add("world", jsonObject3);
            jsonObject.add("location", jsonObject2);
        }
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.HIRRCRCOOCOCCIIHOOIOCCIICIRROO() != null) {
            jsonObject.addProperty("dimension", OCCCRIOCCCOCOHHROCOICRIIHCICIC.HIRRCRCOOCOCCIIHOOIOCCIICIRROO().bridge$getDimensionId());
            jsonObject.addProperty("dimensionKey", com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ROHRRROHHICRHHICOHOCHIRHCRHHIR(OCCCRIOCCCOCOHHROCOICRIIHCICIC.HIRRCRCOOCOCCIIHOOIOCCIICIRROO().bridge$getDimensionKey()));
        }
        return jsonObject;
    }

    @Override
    public JsonElement provide() {
        return null;
    }
}

