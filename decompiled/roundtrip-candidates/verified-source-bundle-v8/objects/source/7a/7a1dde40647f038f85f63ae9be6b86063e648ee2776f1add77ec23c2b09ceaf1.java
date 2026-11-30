/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import lombok.Generated;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    @SerializedName(value="id")
    private final int RHCIORHRRICCHIORICRCOCHIHRCOIC;
    @SerializedName(value="name")
    private String name;
    @SerializedName(value="type")
    private String type;
    @SerializedName(value="metadata")
    private JsonObject OICIHRCCCOOIRIHICORRRIRCIIICOO;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(int n, JsonObject jsonObject) {
        super();
        this.RHCIORHRRICCHIORICRCOCHIHRCOIC = n;
        this.OICIHRCCCOOIRIHICORRRIRCIIICOO = jsonObject;
    }

    public int id() {
        return this.RHCIORHRRICCHIORICRCOCHIHRCOIC;
    }

    public JsonObject IOHOCHIICOCHIHCCCCHIHOIICCCIHH() {
        return this.OICIHRCCCOOIRIHICORRRIRCIIICOO;
    }

    @Generated
    public void HCRCOOIIRICOIRIOORHHHHIICHIRCC(JsonObject jsonObject) {
        this.OICIHRCCCOOIRIHICORRRIRCIIICOO = jsonObject;
    }
}

