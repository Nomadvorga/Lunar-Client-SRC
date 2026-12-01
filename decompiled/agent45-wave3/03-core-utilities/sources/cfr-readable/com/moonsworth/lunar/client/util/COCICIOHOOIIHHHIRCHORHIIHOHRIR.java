/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.util;

import java.util.concurrent.ThreadLocalRandom;

public enum COCICIOHOOIIHHHIRCHORHIIHOHRIR {
    TOP,
    BOTTOM,
    RIGHT,
    LEFT;


    private COCICIOHOOIIHHHIRCHORHIIHOHRIR() {
    }

    public COCICIOHOOIIHHHIRCHORHIIHOHRIR getOpposite() {
        return switch (this) {
            default -> throw new IncompatibleClassChangeError();
            case TOP -> BOTTOM;
            case BOTTOM -> TOP;
            case RIGHT -> LEFT;
            case LEFT -> RIGHT;
        };
    }

    public COCICIOHOOIIHHHIRCHORHIIHOHRIR rotate90CW() {
        return switch (this) {
            default -> throw new IncompatibleClassChangeError();
            case TOP -> RIGHT;
            case BOTTOM -> LEFT;
            case RIGHT -> BOTTOM;
            case LEFT -> TOP;
        };
    }

    public COCICIOHOOIIHHHIRCHORHIIHOHRIR rotate90CCW() {
        return switch (this) {
            default -> throw new IncompatibleClassChangeError();
            case TOP -> LEFT;
            case BOTTOM -> RIGHT;
            case RIGHT -> TOP;
            case LEFT -> BOTTOM;
        };
    }

    public boolean isVertical() {
        return this.ordinal() < 2;
    }

    public int offsetX() {
        return this == RIGHT ? 1 : (this == LEFT ? -1 : 0);
    }

    public int offsetY() {
        return this == TOP ? 1 : (this == BOTTOM ? -1 : 0);
    }

    public static COCICIOHOOIIHHHIRCHORHIIHOHRIR getRandom() {
        COCICIOHOOIIHHHIRCHORHIIHOHRIR[] cOCICIOHOOIIHHHIRCHORHIIHOHRIRArray = COCICIOHOOIIHHHIRCHORHIIHOHRIR.values();
        return cOCICIOHOOIIHHHIRCHORHIIHOHRIRArray[ThreadLocalRandom.current().nextInt(cOCICIOHOOIIHHHIRCHORHIIHOHRIRArray.length)];
    }

    public static COCICIOHOOIIHHHIRCHORHIIHOHRIR[] getAxis(boolean bl) {
        COCICIOHOOIIHHHIRCHORHIIHOHRIR[] cOCICIOHOOIIHHHIRCHORHIIHOHRIRArray;
        if (bl) {
            COCICIOHOOIIHHHIRCHORHIIHOHRIR[] cOCICIOHOOIIHHHIRCHORHIIHOHRIRArray2 = new COCICIOHOOIIHHHIRCHORHIIHOHRIR[2];
            cOCICIOHOOIIHHHIRCHORHIIHOHRIRArray2[0] = TOP;
            cOCICIOHOOIIHHHIRCHORHIIHOHRIRArray = cOCICIOHOOIIHHHIRCHORHIIHOHRIRArray2;
            cOCICIOHOOIIHHHIRCHORHIIHOHRIRArray2[1] = BOTTOM;
        } else {
            COCICIOHOOIIHHHIRCHORHIIHOHRIR[] cOCICIOHOOIIHHHIRCHORHIIHOHRIRArray3 = new COCICIOHOOIIHHHIRCHORHIIHOHRIR[2];
            cOCICIOHOOIIHHHIRCHORHIIHOHRIRArray3[0] = RIGHT;
            cOCICIOHOOIIHHHIRCHORHIIHOHRIRArray = cOCICIOHOOIIHHHIRCHORHIIHOHRIRArray3;
            cOCICIOHOOIIHHHIRCHORHIIHOHRIRArray3[1] = LEFT;
        }
        return cOCICIOHOOIIHHHIRCHORHIIHOHRIRArray;
    }

    static {
    }
}

