/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Charsets
 *  com.google.common.hash.Hashing
 *  com.google.common.net.MediaType
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import com.google.common.base.Charsets;
import com.google.common.hash.Hashing;
import com.google.common.net.MediaType;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import lombok.Generated;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
implements OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    static public final MediaType COIHOHROHIOHIRHHICIIHRCOIHRIIC = MediaType.PNG;
    final private String OOROIROIIOHCRHRICOCRCOCIRCHIIR;
    final private String imageUrl;
    final private String OOHICHORHIHIHCHHOOHOCOIHICIHHH;
    private String RICOHHHIOOOIRORIICHIICHHOHOIIR = "backgrounds/post-default-403x171.png";

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, String string2, String string3) {
        super();
        this.OOROIROIIOHCRHRICOCRCOCIRCHIIR = string;
        this.imageUrl = string2;
        this.OOHICHORHIHIHCHHOOHOCOIHICIHHH = string3;
    }

    public String getHash() {
        return Hashing.md5().hashString((CharSequence)this.imageUrl, Charsets.UTF_8).toString();
    }

    @Override
    public JsonElement provide() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("title", this.OOROIROIIOHCRHRICOCRCOCIRCHIIR);
        jsonObject.addProperty("imageUrl", this.RICOHHHIOOOIRORIICHIICHHOHOIIR);
        jsonObject.addProperty("link", this.OOHICHORHIHIHCHHOOHOCOIHICIHHH);
        return jsonObject;
    }

    @Generated
    public String getTitle() {
        return this.OOROIROIIOHCRHRICOCRCOCIRCHIIR;
    }

    @Generated
    public String getImageUrl() {
        return this.imageUrl;
    }

    @Generated
    public String ORHCRRHICHROIIRRHHRRRCHOOOOHHR() {
        return this.OOHICHORHIHIHCHHOOHOCOIHICIHHH;
    }

    @Generated
    public String RIHOOIOICOHCRHORHOHCCHORCORROI() {
        return this.RICOHHHIOOOIRORIICHIICHHOHOIIR;
    }

    @Generated
    public void HIRORCRIIHIOCHHHOCHHICRROICCHH(String string) {
        this.RICOHHHIOOOIRORIICHIICHHOHOIIR = string;
    }

    static {
    }
}

