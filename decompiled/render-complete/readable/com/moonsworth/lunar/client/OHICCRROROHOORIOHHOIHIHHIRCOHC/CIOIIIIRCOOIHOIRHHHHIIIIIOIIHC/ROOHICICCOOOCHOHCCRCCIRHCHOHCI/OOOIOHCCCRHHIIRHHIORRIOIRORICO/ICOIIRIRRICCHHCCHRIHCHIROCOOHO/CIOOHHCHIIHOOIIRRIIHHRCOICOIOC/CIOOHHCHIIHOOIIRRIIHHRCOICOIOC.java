/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import lombok.Generated;

public enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC implements COCIOCRRHIIRIROIHICIROOIIHCHIR
{
    POV("pov"),
    FREE_CAMERA("freeCamera"),
    FOLLOW("follow"),
    FORCE_FIRST_PERSON("forceFirstPerson"),
    FORCE_THIRD_PERSON_BACK("forceThirdPersonBack"),
    FORCE_THIRD_PERSON_FRONT("forceThirdPersonFront");

    final private String id;

    public boolean isFirstPerson() {
        return this == POV || this == FORCE_FIRST_PERSON;
    }

    public boolean isFixedToPlayer() {
        return this != FREE_CAMERA && this != FOLLOW;
    }

    public boolean forceThirdPersonView() {
        return this.isFixedToPlayer() && this != POV;
    }

    public int getThirdPersonView() {
        return switch (this) {
            case FORCE_THIRD_PERSON_BACK -> 1;
            case FORCE_THIRD_PERSON_FRONT -> 2;
            default -> 0;
        };
    }

    @Override
    public String id() {
        return this.id;
    }

    @Override
    public String toString() {
        return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.id, new Object[0]);
    }

    @Generated
    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string2) {
        this.id = string2;
    }

    static {
    }
}

