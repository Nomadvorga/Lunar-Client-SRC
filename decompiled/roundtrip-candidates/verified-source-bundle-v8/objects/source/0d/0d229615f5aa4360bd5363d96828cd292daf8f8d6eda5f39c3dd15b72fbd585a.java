/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import lombok.Generated;

public enum RRHICHRIRRRCORIIIOICHIOIROCCRO implements COCIOCRRHIIRIROIHICIROOIIHCHIR
{
    FANCY("fancy"),
    HIGHRES("highRes"),
    SECRETS("secrets"),
    ROOM_NAME("roomName"),
    SECRETS_AND_NAME("secretsAndName"),
    HYPIXEL_NEW("hypixelNew"),
    HYPIXEL_OLD("hypixelOld"),
    NONE("none");

    private final String id;
    public static final RRHICHRIRRRCORIIIOICHIOIROCCRO[] KNOWN_ROOM_VALUES;
    public static final RRHICHRIRRRCORIIIOICHIOIROCCRO[] UNKNOWN_ROOM_VALUES;

    @Override
    public String id() {
        return this.id;
    }

    @Override
    public String toString() {
        return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.id, new Object[0]);
    }

    @Generated
    public String getId() {
        return this.id;
    }

    @Generated
    private RRHICHRIRRRCORIIIOICHIOIROCCRO(String string2) {
        this.id = string2;
    }

    static {
        KNOWN_ROOM_VALUES = new RRHICHRIRRRCORIIIOICHIOIROCCRO[]{FANCY, SECRETS, ROOM_NAME, SECRETS_AND_NAME, HYPIXEL_NEW, HYPIXEL_OLD, HIGHRES};
        UNKNOWN_ROOM_VALUES = new RRHICHRIRRRCORIIIOICHIOIROCCRO[]{FANCY, HYPIXEL_NEW, HYPIXEL_OLD, HIGHRES, NONE};
    }
}

