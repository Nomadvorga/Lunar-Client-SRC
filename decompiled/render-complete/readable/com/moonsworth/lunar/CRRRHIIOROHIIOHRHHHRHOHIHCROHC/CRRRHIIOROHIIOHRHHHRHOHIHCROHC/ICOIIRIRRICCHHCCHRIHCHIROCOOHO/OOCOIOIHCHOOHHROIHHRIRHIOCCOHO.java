/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

import lombok.Generated;

public enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    BOOL(1, "bool", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.BOOL, false),
    BVEC2(2, "bvec2", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.BOOL, false),
    BVEC3(3, "bvec3", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.BOOL, false),
    BVEC4(4, "bvec4", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.BOOL, false),
    INT(1, "int", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.INT, true),
    IVEC2(2, "ivec2", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.INT, false),
    IVEC3(3, "ivec3", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.INT, true),
    IVEC4(4, "ivec4", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.INT, false),
    UINT(1, "uint", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.UINT, false),
    UVEC2(2, "uvec2", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.UINT, false),
    UVEC3(3, "uvec3", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.UINT, false),
    UVEC4(4, "uvec4", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.UINT, false),
    FLOAT(1, "float", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.FLOAT, true),
    VEC2(2, "vec2", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.FLOAT, true),
    VEC3(3, "vec3", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.FLOAT, true),
    VEC4(4, "vec4", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.FLOAT, true),
    DOUBLE(1, "double", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.DOUBLE, false),
    DVEC2(2, "dvec2", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.DOUBLE, false),
    DVEC3(3, "dvec3", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.DOUBLE, false),
    DVEC4(4, "dvec4", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.DOUBLE, false),
    MATRIX2X2(4, "matrix2x2", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.FLOAT, false),
    MATRIX3X2(6, "matrix3x2", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.FLOAT, false),
    MATRIX4X2(8, "matrix4x2", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.FLOAT, false),
    MATRIX2X3(6, "matrix2x3", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.FLOAT, false),
    MATRIX3X3(9, "matrix3x3", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.FLOAT, false),
    MATRIX4X3(12, "matrix4x3", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.FLOAT, false),
    MATRIX2X4(8, "matrix2x4", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.FLOAT, false),
    MATRIX3X4(12, "matrix3x4", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.FLOAT, false),
    MATRIX4X4(16, "matrix4x4", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.FLOAT, true),
    TEXEL_BUFFER(16, "texel_buffer", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.FLOAT, false),
    UNIFORM_BUFFER(16, "uniform_buffer", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.FLOAT, false);

    final private int count;
    final private String name;
    final private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC scalarType;
    final private boolean supportedByMojang;

    public boolean isMatrix() {
        return this.ordinal() >= 20;
    }

    public String asMojangType() {
        if (!this.supportedByMojang) {
            throw new UnsupportedOperationException("Can't get mojang type for uniform type: " + this.name);
        }
        if (this.isMatrix()) {
            return this.name;
        }
        return this.scalarType.name().toLowerCase();
    }

    @Generated
    public int getCount() {
        return this.count;
    }

    @Generated
    public String getName() {
        return this.name;
    }

    @Generated
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC getScalarType() {
        return this.scalarType;
    }

    @Generated
    public boolean isSupportedByMojang() {
        return this.supportedByMojang;
    }

    @Generated
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(int n2, String string2, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, boolean bl) {
        this.count = n2;
        this.name = string2;
        this.scalarType = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        this.supportedByMojang = bl;
    }

    static {
    }

    public static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        BOOL,
        INT,
        UINT,
        FLOAT,
        DOUBLE;


        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        }

        static {
        }
    }
}

