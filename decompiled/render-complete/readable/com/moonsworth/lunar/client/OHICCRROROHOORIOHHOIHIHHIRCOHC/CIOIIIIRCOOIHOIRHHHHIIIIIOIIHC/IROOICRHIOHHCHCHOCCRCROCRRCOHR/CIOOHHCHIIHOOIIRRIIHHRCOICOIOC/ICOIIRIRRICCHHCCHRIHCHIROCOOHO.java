/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonDeserializer;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializer;
import com.google.gson.annotations.SerializedName;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.jetbrains.annotations.NotNull;

public final class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
extends Record {
    @SerializedName(value="value")
    @NotNull
    final private String IIHORHHOIICCCCOCRIIRIROHHOIRCC;
    @SerializedName(value="state")
    @NotNull
    final private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC HCOCHOOIOHHOIHOIIRHCIHIICHROIR;
    static final public JsonSerializer<ICOIIRIRRICCHHCCHRIHCHIROCOOHO> OOIICCORROICOCCOIIOOCHCHIICCII = (iCOIIRIRRICCHHCCHRIHCHIROCOOHO, type, jsonSerializationContext) -> {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("value", iCOIIRIRRICCHHCCHRIHCHIROCOOHO.IIHORHHOIICCCCOCRIIRIROHHOIRCC);
        if (iCOIIRIRRICCHHCCHRIHCHIROCOOHO.HCOCHOOIOHHOIHOIIRHCIHIICHROIR != CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ORRHHHIICRCCHIIRCCROIROIOCRCIH && iCOIIRIRRICCHHCCHRIHCHIROCOOHO.HCOCHOOIOHHOIHOIIRHCIHIICHROIR.isEmpty()) {
            jsonObject.addProperty("state", iCOIIRIRRICCHHCCHRIHCHIROCOOHO.HCOCHOOIOHHOIHOIIRHCIHIICHROIR.value());
        }
        return jsonObject;
    };
    static final public JsonDeserializer<ICOIIRIRRICCHHCCHRIHCHIROCOOHO> RCOOCHIOCOCRHIOCRCHIIRHHIORHCC = (jsonElement, type, jsonDeserializationContext) -> {
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        return new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(jsonObject.get("value").getAsString(), jsonObject.has("state") ? CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IHRHRICROCIOROHHHOHIIOIIRIRCRI(jsonObject.get("state").getAsString()) : CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCIHOHHCOOOOHCHIIIIRCCOIIRCOR());
    };

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO(@NotNull String string, @NotNull CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
        super();
        this.IIHORHHOIICCCCOCRIIRIROHHOIRCC = string;
        this.HCOCHOOIOHHOIHOIIRHCIHIICHROIR = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class, "value;state", "IIHORHHOIICCCCOCRIIRIROHHOIRCC", "HCOCHOOIOHHOIHOIIRHCIHIICHROIR"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class, "value;state", "IIHORHHOIICCCCOCRIIRIROHHOIRCC", "HCOCHOOIOHHOIHOIIRHCIHIICHROIR"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class, "value;state", "IIHORHHOIICCCCOCRIIRIROHHOIRCC", "HCOCHOOIOHHOIHOIIRHCIHIICHROIR"}, this, object);
    }

    @SerializedName(value="value")
    @NotNull
    public String value() {
        return this.IIHORHHOIICCCCOCRIIRIROHHOIRCC;
    }

    @SerializedName(value="state")
    @NotNull
    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC HCOICHHHHRIIHOHOOROOHCIHHCCOIR() {
        return this.HCOCHOOIOHHOIHOIIRHCIHIICHROIR;
    }

    static {
    }
}

