/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RHRIIIOICIOOICOHOIHHIIRORHORIR;

import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import com.moonsworth.lunar.client.util.HOCOROROOHOOCRHOROHHCIOOHIIIRO;

public enum CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC implements COCIOCRRHIIRIROIHICIROOIIHCHIR
{
    ALL,
    MOVEMENT_UI,
    ASSET_SERVER,
    IPC;


    private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
    }

    @Override
    public String id() {
        return HOCOROROOHOOCRHOROHHCIOOHIIIRO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(this.name(), false);
    }

    @Override
    public String getLanguagePath() {
        return "debug";
    }

    static {
    }
}

