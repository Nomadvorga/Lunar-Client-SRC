/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import lombok.Generated;

public enum CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    BUTTON("button"),
    RANGE("range"),
    SLIDER("slider"),
    CHECKBOX("checkbox"),
    TOGGLE("toggle"),
    DATE("date"),
    PASSWORD("password"),
    RADIO("radio"),
    TEXT("text"),
    TEXT_AREA("textarea"),
    PLAYERS("players"),
    COLOR_PICKER("color_picker"),
    DROPDOWN("dropdown"),
    KEYBIND("keybind"),
    MULTI_NUMBER("multi_number"),
    MODIFIABLE_LIST("modifiable_list"),
    PACKS("packs"),
    INVENTORY_SLOTS("inventory_slots"),
    CATEGORY("category"),
    UNKNOWN("unknown");

    final String id;

    @Generated
    public String getId() {
        return this.id;
    }

    @Generated
    private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(String string2) {
        this.id = string2;
    }

    static {
    }
}

