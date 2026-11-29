/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.items.item.skin;

import com.google.gson.annotations.SerializedName;

public record Skin(@SerializedName(value="value") String value, @SerializedName(value="signature") String signature) {
    public Skin(String string, String string2) {
        super();
        this.value = string;
        this.signature = string2;
    }
}

