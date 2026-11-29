/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OHICCRROROHOORIOHHOIHIHHIRCOHC;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import lombok.Generated;

public enum ICOIIRIRRICCHHCCHRIHCHIROCOOHO implements OOOIOHCCCRHHIIRHHIORRIOIRORICO
{
    CLASSIC("classic", "Steve", "http://textures.minecraft.net/texture/1a4af718455d4aab528e7a61f86fa25e6a369d1768dcb13f7df319a713eb810b"),
    SLIM("slim", "Alex", "http://textures.minecraft.net/texture/3b60a1f6d562f52aaebbf1434f1de147933a3affe0e764fa49ea057536623cd3");

    private final String name;
    private final String userFriendlyName;
    private final String defaultSkinUrl;

    @Override
    public JsonElement provide() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("name", this.name);
        jsonObject.addProperty("userFriendlyName", this.userFriendlyName);
        jsonObject.addProperty("defaultSkinUrl", this.defaultSkinUrl);
        return jsonObject;
    }

    public String toString() {
        return this.name;
    }

    @Generated
    public String getName() {
        return this.name;
    }

    @Generated
    public String getUserFriendlyName() {
        return this.userFriendlyName;
    }

    @Generated
    public String getDefaultSkinUrl() {
        return this.defaultSkinUrl;
    }

    @Generated
    private ICOIIRIRRICCHHCCHRIHCHIROCOOHO(String string2, String string3, String string4) {
        this.name = string2;
        this.userFriendlyName = string3;
        this.defaultSkinUrl = string4;
    }

    static {
    }
}

