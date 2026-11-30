/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;

import com.google.gson.JsonElement;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import java.util.function.Consumer;
import lombok.Generated;

public abstract class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
implements CIOOHHCHIIHOOIIRRIIHHRCOICOIOC,
Consumer<JsonElement> {
    private boolean loaded = false;
    private String name;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    @Override
    public boolean RCIHRICHIRHCOOIRICRHORCRCCCCHR() {
        return this.loaded;
    }

    @Override
    public String RIRHICORRHHCRIOOROHRIOICCRIOCC() {
        return this.name;
    }

    public void OHICCRROROHOORIOHHOIHIHHIRCOHC(JsonElement jsonElement) {
        this.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(jsonElement);
        this.loaded = true;
    }

    public abstract void OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(JsonElement var1);

    @Generated
    public void setName(String string) {
        this.name = string;
    }

    @Override
    public /* synthetic */ void accept(Object object) {
        this.OHICCRROROHOORIOHHOIHIHHIRCOHC((JsonElement)object);
    }
}

