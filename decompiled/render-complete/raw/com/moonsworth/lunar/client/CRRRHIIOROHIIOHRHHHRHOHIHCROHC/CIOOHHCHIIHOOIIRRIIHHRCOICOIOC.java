/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.time.Instant;

public final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends Record
implements OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    private final int HRHRIOORHOCHCHROOCCHRCRHRHROHC;
    private final String OIHROHHRRORHOIORHIOIROOCIRICOC;
    private final String HRHCRHRIOHOCIRRCRIORCIOCCHHIRC;
    private final HHHIHHHCCHIORIOORIHOICHOORCOOR OIOROOORRIORCICCRROCIROCOOOIIH;
    private final HHHIHHHCCHIORIOORIHOICHOORCOOR HICHRCIRRIRCOORHHRIOCRCORHOORR;
    private final Instant OCIOOIRHCHCHIROORIOCRHIHORHORH;
    private final boolean RIIOHOORHRCCICHHRHOROCRHIRROIC;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, String string, String string2, HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR, HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR2, Instant instant, boolean bl) {
        super();
        this.HRHRIOORHOCHCHROOCCHRCRHRHROHC = n;
        this.OIHROHHRRORHOIORHIOIROOCIRICOC = string;
        this.HRHCRHRIOHOCIRRCRIORCIOCCHHIRC = string2;
        this.OIOROOORRIORCICCRROCIROCOOOIIH = hHHIHHHCCHIORIOORIHOICHOORCOOR;
        this.HICHRCIRRIRCOORHHRIOCRCORHOORR = hHHIHHHCCHIORIOORIHOICHOORCOOR2;
        this.OCIOOIRHCHCHIROORIOCRHIHORHORH = instant;
        this.RIIOHOORHRCCICHHRHOROCRHIRROIC = bl;
    }

    @Override
    public JsonElement provide() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("id", this.HRHRIOORHOCHCHROOCCHRCRHRHROHC);
        jsonObject.addProperty("name", this.OIHROHHRRORHOIORHIOIROOCIRICOC);
        jsonObject.addProperty("resource", this.OIOROOORRIORCICCRROCIROCOOOIIH.bridge$getPath());
        jsonObject.addProperty("resourceUi", this.HICHRCIRRIRCOORHHRIOCRCORHOORR.bridge$getPath());
        jsonObject.addProperty("animated", this.RIIOHOORHRCCICHHRHOROCRHIRROIC);
        if (this.HRHCRHRIOHOCIRRCRIORCIOCCHHIRC != null && !this.HRHCRHRIOHOCIRRCRIORCIOCCHHIRC.isEmpty()) {
            jsonObject.addProperty("description", this.HRHCRHRIOHOCIRRCRIORCIOCCHHIRC);
        }
        return jsonObject;
    }

    public JsonElement RIOHOIRRRCCHRIOOHOOCORHIHCHRCC() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("name", this.OIHROHHRRORHOIORHIOIROOCIRICOC);
        jsonObject.addProperty("resourceUi", this.HICHRCIRRIRCOORHHRIOCRCORHOORR.bridge$getPath());
        return jsonObject;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "id;name;description;resource;resourceUi;releasedAt;animated", "HRHRIOORHOCHCHROOCCHRCRHRHROHC", "OIHROHHRRORHOIORHIOIROOCIRICOC", "HRHCRHRIOHOCIRRCRIORCIOCCHHIRC", "OIOROOORRIORCICCRROCIROCOOOIIH", "HICHRCIRRIRCOORHHRIOCRCORHOORR", "OCIOOIRHCHCHIROORIOCRHIHORHORH", "RIIOHOORHRCCICHHRHOROCRHIRROIC"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "id;name;description;resource;resourceUi;releasedAt;animated", "HRHRIOORHOCHCHROOCCHRCRHRHROHC", "OIHROHHRRORHOIORHIOIROOCIRICOC", "HRHCRHRIOHOCIRRCRIORCIOCCHHIRC", "OIOROOORRIORCICCRROCIROCOOOIIH", "HICHRCIRRIRCOORHHRIOCRCORHOORR", "OCIOOIRHCHCHIROORIOCRHIHORHORH", "RIIOHOORHRCCICHHRHOROCRHIRROIC"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "id;name;description;resource;resourceUi;releasedAt;animated", "HRHRIOORHOCHCHROOCCHRCRHRHROHC", "OIHROHHRRORHOIORHIOIROOCIRICOC", "HRHCRHRIOHOCIRRCRIORCIOCCHHIRC", "OIOROOORRIORCICCRROCIROCOOOIIH", "HICHRCIRRIRCOORHHRIOCRCORHOORR", "OCIOOIRHCHCHIROORIOCRHIHORHORH", "RIIOHOORHRCCICHHRHOROCRHIRROIC"}, this, object);
    }

    public int id() {
        return this.HRHRIOORHOCHCHROOCCHRCRHRHROHC;
    }

    public String name() {
        return this.OIHROHHRRORHOIORHIOIROOCIRICOC;
    }

    public String description() {
        return this.HRHCRHRIOHOCIRRCRIORCIOCCHHIRC;
    }

    public HHHIHHHCCHIORIOORIHOICHOORCOOR RCCCRORCHCIHHORROOICCHICRRHCIR() {
        return this.OIOROOORRIORCICCRROCIROCOOOIIH;
    }

    public HHHIHHHCCHIORIOORIHOICHOORCOOR HCOCCRCOOCORCOORCCOROCHRHROCHO() {
        return this.HICHRCIRRIRCOORHHRIOCRCORHOORR;
    }

    public Instant CHOOOIORICIHCOHHRHOCOCOCRIORCO() {
        return this.OCIOOIRHCHCHIROORIOCRHIHORHORH;
    }

    public boolean CHOCOCICCRRCCIHRHIOOIHIROOCIOC() {
        return this.RIIOHOORHRCCICHHRHOROCRHIRROIC;
    }
}

