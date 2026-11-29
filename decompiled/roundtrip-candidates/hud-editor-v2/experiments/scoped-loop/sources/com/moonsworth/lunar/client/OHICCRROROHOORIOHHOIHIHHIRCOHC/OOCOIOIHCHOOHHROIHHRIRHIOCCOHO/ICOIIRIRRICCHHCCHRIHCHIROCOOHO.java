package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import lombok.Generated;
import static com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.BOTTOM;
import static com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.LEFT;
import static com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.MIDDLE;
import static com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RIGHT;
import static com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.TOP;

public enum ICOIIRIRRICCHHCCHRIHCHIROCOOHO implements COCIOCRRHIIRIROIHICIROOIIHCHIR {
    TOP_LEFT("topLeft", LEFT, TOP),
    TOP_CENTER("topCenter", MIDDLE, TOP),
    TOP_RIGHT("topRight", RIGHT, TOP),
    MIDDLE_LEFT("middleLeft", LEFT, MIDDLE),
    MIDDLE_CENTER("middleCenter", MIDDLE, MIDDLE),
    MIDDLE_RIGHT("middleRight", RIGHT, MIDDLE),
    BOTTOM_LEFT("bottomLeft", LEFT, BOTTOM),
    BOTTOM_CENTER_L("bottomCenterLeft", RIGHT, BOTTOM),
    BOTTOM_CENTER_R("bottomCenterRight", LEFT, BOTTOM),
    BOTTOM_RIGHT("bottomRight", RIGHT, BOTTOM);

    private final String id;
    private final com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO horizontal;
    private final com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO vertical;

    @Override
    public String id() {
        return this.id;
    }

    @Override
    public String toString() {
        return this.id;
    }

    public static ICOIIRIRRICCHHCCHRIHCHIROCOOHO fromId(String id) {
        {
            for (ICOIIRIRRICCHHCCHRIHCHIROCOOHO anchor : ICOIIRIRRICCHHCCHRIHCHIROCOOHO.values()) {
                if (id.equals(anchor.id)) {
                    return anchor;
                }
            }
        }
        return null;
    }

    @Generated
    private ICOIIRIRRICCHHCCHRIHCHIROCOOHO(String id, com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO horizontal, com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO vertical) {
        this.id = id;
        this.horizontal = horizontal;
        this.vertical = vertical;
    }

    @Generated
    public com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO getHorizontal() {
        return this.horizontal;
    }

    @Generated
    public com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO getVertical() {
        return this.vertical;
    }
}
