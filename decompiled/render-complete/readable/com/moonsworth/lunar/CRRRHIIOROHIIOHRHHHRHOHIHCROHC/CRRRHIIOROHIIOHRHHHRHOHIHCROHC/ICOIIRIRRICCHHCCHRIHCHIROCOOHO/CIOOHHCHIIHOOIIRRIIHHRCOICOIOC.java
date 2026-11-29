/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

import lombok.Generated;

public enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC implements com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
{
    VERTEX("vertex", 35633, true, "vsh", "vert", "glsl"),
    FRAGMENT("fragment", 35632, true, "fsh", "frag", "glsl"),
    GEOMETRY("geometry", 36313, false, "gsh", "geom", "glsl"),
    CONTROL("control", 36488, false, "tesc", "glsl"),
    EVALUATION("evaluation", 36487, false, "tese", "glsl"),
    COMPUTE("compute", 37305, false, "csh", "comp", "glsl");

    final private String name;
    final private int glId;
    final private boolean supported;
    final private String[] extensions;

    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string2, int n2, boolean bl, String ... stringArray) {
        this.name = string2;
        this.glId = n2;
        this.supported = bl;
        this.extensions = stringArray;
    }

    @Generated
    public String getName() {
        return this.name;
    }

    @Override
    @Generated
    public int getGlId() {
        return this.glId;
    }

    @Override
    @Generated
    public boolean isSupported() {
        return this.supported;
    }

    @Generated
    public String[] getExtensions() {
        return this.extensions;
    }

    static {
    }
}

