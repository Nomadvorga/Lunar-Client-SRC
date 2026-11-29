/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import lombok.Generated;

public enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO implements COCIOCRRHIIRIROIHICIROOIIHCHIR
{
    p720("720p", 1280, 720),
    p1080("1080p", 1920, 1080),
    p1440("1440p", 2560, 1440),
    p2160("4k", 3840, 2160),
    CUSTOM("custom", 0, 0);

    final private String id;
    final private int width;
    final private int height;

    @Override
    public String id() {
        return this.id;
    }

    @Override
    public String toString() {
        return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.id, new Object[0]);
    }

    @Generated
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string2, int n2, int n3) {
        this.id = string2;
        this.width = n2;
        this.height = n3;
    }

    @Generated
    public String getId() {
        return this.id;
    }

    @Generated
    public int getWidth() {
        return this.width;
    }

    @Generated
    public int getHeight() {
        return this.height;
    }

    static {
    }
}

