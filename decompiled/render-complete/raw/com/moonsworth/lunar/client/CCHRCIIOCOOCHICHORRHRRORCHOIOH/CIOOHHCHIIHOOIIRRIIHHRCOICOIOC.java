/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.CCHRCIIOCOOCHICHORRHRRORCHOIOH;

import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    HYPIXEL("Hypixel BungeeCord", "hypixel.net", "hypixel.io"),
    TEST("Test Server", new String[0]);

    @Nullable
    private final String brand;
    private final String @Nullable [] addresses;

    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string2, String ... stringArray) {
        this.brand = string2;
        this.addresses = stringArray;
    }

    @Nullable
    @Generated
    public String getBrand() {
        return this.brand;
    }

    @Generated
    public String @Nullable [] getAddresses() {
        return this.addresses;
    }

    static {
    }
}

