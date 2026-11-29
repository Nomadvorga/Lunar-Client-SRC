/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.api;

import lombok.Generated;

public enum ApiServiceType {
    API("api.lunarclientprod.com/apollo/"),
    ANALYTICS("analytics.lunarclientprod.com/apollo/");

    private final String url;

    @Generated
    public String getUrl() {
        return this.url;
    }

    @Generated
    private ApiServiceType(String string2) {
        this.url = string2;
    }

    static {
    }
}

