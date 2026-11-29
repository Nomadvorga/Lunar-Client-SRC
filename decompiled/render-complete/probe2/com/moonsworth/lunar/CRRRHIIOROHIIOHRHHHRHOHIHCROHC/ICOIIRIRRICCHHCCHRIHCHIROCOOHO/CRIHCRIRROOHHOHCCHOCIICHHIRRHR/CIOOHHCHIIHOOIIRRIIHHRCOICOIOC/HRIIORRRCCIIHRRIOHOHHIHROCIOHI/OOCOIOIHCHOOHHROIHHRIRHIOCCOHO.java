/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import lombok.Generated;

public enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    POINTS(0, 0, 1, 1, false),
    LINES(4, 1, 2, 2, false),
    LINE_LOOP(6, 2, 2, 1, true),
    LINE_STRIP(5, 3, 2, 1, true),
    TRIANGLES(4, 4, 3, 3, false),
    TRIANGLE_STRIP(5, 5, 3, 1, true),
    TRIANGLE_FAN(6, 6, 3, 1, true),
    QUADS(4, 7, 7, 4, false),
    DEBUG_LINES(1, 1, 2, 2, false),
    DEBUG_LINE_STRIP(3, 3, 2, 1, true);

    private final int mcGLMode;
    private final int realGLMode;
    private final int primitiveLength;
    private final int primitiveStride;
    private final boolean connectedPrimitives;

    public int indexCount(int n) {
        return switch (this) {
            case LINE_STRIP, DEBUG_LINES, DEBUG_LINE_STRIP, TRIANGLES, TRIANGLE_STRIP, TRIANGLE_FAN -> n;
            case LINES, QUADS -> n / 4 * 6;
            default -> 0;
        };
    }

    public int getGLMode(boolean bl) {
        return bl ? this.mcGLMode : this.realGLMode;
    }

    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO fromGlMode(int n) {
        return switch (n) {
            case 0 -> POINTS;
            case 1 -> LINES;
            case 2 -> LINE_LOOP;
            case 3 -> LINE_STRIP;
            case 4 -> TRIANGLES;
            case 5 -> TRIANGLE_STRIP;
            case 6 -> TRIANGLE_FAN;
            case 7 -> QUADS;
            case 8 -> throw new IllegalStateException("The GL_POLYGON draw mode is not supported on the core profile!");
            default -> throw new IllegalStateException("Unknown GL draw mode: " + n);
        };
    }

    @Generated
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(int n2, int n3, int n4, int n5, boolean bl) {
        this.mcGLMode = n2;
        this.realGLMode = n3;
        this.primitiveLength = n4;
        this.primitiveStride = n5;
        this.connectedPrimitives = bl;
    }

    @Generated
    public int getPrimitiveLength() {
        return this.primitiveLength;
    }

    @Generated
    public int getPrimitiveStride() {
        return this.primitiveStride;
    }

    @Generated
    public boolean isConnectedPrimitives() {
        return this.connectedPrimitives;
    }

    static {
    }
}

