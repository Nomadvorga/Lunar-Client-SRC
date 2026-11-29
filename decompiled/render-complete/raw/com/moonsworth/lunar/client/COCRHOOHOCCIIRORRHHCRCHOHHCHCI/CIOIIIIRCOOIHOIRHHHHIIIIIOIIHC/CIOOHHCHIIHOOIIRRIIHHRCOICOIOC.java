/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import lombok.Generated;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    private String server;
    private String world;
    private String name;
    private Double x;
    private Double y;
    private Double ROHCRHIHHCCRCRHIRORCIIROHIRRCR;

    @Override
    protected void ROHRORIOICHORHHHCRCIIRRHCCCOIR(JsonObject jsonObject) {
        JsonObject jsonObject2;
        if (this.server != null && this.world != null && this.name != null) {
            jsonObject2 = new JsonObject();
            jsonObject2.addProperty("server", this.server);
            jsonObject2.addProperty("world", this.world);
            jsonObject2.addProperty("name", this.name);
            jsonObject.add("waypoint", jsonObject2);
        }
        if (this.x != null && this.y != null && this.ROHCRHIHHCCRCRHIRORCIIROHIRRCR != null) {
            jsonObject2 = new JsonObject();
            jsonObject2.addProperty("x", this.x);
            jsonObject2.addProperty("y", this.y);
            jsonObject2.addProperty("z", this.ROHCRHIHHCCRCRHIRORCIIROHIRRCR);
            jsonObject.add("location", jsonObject2);
        }
        super.ROHRORIOICHORHHHCRCIIRRHCCCOIR(jsonObject);
    }

    @Generated
    CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, String string2, String string3, Double d, Double d2, Double d3) {
        super();
        this.server = string;
        this.world = string2;
        this.name = string3;
        this.x = d;
        this.y = d2;
        this.ROHCRHIHHCCRCRHIRORCIIROHIRRCR = d3;
    }

    @Generated
    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RORCHRIROHHHICHIIOCRIIRRRCCIIR() {
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC();
    }

    @Generated
    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        @Generated
        private String server;
        @Generated
        private String world;
        @Generated
        private String name;
        @Generated
        private Double x;
        @Generated
        private Double y;
        @Generated
        private Double ROHCRHIHHCCRCRHIRORCIIROHIRRCR;

        @Generated
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HOORCORCIORCOHHIHHCCROOOIRRIHR(String string) {
            this.server = string;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RIHOOIRHCROHCIROHRORHICRICOOHI(String string) {
            this.world = string;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOCIICRIROCRCCIHCRHIHRCORIRII(String string) {
            this.name = string;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RRHICHRIRRRCORIIIOICHIOIROCCRO(Double d) {
            this.x = d;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OHICCRROROHOORIOHHOIHIHHIRCOHC(Double d) {
            this.y = d;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(Double d) {
            this.ROHCRHIHHCCRCRHIRORCIIROHIRRCR = d;
            return this;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CORCHHRRIIIRIRICIICCCOHHICOOHH() {
            return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.server, this.world, this.name, this.x, this.y, this.ROHCRHIHHCCRCRHIRORCIIROHIRRCR);
        }

        @Generated
        public String toString() {
            return "ConfigureWaypointProps.ConfigureWaypointPropsBuilder(server=" + this.server + ", world=" + this.world + ", name=" + this.name + ", x=" + this.x + ", y=" + this.y + ", z=" + this.ROHCRHIHHCCRCRHIRORCIIROHIRRCR + ")";
        }
    }
}

