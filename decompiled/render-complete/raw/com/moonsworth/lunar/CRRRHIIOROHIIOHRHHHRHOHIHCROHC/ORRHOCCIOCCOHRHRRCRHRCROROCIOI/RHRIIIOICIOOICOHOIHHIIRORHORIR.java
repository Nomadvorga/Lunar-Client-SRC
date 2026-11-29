/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.COIRICIRIIORIRCORHOHICHOHHHRHO;

public enum RHRIIIOICIOOICOHOIHHIIRORHORIR {
    DOWN(0, 1, -1, "down"),
    UP(1, 0, -1, "up"),
    NORTH(2, 3, 2, "north"),
    SOUTH(3, 2, 0, "south"),
    WEST(4, 5, 1, "west"),
    EAST(5, 4, 3, "east");

    public final int index;
    public final int opposite;
    public final int horizontalIndex;
    public final String name;

    private RHRIIIOICIOOICOHOIHHIIRORHORIR(int n2, int n3, int n4, String string2) {
        this.index = n2;
        this.horizontalIndex = n4;
        this.opposite = n3;
        this.name = string2;
    }

    public static RHRIIIOICIOOICOHOIHHIIRORHORIR fromEnumFacingBridge(COIRICIRIIORIRCORHOHICHOHHHRHO cOIRICIRIIORIRCORHOHICHOHHHRHO) {
        return RHRIIIOICIOOICOHOIHHIIRORHORIR.values()[cOIRICIRIIORIRCORHOHICHOHHHRHO.bridge$index()];
    }

    static {
    }
}

