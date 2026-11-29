/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.util;

public enum CICIOCIOOCROCIORCRHOHHRRIOOHHI {
    TOP_LEFT,
    TOP_RIGHT,
    BOTTOM_LEFT,
    BOTTOM_RIGHT;


    private CICIOCIOOCROCIORCRHOHHRRIOOHHI() {
    }

    public CICIOCIOOCROCIORCRHOHHRRIOOHHI getOpposite() {
        return switch (this) {
            default -> throw new IncompatibleClassChangeError();
            case TOP_LEFT -> BOTTOM_RIGHT;
            case BOTTOM_RIGHT -> TOP_LEFT;
            case TOP_RIGHT -> BOTTOM_LEFT;
            case BOTTOM_LEFT -> TOP_RIGHT;
        };
    }

    public CICIOCIOOCROCIORCRHOHHRRIOOHHI rotate90CW() {
        return switch (this) {
            default -> throw new IncompatibleClassChangeError();
            case TOP_LEFT -> TOP_RIGHT;
            case TOP_RIGHT -> BOTTOM_RIGHT;
            case BOTTOM_RIGHT -> BOTTOM_LEFT;
            case BOTTOM_LEFT -> TOP_LEFT;
        };
    }

    public CICIOCIOOCROCIORCRHOHHRRIOOHHI rotate90CCW() {
        return switch (this) {
            default -> throw new IncompatibleClassChangeError();
            case TOP_LEFT -> BOTTOM_LEFT;
            case BOTTOM_LEFT -> BOTTOM_RIGHT;
            case BOTTOM_RIGHT -> TOP_RIGHT;
            case TOP_RIGHT -> TOP_LEFT;
        };
    }

    public int offsetX() {
        return switch (this) {
            default -> throw new IncompatibleClassChangeError();
            case TOP_LEFT, TOP_RIGHT -> 1;
            case BOTTOM_RIGHT, BOTTOM_LEFT -> -1;
        };
    }

    public int offsetY() {
        return switch (this) {
            default -> throw new IncompatibleClassChangeError();
            case BOTTOM_RIGHT, TOP_RIGHT -> 1;
            case TOP_LEFT, BOTTOM_LEFT -> -1;
        };
    }

    static {
    }
}

