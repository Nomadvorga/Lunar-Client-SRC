/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonElement;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public class COCIOCRRHIIRIROIHICIROOIIHCHIR
extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    @Nullable
    private String ORRCCRIOHOHRIRRRCRRHOOOOIOIIRC;

    public COCIOCRRHIIRIROIHICIROOIIHCHIR() {
        super();
    }

    @Override
    public void OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(JsonElement jsonElement) {
        if (jsonElement == null || jsonElement.isJsonNull() || !jsonElement.isJsonPrimitive()) {
            this.ORRCCRIOHOHRIRRRCRRHOOOOIOIIRC = null;
            return;
        }
        this.ORRCCRIOHOHRIRRRCRRHOOOOIOIIRC = jsonElement.getAsString();
    }

    @Nullable
    @Generated
    public String CRHOIIRCIHCHCROORCOIOIICICIHCO() {
        return this.ORRCCRIOHOHRIRRRCRRHOOOOIOIIRC;
    }
}

