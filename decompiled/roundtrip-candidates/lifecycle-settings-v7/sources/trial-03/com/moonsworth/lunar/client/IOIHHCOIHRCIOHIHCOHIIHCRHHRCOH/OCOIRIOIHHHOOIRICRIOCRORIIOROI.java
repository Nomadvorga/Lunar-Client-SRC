/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;
import lombok.Generated;

public class OCOIRIOIHHHOOIRICRIOCRORIIOROI
extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    private final Supplier<String> OIOHOHCOOCCOIRHOCIICORIHHIHORH;

    public OCOIRIOIHHHOOIRICRIOCRORIIOROI(@CCCCROOICIHRIRRCOOHHRROHOHOOIH(ICCOICCHHHCRRRCCOIIRRCIORIOOHO=CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING) String string, String string2, Boolean bl, BooleanSupplier booleanSupplier) {
        super(string, bl, booleanSupplier);
        this.OIOHOHCOOCCOIRHOCIICORIHHIHORH = () -> this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(string2, new Object[0]);
    }

    public OCOIRIOIHHHOOIRICRIOCRORIIOROI(@CCCCROOICIHRIRRCOOHHRROHOHOOIH(ICCOICCHHHCRRRCCOIIRRCIORIOOHO=CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING) String string, String string2, Boolean bl) {
        super(string, bl);
        this.OIOHOHCOOCCOIRHOCIICORIHHIHORH = () -> this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(string2, new Object[0]);
    }

    public OCOIRIOIHHHOOIRICRIOCRORIIOROI(@CCCCROOICIHRIRRCOOHHRROHOHOOIH(ICCOICCHHHCRRRCCOIIRRCIORIOOHO=CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING) String string, Supplier<String> supplier, Boolean bl, BooleanSupplier booleanSupplier) {
        super(string, bl, booleanSupplier);
        this.OIOHOHCOOCCOIRHOCIICORIHHIHORH = supplier;
    }

    public OCOIRIOIHHHOOIRICRIOCRORIIOROI(@CCCCROOICIHRIRRCOOHHRROHOHOOIH(ICCOICCHHHCRRRCCOIIRRCIORIOOHO=CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING) String string, Supplier<String> supplier, Boolean bl) {
        super(string, bl);
        this.OIOHOHCOOCCOIRHOCIICORIHHIHORH = supplier;
    }

    @Override
    public String getName() {
        return this.OIOHOHCOOCCOIRHOCIICORIHHIHORH.get();
    }

    @Override
    public JsonElement provide() {
        JsonObject jsonObject = (JsonObject)super.provide();
        jsonObject.addProperty("name", this.RIRCIHCCROORCHCOCHOCOIROCRICHR().get());
        return jsonObject;
    }

    @Generated
    public Supplier<String> RIRCIHCCROORCHCOCHOCOIROCRICHR() {
        return this.OIOHOHCOOCCOIRHOCIICORIHHIHORH;
    }
}

